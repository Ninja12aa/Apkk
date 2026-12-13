package Y0;

import O6.G;
import android.os.SystemClock;
import java.util.NoSuchElementException;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import v0.a0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final R2.C f7804a;

    /* renamed from: b, reason: collision with root package name */
    public final u f7805b;

    /* renamed from: c, reason: collision with root package name */
    public final G f7806c = new G();

    /* renamed from: d, reason: collision with root package name */
    public final l4.m f7807d = new l4.m();

    /* renamed from: e, reason: collision with root package name */
    public final l4.m f7808e = new l4.m();

    /* renamed from: f, reason: collision with root package name */
    public final I1.e f7809f;

    /* renamed from: g, reason: collision with root package name */
    public long f7810g;

    /* renamed from: h, reason: collision with root package name */
    public long f7811h;

    /* renamed from: i, reason: collision with root package name */
    public long f7812i;

    /* renamed from: j, reason: collision with root package name */
    public a0 f7813j;

    /* renamed from: k, reason: collision with root package name */
    public long f7814k;

    public z(R2.C c3, u uVar) {
        this.f7804a = c3;
        this.f7805b = uVar;
        I1.e eVar = new I1.e();
        int highestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        eVar.f3229a = 0;
        eVar.f3230b = -1;
        eVar.f3231c = 0;
        eVar.f3233e = new long[highestOneBit];
        eVar.f3232d = highestOneBit - 1;
        this.f7809f = eVar;
        this.f7810g = -9223372036854775807L;
        this.f7813j = a0.f16865d;
        this.f7811h = -9223372036854775807L;
        this.f7812i = -9223372036854775807L;
    }

    public final void a(long j9, long j10) {
        while (true) {
            I1.e eVar = this.f7809f;
            int i9 = eVar.f3231c;
            if (i9 == 0) {
                return;
            }
            if (i9 == 0) {
                throw new NoSuchElementException();
            }
            long j11 = ((long[]) eVar.f3233e)[eVar.f3229a];
            Long l = (Long) this.f7808e.d(j11);
            u uVar = this.f7805b;
            if (l != null && l.longValue() != this.f7814k) {
                this.f7814k = l.longValue();
                uVar.f(2);
            }
            long j12 = this.f7814k;
            G g2 = this.f7806c;
            int a2 = this.f7805b.a(j11, j9, j10, j12, false, false, g2);
            final R2.C c3 = this.f7804a;
            C0320c c0320c = (C0320c) c3.f5718c;
            if (a2 == 0 || a2 == 1) {
                this.f7811h = j11;
                boolean z8 = a2 == 0;
                long d4 = eVar.d();
                a0 a0Var = (a0) this.f7807d.d(d4);
                if (a0Var != null && !a0Var.equals(a0.f16865d) && !a0Var.equals(this.f7813j)) {
                    this.f7813j = a0Var;
                    C1371n c1371n = new C1371n();
                    c1371n.f16937t = a0Var.f16866a;
                    c1371n.f16938u = a0Var.f16867b;
                    c1371n.m = AbstractC1341D.n("video/raw");
                    c3.f5717b = new C1372o(c1371n);
                    c0320c.f7661h.execute(new A6.l(25, c3, a0Var));
                }
                long nanoTime = z8 ? System.nanoTime() : g2.f5051b;
                boolean z9 = uVar.f7769e != 3;
                uVar.f7769e = 3;
                uVar.l.getClass();
                uVar.f7771g = AbstractC1527v.M(SystemClock.elapsedRealtime());
                if (z9 && c0320c.f7657d != null) {
                    final int i10 = 0;
                    c0320c.f7661h.execute(new Runnable() { // from class: Y0.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    ((C0320c) c3.f5718c).f7660g.b();
                                    break;
                                default:
                                    ((C0320c) c3.f5718c).f7660g.c();
                                    break;
                            }
                        }
                    });
                }
                C1372o c1372o = (C1372o) c3.f5717b;
                c0320c.f7662i.e(d4, nanoTime, c1372o == null ? new C1372o(new C1371n()) : c1372o, null);
                h hVar = (h) c0320c.f7656c.remove();
                hVar.f7679c.W0(hVar.f7677a, hVar.f7678b, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.f7811h = j11;
                eVar.d();
                final int i11 = 1;
                c0320c.f7661h.execute(new Runnable() { // from class: Y0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                ((C0320c) c3.f5718c).f7660g.b();
                                break;
                            default:
                                ((C0320c) c3.f5718c).f7660g.c();
                                break;
                        }
                    }
                });
                h hVar2 = (h) c0320c.f7656c.remove();
                hVar2.f7679c.a1(hVar2.f7677a, hVar2.f7678b);
            } else {
                if (a2 != 4) {
                    if (a2 != 5) {
                        throw new IllegalStateException(String.valueOf(a2));
                    }
                    return;
                }
                this.f7811h = j11;
            }
        }
    }
}
