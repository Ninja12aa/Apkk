package O2;

import U1.C0614d;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import b.C0729b;
import b.InterfaceC0728a;
import b.InterfaceC0731d;
import r.BinderC1629b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F5 {
    public static void a(Uri uri) {
        b();
        C0614d.f4336d.lock();
        e3.m mVar = C0614d.f4335c;
        if (mVar != null) {
            Bundle bundle = new Bundle();
            try {
                ((C0729b) ((InterfaceC0731d) mVar.f7337M)).c((BinderC1629b) mVar.f7338Q, uri, bundle);
            } catch (RemoteException unused) {
            }
        }
        C0614d.f4336d.unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Binder, android.os.IInterface, r.b, java.lang.Object] */
    public static void b() {
        io.sentry.util.q qVar;
        e3.m mVar;
        C0614d.f4336d.lock();
        if (C0614d.f4335c == null && (qVar = C0614d.f4334b) != null) {
            InterfaceC0731d interfaceC0731d = (InterfaceC0731d) qVar.f10417L;
            ?? binder = new Binder();
            binder.attachInterface(binder, InterfaceC0728a.f6172a);
            new Handler(Looper.getMainLooper());
            if (((C0729b) interfaceC0731d).f(binder)) {
                mVar = new e3.m(interfaceC0731d, (Object) binder, (ComponentName) qVar.f10418M, 27);
                C0614d.f4335c = mVar;
            }
            mVar = null;
            C0614d.f4335c = mVar;
        }
        C0614d.f4336d.unlock();
    }
}
