package com.drowningfish233.reveriegear.datagen;

import com.drowningfish233.reveriegear.ReverieGear;
import com.drowningfish233.reveriegear.registry.RFItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends IntrinsicHolderTagsProvider<Item> {

    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, Registries.ITEM, lookupProvider, item -> item.builtInRegistryHolder().key(), ReverieGear.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "armors")))
                .add(
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.SUMMONER_HELMET.gearItem(),
                        RFItems.SUMMONER_CHESTPLATE.gearItem(),
                        RFItems.SUMMONER_LEGGINGS.gearItem(),
                        RFItems.SUMMONER_BOOTS.gearItem(),
                        RFItems.MONK_HELMET.gearItem(),
                        RFItems.MONK_CHESTPLATE.gearItem(),
                        RFItems.MONK_LEGGINGS.gearItem(),
                        RFItems.MONK_BOOTS.gearItem(),
                        RFItems.RANGER_HELMET.gearItem(),
                        RFItems.RANGER_CHESTPLATE.gearItem(),
                        RFItems.RANGER_LEGGINGS.gearItem(),
                        RFItems.RANGER_BOOTS.gearItem(),
                        RFItems.TRAVELER_HELMET.gearItem(),
                        RFItems.TRAVELER_CHESTPLATE.gearItem(),
                        RFItems.TRAVELER_LEGGINGS.gearItem(),
                        RFItems.TRAVELER_BOOTS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "enchantables")))
                .add(
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.CANE.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools")))
                .add(
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.CURSED_BOW.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.CANE.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/bow")))
                .add(
                        RFItems.CURSED_BOW.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/bows")))
                .add(
                        RFItems.CURSED_BOW.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/melee_weapon")))
                .add(
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/mining_tool")))
                .add(
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/pickaxes")))
                .add(
                        RFItems.BRONTES.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/ranged_weapon")))
                .add(
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/staff")))
                .add(
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "tools/swords")))
                .add(
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.GALE_SPINNER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("cataclysm", "brontes")))
                .add(
                        RFItems.BRONTES.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("cataclysm", "explosion_immune_item")))
                .add(
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAME_BULWARK.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.VOID_ASSAULT_SHOULDER_WEAPON.gearItem(),
                        RFItems.CURSED_BOW.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("curios", "spellbook")))
                .add(
                        RFItems.SPELL_BOOK.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("farmersdelight", "tools/knives")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("irons_spellbooks", "staff")))
                .add(
                        RFItems.STAFF.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "enchantable/axe")))
                .add(
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "enchantable/knife")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "enchantable/melee")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "enchantable/shield")))
                .add(
                        RFItems.GREATSWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "enchantable/weapon")))
                .add(
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("lodestone", "weapon")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/animated")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/ascension")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/capacitor")))
                .add(
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/durability")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/haunted")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/rebound")))
                .add(
                        RFItems.FURIOSO.gearItem(),
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/replenishing")))
                .add(
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/spirit_plunder")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "enchantable/vanishing")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "hidden_items/black_crystal")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "hidden_items/result_only")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "hidden_items/void")))
                .add(
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "magic_capable_weapon")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "scythe")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "soul_shatter_capable_weapon")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "soulhunters_treasure")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "soulwoven_pouch_efficient")))
                .add(
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MAGIC_SCYTHE.gearItem(),
                        RFItems.DELIVERANCE_SCYTHE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("malum", "staff")))
                .add(
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "axes")))
                .add(
                        RFItems.WEIGHT_OF_WORLDS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "breaks_decorated_pots")))
                .add(
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "cluster_max_harvestables")))
                .add(
                        RFItems.BRONTES.gearItem(),
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/armor")))
                .add(
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.SUMMONER_HELMET.gearItem(),
                        RFItems.SUMMONER_CHESTPLATE.gearItem(),
                        RFItems.SUMMONER_LEGGINGS.gearItem(),
                        RFItems.SUMMONER_BOOTS.gearItem(),
                        RFItems.MONK_HELMET.gearItem(),
                        RFItems.MONK_CHESTPLATE.gearItem(),
                        RFItems.MONK_LEGGINGS.gearItem(),
                        RFItems.MONK_BOOTS.gearItem(),
                        RFItems.RANGER_HELMET.gearItem(),
                        RFItems.RANGER_CHESTPLATE.gearItem(),
                        RFItems.RANGER_LEGGINGS.gearItem(),
                        RFItems.RANGER_BOOTS.gearItem(),
                        RFItems.TRAVELER_HELMET.gearItem(),
                        RFItems.TRAVELER_CHESTPLATE.gearItem(),
                        RFItems.TRAVELER_LEGGINGS.gearItem(),
                        RFItems.TRAVELER_BOOTS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/bow")))
                .add(
                        RFItems.SEEKING_BOW.gearItem(),
                        RFItems.CURSED_BOW.gearItem(),
                        RFItems.VOID_ASSAULT_SHOULDER_WEAPON.gearItem(),
                        RFItems.INCINERATOR.gearItem()
                )
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "cursed_bow"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "wrath_of_the_desert"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "laser_gatling"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "the_incinerator"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "void_assault_shoulder_weapon"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("cataclysm", "wither_assault_shoulder_weapon"))
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/chest_armor")))
                .add(
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.SUMMONER_CHESTPLATE.gearItem(),
                        RFItems.MONK_CHESTPLATE.gearItem(),
                        RFItems.RANGER_CHESTPLATE.gearItem(),
                        RFItems.TRAVELER_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/crossbow")))
                .add(
                        RFItems.AUTOLOADER_CROSSBOW.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/durability")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.SUMMONER_HELMET.gearItem(),
                        RFItems.SUMMONER_CHESTPLATE.gearItem(),
                        RFItems.SUMMONER_LEGGINGS.gearItem(),
                        RFItems.SUMMONER_BOOTS.gearItem(),
                        RFItems.MONK_HELMET.gearItem(),
                        RFItems.MONK_CHESTPLATE.gearItem(),
                        RFItems.MONK_LEGGINGS.gearItem(),
                        RFItems.MONK_BOOTS.gearItem(),
                        RFItems.RANGER_HELMET.gearItem(),
                        RFItems.RANGER_CHESTPLATE.gearItem(),
                        RFItems.RANGER_LEGGINGS.gearItem(),
                        RFItems.RANGER_BOOTS.gearItem(),
                        RFItems.TRAVELER_HELMET.gearItem(),
                        RFItems.TRAVELER_CHESTPLATE.gearItem(),
                        RFItems.TRAVELER_LEGGINGS.gearItem(),
                        RFItems.TRAVELER_BOOTS.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.CANE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/equippable")))
                .add(
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.SUMMONER_HELMET.gearItem(),
                        RFItems.SUMMONER_CHESTPLATE.gearItem(),
                        RFItems.SUMMONER_LEGGINGS.gearItem(),
                        RFItems.SUMMONER_BOOTS.gearItem(),
                        RFItems.MONK_HELMET.gearItem(),
                        RFItems.MONK_CHESTPLATE.gearItem(),
                        RFItems.MONK_LEGGINGS.gearItem(),
                        RFItems.MONK_BOOTS.gearItem(),
                        RFItems.RANGER_HELMET.gearItem(),
                        RFItems.RANGER_CHESTPLATE.gearItem(),
                        RFItems.RANGER_LEGGINGS.gearItem(),
                        RFItems.RANGER_BOOTS.gearItem(),
                        RFItems.TRAVELER_HELMET.gearItem(),
                        RFItems.TRAVELER_CHESTPLATE.gearItem(),
                        RFItems.TRAVELER_LEGGINGS.gearItem(),
                        RFItems.TRAVELER_BOOTS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/fire_aspect")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/foot_armor")))
                .add(
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.SUMMONER_BOOTS.gearItem(),
                        RFItems.MONK_BOOTS.gearItem(),
                        RFItems.RANGER_BOOTS.gearItem(),
                        RFItems.TRAVELER_BOOTS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/head_armor")))
                .add(
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.SUMMONER_HELMET.gearItem(),
                        RFItems.MONK_HELMET.gearItem(),
                        RFItems.RANGER_HELMET.gearItem(),
                        RFItems.TRAVELER_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/leg_armor")))
                .add(
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.SUMMONER_LEGGINGS.gearItem(),
                        RFItems.MONK_LEGGINGS.gearItem(),
                        RFItems.RANGER_LEGGINGS.gearItem(),
                        RFItems.TRAVELER_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/loot_bonus")))
                .add(
                        RFItems.FURIOSO.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/mining")))
                .add(
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/mining_loot")))
                .add(
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/sharp_weapon")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/sweeping")))
                .add(
                        RFItems.FURIOSO.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/sword")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/vanishing")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.HEAVY_HELMET.gearItem(),
                        RFItems.ROBE_HELMET.gearItem(),
                        RFItems.HEAVY_CHESTPLATE.gearItem(),
                        RFItems.ROBE_CHESTPLATE.gearItem(),
                        RFItems.HEAVY_LEGGINGS.gearItem(),
                        RFItems.ROBE_LEGGINGS.gearItem(),
                        RFItems.HEAVY_BOOTS.gearItem(),
                        RFItems.ROBE_BOOTS.gearItem(),
                        RFItems.MALUM_SCYTHE.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.SUNDERING_ANCHOR.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.HEX_STAFF.gearItem(),
                        RFItems.UNWINDING_CHAOS_STAFF.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.CANE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_HELMET.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_CHESTPLATE.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_LEGGINGS.gearItem(),
                        RFItems.MALIGNANT_STRONGHOLD_BOOTS.gearItem(),
                        RFItems.SOUL_HUNTER_HELMET.gearItem(),
                        RFItems.SOUL_HUNTER_CHESTPLATE.gearItem(),
                        RFItems.SOUL_HUNTER_LEGGINGS.gearItem(),
                        RFItems.SOUL_HUNTER_BOOTS.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem(),
                        RFItems.EROSION_SCEPTER.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "enchantable/weapon")))
                .add(
                        RFItems.TIANSHA_STAR_BLADE.gearItem(),
                        RFItems.STAFF.gearItem(),
                        RFItems.ANNIHILATOR.gearItem(),
                        RFItems.INFERNAL_FORGE.gearItem(),
                        RFItems.ASTRAPE.gearItem(),
                        RFItems.MEAT_SHREDDER.gearItem(),
                        RFItems.AUTOLOADER_CROSSBOW.gearItem(),
                        RFItems.SOUL_SPEAR.gearItem(),
                        RFItems.FLAMBERGE.gearItem(),
                        RFItems.LIGHTNING_SPIKE.gearItem(),
                        RFItems.GREATSWORD.gearItem(),
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.WEIGHT_OF_WORLDS.gearItem(),
                        RFItems.GALE_SPINNER.gearItem(),
                        RFItems.LUNGE_SPEAR.gearItem(),
                        RFItems.BOOMERANG.gearItem(),
                        RFItems.PUMP_CHARGE_SHOTGUN.gearItem(),
                        RFItems.WHIP.gearItem(),
                        RFItems.YOYOS.gearItem(),
                        RFItems.SUMMON_SWORD.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "pickaxes")))
                .add(
                        RFItems.BRONTES.gearItem(),
                        RFItems.WIDE_EXCAVATOR.gearItem(),
                        RFItems.MODE_PICKAXE.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "spears")))
                .add(
                        RFItems.LUNGE_SPEAR.gearItem()
                )
                .replace(false);

        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("minecraft", "swords")))
                .add(
                        RFItems.INCINERATOR.gearItem(),
                        RFItems.BRONTES.gearItem(),
                        RFItems.CERAUNUS.gearItem(),
                        RFItems.ANCIENT_SPEAR.gearItem(),
                        RFItems.TIDAL_CLAWS.gearItem(),
                        RFItems.FURIOSO.gearItem(),
                        RFItems.TYRVING.gearItem(),
                        RFItems.GALE_SPINNER.gearItem()
                )
                .replace(false);

    }
}
