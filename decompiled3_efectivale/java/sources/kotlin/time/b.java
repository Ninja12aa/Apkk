package kotlin.time;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f13391a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal[] f13392b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i6 = 0; i6 < 4; i6++) {
            threadLocalArr[i6] = new ThreadLocal();
        }
        f13392b = threadLocalArr;
    }

    public static final boolean a() {
        return f13391a;
    }
}
