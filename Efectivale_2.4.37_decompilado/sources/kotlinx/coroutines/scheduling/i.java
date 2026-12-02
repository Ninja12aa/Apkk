package kotlinx.coroutines.scheduling;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class i implements TaskContext {

    /* renamed from: a, reason: collision with root package name */
    private final int f13491a;

    public i(int i6) {
        this.f13491a = i6;
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public int b() {
        return this.f13491a;
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public void a() {
    }
}
