package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8022b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ long f8023e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ z1 f8024f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(z1 z1Var, String str, long j6) {
        this.f8024f = z1Var;
        this.f8022b = str;
        this.f8023e = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1.i(this.f8024f, this.f8022b, this.f8023e);
    }
}
