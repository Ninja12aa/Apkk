package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface IMapViewDelegate extends IInterface {
    void a();

    void b(Bundle bundle);

    void d0(zzas zzasVar);

    IObjectWrapper l0();

    void onDestroy();

    void onLowMemory();
}
