package r3;

/* renamed from: r3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701e {

    /* renamed from: c, reason: collision with root package name */
    public static final C1701e f11662c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1701e f11663d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11664a;

    /* renamed from: b, reason: collision with root package name */
    public final RuntimeException f11665b;

    static {
        if (r.f11683V) {
            f11663d = null;
            f11662c = null;
        } else {
            f11663d = new C1701e(false, null);
            f11662c = new C1701e(true, null);
        }
    }

    public C1701e(boolean z2, RuntimeException runtimeException) {
        this.f11664a = z2;
        this.f11665b = runtimeException;
    }
}
