package com.codex.bobbob;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;

import java.io.IOException;
import java.nio.file.Path;

import static com.codex.bobbob.Settings.Group;

public final class MobboB implements ClientModInitializer {
    static final Settings settings = new Settings();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("mobbob.properties");
    private static final System.Logger LOG = System.getLogger("MobboB");
    private static ClientLevel world;
    private static Playback clock = new Playback();
    private static Motion motion;

    @Override public void onInitializeClient() {
        try { settings.initialize(FILE); }
        catch (IOException | IllegalArgumentException ex) {
            LOG.log(System.Logger.Level.WARNING, "Cannot initialize MobboB settings", ex);
        }
    }

    static void save() {
        try { settings.save(FILE); }
        catch (IOException ex) { LOG.log(System.Logger.Level.WARNING, "Cannot save MobboB settings", ex); }
    }

    private static Group group(LivingEntity entity) {
        if (entity instanceof Player) return Group.PLAYERS;
        if (entity instanceof AbstractVillager) return Group.VILLAGERS;
        var category = entity.getType().getCategory();
        if (entity instanceof Animal || (category != MobCategory.MONSTER && category != MobCategory.MISC))
            return Group.ANIMALS;
        return Group.MOBS;
    }

    private static boolean eligible(LivingEntity e) {
        return !(e instanceof ArmorStand) && e.isAlive() && !e.isInvisible()
                && !e.isSpectator() && !e.isSleeping() && !e.isAutoSpinAttack() && !e.isFallFlying()
                && (!(e instanceof Player) || !e.isVisuallySwimming()) && settings.groups.contains(group(e));
    }

    public static void capture(LivingEntity entity, Dancer state) {
        Motion frame = motion;
        if (frame == null || entity.level() != world || !settings.enabled() || !eligible(entity)) {
            state.mobbob$set(null, 0, false);
            return;
        }
        boolean busy = entity.isUsingItem() || PoseApi.swinging(entity);
        float amount = settings.intensity * .01f;
        if (entity.isCrouching() || entity.isPassenger() || busy) amount *= .35f;
        boolean free = !busy && !entity.isCrouching() && !entity.isPassenger()
                && entity.getMainHandItem().isEmpty() && entity.getOffhandItem().isEmpty();
        state.mobbob$set(frame, amount, free);
    }

    public static void frame(Minecraft client) {
        if (world != client.level) {
            world = client.level;
            clock = new Playback();
        }
        if (world == null) {
            motion = null;
            return;
        }
        double phase = clock.advance(System.nanoTime(), client.isPaused() || !settings.enabled());
        motion = settings.enabled() ? Motion.sample(phase) : null;
    }
}
