package com.huawei.wisesecurity.ucs_credential;

import android.content.Context;
import android.os.Build;
import com.huawei.wisesecurity.ucs.common.utils.SpUtil;

/* loaded from: classes5.dex */
public class d0 {
    public static void a(Context context) {
        SpUtil.putInt("ucs_ec_keystore_sp_key_t", 0, context);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static void b(Context context) {
        SpUtil.putInt("ucs_keystore_sp_key_t", 0, context);
    }
}
