package g3;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class O extends I {

    /* renamed from: U, reason: collision with root package name */
    public String f9249U;

    /* renamed from: V, reason: collision with root package name */
    public String f9250V;

    /* renamed from: W, reason: collision with root package name */
    public int f9251W;

    /* renamed from: X, reason: collision with root package name */
    public String f9252X;

    /* renamed from: Y, reason: collision with root package name */
    public String f9253Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f9254Z;

    /* renamed from: a0, reason: collision with root package name */
    public final long f9255a0;

    /* renamed from: b0, reason: collision with root package name */
    public final long f9256b0;

    /* renamed from: c0, reason: collision with root package name */
    public List f9257c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f9258d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f9259e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f9260f0;

    /* renamed from: g0, reason: collision with root package name */
    public String f9261g0;

    /* renamed from: h0, reason: collision with root package name */
    public String f9262h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f9263i0;

    /* renamed from: j0, reason: collision with root package name */
    public String f9264j0;

    public O(C1396q0 c1396q0, long j, long j6, String str) {
        super(c1396q0);
        this.f9263i0 = 0L;
        this.f9264j0 = null;
        this.f9255a0 = j;
        this.f9256b0 = j6;
        this.f9259e0 = str;
    }

    @Override // g3.I
    public final boolean F() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0258 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00eb  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.V1 G(java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.O.G(java.lang.String):g3.V1");
    }

    public final void H() {
        String format;
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        boolean i5 = c1366g0.J().i(B0.ANALYTICS_STORAGE);
        X x6 = c1396q0.f9713X;
        if (i5) {
            byte[] bArr = new byte[16];
            T1 t12 = c1396q0.f9716a0;
            C1396q0.g(t12);
            t12.B0().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            C1396q0.i(x6);
            x6.f9402e0.a("Analytics Storage consent is not granted");
            format = null;
        }
        C1396q0.i(x6);
        x6.f9402e0.a("Resetting session stitching token to ".concat(format == null ? "null" : "not null"));
        this.f9262h0 = format;
        c1396q0.f9718c0.getClass();
        this.f9263i0 = System.currentTimeMillis();
    }

    public final String I() {
        D();
        F2.C.h(this.f9249U);
        return this.f9249U;
    }

    public final String J() {
        C();
        D();
        F2.C.h(this.f9261g0);
        return this.f9261g0;
    }
}
