package E;

import android.graphics.ColorSpace;
import android.os.Build;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraColorSpace.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"LE/i;", "", "a", "colorSpaceName", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0568i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f1399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f1400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f1401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f1402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f1403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f1404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f1405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f1406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f1407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f1408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f1409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f1410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String f1411n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final String f1412o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String f1413p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f1414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f1415r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final String f1416s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final String f1417t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1418a;

    /* JADX INFO: renamed from: E.i$a */
    /* JADX INFO: compiled from: CameraColorSpace.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LE/i$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f1399b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        f1400c = "SRGB";
        f1401d = "LINEAR_SRGB";
        f1402e = "EXTENDED_SRGB";
        f1403f = "LINEAR_EXTENDED_SRGB";
        f1404g = "BT709";
        f1405h = "BT2020";
        f1406i = "DCI_P3";
        f1407j = "DISPLAY_P3";
        f1408k = "NTSC_1953";
        f1409l = "SMPTE_C";
        f1410m = "ADOBE_RGB";
        f1411n = "PRO_PHOTO_RGB";
        f1412o = "ACES";
        f1413p = "ACESCG";
        f1414q = "CIE_XYZ";
        f1415r = "CIE_LAB";
        f1416s = "BT2020_HLG";
        f1417t = "BT2020_PQ";
    }

    @Nullable
    public static final ColorSpace.Named a(String str) {
        if (Intrinsics.a(str, f1399b)) {
            return null;
        }
        if (Intrinsics.a(str, f1400c)) {
            return ColorSpace.Named.SRGB;
        }
        if (Intrinsics.a(str, f1401d)) {
            return ColorSpace.Named.LINEAR_SRGB;
        }
        if (Intrinsics.a(str, f1402e)) {
            return ColorSpace.Named.EXTENDED_SRGB;
        }
        if (Intrinsics.a(str, f1403f)) {
            return ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        }
        if (Intrinsics.a(str, f1404g)) {
            return ColorSpace.Named.BT709;
        }
        if (Intrinsics.a(str, f1405h)) {
            return ColorSpace.Named.BT2020;
        }
        if (Intrinsics.a(str, f1406i)) {
            return ColorSpace.Named.DCI_P3;
        }
        if (Intrinsics.a(str, f1407j)) {
            return ColorSpace.Named.DISPLAY_P3;
        }
        if (Intrinsics.a(str, f1408k)) {
            return ColorSpace.Named.NTSC_1953;
        }
        if (Intrinsics.a(str, f1409l)) {
            return ColorSpace.Named.SMPTE_C;
        }
        if (Intrinsics.a(str, f1410m)) {
            return ColorSpace.Named.ADOBE_RGB;
        }
        if (Intrinsics.a(str, f1411n)) {
            return ColorSpace.Named.PRO_PHOTO_RGB;
        }
        if (Intrinsics.a(str, f1412o)) {
            return ColorSpace.Named.ACES;
        }
        if (Intrinsics.a(str, f1413p)) {
            return ColorSpace.Named.ACESCG;
        }
        if (Intrinsics.a(str, f1414q)) {
            return ColorSpace.Named.CIE_XYZ;
        }
        if (Intrinsics.a(str, f1415r)) {
            return ColorSpace.Named.CIE_LAB;
        }
        if (Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (Intrinsics.a(str, f1416s)) {
            return ColorSpace.Named.BT2020_HLG;
        }
        if (Intrinsics.a(str, f1417t)) {
            return ColorSpace.Named.BT2020_PQ;
        }
        return null;
    }

    public static String b(String str) {
        return Dc.a.j(')', "CameraColorSpace(colorSpaceName=", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0568i) {
            return Intrinsics.a(this.f1418a, ((C0568i) obj).f1418a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1418a.hashCode();
    }

    public final String toString() {
        return b(this.f1418a);
    }
}
