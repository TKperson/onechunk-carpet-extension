package com.birblett.util;

import java.util.HashMap;
import java.util.function.BooleanSupplier;

public class ConditionallyEmptyHashmap<K, V> extends HashMap<K, V> {

    private final BooleanSupplier condition;

    public ConditionallyEmptyHashmap(BooleanSupplier condition) {
        this.condition = condition;
        super();
    }

    @Override
    public V get(Object key) {
        return this.condition.getAsBoolean() ? null : super.get(key);
    }

}
