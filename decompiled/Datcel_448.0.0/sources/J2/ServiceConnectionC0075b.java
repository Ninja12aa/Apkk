package J2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import j2.C0857a;
import j3.AbstractBinderC0859b;
import j3.C0858a;
import j3.InterfaceC0860c;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: J2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC0075b implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3541a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3542b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3543c;

    public ServiceConnectionC0075b(C0857a c0857a, L5.c cVar) {
        this.f3541a = 1;
        this.f3543c = c0857a;
        this.f3542b = cVar;
    }

    public IBinder a() {
        if (((AtomicBoolean) this.f3542b).compareAndSet(true, true)) {
            throw new IllegalStateException("Binder already consumed");
        }
        Object take = ((LinkedBlockingDeque) this.f3543c).take();
        kotlin.jvm.internal.k.e(take, "queue.take()");
        return (IBinder) take;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0860c interfaceC0860c;
        Object obj = this.f3543c;
        switch (this.f3541a) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) obj).put(iBinder);
                        break;
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                break;
            default:
                u2.i.x("Install Referrer service connected.");
                int i9 = AbstractBinderC0859b.f13382a;
                if (iBinder == null) {
                    interfaceC0860c = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0860c)) {
                        C0858a c0858a = new C0858a();
                        c0858a.f13381a = iBinder;
                        interfaceC0860c = c0858a;
                    } else {
                        interfaceC0860c = (InterfaceC0860c) queryLocalInterface;
                    }
                }
                C0857a c0857a = (C0857a) obj;
                c0857a.f13379c = interfaceC0860c;
                c0857a.f13377a = 2;
                ((L5.c) this.f3542b).S(0);
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f3541a) {
            case 0:
                break;
            default:
                u2.i.y("Install Referrer service disconnected.");
                C0857a c0857a = (C0857a) this.f3543c;
                c0857a.f13379c = null;
                c0857a.f13377a = 0;
                break;
        }
    }

    public ServiceConnectionC0075b() {
        this.f3541a = 0;
        this.f3542b = new AtomicBoolean(false);
        this.f3543c = new LinkedBlockingDeque();
    }

    private final void b(ComponentName componentName) {
    }
}
