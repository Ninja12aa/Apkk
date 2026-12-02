package com.huawei.location.lite.common.util;

import android.text.TextUtils;
import com.huawei.location.lite.common.exception.LocationServiceException;
import com.huawei.location.lite.common.exception.LocationStatusCode;
import java.util.Collection;

/* loaded from: classes5.dex */
public class ObjectCheckUtils {
    public static void checkEmptyString(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new LocationServiceException(10100, LocationStatusCode.getStatusCodeString(10100) + ":for String");
        }
    }

    public static void checkEmptyString(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            throw new LocationServiceException(10100, LocationStatusCode.getStatusCodeString(10100) + ":for errorMessage is " + str3);
        }
    }

    public static void checkNullCollection(String str, Collection<?> collection, String str2) {
        if (CollectionsUtils.isEmpty(collection)) {
            throw new LocationServiceException(10100, LocationStatusCode.getStatusCodeString(10100) + ":for errorMessage  is " + str2);
        }
    }

    public static void checkNullObject(String str, Object obj, int i, Class cls) {
        if (obj != null) {
            return;
        }
        throw new LocationServiceException(i, LocationStatusCode.getStatusCodeString(i) + ":for object name is " + cls);
    }

    public static void checkNullObject(String str, Object obj, int i, String str2) {
        if (obj == null) {
            throw new LocationServiceException(i, str2);
        }
    }

    public static void checkNullObject(String str, Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new LocationServiceException(10100, LocationStatusCode.getStatusCodeString(10100) + ":for object name is " + cls);
    }

    public static void checkNullObject(String str, Object obj, String str2) {
        if (obj != null) {
            return;
        }
        throw new LocationServiceException(10100, LocationStatusCode.getStatusCodeString(10100) + ":for errorMessage  is " + str2);
    }

    public static void throwIfMatch(String str, int i, boolean z, String str2) {
        if (z) {
            throw new LocationServiceException(i, LocationStatusCode.getStatusCodeString(i) + ":for errorMessage  is " + str2);
        }
    }
}
