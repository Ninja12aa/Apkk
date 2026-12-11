package io.flutter.plugins.googlemaps;

import F2.C;
import F4.p;
import V2.r;
import V2.v;
import V2.w;
import V2.x;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c3.o;
import e3.C1311f;
import e3.C1312g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class CirclesController {
    private final float density;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    final Map<String, CircleController> circleIdToController = new HashMap();
    private final Map<String, String> googleMapsCircleIdToDartCircleId = new HashMap();

    public CirclesController(MapsCallbackApi mapsCallbackApi, float f6) {
        this.flutterApi = mapsCallbackApi;
        this.density = f6;
    }

    private void changeCircle(PlatformCircle platformCircle) {
        CircleController circleController = this.circleIdToController.get(platformCircle.getCircleId());
        if (circleController != null) {
            Convert.interpretCircleOptions(platformCircle, circleController);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p lambda$onCircleTap$0(F4.j jVar) {
        return p.f1660a;
    }

    public void addCircle(PlatformCircle platformCircle) {
        CircleBuilder circleBuilder = new CircleBuilder(this.density);
        addCircle(Convert.interpretCircleOptions(platformCircle, circleBuilder), circleBuilder.build(), circleBuilder.consumeTapEvents());
    }

    public void addCircles(List<PlatformCircle> list) {
        Iterator<PlatformCircle> it = list.iterator();
        while (it.hasNext()) {
            addCircle(it.next());
        }
    }

    public void changeCircles(List<PlatformCircle> list) {
        Iterator<PlatformCircle> it = list.iterator();
        while (it.hasNext()) {
            changeCircle(it.next());
        }
    }

    public boolean onCircleTap(String str) {
        String str2 = this.googleMapsCircleIdToDartCircleId.get(str);
        if (str2 == null) {
            return false;
        }
        this.flutterApi.onCircleTap(str2, new a(0));
        CircleController circleController = this.circleIdToController.get(str2);
        if (circleController != null) {
            return circleController.consumeTapEvents();
        }
        return false;
    }

    public void removeCircles(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            CircleController remove = this.circleIdToController.remove(it.next());
            if (remove != null) {
                remove.remove();
                this.googleMapsCircleIdToDartCircleId.remove(remove.getGoogleMapsCircleId());
            }
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }

    private void addCircle(String str, C1312g c1312g, boolean z2) {
        x vVar;
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            C.i(c1312g, "CircleOptions must not be null.");
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            r.c(K5, c1312g);
            Parcel f6 = gVar.f(K5, 35);
            IBinder readStrongBinder = f6.readStrongBinder();
            int i5 = w.f3532d;
            if (readStrongBinder == null) {
                vVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof x) {
                    vVar = (x) queryLocalInterface;
                } else {
                    vVar = new v(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", 3);
                }
            }
            f6.recycle();
            C1311f c1311f = new C1311f(vVar);
            this.circleIdToController.put(str, new CircleController(c1311f, z2, this.density));
            this.googleMapsCircleIdToDartCircleId.put(c1311f.a(), str);
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }
}
