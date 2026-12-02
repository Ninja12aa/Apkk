package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m8 implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f8445a;

    /* renamed from: b, reason: collision with root package name */
    private volatile i3 f8446b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ n8 f8447c;

    /* JADX INFO: Access modifiers changed from: protected */
    public m8(n8 n8Var) {
        this.f8447c = n8Var;
    }

    public final void b(Intent intent) {
        m8 m8Var;
        this.f8447c.h();
        Context f6 = this.f8447c.f8546a.f();
        z1.a b7 = z1.a.b();
        synchronized (this) {
            try {
                if (this.f8445a) {
                    this.f8447c.f8546a.b().v().a("Connection attempt already in progress");
                    return;
                }
                this.f8447c.f8546a.b().v().a("Using local app measurement service");
                this.f8445a = true;
                m8Var = this.f8447c.f8488c;
                b7.a(f6, intent, m8Var, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        this.f8447c.h();
        Context f6 = this.f8447c.f8546a.f();
        synchronized (this) {
            try {
                if (this.f8445a) {
                    this.f8447c.f8546a.b().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.f8446b != null && (this.f8446b.g() || this.f8446b.a())) {
                    this.f8447c.f8546a.b().v().a("Already awaiting connection attempt");
                    return;
                }
                this.f8446b = new i3(f6, Looper.getMainLooper(), this, this);
                this.f8447c.f8546a.b().v().a("Connecting to remote service");
                this.f8445a = true;
                t1.e.m(this.f8446b);
                this.f8446b.v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.f8446b != null && (this.f8446b.a() || this.f8446b.g())) {
            this.f8446b.j();
        }
        this.f8446b = null;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        t1.e.f("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                t1.e.m(this.f8446b);
                this.f8447c.f8546a.a().z(new j8(this, (zzee) this.f8446b.I()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f8446b = null;
                this.f8445a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        t1.e.f("MeasurementServiceConnection.onConnectionFailed");
        m3 E = this.f8447c.f8546a.E();
        if (E != null) {
            E.w().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f8445a = false;
            this.f8446b = null;
        }
        this.f8447c.f8546a.a().z(new l8(this));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        t1.e.f("MeasurementServiceConnection.onConnectionSuspended");
        this.f8447c.f8546a.b().q().a("Service connection suspended");
        this.f8447c.f8546a.a().z(new k8(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m8 m8Var;
        zzee c3Var;
        t1.e.f("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f8445a = false;
                this.f8447c.f8546a.b().r().a("Service connected with null binder");
                return;
            }
            zzee zzeeVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    if (queryLocalInterface instanceof zzee) {
                        c3Var = (zzee) queryLocalInterface;
                    } else {
                        c3Var = new c3(iBinder);
                    }
                    zzeeVar = c3Var;
                    this.f8447c.f8546a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.f8447c.f8546a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f8447c.f8546a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (zzeeVar == null) {
                this.f8445a = false;
                try {
                    z1.a b7 = z1.a.b();
                    Context f6 = this.f8447c.f8546a.f();
                    m8Var = this.f8447c.f8488c;
                    b7.c(f6, m8Var);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f8447c.f8546a.a().z(new h8(this, zzeeVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        t1.e.f("MeasurementServiceConnection.onServiceDisconnected");
        this.f8447c.f8546a.b().q().a("Service disconnected");
        this.f8447c.f8546a.a().z(new i8(this, componentName));
    }
}
