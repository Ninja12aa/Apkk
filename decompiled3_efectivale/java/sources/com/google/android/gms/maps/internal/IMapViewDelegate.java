package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface IMapViewDelegate extends IInterface {
    void a();

    void b(Bundle bundle);

    void d0(zzas zzasVar);

    IObjectWrapper l0();

    void onDestroy();

    void onLowMemory();
}
