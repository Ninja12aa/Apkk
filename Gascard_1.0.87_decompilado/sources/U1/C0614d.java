package U1;

import O2.F5;
import android.content.ComponentName;
import android.os.RemoteException;
import b.C0729b;
import b.InterfaceC0731d;
import java.util.concurrent.locks.ReentrantLock;
import r.AbstractServiceConnectionC1630c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0614d extends AbstractServiceConnectionC1630c {

    /* renamed from: b, reason: collision with root package name */
    public static io.sentry.util.q f4334b;

    /* renamed from: c, reason: collision with root package name */
    public static e3.m f4335c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f4336d = new ReentrantLock();

    @Override // r.AbstractServiceConnectionC1630c
    public final void a(ComponentName componentName, io.sentry.util.q qVar) {
        G5.i.f("name", componentName);
        try {
            ((C0729b) ((InterfaceC0731d) qVar.f10417L)).k();
        } catch (RemoteException unused) {
        }
        f4334b = qVar;
        F5.b();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        G5.i.f("componentName", componentName);
    }
}
