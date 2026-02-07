package org.jokbit.insconfigjs.insconfig;

import com.mojang.logging.LogUtils;
import org.jokbit.InsConfig.api.InsConfigApi;
import org.slf4j.Logger;

import java.util.Objects;

public class InsConfigHelper {

    private static final Logger LOGGER = LogUtils.getLogger();

    public static void insconfig(String mirror) {
        if (Objects.isNull(mirror)) {
            LOGGER.warn("mirror is null!");
            return;
        }
        InsConfigApi.insconfig(mirror);
    }
}
