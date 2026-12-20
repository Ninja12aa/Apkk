package com.huawei.hms.utils;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsApp;

/* JADX INFO: loaded from: classes3.dex */
public class RegionUtils {
    public static boolean isChinaROM(Context context) {
        return "CN".equalsIgnoreCase((context == null || context.getApplicationContext() == null) ? "" : GrsApp.getInstance().getIssueCountryCode(context));
    }
}
