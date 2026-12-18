package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class d0 extends f2.l {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e0 f7172a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, Looper looper) {
        super(looper);
        this.f7172a = e0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 1) {
            if (i6 != 2) {
                Log.w("GACStateManager", "Unknown message id: " + i6);
                return;
            }
            throw ((RuntimeException) message.obj);
        }
        ((c0) message.obj).b(this.f7172a);
    }
}
