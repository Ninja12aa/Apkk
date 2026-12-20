package io.flutter.plugins.googlemaps;

import I5.D;
import O5.C0977c;
import Q5.C1025m;
import Q5.C1026n;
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
class GroundOverlaysController {
    private final AssetManager assetManager;
    private final Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper;
    private final float density;
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private final HashMap<String, String> googleMapsGroundOverlayIdToDartGroundOverlayId;
    private final Map<String, GroundOverlayController> groundOverlayIdToController;

    public GroundOverlaysController(@NonNull MapsCallbackApi mapsCallbackApi, @NonNull AssetManager assetManager, float f10) {
        this(mapsCallbackApi, assetManager, f10, new Convert.BitmapDescriptorFactoryWrapper());
    }

    public GroundOverlaysController(@NonNull MapsCallbackApi mapsCallbackApi, @NonNull AssetManager assetManager, float f10, @NonNull Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        this.groundOverlayIdToController = new HashMap();
        this.googleMapsGroundOverlayIdToDartGroundOverlayId = new HashMap<>();
        this.flutterApi = mapsCallbackApi;
        this.assetManager = assetManager;
        this.density = f10;
        this.bitmapDescriptorFactoryWrapper = bitmapDescriptorFactoryWrapper;
    }

    private void addGroundOverlay(@NonNull PlatformGroundOverlay platformGroundOverlay) {
        GroundOverlayBuilder groundOverlayBuilder = new GroundOverlayBuilder();
        String strInterpretGroundOverlayOptions = Convert.interpretGroundOverlayOptions(platformGroundOverlay, groundOverlayBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        C1026n c1026nBuild = groundOverlayBuilder.build();
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            C3247p.i(c1026nBuild, "GroundOverlayOptions must not be null.");
            D dS0 = c0977c.f5484a.s0(c1026nBuild);
            C1025m c1025m = dS0 != null ? new C1025m(dS0) : null;
            if (c1025m != null) {
                this.groundOverlayIdToController.put(strInterpretGroundOverlayOptions, new GroundOverlayController(c1025m, platformGroundOverlay.getBounds() != null));
                try {
                    this.googleMapsGroundOverlayIdToDartGroundOverlayId.put(c1025m.f6246a.j(), strInterpretGroundOverlayOptions);
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    private void changeGroundOverlay(@NonNull PlatformGroundOverlay platformGroundOverlay) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(platformGroundOverlay.getGroundOverlayId());
        if (groundOverlayController != null) {
            Convert.interpretGroundOverlayOptions(platformGroundOverlay, groundOverlayController, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onGroundOverlayTap$0(Result result) {
        return Unit.f31176a;
    }

    private void removeGroundOverlay(@NonNull String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController != null) {
            groundOverlayController.remove();
            this.groundOverlayIdToController.remove(str);
            this.googleMapsGroundOverlayIdToDartGroundOverlayId.remove(groundOverlayController.getGoogleMapsGroundOverlayId());
        }
    }

    public void addGroundOverlays(@NonNull List<PlatformGroundOverlay> list) {
        Iterator<PlatformGroundOverlay> it = list.iterator();
        while (it.hasNext()) {
            addGroundOverlay(it.next());
        }
    }

    public void changeGroundOverlays(@NonNull List<PlatformGroundOverlay> list) {
        Iterator<PlatformGroundOverlay> it = list.iterator();
        while (it.hasNext()) {
            changeGroundOverlay(it.next());
        }
    }

    public C1025m getGroundOverlay(@NonNull String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController == null) {
            return null;
        }
        return groundOverlayController.getGroundOverlay();
    }

    public boolean isCreatedWithBounds(@NonNull String str) {
        GroundOverlayController groundOverlayController = this.groundOverlayIdToController.get(str);
        if (groundOverlayController == null) {
            return false;
        }
        return groundOverlayController.isCreatedWithBounds();
    }

    public void onGroundOverlayTap(@NonNull String str) {
        String str2 = this.googleMapsGroundOverlayIdToDartGroundOverlayId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onGroundOverlayTap(str2, new a(3));
    }

    public void removeGroundOverlays(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            removeGroundOverlay(it.next());
        }
    }

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
