package g3;

import F2.InterfaceC0126b;
import F2.InterfaceC0127c;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;

/* renamed from: g3.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1388n1 implements ServiceConnection, InterfaceC0126b, InterfaceC0127c {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f9666a;

    /* renamed from: b, reason: collision with root package name */
    public volatile T f9667b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9668c;

    public ServiceConnectionC1388n1(C1391o1 c1391o1) {
        Objects.requireNonNull(c1391o1);
        this.f9668c = c1391o1;
    }

    @Override // F2.InterfaceC0126b
    public final void d(int i5) {
        C1396q0 c1396q0 = (C1396q0) this.f9668c.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.H();
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9402e0.a("Service connection suspended");
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.L(new A3.a(this));
    }

    @Override // F2.InterfaceC0127c
    public final void e(C2.b bVar) {
        C1391o1 c1391o1 = this.f9668c;
        C1390o0 c1390o0 = ((C1396q0) c1391o1.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.H();
        X x6 = ((C1396q0) c1391o1.f2277S).f9713X;
        if (x6 == null || !x6.f9805T) {
            x6 = null;
        }
        if (x6 != null) {
            x6.f9403f0.b(bVar, "Service connection failed");
        }
        synchronized (this) {
            this.f9666a = false;
            this.f9667b = null;
        }
        C1390o0 c1390o02 = ((C1396q0) this.f9668c.f2277S).f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.L(new H.k(this, bVar));
    }

    @Override // F2.InterfaceC0126b
    public final void f() {
        C1390o0 c1390o0 = ((C1396q0) this.f9668c.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.H();
        synchronized (this) {
            try {
                F2.C.h(this.f9667b);
                J j = (J) this.f9667b.n();
                C1390o0 c1390o02 = ((C1396q0) this.f9668c.f2277S).f9714Y;
                C1396q0.i(c1390o02);
                c1390o02.L(new r3.I(this, j));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f9667b = null;
                this.f9666a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C1390o0 c1390o0 = ((C1396q0) this.f9668c.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.H();
        synchronized (this) {
            if (iBinder == null) {
                this.f9666a = false;
                X x6 = ((C1396q0) this.f9668c.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.a("Service connected with null binder");
                return;
            }
            Object obj = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    obj = queryLocalInterface instanceof J ? (J) queryLocalInterface : new H(iBinder);
                    X x7 = ((C1396q0) this.f9668c.f2277S).f9713X;
                    C1396q0.i(x7);
                    x7.f9403f0.a("Bound to IMeasurementService interface");
                } else {
                    X x8 = ((C1396q0) this.f9668c.f2277S).f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                X x9 = ((C1396q0) this.f9668c.f2277S).f9713X;
                C1396q0.i(x9);
                x9.f9395X.a("Service connect failed to get IMeasurementService");
            }
            if (obj == null) {
                this.f9666a = false;
                try {
                    K2.a b2 = K2.a.b();
                    C1391o1 c1391o1 = this.f9668c;
                    b2.c(((C1396q0) c1391o1.f2277S).f9708S, c1391o1.f9684U);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                C1390o0 c1390o02 = ((C1396q0) this.f9668c.f2277S).f9714Y;
                C1396q0.i(c1390o02);
                c1390o02.L(new H.k(15, this, obj, false));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1396q0 c1396q0 = (C1396q0) this.f9668c.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.H();
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9402e0.a("Service disconnected");
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.L(new r3.I(13, this, componentName, false));
    }
}
