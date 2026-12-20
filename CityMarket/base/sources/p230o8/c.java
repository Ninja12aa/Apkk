package p230o8;

import java.util.concurrent.Executor;
import p214n8.b;

/* JADX INFO: loaded from: classes.dex */
public class c<TResult> implements b<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p214n8.c f33953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f33954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f33955c = new Object();

    public c(Executor executor, p214n8.c cVar) {
        this.f33953a = cVar;
        this.f33954b = executor;
    }

    @Override // p214n8.b
    public final void a(f fVar) {
        if (fVar.e() || fVar.f33963c) {
            return;
        }
        this.f33954b.execute(new b(this, fVar));
    }
}
