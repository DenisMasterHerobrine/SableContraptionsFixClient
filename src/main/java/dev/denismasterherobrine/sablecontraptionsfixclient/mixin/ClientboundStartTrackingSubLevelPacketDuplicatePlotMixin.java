package dev.denismasterherobrine.sablecontraptionsfixclient.mixin;

import dev.ryanhcode.sable.api.sublevel.ClientSubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.network.packets.tcp.ClientboundStartTrackingSubLevelPacket;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.UUID;

@Mixin(value = ClientboundStartTrackingSubLevelPacket.class, remap = false)
public abstract class ClientboundStartTrackingSubLevelPacketDuplicatePlotMixin {
    /**
     * Sable can send a start-tracking packet for a plot that the client still has loaded.
     * Reusing the same UUID keeps the render object alive; replacing a different UUID clears
     * the stale ghost before vanilla Sable allocates the new client sub-level.
     *
     * @author DenisMasterHerobrine
     * @reason Prevent "Plot already exists" disconnects caused by duplicate tracking starts.
     */
    @Redirect(method = "handle", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/ClientSubLevelContainer;allocateSubLevel(Ljava/util/UUID;IILdev/ryanhcode/sable/companion/math/Pose3d;)Ldev/ryanhcode/sable/sublevel/SubLevel;"))
    private SubLevel sablecontraptionsfix$reuseOrReplaceDuplicatePlot(final ClientSubLevelContainer container,
                                                                      final UUID subLevelId,
                                                                      final int plotX,
                                                                      final int plotZ,
                                                                      final Pose3d pose) {
        final SubLevel existing = container.getSubLevel(plotX, plotZ);
        if (existing == null) {
            return container.allocateSubLevel(subLevelId, plotX, plotZ, pose);
        }

        if (existing instanceof ClientSubLevel && subLevelId.equals(existing.getUniqueId())) {
            return existing;
        }

        container.removeSubLevel(plotX, plotZ, SubLevelRemovalReason.REMOVED);
        return container.allocateSubLevel(subLevelId, plotX, plotZ, pose);
    }
}
