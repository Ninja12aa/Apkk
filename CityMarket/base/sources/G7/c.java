package G7;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Object> f2422b;

    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f2424b = null;

        public b(String str) {
            this.f2423a = str;
        }

        @NonNull
        public final c a() {
            return new c(this.f2423a, this.f2424b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f2424b)));
        }

        @NonNull
        public final void b(@NonNull Annotation annotation) {
            if (this.f2424b == null) {
                this.f2424b = new HashMap();
            }
            this.f2424b.put(annotation.annotationType(), annotation);
        }
    }

    private c(String str, Map<Class<?>, Object> map) {
        this.f2421a = str;
        this.f2422b = map;
    }

    @NonNull
    public static b a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    public static c c(@NonNull String str) {
        return new c(str, Collections.emptyMap());
    }

    public final <T extends Annotation> T b(@NonNull Class<T> cls) {
        return (T) this.f2422b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2421a.equals(cVar.f2421a) && this.f2422b.equals(cVar.f2422b);
    }

    public final int hashCode() {
        return this.f2422b.hashCode() + (this.f2421a.hashCode() * 31);
    }

    @NonNull
    public final String toString() {
        return "FieldDescriptor{name=" + this.f2421a + ", properties=" + this.f2422b.values() + "}";
    }
}
