package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1737l1 extends AbstractC1720k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18129c;

    public C1737l1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f18129c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final byte b(int i10) {
        return this.f18129c[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final int c() {
        return this.f18129c.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final AbstractC1720k1 d(int i10, int i11) {
        byte[] bArr = this.f18129c;
        int iS = AbstractC1754m1.s(0, i11, bArr.length);
        return iS == 0 ? AbstractC1754m1.f18152b : new C1703j1(bArr, 0, iS);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final void e(int i10, byte[] bArr) {
        System.arraycopy(this.f18129c, 0, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final void f(AbstractC1923w1 abstractC1923w1) {
        byte[] bArr = this.f18129c;
        abstractC1923w1.a(0, bArr.length, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final boolean g(AbstractC1754m1 abstractC1754m1) {
        boolean z10 = abstractC1754m1 instanceof C1737l1;
        byte[] bArr = this.f18129c;
        if (z10) {
            return Arrays.equals(bArr, ((C1737l1) abstractC1754m1).f18129c);
        }
        boolean z11 = abstractC1754m1 instanceof C1703j1;
        if (!z11) {
            return abstractC1754m1.g(this);
        }
        C1703j1 c1703j1 = (C1703j1) abstractC1754m1;
        int i10 = c1703j1.f18084e;
        int length = bArr.length;
        if (length > i10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb2.append("Length too large: ");
            sb2.append(length);
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (length <= i10) {
            if (z10) {
                return AbstractC1754m1.t(bArr, 0, 0, ((C1737l1) abstractC1754m1).f18129c, length);
            }
            if (!z11) {
                return abstractC1754m1.d(0, length).equals(d(0, length));
            }
            C1703j1 c1703j2 = (C1703j1) abstractC1754m1;
            return AbstractC1754m1.t(bArr, 0, c1703j2.f18083d, c1703j2.f18082c, length);
        }
        int length2 = String.valueOf(length).length();
        int i11 = c1703j1.f18084e;
        StringBuilder sb3 = new StringBuilder(length2 + 27 + String.valueOf(i11).length());
        sb3.append("Ran off end of other: 0, ");
        sb3.append(length);
        sb3.append(", ");
        sb3.append(i11);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final int h(int i10, int i11) {
        return W1.a(i10, this.f18129c, 0, i11);
    }
}
