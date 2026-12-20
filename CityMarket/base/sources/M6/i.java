package M6;

import N6.t;
import W5.C1246k;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends N6.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1246k f4678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f4679c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, C1246k c1246k, C1246k c1246k2) {
        super(c1246k);
        this.f4679c = lVar;
        this.f4678b = c1246k2;
    }

    @Override // N6.j
    public final void a() {
        C1246k c1246k = this.f4678b;
        l lVar = this.f4679c;
        try {
            t tVar = lVar.f4684a;
            String str = lVar.f4685b;
            tVar.f5086m.v2(str, m.a(), new k(lVar, c1246k, str));
        } catch (RemoteException e10) {
            N6.i iVar = l.f4683c;
            Object[] objArr = {lVar.f4685b};
            iVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", N6.i.b(iVar.f5061a, "error requesting in-app review for %s", objArr), e10);
            }
            c1246k.c(new RuntimeException(e10));
        }
    }
}
