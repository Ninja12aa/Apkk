package u;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import c.AbstractBinderC0453c;
import c.C0452b;
import c.InterfaceC0454d;
import l5.g;

/* renamed from: u.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceConnectionC1275c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public Context f16327a;

    public abstract void a(ComponentName componentName, g gVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0454d interfaceC0454d;
        if (this.f16327a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i9 = AbstractBinderC0453c.f9481a;
        if (iBinder == null) {
            interfaceC0454d = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0454d.f9482h);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0454d)) {
                C0452b c0452b = new C0452b();
                c0452b.f9480a = iBinder;
                interfaceC0454d = c0452b;
            } else {
                interfaceC0454d = (InterfaceC0454d) queryLocalInterface;
            }
        }
        a(componentName, new g(17, interfaceC0454d, componentName));
    }
}
