package x7;

import java.io.Serializable;

/* renamed from: x7.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1497f implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f17660a;

    public C1497f(Throwable exception) {
        kotlin.jvm.internal.k.f(exception, "exception");
        this.f17660a = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1497f) {
            return kotlin.jvm.internal.k.a(this.f17660a, ((C1497f) obj).f17660a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17660a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f17660a + ')';
    }
}
