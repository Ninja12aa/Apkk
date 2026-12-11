package androidx.concurrent.futures;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f5575b = new d(new c("Failure occurred while trying to finish a future.", 0));

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f5576a;

    public d(Throwable th) {
        this.f5576a = (Throwable) j.checkNotNull(th);
    }
}
