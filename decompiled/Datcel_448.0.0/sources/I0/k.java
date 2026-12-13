package I0;

import H1.C0043a;
import H1.C0045c;
import H1.C0046d;
import H1.C0048f;
import H1.F;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.metadata.HttpHeaders;
import t1.C1263d;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class k extends T0.k {

    /* renamed from: Z, reason: collision with root package name */
    public static final AtomicInteger f3057Z = new AtomicInteger();

    /* renamed from: A, reason: collision with root package name */
    public final boolean f3058A;

    /* renamed from: B, reason: collision with root package name */
    public final int f3059B;

    /* renamed from: C, reason: collision with root package name */
    public final A0.h f3060C;

    /* renamed from: D, reason: collision with root package name */
    public final A0.k f3061D;

    /* renamed from: E, reason: collision with root package name */
    public final b f3062E;

    /* renamed from: F, reason: collision with root package name */
    public final boolean f3063F;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f3064G;

    /* renamed from: H, reason: collision with root package name */
    public final C1526u f3065H;

    /* renamed from: I, reason: collision with root package name */
    public final c f3066I;

    /* renamed from: J, reason: collision with root package name */
    public final List f3067J;

    /* renamed from: K, reason: collision with root package name */
    public final C1369l f3068K;

    /* renamed from: L, reason: collision with root package name */
    public final o1.i f3069L;

    /* renamed from: M, reason: collision with root package name */
    public final C1521p f3070M;

    /* renamed from: N, reason: collision with root package name */
    public final boolean f3071N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f3072O;
    public b P;

    /* renamed from: Q, reason: collision with root package name */
    public r f3073Q;

    /* renamed from: R, reason: collision with root package name */
    public int f3074R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f3075S;

    /* renamed from: T, reason: collision with root package name */
    public volatile boolean f3076T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f3077U;

    /* renamed from: V, reason: collision with root package name */
    public i0 f3078V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f3079W;

    /* renamed from: X, reason: collision with root package name */
    public long f3080X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f3081Y;

    /* renamed from: x, reason: collision with root package name */
    public final int f3082x;

    /* renamed from: y, reason: collision with root package name */
    public final int f3083y;

    /* renamed from: z, reason: collision with root package name */
    public final Uri f3084z;

    public k(c cVar, A0.h hVar, A0.k kVar, C1372o c1372o, boolean z8, A0.h hVar2, A0.k kVar2, boolean z9, Uri uri, List list, int i9, Object obj, long j9, long j10, long j11, int i10, boolean z10, int i11, boolean z11, boolean z12, C1526u c1526u, C1369l c1369l, b bVar, o1.i iVar, C1521p c1521p, boolean z13, boolean z14, D0.o oVar) {
        super(hVar, kVar, c1372o, i9, obj, j9, j10, j11);
        this.f3071N = z8;
        this.f3059B = i10;
        this.f3080X = z10 ? j10 - j9 : -9223372036854775807L;
        this.f3083y = i11;
        this.f3061D = kVar2;
        this.f3060C = hVar2;
        this.f3075S = kVar2 != null;
        this.f3072O = z9;
        this.f3084z = uri;
        this.f3063F = z12;
        this.f3065H = c1526u;
        this.f3064G = z11;
        this.f3066I = cVar;
        this.f3067J = list;
        this.f3068K = c1369l;
        this.f3062E = bVar;
        this.f3069L = iVar;
        this.f3070M = c1521p;
        this.f3081Y = z13;
        this.f3058A = z14;
        C1448I c1448i = AbstractC1451L.f17499b;
        this.f3078V = i0.f17552e;
        this.f3082x = f3057Z.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (s8.k.v(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // W0.k
    public final void a() {
        b bVar;
        this.f3073Q.getClass();
        if (this.P == null && (bVar = this.f3062E) != null) {
            a1.q qVar = bVar.f3018a;
            if ((qVar instanceof F) || (qVar instanceof u1.i)) {
                this.P = bVar;
                this.f3075S = false;
            }
        }
        if (this.f3075S) {
            A0.h hVar = this.f3060C;
            hVar.getClass();
            A0.k kVar = this.f3061D;
            kVar.getClass();
            e(hVar, kVar, this.f3072O, false);
            this.f3074R = 0;
            this.f3075S = false;
        }
        if (this.f3076T) {
            return;
        }
        if (!this.f3064G) {
            e(this.f6384v, this.f6377b, this.f3071N, true);
        }
        this.f3077U = !this.f3076T;
    }

    @Override // W0.k
    public final void b() {
        this.f3076T = true;
    }

    @Override // T0.k
    public final boolean d() {
        throw null;
    }

    public final void e(A0.h hVar, A0.k kVar, boolean z8, boolean z9) {
        A0.k a2;
        boolean z10;
        long j9;
        long j10;
        if (z8) {
            z10 = this.f3074R != 0;
            a2 = kVar;
        } else {
            a2 = kVar.a(this.f3074R);
            z10 = false;
        }
        try {
            a1.n i9 = i(hVar, a2, z9);
            if (z10) {
                i9.k(this.f3074R, false);
            }
            do {
                try {
                    try {
                        if (this.f3076T) {
                            break;
                        }
                    } catch (Throwable th) {
                        this.f3074R = (int) (i9.f8368d - kVar.f44e);
                        throw th;
                    }
                } catch (EOFException e9) {
                    if ((this.f6379d.f16964f & 16384) == 0) {
                        throw e9;
                    }
                    this.P.f3018a.a(0L, 0L);
                    j9 = i9.f8368d;
                    j10 = kVar.f44e;
                }
            } while (this.P.f3018a.d(i9, b.f3017f) == 0);
            j9 = i9.f8368d;
            j10 = kVar.f44e;
            this.f3074R = (int) (j9 - j10);
        } finally {
            D2.e.g(hVar);
        }
    }

    public final int g(int i9) {
        AbstractC1506a.i(!this.f3081Y);
        i0 i0Var = this.f3078V;
        if (i9 >= i0Var.f17554d) {
            return 0;
        }
        return ((Integer) i0Var.get(i9)).intValue();
    }

    public final boolean h() {
        return this.f3080X != -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a1.n i(A0.h hVar, A0.k kVar, boolean z8) {
        int i9;
        long j9;
        long j10;
        long j11;
        b bVar;
        C1526u c1526u;
        ArrayList arrayList;
        a1.q c0043a;
        boolean z9;
        x1.j jVar;
        boolean z10;
        x1.j jVar2;
        a1.q iVar;
        List singletonList;
        int i10;
        a1.q c1263d;
        long z11 = hVar.z(kVar);
        long j12 = this.f6382t;
        C1526u c1526u2 = this.f3065H;
        if (z8) {
            try {
                c1526u2.g(j12, this.f3063F);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e9) {
                throw new IOException(e9);
            }
        }
        a1.n nVar = new a1.n(hVar, kVar.f44e, z11);
        if (this.P == null) {
            C1521p c1521p = this.f3070M;
            nVar.f8370f = 0;
            try {
                c1521p.G(10);
                nVar.t(c1521p.f17717a, 0, 10, false);
            } catch (EOFException unused2) {
                j9 = -9223372036854775807L;
            }
            if (c1521p.A() != 4801587) {
                j10 = -9223372036854775807L;
                j9 = -9223372036854775807L;
            } else {
                c1521p.K(3);
                int w9 = c1521p.w();
                int i11 = w9 + 10;
                byte[] bArr = c1521p.f17717a;
                j9 = -9223372036854775807L;
                if (i11 > bArr.length) {
                    c1521p.G(i11);
                    System.arraycopy(bArr, 0, c1521p.f17717a, 0, 10);
                }
                nVar.t(c1521p.f17717a, 10, w9, false);
                C1340C E8 = this.f3069L.E(c1521p.f17717a, w9);
                if (E8 != null) {
                    for (InterfaceC1339B interfaceC1339B : E8.f16755a) {
                        if (interfaceC1339B instanceof o1.n) {
                            o1.n nVar2 = (o1.n) interfaceC1339B;
                            if ("com.apple.streaming.transportStreamTimestamp".equals(nVar2.f14535b)) {
                                System.arraycopy(nVar2.f14536c, 0, c1521p.f17717a, 0, 8);
                                c1521p.J(0);
                                c1521p.I(8);
                                j10 = c1521p.r() & 8589934591L;
                                break;
                            }
                        }
                    }
                }
                j10 = j9;
            }
            nVar.f8370f = 0;
            b bVar2 = this.f3062E;
            if (bVar2 == null) {
                Map l = hVar.l();
                c cVar = this.f3066I;
                cVar.getClass();
                C1372o c1372o = this.f6379d;
                int n2 = P7.i.n(c1372o.f16970n);
                List list = (List) l.get(HttpHeaders.CONTENT_TYPE);
                int n5 = P7.i.n((list == null || list.isEmpty()) ? null : (String) list.get(0));
                int o8 = P7.i.o(kVar.f40a);
                ArrayList arrayList2 = new ArrayList(7);
                c.a(n2, arrayList2);
                c.a(n5, arrayList2);
                c.a(o8, arrayList2);
                int[] iArr = c.f3023c;
                int i12 = 0;
                for (int i13 = 7; i12 < i13; i13 = 7) {
                    c.a(iArr[i12], arrayList2);
                    i12++;
                }
                nVar.f8370f = 0;
                int i14 = 0;
                a1.q qVar = null;
                while (true) {
                    int size = arrayList2.size();
                    C1526u c1526u3 = this.f3065H;
                    if (i14 >= size) {
                        j11 = j12;
                        i9 = 0;
                        qVar.getClass();
                        bVar = new b(qVar, c1372o, c1526u3, cVar.f3024a, cVar.f3025b);
                        break;
                    }
                    int intValue = ((Integer) arrayList2.get(i14)).intValue();
                    int i15 = i14;
                    if (intValue == 0) {
                        c1526u = c1526u3;
                        j11 = j12;
                        arrayList = arrayList2;
                        c0043a = new C0043a();
                    } else if (intValue == 1) {
                        c1526u = c1526u3;
                        j11 = j12;
                        arrayList = arrayList2;
                        c0043a = new C0045c();
                    } else if (intValue == 2) {
                        c1526u = c1526u3;
                        j11 = j12;
                        arrayList = arrayList2;
                        c0043a = new C0046d(0);
                    } else if (intValue != 7) {
                        x1.j jVar3 = x1.j.f17462s;
                        List list2 = this.f3067J;
                        if (intValue == 8) {
                            j11 = j12;
                            arrayList = arrayList2;
                            x1.j jVar4 = cVar.f3024a;
                            boolean z12 = cVar.f3025b;
                            C1340C c1340c = c1372o.l;
                            if (c1340c == null) {
                                jVar = jVar4;
                            } else {
                                int i16 = 0;
                                x1.j jVar5 = jVar4;
                                while (true) {
                                    InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
                                    jVar = jVar5;
                                    if (i16 >= interfaceC1339BArr.length) {
                                        break;
                                    }
                                    InterfaceC1339B interfaceC1339B2 = interfaceC1339BArr[i16];
                                    if (interfaceC1339B2 instanceof t) {
                                        z10 = !((t) interfaceC1339B2).f3191c.isEmpty();
                                        break;
                                    }
                                    i16++;
                                    jVar5 = jVar;
                                }
                                int i17 = !z10 ? 4 : 0;
                                if (z12) {
                                    i17 |= 32;
                                    jVar2 = jVar3;
                                } else {
                                    jVar2 = jVar;
                                }
                                iVar = new u1.i(jVar2, i17, c1526u3, null, list2 == null ? list2 : i0.f17552e, null);
                                c1526u = c1526u3;
                            }
                            z10 = false;
                            if (!z10) {
                            }
                            if (z12) {
                            }
                            iVar = new u1.i(jVar2, i17, c1526u3, null, list2 == null ? list2 : i0.f17552e, null);
                            c1526u = c1526u3;
                        } else if (intValue == 11) {
                            j11 = j12;
                            arrayList = arrayList2;
                            x1.j jVar6 = cVar.f3024a;
                            boolean z13 = cVar.f3025b;
                            if (list2 != null) {
                                i10 = 48;
                                singletonList = list2;
                            } else {
                                C1371n c1371n = new C1371n();
                                c1371n.m = AbstractC1341D.n("application/cea-608");
                                singletonList = Collections.singletonList(new C1372o(c1371n));
                                i10 = 16;
                            }
                            c1526u = c1526u3;
                            String str = c1372o.f16969k;
                            if (!TextUtils.isEmpty(str)) {
                                if (AbstractC1341D.b(str, "audio/mp4a-latm") == null) {
                                    i10 |= 2;
                                }
                                if (AbstractC1341D.b(str, "video/avc") == null) {
                                    i10 |= 4;
                                }
                            }
                            iVar = new F(2, !z13 ? 1 : 0, !z13 ? jVar3 : jVar6, c1526u, new C0048f(i10, singletonList));
                        } else if (intValue != 13) {
                            c1526u = c1526u3;
                            j11 = j12;
                            arrayList = arrayList2;
                            c0043a = null;
                        } else {
                            j11 = j12;
                            arrayList = arrayList2;
                            c0043a = new u(c1372o.f16962d, c1526u3, cVar.f3024a, cVar.f3025b);
                            c1526u = c1526u3;
                        }
                        c0043a = iVar;
                    } else {
                        c1526u = c1526u3;
                        j11 = j12;
                        arrayList = arrayList2;
                        c0043a = new C1263d(0, 0L);
                    }
                    c0043a.getClass();
                    try {
                        z9 = c0043a.i(nVar);
                        i9 = 0;
                        nVar.f8370f = 0;
                    } catch (EOFException unused3) {
                        i9 = 0;
                        nVar.f8370f = 0;
                        z9 = false;
                    } catch (Throwable th) {
                        nVar.f8370f = 0;
                        throw th;
                    }
                    if (z9) {
                        bVar = new b(c0043a, c1372o, c1526u, cVar.f3024a, cVar.f3025b);
                        break;
                    }
                    C1372o c1372o2 = c1372o;
                    if (qVar == null && (intValue == n2 || intValue == n5 || intValue == o8 || intValue == 11)) {
                        qVar = c0043a;
                    }
                    i14 = i15 + 1;
                    c1372o = c1372o2;
                    arrayList2 = arrayList;
                    j12 = j11;
                }
            } else {
                a1.q qVar2 = bVar2.f3018a;
                AbstractC1506a.i(!((qVar2 instanceof F) || (qVar2 instanceof u1.i)));
                qVar2.getClass().toString();
                if (qVar2 instanceof u) {
                    c1263d = new u(bVar2.f3019b.f16962d, bVar2.f3020c, bVar2.f3021d, bVar2.f3022e);
                } else if (qVar2 instanceof C0046d) {
                    c1263d = new C0046d(0);
                } else if (qVar2 instanceof C0043a) {
                    c1263d = new C0043a();
                } else if (qVar2 instanceof C0045c) {
                    c1263d = new C0045c();
                } else {
                    if (!(qVar2 instanceof C1263d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(qVar2.getClass().getSimpleName()));
                    }
                    c1263d = new C1263d(0);
                }
                bVar = new b(c1263d, bVar2.f3019b, bVar2.f3020c, bVar2.f3021d, bVar2.f3022e);
                j11 = j12;
                i9 = 0;
            }
            b bVar3 = bVar;
            this.P = bVar3;
            a1.q qVar3 = bVar3.f3018a;
            if ((((qVar3 instanceof C0046d) || (qVar3 instanceof C0043a) || (qVar3 instanceof C0045c) || (qVar3 instanceof C1263d)) ? 1 : i9) != 0) {
                r rVar = this.f3073Q;
                long b9 = j10 != j9 ? c1526u2.b(j10) : j11;
                if (rVar.f3173i0 != b9) {
                    rVar.f3173i0 = b9;
                    q[] qVarArr = rVar.f3143I;
                    int length = qVarArr.length;
                    for (int i18 = i9; i18 < length; i18++) {
                        q qVar4 = qVarArr[i18];
                        if (qVar4.f6075F != b9) {
                            qVar4.f6075F = b9;
                            qVar4.f6100z = true;
                        }
                    }
                }
            } else {
                r rVar2 = this.f3073Q;
                if (rVar2.f3173i0 != 0) {
                    rVar2.f3173i0 = 0L;
                    q[] qVarArr2 = rVar2.f3143I;
                    int length2 = qVarArr2.length;
                    for (int i19 = i9; i19 < length2; i19++) {
                        q qVar5 = qVarArr2[i19];
                        if (qVar5.f6075F != 0) {
                            qVar5.f6075F = 0L;
                            qVar5.f6100z = true;
                        }
                    }
                }
            }
            this.f3073Q.f3145K.clear();
            this.P.f3018a.l(this.f3073Q);
        } else {
            i9 = 0;
        }
        r rVar3 = this.f3073Q;
        C1369l c1369l = rVar3.f3174j0;
        C1369l c1369l2 = this.f3068K;
        if (!Objects.equals(c1369l, c1369l2)) {
            rVar3.f3174j0 = c1369l2;
            while (true) {
                q[] qVarArr3 = rVar3.f3143I;
                if (i9 >= qVarArr3.length) {
                    break;
                }
                if (rVar3.f3163b0[i9]) {
                    q qVar6 = qVarArr3[i9];
                    qVar6.f3133I = c1369l2;
                    qVar6.f6100z = true;
                }
                i9++;
            }
        }
        return nVar;
    }
}
