package u;

import Y2.AbstractC0563w0;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import v.C1792a;

/* renamed from: u.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1774n implements androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12055S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1785z f12056T;

    public /* synthetic */ C1774n(C1785z c1785z, int i5) {
        this.f12055S = i5;
        this.f12056T = c1785z;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f12055S) {
            case 0:
                C1785z c1785z = this.f12056T;
                c1785z.getClass();
                try {
                    c1785z.f12166U.execute(new e.c(16, c1785z, kVar));
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    kVar.d(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
            default:
                C1785z c1785z2 = this.f12056T;
                c1785z2.getClass();
                try {
                    ArrayList arrayList = new ArrayList(c1785z2.f12164S.n().b().f972c);
                    arrayList.add((Y) c1785z2.p0.f12066f);
                    arrayList.add(new C1777q(c1785z2, kVar));
                    c1785z2.f12165T.f12234a.r(c1785z2.f12172a0.f11848a, c1785z2.f12166U, AbstractC0563w0.a(arrayList));
                    return "configAndCloseTask";
                } catch (SecurityException | C1792a e6) {
                    c1785z2.t("Unable to open camera for configAndClose: " + e6.getMessage(), e6);
                    kVar.d(e6);
                    return "configAndCloseTask";
                }
        }
    }
}
