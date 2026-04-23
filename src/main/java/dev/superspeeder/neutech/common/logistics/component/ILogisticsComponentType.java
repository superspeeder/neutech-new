package dev.superspeeder.neutech.common.logistics.component;

/**
 * A component that can be placed as part of the logistics system.
 *
 */
public interface ILogisticsComponentType<T extends ILogisticsComponent> {
    int cableRoutingMask();
}
