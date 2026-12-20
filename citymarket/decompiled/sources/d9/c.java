package d9;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class c {

    private static final class b extends c {

        /* renamed from: b, reason: collision with root package name */
        private static final AbstractC0191c f26202b = AbstractC0191c.a(Collections.emptyMap(), Collections.emptyMap());

        /* renamed from: a, reason: collision with root package name */
        private final Set f26203a;

        private b() {
            this.f26203a = new HashSet();
        }

        @Override // d9.c
        public void b(Collection collection) {
            b9.b.b(collection, "spanNames");
            synchronized (this.f26203a) {
                this.f26203a.addAll(collection);
            }
        }
    }

    /* renamed from: d9.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0191c {
        AbstractC0191c() {
        }

        public static AbstractC0191c a(Map map, Map map2) {
            return new d9.a(Collections.unmodifiableMap(new HashMap((Map) b9.b.b(map, "numbersOfLatencySampledSpans"))), Collections.unmodifiableMap(new HashMap((Map) b9.b.b(map2, "numbersOfErrorSampledSpans"))));
        }

        public abstract Map b();

        public abstract Map c();
    }

    protected c() {
    }

    static c a() {
        return new b();
    }

    public abstract void b(Collection collection);
}
