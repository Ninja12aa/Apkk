package E0;

/* renamed from: E0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0040e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1914a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1915b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1916c;

    public C0041f a() {
        if (this.f1914a || !(this.f1915b || this.f1916c)) {
            return new C0041f(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
