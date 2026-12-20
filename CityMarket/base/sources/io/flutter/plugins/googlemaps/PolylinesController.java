package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.C1034w;
import Q5.C1035x;
import Q5.C1037z;
import android.content.res.AssetManager;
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
class PolylinesController {
    private final AssetManager assetManager;
    private final float density;

    @NonNull
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private final Map<String, PolylineController> polylineIdToController = new HashMap();
    private final Map<String, String> googleMapsPolylineIdToDartPolylineId = new HashMap();

    public PolylinesController(@NonNull MapsCallbackApi mapsCallbackApi, AssetManager assetManager, float f10) {
        this.assetManager = assetManager;
        this.flutterApi = mapsCallbackApi;
        this.density = f10;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    private void addPolyline(@NonNull PlatformPolyline platformPolyline) {
        PolylineBuilder polylineBuilder = new PolylineBuilder(this.density);
        addPolyline(Convert.interpretPolylineOptions(platformPolyline, polylineBuilder, this.assetManager, this.density), polylineBuilder.build(), polylineBuilder.consumeTapEvents());
    }

    private void addPolyline(String str, C1035x c1035x, boolean z10) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            C3247p.i(c1035x, "PolylineOptions must not be null");
            C1034w c1034w = new C1034w(c0977c.f5484a.D0(c1035x));
            this.polylineIdToController.put(str, new PolylineController(c1034w, z10, this.density));
            try {
                this.googleMapsPolylineIdToDartPolylineId.put(c1034w.f6304a.d(), str);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    private void changePolyline(@NonNull PlatformPolyline platformPolyline) {
        PolylineController polylineController = this.polylineIdToController.get(platformPolyline.getPolylineId());
        if (polylineController != null) {
            Convert.interpretPolylineOptions(platformPolyline, polylineController, this.assetManager, this.density);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onPolylineTap$0(Result result) {
        return Unit.f31176a;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public void addPolylines(@NonNull List<PlatformPolyline> list) {
        Iterator<PlatformPolyline> it = list.iterator();
        while (it.hasNext()) {
            addPolyline(it.next());
        }
    }

    public void changePolylines(@NonNull List<PlatformPolyline> list) {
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
        this.flutterApi.onPolylineTap(str2, new g(3));
        PolylineController polylineController = this.polylineIdToController.get(str2);
        if (polylineController != null) {
            return polylineController.consumeTapEvents();
        }
        return false;
    }

    public void removePolylines(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            PolylineController polylineControllerRemove = this.polylineIdToController.remove(it.next());
            if (polylineControllerRemove != null) {
                polylineControllerRemove.remove();
                this.googleMapsPolylineIdToDartPolylineId.remove(polylineControllerRemove.getGoogleMapsPolylineId());
            }
        }
    }

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
