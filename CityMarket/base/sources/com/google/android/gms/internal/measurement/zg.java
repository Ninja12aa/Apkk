package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zg extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f18555a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18556b = 0;

    @Override // com.google.android.gms.internal.measurement.I
    public final int a() {
        return this.f18556b;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final C1786o b(int i10) {
        if (i10 < this.f18556b) {
            return (C1786o) this.f18555a[i10 + i10];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final Object c(int i10) {
        if (i10 < this.f18556b) {
            return this.f18555a[i10 + i10 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final Object d(C1786o c1786o) {
        int iF = f(c1786o);
        if (iF == -1) {
            return null;
        }
        return c1786o.f18190b.cast(this.f18555a[iF + iF + 1]);
    }

    public final void e(C1786o c1786o, Object obj) {
        int iF;
        if (!c1786o.f18191c && (iF = f(c1786o)) != -1) {
            R0.a(obj, "metadata value");
            this.f18555a[iF + iF + 1] = obj;
            return;
        }
        int i10 = this.f18556b + 1;
        Object[] objArr = this.f18555a;
        int length = objArr.length;
        if (i10 + i10 > length) {
            this.f18555a = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f18555a;
        int i11 = this.f18556b;
        int i12 = i11 + i11;
        objArr2[i12] = c1786o;
        R0.a(obj, "metadata value");
        objArr2[i12 + 1] = obj;
        this.f18556b++;
    }

    public final int f(C1786o c1786o) {
        for (int i10 = 0; i10 < this.f18556b; i10++) {
            if (this.f18555a[i10 + i10].equals(c1786o)) {
                return i10;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata{");
        for (int i10 = 0; i10 < this.f18556b; i10++) {
            sb2.append(" '");
            sb2.append(b(i10));
            sb2.append("': ");
            sb2.append(c(i10));
        }
        sb2.append(" }");
        return sb2.toString();
    }
}
