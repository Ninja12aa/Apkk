package com.huawei.location.lite.common.log;

import android.util.Log;
import java.text.Normalizer;

/* loaded from: classes5.dex */
final class FB {
    public FB(boolean z) {
    }

    private dC yn(int i, String str, String str2, Throwable th) {
        dC dCVar = new dC(i, "LITE_SDK-" + str, true);
        dCVar.yn((dC) str2);
        dCVar.yn(th);
        return dCVar;
    }

    private String yn(String str) {
        return str != null ? Normalizer.normalize(str, Normalizer.Form.NFKC).replace("\\n", "").replace("\\r", "") : "";
    }

    public void Vw(int i, String str, String str2, Throwable th) {
        dC yn = yn(i, str, str2, th);
        Log.println(i, str, yn(yn.Vw() + yn.yn()));
    }

    public void yn(int i, String str, String str2) {
        dC yn = yn(i, str, str2, null);
        Log.println(i, str, yn(yn.Vw() + yn.yn()));
    }
}
