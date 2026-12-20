package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class r extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<r> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f6262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1015c f6265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View f6277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f6279r;

    public r() {
        this.f6266e = 0.5f;
        this.f6267f = 1.0f;
        this.f6269h = true;
        this.f6270i = false;
        this.f6271j = 0.0f;
        this.f6272k = 0.5f;
        this.f6273l = 0.0f;
        this.f6274m = 1.0f;
        this.f6276o = 0;
    }

    public r(LatLng latLng, String str, String str2, IBinder iBinder, float f10, float f11, boolean z10, boolean z11, boolean z12, float f12, float f13, float f14, float f15, float f16, int i10, IBinder iBinder2, int i11, String str3) {
        this.f6266e = 0.5f;
        this.f6267f = 1.0f;
        this.f6269h = true;
        this.f6270i = false;
        this.f6271j = 0.0f;
        this.f6272k = 0.5f;
        this.f6273l = 0.0f;
        this.f6274m = 1.0f;
        this.f6276o = 0;
        this.f6262a = latLng;
        this.f6263b = str;
        this.f6264c = str2;
        if (iBinder == null) {
            this.f6265d = null;
        } else {
            this.f6265d = new C1015c(A5.b.a.M3(iBinder));
        }
        this.f6266e = f10;
        this.f6267f = f11;
        this.f6268g = z10;
        this.f6269h = z11;
        this.f6270i = z12;
        this.f6271j = f12;
        this.f6272k = f13;
        this.f6273l = f14;
        this.f6274m = f15;
        this.f6275n = f16;
        this.f6278q = i11;
        this.f6276o = i10;
        A5.b bVarM3 = A5.b.a.M3(iBinder2);
        this.f6277p = bVarM3 != null ? (View) A5.c.T3(bVarM3) : null;
        this.f6279r = str3;
    }

    @NonNull
    public void A(float f10, float f11) {
        this.f6272k = f10;
        this.f6273l = f11;
    }

    @NonNull
    public void B(@NonNull LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f6262a = latLng;
    }

    @NonNull
    public void C(float f10) {
        this.f6271j = f10;
    }

    @NonNull
    public void F(String str) {
        this.f6264c = str;
    }

    @NonNull
    public void G(String str) {
        this.f6263b = str;
    }

    @NonNull
    public void H(boolean z10) {
        this.f6269h = z10;
    }

    @NonNull
    public void I(float f10) {
        this.f6275n = f10;
    }

    @NonNull
    public void t(float f10) {
        this.f6274m = f10;
    }

    @NonNull
    public void v(float f10, float f11) {
        this.f6266e = f10;
        this.f6267f = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 2, this.f6262a, i10);
        p291s5.c.j(parcel, 3, this.f6263b);
        p291s5.c.j(parcel, 4, this.f6264c);
        C1015c c1015c = this.f6265d;
        p291s5.c.e(parcel, 5, c1015c == null ? null : c1015c.f6227a.asBinder());
        float f10 = this.f6266e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeFloat(f10);
        float f11 = this.f6267f;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeFloat(f11);
        boolean z10 = this.f6268g;
        p291s5.c.o(parcel, 8, 4);
        parcel.writeInt(z10 ? 1 : 0);
        boolean z11 = this.f6269h;
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        boolean z12 = this.f6270i;
        p291s5.c.o(parcel, 10, 4);
        parcel.writeInt(z12 ? 1 : 0);
        float f12 = this.f6271j;
        p291s5.c.o(parcel, 11, 4);
        parcel.writeFloat(f12);
        float f13 = this.f6272k;
        p291s5.c.o(parcel, 12, 4);
        parcel.writeFloat(f13);
        float f14 = this.f6273l;
        p291s5.c.o(parcel, 13, 4);
        parcel.writeFloat(f14);
        float f15 = this.f6274m;
        p291s5.c.o(parcel, 14, 4);
        parcel.writeFloat(f15);
        float f16 = this.f6275n;
        p291s5.c.o(parcel, 15, 4);
        parcel.writeFloat(f16);
        int i11 = this.f6276o;
        p291s5.c.o(parcel, 17, 4);
        parcel.writeInt(i11);
        p291s5.c.e(parcel, 18, A5.c.U3(this.f6277p));
        int i12 = this.f6278q;
        p291s5.c.o(parcel, 19, 4);
        parcel.writeInt(i12);
        p291s5.c.j(parcel, 20, this.f6279r);
        p291s5.c.q(iP, parcel);
    }

    @NonNull
    public void x(boolean z10) {
        this.f6268g = z10;
    }

    @NonNull
    public void y(boolean z10) {
        this.f6270i = z10;
    }

    @NonNull
    public void z(C1015c c1015c) {
        this.f6265d = c1015c;
    }
}
