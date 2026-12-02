package A3;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f40a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f41b;

    public c(String str, Map map) {
        this.f40a = str;
        this.f41b = map;
    }

    public static io.sentry.internal.debugmeta.b a(String str) {
        return new io.sentry.internal.debugmeta.b(1, str);
    }

    public static c c(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.f41b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f40a.equals(cVar.f40a) && this.f41b.equals(cVar.f41b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f41b.hashCode() + (this.f40a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f40a + ", properties=" + this.f41b.values() + "}";
    }
}
