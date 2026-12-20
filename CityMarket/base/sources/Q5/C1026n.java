package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: renamed from: Q5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1026n extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1026n> CREATOR = new W();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1015c f6247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LatLng f6248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LatLngBounds f6251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6258l;

    public C1026n() {
        this.f6254h = true;
        this.f6255i = 0.0f;
        this.f6256j = 0.5f;
        this.f6257k = 0.5f;
        this.f6258l = false;
    }

    public C1026n(IBinder iBinder, LatLng latLng, float f10, float f11, LatLngBounds latLngBounds, float f12, float f13, boolean z10, float f14, float f15, float f16, boolean z11) {
        this.f6254h = true;
        this.f6255i = 0.0f;
        this.f6256j = 0.5f;
        this.f6257k = 0.5f;
        this.f6258l = false;
        this.f6247a = new C1015c(A5.b.a.M3(iBinder));
        this.f6248b = latLng;
        this.f6249c = f10;
        this.f6250d = f11;
        this.f6251e = latLngBounds;
        this.f6252f = f12;
        this.f6253g = f13;
        this.f6254h = z10;
        this.f6255i = f14;
        this.f6256j = f15;
        this.f6257k = f16;
        this.f6258l = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.e(parcel, 2, this.f6247a.f6227a.asBinder());
        p291s5.c.i(parcel, 3, this.f6248b, i10);
        float f10 = this.f6249c;
        p291s5.c.o(parcel, 4, 4);
        parcel.writeFloat(f10);
        float f11 = this.f6250d;
        p291s5.c.o(parcel, 5, 4);
        parcel.writeFloat(f11);
        p291s5.c.i(parcel, 6, this.f6251e, i10);
        float f12 = this.f6252f;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeFloat(f12);
        float f13 = this.f6253g;
        p291s5.c.o(parcel, 8, 4);
        parcel.writeFloat(f13);
        boolean z10 = this.f6254h;
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(z10 ? 1 : 0);
        float f14 = this.f6255i;
        p291s5.c.o(parcel, 10, 4);
        parcel.writeFloat(f14);
        float f15 = this.f6256j;
        p291s5.c.o(parcel, 11, 4);
        parcel.writeFloat(f15);
        float f16 = this.f6257k;
        p291s5.c.o(parcel, 12, 4);
        parcel.writeFloat(f16);
        boolean z11 = this.f6258l;
        p291s5.c.o(parcel, 13, 4);
        parcel.writeInt(z11 ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
