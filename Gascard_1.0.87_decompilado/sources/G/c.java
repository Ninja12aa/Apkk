package G;

import B.C0022l;
import B.C0024m;
import I.i;
import O2.M0;
import P.j;
import P.l;
import R5.q;
import R5.r;
import V4.u;
import android.view.Surface;
import java.util.Map;
import m0.InterfaceC1392a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC1392a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1026b;

    public /* synthetic */ c(int i6, Object obj) {
        this.f1025a = i6;
        this.f1026b = obj;
    }

    @Override // m0.InterfaceC1392a
    public final void accept(Object obj) {
        switch (this.f1025a) {
            case 0:
                ((C1567k) this.f1026b).getClass();
                M0.a();
                return;
            case 1:
                C0024m c0024m = (C0024m) obj;
                for (Map.Entry entry : ((Map) this.f1026b).entrySet()) {
                    int i6 = c0024m.f267b - ((R.b) entry.getKey()).f3888f;
                    if (((R.b) entry.getKey()).f3889g) {
                        i6 = -i6;
                    }
                    int i7 = i.i(i6);
                    l lVar = (l) entry.getValue();
                    lVar.getClass();
                    M0.c(new j(lVar, i7, -1));
                }
                return;
            case 2:
                ((Surface) this.f1026b).release();
                ((C0022l) obj).getClass();
                return;
            case 3:
                ((u) this.f1026b).setWindowInfoListenerDisplayFeatures((W0.j) obj);
                return;
            default:
                ((q) ((r) this.f1026b)).g((W0.j) obj);
                return;
        }
    }
}
