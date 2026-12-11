package F4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Object f1649S;

    public /* synthetic */ j(Object obj) {
        this.f1649S = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof i) {
            return ((i) obj).f1648S;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return kotlin.jvm.internal.l.a(this.f1649S, ((j) obj).f1649S);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f1649S;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f1649S;
        if (obj instanceof i) {
            return ((i) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
