package c3;

import F2.C;
import U2.C0184d;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import d3.C1275b;
import e3.C1306a;
import e3.C1307b;
import e3.D;
import e3.x;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final d3.g f6535a;

    /* renamed from: b, reason: collision with root package name */
    public C0184d f6536b;

    /* renamed from: c, reason: collision with root package name */
    public C0184d f6537c;

    public o(d3.g gVar) {
        new HashMap();
        new HashMap();
        C.h(gVar);
        this.f6535a = gVar;
    }

    public final e3.o a(e3.p pVar) {
        if (pVar instanceof C1307b) {
            pVar.f8694i0 = 1;
        }
        try {
            C.i(pVar, "MarkerOptions must not be null.");
            d3.g gVar = this.f6535a;
            Parcel K5 = gVar.K();
            V2.r.c(K5, pVar);
            Parcel f6 = gVar.f(K5, 11);
            V2.f M5 = V2.e.M(f6.readStrongBinder());
            f6.recycle();
            if (M5 != null) {
                return pVar.f8694i0 == 1 ? new C1306a(M5) : new e3.o(M5);
            }
            return null;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final e3.C b(D d4) {
        V2.o mVar;
        try {
            C.i(d4, "TileOverlayOptions must not be null.");
            d3.g gVar = this.f6535a;
            Parcel K5 = gVar.K();
            V2.r.c(K5, d4);
            Parcel f6 = gVar.f(K5, 13);
            IBinder readStrongBinder = f6.readStrongBinder();
            int i5 = V2.n.f3529d;
            if (readStrongBinder == null) {
                mVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
                mVar = queryLocalInterface instanceof V2.o ? (V2.o) queryLocalInterface : new V2.m(readStrongBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate", 3);
            }
            f6.recycle();
            if (mVar != null) {
                return new e3.C(mVar);
            }
            return null;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final CameraPosition c() {
        try {
            d3.g gVar = this.f6535a;
            Parcel f6 = gVar.f(gVar.K(), 1);
            CameraPosition cameraPosition = (CameraPosition) V2.r.a(f6, CameraPosition.CREATOR);
            f6.recycle();
            return cameraPosition;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final C0184d d() {
        C1275b c1275b;
        try {
            d3.g gVar = this.f6535a;
            Parcel f6 = gVar.f(gVar.K(), 26);
            IBinder readStrongBinder = f6.readStrongBinder();
            if (readStrongBinder == null) {
                c1275b = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
                c1275b = queryLocalInterface instanceof C1275b ? (C1275b) queryLocalInterface : new C1275b(readStrongBinder, "com.google.android.gms.maps.internal.IProjectionDelegate", 3);
            }
            f6.recycle();
            return new C0184d(16, c1275b);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final C0184d e() {
        d3.c cVar;
        try {
            if (this.f6537c == null) {
                d3.g gVar = this.f6535a;
                Parcel f6 = gVar.f(gVar.K(), 25);
                IBinder readStrongBinder = f6.readStrongBinder();
                if (readStrongBinder == null) {
                    cVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    cVar = queryLocalInterface instanceof d3.c ? (d3.c) queryLocalInterface : new d3.c(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 3);
                }
                f6.recycle();
                this.f6537c = new C0184d(17, cVar);
            }
            return this.f6537c;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final void f(boolean z2) {
        try {
            d3.g gVar = this.f6535a;
            Parcel K5 = gVar.K();
            int i5 = V2.r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            gVar.M(K5, 18);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
