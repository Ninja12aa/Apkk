package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1703j1 extends AbstractC1720k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18084e;

    public C1703j1(byte[] bArr, int i10, int i11) {
        super(null);
        AbstractC1754m1.s(i10, i10 + i11, bArr.length);
        this.f18082c = bArr;
        this.f18083d = i10;
        this.f18084e = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final byte b(int i10) {
        return this.f18082c[this.f18083d + i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final int c() {
        return this.f18084e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final AbstractC1720k1 d(int i10, int i11) {
        int iS = AbstractC1754m1.s(i10, i11, this.f18084e);
        if (iS == 0) {
            return AbstractC1754m1.f18152b;
        }
        return new C1703j1(this.f18082c, this.f18083d + i10, iS);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final void e(int i10, byte[] bArr) {
        System.arraycopy(this.f18082c, this.f18083d, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final void f(AbstractC1923w1 abstractC1923w1) {
        abstractC1923w1.a(this.f18083d, this.f18084e, this.f18082c);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final boolean g(AbstractC1754m1 abstractC1754m1) {
        boolean z10 = abstractC1754m1 instanceof C1737l1;
        if (!z10 && !(abstractC1754m1 instanceof C1703j1)) {
            return abstractC1754m1.g(this);
        }
        int iC = abstractC1754m1.c();
        int i10 = this.f18084e;
        if (i10 > iC) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i10).length());
            sb2.append("Length too large: ");
            sb2.append(i10);
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 > abstractC1754m1.c()) {
            int iC2 = abstractC1754m1.c();
            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 27 + String.valueOf(iC2).length());
            sb3.append("Ran off end of other: 0, ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(iC2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f18082c;
        int i11 = this.f18083d;
        if (z10) {
            return AbstractC1754m1.t(bArr, i11, 0, ((C1737l1) abstractC1754m1).f18129c, i10);
        }
        if (!(abstractC1754m1 instanceof C1703j1)) {
            return abstractC1754m1.d(0, i10).equals(d(i11, i10 + i11));
        }
        C1703j1 c1703j1 = (C1703j1) abstractC1754m1;
        return AbstractC1754m1.t(bArr, i11, c1703j1.f18083d, c1703j1.f18082c, i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1754m1
    public final int h(int i10, int i11) {
        return W1.a(i10, this.f18082c, this.f18083d, i11);
    }
}
