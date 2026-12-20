package p008a8;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f10602a;

    static {
        new c(null);
    }

    private c(T t10) {
        this.f10602a = t10;
    }

    public static c a(Object obj) {
        if (obj != null) {
            return new c(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // Yc.a
    public final T get() {
        return this.f10602a;
    }
}
