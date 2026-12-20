package O;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f5356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f5357c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0<f0> f5358a = a0.d(f5356b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    public static class a<T> implements c0.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D0.a<T> f5359a;

        public a(D0.a<T> aVar) {
            this.f5359a = aVar;
        }

        @Override // O.c0.a
        public final void a(T t10) {
            this.f5359a.accept(t10);
        }

        @Override // O.c0.a
        public final void onError(Throwable th) {
            androidx.camera.core.h0.c("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }
    }

    static {
        f0.b bVar = new f0.b();
        bVar.f5349a = true;
        f5356b = new f0(true, bVar.f5350b, bVar.f5351c);
        f5357c = new g0();
    }
}
