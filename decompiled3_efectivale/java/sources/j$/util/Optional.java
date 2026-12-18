package j$.util;

/* loaded from: classes2.dex */
public final class Optional<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final Optional f12362b = new Optional();

    /* renamed from: a, reason: collision with root package name */
    public final Object f12363a;

    public Optional() {
        this.f12363a = null;
    }

    public Optional(Object obj) {
        this.f12363a = Objects.requireNonNull(obj);
    }

    public static <T> Optional<T> ofNullable(T t6) {
        if (t6 != null) {
            return new Optional<>(t6);
        }
        return f12362b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Optional) {
            return Objects.equals(this.f12363a, ((Optional) obj).f12363a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f12363a);
    }

    public final String toString() {
        Object obj = this.f12363a;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }
}
