package u;

import android.text.TextUtils;
import g3.J1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: u.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1775o implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12058S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1785z f12059T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12060U;

    public /* synthetic */ RunnableC1775o(C1785z c1785z, ArrayList arrayList, int i5) {
        this.f12058S = i5;
        this.f12059T = c1785z;
        this.f12060U = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J1 j12;
        switch (this.f12058S) {
            case 0:
                C1785z c1785z = this.f12059T;
                ArrayList arrayList = this.f12060U;
                c1785z.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    C1761c c1761c = (C1761c) it.next();
                    if (c1785z.f12164S.u(c1761c.f11932a)) {
                        ((LinkedHashMap) c1785z.f12164S.f193U).remove(c1761c.f11932a);
                        arrayList2.add(c1761c.f11932a);
                        if (c1761c.f11933b == B.r0.class) {
                            z2 = true;
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                c1785z.t("Use cases [" + TextUtils.join(", ", arrayList2) + "] now DETACHED for camera", null);
                if (z2) {
                    c1785z.f12170Y.f12008h.f12030e = null;
                }
                c1785z.p();
                if (c1785z.f12164S.p().isEmpty()) {
                    c1785z.f12170Y.f12011l.f11865c = false;
                } else {
                    c1785z.L();
                }
                if (!c1785z.f12164S.o().isEmpty()) {
                    c1785z.K();
                    c1785z.D();
                    if (c1785z.f12194z0 == 9) {
                        c1785z.B();
                        return;
                    }
                    return;
                }
                c1785z.f12170Y.q();
                c1785z.D();
                c1785z.f12170Y.z(false);
                c1785z.f12175d0 = c1785z.z();
                c1785z.t("Closing camera.", null);
                switch (AbstractC1781v.j(c1785z.f12194z0)) {
                    case 3:
                        v0.e.g(c1785z.f12173b0 == null, null);
                        c1785z.E(3);
                        return;
                    case 4:
                    default:
                        c1785z.t("close() ignored due to being in state: ".concat(AbstractC1781v.k(c1785z.f12194z0)), null);
                        return;
                    case 5:
                    case 6:
                    case 7:
                        if (c1785z.f12171Z.a() || ((j12 = (J1) c1785z.f12193y0.f11324T) != null && !((AtomicBoolean) j12.f9191V).get())) {
                            r3 = true;
                        }
                        c1785z.f12193y0.d();
                        c1785z.E(5);
                        if (r3) {
                            v0.e.g(c1785z.f12176e0.isEmpty(), null);
                            c1785z.r();
                            return;
                        }
                        return;
                    case 8:
                    case 9:
                        c1785z.E(5);
                        c1785z.q();
                        return;
                }
            default:
                ArrayList arrayList3 = this.f12060U;
                C1785z c1785z2 = this.f12059T;
                C1772l c1772l = c1785z2.f12170Y;
                try {
                    c1785z2.H(arrayList3);
                    return;
                } finally {
                    c1772l.q();
                }
        }
    }
}
