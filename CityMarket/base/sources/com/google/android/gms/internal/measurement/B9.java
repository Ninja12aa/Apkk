package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B9 extends p291s5.a {
    public static final Parcelable.Creator<B9> CREATOR = new C9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1982z9 f17306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17307d;

    public B9(String str, String str2, C1982z9 c1982z9, boolean z10) {
        this.f17304a = str;
        this.f17305b = str2;
        this.f17306c = c1982z9;
        this.f17307d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B9)) {
            return false;
        }
        B9 b10 = (B9) obj;
        return X9.a(this.f17304a, b10.f17304a) && X9.a(this.f17305b, b10.f17305b) && X9.a(this.f17306c, b10.f17306c) && this.f17307d == b10.f17307d;
    }

    public final void t(StringBuilder sb2) {
        sb2.append("FlagOverride(");
        sb2.append(this.f17304a);
        sb2.append(", ");
        sb2.append(this.f17305b);
        sb2.append(", ");
        this.f17306c.t(sb2);
        sb2.append(", ");
        sb2.append(this.f17307d);
        sb2.append(')');
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        t(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f17304a);
        p291s5.c.j(parcel, 3, this.f17305b);
        p291s5.c.i(parcel, 4, this.f17306c, i10);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f17307d ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
