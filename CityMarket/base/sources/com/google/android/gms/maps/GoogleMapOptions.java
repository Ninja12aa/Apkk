package com.google.android.gms.maps;

import B8.h;
import O5.m;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.medallia.digital.mobilesdk.C2606t1;
import p275r5.C3246o;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends p291s5.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new m();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Integer f19417u = Integer.valueOf(Color.argb(C2606t1.f25309c, 236, 233, 225));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f19418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f19419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CameraPosition f19421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f19422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f19423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f19424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f19425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f19426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f19427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f19428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f19429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f19430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Float f19431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Float f19432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LatLngBounds f19433p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Boolean f19434q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f19435r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f19436s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f19437t;

    public GoogleMapOptions() {
        this.f19420c = -1;
        this.f19431n = null;
        this.f19432o = null;
        this.f19433p = null;
        this.f19435r = null;
        this.f19436s = null;
    }

    public GoogleMapOptions(byte b10, byte b11, int i10, CameraPosition cameraPosition, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18, byte b19, byte b20, Float f10, Float f11, LatLngBounds latLngBounds, byte b21, Integer num, String str, int i11) {
        this.f19420c = -1;
        this.f19431n = null;
        this.f19432o = null;
        this.f19433p = null;
        this.f19435r = null;
        this.f19436s = null;
        this.f19418a = h.E(b10);
        this.f19419b = h.E(b11);
        this.f19420c = i10;
        this.f19421d = cameraPosition;
        this.f19422e = h.E(b12);
        this.f19423f = h.E(b13);
        this.f19424g = h.E(b14);
        this.f19425h = h.E(b15);
        this.f19426i = h.E(b16);
        this.f19427j = h.E(b17);
        this.f19428k = h.E(b18);
        this.f19429l = h.E(b19);
        this.f19430m = h.E(b20);
        this.f19431n = f10;
        this.f19432o = f11;
        this.f19433p = latLngBounds;
        this.f19434q = h.E(b21);
        this.f19435r = num;
        this.f19436s = str;
        this.f19437t = i11;
    }

    public static GoogleMapOptions t(Context context, AttributeSet attributeSet) {
        String string;
        LatLngBounds latLngBounds = null;
        if (context == null || attributeSet == null) {
            return null;
        }
        Resources resources = context.getResources();
        int[] iArr = O5.h.f5490a;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(16)) {
            googleMapOptions.f19420c = typedArrayObtainAttributes.getInt(16, -1);
        }
        if (typedArrayObtainAttributes.hasValue(26)) {
            googleMapOptions.f19418a = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(26, false));
        }
        if (typedArrayObtainAttributes.hasValue(25)) {
            googleMapOptions.f19419b = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(25, false));
        }
        if (typedArrayObtainAttributes.hasValue(17)) {
            googleMapOptions.f19423f = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(17, true));
        }
        if (typedArrayObtainAttributes.hasValue(19)) {
            googleMapOptions.f19427j = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(19, true));
        }
        if (typedArrayObtainAttributes.hasValue(21)) {
            googleMapOptions.f19434q = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(21, true));
        }
        if (typedArrayObtainAttributes.hasValue(20)) {
            googleMapOptions.f19424g = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(20, true));
        }
        if (typedArrayObtainAttributes.hasValue(22)) {
            googleMapOptions.f19426i = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(22, true));
        }
        if (typedArrayObtainAttributes.hasValue(24)) {
            googleMapOptions.f19425h = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(24, true));
        }
        if (typedArrayObtainAttributes.hasValue(23)) {
            googleMapOptions.f19422e = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(23, true));
        }
        if (typedArrayObtainAttributes.hasValue(13)) {
            googleMapOptions.f19428k = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(13, false));
        }
        if (typedArrayObtainAttributes.hasValue(18)) {
            googleMapOptions.f19429l = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(18, true));
        }
        if (typedArrayObtainAttributes.hasValue(0)) {
            googleMapOptions.f19430m = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(0, false));
        }
        if (typedArrayObtainAttributes.hasValue(4)) {
            googleMapOptions.f19431n = Float.valueOf(typedArrayObtainAttributes.getFloat(4, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(4)) {
            googleMapOptions.f19432o = Float.valueOf(typedArrayObtainAttributes.getFloat(3, Float.POSITIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(1)) {
            googleMapOptions.f19435r = Integer.valueOf(typedArrayObtainAttributes.getColor(1, f19417u.intValue()));
        }
        if (typedArrayObtainAttributes.hasValue(15) && (string = typedArrayObtainAttributes.getString(15)) != null && !string.isEmpty()) {
            googleMapOptions.f19436s = string;
        }
        if (typedArrayObtainAttributes.hasValue(14)) {
            googleMapOptions.f19437t = typedArrayObtainAttributes.getInt(14, 0);
        }
        TypedArray typedArrayObtainAttributes2 = context.getResources().obtainAttributes(attributeSet, iArr);
        Float fValueOf = typedArrayObtainAttributes2.hasValue(11) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(11, 0.0f)) : null;
        Float fValueOf2 = typedArrayObtainAttributes2.hasValue(12) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(12, 0.0f)) : null;
        Float fValueOf3 = typedArrayObtainAttributes2.hasValue(9) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(9, 0.0f)) : null;
        Float fValueOf4 = typedArrayObtainAttributes2.hasValue(10) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(10, 0.0f)) : null;
        typedArrayObtainAttributes2.recycle();
        if (fValueOf != null && fValueOf2 != null && fValueOf3 != null && fValueOf4 != null) {
            latLngBounds = new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
        }
        googleMapOptions.f19433p = latLngBounds;
        TypedArray typedArrayObtainAttributes3 = context.getResources().obtainAttributes(attributeSet, iArr);
        LatLng latLng = new LatLng(typedArrayObtainAttributes3.hasValue(5) ? typedArrayObtainAttributes3.getFloat(5, 0.0f) : 0.0f, typedArrayObtainAttributes3.hasValue(6) ? typedArrayObtainAttributes3.getFloat(6, 0.0f) : 0.0f);
        Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
        CameraPosition.a aVar = new CameraPosition.a();
        aVar.f19444a = latLng;
        if (typedArrayObtainAttributes3.hasValue(8)) {
            aVar.f19445b = typedArrayObtainAttributes3.getFloat(8, 0.0f);
        }
        if (typedArrayObtainAttributes3.hasValue(2)) {
            aVar.f19447d = typedArrayObtainAttributes3.getFloat(2, 0.0f);
        }
        if (typedArrayObtainAttributes3.hasValue(7)) {
            aVar.f19446c = typedArrayObtainAttributes3.getFloat(7, 0.0f);
        }
        typedArrayObtainAttributes3.recycle();
        googleMapOptions.f19421d = new CameraPosition(aVar.f19444a, aVar.f19445b, aVar.f19446c, aVar.f19447d);
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(Integer.valueOf(this.f19420c), "MapType");
        aVarB.a(this.f19428k, "LiteMode");
        aVarB.a(this.f19421d, "Camera");
        aVarB.a(this.f19423f, "CompassEnabled");
        aVarB.a(this.f19422e, "ZoomControlsEnabled");
        aVarB.a(this.f19424g, "ScrollGesturesEnabled");
        aVarB.a(this.f19425h, "ZoomGesturesEnabled");
        aVarB.a(this.f19426i, "TiltGesturesEnabled");
        aVarB.a(this.f19427j, "RotateGesturesEnabled");
        aVarB.a(this.f19434q, "ScrollGesturesEnabledDuringRotateOrZoom");
        aVarB.a(this.f19429l, "MapToolbarEnabled");
        aVarB.a(this.f19430m, "AmbientEnabled");
        aVarB.a(this.f19431n, "MinZoomPreference");
        aVarB.a(this.f19432o, "MaxZoomPreference");
        aVarB.a(this.f19435r, "BackgroundColor");
        aVarB.a(this.f19433p, "LatLngBoundsForCameraTarget");
        aVarB.a(this.f19418a, "ZOrderOnTop");
        aVarB.a(this.f19419b, "UseViewLifecycleInFragment");
        aVarB.a(Integer.valueOf(this.f19437t), "mapColorScheme");
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        byte bV = h.v(this.f19418a);
        c.o(parcel, 2, 4);
        parcel.writeInt(bV);
        byte bV2 = h.v(this.f19419b);
        c.o(parcel, 3, 4);
        parcel.writeInt(bV2);
        int i11 = this.f19420c;
        c.o(parcel, 4, 4);
        parcel.writeInt(i11);
        c.i(parcel, 5, this.f19421d, i10);
        byte bV3 = h.v(this.f19422e);
        c.o(parcel, 6, 4);
        parcel.writeInt(bV3);
        byte bV4 = h.v(this.f19423f);
        c.o(parcel, 7, 4);
        parcel.writeInt(bV4);
        byte bV5 = h.v(this.f19424g);
        c.o(parcel, 8, 4);
        parcel.writeInt(bV5);
        byte bV6 = h.v(this.f19425h);
        c.o(parcel, 9, 4);
        parcel.writeInt(bV6);
        byte bV7 = h.v(this.f19426i);
        c.o(parcel, 10, 4);
        parcel.writeInt(bV7);
        byte bV8 = h.v(this.f19427j);
        c.o(parcel, 11, 4);
        parcel.writeInt(bV8);
        byte bV9 = h.v(this.f19428k);
        c.o(parcel, 12, 4);
        parcel.writeInt(bV9);
        byte bV10 = h.v(this.f19429l);
        c.o(parcel, 14, 4);
        parcel.writeInt(bV10);
        byte bV11 = h.v(this.f19430m);
        c.o(parcel, 15, 4);
        parcel.writeInt(bV11);
        c.d(parcel, 16, this.f19431n);
        c.d(parcel, 17, this.f19432o);
        c.i(parcel, 18, this.f19433p, i10);
        byte bV12 = h.v(this.f19434q);
        c.o(parcel, 19, 4);
        parcel.writeInt(bV12);
        Integer num = this.f19435r;
        if (num != null) {
            c.o(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        c.j(parcel, 21, this.f19436s);
        int i12 = this.f19437t;
        c.o(parcel, 23, 4);
        parcel.writeInt(i12);
        c.q(iP, parcel);
    }
}
