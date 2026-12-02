package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class StrokeStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new j();

    /* renamed from: b, reason: collision with root package name */
    private final float f7983b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7984e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7985f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f7986g;

    /* renamed from: h, reason: collision with root package name */
    private final StampStyle f7987h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private float f7988a;

        /* renamed from: b, reason: collision with root package name */
        private int f7989b;

        /* renamed from: c, reason: collision with root package name */
        private int f7990c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7991d;

        /* renamed from: e, reason: collision with root package name */
        private StampStyle f7992e;

        public a(StrokeStyle strokeStyle) {
            this.f7988a = strokeStyle.v0();
            Pair w02 = strokeStyle.w0();
            this.f7989b = ((Integer) w02.first).intValue();
            this.f7990c = ((Integer) w02.second).intValue();
            this.f7991d = strokeStyle.u0();
            this.f7992e = strokeStyle.t0();
        }

        public StrokeStyle a() {
            return new StrokeStyle(this.f7988a, this.f7989b, this.f7990c, this.f7991d, this.f7992e);
        }

        public final a b(boolean z6) {
            this.f7991d = z6;
            return this;
        }

        public final a c(float f6) {
            this.f7988a = f6;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StrokeStyle(float f6, int i6, int i7, boolean z6, StampStyle stampStyle) {
        this.f7983b = f6;
        this.f7984e = i6;
        this.f7985f = i7;
        this.f7986g = z6;
        this.f7987h = stampStyle;
    }

    public StampStyle t0() {
        return this.f7987h;
    }

    public boolean u0() {
        return this.f7986g;
    }

    public final float v0() {
        return this.f7983b;
    }

    public final Pair w0() {
        return new Pair(Integer.valueOf(this.f7984e), Integer.valueOf(this.f7985f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.j(parcel, 2, this.f7983b);
        u1.b.m(parcel, 3, this.f7984e);
        u1.b.m(parcel, 4, this.f7985f);
        u1.b.c(parcel, 5, u0());
        u1.b.t(parcel, 6, t0(), i6, false);
        u1.b.b(parcel, a7);
    }
}
