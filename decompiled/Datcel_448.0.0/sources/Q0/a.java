package Q0;

import C0.Y;
import C0.z0;
import F0.n;
import I1.f;
import L0.w;
import S0.C0252b;
import T0.d;
import T0.e;
import T0.h;
import T0.k;
import T0.l;
import V0.r;
import W0.o;
import android.net.Uri;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o4.AbstractC1032b;
import p7.C1073K;
import u1.i;
import u1.p;
import u1.q;
import v0.C1372o;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final o f5376a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5377b;

    /* renamed from: c, reason: collision with root package name */
    public final d[] f5378c;

    /* renamed from: d, reason: collision with root package name */
    public final A0.h f5379d;

    /* renamed from: e, reason: collision with root package name */
    public r f5380e;

    /* renamed from: f, reason: collision with root package name */
    public R0.c f5381f;

    /* renamed from: g, reason: collision with root package name */
    public int f5382g;

    /* renamed from: h, reason: collision with root package name */
    public C0252b f5383h;

    public a(o oVar, R0.c cVar, int i9, r rVar, A0.h hVar, C1073K c1073k, boolean z8) {
        q[] qVarArr;
        this.f5376a = oVar;
        this.f5381f = cVar;
        this.f5377b = i9;
        this.f5380e = rVar;
        this.f5379d = hVar;
        R0.b bVar = cVar.f5681f[i9];
        this.f5378c = new d[rVar.length()];
        for (int i10 = 0; i10 < this.f5378c.length; i10++) {
            int f9 = rVar.f(i10);
            C1372o c1372o = bVar.f5671j[f9];
            if (c1372o.f16974r != null) {
                R0.a aVar = cVar.f5680e;
                aVar.getClass();
                qVarArr = aVar.f5661c;
            } else {
                qVarArr = null;
            }
            q[] qVarArr2 = qVarArr;
            int i11 = bVar.f5662a;
            int i12 = i11 == 2 ? 4 : 0;
            long j9 = cVar.f5682g;
            this.f5378c[i10] = new d(new i(c1073k, !z8 ? 35 : 3, null, new p(f9, i11, bVar.f5664c, -9223372036854775807L, j9, j9, c1372o, 0, qVarArr2, i12, null, null), i0.f17552e, null), bVar.f5662a, c1372o);
        }
    }

    @Override // T0.h
    public final void a() {
        C0252b c0252b = this.f5383h;
        if (c0252b != null) {
            throw c0252b;
        }
        this.f5376a.a();
    }

    @Override // T0.h
    public final long b(long j9, z0 z0Var) {
        R0.b bVar = this.f5381f.f5681f[this.f5377b];
        int e9 = AbstractC1527v.e(bVar.f5674o, j9, true);
        long[] jArr = bVar.f5674o;
        long j10 = jArr[e9];
        return z0Var.a(j9, j10, (j10 >= j9 || e9 >= bVar.f5672k - 1) ? j10 : jArr[e9 + 1]);
    }

    @Override // T0.h
    public final boolean c(long j9, e eVar, List list) {
        if (this.f5383h != null) {
            return false;
        }
        return this.f5380e.q(j9, eVar, list);
    }

    @Override // T0.h
    public final void d(Y y8, long j9, List list, D2.p pVar) {
        List list2;
        int c3;
        long b9;
        if (this.f5383h != null) {
            return;
        }
        R0.b[] bVarArr = this.f5381f.f5681f;
        int i9 = this.f5377b;
        R0.b bVar = bVarArr[i9];
        if (bVar.f5672k == 0) {
            pVar.f1424b = !r4.f5679d;
            return;
        }
        boolean isEmpty = list.isEmpty();
        long[] jArr = bVar.f5674o;
        if (isEmpty) {
            c3 = AbstractC1527v.e(jArr, j9, true);
            list2 = list;
        } else {
            list2 = list;
            c3 = (int) (((k) list2.get(list.size() - 1)).c() - this.f5382g);
            if (c3 < 0) {
                this.f5383h = new C0252b();
                return;
            }
        }
        if (c3 >= bVar.f5672k) {
            pVar.f1424b = !this.f5381f.f5679d;
            return;
        }
        long j10 = y8.f785a;
        long j11 = j9 - j10;
        R0.c cVar = this.f5381f;
        if (cVar.f5679d) {
            R0.b bVar2 = cVar.f5681f[i9];
            int i10 = bVar2.f5672k - 1;
            b9 = (bVar2.b(i10) + bVar2.f5674o[i10]) - j10;
        } else {
            b9 = -9223372036854775807L;
        }
        int length = this.f5380e.length();
        l[] lVarArr = new l[length];
        for (int i11 = 0; i11 < length; i11++) {
            this.f5380e.f(i11);
            lVarArr[i11] = new n(bVar, c3);
        }
        this.f5380e.r(j10, j11, b9, list2, lVarArr);
        long j12 = jArr[c3];
        long b10 = bVar.b(c3) + j12;
        long j13 = list.isEmpty() ? j9 : -9223372036854775807L;
        int i12 = this.f5382g + c3;
        int l = this.f5380e.l();
        d dVar = this.f5378c[l];
        int f9 = this.f5380e.f(l);
        C1372o[] c1372oArr = bVar.f5671j;
        AbstractC1506a.i(c1372oArr != null);
        ArrayList arrayList = bVar.f5673n;
        AbstractC1506a.i(arrayList != null);
        AbstractC1506a.i(c3 < arrayList.size());
        String num = Integer.toString(c1372oArr[f9].f16968j);
        String l8 = ((Long) arrayList.get(c3)).toString();
        Uri y9 = AbstractC1506a.y(bVar.l, bVar.m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l8).replace("{start_time}", l8));
        SystemClock.elapsedRealtime();
        C1372o j14 = this.f5380e.j();
        int k2 = this.f5380e.k();
        Object o8 = this.f5380e.o();
        Map map = Collections.EMPTY_MAP;
        AbstractC1506a.k(y9, "The uri must be set.");
        pVar.f1425c = new T0.i(this.f5379d, new A0.k(y9, 1, null, map, 0L, -1L, null, 0), j14, k2, o8, j12, b10, j13, -9223372036854775807L, i12, 1, j12, dVar);
    }

    @Override // T0.h
    public final boolean e(e eVar, boolean z8, w wVar, C1563d c1563d) {
        W0.h g2 = AbstractC1032b.g(this.f5380e);
        c1563d.getClass();
        f j9 = C1563d.j(g2, wVar);
        if (!z8 || j9 == null || j9.f3234a != 2) {
            return false;
        }
        r rVar = this.f5380e;
        return rVar.m(rVar.i(eVar.f6379d), j9.f3235b);
    }

    @Override // T0.h
    public final int f(List list, long j9) {
        return (this.f5383h != null || this.f5380e.length() < 2) ? list.size() : this.f5380e.t(list, j9);
    }

    @Override // T0.h
    public final void release() {
        for (d dVar : this.f5378c) {
            dVar.f6367a.release();
        }
    }

    @Override // T0.h
    public final void g(e eVar) {
    }
}
