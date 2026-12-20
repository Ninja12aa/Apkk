package androidx.camera.core;

/* JADX INFO: compiled from: CompositionSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f13456d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0.c<Float, Float> f13458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0.c<Float, Float> f13459c;

    /* JADX INFO: compiled from: CompositionSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D0.c<Float, Float> f13460a;

        public b() {
            Float fValueOf = Float.valueOf(1.0f);
            Float fValueOf2 = Float.valueOf(0.0f);
            this.f13460a = new D0.c<>(fValueOf2, fValueOf2);
            new D0.c(fValueOf, fValueOf);
        }
    }

    static {
        b bVar = new b();
        bVar.f13460a = new D0.c<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
        f13456d = new E(1.0f, bVar.f13460a, new D0.c(Float.valueOf(1.0f), Float.valueOf(1.0f)));
    }

    private E(float f10, D0.c<Float, Float> cVar, D0.c<Float, Float> cVar2) {
        this.f13457a = f10;
        this.f13458b = cVar;
        this.f13459c = cVar2;
    }
}
