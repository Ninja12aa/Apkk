package com.huawei.hms.framework.common;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ContextHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f22866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f22867b;

    public static Context getAppContext() {
        return f22866a;
    }

    public static Context getKitContext() {
        return f22867b;
    }

    public static Context getResourceContext() {
        return getKitContext() != null ? getKitContext() : getAppContext();
    }

    public static void setAppContext(Context context) {
        if (f22866a != null) {
            return;
        }
        CheckParamUtils.checkNotNull(context, "sAppContext == null");
        f22866a = context.getApplicationContext();
    }

    public static void setKitContext(Context context) {
        CheckParamUtils.checkNotNull(context, "sKitContext == null");
        f22867b = context;
    }
}
