package W2;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final M2.x f4848a;

    public j(M2.x xVar) {
        this.f4848a = xVar;
    }

    public final LatLngBounds a() {
        try {
            M2.v vVar = (M2.v) this.f4848a;
            Parcel n6 = vVar.n(vVar.o(), 10);
            LatLngBounds latLngBounds = (LatLngBounds) M2.o.a(n6, LatLngBounds.CREATOR);
            n6.recycle();
            return latLngBounds;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final String b() {
        try {
            M2.v vVar = (M2.v) this.f4848a;
            Parcel n6 = vVar.n(vVar.o(), 2);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final LatLng c() {
        try {
            M2.v vVar = (M2.v) this.f4848a;
            Parcel n6 = vVar.n(vVar.o(), 4);
            LatLng latLng = (LatLng) M2.o.a(n6, LatLng.CREATOR);
            n6.recycle();
            return latLng;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof j)) {
            return false;
        }
        try {
            M2.x xVar = this.f4848a;
            M2.x xVar2 = ((j) obj).f4848a;
            M2.v vVar = (M2.v) xVar;
            Parcel o6 = vVar.o();
            M2.o.d(o6, xVar2);
            Parcel n6 = vVar.n(o6, 19);
            if (n6.readInt() != 0) {
                z3 = true;
            }
            n6.recycle();
            return z3;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final int hashCode() {
        try {
            M2.v vVar = (M2.v) this.f4848a;
            Parcel n6 = vVar.n(vVar.o(), 20);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
