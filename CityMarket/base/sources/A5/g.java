package A5;

import O5.o;
import Q5.C1037z;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f133a;

    public g(a aVar) {
        Objects.requireNonNull(aVar);
        this.f133a = aVar;
    }

    @Override // A5.i
    public final int d() {
        return 4;
    }

    @Override // A5.i
    public final void e() {
        o oVar = this.f133a.f123a;
        oVar.getClass();
        try {
            oVar.f5496b.I3();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
