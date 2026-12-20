package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;

/* JADX INFO: renamed from: Q5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1020h extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1020h> CREATOR = new U();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f6233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f6234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f6241i;

    public C1020h() {
        this.f6233a = null;
        this.f6234b = 0.0d;
        this.f6235c = 10.0f;
        this.f6236d = -16777216;
        this.f6237e = 0;
        this.f6238f = 0.0f;
        this.f6239g = true;
        this.f6240h = false;
        this.f6241i = null;
    }

    public C1020h(LatLng latLng, double d10, float f10, int i10, int i11, float f11, boolean z10, boolean z11, List list) {
        this.f6233a = latLng;
        this.f6234b = d10;
        this.f6235c = f10;
        this.f6236d = i10;
        this.f6237e = i11;
        this.f6238f = f11;
        this.f6239g = z10;
        this.f6240h = z11;
        this.f6241i = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 2, this.f6233a, i10);
        double d10 = this.f6234b;
        p291s5.c.o(parcel, 3, 8);
        parcel.writeDouble(d10);
        float f10 = this.f6235c;
        p291s5.c.o(parcel, 4, 4);
        parcel.writeFloat(f10);
        int i11 = this.f6236d;
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(i11);
        int i12 = this.f6237e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(i12);
        float f11 = this.f6238f;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeFloat(f11);
        boolean z10 = this.f6239g;
        p291s5.c.o(parcel, 8, 4);
        parcel.writeInt(z10 ? 1 : 0);
        boolean z11 = this.f6240h;
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        p291s5.c.n(parcel, 10, this.f6241i);
        p291s5.c.q(iP, parcel);
    }
}
