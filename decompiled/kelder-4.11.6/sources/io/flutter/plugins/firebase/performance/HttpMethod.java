package io.flutter.plugins.firebase.performance;

import X2.E2;
import com.google.firebase.perf.FirebasePerformance;
import kotlin.jvm.internal.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HttpMethod {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ HttpMethod[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final HttpMethod CONNECT = new HttpMethod(FirebasePerformance.HttpMethod.CONNECT, 0, 0);
    public static final HttpMethod DELETE = new HttpMethod(FirebasePerformance.HttpMethod.DELETE, 1, 1);
    public static final HttpMethod GET = new HttpMethod(FirebasePerformance.HttpMethod.GET, 2, 2);
    public static final HttpMethod HEAD = new HttpMethod(FirebasePerformance.HttpMethod.HEAD, 3, 3);
    public static final HttpMethod OPTIONS = new HttpMethod(FirebasePerformance.HttpMethod.OPTIONS, 4, 4);
    public static final HttpMethod PATCH = new HttpMethod(FirebasePerformance.HttpMethod.PATCH, 5, 5);
    public static final HttpMethod POST = new HttpMethod(FirebasePerformance.HttpMethod.POST, 6, 6);
    public static final HttpMethod PUT = new HttpMethod(FirebasePerformance.HttpMethod.PUT, 7, 7);
    public static final HttpMethod TRACE = new HttpMethod(FirebasePerformance.HttpMethod.TRACE, 8, 8);

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HttpMethod ofRaw(int i5) {
            for (HttpMethod httpMethod : HttpMethod.values()) {
                if (httpMethod.getRaw() == i5) {
                    return httpMethod;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HttpMethod[] $values() {
        return new HttpMethod[]{CONNECT, DELETE, GET, HEAD, OPTIONS, PATCH, POST, PUT, TRACE};
    }

    static {
        HttpMethod[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private HttpMethod(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static HttpMethod valueOf(String str) {
        return (HttpMethod) Enum.valueOf(HttpMethod.class, str);
    }

    public static HttpMethod[] values() {
        return (HttpMethod[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
