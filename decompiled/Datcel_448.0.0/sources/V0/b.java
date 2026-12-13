package V0;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import v0.C1353P;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1523r;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: g, reason: collision with root package name */
    public final W0.d f6906g;

    /* renamed from: h, reason: collision with root package name */
    public final long f6907h;

    /* renamed from: i, reason: collision with root package name */
    public final long f6908i;

    /* renamed from: j, reason: collision with root package name */
    public final long f6909j;

    /* renamed from: k, reason: collision with root package name */
    public final int f6910k;
    public final int l;
    public final float m;

    /* renamed from: n, reason: collision with root package name */
    public final float f6911n;

    /* renamed from: o, reason: collision with root package name */
    public final AbstractC1451L f6912o;

    /* renamed from: p, reason: collision with root package name */
    public final C1523r f6913p;

    /* renamed from: q, reason: collision with root package name */
    public float f6914q;

    /* renamed from: r, reason: collision with root package name */
    public int f6915r;

    /* renamed from: s, reason: collision with root package name */
    public int f6916s;

    /* renamed from: t, reason: collision with root package name */
    public long f6917t;

    /* renamed from: u, reason: collision with root package name */
    public T0.k f6918u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C1353P c1353p, int[] iArr, W0.d dVar, long j9, long j10, long j11, AbstractC1451L abstractC1451L) {
        super(c1353p, iArr);
        C1523r c1523r = C1523r.f17723a;
        if (j11 < j9) {
            AbstractC1506a.A("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j11 = j9;
        }
        this.f6906g = dVar;
        this.f6907h = j9 * 1000;
        this.f6908i = j10 * 1000;
        this.f6909j = j11 * 1000;
        this.f6910k = 1279;
        this.l = 719;
        this.m = 0.7f;
        this.f6911n = 0.75f;
        this.f6912o = AbstractC1451L.D(abstractC1451L);
        this.f6913p = c1523r;
        this.f6914q = 1.0f;
        this.f6916s = 0;
        this.f6917t = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j9 = 0;
        for (long j10 : jArr) {
            j9 += j10;
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            C1447H c1447h = (C1447H) arrayList.get(i9);
            if (c1447h != null) {
                c1447h.a(new a(j9, jArr[i9]));
            }
        }
    }

    public static long x(List list) {
        if (!list.isEmpty()) {
            T0.k kVar = (T0.k) AbstractC1484t.j(list);
            long j9 = kVar.f6382t;
            if (j9 != -9223372036854775807L) {
                long j10 = kVar.f6383u;
                if (j10 != -9223372036854775807L) {
                    return j10 - j9;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // V0.c, V0.r
    public final void d() {
        this.f6918u = null;
    }

    @Override // V0.c, V0.r
    public final void e() {
        this.f6917t = -9223372036854775807L;
        this.f6918u = null;
    }

    @Override // V0.r
    public final int k() {
        return this.f6916s;
    }

    @Override // V0.r
    public final int l() {
        return this.f6915r;
    }

    @Override // V0.c, V0.r
    public final void n(float f9) {
        this.f6914q = f9;
    }

    @Override // V0.r
    public final Object o() {
        return null;
    }

    @Override // V0.r
    public final void r(long j9, long j10, long j11, List list, T0.l[] lVarArr) {
        long x8;
        this.f6913p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i9 = this.f6915r;
        if (i9 >= lVarArr.length || !lVarArr[i9].next()) {
            int length = lVarArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    x8 = x(list);
                    break;
                }
                T0.l lVar = lVarArr[i10];
                if (lVar.next()) {
                    x8 = lVar.c() - lVar.h();
                    break;
                }
                i10++;
            }
        } else {
            T0.l lVar2 = lVarArr[this.f6915r];
            x8 = lVar2.c() - lVar2.h();
        }
        int i11 = this.f6916s;
        if (i11 == 0) {
            this.f6916s = 1;
            this.f6915r = w(elapsedRealtime);
            return;
        }
        int i12 = this.f6915r;
        int i13 = list.isEmpty() ? -1 : i(((T0.k) AbstractC1484t.j(list)).f6379d);
        if (i13 != -1) {
            i11 = ((T0.k) AbstractC1484t.j(list)).f6380e;
            i12 = i13;
        }
        int w9 = w(elapsedRealtime);
        if (w9 != i12 && !b(i12, elapsedRealtime)) {
            C1372o[] c1372oArr = this.f6922d;
            C1372o c1372o = c1372oArr[i12];
            C1372o c1372o2 = c1372oArr[w9];
            long j12 = this.f6907h;
            if (j11 != -9223372036854775807L) {
                j12 = Math.min((long) ((x8 != -9223372036854775807L ? j11 - x8 : j11) * this.f6911n), j12);
            }
            int i14 = c1372o2.f16968j;
            int i15 = c1372o.f16968j;
            if ((i14 > i15 && j10 < j12) || (i14 < i15 && j10 >= this.f6908i)) {
                w9 = i12;
            }
        }
        if (w9 != i12) {
            i11 = 3;
        }
        this.f6916s = i11;
        this.f6915r = w9;
    }

    @Override // V0.c, V0.r
    public final int t(List list, long j9) {
        int i9;
        int i10;
        this.f6913p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.f6917t;
        if (j10 != -9223372036854775807L && elapsedRealtime - j10 < 1000 && (list.isEmpty() || ((T0.k) AbstractC1484t.j(list)).equals(this.f6918u))) {
            return list.size();
        }
        this.f6917t = elapsedRealtime;
        this.f6918u = list.isEmpty() ? null : (T0.k) AbstractC1484t.j(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long B8 = AbstractC1527v.B(((T0.k) list.get(size - 1)).f6382t - j9, this.f6914q);
        long j11 = this.f6909j;
        if (B8 >= j11) {
            x(list);
            C1372o c1372o = this.f6922d[w(elapsedRealtime)];
            for (int i11 = 0; i11 < size; i11++) {
                T0.k kVar = (T0.k) list.get(i11);
                C1372o c1372o2 = kVar.f6379d;
                if (AbstractC1527v.B(kVar.f6382t - j9, this.f6914q) >= j11 && c1372o2.f16968j < c1372o.f16968j && (i9 = c1372o2.f16978v) != -1 && i9 <= this.l && (i10 = c1372o2.f16977u) != -1 && i10 <= this.f6910k && i9 < c1372o.f16978v) {
                    return i11;
                }
            }
        }
        return size;
    }

    public final int w(long j9) {
        long j10;
        W0.g gVar = (W0.g) this.f6906g;
        synchronized (gVar) {
            j10 = gVar.l;
        }
        long j11 = (long) (j10 * this.m);
        this.f6906g.getClass();
        long j12 = (long) (j11 / this.f6914q);
        if (!this.f6912o.isEmpty()) {
            int i9 = 1;
            while (i9 < this.f6912o.size() - 1 && ((a) this.f6912o.get(i9)).f6904a < j12) {
                i9++;
            }
            a aVar = (a) this.f6912o.get(i9 - 1);
            a aVar2 = (a) this.f6912o.get(i9);
            long j13 = aVar.f6904a;
            long j14 = aVar.f6905b;
            j12 = j14 + ((long) (((j12 - j13) / (aVar2.f6904a - j13)) * (aVar2.f6905b - j14)));
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f6920b; i11++) {
            if (j9 == Long.MIN_VALUE || !b(i11, j9)) {
                if (this.f6922d[i11].f16968j <= j12) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }
}
