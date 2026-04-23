package dev.superspeeder.neutech.client.render.blockentity.utils;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class ModularRenderState extends BlockEntityRenderState {
    public Object[] fields;

    // This function isn't all that safe. If the field isn't of the expected type, this will fail.
    @SuppressWarnings("unchecked")
    public <T> T get(int index) {
        return (T) fields[index];
    }

    // Never set a field to an invalid type.
    public void set(int index, Object value) {
        fields[index] = value;
    }

    public boolean validate(Layout layout) {
        int index = 0;
        for (var field : layout.elements) {
            if (!field.getLeft().isAssignableFrom(fields[index].getClass())) {
                return false;
            }

            index++;
        }
        return true;
    }

    public static class Layout {
        private int                               nextId   = 0;
        private List<Pair<Class<?>, Supplier<?>>> elements = new ArrayList<>();

        public <T> int addField(Class<T> clazz, T defaultValue) {
            elements.add(Pair.of(clazz, () -> defaultValue));
            return nextId++;
        }

        public <T> int addField(Class<T> clazz, Supplier<T> defaultValueFactory) {
            elements.add(Pair.of(clazz, defaultValueFactory));
            return nextId++;
        }

        public ModularRenderState createState() {
            ModularRenderState state = new ModularRenderState();
            state.fields = new Object[elements.size()];
            int index = 0;
            for (var field : elements) {
                state.fields[index++] = field.getRight().get();
            }

            return state;
        }
    }
}
