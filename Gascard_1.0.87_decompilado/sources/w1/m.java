package w1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class m {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13929a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f13930b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f13931c;

    static {
        int[] iArr = new int[l.values().length];
        try {
            iArr[l.ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[l.BOOL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[l.INT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f13929a = iArr;
        int[] iArr2 = new int[t.values().length];
        try {
            iArr2[t.APP_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[t.USER_DATA.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f13930b = iArr2;
        int[] iArr3 = new int[b.values().length];
        try {
            iArr3[b.MOBILE_APP_INSTALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[b.CUSTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f13931c = iArr3;
    }
}
