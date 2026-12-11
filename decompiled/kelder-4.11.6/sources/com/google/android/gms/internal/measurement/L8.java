package com.google.android.gms.internal.measurement;

import java.util.Set;

/* loaded from: classes.dex */
public final class L8 extends AbstractC0792c {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0842h f7029b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0842h f7030c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f7031d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7032e;

    public L8(AbstractC0842h abstractC0842h, AbstractC0842h abstractC0842h2) {
        this.f7029b = abstractC0842h;
        this.f7030c = abstractC0842h2;
        int a3 = abstractC0842h2.a();
        if (!(a3 <= 28)) {
            throw new IllegalArgumentException("metadata size too large");
        }
        int[] iArr = new int[a3];
        this.f7031d = iArr;
        long j = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < a3) {
            r8 d4 = d(i5);
            long j6 = d4.f7541e | j;
            if (j6 == j) {
                int i7 = 0;
                while (true) {
                    if (i7 >= i6) {
                        i7 = -1;
                        break;
                    } else if (d4.equals(d(iArr[i7] & 31))) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 != -1) {
                    iArr[i7] = d4.f7539c ? iArr[i7] | (1 << (i5 + 4)) : i5;
                    i5++;
                    j = j6;
                }
            }
            iArr[i6] = i5;
            i6++;
            i5++;
            j = j6;
        }
        this.f7032e = i6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final void a(I8 i8, D8 d8) {
        for (int i5 = 0; i5 < this.f7032e; i5++) {
            int i6 = this.f7031d[i5];
            r8 d4 = d(i6 & 31);
            if (d4.f7539c) {
                i8.b(d4, new K8(this, d4, i6), d8);
            } else {
                AbstractC0842h abstractC0842h = this.f7029b;
                int a3 = abstractC0842h.a();
                if (i6 >= a3) {
                    abstractC0842h = this.f7030c;
                    i6 -= a3;
                }
                i8.a(d4, d4.f7538b.cast(abstractC0842h.i(i6)), d8);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final int b() {
        return this.f7032e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final Set c() {
        return new androidx.datastore.preferences.protobuf.d0(this);
    }

    public final r8 d(int i5) {
        AbstractC0842h abstractC0842h = this.f7029b;
        int a3 = abstractC0842h.a();
        return i5 >= a3 ? this.f7030c.h(i5 - a3) : abstractC0842h.h(i5);
    }
}
