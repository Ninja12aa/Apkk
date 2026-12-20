package com.huawei.hms.base.ui;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class LogUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f22682a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    public static String a(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z10) {
                if (!TextUtils.isEmpty(str)) {
                    int length = str.length();
                    int i10 = 1;
                    if (1 == length) {
                        str = String.valueOf('*');
                    } else {
                        StringBuilder sb3 = new StringBuilder(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            char cCharAt = str.charAt(i11);
                            if (f22682a.matcher(String.valueOf(cCharAt)).matches()) {
                                if (i10 % 2 == 0) {
                                    cCharAt = '*';
                                }
                                i10++;
                            }
                            sb3.append(cCharAt);
                        }
                        str = sb3.toString();
                    }
                }
                sb2.append(str);
            } else {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    public static void e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, a(str2, false));
    }

    public static void e(String str, String str2, boolean z10) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, a(str2, z10));
    }
}
