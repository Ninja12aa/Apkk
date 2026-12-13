package x1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import u7.C1303K;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.C1483s;
import x4.g0;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: x1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1437b implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final C1483s f17442c = new C1483s(new C1303K(10), g0.f17550a);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1451L f17443a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f17444b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1437b(i0 i0Var) {
        int i9 = 0;
        boolean z8 = true;
        int i10 = i0Var.f17554d;
        if (i10 == 1) {
            C1448I listIterator = i0Var.listIterator(0);
            Object next = listIterator.next();
            if (listIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i9 < 4 && listIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(listIterator.next());
                    i9++;
                }
                if (listIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            C1436a c1436a = (C1436a) next;
            long j9 = c1436a.f17439b;
            long j10 = j9 == -9223372036854775807L ? 0L : j9;
            long j11 = c1436a.f17440c;
            AbstractC1451L abstractC1451L = c1436a.f17438a;
            if (j11 == -9223372036854775807L) {
                this.f17443a = AbstractC1451L.H(abstractC1451L);
                this.f17444b = new long[]{j10};
                return;
            } else {
                C1448I c1448i = AbstractC1451L.f17499b;
                this.f17443a = AbstractC1451L.I(abstractC1451L, i0.f17552e);
                this.f17444b = new long[]{j10, j11 + j10};
                return;
            }
        }
        long[] jArr = new long[i10 * 2];
        this.f17444b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        i0 J8 = AbstractC1451L.J(f17442c, i0Var);
        int i11 = 0;
        while (i9 < J8.f17554d) {
            C1436a c1436a2 = (C1436a) J8.get(i9);
            long j12 = c1436a2.f17439b;
            j12 = j12 == -9223372036854775807L ? 0L : j12;
            long j13 = c1436a2.f17440c;
            long j14 = j12 + j13;
            AbstractC1451L abstractC1451L2 = c1436a2.f17438a;
            boolean z9 = z8;
            if (i11 != 0) {
                int i12 = i11 - 1;
                long j15 = this.f17444b[i12];
                if (j15 >= j12) {
                    if (j15 == j12 && ((AbstractC1451L) arrayList.get(i12)).isEmpty()) {
                        arrayList.set(i12, abstractC1451L2);
                    } else {
                        AbstractC1506a.A("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.f17444b[i12] = j12;
                        arrayList.set(i12, abstractC1451L2);
                    }
                    if (j13 == -9223372036854775807L) {
                        this.f17444b[i11] = j14;
                        arrayList.add(i0.f17552e);
                        i11++;
                    }
                    i9++;
                    z8 = z9;
                }
            }
            this.f17444b[i11] = j12;
            arrayList.add(abstractC1451L2);
            i11++;
            if (j13 == -9223372036854775807L) {
            }
            i9++;
            z8 = z9;
        }
        this.f17443a = AbstractC1451L.D(arrayList);
    }

    @Override // x1.d
    public final int a(long j9) {
        int a2 = AbstractC1527v.a(this.f17444b, j9, false);
        if (a2 < this.f17443a.size()) {
            return a2;
        }
        return -1;
    }

    @Override // x1.d
    public final long b(int i9) {
        AbstractC1506a.c(i9 < this.f17443a.size());
        return this.f17444b[i9];
    }

    @Override // x1.d
    public final List c(long j9) {
        int e9 = AbstractC1527v.e(this.f17444b, j9, false);
        if (e9 != -1) {
            return (AbstractC1451L) this.f17443a.get(e9);
        }
        C1448I c1448i = AbstractC1451L.f17499b;
        return i0.f17552e;
    }

    @Override // x1.d
    public final int d() {
        return this.f17443a.size();
    }
}
