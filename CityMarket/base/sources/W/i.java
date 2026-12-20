package W;

import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: classes.dex */
public class i<T> implements D0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D0.a<T> f8650a;

    @Override // D0.a
    public final void accept(T t10) {
        Intrinsics.d(this.f8650a, "Listener is not set.");
        this.f8650a.accept(t10);
    }
}
