package com.huawei.hms.framework.common;

import android.util.Base64;
import com.huawei.secure.android.common.util.SafeBase64;

/* JADX INFO: loaded from: classes3.dex */
public class SecurityBase64Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f22891a;

    public static boolean a() {
        ClassLoader classLoader = SecurityBase64Utils.class.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        try {
            classLoader.loadClass("com.huawei.secure.android.common.util.SafeBase64");
            synchronized (SecurityBase64Utils.class) {
                f22891a = true;
            }
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static byte[] decode(String str, int i10) {
        if (f22891a || a()) {
            return SafeBase64.decode(str, i10);
        }
        try {
            return Base64.decode(str, i10);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static String encodeToString(byte[] bArr, int i10) {
        if (f22891a || a()) {
            return SafeBase64.encodeToString(bArr, i10);
        }
        try {
            return Base64.encodeToString(bArr, i10);
        } catch (Exception unused) {
            return null;
        }
    }
}
