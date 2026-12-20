package com.google.common.hash;

/* JADX INFO: compiled from: AbstractHashFunction.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements h {
    public final <T> g b(T t10, f<? super T> fVar) {
        c cVarA = a();
        fVar.funnel(t10, cVarA);
        return cVarA.d();
    }
}
