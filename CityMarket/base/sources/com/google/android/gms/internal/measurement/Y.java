package com.google.android.gms.internal.measurement;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC1567b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f17827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f17828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f17829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17830e;

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    public Y(I i10, I i11, byte[] bArr) {
        super(null);
        this.f17827b = i10;
        this.f17828c = i11;
        int iA = i11.a();
        if (!(iA <= 28)) {
            throw new IllegalArgumentException("metadata size too large");
        }
        int[] iArr = new int[iA];
        this.f17829d = iArr;
        long j10 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < iA) {
            C1786o c1786oD = d(i12);
            long j11 = c1786oD.f18193e | j10;
            if (j11 == j10) {
                int i14 = 0;
                while (true) {
                    if (i14 >= i13) {
                        i14 = -1;
                        break;
                    } else if (c1786oD.equals(d(iArr[i14] & 31))) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 != -1) {
                    iArr[i14] = c1786oD.f18191c ? iArr[i14] | (1 << (i12 + 4)) : i12;
                } else {
                    iArr[i13] = i12;
                    i13++;
                }
            } else {
                iArr[i13] = i12;
                i13++;
            }
            i12++;
            j10 = j11;
        }
        this.f17830e = i13;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final void a(P p10, D d10) {
        for (int i10 = 0; i10 < this.f17830e; i10++) {
            int i11 = this.f17829d[i10];
            C1786o c1786oD = d(i11 & 31);
            if (c1786oD.f18191c) {
                p10.b(c1786oD, new X(this, c1786oD, i11, null), d10);
            } else {
                I i12 = this.f17827b;
                int iA = i12.a();
                if (i11 >= iA) {
                    i12 = this.f17828c;
                    i11 -= iA;
                }
                p10.a(c1786oD, c1786oD.f18190b.cast(i12.c(i11)), d10);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final int b() {
        return this.f17830e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final Set c() {
        return new W(this);
    }

    public final C1786o d(int i10) {
        I i11 = this.f17827b;
        int iA = i11.a();
        if (i10 >= iA) {
            i11 = this.f17828c;
            i10 -= iA;
        }
        return i11.b(i10);
    }
}
