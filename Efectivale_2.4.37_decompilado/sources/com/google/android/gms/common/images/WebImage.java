package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;
import t1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new c();

    /* renamed from: b, reason: collision with root package name */
    final int f7359b;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f7360e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7361f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7362g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebImage(int i6, Uri uri, int i7, int i8) {
        this.f7359b = i6;
        this.f7360e = uri;
        this.f7361f = i7;
        this.f7362g = i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (d.a(this.f7360e, webImage.f7360e) && this.f7361f == webImage.f7361f && this.f7362g == webImage.f7362g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return d.b(this.f7360e, Integer.valueOf(this.f7361f), Integer.valueOf(this.f7362g));
    }

    public int t0() {
        return this.f7362g;
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f7361f), Integer.valueOf(this.f7362g), this.f7360e.toString());
    }

    public Uri u0() {
        return this.f7360e;
    }

    public int v0() {
        return this.f7361f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7359b);
        u1.b.t(parcel, 2, u0(), i6, false);
        u1.b.m(parcel, 3, v0());
        u1.b.m(parcel, 4, t0());
        u1.b.b(parcel, a7);
    }
}
