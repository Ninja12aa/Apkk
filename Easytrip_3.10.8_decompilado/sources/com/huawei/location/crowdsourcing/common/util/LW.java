package com.huawei.location.crowdsourcing.common.util;

import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl$$ExternalSyntheticLambda6;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.List;

/* loaded from: classes5.dex */
class LW {
    private static final byte[] yn = new byte[0];

    /* loaded from: classes5.dex */
    static class yn extends TelephonyManager$CellInfoCallback {
        yn() {
        }

        public void onCellInfo(List<CellInfo> list) {
            synchronized (LW.yn) {
                LW.yn.notifyAll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void yn(TelephonyManager telephonyManager) {
        String str;
        String str2;
        yn ynVar = new yn();
        byte[] bArr = yn;
        synchronized (bArr) {
            try {
                telephonyManager.requestCellInfoUpdate(new AdIdManager$Api33Ext4Impl$$ExternalSyntheticLambda6(), ynVar);
                bArr.wait(1000L);
            } catch (InterruptedException unused) {
                str = "RefreshByCellInfoCallback";
                str2 = "Get cell sleep interrupted!";
                LogLocation.e(str, str2);
            } catch (Exception unused2) {
                str = "RefreshByCellInfoCallback";
                str2 = "Request cellInfoUpdate failed";
                LogLocation.e(str, str2);
            }
        }
    }
}
