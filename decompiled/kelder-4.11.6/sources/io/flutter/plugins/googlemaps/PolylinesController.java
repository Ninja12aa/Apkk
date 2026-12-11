package io.flutter.plugins.googlemaps;

import F2.C;
import F4.p;
import V2.r;
import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c3.o;
import e3.v;
import e3.w;
import e3.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class PolylinesController {
    private final AssetManager assetManager;
    private final float density;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private final Map<String, PolylineController> polylineIdToController = new HashMap();
    private final Map<String, String> googleMapsPolylineIdToDartPolylineId = new HashMap();

    public PolylinesController(MapsCallbackApi mapsCallbackApi, AssetManager assetManager, float f6) {
        this.assetManager = assetManager;
        this.flutterApi = mapsCallbackApi;
        this.density = f6;
    }

    private void addPolyline(PlatformPolyline platformPolyline) {
        PolylineBuilder polylineBuilder = new PolylineBuilder(this.density);
        addPolyline(Convert.interpretPolylineOptions(platformPolyline, polylineBuilder, this.assetManager, this.density), polylineBuilder.build(), polylineBuilder.consumeTapEvents());
    }

    private void changePolyline(PlatformPolyline platformPolyline) {
        PolylineController polylineController = this.polylineIdToController.get(platformPolyline.getPolylineId());
        if (polylineController != null) {
            Convert.interpretPolylineOptions(platformPolyline, polylineController, this.assetManager, this.density);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p lambda$onPolylineTap$0(F4.j jVar) {
        return p.f1660a;
    }

    public void addPolylines(List<PlatformPolyline> list) {
        Iterator<PlatformPolyline> it = list.iterator();
        while (it.hasNext()) {
            addPolyline(it.next());
        }
    }

    public void changePolylines(List<PlatformPolyline> list) {
        Iterator<PlatformPolyline> it = list.iterator();
        while (it.hasNext()) {
            changePolyline(it.next());
        }
    }

    public boolean onPolylineTap(String str) {
        String str2 = this.googleMapsPolylineIdToDartPolylineId.get(str);
        if (str2 == null) {
            return false;
        }
        this.flutterApi.onPolylineTap(str2, new a(15));
        PolylineController polylineController = this.polylineIdToController.get(str2);
        if (polylineController != null) {
            return polylineController.consumeTapEvents();
        }
        return false;
    }

    public void removePolylines(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            PolylineController remove = this.polylineIdToController.remove(it.next());
            if (remove != null) {
                remove.remove();
                this.googleMapsPolylineIdToDartPolylineId.remove(remove.getGoogleMapsPolylineId());
            }
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }

    private void addPolyline(String str, w wVar, boolean z2) {
        V2.l jVar;
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            C.i(wVar, "PolylineOptions must not be null");
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            r.c(K5, wVar);
            Parcel f6 = gVar.f(K5, 9);
            IBinder readStrongBinder = f6.readStrongBinder();
            int i5 = V2.k.f3528d;
            if (readStrongBinder == null) {
                jVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                if (queryLocalInterface instanceof V2.l) {
                    jVar = (V2.l) queryLocalInterface;
                } else {
                    jVar = new V2.j(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 3);
                }
            }
            f6.recycle();
            v vVar = new v(jVar);
            this.polylineIdToController.put(str, new PolylineController(vVar, z2, this.density));
            this.googleMapsPolylineIdToDartPolylineId.put(vVar.a(), str);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
