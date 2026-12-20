package M6;

import N6.n;
import N6.t;
import W5.C1246k;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class j extends N6.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N6.i f4680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1246k f4681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f4682g;

    public j(l lVar, N6.i iVar, C1246k c1246k) {
        this.f4682g = lVar;
        this.f4680e = iVar;
        this.f4681f = c1246k;
    }

    @Override // N6.h
    public void s(Bundle bundle) {
        t tVar = this.f4682g.f4684a;
        if (tVar != null) {
            C1246k c1246k = this.f4681f;
            synchronized (tVar.f5079f) {
                tVar.f5078e.remove(c1246k);
            }
            synchronized (tVar.f5079f) {
                try {
                    if (tVar.f5084k.get() <= 0 || tVar.f5084k.decrementAndGet() <= 0) {
                        tVar.a().post(new n(tVar));
                    } else {
                        tVar.f5075b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f4680e.a("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
