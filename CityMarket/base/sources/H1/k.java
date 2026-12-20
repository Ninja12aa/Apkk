package H1;

import N.H;
import N.J;
import Q.q;
import Q.r;
import W.s;
import android.content.Intent;
import androidx.camera.core.h0;
import androidx.camera.core.y0;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.t;
import java.util.Map;
import p348ve.w;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements D0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2764b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f2763a = i10;
        this.f2764b = obj;
    }

    @Override // D0.a
    public final void accept(Object obj) throws Exception {
        switch (this.f2763a) {
            case 0:
                ((w) this.f2764b).g((m) obj);
                break;
            case 1:
                H.b bVar = (H.b) obj;
                H h10 = (H) this.f2764b;
                if (((J) bVar.b().f4740i).f4751g) {
                    h0.f("ProcessingNode", "The postview image is closed due to request aborted");
                    bVar.a().close();
                } else {
                    h10.f4716a.execute(new A3.c(4, h10, bVar));
                }
                break;
            case 2:
                y0.g gVar = (y0.g) obj;
                for (Map.Entry entry : ((Map) this.f2764b).entrySet()) {
                    int iB = gVar.b() - ((Y.e) entry.getKey()).c();
                    if (((Y.e) entry.getKey()).g()) {
                        iB = -iB;
                    }
                    int iJ = r.j(iB);
                    s sVar = (s) entry.getValue();
                    sVar.getClass();
                    q.c(new W.p(sVar, iJ, -1));
                }
                break;
            case 3:
                ((ActivityC1473j) this.f2764b).lambda$init$2((Intent) obj);
                break;
            default:
                Integer num = (Integer) obj;
                t tVar = (t) this.f2764b;
                if (tVar.M() && num.intValue() == 80) {
                    tVar.m(false);
                    break;
                }
                break;
        }
    }
}
