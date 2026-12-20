package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<I> CREATOR = new S();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f6220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LatLng f6221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LatLng f6222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LatLng f6223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LatLngBounds f6224e;

    public I(@NonNull LatLng latLng, @NonNull LatLng latLng2, @NonNull LatLng latLng3, @NonNull LatLng latLng4, @NonNull LatLngBounds latLngBounds) {
        this.f6220a = latLng;
        this.f6221b = latLng2;
        this.f6222c = latLng3;
        this.f6223d = latLng4;
        this.f6224e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return this.f6220a.equals(i10.f6220a) && this.f6221b.equals(i10.f6221b) && this.f6222c.equals(i10.f6222c) && this.f6223d.equals(i10.f6223d) && this.f6224e.equals(i10.f6224e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6220a, this.f6221b, this.f6222c, this.f6223d, this.f6224e});
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f6220a, "nearLeft");
        aVarB.a(this.f6221b, "nearRight");
        aVarB.a(this.f6222c, "farLeft");
        aVarB.a(this.f6223d, "farRight");
        aVarB.a(this.f6224e, "latLngBounds");
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 2, this.f6220a, i10);
        p291s5.c.i(parcel, 3, this.f6221b, i10);
        p291s5.c.i(parcel, 4, this.f6222c, i10);
        p291s5.c.i(parcel, 5, this.f6223d, i10);
        p291s5.c.i(parcel, 6, this.f6224e, i10);
        p291s5.c.q(iP, parcel);
    }
}
