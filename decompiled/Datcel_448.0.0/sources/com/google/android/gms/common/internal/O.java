package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class O implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f10134a;

    public /* synthetic */ O(P p9) {
        Objects.requireNonNull(p9);
        this.f10134a = p9;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            P p9 = this.f10134a;
            synchronized (p9.f10135d) {
                try {
                    M m = (M) message.obj;
                    N n2 = (N) p9.f10135d.get(m);
                    if (n2 != null && n2.f10127a.isEmpty()) {
                        if (n2.f10129c) {
                            M m2 = n2.f10131e;
                            P p10 = n2.f10133t;
                            p10.f10137f.removeMessages(1, m2);
                            p10.f10138g.b(p10.f10136e, n2);
                            n2.f10129c = false;
                            n2.f10128b = 2;
                        }
                        p9.f10135d.remove(m);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i9 != 1) {
            return false;
        }
        P p11 = this.f10134a;
        synchronized (p11.f10135d) {
            try {
                M m8 = (M) message.obj;
                N n5 = (N) p11.f10135d.get(m8);
                if (n5 != null && n5.f10128b == 3) {
                    String valueOf = String.valueOf(m8);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = n5.f10132f;
                    if (componentName == null) {
                        componentName = m8.f10125c;
                    }
                    if (componentName == null) {
                        String str = m8.f10124b;
                        D.g(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    n5.onServiceDisconnected(componentName);
                }
            } finally {
            }
        }
        return true;
    }
}
