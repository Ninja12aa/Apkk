package N6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f5069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f5070c;

    public p(s sVar, IBinder iBinder) {
        this.f5070c = sVar;
        this.f5069b = iBinder;
    }

    @Override // N6.j
    public final void a() {
        f dVar;
        s sVar = this.f5070c;
        t tVar = sVar.f5072a;
        int i10 = e.f5060e;
        IBinder iBinder = this.f5069b;
        if (iBinder == null) {
            dVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
            dVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new d(iBinder);
        }
        tVar.f5086m = dVar;
        t tVar2 = sVar.f5072a;
        tVar2.f5075b.a("linkToDeath", new Object[0]);
        try {
            tVar2.f5086m.asBinder().linkToDeath(tVar2.f5083j, 0);
        } catch (RemoteException e10) {
            Object[] objArr = new Object[0];
            i iVar = tVar2.f5075b;
            iVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", i.b(iVar.f5061a, "linkToDeath failed", objArr), e10);
            }
        }
        tVar2.f5080g = false;
        Iterator it = tVar2.f5077d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        tVar2.f5077d.clear();
    }
}
