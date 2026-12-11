package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class Q extends S {

    /* renamed from: U, reason: collision with root package name */
    public final byte[] f7082U;

    /* renamed from: V, reason: collision with root package name */
    public final int f7083V;

    /* renamed from: W, reason: collision with root package name */
    public final int f7084W;

    public Q(byte[] bArr, int i5, int i6) {
        U.r(i5, i5 + i6, bArr.length);
        this.f7082U = bArr;
        this.f7083V = i5;
        this.f7084W = i6;
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final byte a(int i5) {
        return this.f7082U[this.f7083V + i5];
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final int b() {
        return this.f7084W;
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final S c(int i5, int i6) {
        int r6 = U.r(i5, i6, this.f7084W);
        if (r6 == 0) {
            return U.f7135T;
        }
        return new Q(this.f7082U, this.f7083V + i5, r6);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final void f(byte[] bArr, int i5) {
        System.arraycopy(this.f7082U, this.f7083V, bArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final void i(AbstractC0773a0 abstractC0773a0) {
        abstractC0773a0.d(this.f7082U, this.f7083V, this.f7084W);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final boolean j(U u3) {
        boolean z2 = u3 instanceof T;
        if (!z2 && !(u3 instanceof Q)) {
            return u3.j(this);
        }
        int b2 = u3.b();
        int i5 = this.f7084W;
        if (i5 > b2) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 18 + String.valueOf(i5).length());
            sb.append("Length too large: ");
            sb.append(i5);
            sb.append(i5);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i5 > u3.b()) {
            int b4 = u3.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 27 + String.valueOf(b4).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i5);
            sb2.append(", ");
            sb2.append(b4);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f7082U;
        int i6 = this.f7083V;
        if (z2) {
            return U.s(i6, 0, i5, bArr, ((T) u3).f7120U);
        }
        if (!(u3 instanceof Q)) {
            return u3.c(0, i5).equals(c(i6, i5 + i6));
        }
        Q q2 = (Q) u3;
        return U.s(i6, q2.f7083V, i5, bArr, q2.f7082U);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final int l(int i5, int i6) {
        return AbstractC0938r0.a(i5, this.f7082U, this.f7083V, i6);
    }
}
