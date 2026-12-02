package kotlinx.coroutines.scheduling;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public long f13489b;

    /* renamed from: e, reason: collision with root package name */
    public TaskContext f13490e;

    public h(long j6, TaskContext taskContext) {
        this.f13489b = j6;
        this.f13490e = taskContext;
    }

    public h() {
        this(0L, k.f13498f);
    }
}
