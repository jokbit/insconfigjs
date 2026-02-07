package org.jokbit.insconfigjs.kjs;

import com.mojang.logging.LogUtils;
import org.jokbit.insconfigjs.insconfig.InsConfigHelper;
import org.slf4j.Logger;

public class InsConfigJsBindings {

    private static final Logger LOGGER = LogUtils.getLogger();

    public void insconfig(String mirror) {
        InsConfigHelper.insconfig(mirror);
    }
}
