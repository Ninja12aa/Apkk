package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.measurement.b5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0788b5 extends G2.a implements Comparable {
    public static final Parcelable.Creator<C0788b5> CREATOR = new C0856i3(9);

    /* renamed from: S, reason: collision with root package name */
    public final int f7256S;

    /* renamed from: T, reason: collision with root package name */
    public final int f7257T;

    public C0788b5(int i5, int i6) {
        this.f7256S = i5;
        this.f7257T = i6;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0788b5 c0788b5 = (C0788b5) obj;
        int i5 = c0788b5.f7256S;
        int i6 = this.f7256S;
        if (i6 < i5) {
            return -1;
        }
        if (i6 > i5) {
            return 1;
        }
        int i7 = this.f7257T;
        int i8 = c0788b5.f7257T;
        if (i7 < i8) {
            return -1;
        }
        return i7 > i8 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0004, code lost:
    
        r0 = (r3 = (com.google.android.gms.internal.measurement.C0788b5) r3).f7256S;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.C0788b5
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.measurement.b5 r3 = (com.google.android.gms.internal.measurement.C0788b5) r3
            int r0 = r3.f7256S
            int r1 = r2.f7256S
            if (r1 >= r0) goto Ld
            goto L1c
        Ld:
            if (r1 <= r0) goto L10
            goto L1c
        L10:
            int r0 = r2.f7257T
            int r3 = r3.f7257T
            if (r0 >= r3) goto L17
            goto L1c
        L17:
            if (r0 <= r3) goto L1a
            goto L1c
        L1a:
            r3 = 1
            return r3
        L1c:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0788b5.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f7256S * 31) + this.f7257T;
    }

    public final String toString() {
        int i5 = this.f7256S;
        int length = String.valueOf(i5).length();
        int i6 = this.f7257T;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i6).length() + 1);
        sb.append("GenericDimension(");
        sb.append(i5);
        sb.append(", ");
        sb.append(i6);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f7256S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f7257T);
        AbstractC0359z.m(parcel, l6);
    }
}
