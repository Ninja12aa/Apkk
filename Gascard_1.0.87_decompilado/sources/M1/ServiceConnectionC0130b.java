package M1;

import O2.AbstractC0222g7;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import j1.C1359a;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.AbstractBinderC1399b;
import m2.InterfaceC1400c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC0130b implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2046a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2047b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2048c;

    public ServiceConnectionC0130b(C1359a c1359a, Q3.c cVar) {
        this.f2046a = 1;
        this.f2048c = c1359a;
        this.f2047b = cVar;
    }

    public IBinder a() {
        if (!((AtomicBoolean) this.f2047b).compareAndSet(true, true)) {
            Object take = ((LinkedBlockingDeque) this.f2048c).take();
            G5.i.e("queue.take()", take);
            return (IBinder) take;
        }
        throw new IllegalStateException("Binder already consumed");
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, m2.a] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1400c interfaceC1400c;
        int i6 = this.f2046a;
        Object obj = this.f2048c;
        switch (i6) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) obj).put(iBinder);
                        return;
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                return;
            default:
                AbstractC0222g7.a("Install Referrer service connected.");
                C1359a c1359a = (C1359a) obj;
                int i7 = AbstractBinderC1399b.f11707e;
                if (iBinder == null) {
                    interfaceC1400c = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1400c)) {
                        interfaceC1400c = (InterfaceC1400c) queryLocalInterface;
                    } else {
                        ?? obj2 = new Object();
                        obj2.f11706e = iBinder;
                        interfaceC1400c = obj2;
                    }
                }
                c1359a.f11357c = interfaceC1400c;
                c1359a.f11355a = 2;
                ((Q3.c) this.f2047b).D(0);
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f2046a) {
            case 0:
                return;
            default:
                AbstractC0222g7.b("Install Referrer service disconnected.");
                C1359a c1359a = (C1359a) this.f2048c;
                c1359a.f11357c = null;
                c1359a.f11355a = 0;
                return;
        }
    }

    public ServiceConnectionC0130b() {
        this.f2046a = 0;
        this.f2047b = new AtomicBoolean(false);
        this.f2048c = new LinkedBlockingDeque();
    }

    private final void b(ComponentName componentName) {
    }
}
