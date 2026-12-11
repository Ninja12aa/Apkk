package e3;

import B.C0009c0;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class F extends G2.a {
    public static final Parcelable.Creator<F> CREATOR = new b3.j(10);

    /* renamed from: S, reason: collision with root package name */
    public final LatLng f8632S;

    /* renamed from: T, reason: collision with root package name */
    public final LatLng f8633T;

    /* renamed from: U, reason: collision with root package name */
    public final LatLng f8634U;

    /* renamed from: V, reason: collision with root package name */
    public final LatLng f8635V;

    /* renamed from: W, reason: collision with root package name */
    public final LatLngBounds f8636W;

    public F(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f8632S = latLng;
        this.f8633T = latLng2;
        this.f8634U = latLng3;
        this.f8635V = latLng4;
        this.f8636W = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f6 = (F) obj;
        return this.f8632S.equals(f6.f8632S) && this.f8633T.equals(f6.f8633T) && this.f8634U.equals(f6.f8634U) && this.f8635V.equals(f6.f8635V) && this.f8636W.equals(f6.f8636W);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8632S, this.f8633T, this.f8634U, this.f8635V, this.f8636W});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(this.f8632S, "nearLeft");
        c0009c0.l(this.f8633T, "nearRight");
        c0009c0.l(this.f8634U, "farLeft");
        c0009c0.l(this.f8635V, "farRight");
        c0009c0.l(this.f8636W, "latLngBounds");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8632S, i5);
        AbstractC0359z.g(parcel, 3, this.f8633T, i5);
        AbstractC0359z.g(parcel, 4, this.f8634U, i5);
        AbstractC0359z.g(parcel, 5, this.f8635V, i5);
        AbstractC0359z.g(parcel, 6, this.f8636W, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
