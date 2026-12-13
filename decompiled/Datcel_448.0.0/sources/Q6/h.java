package Q6;

import A6.m;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f5488a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f5489b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f5490c = new AtomicBoolean(false);

    public h(ExecutorService executorService) {
        this.f5488a = executorService;
    }

    @Override // Q6.e
    public final void a(c cVar) {
        this.f5489b.add(cVar);
        this.f5488a.execute(new m(this, 20));
    }
}
