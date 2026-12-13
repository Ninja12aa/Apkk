package u1;

import C0.C0010c;
import E0.x;
import a1.C;
import a1.G;
import a1.I;
import a1.u;
import a1.v;
import a1.y;
import a7.C0363a;
import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;
import l1.C0968a;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1368k;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class i implements a1.q {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: Q, reason: collision with root package name */
    public static final C1372o f16358Q;

    /* renamed from: A, reason: collision with root package name */
    public long f16359A;

    /* renamed from: B, reason: collision with root package name */
    public long f16360B;

    /* renamed from: C, reason: collision with root package name */
    public long f16361C;

    /* renamed from: D, reason: collision with root package name */
    public h f16362D;

    /* renamed from: E, reason: collision with root package name */
    public int f16363E;

    /* renamed from: F, reason: collision with root package name */
    public int f16364F;

    /* renamed from: G, reason: collision with root package name */
    public int f16365G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f16366H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f16367I;

    /* renamed from: J, reason: collision with root package name */
    public a1.s f16368J;

    /* renamed from: K, reason: collision with root package name */
    public I[] f16369K;

    /* renamed from: L, reason: collision with root package name */
    public I[] f16370L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f16371M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f16372N;

    /* renamed from: O, reason: collision with root package name */
    public long f16373O;

    /* renamed from: a, reason: collision with root package name */
    public final x1.j f16374a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16375b;

    /* renamed from: c, reason: collision with root package name */
    public final p f16376c;

    /* renamed from: d, reason: collision with root package name */
    public final List f16377d;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f16382i;

    /* renamed from: j, reason: collision with root package name */
    public final C1521p f16383j;

    /* renamed from: k, reason: collision with root package name */
    public final C1526u f16384k;

    /* renamed from: p, reason: collision with root package name */
    public final D2.n f16387p;

    /* renamed from: q, reason: collision with root package name */
    public final F0.r f16388q;

    /* renamed from: r, reason: collision with root package name */
    public final x f16389r;

    /* renamed from: s, reason: collision with root package name */
    public i0 f16390s;

    /* renamed from: t, reason: collision with root package name */
    public int f16391t;

    /* renamed from: u, reason: collision with root package name */
    public int f16392u;

    /* renamed from: v, reason: collision with root package name */
    public long f16393v;

    /* renamed from: w, reason: collision with root package name */
    public int f16394w;

    /* renamed from: x, reason: collision with root package name */
    public C1521p f16395x;

    /* renamed from: y, reason: collision with root package name */
    public long f16396y;

    /* renamed from: z, reason: collision with root package name */
    public int f16397z;
    public final b5.m l = new b5.m(28);
    public final C1521p m = new C1521p(16);

    /* renamed from: f, reason: collision with root package name */
    public final C1521p f16379f = new C1521p(z0.o.f17962a);

    /* renamed from: g, reason: collision with root package name */
    public final C1521p f16380g = new C1521p(6);

    /* renamed from: h, reason: collision with root package name */
    public final C1521p f16381h = new C1521p();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayDeque f16385n = new ArrayDeque();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f16386o = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f16378e = new SparseArray();

    static {
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("application/x-emsg");
        f16358Q = new C1372o(c1371n);
    }

    public i(x1.j jVar, int i9, C1526u c1526u, p pVar, List list, F0.r rVar) {
        this.f16374a = jVar;
        this.f16375b = i9;
        this.f16384k = c1526u;
        this.f16376c = pVar;
        this.f16377d = Collections.unmodifiableList(list);
        this.f16388q = rVar;
        byte[] bArr = new byte[16];
        this.f16382i = bArr;
        this.f16383j = new C1521p(bArr);
        C1448I c1448i = AbstractC1451L.f17499b;
        this.f16390s = i0.f17552e;
        this.f16360B = -9223372036854775807L;
        this.f16359A = -9223372036854775807L;
        this.f16361C = -9223372036854775807L;
        this.f16368J = a1.s.f8383k;
        this.f16369K = new I[0];
        this.f16370L = new I[0];
        this.f16387p = new D2.n(new f(this));
        this.f16389r = new x(29);
        this.f16373O = -1L;
    }

    public static C1369l c(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i9 = 0; i9 < size; i9++) {
            z0.d dVar = (z0.d) arrayList.get(i9);
            if (dVar.f240b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = dVar.f17908c.f17717a;
                C0363a j9 = o.j(bArr);
                UUID uuid = j9 == null ? null : (UUID) j9.f8461b;
                if (uuid == null) {
                    AbstractC1506a.A("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C1368k(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C1369l(null, false, (C1368k[]) arrayList2.toArray(new C1368k[0]));
    }

    public static void f(C1521p c1521p, int i9, r rVar) {
        c1521p.J(i9 + 8);
        int k2 = c1521p.k();
        byte[] bArr = d.f16338a;
        if ((k2 & 1) != 0) {
            throw C1342E.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z8 = (k2 & 2) != 0;
        int B8 = c1521p.B();
        if (B8 == 0) {
            Arrays.fill(rVar.l, 0, rVar.f16464e, false);
            return;
        }
        if (B8 != rVar.f16464e) {
            StringBuilder k8 = U4.e.k("Senc sample count ", B8, " is different from fragment sample count");
            k8.append(rVar.f16464e);
            throw C1342E.a(null, k8.toString());
        }
        Arrays.fill(rVar.l, 0, B8, z8);
        int a2 = c1521p.a();
        C1521p c1521p2 = rVar.f16471n;
        c1521p2.G(a2);
        rVar.f16470k = true;
        rVar.f16472o = true;
        c1521p.i(c1521p2.f17717a, 0, c1521p2.f17719c);
        c1521p2.J(0);
        rVar.f16472o = false;
    }

    public static Pair g(long j9, C1521p c1521p) {
        long C8;
        long C9;
        C1521p c1521p2 = c1521p;
        c1521p2.J(8);
        int e9 = d.e(c1521p2.k());
        c1521p2.K(4);
        long z8 = c1521p2.z();
        if (e9 == 0) {
            C8 = c1521p2.z();
            C9 = c1521p2.z();
        } else {
            C8 = c1521p2.C();
            C9 = c1521p2.C();
        }
        long j10 = C9 + j9;
        String str = AbstractC1527v.f17731a;
        long U8 = AbstractC1527v.U(C8, 1000000L, z8, RoundingMode.DOWN);
        c1521p2.K(2);
        int D8 = c1521p2.D();
        int[] iArr = new int[D8];
        long[] jArr = new long[D8];
        long[] jArr2 = new long[D8];
        long[] jArr3 = new long[D8];
        long j11 = j10;
        long j12 = U8;
        int i9 = 0;
        while (i9 < D8) {
            int k2 = c1521p2.k();
            if ((Integer.MIN_VALUE & k2) != 0) {
                throw C1342E.a(null, "Unhandled indirect reference");
            }
            long z9 = c1521p2.z();
            iArr[i9] = k2 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            jArr[i9] = j11;
            jArr3[i9] = j12;
            C8 += z9;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long U9 = AbstractC1527v.U(C8, 1000000L, z8, RoundingMode.DOWN);
            jArr4[i9] = U9 - jArr5[i9];
            c1521p2.K(4);
            j11 += iArr[i9];
            i9++;
            D8 = D8;
            c1521p2 = c1521p;
            j12 = U9;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(U8), new a1.l(iArr, jArr, jArr2, jArr3));
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        SparseArray sparseArray = this.f16378e;
        int size = sparseArray.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((h) sparseArray.valueAt(i9)).e();
        }
        this.f16386o.clear();
        this.f16397z = 0;
        ((PriorityQueue) this.f16387p.f1418e).clear();
        this.f16359A = j10;
        this.f16385n.clear();
        b();
    }

    public final void b() {
        this.f16391t = 0;
        this.f16394w = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:370:0x00d3, code lost:
    
        r3 = r35.f16391t;
        r13 = r2.f16348b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x00de, code lost:
    
        if (r3 != 3) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x00e2, code lost:
    
        if (r2.m != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x00e4, code lost:
    
        r3 = r2.f16350d.f16478d[r2.f16352f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x00f3, code lost:
    
        r35.f16363E = r3;
        r3 = r2.f16350d.f16475a.f16450g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0101, code lost:
    
        if (java.util.Objects.equals(r3.f16970n, "video/avc") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0105, code lost:
    
        if ((r10 & 64) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0107, code lost:
    
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0119, code lost:
    
        r35.f16366H = !r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0121, code lost:
    
        if (r2.f16352f >= r2.f16355i) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0123, code lost:
    
        ((a1.n) r36).k(r35.f16363E, false);
        r1 = r2.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x012f, code lost:
    
        if (r1 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0132, code lost:
    
        r3 = r13.f16471n;
        r1 = r1.f16458d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0136, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0138, code lost:
    
        r3.K(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x013b, code lost:
    
        r1 = r2.f16352f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x013f, code lost:
    
        if (r13.f16470k == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0145, code lost:
    
        if (r13.l[r1] == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0147, code lost:
    
        r3.K(r3.D() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0153, code lost:
    
        if (r2.c() != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0155, code lost:
    
        r35.f16362D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0158, code lost:
    
        r35.f16391t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x015c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0166, code lost:
    
        if (r2.f16350d.f16475a.f16451h != r22) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0168, code lost:
    
        r35.f16363E -= 8;
        ((a1.n) r36).k(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0184, code lost:
    
        if ("audio/ac4".equals(r2.f16350d.f16475a.f16450g.f16970n) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0186, code lost:
    
        r35.f16364F = r2.d(r35.f16363E, 7);
        a1.AbstractC0350b.i(r35.f16363E, r11);
        r14 = 0;
        r2.f16347a.d(r11, 7, 0);
        r35.f16364F += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x01a9, code lost:
    
        r35.f16363E += r35.f16364F;
        r35.f16391t = 4;
        r35.f16365G = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x01a0, code lost:
    
        r14 = 0;
        r35.f16364F = r2.d(r35.f16363E, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x010a, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0112, code lost:
    
        if (java.util.Objects.equals(r3.f16970n, "video/hevc") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0116, code lost:
    
        if ((r10 & 128) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x00ed, code lost:
    
        r3 = r13.f16467h[r2.f16352f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x01b4, code lost:
    
        r3 = r2.f16350d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x01b8, code lost:
    
        if (r2.m != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x01ba, code lost:
    
        r13 = r3.f16480f[r2.f16352f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x01c7, code lost:
    
        if (r8 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x01c9, code lost:
    
        r13 = r8.a(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x01cd, code lost:
    
        r3 = r3.f16475a;
        r10 = r3.f16454k;
        r11 = r2.f16347a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x01d3, code lost:
    
        if (r10 == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x01d5, code lost:
    
        r15 = r35.f16380g;
        r4 = r15.f17717a;
        r4[0] = 0;
        r4[1] = 0;
        r4[r20] = 0;
        r10 = 4 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x01e5, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x01eb, code lost:
    
        if (r35.f16364F >= r35.f16363E) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x01ed, code lost:
    
        r2 = r35.f16365G;
        r12 = r3.f16450g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x01f1, code lost:
    
        if (r2 != 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x01f3, code lost:
    
        r2 = r35.f16370L.length;
        r2 = r3.f16454k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x01fa, code lost:
    
        if (r2 > 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x01fc, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0200, code lost:
    
        if (r35.f16366H != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0203, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x021f, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0220, code lost:
    
        r31 = r7;
        r32 = r8;
        ((a1.n) r36).d(r4, r10, r19 + r2, false);
        r15.J(0);
        r3 = r15.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0234, code lost:
    
        if (r3 < 0) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0236, code lost:
    
        r35.f16365G = r3 - r2;
        r3 = r35.f16379f;
        r3.J(0);
        r11.d(r3, 4, 0);
        r35.f16364F += 4;
        r35.f16363E += r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x024f, code lost:
    
        if (r35.f16370L.length <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0251, code lost:
    
        if (r2 <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0253, code lost:
    
        r3 = r4[4];
        r7 = java.util.Objects.equals(r12.f16970n, "video/avc");
        r8 = r12.f16969k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x025d, code lost:
    
        if (r7 != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0263, code lost:
    
        if (v0.AbstractC1341D.b(r8, "video/avc") == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0266, code lost:
    
        r19 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0277, code lost:
    
        if (java.util.Objects.equals(r12.f16970n, "video/hevc") != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x027d, code lost:
    
        if (v0.AbstractC1341D.b(r8, "video/hevc") == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x028c, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x028d, code lost:
    
        r35.f16367I = r7;
        r11.d(r15, r2, 0);
        r35.f16364F += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0298, code lost:
    
        if (r2 <= 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x029c, code lost:
    
        if (r35.f16366H != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x02a2, code lost:
    
        if (z0.o.c(r4, r2, r12) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x02a4, code lost:
    
        r35.f16366H = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x02a7, code lost:
    
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x02a9, code lost:
    
        r3 = r24;
        r7 = r31;
        r8 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0287, code lost:
    
        if (((r19 & 126) >> 1) != 39) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0289, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x026a, code lost:
    
        r19 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x026f, code lost:
    
        if ((r3 & 31) == 6) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x02b8, code lost:
    
        throw v0.C1342E.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0208, code lost:
    
        r2 = z0.o.d(r12);
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x021a, code lost:
    
        if ((r19 + r2) > (r35.f16363E - r35.f16364F)) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x021c, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x0206, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x02b9, code lost:
    
        r24 = r3;
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x02c2, code lost:
    
        if (r35.f16367I == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x02c4, code lost:
    
        r7 = r35.f16381h;
        r7.G(r2);
        r19 = r4;
        ((a1.n) r36).d(r7.f17717a, 0, r35.f16365G, false);
        r11.d(r7, r35.f16365G, 0);
        r2 = r35.f16365G;
        r3 = z0.o.m(r7.f17717a, r7.f17719c);
        r7.J(0);
        r7.I(r3);
        r3 = r12.f16972p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x02ee, code lost:
    
        if (r3 != (-1)) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x02f2, code lost:
    
        if (r9.f1414a == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x02f4, code lost:
    
        r9.k(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x02ff, code lost:
    
        r9.a(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x030b, code lost:
    
        if ((r17.a() & 4) == 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x030d, code lost:
    
        r9.c(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x031a, code lost:
    
        r35.f16364F += r2;
        r35.f16365G -= r2;
        r2 = r17;
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x02fa, code lost:
    
        if (r9.f1414a == r3) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x02fc, code lost:
    
        r9.k(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0311, code lost:
    
        r19 = r4;
        r2 = r11.a(r36, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0329, code lost:
    
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0346, code lost:
    
        r1 = r17.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x034c, code lost:
    
        if (r35.f16366H != false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x034e, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0351, code lost:
    
        r27 = r1;
        r1 = r17.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0357, code lost:
    
        if (r1 == null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0359, code lost:
    
        r30 = r1.f16457c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0360, code lost:
    
        r25 = r13;
        r11.b(r25, r27, r35.f16363E, 0, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0371, code lost:
    
        if (r31.isEmpty() != false) goto L527;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0373, code lost:
    
        r1 = (u1.g) r31.removeFirst();
        r35.f16397z -= r1.f16346c;
        r2 = r1.f16345b;
        r3 = r1.f16344a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0384, code lost:
    
        if (r2 == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0386, code lost:
    
        r3 = r3 + r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0388, code lost:
    
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x038a, code lost:
    
        if (r32 == null) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x038c, code lost:
    
        r3 = r2.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0390, code lost:
    
        r6 = r3;
        r3 = r35.f16369K;
        r4 = r3.length;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0395, code lost:
    
        if (r12 >= r4) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0397, code lost:
    
        r3[r12].b(r6, 1, r1.f16346c, r35.f16397z, null);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x03a5, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x03ac, code lost:
    
        if (r17.c() != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03ae, code lost:
    
        r35.f16362D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03b1, code lost:
    
        r35.f16391t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03b6, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x035e, code lost:
    
        r30 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x032e, code lost:
    
        r17 = r2;
        r31 = r7;
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0334, code lost:
    
        r2 = r35.f16364F;
        r3 = r35.f16363E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0338, code lost:
    
        if (r2 >= r3) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x033a, code lost:
    
        r35.f16364F += r11.a(r36, r3 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x01c1, code lost:
    
        r13 = r13.f16468i[r2.f16352f];
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x092d A[SYNTHETIC] */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(a1.r rVar, u uVar) {
        boolean z8;
        char c3;
        int i9;
        long j9;
        long j10;
        long z9;
        String str;
        String str2;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        while (true) {
            int i10 = this.f16391t;
            ArrayDeque arrayDeque = this.f16385n;
            SparseArray sparseArray = this.f16378e;
            boolean z10 = true;
            D2.n nVar = this.f16387p;
            C1521p c1521p = this.f16383j;
            x xVar = this.f16389r;
            if (i10 != 0) {
                ArrayDeque arrayDeque2 = this.f16386o;
                C1526u c1526u = this.f16384k;
                int i11 = this.f16375b;
                if (i10 != 1) {
                    long j16 = Long.MAX_VALUE;
                    if (i10 != 2) {
                        h hVar = this.f16362D;
                        if (hVar != null) {
                            z8 = true;
                            c3 = 2;
                            break;
                        }
                        int size = sparseArray.size();
                        c3 = 2;
                        h hVar2 = null;
                        int i12 = 0;
                        while (i12 < size) {
                            boolean z11 = z10;
                            h hVar3 = (h) sparseArray.valueAt(i12);
                            boolean z12 = hVar3.m;
                            if (z12 || hVar3.f16352f != hVar3.f16350d.f16476b) {
                                r rVar2 = hVar3.f16348b;
                                if (z12) {
                                    i9 = size;
                                    if (hVar3.f16354h == rVar2.f16463d) {
                                    }
                                } else {
                                    i9 = size;
                                }
                                long j17 = !z12 ? hVar3.f16350d.f16477c[hVar3.f16352f] : rVar2.f16465f[hVar3.f16354h];
                                if (j17 < j16) {
                                    hVar2 = hVar3;
                                    j16 = j17;
                                }
                            } else {
                                i9 = size;
                            }
                            i12++;
                            z10 = z11;
                            size = i9;
                        }
                        z8 = z10;
                        if (hVar2 == null) {
                            int i13 = (int) (this.f16396y - ((a1.n) rVar).f8368d);
                            if (i13 < 0) {
                                throw C1342E.a(null, "Offset to end of mdat was negative.");
                            }
                            ((a1.n) rVar).k(i13, false);
                            b();
                        } else {
                            int i14 = (int) ((!hVar2.m ? hVar2.f16350d.f16477c[hVar2.f16352f] : hVar2.f16348b.f16465f[hVar2.f16354h]) - ((a1.n) rVar).f8368d);
                            if (i14 < 0) {
                                AbstractC1506a.A("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                i14 = 0;
                            }
                            ((a1.n) rVar).k(i14, false);
                            this.f16362D = hVar2;
                            hVar = hVar2;
                        }
                    } else {
                        int size2 = sparseArray.size();
                        h hVar4 = null;
                        for (int i15 = 0; i15 < size2; i15++) {
                            r rVar3 = ((h) sparseArray.valueAt(i15)).f16348b;
                            if (rVar3.f16472o) {
                                long j18 = rVar3.f16462c;
                                if (j18 < j16) {
                                    hVar4 = (h) sparseArray.valueAt(i15);
                                    j16 = j18;
                                }
                            }
                        }
                        if (hVar4 == null) {
                            this.f16391t = 3;
                        } else {
                            int i16 = (int) (j16 - ((a1.n) rVar).f8368d);
                            if (i16 < 0) {
                                throw C1342E.a(null, "Offset to encryption data was negative.");
                            }
                            a1.n nVar2 = (a1.n) rVar;
                            nVar2.k(i16, false);
                            r rVar4 = hVar4.f16348b;
                            C1521p c1521p2 = rVar4.f16471n;
                            nVar2.d(c1521p2.f17717a, 0, c1521p2.f17719c, false);
                            c1521p2.J(0);
                            rVar4.f16472o = false;
                        }
                    }
                } else {
                    int i17 = (int) (this.f16393v - this.f16394w);
                    C1521p c1521p3 = this.f16395x;
                    if (c1521p3 != null) {
                        ((a1.n) rVar).d(c1521p3.f17717a, 8, i17, false);
                        int i18 = this.f16392u;
                        z0.d dVar = new z0.d(i18, c1521p3);
                        if (!arrayDeque.isEmpty()) {
                            ((z0.c) arrayDeque.peek()).f17906d.add(dVar);
                        } else if (i18 == 1936286840) {
                            a1.n nVar3 = (a1.n) rVar;
                            Pair g2 = g(nVar3.f8368d, c1521p3);
                            xVar.e((a1.l) g2.second);
                            if (!this.f16371M) {
                                this.f16361C = ((Long) g2.first).longValue();
                                this.f16368J.h((C) g2.second);
                                this.f16371M = true;
                            } else if ((i11 & 256) != 0 && !this.f16372N && ((LinkedHashMap) xVar.f2012b).size() > 1) {
                                this.f16373O = nVar3.f8368d;
                            }
                        } else if (i18 == 1701671783 && this.f16369K.length != 0) {
                            c1521p3.J(8);
                            int e9 = d.e(c1521p3.k());
                            if (e9 == 0) {
                                String s5 = c1521p3.s();
                                s5.getClass();
                                String s9 = c1521p3.s();
                                s9.getClass();
                                long z13 = c1521p3.z();
                                long z14 = c1521p3.z();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long U8 = AbstractC1527v.U(z14, 1000000L, z13, roundingMode);
                                long j19 = this.f16361C;
                                long j20 = j19 != -9223372036854775807L ? j19 + U8 : -9223372036854775807L;
                                long U9 = AbstractC1527v.U(c1521p3.z(), 1000L, z13, roundingMode);
                                long j21 = j20;
                                j9 = U8;
                                j10 = j21;
                                z9 = c1521p3.z();
                                str = s5;
                                str2 = s9;
                                j11 = U9;
                            } else if (e9 != 1) {
                                AbstractC1330t.i("Skipping unsupported emsg version: ", e9, "FragmentedMp4Extractor");
                            } else {
                                long z15 = c1521p3.z();
                                long C8 = c1521p3.C();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                j10 = AbstractC1527v.U(C8, 1000000L, z15, roundingMode2);
                                long U10 = AbstractC1527v.U(c1521p3.z(), 1000L, z15, roundingMode2);
                                long z16 = c1521p3.z();
                                String s10 = c1521p3.s();
                                s10.getClass();
                                String s11 = c1521p3.s();
                                s11.getClass();
                                z9 = z16;
                                str = s10;
                                str2 = s11;
                                j11 = U10;
                                j9 = -9223372036854775807L;
                            }
                            byte[] bArr = new byte[c1521p3.a()];
                            c1521p3.i(bArr, 0, c1521p3.a());
                            C1521p c1521p4 = new C1521p(this.l.M(new C0968a(str, str2, j11, z9, bArr)));
                            int a2 = c1521p4.a();
                            for (I i19 : this.f16369K) {
                                c1521p4.J(0);
                                i19.d(c1521p4, a2, 0);
                            }
                            if (j10 == -9223372036854775807L) {
                                arrayDeque2.addLast(new g(a2, j9, true));
                                this.f16397z += a2;
                            } else if (!arrayDeque2.isEmpty()) {
                                arrayDeque2.addLast(new g(a2, j10, false));
                                this.f16397z += a2;
                            } else if (c1526u == null || c1526u.e()) {
                                if (c1526u != null) {
                                    j10 = c1526u.a(j10);
                                }
                                long j22 = j10;
                                for (I i20 : this.f16369K) {
                                    i20.b(j22, 1, a2, 0, null);
                                }
                            } else {
                                arrayDeque2.addLast(new g(a2, j10, false));
                                this.f16397z += a2;
                            }
                        }
                    } else {
                        ((a1.n) rVar).k(i17, false);
                    }
                    h(((a1.n) rVar).f8368d);
                }
            } else {
                int i21 = this.f16394w;
                C1521p c1521p5 = this.m;
                if (i21 == 0) {
                    j12 = 0;
                    if (!((a1.n) rVar).d(c1521p5.f17717a, 0, 8, true)) {
                        long j23 = this.f16373O;
                        if (j23 == -1) {
                            nVar.c(0);
                            return -1;
                        }
                        uVar.f8384a = j23;
                        this.f16373O = -1L;
                        a1.s sVar = this.f16368J;
                        xVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (a1.l lVar : ((LinkedHashMap) xVar.f2012b).values()) {
                            arrayList.add(lVar.f8353b);
                            arrayList2.add(lVar.f8354c);
                            arrayList3.add(lVar.f8355d);
                            arrayList4.add(lVar.f8356e);
                        }
                        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
                        long j24 = 0;
                        for (int[] iArr2 : iArr) {
                            j24 += iArr2.length;
                        }
                        int i22 = (int) j24;
                        u2.i.i(j24 == ((long) i22), "the total number of elements (%s) in the arrays must fit in an int", j24);
                        int[] iArr3 = new int[i22];
                        int i23 = 0;
                        for (int[] iArr4 : iArr) {
                            System.arraycopy(iArr4, 0, iArr3, i23, iArr4.length);
                            i23 += iArr4.length;
                        }
                        sVar.h(new a1.l(iArr3, E2.e.e((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), E2.e.e((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), E2.e.e((long[][]) arrayList4.toArray(new long[arrayList4.size()][]))));
                        this.f16372N = true;
                        return 1;
                    }
                    this.f16394w = 8;
                    c1521p5.J(0);
                    this.f16393v = c1521p5.z();
                    this.f16392u = c1521p5.k();
                } else {
                    j12 = 0;
                }
                long j25 = this.f16393v;
                if (j25 == 1) {
                    ((a1.n) rVar).d(c1521p5.f17717a, 8, 8, false);
                    this.f16394w += 8;
                    this.f16393v = c1521p5.C();
                } else if (j25 == j12) {
                    long j26 = ((a1.n) rVar).f8367c;
                    if (j26 == -1 && !arrayDeque.isEmpty()) {
                        j26 = ((z0.c) arrayDeque.peek()).f17905c;
                    }
                    if (j26 != -1) {
                        j13 = -1;
                        this.f16393v = (j26 - ((a1.n) rVar).f8368d) + this.f16394w;
                        j14 = this.f16393v;
                        int i24 = this.f16394w;
                        j15 = i24;
                        if (j14 >= j15) {
                            throw C1342E.c("Atom size less than header length (unsupported).");
                        }
                        if (this.f16373O != j13) {
                            if (this.f16392u == 1936286840) {
                                c1521p.G((int) j14);
                                System.arraycopy(c1521p5.f17717a, 0, c1521p.f17717a, 0, 8);
                                ((a1.n) rVar).d(c1521p.f17717a, 8, (int) (this.f16393v - this.f16394w), false);
                                xVar.e((a1.l) g(((a1.n) rVar).u(), c1521p).second);
                            } else {
                                ((a1.n) rVar).k((int) (j14 - j15), true);
                            }
                            b();
                        } else {
                            long j27 = ((a1.n) rVar).f8368d - i24;
                            int i25 = this.f16392u;
                            if ((i25 == 1836019558 || i25 == 1835295092) && !this.f16371M) {
                                this.f16368J.h(new v(this.f16360B, j27));
                                this.f16371M = true;
                            }
                            if (this.f16392u == 1836019558) {
                                int size3 = sparseArray.size();
                                for (int i26 = 0; i26 < size3; i26++) {
                                    r rVar5 = ((h) sparseArray.valueAt(i26)).f16348b;
                                    rVar5.getClass();
                                    rVar5.f16462c = j27;
                                    rVar5.f16461b = j27;
                                }
                            }
                            int i27 = this.f16392u;
                            if (i27 == 1835295092) {
                                this.f16362D = null;
                                this.f16396y = j27 + this.f16393v;
                                this.f16391t = 2;
                            } else if (i27 == 1836019574 || i27 == 1953653099 || i27 == 1835297121 || i27 == 1835626086 || i27 == 1937007212 || i27 == 1836019558 || i27 == 1953653094 || i27 == 1836475768 || i27 == 1701082227 || i27 == 1835365473) {
                                a1.n nVar4 = (a1.n) rVar;
                                long j28 = nVar4.f8368d;
                                long j29 = this.f16393v;
                                long j30 = (j28 + j29) - 8;
                                if (j29 != this.f16394w && i27 == 1835365473) {
                                    c1521p.G(8);
                                    nVar4.t(c1521p.f17717a, 0, 8, false);
                                    d.a(c1521p);
                                    nVar4.k(c1521p.f17718b, false);
                                    nVar4.f8370f = 0;
                                }
                                arrayDeque.push(new z0.c(this.f16392u, j30));
                                if (this.f16393v == this.f16394w) {
                                    h(j30);
                                } else {
                                    b();
                                }
                            } else if (i27 == 1751411826 || i27 == 1835296868 || i27 == 1836476516 || i27 == 1936286840 || i27 == 1937011556 || i27 == 1937011827 || i27 == 1668576371 || i27 == 1937011555 || i27 == 1937011578 || i27 == 1937013298 || i27 == 1937007471 || i27 == 1668232756 || i27 == 1937011571 || i27 == 1952867444 || i27 == 1952868452 || i27 == 1953196132 || i27 == 1953654136 || i27 == 1953658222 || i27 == 1886614376 || i27 == 1935763834 || i27 == 1935763823 || i27 == 1936027235 || i27 == 1970628964 || i27 == 1935828848 || i27 == 1936158820 || i27 == 1701606260 || i27 == 1835362404 || i27 == 1701671783 || i27 == 1969517665 || i27 == 1801812339 || i27 == 1768715124) {
                                if (this.f16394w != 8) {
                                    throw C1342E.c("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.f16393v > 2147483647L) {
                                    throw C1342E.c("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                C1521p c1521p6 = new C1521p((int) this.f16393v);
                                System.arraycopy(c1521p5.f17717a, 0, c1521p6.f17717a, 0, 8);
                                this.f16395x = c1521p6;
                                this.f16391t = 1;
                            } else {
                                if (this.f16393v > 2147483647L) {
                                    throw C1342E.c("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.f16395x = null;
                                this.f16391t = 1;
                            }
                        }
                    }
                }
                j13 = -1;
                j14 = this.f16393v;
                int i242 = this.f16394w;
                j15 = i242;
                if (j14 >= j15) {
                }
            }
        }
    }

    @Override // a1.q
    public final List e() {
        return this.f16390s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0479, code lost:
    
        if ((y0.AbstractC1527v.U(r42, 1000000, r3.f16447d, r48) + y0.AbstractC1527v.U(r5[0], 1000000, r3.f16446c, r48)) >= r3.f16448e) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x08a8, code lost:
    
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x08ab, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j9) {
        C1340C c1340c;
        e eVar;
        ArrayList arrayList;
        int i9;
        e eVar2;
        int i10;
        ArrayList arrayList2;
        SparseArray sparseArray;
        boolean z8;
        ArrayList arrayList3;
        int i11;
        int i12;
        ArrayList arrayList4;
        int i13;
        int i14;
        int i15;
        String str;
        SparseArray sparseArray2;
        int i16;
        h hVar;
        int i17;
        byte[] bArr;
        int i18;
        boolean z9;
        int i19;
        int i20;
        int i21;
        ArrayList arrayList5;
        SparseArray sparseArray3;
        int i22;
        boolean z10;
        boolean z11;
        int i23;
        int i24;
        int i25;
        e eVar3;
        int i26;
        p pVar;
        long[] jArr;
        while (true) {
            ArrayDeque arrayDeque = this.f16385n;
            if (arrayDeque.isEmpty() || ((z0.c) arrayDeque.peek()).f17905c != j9) {
                break;
            }
            z0.c cVar = (z0.c) arrayDeque.pop();
            int i27 = cVar.f240b;
            SparseArray sparseArray4 = this.f16378e;
            ArrayList arrayList6 = cVar.f17906d;
            int i28 = this.f16375b;
            int i29 = 12;
            int i30 = 2;
            int i31 = 16;
            p pVar2 = this.f16376c;
            if (i27 == 1836019574) {
                AbstractC1506a.h("Unexpected moov box.", pVar2 == null);
                C1369l c3 = c(arrayList6);
                z0.c A8 = cVar.A(1836475768);
                A8.getClass();
                SparseArray sparseArray5 = new SparseArray();
                ArrayList arrayList7 = A8.f17906d;
                int size = arrayList7.size();
                long j10 = -9223372036854775807L;
                int i32 = 0;
                while (i32 < size) {
                    z0.d dVar = (z0.d) arrayList7.get(i32);
                    int i33 = dVar.f240b;
                    C1521p c1521p = dVar.f17908c;
                    if (i33 == 1953654136) {
                        c1521p.J(i29);
                        arrayList2 = arrayList7;
                        Pair create = Pair.create(Integer.valueOf(c1521p.k()), new e(c1521p.k() - 1, c1521p.k(), c1521p.k(), c1521p.k()));
                        sparseArray5.put(((Integer) create.first).intValue(), (e) create.second);
                    } else {
                        arrayList2 = arrayList7;
                        if (i33 == 1835362404) {
                            c1521p.J(8);
                            j10 = d.e(c1521p.k()) == 0 ? c1521p.z() : c1521p.C();
                        }
                    }
                    i32++;
                    arrayList7 = arrayList2;
                    i29 = 12;
                }
                int i34 = 0;
                z0.c A9 = cVar.A(1835365473);
                C1340C f9 = A9 != null ? d.f(A9) : null;
                y yVar = new y();
                z0.d B8 = cVar.B(1969517665);
                if (B8 != null) {
                    c1340c = d.k(B8);
                    yVar.b(c1340c);
                } else {
                    c1340c = null;
                }
                z0.d B9 = cVar.B(1836476516);
                B9.getClass();
                C1340C c1340c2 = new C1340C(d.g(B9.f17908c));
                ArrayList j11 = d.j(cVar, yVar, j10, c3, (i28 & 16) != 0, false, new f(this));
                int size2 = j11.size();
                if (sparseArray4.size() == 0) {
                    String c9 = o.c(j11);
                    int i35 = 0;
                    while (i35 < size2) {
                        s sVar = (s) j11.get(i35);
                        p pVar3 = sVar.f16475a;
                        I w9 = this.f16368J.w(i35, pVar3.f16445b);
                        w9.getClass();
                        C1372o c1372o = pVar3.f16450g;
                        C1371n a2 = c1372o.a();
                        String str2 = c9;
                        a2.l = AbstractC1341D.n(str2);
                        int i36 = pVar3.f16445b;
                        int i37 = i35;
                        if (i36 == 1) {
                            int i38 = yVar.f8401a;
                            arrayList = j11;
                            i9 = size2;
                            if (i38 != -1 && (i10 = yVar.f8402b) != -1) {
                                a2.f16913H = i38;
                                a2.f16914I = i10;
                            }
                        } else {
                            arrayList = j11;
                            i9 = size2;
                        }
                        o.l(i36, f9, a2, c1372o.l, c1340c, c1340c2);
                        int size3 = sparseArray5.size();
                        int i39 = pVar3.f16444a;
                        if (size3 == 1) {
                            eVar2 = (e) sparseArray5.valueAt(i34);
                        } else {
                            eVar2 = (e) sparseArray5.get(i39);
                            eVar2.getClass();
                        }
                        sparseArray4.put(i39, new h(w9, sVar, eVar2, new C1372o(a2)));
                        this.f16360B = Math.max(this.f16360B, pVar3.f16448e);
                        i35 = i37 + 1;
                        c9 = str2;
                        j11 = arrayList;
                        size2 = i9;
                        i34 = 0;
                    }
                    this.f16368J.j();
                } else {
                    ArrayList arrayList8 = j11;
                    AbstractC1506a.i(sparseArray4.size() == size2);
                    int i40 = 0;
                    while (i40 < size2) {
                        ArrayList arrayList9 = arrayList8;
                        s sVar2 = (s) arrayList9.get(i40);
                        p pVar4 = sVar2.f16475a;
                        h hVar2 = (h) sparseArray4.get(pVar4.f16444a);
                        if (sparseArray5.size() == 1) {
                            eVar = (e) sparseArray5.valueAt(0);
                        } else {
                            eVar = (e) sparseArray5.get(pVar4.f16444a);
                            eVar.getClass();
                        }
                        hVar2.f16350d = sVar2;
                        hVar2.f16351e = eVar;
                        hVar2.f16347a.c(hVar2.f16356j);
                        hVar2.e();
                        i40++;
                        arrayList8 = arrayList9;
                    }
                }
            } else {
                SparseArray sparseArray6 = sparseArray4;
                String str3 = null;
                int i41 = 4;
                if (i27 == 1836019558) {
                    boolean z12 = pVar2 != null;
                    ArrayList arrayList10 = cVar.f17907e;
                    int size4 = arrayList10.size();
                    int i42 = 0;
                    while (i42 < size4) {
                        z0.c cVar2 = (z0.c) arrayList10.get(i42);
                        if (cVar2.f240b == 1953653094) {
                            z0.d B10 = cVar2.B(1952868452);
                            B10.getClass();
                            C1521p c1521p2 = B10.f17908c;
                            c1521p2.J(8);
                            int k2 = c1521p2.k();
                            byte[] bArr2 = d.f16338a;
                            h hVar3 = (h) (z12 ? sparseArray6.valueAt(0) : sparseArray6.get(c1521p2.k()));
                            if (hVar3 == null) {
                                hVar = str3;
                                sparseArray2 = sparseArray6;
                                z8 = z12;
                            } else {
                                int i43 = k2 & 1;
                                r rVar = hVar3.f16348b;
                                if (i43 != 0) {
                                    sparseArray2 = sparseArray6;
                                    long C8 = c1521p2.C();
                                    rVar.f16461b = C8;
                                    rVar.f16462c = C8;
                                } else {
                                    sparseArray2 = sparseArray6;
                                }
                                e eVar4 = hVar3.f16351e;
                                int k8 = (k2 & 2) != 0 ? c1521p2.k() - 1 : eVar4.f16339a;
                                int k9 = (k2 & 8) != 0 ? c1521p2.k() : eVar4.f16340b;
                                if ((k2 & 16) != 0) {
                                    z8 = z12;
                                    i16 = c1521p2.k();
                                } else {
                                    z8 = z12;
                                    i16 = eVar4.f16341c;
                                }
                                rVar.f16460a = new e(k8, k9, i16, (k2 & 32) != 0 ? c1521p2.k() : eVar4.f16342d);
                                hVar = hVar3;
                            }
                            if (hVar == 0) {
                                arrayList3 = arrayList10;
                                i11 = size4;
                                i12 = i42;
                                arrayList4 = arrayList6;
                                sparseArray = sparseArray2;
                                i13 = i30;
                                i14 = i31;
                                i15 = i41;
                                str = null;
                            } else {
                                r rVar2 = hVar.f16348b;
                                long j12 = rVar2.f16473p;
                                boolean z13 = rVar2.f16474q;
                                hVar.e();
                                hVar.m = true;
                                z0.d B11 = cVar2.B(1952867444);
                                if (B11 == null || (i28 & 2) != 0) {
                                    rVar2.f16473p = j12;
                                    rVar2.f16474q = z13;
                                } else {
                                    C1521p c1521p3 = B11.f17908c;
                                    c1521p3.J(8);
                                    rVar2.f16473p = d.e(c1521p3.k()) == 1 ? c1521p3.C() : c1521p3.z();
                                    rVar2.f16474q = true;
                                }
                                ArrayList arrayList11 = cVar2.f17906d;
                                int size5 = arrayList11.size();
                                int i44 = 0;
                                int i45 = 0;
                                int i46 = 0;
                                while (true) {
                                    i17 = 1953658222;
                                    if (i44 >= size5) {
                                        break;
                                    }
                                    ArrayList arrayList12 = arrayList10;
                                    z0.d dVar2 = (z0.d) arrayList11.get(i44);
                                    int i47 = size4;
                                    if (dVar2.f240b == 1953658222) {
                                        C1521p c1521p4 = dVar2.f17908c;
                                        c1521p4.J(12);
                                        int B12 = c1521p4.B();
                                        if (B12 > 0) {
                                            i46 += B12;
                                            i45++;
                                            i44++;
                                            size4 = i47;
                                            arrayList10 = arrayList12;
                                        }
                                    }
                                    i44++;
                                    size4 = i47;
                                    arrayList10 = arrayList12;
                                }
                                arrayList3 = arrayList10;
                                i11 = size4;
                                hVar.f16354h = 0;
                                hVar.f16353g = 0;
                                hVar.f16352f = 0;
                                rVar2.f16463d = i45;
                                rVar2.f16464e = i46;
                                if (rVar2.f16466g.length < i45) {
                                    rVar2.f16465f = new long[i45];
                                    rVar2.f16466g = new int[i45];
                                }
                                if (rVar2.f16467h.length < i46) {
                                    int i48 = (i46 * 125) / 100;
                                    rVar2.f16467h = new int[i48];
                                    rVar2.f16468i = new long[i48];
                                    rVar2.f16469j = new boolean[i48];
                                    rVar2.l = new boolean[i48];
                                }
                                int i49 = 0;
                                int i50 = 0;
                                int i51 = 0;
                                while (true) {
                                    long j13 = 0;
                                    if (i49 < size5) {
                                        z0.d dVar3 = (z0.d) arrayList11.get(i49);
                                        if (dVar3.f240b == i17) {
                                            int i52 = i50 + 1;
                                            C1521p c1521p5 = dVar3.f17908c;
                                            c1521p5.J(8);
                                            int k10 = c1521p5.k();
                                            byte[] bArr3 = d.f16338a;
                                            i19 = size5;
                                            s sVar3 = hVar.f16350d;
                                            i20 = i49;
                                            e eVar5 = rVar2.f16460a;
                                            String str4 = AbstractC1527v.f17731a;
                                            int i53 = i50;
                                            rVar2.f16466g[i53] = c1521p5.B();
                                            long[] jArr2 = rVar2.f16465f;
                                            int i54 = i51;
                                            long j14 = rVar2.f16461b;
                                            jArr2[i53] = j14;
                                            if ((k10 & 1) != 0) {
                                                jArr2[i53] = j14 + c1521p5.k();
                                            }
                                            boolean z14 = (k10 & 4) != 0;
                                            int i55 = eVar5.f16342d;
                                            if (z14) {
                                                i55 = c1521p5.k();
                                            }
                                            boolean z15 = (k10 & 256) != 0;
                                            boolean z16 = z14;
                                            boolean z17 = (k10 & 512) != 0;
                                            boolean z18 = (k10 & 1024) != 0;
                                            boolean z19 = (k10 & 2048) != 0;
                                            p pVar5 = sVar3.f16475a;
                                            boolean z20 = z18;
                                            long[] jArr3 = pVar5.f16452i;
                                            i21 = i42;
                                            if (jArr3 == null || jArr3.length != 1 || (jArr = pVar5.f16453j) == null) {
                                                i22 = i55;
                                                z10 = z15;
                                            } else {
                                                long j15 = jArr3[0];
                                                if (j15 == 0) {
                                                    i22 = i55;
                                                    z10 = z15;
                                                } else {
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    i22 = i55;
                                                    z10 = z15;
                                                }
                                                j13 = jArr[0];
                                            }
                                            int[] iArr = rVar2.f16467h;
                                            long[] jArr4 = rVar2.f16468i;
                                            boolean[] zArr = rVar2.f16469j;
                                            int i56 = i22;
                                            boolean z21 = pVar5.f16445b == i30 && (i28 & 1) != 0;
                                            int i57 = i54 + rVar2.f16466g[i53];
                                            arrayList5 = arrayList6;
                                            long j16 = rVar2.f16473p;
                                            int i58 = i54;
                                            while (i58 < i57) {
                                                if (z10) {
                                                    z11 = z21;
                                                    i23 = c1521p5.k();
                                                } else {
                                                    z11 = z21;
                                                    i23 = eVar5.f16340b;
                                                }
                                                int i59 = i57;
                                                if (i23 < 0) {
                                                    throw C1342E.a(null, "Unexpected negative value: " + i23);
                                                }
                                                if (z17) {
                                                    i24 = i58;
                                                    i25 = c1521p5.k();
                                                } else {
                                                    i24 = i58;
                                                    i25 = eVar5.f16341c;
                                                }
                                                if (i25 < 0) {
                                                    throw C1342E.a(null, "Unexpected negative value: " + i25);
                                                }
                                                int k11 = z20 ? c1521p5.k() : (i24 == 0 && z16) ? i56 : eVar5.f16342d;
                                                if (z19) {
                                                    eVar3 = eVar5;
                                                    i26 = c1521p5.k();
                                                } else {
                                                    eVar3 = eVar5;
                                                    i26 = 0;
                                                }
                                                SparseArray sparseArray7 = sparseArray2;
                                                int i60 = i52;
                                                long U8 = AbstractC1527v.U((i26 + j16) - j13, 1000000L, pVar5.f16446c, RoundingMode.DOWN);
                                                jArr4[i24] = U8;
                                                if (rVar2.f16474q) {
                                                    pVar = pVar5;
                                                } else {
                                                    pVar = pVar5;
                                                    jArr4[i24] = U8 + hVar.f16350d.f16482h;
                                                }
                                                iArr[i24] = i25;
                                                zArr[i24] = ((k11 >> 16) & 1) == 0 && (!z11 || i24 == 0);
                                                j16 += i23;
                                                i58 = i24 + 1;
                                                i57 = i59;
                                                z21 = z11;
                                                eVar5 = eVar3;
                                                sparseArray2 = sparseArray7;
                                                i52 = i60;
                                                pVar5 = pVar;
                                            }
                                            sparseArray3 = sparseArray2;
                                            rVar2.f16473p = j16;
                                            i51 = i57;
                                            i50 = i52;
                                        } else {
                                            i19 = size5;
                                            i20 = i49;
                                            i21 = i42;
                                            arrayList5 = arrayList6;
                                            sparseArray3 = sparseArray2;
                                        }
                                        i49 = i20 + 1;
                                        size5 = i19;
                                        i42 = i21;
                                        arrayList6 = arrayList5;
                                        sparseArray2 = sparseArray3;
                                        i17 = 1953658222;
                                        i30 = 2;
                                    } else {
                                        i12 = i42;
                                        arrayList4 = arrayList6;
                                        sparseArray = sparseArray2;
                                        s sVar4 = hVar.f16350d;
                                        e eVar6 = rVar2.f16460a;
                                        eVar6.getClass();
                                        q[] qVarArr = sVar4.f16475a.l;
                                        q qVar = qVarArr == null ? null : qVarArr[eVar6.f16339a];
                                        z0.d B13 = cVar2.B(1935763834);
                                        if (B13 != null) {
                                            qVar.getClass();
                                            C1521p c1521p6 = B13.f17908c;
                                            c1521p6.J(8);
                                            int k12 = c1521p6.k();
                                            byte[] bArr4 = d.f16338a;
                                            if ((k12 & 1) == 1) {
                                                c1521p6.K(8);
                                            }
                                            int x8 = c1521p6.x();
                                            int B14 = c1521p6.B();
                                            if (B14 > rVar2.f16464e) {
                                                StringBuilder k13 = U4.e.k("Saiz sample count ", B14, " is greater than fragment sample count");
                                                k13.append(rVar2.f16464e);
                                                throw C1342E.a(null, k13.toString());
                                            }
                                            int i61 = qVar.f16458d;
                                            if (x8 == 0) {
                                                boolean[] zArr2 = rVar2.l;
                                                i18 = 0;
                                                for (int i62 = 0; i62 < B14; i62++) {
                                                    int x9 = c1521p6.x();
                                                    i18 += x9;
                                                    zArr2[i62] = x9 > i61;
                                                }
                                                z9 = false;
                                            } else {
                                                i18 = x8 * B14;
                                                z9 = false;
                                                Arrays.fill(rVar2.l, 0, B14, x8 > i61);
                                            }
                                            Arrays.fill(rVar2.l, B14, rVar2.f16464e, z9);
                                            if (i18 > 0) {
                                                rVar2.f16471n.G(i18);
                                                rVar2.f16470k = true;
                                                rVar2.f16472o = true;
                                            }
                                        }
                                        z0.d B15 = cVar2.B(1935763823);
                                        if (B15 != null) {
                                            C1521p c1521p7 = B15.f17908c;
                                            c1521p7.J(8);
                                            int k14 = c1521p7.k();
                                            byte[] bArr5 = d.f16338a;
                                            if ((k14 & 1) == 1) {
                                                c1521p7.K(8);
                                            }
                                            int B16 = c1521p7.B();
                                            if (B16 != 1) {
                                                throw C1342E.a(null, "Unexpected saio entry count: " + B16);
                                            }
                                            rVar2.f16462c += d.e(k14) == 0 ? c1521p7.z() : c1521p7.C();
                                        }
                                        str = null;
                                        z0.d B17 = cVar2.B(1936027235);
                                        if (B17 != null) {
                                            f(B17.f17908c, 0, rVar2);
                                        }
                                        String str5 = qVar != null ? qVar.f16456b : null;
                                        C1521p c1521p8 = null;
                                        C1521p c1521p9 = null;
                                        for (int i63 = 0; i63 < arrayList11.size(); i63++) {
                                            z0.d dVar4 = (z0.d) arrayList11.get(i63);
                                            C1521p c1521p10 = dVar4.f17908c;
                                            int i64 = dVar4.f240b;
                                            if (i64 == 1935828848) {
                                                c1521p10.J(12);
                                                if (c1521p10.k() == 1936025959) {
                                                    c1521p9 = c1521p10;
                                                }
                                            } else if (i64 == 1936158820) {
                                                c1521p10.J(12);
                                                if (c1521p10.k() == 1936025959) {
                                                    c1521p8 = c1521p10;
                                                }
                                            }
                                        }
                                        if (c1521p9 == null || c1521p8 == null) {
                                            i15 = i41;
                                            i13 = 2;
                                        } else {
                                            c1521p9.J(8);
                                            int e9 = d.e(c1521p9.k());
                                            i15 = i41;
                                            c1521p9.K(i15);
                                            if (e9 == 1) {
                                                c1521p9.K(i15);
                                            }
                                            if (c1521p9.k() != 1) {
                                                throw C1342E.c("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            c1521p8.J(8);
                                            int e10 = d.e(c1521p8.k());
                                            c1521p8.K(i15);
                                            if (e10 != 1) {
                                                i13 = 2;
                                                if (e10 >= 2) {
                                                    c1521p8.K(i15);
                                                }
                                            } else {
                                                if (c1521p8.z() == 0) {
                                                    throw C1342E.c("Variable length description in sgpd found (unsupported)");
                                                }
                                                i13 = 2;
                                            }
                                            if (c1521p8.z() != 1) {
                                                throw C1342E.c("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            c1521p8.K(1);
                                            int x10 = c1521p8.x();
                                            int i65 = (x10 & 240) >> 4;
                                            int i66 = x10 & 15;
                                            boolean z22 = c1521p8.x() == 1;
                                            if (z22) {
                                                int x11 = c1521p8.x();
                                                int i67 = i31;
                                                byte[] bArr6 = new byte[i67];
                                                c1521p8.i(bArr6, 0, i67);
                                                if (x11 == 0) {
                                                    int x12 = c1521p8.x();
                                                    byte[] bArr7 = new byte[x12];
                                                    c1521p8.i(bArr7, 0, x12);
                                                    bArr = bArr7;
                                                } else {
                                                    bArr = null;
                                                }
                                                rVar2.f16470k = true;
                                                rVar2.m = new q(z22, str5, x11, bArr6, i65, i66, bArr);
                                            }
                                        }
                                        int size6 = arrayList11.size();
                                        for (int i68 = 0; i68 < size6; i68++) {
                                            z0.d dVar5 = (z0.d) arrayList11.get(i68);
                                            if (dVar5.f240b == 1970628964) {
                                                C1521p c1521p11 = dVar5.f17908c;
                                                c1521p11.J(8);
                                                byte[] bArr8 = this.f16382i;
                                                c1521p11.i(bArr8, 0, 16);
                                                if (Arrays.equals(bArr8, P)) {
                                                    f(c1521p11, 16, rVar2);
                                                }
                                            }
                                        }
                                        i14 = 16;
                                    }
                                }
                            }
                        } else {
                            sparseArray = sparseArray6;
                            z8 = z12;
                            arrayList3 = arrayList10;
                            i11 = size4;
                            i12 = i42;
                            arrayList4 = arrayList6;
                            i13 = i30;
                            i14 = i31;
                            i15 = i41;
                            str = str3;
                        }
                        i42 = i12 + 1;
                        str3 = str;
                        i41 = i15;
                        i30 = i13;
                        i31 = i14;
                        z12 = z8;
                        size4 = i11;
                        arrayList10 = arrayList3;
                        arrayList6 = arrayList4;
                        sparseArray6 = sparseArray;
                    }
                    String str6 = str3;
                    SparseArray sparseArray8 = sparseArray6;
                    C1369l c10 = c(arrayList6);
                    if (c10 != null) {
                        int size7 = sparseArray8.size();
                        int i69 = 0;
                        while (i69 < size7) {
                            SparseArray sparseArray9 = sparseArray8;
                            h hVar4 = (h) sparseArray9.valueAt(i69);
                            s sVar5 = hVar4.f16350d;
                            e eVar7 = hVar4.f16348b.f16460a;
                            String str7 = AbstractC1527v.f17731a;
                            int i70 = eVar7.f16339a;
                            q[] qVarArr2 = sVar5.f16475a.l;
                            q qVar2 = qVarArr2 == null ? str6 : qVarArr2[i70];
                            C1369l a4 = c10.a(qVar2 != 0 ? qVar2.f16456b : str6);
                            C1371n a6 = hVar4.f16356j.a();
                            a6.f16934q = a4;
                            hVar4.f16347a.c(new C1372o(a6));
                            i69++;
                            sparseArray8 = sparseArray9;
                        }
                    }
                    SparseArray sparseArray10 = sparseArray8;
                    if (this.f16359A != -9223372036854775807L) {
                        int size8 = sparseArray10.size();
                        for (int i71 = 0; i71 < size8; i71++) {
                            h hVar5 = (h) sparseArray10.valueAt(i71);
                            long j17 = this.f16359A;
                            int i72 = hVar5.f16352f;
                            while (true) {
                                r rVar3 = hVar5.f16348b;
                                if (i72 < rVar3.f16464e && rVar3.f16468i[i72] <= j17) {
                                    if (rVar3.f16469j[i72]) {
                                        hVar5.f16355i = i72;
                                    }
                                    i72++;
                                }
                            }
                        }
                        this.f16359A = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((z0.c) arrayDeque.peek()).f17907e.add(cVar);
                }
            }
        }
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        i0 i0Var;
        G m = o.m(rVar, true, false);
        if (m != null) {
            i0Var = AbstractC1451L.H(m);
        } else {
            C1448I c1448i = AbstractC1451L.f17499b;
            i0Var = i0.f17552e;
        }
        this.f16390s = i0Var;
        return m == null;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        int i9;
        String str;
        int i10 = this.f16375b;
        if ((i10 & 32) == 0) {
            sVar = new C0010c(sVar, this.f16374a);
        }
        this.f16368J = sVar;
        b();
        I[] iArr = new I[2];
        this.f16369K = iArr;
        F0.r rVar = this.f16388q;
        if (rVar != null) {
            iArr[0] = rVar;
            i9 = 1;
        } else {
            i9 = 0;
        }
        int i11 = 100;
        if ((i10 & 4) != 0) {
            iArr[i9] = this.f16368J.w(100, 5);
            i11 = 101;
            i9++;
        }
        I[] iArr2 = (I[]) AbstractC1527v.O(i9, this.f16369K);
        this.f16369K = iArr2;
        for (I i12 : iArr2) {
            i12.c(f16358Q);
        }
        List list = this.f16377d;
        this.f16370L = new I[list.size()];
        int i13 = 0;
        while (i13 < this.f16370L.length) {
            I w9 = this.f16368J.w(i11, 3);
            w9.c((C1372o) list.get(i13));
            this.f16370L[i13] = w9;
            i13++;
            i11++;
        }
        p pVar = this.f16376c;
        if (pVar != null) {
            C1372o c1372o = pVar.f16450g;
            C1371n a2 = c1372o.a();
            String str2 = c1372o.f16970n;
            if (AbstractC1341D.m(str2)) {
                str = "video/mp4";
            } else if (AbstractC1341D.i(str2)) {
                str = "audio/mp4";
            } else {
                if (AbstractC1341D.k(str2)) {
                    if (Objects.equals(str2, "image/heic")) {
                        str = "image/heif";
                    } else if (Objects.equals(str2, "image/avif")) {
                        str = "image/avif";
                    }
                }
                str = "application/mp4";
            }
            a2.l = AbstractC1341D.n(str);
            this.f16378e.put(0, new h(this.f16368J.w(0, pVar.f16445b), new s(this.f16376c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new e(0, 0, 0, 0), new C1372o(a2)));
            this.f16368J.j();
        }
    }

    @Override // a1.q
    public final void release() {
    }
}
