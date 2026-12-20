package com.google.common.cache;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.logging.Level;

/* JADX INFO: compiled from: LocalCache.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f20674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LocalCache.k f20676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f20677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LocalCache.l f20678e;

    public f(LocalCache.l lVar, Object obj, int i10, LocalCache.k kVar, ListenableFuture listenableFuture) {
        this.f20678e = lVar;
        this.f20674a = obj;
        this.f20675b = i10;
        this.f20676c = kVar;
        this.f20677d = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocalCache.k kVar = this.f20676c;
        try {
            this.f20678e.h(this.f20674a, this.f20675b, kVar, this.f20677d);
        } catch (Throwable th) {
            LocalCache.f20559w.log(Level.WARNING, "Exception thrown during refresh", th);
            kVar.f20610b.o(th);
        }
    }
}
