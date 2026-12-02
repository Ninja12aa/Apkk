package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
import t1.c0;
import t1.d0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f7466a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ v(w wVar, d0 d0Var) {
        this.f7466a = wVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        int i6 = message.what;
        if (i6 == 0) {
            hashMap = this.f7466a.f7467f;
            synchronized (hashMap) {
                try {
                    c0 c0Var = (c0) message.obj;
                    hashMap2 = this.f7466a.f7467f;
                    u uVar = (u) hashMap2.get(c0Var);
                    if (uVar != null && uVar.i()) {
                        if (uVar.j()) {
                            uVar.g("GmsClientSupervisor");
                        }
                        hashMap3 = this.f7466a.f7467f;
                        hashMap3.remove(c0Var);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i6 == 1) {
            hashMap4 = this.f7466a.f7467f;
            synchronized (hashMap4) {
                try {
                    c0 c0Var2 = (c0) message.obj;
                    hashMap5 = this.f7466a.f7467f;
                    u uVar2 = (u) hashMap5.get(c0Var2);
                    if (uVar2 != null && uVar2.a() == 3) {
                        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(c0Var2), new Exception());
                        ComponentName b7 = uVar2.b();
                        if (b7 == null) {
                            b7 = c0Var2.a();
                        }
                        if (b7 == null) {
                            String c7 = c0Var2.c();
                            t1.e.m(c7);
                            b7 = new ComponentName(c7, "unknown");
                        }
                        uVar2.onServiceDisconnected(b7);
                    }
                } finally {
                }
            }
            return true;
        }
        return false;
    }
}
