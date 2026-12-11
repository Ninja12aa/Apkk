package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class V4 extends G2.a {
    public static final Parcelable.Creator<V4> CREATOR = new C0856i3(3);

    /* renamed from: S, reason: collision with root package name */
    public final String f7155S;

    /* renamed from: T, reason: collision with root package name */
    public final byte[] f7156T;

    /* renamed from: U, reason: collision with root package name */
    public final String f7157U;

    /* renamed from: V, reason: collision with root package name */
    public final U4[] f7158V;

    /* renamed from: W, reason: collision with root package name */
    public final TreeMap f7159W = new TreeMap();

    /* renamed from: X, reason: collision with root package name */
    public final boolean f7160X;

    /* renamed from: Y, reason: collision with root package name */
    public final long f7161Y;

    public V4(String str, String str2, U4[] u4Arr, boolean z2, byte[] bArr, long j) {
        this.f7155S = str;
        this.f7157U = str2;
        this.f7158V = u4Arr;
        this.f7160X = z2;
        this.f7156T = bArr;
        this.f7161Y = j;
        for (U4 u42 : u4Arr) {
            this.f7159W.put(Integer.valueOf(u42.f7139S), u42);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V4)) {
            return false;
        }
        V4 v4 = (V4) obj;
        return AbstractC0823f0.b(this.f7155S, v4.f7155S) && AbstractC0823f0.b(this.f7157U, v4.f7157U) && this.f7159W.equals(v4.f7159W) && this.f7160X == v4.f7160X && Arrays.equals(this.f7156T, v4.f7156T) && this.f7161Y == v4.f7161Y;
    }

    public final int hashCode() {
        TreeMap treeMap = this.f7159W;
        Boolean valueOf = Boolean.valueOf(this.f7160X);
        Long valueOf2 = Long.valueOf(this.f7161Y);
        return Arrays.hashCode(new Object[]{this.f7155S, this.f7157U, treeMap, valueOf, this.f7156T, valueOf2});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.f7155S);
        sb.append("', '");
        sb.append(this.f7157U);
        sb.append("', (");
        Iterator it = this.f7159W.values().iterator();
        while (it.hasNext()) {
            sb.append((U4) it.next());
            sb.append(", ");
        }
        sb.append("), ");
        sb.append(this.f7160X);
        sb.append(", ");
        byte[] bArr = this.f7156T;
        sb.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb.append(", ");
        sb.append(this.f7161Y);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f7155S);
        AbstractC0359z.h(parcel, 3, this.f7157U);
        AbstractC0359z.i(parcel, 4, this.f7158V, i5);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f7160X ? 1 : 0);
        AbstractC0359z.b(parcel, 6, this.f7156T);
        AbstractC0359z.k(parcel, 7, 8);
        parcel.writeLong(this.f7161Y);
        AbstractC0359z.m(parcel, l6);
    }
}
