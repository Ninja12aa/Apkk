package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzlc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlc> CREATOR = new y9();

    /* renamed from: b, reason: collision with root package name */
    public final int f8904b;

    /* renamed from: e, reason: collision with root package name */
    public final String f8905e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8906f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f8907g;

    /* renamed from: h, reason: collision with root package name */
    public final String f8908h;

    /* renamed from: i, reason: collision with root package name */
    public final String f8909i;

    /* renamed from: j, reason: collision with root package name */
    public final Double f8910j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlc(int i6, String str, long j6, Long l6, Float f6, String str2, String str3, Double d6) {
        this.f8904b = i6;
        this.f8905e = str;
        this.f8906f = j6;
        this.f8907g = l6;
        if (i6 == 1) {
            this.f8910j = f6 != null ? Double.valueOf(f6.doubleValue()) : null;
        } else {
            this.f8910j = d6;
        }
        this.f8908h = str2;
        this.f8909i = str3;
    }

    public final Object t0() {
        Long l6 = this.f8907g;
        if (l6 != null) {
            return l6;
        }
        Double d6 = this.f8910j;
        if (d6 != null) {
            return d6;
        }
        String str = this.f8908h;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        y9.a(this, parcel, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlc(z9 z9Var) {
        this(z9Var.f8885c, z9Var.f8886d, z9Var.f8887e, z9Var.f8884b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlc(String str, long j6, Object obj, String str2) {
        t1.e.g(str);
        this.f8904b = 2;
        this.f8905e = str;
        this.f8906f = j6;
        this.f8909i = str2;
        if (obj == null) {
            this.f8907g = null;
            this.f8910j = null;
            this.f8908h = null;
            return;
        }
        if (obj instanceof Long) {
            this.f8907g = (Long) obj;
            this.f8910j = null;
            this.f8908h = null;
        } else if (obj instanceof String) {
            this.f8907g = null;
            this.f8910j = null;
            this.f8908h = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f8907g = null;
                this.f8910j = (Double) obj;
                this.f8908h = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
