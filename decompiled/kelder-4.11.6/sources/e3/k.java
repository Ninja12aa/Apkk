package e3;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final V2.A f8659a;

    public k(V2.A a3) {
        F2.C.h(a3);
        this.f8659a = a3;
    }

    public final LatLngBounds a() {
        try {
            V2.y yVar = (V2.y) this.f8659a;
            Parcel f6 = yVar.f(yVar.K(), 10);
            LatLngBounds latLngBounds = (LatLngBounds) V2.r.a(f6, LatLngBounds.CREATOR);
            f6.recycle();
            return latLngBounds;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final String b() {
        try {
            V2.y yVar = (V2.y) this.f8659a;
            Parcel f6 = yVar.f(yVar.K(), 2);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final LatLng c() {
        try {
            V2.y yVar = (V2.y) this.f8659a;
            Parcel f6 = yVar.f(yVar.K(), 4);
            LatLng latLng = (LatLng) V2.r.a(f6, LatLng.CREATOR);
            f6.recycle();
            return latLng;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        try {
            V2.A a3 = this.f8659a;
            V2.A a6 = ((k) obj).f8659a;
            V2.y yVar = (V2.y) a3;
            Parcel K5 = yVar.K();
            V2.r.d(K5, a6);
            Parcel f6 = yVar.f(K5, 19);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.y yVar = (V2.y) this.f8659a;
            Parcel f6 = yVar.f(yVar.K(), 20);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
