package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a0 extends r1.m {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f7114a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(b0 b0Var) {
        this.f7114a = new WeakReference(b0Var);
    }

    @Override // r1.m
    public final void a() {
        b0 b0Var = (b0) this.f7114a.get();
        if (b0Var == null) {
            return;
        }
        b0.o(b0Var);
    }
}
