package com.huawei.location.nlp.scan;

import android.text.TextUtils;
import com.huawei.location.lite.common.config.ConfigManager;
import com.huawei.location.lite.common.log.LogLocation;

/* loaded from: classes5.dex */
public class dC {
    private yn yn;

    public dC(com.huawei.location.nlp.api.Vw vw) {
        yn e5;
        int yn = yn();
        if (yn == 0) {
            e5 = new E5(vw);
        } else if (yn == 1) {
            e5 = new com.huawei.location.nlp.scan.wifi.yn(vw);
        } else {
            if (yn != 2) {
                this.yn = new Vw();
                return;
            }
            e5 = new com.huawei.location.nlp.scan.cell.Vw(vw);
        }
        this.yn = e5;
    }

    public static int yn() {
        int parseInt;
        String config = ConfigManager.getInstance().getConfig("location", "geo_position_type");
        LogLocation.i("ScanTask", "getConfig, model is " + config);
        if (!TextUtils.isEmpty(config)) {
            try {
                parseInt = Integer.parseInt(config);
            } catch (NumberFormatException unused) {
                LogLocation.e("ScanTask", "scan model parse fail, NumberFormatException");
            }
            LogLocation.i("ScanTask", "final model is " + parseInt);
            return parseInt;
        }
        parseInt = 0;
        LogLocation.i("ScanTask", "final model is " + parseInt);
        return parseInt;
    }

    public void FB() {
        this.yn.Vw();
    }

    public void Vw() {
        this.yn.yn();
    }

    public void yn(long j) {
        this.yn.yn(j);
    }
}
