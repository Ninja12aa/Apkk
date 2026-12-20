package A5;

import O5.o;
import Q5.C1037z;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f134a;

    public h(a aVar) {
        Objects.requireNonNull(aVar);
        this.f134a = aVar;
    }

    @Override // A5.i
    public final int d() {
        return 5;
    }

    @Override // A5.i
    public final void e() {
        o oVar = this.f134a.f123a;
        oVar.getClass();
        try {
            oVar.f5496b.onResume();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
