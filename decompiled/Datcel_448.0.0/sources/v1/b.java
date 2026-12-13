package v1;

import a1.C;
import a1.n;
import java.io.EOFException;
import java.io.IOException;
import org.apache.tika.pipes.PipesConfigBase;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final e f17042a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17043b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17044c;

    /* renamed from: d, reason: collision with root package name */
    public final h f17045d;

    /* renamed from: e, reason: collision with root package name */
    public int f17046e;

    /* renamed from: f, reason: collision with root package name */
    public long f17047f;

    /* renamed from: t, reason: collision with root package name */
    public long f17048t;

    /* renamed from: u, reason: collision with root package name */
    public long f17049u;

    /* renamed from: v, reason: collision with root package name */
    public long f17050v;

    /* renamed from: w, reason: collision with root package name */
    public long f17051w;

    /* renamed from: x, reason: collision with root package name */
    public long f17052x;

    /* renamed from: y, reason: collision with root package name */
    public long f17053y;

    public b(h hVar, long j9, long j10, long j11, long j12, boolean z8) {
        AbstractC1506a.c(j9 >= 0 && j10 > j9);
        this.f17045d = hVar;
        this.f17043b = j9;
        this.f17044c = j10;
        if (j11 == j10 - j9 || z8) {
            this.f17047f = j12;
            this.f17046e = 4;
        } else {
            this.f17046e = 0;
        }
        this.f17042a = new e();
    }

    @Override // v1.f
    public final C a() {
        if (this.f17047f != 0) {
            return new C1384a(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // v1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(n nVar) {
        e eVar;
        long j9;
        ?? r42;
        long j10;
        long j11;
        e eVar2;
        long j12;
        int i9 = this.f17046e;
        long j13 = this.f17044c;
        e eVar3 = this.f17042a;
        if (i9 == 0) {
            eVar = eVar3;
            j9 = 0;
            long j14 = nVar.f8368d;
            this.f17048t = j14;
            this.f17046e = 1;
            long j15 = j13 - 65307;
            if (j15 > j14) {
                return j15;
            }
            r42 = 0;
        } else if (i9 != 1) {
            if (i9 == 2) {
                j10 = 2;
                long j16 = this.f17050v;
                long j17 = this.f17051w;
                if (j16 != j17) {
                    long j18 = nVar.f8368d;
                    if (eVar3.b(nVar, j17)) {
                        eVar3.a(nVar, false);
                        nVar.f8370f = 0;
                        long j19 = this.f17049u;
                        long j20 = eVar3.f17060b;
                        long j21 = j19 - j20;
                        int i10 = eVar3.f17062d + eVar3.f17063e;
                        if (0 > j21 || j21 >= 72000) {
                            if (j21 < 0) {
                                this.f17051w = j18;
                                this.f17053y = j20;
                            } else {
                                this.f17050v = nVar.f8368d + i10;
                                this.f17052x = j20;
                            }
                            long j22 = this.f17051w;
                            long j23 = this.f17050v;
                            if (j22 - j23 < PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) {
                                this.f17051w = j23;
                                j11 = -1;
                                eVar2 = eVar3;
                                j12 = j23;
                            } else {
                                j11 = -1;
                                eVar2 = eVar3;
                                j12 = AbstractC1527v.j((((j22 - j23) * j21) / (this.f17053y - this.f17052x)) + (nVar.f8368d - (i10 * (j21 <= 0 ? 2L : 1L))), j23, j22 - 1);
                            }
                            if (j12 != j11) {
                            }
                        }
                    } else {
                        j12 = this.f17050v;
                        if (j12 == j18) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j11 = -1;
                        eVar2 = eVar3;
                        if (j12 != j11) {
                            return j12;
                        }
                        this.f17046e = 3;
                    }
                }
                j12 = -1;
                j11 = -1;
                eVar2 = eVar3;
                if (j12 != j11) {
                }
            } else {
                if (i9 != 3) {
                    if (i9 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j11 = -1;
                eVar2 = eVar3;
                j10 = 2;
            }
            long j24 = j11;
            while (true) {
                eVar2.b(nVar, j24);
                eVar2.a(nVar, false);
                if (eVar2.f17060b > this.f17049u) {
                    nVar.f8370f = 0;
                    this.f17046e = 4;
                    return -(this.f17052x + j10);
                }
                nVar.k(eVar2.f17062d + eVar2.f17063e, false);
                this.f17050v = nVar.f8368d;
                this.f17052x = eVar2.f17060b;
                j24 = -1;
            }
        } else {
            eVar = eVar3;
            j9 = 0;
            r42 = 0;
        }
        eVar.f17059a = r42;
        eVar.f17060b = j9;
        eVar.f17061c = r42;
        eVar.f17062d = r42;
        eVar.f17063e = r42;
        if (!eVar.b(nVar, -1L)) {
            throw new EOFException();
        }
        eVar.a(nVar, r42);
        nVar.k(eVar.f17062d + eVar.f17063e, r42);
        long j25 = eVar.f17060b;
        while ((eVar.f17059a & 4) != 4 && eVar.b(nVar, -1L) && nVar.f8368d < j13 && eVar.a(nVar, true)) {
            try {
                nVar.k(eVar.f17062d + eVar.f17063e, false);
                j25 = eVar.f17060b;
            } catch (EOFException unused) {
            }
        }
        this.f17047f = j25;
        this.f17046e = 4;
        return this.f17048t;
    }

    @Override // v1.f
    public final void f(long j9) {
        this.f17049u = AbstractC1527v.j(j9, 0L, this.f17047f - 1);
        this.f17046e = 2;
        this.f17050v = this.f17043b;
        this.f17051w = this.f17044c;
        this.f17052x = 0L;
        this.f17053y = this.f17047f;
    }
}
