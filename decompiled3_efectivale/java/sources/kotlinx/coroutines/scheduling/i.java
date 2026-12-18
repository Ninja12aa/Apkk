package kotlinx.coroutines.scheduling;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class i implements TaskContext {

    /* renamed from: a, reason: collision with root package name */
    private final int f13488a;

    public i(int i6) {
        this.f13488a = i6;
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public int b() {
        return this.f13488a;
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public void a() {
    }
}
