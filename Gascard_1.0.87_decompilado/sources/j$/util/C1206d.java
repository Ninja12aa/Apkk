package j$.util;

import java.util.Objects;

/* renamed from: j$.util.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1206d {

    /* renamed from: b, reason: collision with root package name */
    public static final C1206d f10879b = new C1206d();

    /* renamed from: a, reason: collision with root package name */
    public final Object f10880a;

    public C1206d() {
        this.f10880a = null;
    }

    public C1206d(Object obj) {
        Objects.requireNonNull(obj);
        this.f10880a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1206d) {
            return Objects.equals(this.f10880a, ((C1206d) obj).f10880a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f10880a);
    }

    public final String toString() {
        Object obj = this.f10880a;
        if (obj != null) {
            return String.format("Optional[%s]", obj);
        }
        return "Optional.empty";
    }
}
