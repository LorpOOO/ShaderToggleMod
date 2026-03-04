package net.lorp.shadertoggle;

import net.irisshaders.iris.api.v0.IrisApi;

public class ShaderController {

    public static void setShaders(boolean enabled) {

        IrisApi iris = IrisApi.getInstance();

        iris.getConfig().setShadersEnabled(enabled);
        iris.getConfig().save();
        iris.reload();
    }
}