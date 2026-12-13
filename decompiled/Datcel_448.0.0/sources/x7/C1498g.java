package x7;

import java.io.Serializable;

/* renamed from: x7.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498g implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17661a;

    public static final Throwable a(Object obj) {
        if (obj instanceof C1497f) {
            return ((C1497f) obj).f17660a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1498g) {
            return kotlin.jvm.internal.k.a(this.f17661a, ((C1498g) obj).f17661a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f17661a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f17661a;
        if (obj instanceof C1497f) {
            return ((C1497f) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
