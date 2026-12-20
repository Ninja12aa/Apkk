package x2;

/* loaded from: classes.dex */
public class c extends e3.a {

    /* renamed from: v, reason: collision with root package name */
    private final e3.a f35899v;

    /* renamed from: w, reason: collision with root package name */
    private final Runnable f35900w;

    /* renamed from: x, reason: collision with root package name */
    private final Runnable f35901x;

    public c(e3.a aVar, Runnable runnable, Runnable runnable2) {
        super(null);
        this.f35899v = aVar;
        this.f35900w = runnable;
        this.f35901x = runnable2;
    }

    @Override // e3.a
    public boolean W0() {
        return this.f35899v.W0();
    }

    public e3.a g1() {
        return this.f35899v;
    }

    @Override // e3.a
    public String getName() {
        return this.f35899v.getName();
    }

    public Runnable h1() {
        return this.f35901x;
    }

    public Runnable i1() {
        return this.f35900w;
    }
}
