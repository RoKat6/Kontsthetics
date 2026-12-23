package ivory.kontsthetics.common.item;

import ivory.kontsthetics.common.fluid.ModFluids;
import ivory.kontsthetics.common.item.custom.*;
import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.sound.ModSounds;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {

    //region//Engineer's Pickaxe
    public static Item ENGINEER_PICKAXE = registerItem("engineer_pickaxe", new EngineersPickaxeItem(ToolMaterials.NETHERITE, 1, -2.5f, new FabricItemSettings().fireproof().maxCount(1).rarity(Rarity.RARE)));

    public static Item INCOMPLETE_ENGINEER_PICKAXE_1 = registerItem("incomplete_engineer_pickaxe_1", new Item(new FabricItemSettings().fireproof().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static Item INCOMPLETE_ENGINEER_PICKAXE_2 = registerItem("incomplete_engineer_pickaxe_2", new Item(new FabricItemSettings().fireproof().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static Item INCOMPLETE_ENGINEER_PICKAXE_3 = registerItem("incomplete_engineer_pickaxe_3", new Item(new FabricItemSettings().fireproof().maxCount(1).rarity(Rarity.UNCOMMON)));
    //endregion


    public static Item COMMAND_CORE = registerItem("command_core", new Item(new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));

    public static Item INCOMPLETE_PROTOTYPE = registerItem("incomplete_prototype", new Item(new FabricItemSettings().maxCount(1).rarity(Rarity.UNCOMMON)));

    public static Item PROTOTYPE = registerItem("prototype", new PrototypeItem(new FabricItemSettings().maxCount(1).rarity(Rarity.RARE)));
    public static Item BROKEN_PROTOTYPE = registerItem("broken_prototype", new BrokenPrototypeItem(new FabricItemSettings().maxCount(1).rarity(Rarity.RARE)));

    public static Item ENGINEERS_MUSIC_DISC = registerItem("engineers_music_disc", new MusicDiscItem(7, ModSounds.ENGINEERS_DISC, new FabricItemSettings().maxCount(1).rarity(Rarity.RARE), 103));

    public static Item APPARATUS = registerItem("apparatus", new Item(new FabricItemSettings()));

    //region//Crafting Items
    public static final Item BOTTLED_BORDER_REMNANT = registerItem("bottled_border_remnant", new Item(new FabricItemSettings().maxCount(16).rarity(Rarity.UNCOMMON)));
    public static final Item COMMAND_SCRAP = registerItem("command_scrap", new CommandScrapItem(new FabricItemSettings()));
    public static final Item ENGINEER_ALLOY = registerItem("engineer_alloy", new Item(new FabricItemSettings().rarity(Rarity.UNCOMMON)));
    public static final Item FERROZITE = registerItem("ferrozite", new FerroziteItem(new FabricItemSettings().rarity(Rarity.UNCOMMON)));
    //endregion

    public static final Item LIQUID_EXPERIENCE_BUCKET = registerItem("liquid_experience_bucket", new LiquidExperienceBucketItem(ModFluids.LIQUID_EXPERIENCE_STILL, new FabricItemSettings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item GAUNTLET_STAND = registerItem("gauntlet_stand", new GauntletStandItem(new FabricItemSettings().maxCount(16)));
    public static final Item DISPLACER = registerItem("displacer", new DisplacerItem(new FabricItemSettings().maxCount(1)));
    public static final Item SOULTOMB = registerItem("soultomb", new SoultombItem(new FabricItemSettings().maxCount(1)));
    public static final Item SPLASH_MILK = registerItem("splash_milk", new SplashMilkItem(new FabricItemSettings().maxCount(16)));
    public static final Item CLOAKER = registerItem("cloaker", new CloakerItem(new FabricItemSettings().maxCount(16).rarity(Rarity.UNCOMMON)));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Kontsthetics.MOD_ID, name), item);
    }


    public static void registerModItems() {
        Kontsthetics.LOGGER.debug("Registering Mod Items for " + Kontsthetics.MOD_ID);
    }
}