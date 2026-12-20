package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
enum Functions$ToStringFunction implements g<Object, String> {
    INSTANCE;

    @Override // com.google.common.base.g
    public String apply(Object obj) {
        obj.getClass();
        return obj.toString();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }
}
