package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.huawei.hms.maps.model.StreetViewPanoramaCamera;

/* loaded from: classes5.dex */
public interface IOnStreetViewPanoramaCameraChangeListener extends IInterface {

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IOnStreetViewPanoramaCameraChangeListener {
        public Stub() {
            attachInterface(this, "com.huawei.hms.maps.internal.IOnStreetViewPanoramaCameraChangeListener");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void onStreetViewPanoramaCameraChange(StreetViewPanoramaCamera streetViewPanoramaCamera);
}
