package com.bugsnag.android;

import com.bugsnag.android.JsonStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FeatureFlags.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0006\u0010\u0014\u001a\u00020\u0000J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\"\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/bugsnag/android/FeatureFlags;", "Lcom/bugsnag/android/JsonStream$Streamable;", "Lcom/bugsnag/android/FeatureFlagAware;", "store", "", "", "(Ljava/util/Map;)V", "emptyVariant", "getStore$bugsnag_android_core_release", "()Ljava/util/Map;", "addFeatureFlag", "", "name", "variant", "addFeatureFlags", "featureFlags", "", "Lcom/bugsnag/android/FeatureFlag;", "clearFeatureFlag", "clearFeatureFlags", "copy", "toList", "", "toStream", "stream", "Lcom/bugsnag/android/JsonStream;", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class FeatureFlags implements JsonStream.Streamable, FeatureFlagAware {
    private final String emptyVariant;
    private final Map<String, String> store;

    /* JADX WARN: Multi-variable type inference failed */
    public FeatureFlags() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FeatureFlags(Map<String, String> store) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(store, "store");
        this.store = store;
        this.emptyVariant = "__EMPTY_VARIANT_SENTINEL__";
    }

    public /* synthetic */ FeatureFlags(LinkedHashMap linkedHashMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : linkedHashMap);
    }

    public final Map<String, String> getStore$bugsnag_android_core_release() {
        return this.store;
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public synchronized void addFeatureFlag(String name) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        addFeatureFlag(name, null);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public synchronized void addFeatureFlag(String name, String variant) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        this.store.remove(name);
        Map<String, String> map = this.store;
        if (variant == null) {
            variant = this.emptyVariant;
        }
        map.put(name, variant);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public synchronized void clearFeatureFlag(String name) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        this.store.remove(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public synchronized void clearFeatureFlags() {
        this.store.clear();
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream stream) throws IOException {
        Map map;
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(stream, "stream");
        synchronized (this) {
            map = MapsKt.toMap(this.store);
        }
        stream.beginArray();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            stream.beginObject();
            stream.name("featureFlag").value(str);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str2, this.emptyVariant)) {
                stream.name("variant").value(str2);
            }
            stream.endObject();
        }
        stream.endArray();
    }

    public final synchronized List<FeatureFlag> toList() {
        ArrayList arrayList;
        Set<Map.Entry<String, String>> entrySet = this.store.entrySet();
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entrySet, 10));
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (kotlin.jvm.internal.Intrinsics.areEqual(str2, this.emptyVariant)) {
                str2 = null;
            }
            arrayList.add(new FeatureFlag(str, str2));
        }
        return arrayList;
    }

    public final synchronized FeatureFlags copy() {
        return new FeatureFlags(MapsKt.toMutableMap(this.store));
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public synchronized void addFeatureFlags(Iterable<FeatureFlag> featureFlags) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(featureFlags, "featureFlags");
        for (FeatureFlag featureFlag : featureFlags) {
            String name = featureFlag.getKey();
            String value = featureFlag.getValue();
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(name, "name");
            addFeatureFlag(name, value);
        }
    }
}
