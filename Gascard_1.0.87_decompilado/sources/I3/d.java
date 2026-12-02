package I3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1482a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1483b;

    static {
        int[] iArr = new int[K3.f.values().length];
        f1483b = iArr;
        try {
            iArr[K3.f.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1483b[K3.f.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1483b[K3.f.AUTH_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[K3.d.values().length];
        f1482a = iArr2;
        try {
            iArr2[K3.d.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f1482a[K3.d.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
