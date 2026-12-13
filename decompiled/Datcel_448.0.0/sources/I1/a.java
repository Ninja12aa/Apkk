package I1;

import a1.I;
import a1.s;
import java.math.RoundingMode;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class a implements b {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f3202n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a, reason: collision with root package name */
    public final s f3203a;

    /* renamed from: b, reason: collision with root package name */
    public final I f3204b;

    /* renamed from: c, reason: collision with root package name */
    public final e f3205c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3206d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f3207e;

    /* renamed from: f, reason: collision with root package name */
    public final C1521p f3208f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3209g;

    /* renamed from: h, reason: collision with root package name */
    public final C1372o f3210h;

    /* renamed from: i, reason: collision with root package name */
    public int f3211i;

    /* renamed from: j, reason: collision with root package name */
    public long f3212j;

    /* renamed from: k, reason: collision with root package name */
    public int f3213k;
    public long l;

    public a(s sVar, I i9, e eVar) {
        this.f3203a = sVar;
        this.f3204b = i9;
        this.f3205c = eVar;
        int i10 = eVar.f3230b;
        int max = Math.max(1, i10 / 10);
        this.f3209g = max;
        C1521p c1521p = new C1521p((byte[]) eVar.f3233e);
        c1521p.q();
        int q4 = c1521p.q();
        this.f3206d = q4;
        int i11 = eVar.f3229a;
        int i12 = eVar.f3231c;
        int i13 = (((i12 - (i11 * 4)) * 8) / (eVar.f3232d * i11)) + 1;
        if (q4 != i13) {
            throw C1342E.a(null, "Expected frames per block: " + i13 + "; got: " + q4);
        }
        int f9 = AbstractC1527v.f(max, q4);
        this.f3207e = new byte[f9 * i12];
        this.f3208f = new C1521p(q4 * 2 * i11 * f9);
        int i14 = ((i12 * i10) * 8) / q4;
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("audio/raw");
        c1371n.f16927h = i14;
        c1371n.f16928i = i14;
        c1371n.f16931n = max * 2 * i11;
        c1371n.f16910E = i11;
        c1371n.f16911F = i10;
        c1371n.f16912G = 2;
        this.f3210h = new C1372o(c1371n);
    }

    @Override // I1.b
    public final void a(int i9, long j9) {
        this.f3203a.h(new h(this.f3205c, this.f3206d, i9, j9));
        C1372o c1372o = this.f3210h;
        I i10 = this.f3204b;
        i10.c(c1372o);
        i10.getClass();
    }

    @Override // I1.b
    public final void b(long j9) {
        this.f3211i = 0;
        this.f3212j = j9;
        this.f3213k = 0;
        this.l = 0L;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:49:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:5:0x0023->B:11:0x003f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003c -> B:3:0x0020). Please report as a decompilation issue!!! */
    @Override // I1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(a1.n r25, long r26) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.a.c(a1.n, long):boolean");
    }

    public final void d(int i9) {
        long j9 = this.f3212j;
        long j10 = this.l;
        e eVar = this.f3205c;
        long j11 = eVar.f3230b;
        String str = AbstractC1527v.f17731a;
        long U8 = j9 + AbstractC1527v.U(j10, 1000000L, j11, RoundingMode.DOWN);
        int i10 = i9 * 2 * eVar.f3229a;
        this.f3204b.b(U8, 1, i10, this.f3213k - i10, null);
        this.l += i9;
        this.f3213k -= i10;
    }
}
