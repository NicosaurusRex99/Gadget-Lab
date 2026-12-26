package nicusha.gadget_lab.data.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import nicusha.gadget_lab.registry.BlockRegistry;

import java.util.concurrent.CompletableFuture;

import static nicusha.gadget_lab.GadgetLab.MODID;

public class ModBlockTagProvider extends BlockTagsProvider {

    public static final TagKey<Block> VEGETATION = customTag("vegetation");
    public static final TagKey<Block> SAND = commonTag("sands");

    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(VEGETATION)
                .addTags(BlockTags.FLOWERS, BlockTags.CROPS)
                .add(
                        Blocks.SHORT_GRASS.builtInRegistryHolder().key(),
                        Blocks.TALL_GRASS.builtInRegistryHolder().key(),
                        Blocks.DEAD_BUSH.builtInRegistryHolder().key()
                );

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(BlockRegistry.quicksand.key());
        tag(SAND).add(BlockRegistry.quicksand.key());

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                BlockRegistry.unstable_obsidian.key(),
                BlockRegistry.pedestal.key(),
                BlockRegistry.white.key(),
                BlockRegistry.orange.key(),
                BlockRegistry.magenta.key(),
                BlockRegistry.light_blue.key(),
                BlockRegistry.yellow.key(),
                BlockRegistry.light_green.key(),
                BlockRegistry.pink.key(),
                BlockRegistry.gray.key(),
                BlockRegistry.light_gray.key(),
                BlockRegistry.cyan.key(),
                BlockRegistry.purple.key(),
                BlockRegistry.blue.key(),
                BlockRegistry.brown.key(),
                BlockRegistry.green.key(),
                BlockRegistry.red.key(),
                BlockRegistry.black.key()
        );

        for (var entry : BlockRegistry.BLOCKS.getEntries()) {
            Block b = entry.get();
            var key = b.builtInRegistryHolder().key();

            if (b instanceof StairBlock) tag(BlockTags.STAIRS).add(key);
            if (b instanceof SlabBlock) tag(BlockTags.SLABS).add(key);
            if (b instanceof ButtonBlock) tag(BlockTags.BUTTONS).add(key);
            if (b instanceof PressurePlateBlock) tag(BlockTags.PRESSURE_PLATES).add(key);
            if (b instanceof WallBlock) tag(BlockTags.WALLS).add(key);
            if (b instanceof DoorBlock) tag(BlockTags.DOORS).add(key);
            if (b instanceof TrapDoorBlock) tag(BlockTags.TRAPDOORS).add(key);
            if (b instanceof FenceBlock) tag(BlockTags.FENCES).add(key);
            if (b instanceof FenceGateBlock) tag(BlockTags.FENCE_GATES).add(key);
        }
    }

    private static TagKey<Block> commonTag(String name) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", name));
    }

    private static TagKey<Block> minecraftTag(String name) {
        return TagKey.create(Registries.BLOCK, Identifier.withDefaultNamespace(name));
    }

    private static TagKey<Block> customTag(String name) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, name));
    }
}