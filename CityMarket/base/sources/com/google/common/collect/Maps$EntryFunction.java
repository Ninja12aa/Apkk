package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
enum Maps$EntryFunction implements com.google.common.base.g<Map.Entry<?, ?>, Object> {
    KEY { // from class: com.google.common.collect.Maps$EntryFunction.1
        @Override // com.google.common.collect.Maps$EntryFunction, com.google.common.base.g
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getKey();
        }
    },
    VALUE { // from class: com.google.common.collect.Maps$EntryFunction.2
        @Override // com.google.common.collect.Maps$EntryFunction, com.google.common.base.g
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getValue();
        }
    };

    /* synthetic */ Maps$EntryFunction(I i10) {
        this();
    }

    @Override // com.google.common.base.g
    public abstract /* synthetic */ Object apply(Map.Entry<?, ?> entry);
}
