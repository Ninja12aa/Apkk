package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class ReaderStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AesDecrypt f22502a;

    public ReaderStrategy(Context context, String str) {
        String str2;
        String strB = ResourcesUtils.b(context, str, "agc_plugin_", "crypto");
        if (strB != null) {
            try {
                str2 = new String(Hex.a(strB), "utf-8");
            } catch (UnsupportedEncodingException | IllegalArgumentException e10) {
                Log.e("ReaderStrategy", "UnsupportedEncodingException" + e10.getMessage());
                str2 = null;
            }
        } else {
            str2 = null;
        }
        this.f22502a = !TextUtils.isEmpty(str2) ? new FlexibleDecrypt(context, str) : new FixedDecrypt(context, str);
    }
}
