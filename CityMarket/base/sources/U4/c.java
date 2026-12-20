package U4;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8316a;

    private c(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f8316a = str;
    }

    public static c a(@NonNull String str) {
        return new c(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f8316a.equals(((c) obj).f8316a);
    }

    public final int hashCode() {
        return this.f8316a.hashCode() ^ 1000003;
    }

    @NonNull
    public final String toString() {
        return p246p8.a.h(this.f8316a, "\"}", new StringBuilder("Encoding{name=\""));
    }
}
