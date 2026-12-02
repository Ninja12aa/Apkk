package com.huawei.location.callback;

import android.location.Location;
import android.os.Bundle;
import com.huawei.hms.location.HwLocationResult;
import com.huawei.hms.support.api.entity.location.updates.RequestLocationUpdatesRequest;
import com.huawei.location.lite.common.exception.LocationServiceException;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.utils.Vw;
import com.huawei.secure.android.common.intent.SafeBundle;

/* loaded from: classes5.dex */
public class E5 extends d2 {
    public E5(RequestLocationUpdatesRequest requestLocationUpdatesRequest, oc ocVar) {
        this.LW = new Vw.yn().yn("Location_locationCallbackEx").FB(requestLocationUpdatesRequest.getTid());
        this.yn = ocVar;
        this.dC = requestLocationUpdatesRequest;
    }

    @Override // com.huawei.location.callback.d2, android.location.LocationListener
    public void onLocationChanged(Location location) {
        LogLocation.i("HDLocationCallback", "gnss location successful");
        if (com.huawei.location.activity.model.Vw.yn(this.dC)) {
            HwLocationResult hwLocationResult = new HwLocationResult();
            hwLocationResult.setLocation(location);
            LW(hwLocationResult);
        } else {
            try {
                com.huawei.location.logic.LW.yn().yn(this.dC.getUuid());
                LogLocation.i("HDLocationCallback", "request expiration and remove");
            } catch (LocationServiceException unused) {
                LogLocation.e("HDLocationCallback", "HDLocationCallback throw locationServiceException");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.huawei.location.callback.d2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void yn(Bundle bundle) {
        String str;
        LogLocation.i("HDLocationCallback", "handlerLocation");
        HwLocationResult hwLocationResult = (HwLocationResult) new SafeBundle(bundle).getParcelable("hwLocationResult");
        if (FB(hwLocationResult)) {
            return;
        }
        Location location = hwLocationResult.getLocation();
        if (location == null) {
            str = "modifySourceType location is Empty, modifySourceType fail.";
        } else {
            Bundle extras = location.getExtras();
            if (extras != null) {
                SafeBundle safeBundle = new SafeBundle(extras);
                if (safeBundle.containsKey("SourceType")) {
                    safeBundle.putInt("SourceType", extras.getInt("SourceType") & 247);
                }
                location.setExtras(safeBundle.getBundle());
                if (yn(hwLocationResult.getLocation())) {
                    return;
                }
                yn(hwLocationResult);
                return;
            }
            str = "modifySourceType extras is Empty, modifySourceType fail.";
        }
        LogLocation.e("HDLocationCallback", str);
        if (yn(hwLocationResult.getLocation())) {
        }
    }

    @Override // com.huawei.location.callback.d2
    public void yn(boolean z, boolean z2) {
        if (z) {
            return;
        }
        yn(false);
    }
}
