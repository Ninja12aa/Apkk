package v4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* renamed from: v4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1393b extends z {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ IBinder f17110t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p4.o f17111u;

    public C1393b(p4.o oVar, IBinder iBinder) {
        this.f17111u = oVar;
        this.f17110t = iBinder;
    }

    @Override // v4.z
    public final void b() {
        d dVar = (d) this.f17111u.f14932b;
        dVar.f17126n = (IInterface) dVar.f17123i.a(this.f17110t);
        y yVar = dVar.f17116b;
        yVar.b("linkToDeath", new Object[0]);
        try {
            dVar.f17126n.asBinder().linkToDeath(dVar.f17125k, 0);
        } catch (RemoteException e9) {
            yVar.a(e9, "linkToDeath failed", new Object[0]);
        }
        dVar.f17121g = false;
        Iterator it = dVar.f17118d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        dVar.f17118d.clear();
    }
}
