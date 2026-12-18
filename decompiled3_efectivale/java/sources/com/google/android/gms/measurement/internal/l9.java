package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class l9 implements zzeq {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f8418a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ u9 f8419b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l9(u9 u9Var, String str) {
        this.f8419b = u9Var;
        this.f8418a = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzeq
    public final void a(String str, int i6, Throwable th, byte[] bArr, Map map) {
        this.f8419b.p(i6, th, bArr, this.f8418a);
    }
}
