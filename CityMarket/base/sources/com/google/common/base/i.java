package com.google.common.base;

/* JADX INFO: compiled from: Joiner.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f20527c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, j jVar2, String str) {
        super(jVar2, null);
        this.f20527c = jVar;
        this.f20526b = str;
    }

    @Override // com.google.common.base.j
    public final CharSequence c(Object obj) {
        return obj == null ? this.f20526b : this.f20527c.c(obj);
    }
}
