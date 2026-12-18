package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ m f11090b = new m();

    private /* synthetic */ m() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
