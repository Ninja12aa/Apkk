package R;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements a<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p301t.a f6423a;

    public f(p301t.a aVar) {
        this.f6423a = aVar;
    }

    @Override // R.a, p301t.a
    public final ListenableFuture<Object> apply(Object obj) {
        return g.c(this.f6423a.apply(obj));
    }
}
