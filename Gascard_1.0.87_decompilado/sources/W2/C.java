package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends AbstractC1868a {
    public static final Parcelable.Creator<C> CREATOR = new E(0);

    /* renamed from: H, reason: collision with root package name */
    public final LatLng f4820H;

    /* renamed from: L, reason: collision with root package name */
    public final LatLng f4821L;

    /* renamed from: M, reason: collision with root package name */
    public final LatLng f4822M;

    /* renamed from: Q, reason: collision with root package name */
    public final LatLng f4823Q;

    /* renamed from: X, reason: collision with root package name */
    public final LatLngBounds f4824X;

    public C(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f4820H = latLng;
        this.f4821L = latLng2;
        this.f4822M = latLng3;
        this.f4823Q = latLng4;
        this.f4824X = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c6 = (C) obj;
        if (this.f4820H.equals(c6.f4820H) && this.f4821L.equals(c6.f4821L) && this.f4822M.equals(c6.f4822M) && this.f4823Q.equals(c6.f4823Q) && this.f4824X.equals(c6.f4824X)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4820H, this.f4821L, this.f4822M, this.f4823Q, this.f4824X});
    }

    public final String toString() {
        io.sentry.util.q qVar = new io.sentry.util.q(this);
        qVar.n("nearLeft", this.f4820H);
        qVar.n("nearRight", this.f4821L);
        qVar.n("farLeft", this.f4822M);
        qVar.n("farRight", this.f4823Q);
        qVar.n("latLngBounds", this.f4824X);
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f4820H, i6);
        AbstractC0332r8.f(parcel, 3, this.f4821L, i6);
        AbstractC0332r8.f(parcel, 4, this.f4822M, i6);
        AbstractC0332r8.f(parcel, 5, this.f4823Q, i6);
        AbstractC0332r8.f(parcel, 6, this.f4824X, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
