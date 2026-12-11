package F4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class i implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Throwable f1648S;

    public i(Throwable exception) {
        kotlin.jvm.internal.l.f(exception, "exception");
        this.f1648S = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return kotlin.jvm.internal.l.a(this.f1648S, ((i) obj).f1648S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1648S.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f1648S + ')';
    }
}
