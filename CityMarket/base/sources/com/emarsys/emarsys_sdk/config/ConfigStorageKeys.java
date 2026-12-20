package com.emarsys.emarsys_sdk.config;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ConfigStorageKeys.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/emarsys/emarsys_sdk/config/ConfigStorageKeys;", "", "<init>", "(Ljava/lang/String;I)V", "CONTACT_FIELD_ID", "MOBILE_ENGAGE_APPLICATION_CODE", "PREDICT_MERCHANT_ID", "ANDROID_DISABLE_AUTOMATIC_PUSH_TOKEN_SENDING", "ANDROID_SHARED_PACKAGE_NAMES", "ANDROID_SHARED_SECRET", "ANDROID_VERBOSE_CONSOLE_LOGGING_ENABLED", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ConfigStorageKeys {
    CONTACT_FIELD_ID,
    MOBILE_ENGAGE_APPLICATION_CODE,
    PREDICT_MERCHANT_ID,
    ANDROID_DISABLE_AUTOMATIC_PUSH_TOKEN_SENDING,
    ANDROID_SHARED_PACKAGE_NAMES,
    ANDROID_SHARED_SECRET,
    ANDROID_VERBOSE_CONSOLE_LOGGING_ENABLED;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<ConfigStorageKeys> getEntries() {
        return $ENTRIES;
    }
}
