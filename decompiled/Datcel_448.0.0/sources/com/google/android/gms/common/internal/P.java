package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import com.google.android.gms.internal.common.zzg;
import java.util.HashMap;
import java.util.concurrent.Executor;
import u3.C1283b;

/* loaded from: classes.dex */
public final class P extends AbstractC0577l {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f10135d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Context f10136e;

    /* renamed from: f, reason: collision with root package name */
    public volatile zzg f10137f;

    /* renamed from: g, reason: collision with root package name */
    public final A3.b f10138g;

    /* renamed from: h, reason: collision with root package name */
    public final long f10139h;

    /* renamed from: i, reason: collision with root package name */
    public final long f10140i;

    public P(Context context, Looper looper) {
        O o8 = new O(this);
        this.f10136e = context.getApplicationContext();
        this.f10137f = new zzg(looper, o8);
        this.f10138g = A3.b.a();
        this.f10139h = 5000L;
        this.f10140i = 300000L;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0577l
    public final C1283b b(M m, ServiceConnection serviceConnection, String str, Executor executor) {
        HashMap hashMap = this.f10135d;
        synchronized (hashMap) {
            try {
                N n2 = (N) hashMap.get(m);
                C1283b c1283b = null;
                if (executor == null) {
                    executor = null;
                }
                if (n2 == null) {
                    n2 = new N(this, m);
                    n2.f10127a.put(serviceConnection, serviceConnection);
                    c1283b = n2.a(str, executor);
                    hashMap.put(m, n2);
                } else {
                    this.f10137f.removeMessages(0, m);
                    if (n2.f10127a.containsKey(serviceConnection)) {
                        String m2 = m.toString();
                        StringBuilder sb = new StringBuilder(m2.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(m2);
                        throw new IllegalStateException(sb.toString());
                    }
                    n2.f10127a.put(serviceConnection, serviceConnection);
                    int i9 = n2.f10128b;
                    if (i9 == 1) {
                        serviceConnection.onServiceConnected(n2.f10132f, n2.f10130d);
                    } else if (i9 == 2) {
                        c1283b = n2.a(str, executor);
                    }
                }
                if (n2.f10129c) {
                    return C1283b.f16530e;
                }
                if (c1283b == null) {
                    c1283b = new C1283b(-1);
                }
                return c1283b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0577l
    public final void c(M m, ServiceConnection serviceConnection) {
        D.h(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f10135d;
        synchronized (hashMap) {
            try {
                N n2 = (N) hashMap.get(m);
                if (n2 == null) {
                    String m2 = m.toString();
                    StringBuilder sb = new StringBuilder(m2.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(m2);
                    throw new IllegalStateException(sb.toString());
                }
                if (!n2.f10127a.containsKey(serviceConnection)) {
                    String m8 = m.toString();
                    StringBuilder sb2 = new StringBuilder(m8.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(m8);
                    throw new IllegalStateException(sb2.toString());
                }
                n2.f10127a.remove(serviceConnection);
                if (n2.f10127a.isEmpty()) {
                    this.f10137f.sendMessageDelayed(this.f10137f.obtainMessage(0, m), this.f10139h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
