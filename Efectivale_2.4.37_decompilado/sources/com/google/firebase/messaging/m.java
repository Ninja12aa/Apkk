package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ m f11080b = new m();

    private /* synthetic */ m() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
