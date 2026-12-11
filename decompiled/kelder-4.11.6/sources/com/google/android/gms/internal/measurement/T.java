package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class T extends S {

    /* renamed from: U, reason: collision with root package name */
    public final byte[] f7120U;

    public T(byte[] bArr) {
        bArr.getClass();
        this.f7120U = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final byte a(int i5) {
        return this.f7120U[i5];
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final int b() {
        return this.f7120U.length;
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final S c(int i5, int i6) {
        byte[] bArr = this.f7120U;
        int r6 = U.r(0, i6, bArr.length);
        return r6 == 0 ? U.f7135T : new Q(bArr, 0, r6);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final void f(byte[] bArr, int i5) {
        System.arraycopy(this.f7120U, 0, bArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final void i(AbstractC0773a0 abstractC0773a0) {
        byte[] bArr = this.f7120U;
        abstractC0773a0.d(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final boolean j(U u3) {
        boolean z2 = u3 instanceof T;
        byte[] bArr = this.f7120U;
        if (z2) {
            return Arrays.equals(bArr, ((T) u3).f7120U);
        }
        boolean z6 = u3 instanceof Q;
        if (!z6) {
            return u3.j(this);
        }
        Q q2 = (Q) u3;
        int i5 = q2.f7084W;
        int length = bArr.length;
        if (length > i5) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i5) {
            if (z2) {
                return U.s(0, 0, length, bArr, ((T) u3).f7120U);
            }
            if (!z6) {
                return u3.c(0, length).equals(c(0, length));
            }
            Q q6 = (Q) u3;
            return U.s(0, q6.f7083V, length, bArr, q6.f7082U);
        }
        int length2 = String.valueOf(length).length();
        int i6 = q2.f7084W;
        StringBuilder sb2 = new StringBuilder(length2 + 27 + String.valueOf(i6).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i6);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final int l(int i5, int i6) {
        return AbstractC0938r0.a(i5, this.f7120U, 0, i6);
    }
}
