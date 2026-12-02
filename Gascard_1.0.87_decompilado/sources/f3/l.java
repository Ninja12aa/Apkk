package f3;

import q3.EnumC1590j0;
import q3.X0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7458a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f7459b;

    static {
        int[] iArr = new int[EnumC1590j0.values().length];
        f7459b = iArr;
        try {
            iArr[EnumC1590j0.SHA1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7459b[EnumC1590j0.SHA224.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7459b[EnumC1590j0.SHA256.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7459b[EnumC1590j0.SHA384.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7459b[EnumC1590j0.SHA512.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[X0.values().length];
        f7458a = iArr2;
        try {
            iArr2[X0.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7458a[X0.CRUNCHY.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7458a[X0.LEGACY.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7458a[X0.RAW.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
