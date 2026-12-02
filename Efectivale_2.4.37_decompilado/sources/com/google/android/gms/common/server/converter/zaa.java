package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int f7532b;

    /* renamed from: e, reason: collision with root package name */
    private final StringToIntConverter f7533e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zaa(int i6, StringToIntConverter stringToIntConverter) {
        this.f7532b = i6;
        this.f7533e = stringToIntConverter;
    }

    public static zaa t0(FastJsonResponse.FieldConverter fieldConverter) {
        if (fieldConverter instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) fieldConverter);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.FieldConverter u0() {
        StringToIntConverter stringToIntConverter = this.f7533e;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7532b);
        u1.b.t(parcel, 2, this.f7533e, i6, false);
        u1.b.b(parcel, a7);
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f7532b = 1;
        this.f7533e = stringToIntConverter;
    }
}
