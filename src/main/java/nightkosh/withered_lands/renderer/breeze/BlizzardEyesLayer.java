package nightkosh.withered_lands.renderer.breeze;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.BreezeRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import nightkosh.withered_lands.core.WLTextures;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class BlizzardEyesLayer extends ABreezeEyesLayer {

    private static final RenderType BLIZZARD_EYES = RenderTypes.breezeEyes(WLTextures.BREEZE_BLIZZARD_EYES);

    public BlizzardEyesLayer(RenderLayerParent<BreezeRenderState, EntityModel<BreezeRenderState>> renderer, EntityModelSet modelSet) {
        super(renderer, modelSet);
    }

    protected RenderType getRenderType() {
        return BLIZZARD_EYES;
    }

}
