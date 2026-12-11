package com.onesignal.features;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* compiled from: FeatureFlagsJsonParser.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0002J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/onesignal/features/FeatureFlagsJsonParser;", "", "()V", "FEATURES_PROPERTY", "", "format", "Lkotlinx/serialization/json/Json;", "findSiblingJsonObject", "Lkotlinx/serialization/json/JsonObject;", "root", "rawKeyFromFeaturesArray", "canonicalKey", "parse", "Lcom/onesignal/features/RemoteFeatureFlagsResult;", "payload", "parseRootStrict", "parseStoredMetadataMap", "", "raw", "parseSuccessful", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureFlagsJsonParser {
    private static final String FEATURES_PROPERTY = "features";
    public static final FeatureFlagsJsonParser INSTANCE = new FeatureFlagsJsonParser();
    private static final Json format = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.onesignal.features.FeatureFlagsJsonParser$format$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            Json.setLenient(false);
            Json.setAllowSpecialFloatingPointValues(false);
            Json.setPrettyPrint(false);
        }
    }, 1, null);

    private FeatureFlagsJsonParser() {
    }

    public final RemoteFeatureFlagsResult parse(String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        RemoteFeatureFlagsResult parseSuccessful = parseSuccessful(payload);
        return parseSuccessful == null ? RemoteFeatureFlagsResult.INSTANCE.getEMPTY() : parseSuccessful;
    }

    public final RemoteFeatureFlagsResult parseSuccessful(String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            JsonElement parseToJsonElement = format.parseToJsonElement(payload);
            JsonObject jsonObject = parseToJsonElement instanceof JsonObject ? (JsonObject) parseToJsonElement : null;
            if (jsonObject == null) {
                return null;
            }
            return parseRootStrict(jsonObject);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0025 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.onesignal.features.RemoteFeatureFlagsResult parseRootStrict(kotlinx.serialization.json.JsonObject r8) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.features.FeatureFlagsJsonParser.parseRootStrict(kotlinx.serialization.json.JsonObject):com.onesignal.features.RemoteFeatureFlagsResult");
    }

    private final JsonObject findSiblingJsonObject(JsonObject root, String rawKeyFromFeaturesArray, String canonicalKey) {
        for (String str : CollectionsKt.listOf((Object[]) new String[]{rawKeyFromFeaturesArray, canonicalKey})) {
            if (!Intrinsics.areEqual(str, FEATURES_PROPERTY)) {
                JsonElement jsonElement = (JsonElement) root.get((Object) str);
                if (jsonElement instanceof JsonObject) {
                    return (JsonObject) jsonElement;
                }
            }
        }
        for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!Intrinsics.areEqual(key, FEATURES_PROPERTY) && StringsKt.equals(key, rawKeyFromFeaturesArray, true) && (value instanceof JsonObject)) {
                return (JsonObject) value;
            }
        }
        return null;
    }

    public final Map<String, String> parseStoredMetadataMap(String raw) {
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return MapsKt.emptyMap();
        }
        try {
            JsonElement parseToJsonElement = format.parseToJsonElement(raw);
            JsonObject jsonObject = parseToJsonElement instanceof JsonObject ? (JsonObject) parseToJsonElement : null;
            if (jsonObject == null) {
                return MapsKt.emptyMap();
            }
            Set<Map.Entry<String, JsonElement>> entrySet = jsonObject.entrySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                Pair pair = jsonObject2 != null ? TuplesKt.to(str2, format.encodeToString(JsonElement.INSTANCE.serializer(), jsonObject2)) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return MapsKt.toMap(arrayList);
        } catch (Throwable unused) {
            return MapsKt.emptyMap();
        }
    }
}
