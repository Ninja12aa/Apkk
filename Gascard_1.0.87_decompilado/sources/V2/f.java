package V2;

import M2.o;
import M2.q;
import M2.r;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends H2.a {
    /* JADX WARN: Multi-variable type inference failed */
    public final a s() {
        a aVar;
        Parcel n6 = n(o(), 4);
        IBinder readStrongBinder = n6.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof a) {
                aVar = (a) queryLocalInterface;
            } else {
                aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 4);
            }
        }
        n6.recycle();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h t(F2.b bVar, GoogleMapOptions googleMapOptions) {
        h aVar;
        Parcel o6 = o();
        o.d(o6, bVar);
        o.c(o6, googleMapOptions);
        Parcel n6 = n(o6, 3);
        IBinder readStrongBinder = n6.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof h) {
                aVar = (h) queryLocalInterface;
            } else {
                aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 4);
            }
        }
        n6.recycle();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [M2.r] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final r u() {
        ?? aVar;
        Parcel n6 = n(o(), 5);
        IBinder readStrongBinder = n6.readStrongBinder();
        int i6 = q.f2111f;
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof r) {
                aVar = (r) queryLocalInterface;
            } else {
                aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 4);
            }
        }
        n6.recycle();
        return aVar;
    }
}
