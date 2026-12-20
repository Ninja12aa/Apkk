package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
enum Functions$IdentityFunction implements g<Object, Object> {
    INSTANCE;

    @Override // com.google.common.base.g
    public Object apply(Object obj) {
        return obj;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
