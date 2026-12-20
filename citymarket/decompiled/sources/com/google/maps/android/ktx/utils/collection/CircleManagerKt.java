package com.google.maps.android.ktx.utils.collection;

import aa.k;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.maps.android.collections.CircleManager;
import z9.l;

/* loaded from: classes2.dex */
public final class CircleManagerKt {
    public static final Circle addCircle(CircleManager.Collection collection, l lVar) {
        k.f(collection, "<this>");
        k.f(lVar, "optionsActions");
        CircleOptions circleOptions = new CircleOptions();
        lVar.j(circleOptions);
        Circle addCircle = collection.addCircle(circleOptions);
        k.e(addCircle, "addCircle");
        return addCircle;
    }
}
