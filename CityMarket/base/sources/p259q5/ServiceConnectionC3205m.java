package p259q5;

import F5.h;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;
import p227o5.C3125b;
import p227o5.C3127d;
import p243p5.a;
import p275r5.AbstractC3234c;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;

/* JADX INFO: renamed from: q5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC3205m implements a.f, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentName f35138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f35139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC3189e f35140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f35141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC3207n f35142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IBinder f35143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f35144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f35145j;

    public ServiceConnectionC3205m(@NonNull Context context, @NonNull Looper looper, @NonNull ComponentName componentName, @NonNull InterfaceC3189e interfaceC3189e, @NonNull InterfaceC3207n interfaceC3207n) {
        this(context, looper, null, null, componentName, interfaceC3189e, interfaceC3207n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r6 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private ServiceConnectionC3205m(android.content.Context r2, android.os.Looper r3, java.lang.String r4, java.lang.String r5, android.content.ComponentName r6, p259q5.InterfaceC3189e r7, p259q5.InterfaceC3207n r8) {
        /*
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f35144i = r0
            r0 = 0
            r1.f35145j = r0
            r1.f35139d = r2
            F5.h r2 = new F5.h
            r2.<init>(r3)
            r1.f35141f = r2
            r1.f35140e = r7
            r1.f35142g = r8
            if (r4 == 0) goto L1e
            if (r5 == 0) goto L1e
            if (r6 != 0) goto L27
            r6 = r0
            goto L20
        L1e:
            if (r6 == 0) goto L27
        L20:
            r1.f35136a = r4
            r1.f35137b = r5
            r1.f35138c = r6
            return
        L27:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            java.lang.String r3 = "Must specify either package or component, but not both"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p259q5.ServiceConnectionC3205m.<init>(android.content.Context, android.os.Looper, java.lang.String, java.lang.String, android.content.ComponentName, q5.e, q5.n):void");
    }

    public ServiceConnectionC3205m(@NonNull Context context, @NonNull Looper looper, @NonNull String str, @NonNull String str2, @NonNull InterfaceC3189e interfaceC3189e, @NonNull InterfaceC3207n interfaceC3207n) {
        this(context, looper, str, str2, null, interfaceC3189e, interfaceC3207n);
    }

    @Override // p5.a.f
    public final void a(@NonNull C3188d0 c3188d0) {
    }

    @Override // p5.a.f
    @NonNull
    public final Set<Scope> b() {
        return Collections.emptySet();
    }

    @Override // p5.a.f
    public final void d(@NonNull String str) {
        r();
        this.f35145j = str;
        disconnect();
    }

    @Override // p5.a.f
    public final void disconnect() {
        r();
        s();
        try {
            this.f35139d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f35144i = false;
        this.f35143h = null;
    }

    @Override // p5.a.f
    public final void g(@NonNull String str, @NonNull PrintWriter printWriter) {
    }

    @Override // p5.a.f
    @NonNull
    public final String h() {
        String str = this.f35136a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f35138c;
        C3247p.h(componentName);
        return componentName.getPackageName();
    }

    @Override // p5.a.f
    public final boolean isConnected() {
        r();
        return this.f35143h != null;
    }

    @Override // p5.a.f
    public final boolean isConnecting() {
        r();
        return this.f35144i;
    }

    @Override // p5.a.f
    public final void j(@NonNull AbstractC3234c.InterfaceC0450c interfaceC0450c) {
        r();
        s();
        if (isConnected()) {
            try {
                d("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f35138c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f35136a).setAction(this.f35137b);
            }
            boolean zBindService = this.f35139d.bindService(intent, this, 4225);
            this.f35144i = zBindService;
            if (!zBindService) {
                this.f35143h = null;
                this.f35142g.l(new C3125b(16));
            }
            s();
        } catch (SecurityException e10) {
            this.f35144i = false;
            this.f35143h = null;
            throw e10;
        }
    }

    @Override // p5.a.f
    public final boolean k() {
        return false;
    }

    @Override // p5.a.f
    public final int l() {
        return 0;
    }

    @Override // p5.a.f
    @NonNull
    public final C3127d[] m() {
        return new C3127d[0];
    }

    @Override // p5.a.f
    public final String n() {
        return this.f35145j;
    }

    @Override // p5.a.f
    public final void o(InterfaceC3242k interfaceC3242k, Set<Scope> set) {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull final IBinder iBinder) {
        this.f35141f.post(new Runnable() { // from class: q5.t0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ServiceConnectionC3205m serviceConnectionC3205m = this.f35179a;
                serviceConnectionC3205m.f35144i = false;
                serviceConnectionC3205m.f35143h = iBinder;
                serviceConnectionC3205m.s();
                serviceConnectionC3205m.f35140e.M3(new Bundle());
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
        this.f35141f.post(new Runnable() { // from class: q5.s0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ServiceConnectionC3205m serviceConnectionC3205m = this.f35171a;
                serviceConnectionC3205m.f35144i = false;
                serviceConnectionC3205m.f35143h = null;
                serviceConnectionC3205m.s();
                serviceConnectionC3205m.f35140e.onConnectionSuspended(1);
            }
        });
    }

    @Override // p5.a.f
    @NonNull
    public final Intent p() {
        return new Intent();
    }

    @Override // p5.a.f
    public final boolean q() {
        return false;
    }

    public final void r() {
        if (Thread.currentThread() != this.f35141f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    public final void s() {
        String.valueOf(this.f35143h);
        String.valueOf(this.f35144i);
    }
}
