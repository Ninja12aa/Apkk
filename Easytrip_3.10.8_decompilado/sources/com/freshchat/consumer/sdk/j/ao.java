package com.freshchat.consumer.sdk.j;

import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ao {
    public static Class ay(String str) {
        if (as.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Method c(Class cls, String str) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Class u(Context context, String str) {
        if (as.isEmpty(str)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(str);
            if (cls != null) {
                return cls;
            }
            return Class.forName(context.getPackageName() + "." + str);
        } catch (Exception unused) {
            return null;
        }
    }
}
