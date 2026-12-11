package io.sentry.react;

import androidx.core.app.NotificationCompat;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.util.MapObjectReader;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class RNSentryBreadcrumb {
    private RNSentryBreadcrumb() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    public static String getCurrentScreenFrom(ReadableMap readableMap) {
        String string = readableMap.hasKey("category") ? readableMap.getString("category") : null;
        if (string != null && NotificationCompat.CATEGORY_NAVIGATION.equals(string)) {
            ReadableMap map = readableMap.hasKey("data") ? readableMap.getMap("data") : null;
            if (map == null) {
                return null;
            }
            try {
                if (map.hasKey("to")) {
                    return map.getString("to");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Breadcrumb fromMap(ReadableMap readableMap, ILogger iLogger) {
        try {
            Map<String, Object> deepHashMap = toDeepHashMap(readableMap);
            Object obj = deepHashMap.get("timestamp");
            if (obj instanceof Number) {
                deepHashMap.put("timestamp", DateUtils.getTimestamp(new Date((long) (((Number) obj).doubleValue() * 1000.0d))));
            }
            Breadcrumb deserialize = new Breadcrumb.Deserializer().deserialize((ObjectReader) new MapObjectReader(deepHashMap), iLogger);
            if (deserialize.getLevel() == null) {
                deserialize.setLevel(SentryLevel.INFO);
            }
            if (deserialize.getOrigin() == null) {
                deserialize.setOrigin("react-native");
            }
            return deserialize;
        } catch (Exception e) {
            iLogger.log(SentryLevel.ERROR, "Failed to deserialize breadcrumb from map.", e);
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.setOrigin("react-native");
            return breadcrumb;
        }
    }

    static Map<String, Object> toDeepHashMap(ReadableMap readableMap) {
        ReadableMap map;
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (readableMap.getType(nextKey) == ReadableType.Map && (map = readableMap.getMap(nextKey)) != null) {
                hashMap.put(nextKey, toDeepHashMap(map));
            }
        }
        return hashMap;
    }
}
