package org.jokbit.insconfigjs.insconfig;

import com.mojang.logging.LogUtils;
import org.jokbit.api.InsConfigApi;
import org.slf4j.Logger;

import java.util.Objects;

public class InsConfigHelper {

    private static final Logger LOGGER = LogUtils.getLogger();

    public static void insconfig(String group) {
        if (Objects.isNull(group)) {
            LOGGER.warn("group is null!");
            return;
        }
        LOGGER.info("insconfig InsConfigApi start group: {}", group);
        InsConfigApi.insconfig(group);
        LOGGER.info("insconfig send finish=====");
    }
}
