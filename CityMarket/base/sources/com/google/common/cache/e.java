package com.google.common.cache;

/* JADX INFO: compiled from: LocalCache.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements com.google.common.base.g<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocalCache.k f20673a;

    public e(LocalCache.k kVar) {
        this.f20673a = kVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.base.g
    public final Object apply(Object obj) {
        this.f20673a.f20610b.n((V) obj);
        return obj;
    }
}
