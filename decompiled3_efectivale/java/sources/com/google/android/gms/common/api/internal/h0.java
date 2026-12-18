package com.google.android.gms.common.api.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class h0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7217b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ k0 f7218e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(k0 k0Var, int i6) {
        this.f7218e = k0Var;
        this.f7217b = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7218e.h(this.f7217b);
    }
}
