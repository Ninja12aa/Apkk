package n1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class k {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12127a;

    static {
        int[] iArr = new int[g.values().length];
        f12127a = iArr;
        try {
            iArr[g.lowest.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12127a[g.low.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12127a[g.high.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f12127a[g.best.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f12127a[g.bestForNavigation.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f12127a[g.medium.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
