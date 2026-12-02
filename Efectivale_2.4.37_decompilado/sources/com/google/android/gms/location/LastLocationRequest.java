package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.a0;
import com.google.android.gms.internal.location.zzd;
import m2.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new h();

    /* renamed from: b, reason: collision with root package name */
    private final long f7735b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7736e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7737f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7738g;

    /* renamed from: h, reason: collision with root package name */
    private final zzd f7739h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f7740a = Long.MAX_VALUE;

        /* renamed from: b, reason: collision with root package name */
        private int f7741b = 0;

        /* renamed from: c, reason: collision with root package name */
        private boolean f7742c = false;

        /* renamed from: d, reason: collision with root package name */
        private String f7743d = null;

        /* renamed from: e, reason: collision with root package name */
        private zzd f7744e = null;

        public LastLocationRequest a() {
            return new LastLocationRequest(this.f7740a, this.f7741b, this.f7742c, this.f7743d, this.f7744e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LastLocationRequest(long j6, int i6, boolean z6, String str, zzd zzdVar) {
        this.f7735b = j6;
        this.f7736e = i6;
        this.f7737f = z6;
        this.f7738g = str;
        this.f7739h = zzdVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        if (this.f7735b != lastLocationRequest.f7735b || this.f7736e != lastLocationRequest.f7736e || this.f7737f != lastLocationRequest.f7737f || !t1.d.a(this.f7738g, lastLocationRequest.f7738g) || !t1.d.a(this.f7739h, lastLocationRequest.f7739h)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return t1.d.b(Long.valueOf(this.f7735b), Integer.valueOf(this.f7736e), Boolean.valueOf(this.f7737f));
    }

    public int t0() {
        return this.f7736e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        if (this.f7735b != Long.MAX_VALUE) {
            sb.append("maxAge=");
            a0.b(this.f7735b, sb);
        }
        if (this.f7736e != 0) {
            sb.append(", ");
            sb.append(p.b(this.f7736e));
        }
        if (this.f7737f) {
            sb.append(", bypass");
        }
        if (this.f7738g != null) {
            sb.append(", moduleId=");
            sb.append(this.f7738g);
        }
        if (this.f7739h != null) {
            sb.append(", impersonation=");
            sb.append(this.f7739h);
        }
        sb.append(']');
        return sb.toString();
    }

    public long u0() {
        return this.f7735b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.q(parcel, 1, u0());
        u1.b.m(parcel, 2, t0());
        u1.b.c(parcel, 3, this.f7737f);
        u1.b.v(parcel, 4, this.f7738g, false);
        u1.b.t(parcel, 5, this.f7739h, i6, false);
        u1.b.b(parcel, a7);
    }
}
