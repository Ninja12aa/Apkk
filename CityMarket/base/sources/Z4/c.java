package Z4;

import android.content.Context;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f10213a;

    static {
        new c(null);
    }

    private c(T t10) {
        this.f10213a = t10;
    }

    public static c a(Context context) {
        if (context != null) {
            return new c(context);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // Yc.a
    public final T get() {
        return this.f10213a;
    }
}
