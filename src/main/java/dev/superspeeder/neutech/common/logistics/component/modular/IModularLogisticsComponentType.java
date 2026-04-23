package dev.superspeeder.neutech.common.logistics.component.modular;

import dev.superspeeder.neutech.common.logistics.component.ILogisticsComponent;
import dev.superspeeder.neutech.common.logistics.component.ILogisticsComponentType;
import dev.superspeeder.neutech.common.logistics.component.modular.channel.ModularComponentChannel;

/**
 * Modular logistics components can be upgraded
 */
public interface IModularLogisticsComponentType<T extends ILogisticsComponent> extends ILogisticsComponentType<T> {
    ModularComponentChannel[] getChannels();
}
