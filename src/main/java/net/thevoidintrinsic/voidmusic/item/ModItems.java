package net.thevoidintrinsic.voidmusic.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.thevoidintrinsic.voidmusic.Voidmusic;
import net.thevoidintrinsic.voidmusic.datagen.ModJukeboxSongs;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

public class ModItems {
    public static final Item PATHOLOGICAL_FACADE_MUSIC_DISC = registerItem("pathological_facade_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.PATHOLOGICAL_FACADE_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item BIRDBRAIN_MUSIC_DISC = registerItem("birdbrain_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.BIRDBRAIN_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item ANAMANAGUCHI_MUSIC_DISC = registerItem("anamanaguchi_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.ANAMANAGUCHI_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item REVENGE_MUSIC_DISC = registerItem("revenge_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.REVENGE_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item FNAF2_MUSIC_DISC = registerItem("fnaf2_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.FNAF2_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item GORON_RACE_MUSIC_DISC = registerItem("goron_race_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.GORON_RACE_KEY).stacksTo(1).rarity(Rarity.COMMON)));
    public static final Item COURTYARD_CHILL_MUSIC_DISC = registerItem("courtyard_chill_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.COURTYARD_CHILL_KEY).stacksTo(1).rarity(Rarity.COMMON)));



    public static final ResourceKey<Item> FREDDY_FAZBOW_KEY = ResourceKey.create(Registries.ITEM,
            Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, "freddy_fazbow"));
    public static final Item FREDDY_FAZBOW = Registry.register(BuiltInRegistries.ITEM,
            FREDDY_FAZBOW_KEY, new BowItem(new Item.Properties().setId(FREDDY_FAZBOW_KEY).durability(1000)));

    public class CustomBowItem extends BowItem {
        public CustomBowItem(Properties properties) {
            super(properties);
        }
        @Override
        protected void shootProjectile(LivingEntity shooter, Projectile projectile, int index, float velocity, float inaccuracy, float angle, @Nullable LivingEntity target) {
            super.shootProjectile(shooter, projectile, index, velocity, inaccuracy, angle, target);
            projectile.addTag("freddy_fazarrow");
            //tags the arrow shot from freddy fazbow
        }
    }



    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Voidmusic.MOD_ID, name)))));
    }
    //above is "the helper method"

    public static void registerModItems() {
        Voidmusic.LOGGER.info("Registering Mod Items for " + Voidmusic.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(PATHOLOGICAL_FACADE_MUSIC_DISC);
            output.accept(BIRDBRAIN_MUSIC_DISC);
            output.accept(ANAMANAGUCHI_MUSIC_DISC);
            output.accept(REVENGE_MUSIC_DISC);
            output.accept(FNAF2_MUSIC_DISC);
            output.accept(GORON_RACE_MUSIC_DISC);
            output.accept(COURTYARD_CHILL_MUSIC_DISC);
            output.accept(FREDDY_FAZBOW);
        });
    //adds it to the creative inventory
    }
}
