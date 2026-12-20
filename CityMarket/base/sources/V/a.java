package V;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<T> f8407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b<T> f8409d;

    public a(int i10) {
        this(i10, null);
    }

    public a(int i10, b<T> bVar) {
        this.f8408c = new Object();
        this.f8406a = i10;
        this.f8407b = new ArrayDeque<>(i10);
        this.f8409d = bVar;
    }

    public final T a() {
        T tRemoveLast;
        synchronized (this.f8408c) {
            tRemoveLast = this.f8407b.removeLast();
        }
        return tRemoveLast;
    }
}
