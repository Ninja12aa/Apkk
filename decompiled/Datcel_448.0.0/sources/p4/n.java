package p4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n extends k {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f14929b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f14930c;

    public n(o oVar, IBinder iBinder) {
        this.f14930c = oVar;
        this.f14929b = iBinder;
    }

    @Override // p4.k
    public final void a() {
        h fVar;
        o oVar = this.f14930c;
        int i9 = g.f14922b;
        IBinder iBinder = this.f14929b;
        if (iBinder == null) {
            fVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            fVar = queryLocalInterface instanceof h ? (h) queryLocalInterface : new f(iBinder);
        }
        p pVar = (p) oVar.f14932b;
        pVar.m = fVar;
        pVar.f14935b.d("linkToDeath", new Object[0]);
        try {
            pVar.m.asBinder().linkToDeath(pVar.f14943j, 0);
        } catch (RemoteException e9) {
            pVar.f14935b.c(e9, "linkToDeath failed", new Object[0]);
        }
        pVar.f14940g = false;
        Iterator it = pVar.f14937d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        pVar.f14937d.clear();
    }
}
