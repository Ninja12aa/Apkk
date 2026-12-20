package p275r5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35548b;

    public c0(AbstractC3234c abstractC3234c, int i10) {
        Objects.requireNonNull(abstractC3234c);
        this.f35548b = abstractC3234c;
        this.f35547a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i10;
        int i11;
        AbstractC3234c abstractC3234c = this.f35548b;
        if (iBinder == null) {
            synchronized (abstractC3234c.f35531l) {
                i10 = abstractC3234c.f35538s;
            }
            if (i10 == 3) {
                abstractC3234c.f35517A = true;
                i11 = 5;
            } else {
                i11 = 4;
            }
            Handler handler = abstractC3234c.f35530k;
            handler.sendMessage(handler.obtainMessage(i11, abstractC3234c.f35519C.get(), 16));
            return;
        }
        synchronized (abstractC3234c.f35532m) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC3234c.f35533n = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3243l)) ? new Q(iBinder) : (InterfaceC3243l) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC3234c abstractC3234c2 = this.f35548b;
        int i12 = this.f35547a;
        abstractC3234c2.getClass();
        e0 e0Var = new e0(abstractC3234c2, 0, null);
        Handler handler2 = abstractC3234c2.f35530k;
        handler2.sendMessage(handler2.obtainMessage(7, i12, -1, e0Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC3234c abstractC3234c = this.f35548b;
        synchronized (abstractC3234c.f35532m) {
            abstractC3234c.f35533n = null;
        }
        AbstractC3234c abstractC3234c2 = this.f35548b;
        int i10 = this.f35547a;
        Handler handler = abstractC3234c2.f35530k;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
