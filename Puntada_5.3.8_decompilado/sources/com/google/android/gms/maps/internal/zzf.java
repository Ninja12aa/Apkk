package com.google.android.gms.maps.internal;

import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* loaded from: classes.dex */
public interface zzf extends IInterface {
    int zzd();

    ICameraUpdateFactoryDelegate zze();

    IMapViewDelegate zzg(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions);

    com.google.android.gms.internal.maps.zzi zzj();

    void zzk(IObjectWrapper iObjectWrapper, int i);

    void zzl(IObjectWrapper iObjectWrapper, int i);

    void zzm(IObjectWrapper iObjectWrapper);
}
