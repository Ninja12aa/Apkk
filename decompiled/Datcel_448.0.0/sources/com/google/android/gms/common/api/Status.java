package com.google.android.gms.common.api;

import X4.I;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import u3.C1283b;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class Status extends AbstractC1390a implements s, ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    public final int f9979a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9980b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f9981c;

    /* renamed from: d, reason: collision with root package name */
    public final C1283b f9982d;

    /* renamed from: e, reason: collision with root package name */
    public static final Status f9974e = new Status(0, null, null, null);

    /* renamed from: f, reason: collision with root package name */
    public static final Status f9975f = new Status(14, null, null, null);

    /* renamed from: t, reason: collision with root package name */
    public static final Status f9976t = new Status(8, null, null, null);

    /* renamed from: u, reason: collision with root package name */
    public static final Status f9977u = new Status(15, null, null, null);

    /* renamed from: v, reason: collision with root package name */
    public static final Status f9978v = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new I(19);

    public Status(int i9, String str, PendingIntent pendingIntent, C1283b c1283b) {
        this.f9979a = i9;
        this.f9980b = str;
        this.f9981c = pendingIntent;
        this.f9982d = c1283b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f9979a == status.f9979a && D.j(this.f9980b, status.f9980b) && D.j(this.f9981c, status.f9981c) && D.j(this.f9982d, status.f9982d);
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this;
    }

    public final boolean h() {
        return this.f9979a <= 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9979a), this.f9980b, this.f9981c, this.f9982d});
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        String str = this.f9980b;
        if (str == null) {
            str = B2.x.o(this.f9979a);
        }
        mVar.s(str, "statusCode");
        mVar.s(this.f9981c, "resolution");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f9979a);
        p8.a.L(parcel, 2, this.f9980b, false);
        p8.a.K(parcel, 3, this.f9981c, i9, false);
        p8.a.K(parcel, 4, this.f9982d, i9, false);
        p8.a.S(R8, parcel);
    }
}
