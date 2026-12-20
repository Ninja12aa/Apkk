package I8;

import com.huawei.hms.hatool.d0;

/* JADX INFO: renamed from: I8.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0657z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3099a;

    static {
        int[] iArr = new int[d0.values().length];
        f3099a = iArr;
        try {
            iArr[d0.SN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3099a[d0.IMEI.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f3099a[d0.UDID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
