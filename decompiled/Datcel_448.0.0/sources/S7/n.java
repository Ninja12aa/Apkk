package S7;

import Q7.I0;
import g0.InterfaceC0741n;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class n extends c {

    /* renamed from: x, reason: collision with root package name */
    public final a f6344x;

    public n(int i9, a aVar) {
        super(i9);
        this.f6344x = aVar;
        if (aVar != a.f6302a) {
            if (i9 < 1) {
                throw new IllegalArgumentException(U4.e.g("Buffered channel capacity must be at least 1, but ", i9, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.s.a(c.class).c() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Object obj, boolean z8) {
        a aVar = a.f6304c;
        C1502k c1502k = C1502k.f17666a;
        if (this.f6344x == aVar) {
            Object d4 = super.d(obj);
            return (!(d4 instanceof i) || (d4 instanceof h)) ? d4 : c1502k;
        }
        InterfaceC0741n interfaceC0741n = e.f6323d;
        k kVar = (k) c.f6313f.get(this);
        while (true) {
            long andIncrement = c.f6309b.getAndIncrement(this);
            long j9 = 1152921504606846975L & andIncrement;
            boolean q4 = q(andIncrement, false);
            int i9 = e.f6321b;
            long j10 = i9;
            long j11 = j9 / j10;
            int i10 = (int) (j9 % j10);
            if (kVar.f7152c != j11) {
                k a2 = c.a(this, j11, kVar);
                if (a2 != null) {
                    kVar = a2;
                } else if (q4) {
                    return new h(n());
                }
            }
            int e9 = c.e(this, kVar, i10, obj, j9, interfaceC0741n, q4);
            if (e9 == 0) {
                kVar.a();
                return c1502k;
            }
            if (e9 == 1) {
                break;
            }
            if (e9 != 2) {
                if (e9 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (e9 == 4) {
                    if (j9 < c.f6310c.get(this)) {
                        kVar.a();
                    }
                    return new h(n());
                }
                if (e9 == 5) {
                    kVar.a();
                }
            } else {
                if (q4) {
                    kVar.i();
                    return new h(n());
                }
                I0 i02 = interfaceC0741n instanceof I0 ? (I0) interfaceC0741n : null;
                if (i02 != null) {
                    i02.a(kVar, i10 + i9);
                }
                i((kVar.f7152c * j10) + i10);
            }
        }
    }

    @Override // S7.c, S7.t
    public final Object b(Object obj, InterfaceC1572f interfaceC1572f) {
        if (C(obj, true) instanceof h) {
            throw n();
        }
        return C1502k.f17666a;
    }

    @Override // S7.c, S7.t
    public final Object d(Object obj) {
        return C(obj, false);
    }

    @Override // S7.c
    public final boolean s() {
        return this.f6344x == a.f6303b;
    }
}
