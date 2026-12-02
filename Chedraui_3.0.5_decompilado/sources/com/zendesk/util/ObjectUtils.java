package com.zendesk.util;

import java.util.Arrays;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObjectUtils {
    public static <T> T getOrDefault(T t, T t2) {
        return t != null ? t : t2;
    }

    private ObjectUtils() {
    }

    public static boolean checkNonNull(Object... objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static String toString(Object obj, String str) {
        return obj == null ? str : obj.toString();
    }

    public static String toString(Object obj) {
        return toString(obj, "null");
    }

    public static int hash(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static int hashCode(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static <T> T getOrDefault(Callable<T> callable, T t) {
        T call;
        try {
            call = callable.call();
        } catch (Exception unused) {
        }
        return call != null ? call : t;
    }
}
