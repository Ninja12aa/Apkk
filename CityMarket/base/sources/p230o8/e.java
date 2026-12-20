package p230o8;

import java.util.concurrent.Executor;
import p214n8.b;
import p214n8.d;

/* JADX INFO: loaded from: classes.dex */
public class e<TResult> implements b<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<TResult> f33958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f33959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f33960c = new Object();

    public e(Executor executor, d<TResult> dVar) {
        this.f33958a = dVar;
        this.f33959b = executor;
    }

    @Override // p214n8.b
    public final void a(f fVar) {
        if (!fVar.e() || fVar.f33963c) {
            return;
        }
        this.f33959b.execute(new d(this, fVar));
    }
}
