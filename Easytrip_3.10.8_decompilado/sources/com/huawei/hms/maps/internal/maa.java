package com.huawei.hms.maps.internal;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.LocationSource;
import com.huawei.hms.maps.internal.ILocationSourceDelegate;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes5.dex */
public class maa extends ILocationSourceDelegate.Stub {
    private LocationSource a;

    /* renamed from: com.huawei.hms.maps.internal.maa$maa, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0097maa implements LocationSource.OnLocationChangedListener {
        IOnLocationChangeListener a;

        public C0097maa(IOnLocationChangeListener iOnLocationChangeListener) {
            this.a = iOnLocationChangeListener;
        }

        @Override // com.huawei.hms.maps.LocationSource.OnLocationChangedListener
        public void onLocationChanged(Location location) {
            try {
                this.a.onLocationChange(location);
            } catch (RemoteException unused) {
                LogM.e("LocationSourceDelegate", "onLocationChanged RemoteException ");
            }
        }
    }

    public maa(LocationSource locationSource) {
        this.a = locationSource;
    }

    @Override // com.huawei.hms.maps.internal.ILocationSourceDelegate
    public void activate(IOnLocationChangeListener iOnLocationChangeListener) {
        LogM.d("LocationSourceDelegate", AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
        this.a.activate(new C0097maa(iOnLocationChangeListener));
    }

    @Override // com.huawei.hms.maps.internal.ILocationSourceDelegate
    public void deactivate() {
        LogM.d("LocationSourceDelegate", "deactivate");
        this.a.deactivate();
    }
}
