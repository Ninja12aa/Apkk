package kotlinx.coroutines.scheduling;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public long f13486b;

    /* renamed from: e, reason: collision with root package name */
    public TaskContext f13487e;

    public h(long j6, TaskContext taskContext) {
        this.f13486b = j6;
        this.f13487e = taskContext;
    }

    public h() {
        this(0L, k.f13495f);
    }
}
