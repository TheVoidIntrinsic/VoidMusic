package net.thevoidintrinsic.voidmusic.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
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
    }

    @Override
    public String getName() {
        return "Voidmusic Sounds";
    }
}
