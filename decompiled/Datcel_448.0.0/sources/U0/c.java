package U0;

import S0.f0;
import java.util.ArrayList;
import x1.C1436a;
import x4.AbstractC1451L;
import x4.C1442C;
import x4.C1447H;
import x4.C1448I;
import x4.C1483s;
import x4.g0;
import x4.i0;
import x4.p0;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: b, reason: collision with root package name */
    public static final C1442C f6726b = new C1442C(new C1483s(new f0(4), g0.f17550a), new C1483s(new f0(5), p0.f17589a));

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6727a = new ArrayList();

    @Override // U0.a
    public final AbstractC1451L a(long j9) {
        ArrayList arrayList = this.f6727a;
        if (!arrayList.isEmpty()) {
            if (j9 >= ((C1436a) arrayList.get(0)).f17439b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    C1436a c1436a = (C1436a) arrayList.get(i9);
                    if (j9 >= c1436a.f17439b && j9 < c1436a.f17441d) {
                        arrayList2.add(c1436a);
                    }
                    if (j9 < c1436a.f17439b) {
                        break;
                    }
                }
                i0 J8 = AbstractC1451L.J(f6726b, arrayList2);
                C1447H C8 = AbstractC1451L.C();
                for (int i10 = 0; i10 < J8.f17554d; i10++) {
                    C8.c(((C1436a) J8.get(i10)).f17438a);
                }
                return C8.f();
            }
        }
        C1448I c1448i = AbstractC1451L.f17499b;
        return i0.f17552e;
    }

    @Override // U0.a
    public final long b(long j9) {
        int i9 = 0;
        long j10 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f6727a;
            if (i9 >= arrayList.size()) {
                break;
            }
            long j11 = ((C1436a) arrayList.get(i9)).f17439b;
            long j12 = ((C1436a) arrayList.get(i9)).f17441d;
            if (j9 < j11) {
                j10 = j10 == -9223372036854775807L ? j11 : Math.min(j10, j11);
            } else {
                if (j9 < j12) {
                    j10 = j10 == -9223372036854775807L ? j12 : Math.min(j10, j12);
                }
                i9++;
            }
        }
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        return Long.MIN_VALUE;
    }

    @Override // U0.a
    public final long c(long j9) {
        ArrayList arrayList = this.f6727a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j9 < ((C1436a) arrayList.get(0)).f17439b) {
            return -9223372036854775807L;
        }
        long j10 = ((C1436a) arrayList.get(0)).f17439b;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            long j11 = ((C1436a) arrayList.get(i9)).f17439b;
            long j12 = ((C1436a) arrayList.get(i9)).f17441d;
            if (j12 > j9) {
                if (j11 > j9) {
                    break;
                }
                j10 = Math.max(j10, j11);
            } else {
                j10 = Math.max(j10, j12);
            }
        }
        return j10;
    }

    @Override // U0.a
    public final void clear() {
        this.f6727a.clear();
    }

    @Override // U0.a
    public final boolean d(C1436a c1436a, long j9) {
        long j10 = c1436a.f17439b;
        AbstractC1506a.c(j10 != -9223372036854775807L);
        AbstractC1506a.c(c1436a.f17440c != -9223372036854775807L);
        boolean z8 = j10 <= j9 && j9 < c1436a.f17441d;
        ArrayList arrayList = this.f6727a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j10 >= ((C1436a) arrayList.get(size)).f17439b) {
                arrayList.add(size + 1, c1436a);
                return z8;
            }
        }
        arrayList.add(0, c1436a);
        return z8;
    }

    @Override // U0.a
    public final void f(long j9) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f6727a;
            if (i9 >= arrayList.size()) {
                return;
            }
            long j10 = ((C1436a) arrayList.get(i9)).f17439b;
            if (j9 > j10 && j9 > ((C1436a) arrayList.get(i9)).f17441d) {
                arrayList.remove(i9);
                i9--;
            } else if (j9 < j10) {
                return;
            }
            i9++;
        }
    }
}
