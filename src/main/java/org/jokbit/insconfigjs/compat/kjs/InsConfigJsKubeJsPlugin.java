package org.jokbit.insconfigjs.compat.kjs;


import com.mojang.logging.LogUtils;
import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import org.slf4j.Logger;

public class InsConfigJsKubeJsPlugin extends KubeJSPlugin {

    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void registerBindings(BindingsEvent event) {
        event.add("InsConfigurer", new InsConfigJsBindings());
    }
}
