package e3;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final V2.f f8677a;

    public o(V2.f fVar) {
        F2.C.h(fVar);
        this.f8677a = fVar;
    }

    public final String a() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 2);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final LatLng b() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 4);
            LatLng latLng = (LatLng) V2.r.a(f6, LatLng.CREATOR);
            f6.recycle();
            return latLng;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final String c() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 8);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final String d() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 6);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean e() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 13);
            int i5 = V2.r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        try {
            V2.f fVar = this.f8677a;
            V2.f fVar2 = ((o) obj).f8677a;
            V2.d dVar = (V2.d) fVar;
            Parcel K5 = dVar.K();
            V2.r.d(K5, fVar2);
            Parcel f6 = dVar.f(K5, 16);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void f(C1308c c1308c) {
        V2.f fVar = this.f8677a;
        try {
            if (c1308c == null) {
                V2.d dVar = (V2.d) fVar;
                Parcel K5 = dVar.K();
                V2.r.d(K5, null);
                dVar.M(K5, 18);
                return;
            }
            O2.a aVar = c1308c.f8640a;
            V2.d dVar2 = (V2.d) fVar;
            Parcel K6 = dVar2.K();
            V2.r.d(K6, aVar);
            dVar2.M(K6, 18);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void g(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel K5 = dVar.K();
            V2.r.c(K5, latLng);
            dVar.M(K5, 3);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void h(String str) {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel K5 = dVar.K();
            K5.writeString(str);
            dVar.M(K5, 7);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel f6 = dVar.f(dVar.K(), 17);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void i(String str) {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel K5 = dVar.K();
            K5.writeString(str);
            dVar.M(K5, 5);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void j(float f6) {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            Parcel K5 = dVar.K();
            K5.writeFloat(f6);
            dVar.M(K5, 27);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void k() {
        try {
            V2.d dVar = (V2.d) this.f8677a;
            dVar.M(dVar.K(), 11);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
