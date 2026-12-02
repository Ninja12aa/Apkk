package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    final int f7000a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.tasks.d f7001b = new com.google.android.gms.tasks.d();

    /* renamed from: c, reason: collision with root package name */
    final int f7002c;

    /* renamed from: d, reason: collision with root package name */
    final Bundle f7003d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(int i6, int i7, Bundle bundle) {
        this.f7000a = i6;
        this.f7002c = i7;
        this.f7003d = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(s sVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(this);
            String valueOf2 = String.valueOf(sVar);
            new StringBuilder(valueOf.length() + 14 + valueOf2.length());
        }
        this.f7001b.b(sVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(this);
            String valueOf2 = String.valueOf(obj);
            new StringBuilder(valueOf.length() + 16 + valueOf2.length());
        }
        this.f7001b.c(obj);
    }

    public final String toString() {
        int i6 = this.f7002c;
        int i7 = this.f7000a;
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i6);
        sb.append(" id=");
        sb.append(i7);
        sb.append(" oneWay=");
        sb.append(b());
        sb.append("}");
        return sb.toString();
    }
}
