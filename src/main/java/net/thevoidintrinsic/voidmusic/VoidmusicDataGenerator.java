package net.thevoidintrinsic.voidmusic;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.thevoidintrinsic.voidmusic.datagen.ModJukeboxSongs;
import net.thevoidintrinsic.voidmusic.datagen.ModModelProvider;
import net.thevoidintrinsic.voidmusic.datagen.ModRegistryDataProvider;
import net.thevoidintrinsic.voidmusic.datagen.ModSoundsProvider;

public class VoidmusicDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRegistryDataProvider::new);
		pack.addProvider(ModSoundsProvider::new);
	}
	//adds my custom model provider to datagen (?)
	//It's literally the data generator entrypoint oh my god.
	//It runs every stinkin' code in the datagen folder that's been written in this list.


	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.JUKEBOX_SONG, ModJukeboxSongs::bootstrap);
	}
}
