package J4;

import com.fasterxml.jackson.core.c;
import java.io.Serializable;

/* JADX INFO: compiled from: SerializedString.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3397a;

    public a(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f3397a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f3397a.equals(((a) obj).f3397a);
    }

    public final int hashCode() {
        return this.f3397a.hashCode();
    }

    public final String toString() {
        return this.f3397a;
    }
}
