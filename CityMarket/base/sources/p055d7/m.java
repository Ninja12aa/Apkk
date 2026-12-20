package p055d7;

import V6.b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MonitoringAnnotations.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f26540a;

    /* JADX INFO: compiled from: MonitoringAnnotations.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<String, String> f26541a = new HashMap<>();
    }

    static {
        a aVar = new a();
        HashMap<String, String> map = aVar.f26541a;
        if (map == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        new m(Collections.unmodifiableMap(map));
        aVar.f26541a = null;
    }

    private m(Map<String, String> map) {
        this.f26540a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f26540a.equals(((m) obj).f26540a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26540a.hashCode();
    }

    public final String toString() {
        return this.f26540a.toString();
    }
}
