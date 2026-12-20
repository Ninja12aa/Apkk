package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F9 extends p291s5.a implements Comparable<F9> {
    public static final Parcelable.Creator<F9> CREATOR = new G9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17409b;

    public F9(int i10, int i11) {
        this.f17408a = i10;
        this.f17409b = i11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(F9 f10) {
        F9 f11 = f10;
        int i10 = f11.f17408a;
        int i11 = this.f17408a;
        if (i11 < i10) {
            return -1;
        }
        if (i11 <= i10) {
            int i12 = this.f17409b;
            int i13 = f11.f17409b;
            if (i12 < i13) {
                return -1;
            }
            if (i12 <= i13) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0005, code lost:
    
        r0 = (r4 = (com.google.android.gms.internal.measurement.F9) r4).f17408a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.F9
            r1 = 0
            if (r0 == 0) goto L1d
            com.google.android.gms.internal.measurement.F9 r4 = (com.google.android.gms.internal.measurement.F9) r4
            int r0 = r4.f17408a
            int r2 = r3.f17408a
            if (r2 >= r0) goto Le
            goto L1a
        Le:
            if (r2 <= r0) goto L11
            goto L1a
        L11:
            int r0 = r3.f17409b
            int r4 = r4.f17409b
            if (r0 >= r4) goto L18
            goto L1a
        L18:
            if (r0 <= r4) goto L1b
        L1a:
            return r1
        L1b:
            r4 = 1
            return r4
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F9.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f17408a * 31) + this.f17409b;
    }

    public final String toString() {
        int i10 = this.f17408a;
        int length = String.valueOf(i10).length();
        int i11 = this.f17409b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i11).length() + 1);
        sb2.append("GenericDimension(");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f17408a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f17409b);
        p291s5.c.q(iP, parcel);
    }
}
