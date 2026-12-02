package com.google.android.datatransport.runtime.dagger.internal;

import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;

/* loaded from: classes3.dex */
public final class Preconditions {
    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static <T> T checkNotNull(T t, String str, Object obj) {
        String valueOf;
        if (t != null) {
            return t;
        }
        if (str.contains(LogWriteConstants.LOCATION_MSG_FORMAT)) {
            if (str.indexOf(LogWriteConstants.LOCATION_MSG_FORMAT) != str.lastIndexOf(LogWriteConstants.LOCATION_MSG_FORMAT)) {
                throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
            }
            if (obj instanceof Class) {
                valueOf = ((Class) obj).getCanonicalName();
            } else {
                valueOf = String.valueOf(obj);
            }
            throw new NullPointerException(str.replace(LogWriteConstants.LOCATION_MSG_FORMAT, valueOf));
        }
        throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
    }

    public static <T> void checkBuilderRequirement(T t, Class<T> cls) {
        if (t != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    private Preconditions() {
    }
}
