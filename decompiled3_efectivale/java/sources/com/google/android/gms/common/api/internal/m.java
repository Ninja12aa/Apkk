package com.google.android.gms.common.api.internal;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f7244b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(w wVar) {
        this.f7244b = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.b bVar;
        Context context;
        w wVar = this.f7244b;
        bVar = wVar.f7289d;
        context = wVar.f7288c;
        bVar.a(context);
    }
}
