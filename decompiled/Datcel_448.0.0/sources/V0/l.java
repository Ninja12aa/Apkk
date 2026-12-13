package V0;

import C0.u0;
import java.util.Comparator;
import org.apache.tika.utils.StringUtils;
import v0.C1353P;
import x4.AbstractC1441B;
import x4.AbstractC1451L;
import x4.g0;
import x4.h0;
import x4.i0;
import x4.p0;

/* loaded from: classes.dex */
public final class l extends n implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public final int f6975e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6976f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6977t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f6978u;

    /* renamed from: v, reason: collision with root package name */
    public final int f6979v;

    /* renamed from: w, reason: collision with root package name */
    public final int f6980w;

    /* renamed from: x, reason: collision with root package name */
    public final int f6981x;

    /* renamed from: y, reason: collision with root package name */
    public final int f6982y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f6983z;

    public l(int i9, C1353P c1353p, int i10, j jVar, int i11, String str, String str2) {
        super(i9, c1353p, i10);
        int i12;
        int i13;
        int i14 = 0;
        this.f6976f = u0.p(i11, false);
        int i15 = this.f6987d.f16963e;
        jVar.getClass();
        this.f6977t = (i15 & 1) != 0;
        this.f6978u = (i15 & 2) != 0;
        i0 i0Var = jVar.f16845p;
        i0 H8 = str2 != null ? AbstractC1451L.H(str2) : i0Var.isEmpty() ? AbstractC1451L.H(StringUtils.EMPTY) : i0Var;
        int i16 = 0;
        while (true) {
            int i17 = H8.f17554d;
            i12 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            if (i16 >= i17) {
                i13 = 0;
                i16 = Integer.MAX_VALUE;
                break;
            } else {
                i13 = p.d(this.f6987d, (String) H8.get(i16), false);
                if (i13 > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f6979v = i16;
        this.f6980w = i13;
        int i18 = str2 != null ? 1088 : 0;
        int i19 = this.f6987d.f16964f;
        h0 h0Var = p.f7006k;
        i12 = (i19 == 0 || i19 != i18) ? Integer.bitCount(i18 & i19) : i12;
        this.f6981x = i12;
        this.f6983z = (this.f6987d.f16964f & 1088) != 0;
        int d4 = p.d(this.f6987d, str, p.g(str) == null);
        this.f6982y = d4;
        boolean z8 = i13 > 0 || (i0Var.isEmpty() && i12 > 0) || this.f6977t || (this.f6978u && d4 > 0);
        if (u0.p(i11, jVar.f6972y) && z8) {
            i14 = 1;
        }
        this.f6975e = i14;
    }

    @Override // V0.n
    public final int a() {
        return this.f6975e;
    }

    @Override // V0.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        AbstractC1441B c3 = AbstractC1441B.f17481a.c(this.f6976f, lVar.f6976f);
        Integer valueOf = Integer.valueOf(this.f6979v);
        Integer valueOf2 = Integer.valueOf(lVar.f6979v);
        Comparator comparator = p0.f17589a;
        AbstractC1441B b9 = c3.b(valueOf, valueOf2, comparator);
        int i9 = this.f6980w;
        AbstractC1441B a2 = b9.a(i9, lVar.f6980w);
        int i10 = this.f6981x;
        AbstractC1441B c9 = a2.a(i10, lVar.f6981x).c(this.f6977t, lVar.f6977t);
        Boolean valueOf3 = Boolean.valueOf(this.f6978u);
        Boolean valueOf4 = Boolean.valueOf(lVar.f6978u);
        if (i9 == 0) {
            comparator = g0.f17550a;
        }
        AbstractC1441B a4 = c9.b(valueOf3, valueOf4, comparator).a(this.f6982y, lVar.f6982y);
        if (i10 == 0) {
            a4 = a4.d(this.f6983z, lVar.f6983z);
        }
        return a4.e();
    }
}
