package io.flutter.plugins.googlemaps;

import F2.C;
import F4.p;
import V2.A;
import V2.r;
import V2.y;
import V2.z;
import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c3.o;
import e3.x;
import io.flutter.plugins.googlemaps.Convert;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class GroundOverlaysController {
    private final AssetManager assetManager;
    private final Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper;
    private final float density;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private final HashMap<String, String> googleMapsGroundOverlayIdToDartGroundOverlayId;
    private final Map<String, GroundOverlayController> groundOverlayIdToController;

    public GroundOverlaysController(MapsCallbackApi mapsCallbackApi, AssetManager assetManager, float f6) {
        this(mapsCallbackApi, assetManager, f6, new Convert.BitmapDescriptorFactoryWrapper());
    }

    private void addGroundOverlay(PlatformGroundOverlay platformGroundOverlay) {
        A yVar;
        GroundOverlayBuilder groundOverlayBuilder = new GroundOverlayBuilder();
        String interpretGroundOverlayOptions = Convert.interpretGroundOverlayOptions(platformGroundOverlay, groundOverlayBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        e3.l build = groundOverlayBuilder.build();
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            C.i(build, "GroundOverlayOptions must not be null.");
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            r.c(K5, build);
            Parcel f6 = gVar.f(K5, 12);
            IBinder readStrongBinder = f6.readStrongBinder();
            int i5 = z.f3533d;
            if (readStrongBinder == null) {
                yVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                yVar = queryLocalInterface instanceof A ? (A) queryLocalInterface : new y(readStrongBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 3);
            }
            f6.recycle();
            e3.k kVar = yVar != null ? new e3.k(yVar) : null;
            if (kVar != null) {
                this.groundOverlayIdToController.put(interpretGroundOverlayOptions, new GroundOverlayController(kVar, platformGroundOverlay.getBounds() != null));
                this.googleMapsGroundOverlayIdToDartGroundOverlayId.put(kVar.b(), interpretGroundOverlayOptions);
            }
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    private void changeGroundOverlay(PlatformGroundOverlay platformGroundOverlay) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(platformGroundOverlay.getGroundOverlayId());
        if (groundOverlayController != null) {
            Convert.interpretGroundOverlayOptions(platformGroundOverlay, groundOverlayController, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p lambda$onGroundOverlayTap$0(F4.j jVar) {
        return p.f1660a;
    }

    private void removeGroundOverlay(String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController != null) {
            groundOverlayController.remove();
            this.groundOverlayIdToController.remove(str);
            this.googleMapsGroundOverlayIdToDartGroundOverlayId.remove(groundOverlayController.getGoogleMapsGroundOverlayId());
        }
    }

    public void addGroundOverlays(List<PlatformGroundOverlay> list) {
        Iterator<PlatformGroundOverlay> it = list.iterator();
        while (it.hasNext()) {
            addGroundOverlay(it.next());
        }
    }

    public void changeGroundOverlays(List<PlatformGroundOverlay> list) {
        Iterator<PlatformGroundOverlay> it = list.iterator();
        while (it.hasNext()) {
            changeGroundOverlay(it.next());
        }
    }

    public e3.k getGroundOverlay(String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController == null) {
            return null;
        }
        return groundOverlayController.getGroundOverlay();
    }

    public boolean isCreatedWithBounds(String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController == null) {
            return false;
        }
        return groundOverlayController.isCreatedWithBounds();
    }

    public void onGroundOverlayTap(String str) {
        String str2 = this.googleMapsGroundOverlayIdToDartGroundOverlayId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onGroundOverlayTap(str2, new a(7));
    }

    public void removeGroundOverlays(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            removeGroundOverlay(it.next());
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }

    public GroundOverlaysController(MapsCallbackApi mapsCallbackApi, AssetManager assetManager, float f6, Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        this.groundOverlayIdToController = new HashMap();
        this.googleMapsGroundOverlayIdToDartGroundOverlayId = new HashMap<>();
        this.flutterApi = mapsCallbackApi;
        this.assetManager = assetManager;
        this.density = f6;
        this.bitmapDescriptorFactoryWrapper = bitmapDescriptorFactoryWrapper;
    }
}
