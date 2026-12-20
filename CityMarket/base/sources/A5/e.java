package A5;

import O5.o;
import P5.InterfaceC1008c;
import P5.t;
import Q5.C1037z;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f130b;

    public e(a aVar, Bundle bundle) {
        this.f129a = bundle;
        Objects.requireNonNull(aVar);
        this.f130b = aVar;
    }

    @Override // A5.i
    public final int d() {
        return 1;
    }

    @Override // A5.i
    public final void e() {
        o oVar = this.f130b.f123a;
        Bundle bundle = this.f129a;
        oVar.getClass();
        try {
            Bundle bundle2 = new Bundle();
            t.b(bundle, bundle2);
            InterfaceC1008c interfaceC1008c = oVar.f5496b;
            interfaceC1008c.K3(bundle2);
            t.b(bundle2, bundle);
            oVar.f5497c = (View) c.T3(interfaceC1008c.getView());
            ViewGroup viewGroup = oVar.f5495a;
            viewGroup.removeAllViews();
            viewGroup.addView(oVar.f5497c);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
