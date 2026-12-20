package Fc;

import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: Notification.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j<Object> f2292b = new j<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2293a;

    private j(Object obj) {
        this.f2293a = obj;
    }

    public static <T> j<T> a(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "error is null");
        return new j<>(NotificationLite.error(th));
    }

    public static <T> j<T> b(T t10) {
        io.reactivex.internal.functions.a.b(t10, "value is null");
        return new j<>(t10);
    }

    public final Throwable c() {
        Object obj = this.f2293a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public final boolean d() {
        Object obj = this.f2293a;
        return (obj == null || NotificationLite.isError(obj)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return io.reactivex.internal.functions.a.a(this.f2293a, ((j) obj).f2293a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f2293a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.f2293a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + obj + "]";
    }
}
