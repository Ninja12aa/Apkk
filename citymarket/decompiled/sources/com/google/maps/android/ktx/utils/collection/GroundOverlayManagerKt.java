package com.google.maps.android.ktx.utils.collection;

import aa.k;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.maps.android.collections.GroundOverlayManager;
import z9.l;

/* loaded from: classes2.dex */
public final class GroundOverlayManagerKt {
    public static final GroundOverlay addGroundOverlay(GroundOverlayManager.Collection collection, l lVar) {
        k.f(collection, "<this>");
        k.f(lVar, "optionsActions");
        GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
        lVar.j(groundOverlayOptions);
        GroundOverlay addGroundOverlay = collection.addGroundOverlay(groundOverlayOptions);
        k.e(addGroundOverlay, "addGroundOverlay");
        return addGroundOverlay;
    }
}
