package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import java.util.Comparator;
import java.util.List;
import t1.d;
import t1.e;
import x1.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new b();

    /* renamed from: h, reason: collision with root package name */
    private static final Comparator f7509h = new Comparator() { // from class: x1.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            if (!feature.t0().equals(feature2.t0())) {
                return feature.t0().compareTo(feature2.t0());
            }
            return (feature.u0() > feature2.u0() ? 1 : (feature.u0() == feature2.u0() ? 0 : -1));
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private final List f7510b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7511e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7512f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7513g;

    public ApiFeatureRequest(List list, boolean z6, String str, String str2) {
        e.m(list);
        this.f7510b = list;
        this.f7511e = z6;
        this.f7512f = str;
        this.f7513g = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        if (this.f7511e != apiFeatureRequest.f7511e || !d.a(this.f7510b, apiFeatureRequest.f7510b) || !d.a(this.f7512f, apiFeatureRequest.f7512f) || !d.a(this.f7513g, apiFeatureRequest.f7513g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return d.b(Boolean.valueOf(this.f7511e), this.f7510b, this.f7512f, this.f7513g);
    }

    public List t0() {
        return this.f7510b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, t0(), false);
        u1.b.c(parcel, 2, this.f7511e);
        u1.b.v(parcel, 3, this.f7512f, false);
        u1.b.v(parcel, 4, this.f7513g, false);
        u1.b.b(parcel, a7);
    }
}
