package io.flutter.plugins.firebase.analytics;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AnalyticsEvent {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final Map<String, Object> parameters;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AnalyticsEvent fromList(List<? extends Object> list) {
            return new AnalyticsEvent((String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String"), (Map) list.get(1));
        }

        private Companion() {
        }
    }

    public AnalyticsEvent(String name, Map<String, ? extends Object> map) {
        l.f(name, "name");
        this.name = name;
        this.parameters = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsEvent copy$default(AnalyticsEvent analyticsEvent, String str, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = analyticsEvent.name;
        }
        if ((i5 & 2) != 0) {
            map = analyticsEvent.parameters;
        }
        return analyticsEvent.copy(str, map);
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, Object> component2() {
        return this.parameters;
    }

    public final AnalyticsEvent copy(String name, Map<String, ? extends Object> map) {
        l.f(name, "name");
        return new AnalyticsEvent(name, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(AnalyticsEvent.class)) {
            if (this == obj) {
                return true;
            }
            AnalyticsEvent analyticsEvent = (AnalyticsEvent) obj;
            GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.name, analyticsEvent.name) && generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.parameters, analyticsEvent.parameters)) {
                return true;
            }
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Object> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        int hashCode = AnalyticsEvent.class.hashCode() * 31;
        GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
        return ((hashCode + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.name)) * 31) + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.parameters);
    }

    public final List<Object> toList() {
        return G4.l.f(this.name, this.parameters);
    }

    public String toString() {
        return "AnalyticsEvent(name=" + this.name + ", parameters=" + this.parameters + ")";
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, int i5, kotlin.jvm.internal.f fVar) {
        this(str, (i5 & 2) != 0 ? null : map);
    }
}
