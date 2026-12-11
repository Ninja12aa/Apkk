package androidx.concurrent.futures;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final i f5588c = new i();

    /* renamed from: a, reason: collision with root package name */
    public volatile Thread f5589a;

    /* renamed from: b, reason: collision with root package name */
    public volatile i f5590b;

    public i() {
        j.ATOMIC_HELPER.e(this, Thread.currentThread());
    }
}
