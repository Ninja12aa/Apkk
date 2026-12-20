package androidx.camera.camera2.compat.quirk;

import O.e0;
import android.annotation.SuppressLint;
import android.os.Build;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: CloseCameraDeviceOnCameraGraphCloseQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/compat/quirk/CloseCameraDeviceOnCameraGraphCloseQuirk;", "LO/e0;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class CloseCameraDeviceOnCameraGraphCloseQuirk implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f11602b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f11603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f11604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f11605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f11606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f11607g;

    /* JADX INFO: compiled from: CloseCameraDeviceOnCameraGraphCloseQuirk.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/compat/quirk/CloseCameraDeviceOnCameraGraphCloseQuirk$a;", "", "<init>", "()V", "", "isSamsungExynos7570Device", "Z", "isSamsungExynos7870Device", "isXiaomiProblematicDevice", "isSonyProblematicDevice", "isSamsungProblematicDevice", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[EDGE_INSN: B:21:0x0091->B:22:0x0092 BREAK  A[LOOP:0: B:16:0x0078->B:33:?]] */
    /* JADX WARN: Code duplicated, block: B:7:0x004b  */
    static {
        boolean z10;
        boolean z11;
        int i10;
        String str = Build.HARDWARE;
        f11603c = Intrinsics.a(str, "samsungexynos7570");
        f11604d = Intrinsics.a(str, "samsungexynos7870");
        p396z.a.f38129a.getClass();
        boolean z12 = false;
        if (p396z.a.a("Xiaomi")) {
            String DEVICE = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            String lowerCase = DEVICE.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (C2978n.q(new String[]{"aurora", "houji"}, lowerCase)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f11605e = z10;
        if (!p396z.a.a("Sony")) {
            z11 = false;
            break;
        }
        List listG = p.g("XQ-DQ", "SO", "A301SO");
        if (!(listG instanceof Collection) || !listG.isEmpty()) {
            Iterator it = listG.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                String str2 = (String) it.next();
                String DEVICE2 = Build.DEVICE;
                Intrinsics.checkNotNullExpressionValue(DEVICE2, "DEVICE");
                if (n.q(DEVICE2, str2, true)) {
                    z11 = true;
                    break;
                }
            }
        } else {
            z11 = false;
            break;
        }
        f11606f = z11;
        p396z.a.f38129a.getClass();
        if (p396z.a.a("Samsung") && (i10 = Build.VERSION.SDK_INT) >= 31 && i10 <= 34) {
            z12 = true;
        }
        f11607g = z12;
    }
}
