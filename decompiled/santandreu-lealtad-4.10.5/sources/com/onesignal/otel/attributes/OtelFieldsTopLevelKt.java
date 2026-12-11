package com.onesignal.otel.attributes;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: OtelFieldsTopLevel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a6\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000\u001aG\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0004\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u00042\u0006\u0010\u0002\u001a\u0002H\u00072\b\u0010\u0005\u001a\u0004\u0018\u0001H\bH\u0000¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"normalizeOssdkAttributeSuffix", "", SDKConstants.PARAM_KEY, "putIfValueNotBlank", "", "value", "putIfValueNotNull", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;", "com.onesignal.otel"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OtelFieldsTopLevelKt {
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
        return StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.trim((CharSequence) key).toString(), (CharSequence) "ossdk.")).toString();
    }
}
