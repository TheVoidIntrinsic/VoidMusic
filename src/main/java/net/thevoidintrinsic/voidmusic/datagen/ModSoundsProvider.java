package net.thevoidintrinsic.voidmusic.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.thevoidintrinsic.voidmusic.Voidmusic;
import net.thevoidintrinsic.voidmusic.sound.ModSounds;

import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {
    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(ModSounds.PATHOLOGICAL_FACADE, SoundTypeBuilder.of(ModSounds.PATHOLOGICAL_FACADE.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "pathological_facade")).stream(true)));
        exporter.add(ModSounds.BIRDBRAIN, SoundTypeBuilder.of(ModSounds.BIRDBRAIN.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "birdbrain")).stream(true)));
        exporter.add(ModSounds.ANAMANAGUCHI,SoundTypeBuilder.of(ModSounds.ANAMANAGUCHI.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "anamanaguchi")).stream(true)));
        exporter.add(ModSounds.REVENGE, SoundTypeBuilder.of(ModSounds.REVENGE.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "revenge")).stream(true)));
        exporter.add(ModSounds.FNAF2, SoundTypeBuilder.of(ModSounds.FNAF2.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "fnaf2")).stream(true)));
        exporter.add(ModSounds.GORON_RACE, SoundTypeBuilder.of(ModSounds.GORON_RACE.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "goron_race")).stream(true)));
        exporter.add(ModSounds.COURTYARD_CHILL, SoundTypeBuilder.of(ModSounds.COURTYARD_CHILL.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "courtyard_chill")).stream(true)));


    }

    @Override
    public String getName() {
        return "Voidmusic Sounds";
    }
}
