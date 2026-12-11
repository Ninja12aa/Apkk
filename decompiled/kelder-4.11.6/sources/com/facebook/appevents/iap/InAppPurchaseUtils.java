package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.appevents.integrity.IntegrityManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class InAppPurchaseUtils {
    public static final InAppPurchaseUtils INSTANCE = new InAppPurchaseUtils();

    public enum BillingClientVersion {
        NONE(IntegrityManager.INTEGRITY_TYPE_NONE),
        V1("Android-GPBL-V1"),
        V2_V4("Android-GPBL-V2-V4"),
        V5_V7("Android-GPBL-V5-V7");

        private final String type;

        BillingClientVersion(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }
    }

    public enum IAPProductType {
        INAPP("inapp"),
        SUBS("subs");

        private final String type;

        IAPProductType(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }
    }

    private InAppPurchaseUtils() {
    }

    public static final Class<?> getClass(String className) {
        if (S1.a.b(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            l.f(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseUtils.class, th);
            return null;
        }
    }

    public static final Class<?> getClassFromContext$facebook_core_release(Context context, String className) {
        if (S1.a.b(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            l.f(context, "context");
            l.f(className, "className");
            try {
                return context.getClassLoader().loadClass(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseUtils.class, th);
            return null;
        }
    }

    public static final Method getDeclaredMethod$facebook_core_release(Class<?> clazz, String methodName, Class<?>... args) {
        if (S1.a.b(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            l.f(clazz, "clazz");
            l.f(methodName, "methodName");
            l.f(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseUtils.class, th);
            return null;
        }
    }

    public static final Method getMethod(Class<?> clazz, String methodName, Class<?>... args) {
        if (S1.a.b(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            l.f(clazz, "clazz");
            l.f(methodName, "methodName");
            l.f(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseUtils.class, th);
            return null;
        }
    }

    public static final Object invokeMethod(Class<?> clazz, Method method, Object obj, Object... args) {
        if (S1.a.b(InAppPurchaseUtils.class)) {
            return null;
        }
        try {
            l.f(clazz, "clazz");
            l.f(method, "method");
            l.f(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseUtils.class, th);
            return null;
        }
    }
}
