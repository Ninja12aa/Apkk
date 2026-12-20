package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.C1019g;
import Q5.C1020h;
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
class CirclesController {
    private final float density;

    @NonNull
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    final Map<String, CircleController> circleIdToController = new HashMap();
    private final Map<String, String> googleMapsCircleIdToDartCircleId = new HashMap();

    public CirclesController(@NonNull MapsCallbackApi mapsCallbackApi, float f10) {
        this.flutterApi = mapsCallbackApi;
        this.density = f10;
    }

    private void addCircle(String str, C1020h c1020h, boolean z10) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            C3247p.i(c1020h, "CircleOptions must not be null.");
            C1019g c1019g = new C1019g(c0977c.f5484a.W2(c1020h));
            this.circleIdToController.put(str, new CircleController(c1019g, z10, this.density));
            try {
                this.googleMapsCircleIdToDartCircleId.put(c1019g.f6232a.d(), str);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    private void changeCircle(@NonNull PlatformCircle platformCircle) {
        CircleController circleController = this.circleIdToController.get(platformCircle.getCircleId());
        if (circleController != null) {
            Convert.interpretCircleOptions(platformCircle, circleController);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onCircleTap$0(Result result) {
        return Unit.f31176a;
    }

    public void addCircle(@NonNull PlatformCircle platformCircle) {
        CircleBuilder circleBuilder = new CircleBuilder(this.density);
        addCircle(Convert.interpretCircleOptions(platformCircle, circleBuilder), circleBuilder.build(), circleBuilder.consumeTapEvents());
    }

    public void addCircles(@NonNull List<PlatformCircle> list) {
        Iterator<PlatformCircle> it = list.iterator();
        while (it.hasNext()) {
            addCircle(it.next());
        }
    }

    public void changeCircles(@NonNull List<PlatformCircle> list) {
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

    public void removeCircles(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            CircleController circleControllerRemove = this.circleIdToController.remove(it.next());
            if (circleControllerRemove != null) {
                circleControllerRemove.remove();
                this.googleMapsCircleIdToDartCircleId.remove(circleControllerRemove.getGoogleMapsCircleId());
            }
        }
    }

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
