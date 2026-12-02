package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {

    /* renamed from: b, reason: collision with root package name */
    private final int f7067b;

    /* renamed from: e, reason: collision with root package name */
    private final String f7068e;

    /* renamed from: f, reason: collision with root package name */
    private final PendingIntent f7069f;

    /* renamed from: g, reason: collision with root package name */
    private final ConnectionResult f7070g;

    /* renamed from: h, reason: collision with root package name */
    public static final Status f7059h = new Status(-1);

    /* renamed from: i, reason: collision with root package name */
    public static final Status f7060i = new Status(0);

    /* renamed from: j, reason: collision with root package name */
    public static final Status f7061j = new Status(14);

    /* renamed from: k, reason: collision with root package name */
    public static final Status f7062k = new Status(8);

    /* renamed from: l, reason: collision with root package name */
    public static final Status f7063l = new Status(15);

    /* renamed from: m, reason: collision with root package name */
    public static final Status f7064m = new Status(16);

    /* renamed from: o, reason: collision with root package name */
    public static final Status f7066o = new Status(17);

    /* renamed from: n, reason: collision with root package name */
    public static final Status f7065n = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i6, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f7067b = i6;
        this.f7068e = str;
        this.f7069f = pendingIntent;
        this.f7070g = connectionResult;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f7067b != status.f7067b || !d.a(this.f7068e, status.f7068e) || !d.a(this.f7069f, status.f7069f) || !d.a(this.f7070g, status.f7070g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return d.b(Integer.valueOf(this.f7067b), this.f7068e, this.f7069f, this.f7070g);
    }

    public ConnectionResult t0() {
        return this.f7070g;
    }

    public String toString() {
        d.a c7 = d.c(this);
        c7.a("statusCode", y0());
        c7.a("resolution", this.f7069f);
        return c7.toString();
    }

    public int u0() {
        return this.f7067b;
    }

    public String v0() {
        return this.f7068e;
    }

    public boolean w0() {
        if (this.f7069f != null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, u0());
        u1.b.v(parcel, 2, v0(), false);
        u1.b.t(parcel, 3, this.f7069f, i6, false);
        u1.b.t(parcel, 4, t0(), i6, false);
        u1.b.b(parcel, a7);
    }

    public boolean x0() {
        if (this.f7067b <= 0) {
            return true;
        }
        return false;
    }

    public final String y0() {
        String str = this.f7068e;
        if (str != null) {
            return str;
        }
        return q1.b.a(this.f7067b);
    }

    public Status(int i6) {
        this(i6, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i6, String str) {
        this(i6, str, (PendingIntent) null);
    }

    public Status(ConnectionResult connectionResult, String str, int i6) {
        this(i6, str, connectionResult.v0(), connectionResult);
    }

    public Status(int i6, String str, PendingIntent pendingIntent) {
        this(i6, str, pendingIntent, null);
    }

    @Override // com.google.android.gms.common.api.Result
    public Status d0() {
        return this;
    }
}
