package U0;

import g5.C0764g;
import j5.InterfaceC0868f;
import java.util.AbstractMap;
import java.util.ArrayList;
import x1.C1436a;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class d implements a, InterfaceC0868f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6728a;

    public d() {
        this.f6728a = new ArrayList();
    }

    @Override // U0.a
    public AbstractC1451L a(long j9) {
        int g2 = g(j9);
        if (g2 == 0) {
            C1448I c1448i = AbstractC1451L.f17499b;
            return i0.f17552e;
        }
        C1436a c1436a = (C1436a) this.f6728a.get(g2 - 1);
        long j10 = c1436a.f17441d;
        if (j10 == -9223372036854775807L || j9 < j10) {
            return c1436a.f17438a;
        }
        C1448I c1448i2 = AbstractC1451L.f17499b;
        return i0.f17552e;
    }

    @Override // U0.a
    public long b(long j9) {
        ArrayList arrayList = this.f6728a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j9 < ((C1436a) arrayList.get(0)).f17439b) {
            return ((C1436a) arrayList.get(0)).f17439b;
        }
        for (int i9 = 1; i9 < arrayList.size(); i9++) {
            C1436a c1436a = (C1436a) arrayList.get(i9);
            if (j9 < c1436a.f17439b) {
                long j10 = ((C1436a) arrayList.get(i9 - 1)).f17441d;
                long j11 = c1436a.f17439b;
                return (j10 == -9223372036854775807L || j10 <= j9 || j10 >= j11) ? j11 : j10;
            }
        }
        long j12 = ((C1436a) AbstractC1484t.j(arrayList)).f17441d;
        if (j12 == -9223372036854775807L || j9 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // U0.a
    public long c(long j9) {
        ArrayList arrayList = this.f6728a;
        if (arrayList.isEmpty() || j9 < ((C1436a) arrayList.get(0)).f17439b) {
            return -9223372036854775807L;
        }
        for (int i9 = 1; i9 < arrayList.size(); i9++) {
            long j10 = ((C1436a) arrayList.get(i9)).f17439b;
            if (j9 == j10) {
                return j10;
            }
            if (j9 < j10) {
                C1436a c1436a = (C1436a) arrayList.get(i9 - 1);
                long j11 = c1436a.f17441d;
                return (j11 == -9223372036854775807L || j11 > j9) ? c1436a.f17439b : j11;
            }
        }
        C1436a c1436a2 = (C1436a) AbstractC1484t.j(arrayList);
        long j12 = c1436a2.f17441d;
        return (j12 == -9223372036854775807L || j9 < j12) ? c1436a2.f17439b : j12;
    }

    @Override // U0.a
    public void clear() {
        this.f6728a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // U0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(C1436a c1436a, long j9) {
        boolean z8;
        int size;
        long j10 = c1436a.f17439b;
        AbstractC1506a.c(j10 != -9223372036854775807L);
        if (j10 <= j9) {
            long j11 = c1436a.f17441d;
            if (j11 == -9223372036854775807L || j9 < j11) {
                z8 = true;
                ArrayList arrayList = this.f6728a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j10 >= ((C1436a) arrayList.get(size)).f17439b) {
                        arrayList.add(size + 1, c1436a);
                        return z8;
                    }
                    if (((C1436a) arrayList.get(size)).f17439b <= j9) {
                        z8 = false;
                    }
                }
                arrayList.add(0, c1436a);
                return z8;
            }
        }
        z8 = false;
        ArrayList arrayList2 = this.f6728a;
        while (size >= 0) {
        }
        arrayList2.add(0, c1436a);
        return z8;
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        this.f6728a.add(new AbstractMap.SimpleImmutableEntry(c0764g, obj));
        return null;
    }

    @Override // U0.a
    public void f(long j9) {
        int g2 = g(j9);
        if (g2 == 0) {
            return;
        }
        ArrayList arrayList = this.f6728a;
        long j10 = ((C1436a) arrayList.get(g2 - 1)).f17441d;
        if (j10 == -9223372036854775807L || j10 >= j9) {
            g2--;
        }
        arrayList.subList(0, g2).clear();
    }

    public int g(long j9) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f6728a;
            if (i9 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j9 < ((C1436a) arrayList.get(i9)).f17439b) {
                return i9;
            }
            i9++;
        }
    }

    public d(ArrayList arrayList) {
        this.f6728a = arrayList;
    }
}
