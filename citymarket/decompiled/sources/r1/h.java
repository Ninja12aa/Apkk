package r1;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final a f33225a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.h f33226b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.d f33227c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f33228d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public h(a aVar, q1.h hVar, q1.d dVar, boolean z10) {
        this.f33225a = aVar;
        this.f33226b = hVar;
        this.f33227c = dVar;
        this.f33228d = z10;
    }

    public a a() {
        return this.f33225a;
    }

    public q1.h b() {
        return this.f33226b;
    }

    public q1.d c() {
        return this.f33227c;
    }

    public boolean d() {
        return this.f33228d;
    }
}
