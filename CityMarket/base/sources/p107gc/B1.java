package p107gc;

import java.io.Serializable;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class B1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27637a;

    static {
        new B1("JOSE");
        new B1("JOSE+JSON");
        new B1("JWT");
    }

    public B1(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The object type must not be null");
        }
        this.f27637a = str;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof B1)) {
            if (this.f27637a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27637a.hashCode();
    }

    public final String toString() {
        return this.f27637a;
    }
}
