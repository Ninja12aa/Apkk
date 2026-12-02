package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
