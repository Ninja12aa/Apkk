package K7;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<T> f4227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f4228b;

    public a(Class<T> cls, T t10) {
        cls.getClass();
        this.f4227a = cls;
        t10.getClass();
        this.f4228b = t10;
    }

    public final String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f4227a, this.f4228b);
    }
}
