package net.thevoidintrinsic.voidmusic.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.thevoidintrinsic.voidmusic.Voidmusic;

public class ModSounds {

    public static final Holder.Reference<SoundEvent> PATHOLOGICAL_FACADE = registerJukeboxSong( "pathological_facade");
    public static final Holder.Reference<SoundEvent> BIRDBRAIN = registerJukeboxSong("birdbrain");
    public static final Holder.Reference<SoundEvent> ANAMANAGUCHI = registerJukeboxSong("anamanaguchi");
    public static final Holder.Reference<SoundEvent> REVENGE = registerJukeboxSong("revenge");
    public static final Holder.Reference<SoundEvent> FNAF2 = registerJukeboxSong("fnaf2");
    public static final Holder.Reference<SoundEvent> GORON_RACE = registerJukeboxSong("goron_race");
    public static final Holder.Reference<SoundEvent> COURTYARD_CHILL = registerJukeboxSong("courtyard_chill");


    private static Holder.Reference<SoundEvent> registerJukeboxSong(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, name);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerSounds() {
        Voidmusic.LOGGER.info("Registering sounds for " + Voidmusic.MOD_ID);
    }

}
