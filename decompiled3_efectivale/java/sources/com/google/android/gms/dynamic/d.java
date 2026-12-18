package com.google.android.gms.dynamic;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements zah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f7605a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f7606b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, Bundle bundle) {
        this.f7606b = aVar;
        this.f7605a = bundle;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int b() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void c(LifecycleDelegate lifecycleDelegate) {
        LifecycleDelegate lifecycleDelegate2;
        lifecycleDelegate2 = this.f7606b.f7599a;
        lifecycleDelegate2.b(this.f7605a);
    }
}
