package X4;

import B.RunnableC0035x;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements d {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f5193a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f5194b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f5195c = new AtomicBoolean(false);

    public g(ExecutorService executorService) {
        this.f5193a = executorService;
    }

    @Override // X4.d
    public final void a(RunnableC0035x runnableC0035x) {
        this.f5194b.add(runnableC0035x);
        this.f5193a.execute(new A.d(28, this));
    }
}
