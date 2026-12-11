package com.onesignal.features;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: RemoteFeatureFlags.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001b\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/onesignal/features/FeatureFlagMetadata;", "", "jsonObjectById", "", "", "(Ljava/util/Map;)V", "ids", "", "jsonObjectForId", "id", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureFlagMetadata {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> jsonObjectById;

    public /* synthetic */ FeatureFlagMetadata(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    private FeatureFlagMetadata(Map<String, String> map) {
        this.jsonObjectById = map;
    }

    public final String jsonObjectForId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.jsonObjectById.get(id);
    }

    public final List<String> ids() {
        return CollectionsKt.toList(this.jsonObjectById.keySet());
    }

    /* compiled from: RemoteFeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/features/FeatureFlagMetadata$Companion;", "", "()V", "parse", "Lcom/onesignal/features/FeatureFlagMetadata;", "raw", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeatureFlagMetadata parse(String raw) {
            String str = raw;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            return new FeatureFlagMetadata(FeatureFlagsJsonParser.INSTANCE.parseStoredMetadataMap(raw), defaultConstructorMarker);
        }
    }
}
