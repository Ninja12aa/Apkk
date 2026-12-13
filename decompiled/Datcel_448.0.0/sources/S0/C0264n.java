package S0;

import java.util.List;
import x4.AbstractC1451L;
import x4.C1447H;
import y0.AbstractC1506a;

/* renamed from: S0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0264n implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final x4.i0 f6116a;

    /* renamed from: b, reason: collision with root package name */
    public long f6117b;

    public C0264n(List list, List list2) {
        C1447H C8 = AbstractC1451L.C();
        AbstractC1506a.c(list.size() == list2.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            C8.a(new C0263m((l0) list.get(i9), (List) list2.get(i9)));
        }
        this.f6116a = C8.f();
        this.f6117b = -9223372036854775807L;
    }

    @Override // S0.l0
    public final boolean c() {
        int i9 = 0;
        while (true) {
            x4.i0 i0Var = this.f6116a;
            if (i9 >= i0Var.f17554d) {
                return false;
            }
            if (((C0263m) i0Var.get(i9)).f6111a.c()) {
                return true;
            }
            i9++;
        }
    }

    @Override // S0.l0
    public final long l() {
        int i9 = 0;
        long j9 = Long.MAX_VALUE;
        while (true) {
            x4.i0 i0Var = this.f6116a;
            if (i9 >= i0Var.f17554d) {
                break;
            }
            long l = ((C0263m) i0Var.get(i9)).f6111a.l();
            if (l != Long.MIN_VALUE) {
                j9 = Math.min(j9, l);
            }
            i9++;
        }
        if (j9 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j9;
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        boolean z8;
        boolean z9 = false;
        do {
            long l = l();
            if (l == Long.MIN_VALUE) {
                return z9;
            }
            int i9 = 0;
            z8 = false;
            while (true) {
                x4.i0 i0Var = this.f6116a;
                if (i9 >= i0Var.f17554d) {
                    break;
                }
                long l8 = ((C0263m) i0Var.get(i9)).f6111a.l();
                boolean z10 = l8 != Long.MIN_VALUE && l8 <= y8.f785a;
                if (l8 == l || z10) {
                    z8 |= ((C0263m) i0Var.get(i9)).f6111a.o(y8);
                }
                i9++;
            }
            z9 |= z8;
        } while (z8);
        return z9;
    }

    @Override // S0.l0
    public final long s() {
        int i9 = 0;
        long j9 = Long.MAX_VALUE;
        long j10 = Long.MAX_VALUE;
        while (true) {
            x4.i0 i0Var = this.f6116a;
            if (i9 >= i0Var.f17554d) {
                break;
            }
            C0263m c0263m = (C0263m) i0Var.get(i9);
            long s5 = c0263m.f6111a.s();
            AbstractC1451L abstractC1451L = c0263m.f6112b;
            if ((abstractC1451L.contains(1) || abstractC1451L.contains(2) || abstractC1451L.contains(4)) && s5 != Long.MIN_VALUE) {
                j9 = Math.min(j9, s5);
            }
            if (s5 != Long.MIN_VALUE) {
                j10 = Math.min(j10, s5);
            }
            i9++;
        }
        if (j9 != Long.MAX_VALUE) {
            this.f6117b = j9;
            return j9;
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j11 = this.f6117b;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // S0.l0
    public final void x(long j9) {
        int i9 = 0;
        while (true) {
            x4.i0 i0Var = this.f6116a;
            if (i9 >= i0Var.f17554d) {
                return;
            }
            ((C0263m) i0Var.get(i9)).x(j9);
            i9++;
        }
    }
}
