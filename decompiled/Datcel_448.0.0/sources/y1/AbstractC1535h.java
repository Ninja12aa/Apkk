package y1;

import java.util.ArrayDeque;
import u7.C1300H;
import v0.C1360c;
import x1.i;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: y1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1535h implements x1.e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f17818a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f17819b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f17820c;

    /* renamed from: d, reason: collision with root package name */
    public C1534g f17821d;

    /* renamed from: e, reason: collision with root package name */
    public long f17822e;

    /* renamed from: f, reason: collision with root package name */
    public long f17823f;

    /* renamed from: g, reason: collision with root package name */
    public long f17824g;

    public AbstractC1535h() {
        for (int i9 = 0; i9 < 10; i9++) {
            this.f17818a.add(new C1534g(1));
        }
        this.f17819b = new ArrayDeque();
        for (int i10 = 0; i10 < 2; i10++) {
            ArrayDeque arrayDeque = this.f17819b;
            C1300H c1300h = new C1300H(this, 13);
            x1.c cVar = new x1.c();
            cVar.f17448u = c1300h;
            arrayDeque.add(cVar);
        }
        this.f17820c = new ArrayDeque();
        this.f17824g = -9223372036854775807L;
    }

    @Override // B0.d
    public final void a(i iVar) {
        AbstractC1506a.c(iVar == this.f17821d);
        C1534g c1534g = (C1534g) iVar;
        if (!c1534g.p(4)) {
            long j9 = c1534g.f255t;
            if (j9 != Long.MIN_VALUE) {
                long j10 = this.f17824g;
                if (j10 != -9223372036854775807L && j9 < j10) {
                    c1534g.A();
                    this.f17818a.add(c1534g);
                    this.f17821d = null;
                }
            }
        }
        long j11 = this.f17823f;
        this.f17823f = 1 + j11;
        c1534g.f17817x = j11;
        this.f17820c.add(c1534g);
        this.f17821d = null;
    }

    @Override // B0.d
    public final void b(long j9) {
        this.f17824g = j9;
    }

    @Override // x1.e
    public final void c(long j9) {
        this.f17822e = j9;
    }

    @Override // B0.d
    public final Object e() {
        AbstractC1506a.i(this.f17821d == null);
        ArrayDeque arrayDeque = this.f17818a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        C1534g c1534g = (C1534g) arrayDeque.pollFirst();
        this.f17821d = c1534g;
        return c1534g;
    }

    public abstract C1360c f();

    @Override // B0.d
    public void flush() {
        ArrayDeque arrayDeque;
        this.f17823f = 0L;
        this.f17822e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.f17820c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f17818a;
            if (isEmpty) {
                break;
            }
            C1534g c1534g = (C1534g) arrayDeque2.poll();
            String str = AbstractC1527v.f17731a;
            c1534g.A();
            arrayDeque.add(c1534g);
        }
        C1534g c1534g2 = this.f17821d;
        if (c1534g2 != null) {
            c1534g2.A();
            arrayDeque.add(c1534g2);
            this.f17821d = null;
        }
    }

    public abstract void g(C1534g c1534g);

    @Override // B0.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public x1.c d() {
        ArrayDeque arrayDeque = this.f17819b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.f17820c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            C1534g c1534g = (C1534g) arrayDeque2.peek();
            String str = AbstractC1527v.f17731a;
            if (c1534g.f255t > this.f17822e) {
                return null;
            }
            C1534g c1534g2 = (C1534g) arrayDeque2.poll();
            boolean p9 = c1534g2.p(4);
            ArrayDeque arrayDeque3 = this.f17818a;
            if (p9) {
                x1.c cVar = (x1.c) arrayDeque.pollFirst();
                cVar.i(4);
                c1534g2.A();
                arrayDeque3.add(c1534g2);
                return cVar;
            }
            g(c1534g2);
            if (i()) {
                C1360c f9 = f();
                x1.c cVar2 = (x1.c) arrayDeque.pollFirst();
                long j9 = c1534g2.f255t;
                cVar2.f258c = j9;
                cVar2.f17445e = f9;
                cVar2.f17446f = j9;
                c1534g2.A();
                arrayDeque3.add(c1534g2);
                return cVar2;
            }
            c1534g2.A();
            arrayDeque3.add(c1534g2);
        }
    }

    public abstract boolean i();

    @Override // B0.d
    public void release() {
    }
}
