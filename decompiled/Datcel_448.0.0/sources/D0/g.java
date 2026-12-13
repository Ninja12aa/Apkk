package D0;

import S0.J;
import v0.AbstractC1352O;
import v0.C1351N;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1265a;

    /* renamed from: b, reason: collision with root package name */
    public int f1266b;

    /* renamed from: c, reason: collision with root package name */
    public long f1267c;

    /* renamed from: d, reason: collision with root package name */
    public final J f1268d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1269e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f1271g;

    public g(h hVar, String str, int i9, J j9) {
        this.f1271g = hVar;
        this.f1265a = str;
        this.f1266b = i9;
        this.f1267c = j9 == null ? -1L : j9.f5901d;
        if (j9 == null || !j9.b()) {
            return;
        }
        this.f1268d = j9;
    }

    public final boolean a(a aVar) {
        J j9 = aVar.f1241d;
        if (j9 == null) {
            return this.f1266b != aVar.f1240c;
        }
        long j10 = this.f1267c;
        if (j10 == -1) {
            return false;
        }
        if (j9.f5901d > j10) {
            return true;
        }
        J j11 = this.f1268d;
        if (j11 == null) {
            return false;
        }
        AbstractC1352O abstractC1352O = aVar.f1239b;
        int b9 = abstractC1352O.b(j9.f5898a);
        int b10 = abstractC1352O.b(j11.f5898a);
        if (j9.f5901d < j11.f5901d || b9 < b10) {
            return false;
        }
        if (b9 > b10) {
            return true;
        }
        boolean b11 = j9.b();
        int i9 = j11.f5899b;
        if (!b11) {
            int i10 = j9.f5902e;
            return i10 == -1 || i10 > i9;
        }
        int i11 = j9.f5899b;
        if (i11 > i9) {
            return true;
        }
        if (i11 == i9) {
            return j9.f5900c > j11.f5900c;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(AbstractC1352O abstractC1352O, AbstractC1352O abstractC1352O2) {
        J j9;
        int i9 = this.f1266b;
        if (i9 < abstractC1352O.o()) {
            h hVar = this.f1271g;
            abstractC1352O.n(i9, hVar.f1274a);
            C1351N c1351n = hVar.f1274a;
            for (int i10 = c1351n.f16800n; i10 <= c1351n.f16801o; i10++) {
                int b9 = abstractC1352O2.b(abstractC1352O.l(i10));
                if (b9 != -1) {
                    i9 = abstractC1352O2.f(b9, hVar.f1275b, false).f16782c;
                    break;
                }
            }
            i9 = -1;
        }
        this.f1266b = i9;
        return i9 != -1 && ((j9 = this.f1268d) == null || abstractC1352O2.b(j9.f5898a) != -1);
    }
}
