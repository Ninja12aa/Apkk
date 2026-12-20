package com.genexus.android.controls.maps.google;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.genexus.android.core.activities.d0;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.ui.PlacePicker;
import com.google.android.gms.maps.model.LatLng;
import u3.g0;
import z5.f;

/* loaded from: classes.dex */
public class c implements f.a {

    /* renamed from: a, reason: collision with root package name */
    private static final k f6476a = new k(null);

    @Override // z5.f.a
    public Intent a(Activity activity, String str, i4.e eVar, boolean z10, int i10) {
        int connectionStatusCode;
        try {
            PlacePicker.IntentBuilder intentBuilder = new PlacePicker.IntentBuilder();
            LatLng t10 = k.t(str);
            if (t10 != null) {
                intentBuilder.setLatLngBounds(((j) f6476a.f(new i(t10), 0.14d)).c());
            }
            Intent build = intentBuilder.build(activity);
            d0.w(build, "", eVar, z10, i10, true);
            return build;
        } catch (GooglePlayServicesNotAvailableException e10) {
            connectionStatusCode = e10.errorCode;
            i2.h.c(activity, connectionStatusCode);
            return null;
        } catch (GooglePlayServicesRepairableException e11) {
            connectionStatusCode = e11.getConnectionStatusCode();
            i2.h.c(activity, connectionStatusCode);
            return null;
        }
    }

    @Override // z5.f.a
    public String b(Context context, int i10, Intent intent) {
        if (i10 != -1) {
            if (i10 != 2) {
                return null;
            }
            g0.f34465j.d("Call to PlacePicker returned with RESULT_ERROR. Is 'Google Places API for Android' enabled in the Developer Console?");
            return null;
        }
        Place place = PlacePicker.getPlace(context, intent);
        if (place == null) {
            return null;
        }
        LatLng latLng = place.getLatLng();
        return x3.c.d(latLng.latitude, latLng.longitude);
    }

    @Override // z5.f.a
    public int c() {
        return 2;
    }
}
