package u;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.AbstractC1394c;
import p2.C1540b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1756p implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13362H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1737A f13363L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ ArrayList f13364M;

    public /* synthetic */ RunnableC1756p(C1737A c1737a, ArrayList arrayList, int i6) {
        this.f13362H = i6;
        this.f13363L = c1737a;
        this.f13364M = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e3.m mVar;
        switch (this.f13362H) {
            case 0:
                C1737A c1737a = this.f13363L;
                ArrayList arrayList = this.f13364M;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                boolean z3 = false;
                boolean z4 = false;
                while (it.hasNext()) {
                    C1742b c1742b = (C1742b) it.next();
                    if (c1737a.f13089H.L(c1742b.f13209a)) {
                        ((LinkedHashMap) c1737a.f13089H.f9934M).remove(c1742b.f13209a);
                        arrayList2.add(c1742b.f13209a);
                        if (c1742b.f13210b == B.t0.class) {
                            z4 = true;
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    c1737a.u("Use cases [" + TextUtils.join(", ", arrayList2) + "] now DETACHED for camera", null);
                    if (z4) {
                        c1737a.f13096a0.f13295h.f13187e = null;
                    }
                    c1737a.q();
                    if (c1737a.f13089H.F().isEmpty()) {
                        C1752l c1752l = c1737a.f13096a0;
                        C1540b c1540b = c1752l.f13299m;
                        boolean z6 = c1540b.f12350a;
                        c1540b.f12350a = false;
                        c1752l.v(false);
                    } else {
                        c1737a.M();
                        c1737a.L();
                    }
                    if (c1737a.f13089H.E().isEmpty()) {
                        c1737a.f13096a0.m();
                        c1737a.D();
                        c1737a.f13096a0.u(false);
                        c1737a.f13101f0 = c1737a.A();
                        c1737a.u("Closing camera.", null);
                        switch (c1737a.f13093X.ordinal()) {
                            case 3:
                            case 4:
                                if (c1737a.f13099d0 == null) {
                                    z3 = true;
                                }
                                AbstractC1394c.f(null, z3);
                                c1737a.E(EnumC1763x.INITIALIZED);
                                return;
                            case 5:
                            default:
                                c1737a.u("close() ignored due to being in state: " + c1737a.f13093X, null);
                                return;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                                if (c1737a.f13097b0.a() || ((mVar = (e3.m) c1737a.f13088E0.f10417L) != null && !((AtomicBoolean) mVar.f7338Q).get())) {
                                    z3 = true;
                                }
                                c1737a.f13088E0.p();
                                c1737a.E(EnumC1763x.CLOSING);
                                if (z3) {
                                    AbstractC1394c.f(null, c1737a.f13104j0.isEmpty());
                                    c1737a.s();
                                    return;
                                }
                                return;
                            case 9:
                            case 10:
                                c1737a.E(EnumC1763x.CLOSING);
                                c1737a.r();
                                return;
                        }
                    }
                    c1737a.K();
                    c1737a.D();
                    if (c1737a.f13093X == EnumC1763x.OPENED) {
                        c1737a.C();
                        return;
                    }
                    return;
                }
                return;
            default:
                C1737A c1737a2 = this.f13363L;
                ArrayList arrayList3 = this.f13364M;
                C1752l c1752l2 = c1737a2.f13096a0;
                try {
                    c1737a2.H(arrayList3);
                    return;
                } finally {
                    c1752l2.m();
                }
        }
    }
}
