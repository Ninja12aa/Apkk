package com.google.common.base;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<A, B> implements g<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20522a;

    public d() {
        this(true);
    }

    public d(boolean z10) {
        this.f20522a = z10;
    }

    public abstract String a(Object obj);

    @Override // com.google.common.base.g
    @Deprecated
    public final B apply(A a10) {
        if (!this.f20522a) {
            return (B) a(a10);
        }
        if (a10 == null) {
            return null;
        }
        B b10 = (B) a(a10);
        b10.getClass();
        return b10;
    }
}
