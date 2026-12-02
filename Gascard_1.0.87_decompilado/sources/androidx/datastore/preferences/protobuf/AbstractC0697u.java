package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0697u {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5969a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f5970b;

    static {
        int[] iArr = new int[F.values().length];
        f5970b = iArr;
        try {
            iArr[F.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5970b[F.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5970b[F.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC0698v.values().length];
        f5969a = iArr2;
        try {
            iArr2[EnumC0698v.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f5969a[EnumC0698v.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f5969a[EnumC0698v.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
