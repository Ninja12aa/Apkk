package com.genexus.android.controls.maps.google;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapsSdkInitializedCallback;
import com.google.android.libraries.places.api.Places;
import i4.r;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
class n extends r implements OnMapsSdkInitializedCallback {
    n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i4.h k(Activity activity, d5.c cVar, h4.b bVar, Void r32) {
        return new d(activity, cVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MapView l(Activity activity, i4.o oVar, Void r22) {
        return new MapView(activity, (GoogleMapOptions) oVar.getInstance());
    }

    @Override // i4.r
    public void a(i4.h hVar) {
    }

    @Override // i4.r
    public i4.h b(final Activity activity, final d5.c cVar, final h4.b bVar) {
        return (i4.h) c(activity, new x3.b() { // from class: com.genexus.android.controls.maps.google.l
            @Override // x3.b
            public final Object a(Object obj) {
                i4.h k10;
                k10 = n.k(activity, cVar, bVar, (Void) obj);
                return k10;
            }
        });
    }

    @Override // i4.r
    protected String e(Context context) {
        return context.getResources().getString(v2.a.f34610a);
    }

    @Override // i4.r
    protected boolean g(Activity activity) {
        if (!v.d(e(activity))) {
            g0.f34465j.c("No key was provided for Google Maps API V2.");
            g0.f34465j.c("Please create one in the Google Developer Console.");
            g0.f34465j.c("Ensure that the Google Maps Android API v2 is enabled.");
            g0.f34465j.c("Put the API key in the main object property: Android Google Services API.");
            return false;
        }
        if (!b.c(activity)) {
            return false;
        }
        MapsInitializer.initialize(activity, MapsInitializer.Renderer.LATEST, this);
        if (Places.isInitialized()) {
            return true;
        }
        Places.initialize(activity, e(activity));
        return true;
    }

    @Override // i4.r
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public MapView d(final Activity activity, final i4.o oVar) {
        return (MapView) c(activity, new x3.b() { // from class: com.genexus.android.controls.maps.google.m
            @Override // x3.b
            public final Object a(Object obj) {
                MapView l10;
                l10 = n.l(activity, oVar, (Void) obj);
                return l10;
            }
        });
    }

    @Override // com.google.android.gms.maps.OnMapsSdkInitializedCallback
    public void onMapsSdkInitialized(MapsInitializer.Renderer renderer) {
        g0.f34465j.b("Using GoogleMaps renderer: " + renderer.name());
    }
}
