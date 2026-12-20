package io.flutter.plugins.firebase.analytics;

import androidx.camera.camera2.pipe.internal.j;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAndroidFirebaseAnalytics.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0003J/\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR#\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lio/flutter/plugins/firebase/analytics/AnalyticsEvent;", "", Constants.NAME, "", Constants.PARAMETERS, "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getParameters", "()Ljava/util/Map;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "Companion", "firebase_analytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AnalyticsEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String name;

    @Nullable
    private final Map<String, Object> parameters;

    /* JADX INFO: compiled from: GeneratedAndroidFirebaseAnalytics.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/firebase/analytics/AnalyticsEvent$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/firebase/analytics/AnalyticsEvent;", "pigeonVar_list", "", "firebase_analytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AnalyticsEvent fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new AnalyticsEvent((String) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String"), (Map) pigeonVar_list.get(1));
        }
    }

    public AnalyticsEvent(@NotNull String name, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.parameters = map;
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsEvent copy$default(AnalyticsEvent analyticsEvent, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = analyticsEvent.name;
        }
        if ((i10 & 2) != 0) {
            map = analyticsEvent.parameters;
        }
        return analyticsEvent.copy(str, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, Object> component2() {
        return this.parameters;
    }

    @NotNull
    public final AnalyticsEvent copy(@NotNull String name, @Nullable Map<String, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new AnalyticsEvent(name, parameters);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(AnalyticsEvent.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        AnalyticsEvent analyticsEvent = (AnalyticsEvent) other;
        GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
        return generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.name, analyticsEvent.name) && generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.parameters, analyticsEvent.parameters);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, Object> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        int iHashCode = AnalyticsEvent.class.hashCode() * 31;
        GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.name)) * 31) + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.parameters);
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.name, this.parameters);
    }

    @NotNull
    public String toString() {
        return "AnalyticsEvent(name=" + this.name + ", parameters=" + this.parameters + ")";
    }
}
