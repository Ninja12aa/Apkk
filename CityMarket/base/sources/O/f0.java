package O;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Class<? extends e0>> f5347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<Class<? extends e0>> f5348c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5349a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashSet f5350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashSet f5351c;
    }

    private f0(boolean z10, Set<Class<? extends e0>> set, Set<Class<? extends e0>> set2) {
        this.f5346a = z10;
        this.f5347b = set == null ? Collections.emptySet() : new HashSet<>(set);
        this.f5348c = set2 == null ? Collections.emptySet() : new HashSet<>(set2);
    }

    public final boolean a(Class<? extends e0> cls, boolean z10) {
        if (this.f5347b.contains(cls)) {
            return true;
        }
        if (this.f5348c.contains(cls)) {
            return false;
        }
        return this.f5346a && z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        f0 f0Var = (f0) obj;
        return this.f5346a == f0Var.f5346a && Objects.equals(this.f5347b, f0Var.f5347b) && Objects.equals(this.f5348c, f0Var.f5348c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f5346a), this.f5347b, this.f5348c);
    }

    public final String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f5346a + ", forceEnabledQuirks=" + this.f5347b + ", forceDisabledQuirks=" + this.f5348c + '}';
    }
}
