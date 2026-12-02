package kotlin.time;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f13394a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal[] f13395b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i6 = 0; i6 < 4; i6++) {
            threadLocalArr[i6] = new ThreadLocal();
        }
        f13395b = threadLocalArr;
    }

    public static final boolean a() {
        return f13394a;
    }
}
