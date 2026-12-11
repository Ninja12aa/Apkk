package N1;

import B.C0009c0;
import Y2.C0;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.N2;
import com.google.android.gms.internal.measurement.O2;
import g3.C1369h0;
import g3.C1390o0;
import g3.C1396q0;
import g3.X;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import t1.C1740a;
import x2.AbstractBinderC1880b;
import x2.C1879a;
import x2.InterfaceC1881c;

/* renamed from: N1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC0161b implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2629a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2630b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2631c;

    public ServiceConnectionC0161b(C1740a c1740a, C0009c0 c0009c0) {
        this.f2629a = 2;
        this.f2631c = c1740a;
        this.f2630b = c0009c0;
    }

    public IBinder a() {
        if (!((AtomicBoolean) this.f2630b).compareAndSet(false, true)) {
            throw new IllegalStateException("Binder already consumed");
        }
        Object take = ((LinkedBlockingDeque) this.f2631c).take();
        kotlin.jvm.internal.l.e(take, "queue.take()");
        return (IBinder) take;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1881c c1879a;
        switch (this.f2629a) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) this.f2631c).put(iBinder);
                        break;
                    } catch (InterruptedException unused) {
                        H1.w wVar = H1.w.f1987a;
                        return;
                    }
                }
                break;
            case 1:
                C1369h0 c1369h0 = (C1369h0) this.f2631c;
                if (iBinder == null) {
                    X x6 = c1369h0.f9591T.f9713X;
                    C1396q0.i(x6);
                    x6.f9398a0.a("Install Referrer connection returned with null binder");
                    break;
                } else {
                    try {
                        int i5 = N2.f7045c;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        O2 m22 = queryLocalInterface instanceof O2 ? (O2) queryLocalInterface : new M2(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 5);
                        if (m22 != null) {
                            C1396q0 c1396q0 = c1369h0.f9591T;
                            X x7 = c1396q0.f9713X;
                            C1396q0.i(x7);
                            x7.f9403f0.a("Install Referrer Service connected");
                            C1390o0 c1390o0 = c1396q0.f9714Y;
                            C1396q0.i(c1390o0);
                            c1390o0.L(new r3.I(this, m22, this));
                            break;
                        } else {
                            X x8 = c1369h0.f9591T.f9713X;
                            C1396q0.i(x8);
                            x8.f9398a0.a("Install Referrer Service implementation was not found");
                            break;
                        }
                    } catch (RuntimeException e6) {
                        X x9 = c1369h0.f9591T.f9713X;
                        C1396q0.i(x9);
                        x9.f9398a0.b(e6, "Exception occurred while calling Install Referrer API");
                        return;
                    }
                }
            default:
                C0.a("Install Referrer service connected.");
                int i6 = AbstractBinderC1880b.f12596c;
                if (iBinder == null) {
                    c1879a = null;
                } else {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    c1879a = queryLocalInterface2 instanceof InterfaceC1881c ? (InterfaceC1881c) queryLocalInterface2 : new C1879a(iBinder);
                }
                C1740a c1740a = (C1740a) this.f2631c;
                c1740a.f11811c = c1879a;
                c1740a.f11809a = 2;
                ((C0009c0) this.f2630b).w(0);
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f2629a) {
            case 0:
                break;
            case 1:
                X x6 = ((C1369h0) this.f2631c).f9591T.f9713X;
                C1396q0.i(x6);
                x6.f9403f0.a("Install Referrer Service disconnected");
                break;
            default:
                C0.b("Install Referrer service disconnected.");
                C1740a c1740a = (C1740a) this.f2631c;
                c1740a.f11811c = null;
                c1740a.f11809a = 0;
                CountDownLatch countDownLatch = (CountDownLatch) ((C0009c0) this.f2630b).f193U;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
        }
    }

    public ServiceConnectionC0161b(C1369h0 c1369h0, String str) {
        this.f2629a = 1;
        Objects.requireNonNull(c1369h0);
        this.f2631c = c1369h0;
        this.f2630b = str;
    }

    public ServiceConnectionC0161b() {
        this.f2629a = 0;
        this.f2630b = new AtomicBoolean(false);
        this.f2631c = new LinkedBlockingDeque();
    }

    private final void b(ComponentName componentName) {
    }
}
