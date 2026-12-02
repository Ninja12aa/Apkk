package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
