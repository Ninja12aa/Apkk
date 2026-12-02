package j$.util;

/* loaded from: classes2.dex */
public final class Optional<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final Optional f12365b = new Optional();

    /* renamed from: a, reason: collision with root package name */
    public final Object f12366a;

    public Optional() {
        this.f12366a = null;
    }

    public Optional(Object obj) {
        this.f12366a = Objects.requireNonNull(obj);
    }

    public static <T> Optional<T> ofNullable(T t6) {
        if (t6 != null) {
            return new Optional<>(t6);
        }
        return f12365b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Optional) {
            return Objects.equals(this.f12366a, ((Optional) obj).f12366a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f12366a);
    }

    public final String toString() {
        Object obj = this.f12366a;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }
}
