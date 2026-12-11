package io.flutter.plugins.firebase.performance;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class TraceAttributes {
    public static final Companion Companion = new Companion(null);
    private final Map<String, String> attributes;
    private final Map<String, Long> metrics;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TraceAttributes fromList(List<? extends Object> pigeonVar_list) {
            l.f(pigeonVar_list, "pigeonVar_list");
            return new TraceAttributes((Map) pigeonVar_list.get(0), (Map) pigeonVar_list.get(1));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TraceAttributes() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TraceAttributes copy$default(TraceAttributes traceAttributes, Map map, Map map2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            map = traceAttributes.metrics;
        }
        if ((i5 & 2) != 0) {
            map2 = traceAttributes.attributes;
        }
        return traceAttributes.copy(map, map2);
    }

    public final Map<String, Long> component1() {
        return this.metrics;
    }

    public final Map<String, String> component2() {
        return this.attributes;
    }

    public final TraceAttributes copy(Map<String, Long> map, Map<String, String> map2) {
        return new TraceAttributes(map, map2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(TraceAttributes.class)) {
            if (this == obj) {
                return true;
            }
            TraceAttributes traceAttributes = (TraceAttributes) obj;
            GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
            if (generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.metrics, traceAttributes.metrics) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.attributes, traceAttributes.attributes)) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final Map<String, Long> getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        int hashCode = TraceAttributes.class.hashCode() * 31;
        GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
        return ((hashCode + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.metrics)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.attributes);
    }

    public final List<Object> toList() {
        return G4.l.f(this.metrics, this.attributes);
    }

    public String toString() {
        return "TraceAttributes(metrics=" + this.metrics + ", attributes=" + this.attributes + ")";
    }

    public TraceAttributes(Map<String, Long> map, Map<String, String> map2) {
        this.metrics = map;
        this.attributes = map2;
    }

    public /* synthetic */ TraceAttributes(Map map, Map map2, int i5, f fVar) {
        this((i5 & 1) != 0 ? null : map, (i5 & 2) != 0 ? null : map2);
    }
}
