package W2;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final M2.c f4866a;

    public n(M2.c cVar) {
        v2.v.g(cVar);
        this.f4866a = cVar;
    }

    public final String a() {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel n6 = aVar.n(aVar.o(), 2);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final LatLng b() {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel n6 = aVar.n(aVar.o(), 4);
            LatLng latLng = (LatLng) M2.o.a(n6, LatLng.CREATOR);
            n6.recycle();
            return latLng;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final String c() {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel n6 = aVar.n(aVar.o(), 6);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean d() {
        boolean z3;
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel n6 = aVar.n(aVar.o(), 13);
            int i6 = M2.o.f2110a;
            if (n6.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            n6.recycle();
            return z3;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void e(C0643b c0643b) {
        M2.c cVar = this.f4866a;
        try {
            F2.a aVar = c0643b.f4829a;
            M2.a aVar2 = (M2.a) cVar;
            Parcel o6 = aVar2.o();
            M2.o.d(o6, aVar);
            aVar2.r(o6, 18);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof n)) {
            return false;
        }
        try {
            M2.c cVar = this.f4866a;
            M2.c cVar2 = ((n) obj).f4866a;
            M2.a aVar = (M2.a) cVar;
            Parcel o6 = aVar.o();
            M2.o.d(o6, cVar2);
            Parcel n6 = aVar.n(o6, 16);
            if (n6.readInt() != 0) {
                z3 = true;
            }
            n6.recycle();
            return z3;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void f(LatLng latLng) {
        if (latLng != null) {
            try {
                M2.a aVar = (M2.a) this.f4866a;
                Parcel o6 = aVar.o();
                M2.o.c(o6, latLng);
                aVar.r(o6, 3);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public final void g(String str) {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel o6 = aVar.o();
            o6.writeString(str);
            aVar.r(o6, 7);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void h(String str) {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel o6 = aVar.o();
            o6.writeString(str);
            aVar.r(o6, 5);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final int hashCode() {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel n6 = aVar.n(aVar.o(), 17);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void i(float f2) {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            Parcel o6 = aVar.o();
            o6.writeFloat(f2);
            aVar.r(o6, 27);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void j() {
        try {
            M2.a aVar = (M2.a) this.f4866a;
            aVar.r(aVar.o(), 11);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
