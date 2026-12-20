package com.huawei.hms.framework.common;

import S8.b;
import S8.e;
import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes3.dex */
public class SecurityRandomHelper {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile SecurityRandomHelper instance;

    private SecurityRandomHelper() {
    }

    public static SecurityRandomHelper getInstance() {
        if (instance == null) {
            synchronized (SecurityRandomHelper.class) {
                try {
                    if (instance == null) {
                        e.b("EncryptUtil", "setBouncycastleFlag: true");
                        instance = new SecurityRandomHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public byte[] generateSecureRandom(int i10) {
        return b.b(i10);
    }

    public String generateSecureRandomStr(int i10) {
        return b.c(i10);
    }
}
