package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.StrokeStyle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class PolylineOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new h();

    /* renamed from: b, reason: collision with root package name */
    private final List f7954b;

    /* renamed from: e, reason: collision with root package name */
    private float f7955e;

    /* renamed from: f, reason: collision with root package name */
    private int f7956f;

    /* renamed from: g, reason: collision with root package name */
    private float f7957g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7958h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7959i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7960j;

    /* renamed from: k, reason: collision with root package name */
    private Cap f7961k;

    /* renamed from: l, reason: collision with root package name */
    private Cap f7962l;

    /* renamed from: m, reason: collision with root package name */
    private int f7963m;

    /* renamed from: n, reason: collision with root package name */
    private List f7964n;

    /* renamed from: o, reason: collision with root package name */
    private List f7965o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PolylineOptions(List list, float f6, int i6, float f7, boolean z6, boolean z7, boolean z8, Cap cap, Cap cap2, int i7, List list2, List list3) {
        this.f7955e = 10.0f;
        this.f7956f = -16777216;
        this.f7957g = 0.0f;
        this.f7958h = true;
        this.f7959i = false;
        this.f7960j = false;
        this.f7961k = new ButtCap();
        this.f7962l = new ButtCap();
        this.f7963m = 0;
        this.f7964n = null;
        this.f7965o = new ArrayList();
        this.f7954b = list;
        this.f7955e = f6;
        this.f7956f = i6;
        this.f7957g = f7;
        this.f7958h = z6;
        this.f7959i = z7;
        this.f7960j = z8;
        if (cap != null) {
            this.f7961k = cap;
        }
        if (cap2 != null) {
            this.f7962l = cap2;
        }
        this.f7963m = i7;
        this.f7964n = list2;
        if (list3 != null) {
            this.f7965o = list3;
        }
    }

    public float A0() {
        return this.f7957g;
    }

    public boolean B0() {
        return this.f7960j;
    }

    public boolean C0() {
        return this.f7959i;
    }

    public boolean D0() {
        return this.f7958h;
    }

    public int t0() {
        return this.f7956f;
    }

    public Cap u0() {
        return this.f7962l.t0();
    }

    public int v0() {
        return this.f7963m;
    }

    public List w0() {
        return this.f7964n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 2, x0(), false);
        u1.b.j(parcel, 3, z0());
        u1.b.m(parcel, 4, t0());
        u1.b.j(parcel, 5, A0());
        u1.b.c(parcel, 6, D0());
        u1.b.c(parcel, 7, C0());
        u1.b.c(parcel, 8, B0());
        u1.b.t(parcel, 9, y0(), i6, false);
        u1.b.t(parcel, 10, u0(), i6, false);
        u1.b.m(parcel, 11, v0());
        u1.b.z(parcel, 12, w0(), false);
        ArrayList arrayList = new ArrayList(this.f7965o.size());
        for (StyleSpan styleSpan : this.f7965o) {
            StrokeStyle.a aVar = new StrokeStyle.a(styleSpan.u0());
            aVar.c(this.f7955e);
            aVar.b(this.f7958h);
            arrayList.add(new StyleSpan(aVar.a(), styleSpan.t0()));
        }
        u1.b.z(parcel, 13, arrayList, false);
        u1.b.b(parcel, a7);
    }

    public List x0() {
        return this.f7954b;
    }

    public Cap y0() {
        return this.f7961k.t0();
    }

    public float z0() {
        return this.f7955e;
    }
}
