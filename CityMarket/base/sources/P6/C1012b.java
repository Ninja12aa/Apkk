package P6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: renamed from: P6.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1012b extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f5921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f5922c;

    public C1012b(e eVar, IBinder iBinder) {
        this.f5922c = eVar;
        this.f5921b = iBinder;
    }

    @Override // P6.v
    public final void b() {
        s qVar;
        e eVar = this.f5922c;
        ((K6.g) eVar.f5924a.f5934i).getClass();
        int i10 = r.f5948e;
        IBinder iBinder = this.f5921b;
        if (iBinder == null) {
            qVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
            qVar = iInterfaceQueryLocalInterface instanceof s ? (s) iInterfaceQueryLocalInterface : new q(iBinder);
        }
        f fVar = eVar.f5924a;
        fVar.f5939n = qVar;
        u uVar = fVar.f5927b;
        uVar.a("linkToDeath", new Object[0]);
        try {
            fVar.f5939n.asBinder().linkToDeath(fVar.f5936k, 0);
        } catch (RemoteException e10) {
            Object[] objArr = new Object[0];
            uVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", u.b(uVar.f5949a, "linkToDeath failed", objArr), e10);
            }
        }
        fVar.f5932g = false;
        Iterator it = fVar.f5929d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        fVar.f5929d.clear();
    }
}
