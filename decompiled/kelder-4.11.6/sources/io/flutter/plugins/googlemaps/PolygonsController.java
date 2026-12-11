package io.flutter.plugins.googlemaps;

import F2.C;
import F4.p;
import V2.r;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c3.o;
import e3.t;
import e3.u;
import e3.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class PolygonsController {
    private final float density;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private final Map<String, PolygonController> polygonIdToController = new HashMap();
    private final Map<String, String> googleMapsPolygonIdToDartPolygonId = new HashMap();

    public PolygonsController(MapsCallbackApi mapsCallbackApi, float f6) {
        this.flutterApi = mapsCallbackApi;
        this.density = f6;
    }

    private void addPolygon(PlatformPolygon platformPolygon) {
        PolygonBuilder polygonBuilder = new PolygonBuilder(this.density);
        addPolygon(Convert.interpretPolygonOptions(platformPolygon, polygonBuilder), polygonBuilder.build(), polygonBuilder.consumeTapEvents());
    }

    private void changePolygon(PlatformPolygon platformPolygon) {
        PolygonController polygonController = this.polygonIdToController.get(platformPolygon.getPolygonId());
        if (polygonController != null) {
            Convert.interpretPolygonOptions(platformPolygon, polygonController);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p lambda$onPolygonTap$0(F4.j jVar) {
        return p.f1660a;
    }

    public void addPolygons(List<PlatformPolygon> list) {
        Iterator<PlatformPolygon> it = list.iterator();
        while (it.hasNext()) {
            addPolygon(it.next());
        }
    }

    public void changePolygons(List<PlatformPolygon> list) {
        Iterator<PlatformPolygon> it = list.iterator();
        while (it.hasNext()) {
            changePolygon(it.next());
        }
    }

    public boolean onPolygonTap(String str) {
        String str2 = this.googleMapsPolygonIdToDartPolygonId.get(str);
        if (str2 == null) {
            return false;
        }
        this.flutterApi.onPolygonTap(str2, new a(14));
        PolygonController polygonController = this.polygonIdToController.get(str2);
        if (polygonController != null) {
            return polygonController.consumeTapEvents();
        }
        return false;
    }

    public void removePolygons(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            PolygonController remove = this.polygonIdToController.remove(it.next());
            if (remove != null) {
                remove.remove();
                this.googleMapsPolygonIdToDartPolygonId.remove(remove.getGoogleMapsPolygonId());
            }
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }

    private void addPolygon(String str, u uVar, boolean z2) {
        V2.i gVar;
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            C.i(uVar, "PolygonOptions must not be null");
            d3.g gVar2 = oVar.f6535a;
            Parcel K5 = gVar2.K();
            r.c(K5, uVar);
            Parcel f6 = gVar2.f(K5, 10);
            IBinder readStrongBinder = f6.readStrongBinder();
            int i5 = V2.h.f3527d;
            if (readStrongBinder == null) {
                gVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                if (queryLocalInterface instanceof V2.i) {
                    gVar = (V2.i) queryLocalInterface;
                } else {
                    gVar = new V2.g(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 3);
                }
            }
            f6.recycle();
            t tVar = new t(gVar);
            this.polygonIdToController.put(str, new PolygonController(tVar, z2, this.density));
            this.googleMapsPolygonIdToDartPolygonId.put(tVar.a(), str);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
