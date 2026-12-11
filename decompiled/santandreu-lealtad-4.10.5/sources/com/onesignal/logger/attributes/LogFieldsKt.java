package com.onesignal.logger.attributes;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.sentry.protocol.App;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: LogFields.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a6\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0000\u001aG\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r0\t\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r0\t2\u0006\u0010\u0007\u001a\u0002H\f2\b\u0010\n\u001a\u0004\u0018\u0001H\rH\u0000¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"OSSDK_PREFIX", "", "RESERVED_TOP_LEVEL_OSSDK_SUFFIXES", "", "getRESERVED_TOP_LEVEL_OSSDK_SUFFIXES", "()Ljava/util/Set;", "normalizeOssdkAttributeSuffix", SDKConstants.PARAM_KEY, "putIfValueNotBlank", "", "value", "putIfValueNotNull", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;", "kmp_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogFieldsKt {
    private static final String OSSDK_PREFIX = "ossdk.";
    private static final Set<String> RESERVED_TOP_LEVEL_OSSDK_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"install_id", "sdk_base", "sdk_base_version", "kmp_version", "app_package_id", App.JsonKeys.APP_VERSION, "sdk_wrapper", "sdk_wrapper_version", "kotlin_version", "swift_version"});

    public static final <K, V> Map<K, V> putIfValueNotNull(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (v != null) {
            map.put(k, v);
        }
        return map;
    }

    public static final Map<String, String> putIfValueNotBlank(Map<String, String> map, String key, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            map.put(key, str);
        }
        return map;
    }

    public static final String normalizeOssdkAttributeSuffix(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String obj = StringsKt.trim((CharSequence) key).toString();
        while (StringsKt.startsWith$default(obj, OSSDK_PREFIX, false, 2, (Object) null)) {
            String substring = obj.substring(6);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            obj = StringsKt.trim((CharSequence) substring).toString();
        }
        return obj;
    }

    public static final Set<String> getRESERVED_TOP_LEVEL_OSSDK_SUFFIXES() {
        return RESERVED_TOP_LEVEL_OSSDK_SUFFIXES;
    }
}
