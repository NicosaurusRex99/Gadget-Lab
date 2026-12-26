package nicusha.gadget_lab.client;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
import nicusha.gadget_lab.GadgetLab;
import nicusha.gadget_lab.events.PocketWatchEvent;
import nicusha.gadget_lab.registry.BlockRegistry;
import nicusha.gadget_lab.registry.EntityRegistry;

@Mod(value = GadgetLab.MODID, dist = Dist.CLIENT)
public class GadgetLabClient {
    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(GadgetLab.MODID);
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(GadgetLab.MODID);

    static {
        BLOCK_ENTITY_RENDERERS.registerRenderer(BlockRegistry.PEDESTAL, PedestalBlockRenderer::new);
        ENTITY_RENDERERS.registerRenderer(EntityRegistry.SMOKE_BOMB, ThrownItemRenderer::new);
    }

    public GadgetLabClient(IEventBus bus) {
        BLOCK_ENTITY_RENDERERS.register(bus);
        ENTITY_RENDERERS.register(bus);
        NeoForge.EVENT_BUS.register(PocketWatchEvent.class);
    }
}
