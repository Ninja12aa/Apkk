package d3;

import V2.r;
import V2.s;
import V2.t;
import V2.u;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;

/* loaded from: classes.dex */
public final class f extends R2.a {
    public final C1274a O() {
        C1274a c1274a;
        Parcel f6 = f(K(), 4);
        IBinder readStrongBinder = f6.readStrongBinder();
        if (readStrongBinder == null) {
            c1274a = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            c1274a = queryLocalInterface instanceof C1274a ? (C1274a) queryLocalInterface : new C1274a(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 3);
        }
        f6.recycle();
        return c1274a;
    }

    public final h P(O2.b bVar, GoogleMapOptions googleMapOptions) {
        h hVar;
        Parcel K5 = K();
        r.d(K5, bVar);
        r.c(K5, googleMapOptions);
        Parcel f6 = f(K5, 3);
        IBinder readStrongBinder = f6.readStrongBinder();
        if (readStrongBinder == null) {
            hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            hVar = queryLocalInterface instanceof h ? (h) queryLocalInterface : new h(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 3);
        }
        f6.recycle();
        return hVar;
    }

    public final u Q() {
        u sVar;
        Parcel f6 = f(K(), 5);
        IBinder readStrongBinder = f6.readStrongBinder();
        int i5 = t.f3531d;
        if (readStrongBinder == null) {
            sVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            sVar = queryLocalInterface instanceof u ? (u) queryLocalInterface : new s(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 3);
        }
        f6.recycle();
        return sVar;
    }
}
