package E;

import com.google.mlkit.vision.common.InputImage;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.CharsKt;

/* JADX INFO: compiled from: StreamFormat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/P;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1359b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1360c = 34;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1361d = 1144402265;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1362e = 1768253795;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1363f = 257;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1364g = 41;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1365h = 42;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1366i = 1212500294;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1367j = 256;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1368k = 4101;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1369l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1370m = 17;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1371n = 37;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1372o = 38;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1373p = 4098;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1374q = 36;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1375r = 32;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1376s = 4;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1377t = InputImage.IMAGE_FORMAT_YV12;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1378u = 540422489;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f1379v = 538982489;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1380w = 54;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1381x = 35;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1382y = 39;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1383z = 40;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f1357A = 20;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f1358B = InputImage.IMAGE_FORMAT_YV12;

    /* JADX INFO: compiled from: StreamFormat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/P$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ P(int i10) {
        this.f1384a = i10;
    }

    public static final /* synthetic */ P a(int i10) {
        return new P(i10);
    }

    public static final boolean b(int i10, int i11) {
        return i10 == i11;
    }

    @NotNull
    public static final String c(int i10) {
        if (b(i10, 0)) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        if (b(i10, f1360c)) {
            return "PRIVATE";
        }
        if (b(i10, f1361d)) {
            return "DEPTH16";
        }
        if (b(i10, f1362e)) {
            return "DEPTH_JPEG";
        }
        if (b(i10, f1363f)) {
            return "DEPTH_POINT_CLOUD";
        }
        if (b(i10, f1364g)) {
            return "FLEX_RGB_888";
        }
        if (b(i10, f1365h)) {
            return "FLEX_RGBA_8888";
        }
        if (b(i10, f1366i)) {
            return "HEIC";
        }
        if (b(i10, f1367j)) {
            return "JPEG";
        }
        if (b(i10, f1368k)) {
            return "JPEG_R";
        }
        if (b(i10, f1369l)) {
            return "NV16";
        }
        if (b(i10, f1370m)) {
            return "NV21";
        }
        if (b(i10, f1371n)) {
            return "RAW10";
        }
        if (b(i10, f1372o)) {
            return "RAW12";
        }
        if (b(i10, f1373p)) {
            return "RAW_DEPTH";
        }
        if (b(i10, f1374q)) {
            return "RAW_PRIVATE";
        }
        if (b(i10, f1375r)) {
            return "RAW_SENSOR";
        }
        if (b(i10, f1376s)) {
            return "RGB_565";
        }
        if (b(i10, f1377t)) {
            return "Y12";
        }
        if (b(i10, f1378u)) {
            return "Y16";
        }
        if (b(i10, f1379v)) {
            return "Y8";
        }
        if (b(i10, f1380w)) {
            return "YCBCR_P010";
        }
        if (b(i10, f1381x)) {
            return "YUV_420_888";
        }
        if (b(i10, f1382y)) {
            return "YUV_422_888";
        }
        if (b(i10, f1383z)) {
            return "YUV_444_888";
        }
        if (b(i10, f1357A)) {
            return "YUY2";
        }
        if (b(i10, f1358B)) {
            return "YV12";
        }
        StringBuilder sb2 = new StringBuilder("UNKNOWN(");
        String string = Integer.toString(i10, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        sb2.append(')');
        return sb2.toString();
    }

    @NotNull
    public static String d(int i10) {
        return "StreamFormat(" + c(i10) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof P) {
            return this.f1384a == ((P) obj).f1384a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1384a);
    }

    @NotNull
    public final String toString() {
        return d(this.f1384a);
    }
}
