package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes.dex */
public class p extends G2.a {
    public static final Parcelable.Creator<p> CREATOR = new b3.j(18);

    /* renamed from: S, reason: collision with root package name */
    public LatLng f8678S;

    /* renamed from: T, reason: collision with root package name */
    public String f8679T;

    /* renamed from: U, reason: collision with root package name */
    public String f8680U;

    /* renamed from: V, reason: collision with root package name */
    public C1308c f8681V;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8684Y;

    /* renamed from: f0, reason: collision with root package name */
    public float f8691f0;

    /* renamed from: h0, reason: collision with root package name */
    public View f8693h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f8694i0;

    /* renamed from: j0, reason: collision with root package name */
    public String f8695j0;

    /* renamed from: W, reason: collision with root package name */
    public float f8682W = 0.5f;

    /* renamed from: X, reason: collision with root package name */
    public float f8683X = 1.0f;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8685Z = true;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f8686a0 = false;

    /* renamed from: b0, reason: collision with root package name */
    public float f8687b0 = 0.0f;

    /* renamed from: c0, reason: collision with root package name */
    public float f8688c0 = 0.5f;

    /* renamed from: d0, reason: collision with root package name */
    public float f8689d0 = 0.0f;

    /* renamed from: e0, reason: collision with root package name */
    public float f8690e0 = 1.0f;

    /* renamed from: g0, reason: collision with root package name */
    public int f8692g0 = 0;

    public void a(float f6) {
        this.f8690e0 = f6;
    }

    public void b(float f6, float f7) {
        this.f8682W = f6;
        this.f8683X = f7;
    }

    public void c(boolean z2) {
        this.f8684Y = z2;
    }

    public void f(boolean z2) {
        this.f8686a0 = z2;
    }

    public void i(C1308c c1308c) {
        this.f8681V = c1308c;
    }

    public void j(float f6, float f7) {
        this.f8688c0 = f6;
        this.f8689d0 = f7;
    }

    public void l(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f8678S = latLng;
    }

    public void o(float f6) {
        this.f8687b0 = f6;
    }

    public void p(String str) {
        this.f8680U = str;
    }

    public void q(String str) {
        this.f8679T = str;
    }

    public void r(boolean z2) {
        this.f8685Z = z2;
    }

    public void s(float f6) {
        this.f8691f0 = f6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8678S, i5);
        AbstractC0359z.h(parcel, 3, this.f8679T);
        AbstractC0359z.h(parcel, 4, this.f8680U);
        C1308c c1308c = this.f8681V;
        AbstractC0359z.e(parcel, 5, c1308c == null ? null : c1308c.f8640a.asBinder());
        float f6 = this.f8682W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(f6);
        float f7 = this.f8683X;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z2 = this.f8684Y;
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z6 = this.f8685Z;
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f8686a0;
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeInt(z7 ? 1 : 0);
        float f8 = this.f8687b0;
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeFloat(f8);
        float f9 = this.f8688c0;
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeFloat(f9);
        float f10 = this.f8689d0;
        AbstractC0359z.k(parcel, 13, 4);
        parcel.writeFloat(f10);
        float f11 = this.f8690e0;
        AbstractC0359z.k(parcel, 14, 4);
        parcel.writeFloat(f11);
        float f12 = this.f8691f0;
        AbstractC0359z.k(parcel, 15, 4);
        parcel.writeFloat(f12);
        int i6 = this.f8692g0;
        AbstractC0359z.k(parcel, 17, 4);
        parcel.writeInt(i6);
        AbstractC0359z.e(parcel, 18, new O2.b(this.f8693h0));
        int i7 = this.f8694i0;
        AbstractC0359z.k(parcel, 19, 4);
        parcel.writeInt(i7);
        AbstractC0359z.h(parcel, 20, this.f8695j0);
        AbstractC0359z.m(parcel, l6);
    }
}
