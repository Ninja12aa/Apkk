package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.C1032u;
import Q5.C1033v;
import Q5.C1037z;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import p174kotlin.Unit;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class PolygonsController {
    private final float density;

    @NonNull
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private final Map<String, PolygonController> polygonIdToController = new HashMap();
    private final Map<String, String> googleMapsPolygonIdToDartPolygonId = new HashMap();

    public PolygonsController(@NonNull MapsCallbackApi mapsCallbackApi, float f10) {
        this.flutterApi = mapsCallbackApi;
        this.density = f10;
    }

    private void addPolygon(@NonNull PlatformPolygon platformPolygon) {
        PolygonBuilder polygonBuilder = new PolygonBuilder(this.density);
        addPolygon(Convert.interpretPolygonOptions(platformPolygon, polygonBuilder), polygonBuilder.build(), polygonBuilder.consumeTapEvents());
    }

    private void addPolygon(String str, C1033v c1033v, boolean z10) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            C3247p.i(c1033v, "PolygonOptions must not be null");
            C1032u c1032u = new C1032u(c0977c.f5484a.c0(c1033v));
            this.polygonIdToController.put(str, new PolygonController(c1032u, z10, this.density));
            try {
                this.googleMapsPolygonIdToDartPolygonId.put(c1032u.f6292a.e(), str);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    private void changePolygon(@NonNull PlatformPolygon platformPolygon) {
        PolygonController polygonController = this.polygonIdToController.get(platformPolygon.getPolygonId());
        if (polygonController != null) {
            Convert.interpretPolygonOptions(platformPolygon, polygonController);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onPolygonTap$0(Result result) {
        return Unit.f31176a;
    }

    public void addPolygons(@NonNull List<PlatformPolygon> list) {
        Iterator<PlatformPolygon> it = list.iterator();
        while (it.hasNext()) {
            addPolygon(it.next());
        }
    }

    public void changePolygons(@NonNull List<PlatformPolygon> list) {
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
        this.flutterApi.onPolygonTap(str2, new b(4));
        PolygonController polygonController = this.polygonIdToController.get(str2);
        if (polygonController != null) {
            return polygonController.consumeTapEvents();
        }
        return false;
    }

    public void removePolygons(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            PolygonController polygonControllerRemove = this.polygonIdToController.remove(it.next());
            if (polygonControllerRemove != null) {
                polygonControllerRemove.remove();
                this.googleMapsPolygonIdToDartPolygonId.remove(polygonControllerRemove.getGoogleMapsPolygonId());
            }
        }
    }

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
