package dev.denismasterherobrine.sablecontraptionsfixclient;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(value = SableContraptionsFixClient.MODID, dist = Dist.CLIENT)
public class SableContraptionsFixClient {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "sablecontraptionsfixclient";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
}
