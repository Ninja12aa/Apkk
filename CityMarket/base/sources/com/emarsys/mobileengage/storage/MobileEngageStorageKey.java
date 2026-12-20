package com.emarsys.mobileengage.storage;

import B.l;
import com.emarsys.core.storage.j;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileEngageStorageKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/emarsys/mobileengage/storage/MobileEngageStorageKey;", "Lcom/emarsys/core/storage/StorageKey;", "", "<init>", "(Ljava/lang/String;I)V", "REFRESH_TOKEN", "CONTACT_TOKEN", "CLIENT_STATE", "CONTACT_FIELD_VALUE", "PUSH_TOKEN", "LOCAL_PUSH_TOKEN", "EVENT_SERVICE_URL", "CLIENT_SERVICE_URL", "MESSAGE_INBOX_SERVICE_URL", "DEEPLINK_SERVICE_URL", "GEOFENCE_ENABLED", "DEVICE_EVENT_STATE", "DEVICE_INFO_HASH", "GEOFENCE_INITIAL_ENTER_TRIGGER", "getKey", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MobileEngageStorageKey implements j {
    REFRESH_TOKEN,
    CONTACT_TOKEN,
    CLIENT_STATE,
    CONTACT_FIELD_VALUE,
    PUSH_TOKEN,
    LOCAL_PUSH_TOKEN,
    EVENT_SERVICE_URL,
    CLIENT_SERVICE_URL,
    MESSAGE_INBOX_SERVICE_URL,
    DEEPLINK_SERVICE_URL,
    GEOFENCE_ENABLED,
    DEVICE_EVENT_STATE,
    DEVICE_INFO_HASH,
    GEOFENCE_INITIAL_ENTER_TRIGGER;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<MobileEngageStorageKey> getEntries() {
        return $ENTRIES;
    }

    @Override // com.emarsys.core.storage.j
    @NotNull
    public String getKey() {
        String strName = name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return l.k("mobile_engage_", lowerCase);
    }
}
