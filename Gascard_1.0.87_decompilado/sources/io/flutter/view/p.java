package io.flutter.view;

import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Method f8455a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f8456b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f8457c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f8458d;

    /* renamed from: e, reason: collision with root package name */
    public final Field f8459e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f8460f;

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Field field;
        Method method5;
        Method method6 = null;
        try {
            method = AccessibilityNodeInfo.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused) {
            Log.w("AccessibilityBridge", "can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection");
            method = null;
        }
        try {
            method2 = AccessibilityRecord.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused2) {
            Log.w("AccessibilityBridge", "can't invoke AccessibiiltyRecord#getSourceNodeId with reflection");
            method2 = null;
        }
        int i6 = Build.VERSION.SDK_INT;
        Class cls = Integer.TYPE;
        if (i6 <= 26) {
            try {
                method3 = AccessibilityNodeInfo.class.getMethod("getParentNodeId", null);
            } catch (NoSuchMethodException unused3) {
                Log.w("AccessibilityBridge", "can't invoke getParentNodeId with reflection");
                method3 = null;
            }
            try {
                method4 = AccessibilityNodeInfo.class.getMethod("getChildId", cls);
                field = null;
            } catch (NoSuchMethodException unused4) {
                Log.w("AccessibilityBridge", "can't invoke getChildId with reflection");
                method4 = null;
                field = null;
            }
            method6 = method3;
        } else {
            try {
                Field declaredField = AccessibilityNodeInfo.class.getDeclaredField("mChildNodeIds");
                declaredField.setAccessible(true);
                method5 = Class.forName("android.util.LongArray").getMethod("get", cls);
                field = declaredField;
                method4 = null;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException | NullPointerException unused5) {
                Log.w("AccessibilityBridge", "can't access childNodeIdsField with reflection");
                method4 = null;
                field = null;
            }
            this.f8455a = method;
            this.f8456b = method6;
            this.f8457c = method2;
            this.f8458d = method4;
            this.f8459e = field;
            this.f8460f = method5;
        }
        method5 = field;
        this.f8455a = method;
        this.f8456b = method6;
        this.f8457c = method2;
        this.f8458d = method4;
        this.f8459e = field;
        this.f8460f = method5;
    }

    public static Long a(p pVar, AccessibilityRecord accessibilityRecord) {
        Method method = pVar.f8457c;
        if (method != null) {
            try {
                return (Long) method.invoke(accessibilityRecord, null);
            } catch (IllegalAccessException e5) {
                Log.w("AccessibilityBridge", "Failed to access the getRecordSourceNodeId method.", e5);
            } catch (InvocationTargetException e6) {
                Log.w("AccessibilityBridge", "The getRecordSourceNodeId method threw an exception when invoked.", e6);
            }
        }
        return null;
    }

    public static boolean b(long j, int i6) {
        if ((j & (1 << i6)) != 0) {
            return true;
        }
        return false;
    }
}
