package net.thevoidintrinsic.voidmusic.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import net.thevoidintrinsic.voidmusic.Voidmusic;
import net.thevoidintrinsic.voidmusic.sound.ModSounds;

public class ModJukeboxSongs {
    public static final ResourceKey<JukeboxSong> PATHOLOGICAL_FACADE_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "pathological_facade"));
    public static final ResourceKey<JukeboxSong> BIRDBRAIN_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "birdbrain"));
    public static final ResourceKey<JukeboxSong> ANAMANAGUCHI_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "anamanaguchi"));
    public static final ResourceKey<JukeboxSong> REVENGE_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "revenge"));
    public static final ResourceKey<JukeboxSong> FNAF2_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "fnaf2"));
    public static final ResourceKey<JukeboxSong> GORON_RACE_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "goron_race"));
    public static final ResourceKey<JukeboxSong> COURTYARD_CHILL_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "courtyard_chill"));




    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, PATHOLOGICAL_FACADE_KEY, ModSounds.PATHOLOGICAL_FACADE, 444, 1);
        register(context, BIRDBRAIN_KEY, ModSounds.BIRDBRAIN, 414, 1);
        register(context, ANAMANAGUCHI_KEY, ModSounds.ANAMANAGUCHI, 339, 1);
        register(context, REVENGE_KEY, ModSounds.REVENGE, 425, 1);
        register(context, FNAF2_KEY, ModSounds.FNAF2, 301, 1);
        register(context, GORON_RACE_KEY, ModSounds.GORON_RACE, 127, 1);
        register(context, COURTYARD_CHILL_KEY, ModSounds.COURTYARD_CHILL, 217, 1);
    }



    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key, Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent, Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
    }
    //helper method
}
