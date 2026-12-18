package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d extends g2.e {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f6978a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, Looper looper) {
        super(looper);
        this.f6978a = bVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        b.d(this.f6978a, message);
    }
}
