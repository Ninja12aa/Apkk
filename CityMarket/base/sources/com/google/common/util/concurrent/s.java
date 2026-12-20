package com.google.common.util.concurrent;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Future f21080a;

    public s(Future future) {
        this.f21080a = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21080a.cancel(false);
    }
}
