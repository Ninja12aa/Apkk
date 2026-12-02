package r;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import b.AbstractBinderC0730c;
import b.InterfaceC0731d;
import io.sentry.util.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceConnectionC1630c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public Context f12483a;

    public abstract void a(ComponentName componentName, q qVar);

    /* JADX WARN: Type inference failed for: r1v3, types: [b.b, java.lang.Object] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0731d interfaceC0731d;
        if (this.f12483a != null) {
            int i6 = AbstractBinderC0730c.f6174e;
            if (iBinder == null) {
                interfaceC0731d = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0731d.f6175b);
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0731d)) {
                    interfaceC0731d = (InterfaceC0731d) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.f6173e = iBinder;
                    interfaceC0731d = obj;
                }
            }
            a(componentName, new q(interfaceC0731d, 6, componentName));
            return;
        }
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }
}
