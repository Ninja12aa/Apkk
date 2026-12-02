package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z extends f2.l {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b0 f7314a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, Looper looper) {
        super(looper);
        this.f7314a = b0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 1) {
            if (i6 != 2) {
                Log.w("GoogleApiClientImpl", "Unknown message id: " + i6);
                return;
            }
            b0.o(this.f7314a);
            return;
        }
        b0.p(this.f7314a);
    }
}
