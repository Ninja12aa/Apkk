package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r0 extends d {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ d.a f7274d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(d.a aVar, Feature[] featureArr, boolean z6, int i6) {
        super(featureArr, z6, i6);
        this.f7274d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.d
    public final void b(Api.AnyClient anyClient, com.google.android.gms.tasks.d dVar) {
        RemoteCall remoteCall;
        remoteCall = this.f7274d.f7168a;
        remoteCall.accept(anyClient, dVar);
    }
}
