package com.google.android.gms.maps.internal;

import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.maps.model.MarkerOptions;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface IGoogleMapDelegate extends IInterface {
    zzaa B0(MarkerOptions markerOptions);

    void D(IObjectWrapper iObjectWrapper);

    void G(IObjectWrapper iObjectWrapper, int i6, zzd zzdVar);

    void H(zzau zzauVar);

    void S(zzam zzamVar);

    IUiSettingsDelegate Y();

    void clear();

    void q0(zzn zznVar);

    void r0(boolean z6);
}
