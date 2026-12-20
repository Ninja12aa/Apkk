package A;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.h0;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.ArrayAsCollection;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutputSizesCorrector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LA/A;", "", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "streamConfigurationMap", "<init>", "(Landroidx/camera/camera2/pipe/g;Landroid/hardware/camera2/params/StreamConfigurationMap;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.g f1a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ExcludedSupportedSizesQuirk f2b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ExtraSupportedOutputSizeQuirk f3c;

    public A(@Nullable androidx.camera.camera2.pipe.g gVar, @Nullable StreamConfigurationMap streamConfigurationMap) {
        this.f1a = gVar;
        p396z.c.f38130a.getClass();
        this.f2b = (ExcludedSupportedSizesQuirk) p396z.c.a(ExcludedSupportedSizesQuirk.class);
        this.f3c = (ExtraSupportedOutputSizeQuirk) p396z.c.a(ExtraSupportedOutputSizeQuirk.class);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0229  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ec  */
    @NotNull
    public final Size[] a(@NotNull Size[] sizes, int i10) {
        Collection<?> collectionG;
        Size[] sizeArr;
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(sizes, "<this>");
        Intrinsics.checkNotNullParameter(sizes, "<this>");
        ArrayList arrayList = new ArrayList(new ArrayAsCollection(sizes, false));
        if (this.f3c != null) {
            if (i10 == 34) {
                ExtraSupportedOutputSizeQuirk.f11621b.getClass();
                p396z.a.f38129a.getClass();
                if (p396z.a.a("Motorola") && "moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                    sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                } else {
                    sizeArr = new Size[0];
                }
            } else {
                sizeArr = new Size[0];
            }
            if (sizeArr.length != 0) {
                p174kotlin.collections.u.r(arrayList, sizeArr);
            }
        }
        androidx.camera.camera2.pipe.g gVar = this.f1a;
        if (gVar != null && this.f2b != null) {
            String cameraId = gVar.getF12756a();
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            ExcludedSupportedSizesQuirk.f11617b.getClass();
            p396z.a aVar = p396z.a.f38129a;
            aVar.getClass();
            if (p396z.a.a("OnePlus") && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                collectionG = (Intrinsics.a(cameraId, "0") && i10 == 256) ? p174kotlin.collections.p.g(new Size(4160, 3120), new Size(4000, 3000)) : EmptyList.f31207a;
            } else {
                aVar.getClass();
                if (p396z.a.a("OnePlus") && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                    collectionG = (Intrinsics.a(cameraId, "0") && i10 == 256) ? p174kotlin.collections.p.g(new Size(4160, 3120), new Size(4000, 3000)) : EmptyList.f31207a;
                } else {
                    aVar.getClass();
                    if (p396z.a.a("Huawei") && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                        collectionG = (Intrinsics.a(cameraId, "0") && (i10 == 34 || i10 == 35)) ? p174kotlin.collections.p.g(new Size(720, 720), new Size(400, 400)) : EmptyList.f31207a;
                    } else if (ExcludedSupportedSizesQuirk.a.d()) {
                        if (Intrinsics.a(cameraId, "0")) {
                            if (i10 == 34) {
                                collectionG = p174kotlin.collections.p.g(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            } else if (i10 == 35) {
                                collectionG = p174kotlin.collections.p.g(new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            } else {
                                collectionG = EmptyList.f31207a;
                            }
                        } else if (Intrinsics.a(cameraId, "1") && (i10 == 34 || i10 == 35)) {
                            collectionG = p174kotlin.collections.p.g(new Size(3264, 2448), new Size(3264, 1836), new Size(2448, 2448), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                        } else {
                            collectionG = EmptyList.f31207a;
                        }
                    } else if (!ExcludedSupportedSizesQuirk.a.c()) {
                        aVar.getClass();
                        if (p396z.a.a("Redmi") && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                            collectionG = (Intrinsics.a(cameraId, "0") && i10 == 256) ? C2979o.c(new Size(9280, 6944)) : EmptyList.f31207a;
                        } else if (ExcludedSupportedSizesQuirk.a.b()) {
                            collectionG = i10 == 35 ? p174kotlin.collections.p.g(new Size(3840, 2160), new Size(3264, 2448), new Size(3200, 2400), new Size(2688, 1512), new Size(2592, 1944), new Size(2592, 1940), new Size(1920, 1440)) : EmptyList.f31207a;
                        } else if (ExcludedSupportedSizesQuirk.a.a()) {
                            collectionG = i10 == 35 ? p174kotlin.collections.p.g(new Size(4032, 3024), new Size(4000, 3000), new Size(3264, 2448), new Size(3200, 2400), new Size(3024, 3024), new Size(2976, 2976), new Size(2448, 2448)) : EmptyList.f31207a;
                        } else if (ExcludedSupportedSizesQuirk.a.e()) {
                            collectionG = (Intrinsics.a(cameraId, "1") && i10 == 35) ? p174kotlin.collections.p.g(new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720), new Size(1920, 1080), new Size(2304, 1296), new Size(640, 360), new Size(177, 144), new Size(2336, 1080), new Size(2400, 1080), new Size(1920, 824), new Size(1088, 1088), new Size(1728, 1728), new Size(2736, 2736), new Size(1824, 712)) : EmptyList.f31207a;
                        } else {
                            h0.f("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                            collectionG = EmptyList.f31207a;
                        }
                    } else if (Intrinsics.a(cameraId, "0")) {
                        if (i10 == 34) {
                            collectionG = p174kotlin.collections.p.g(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                        } else if (i10 == 35) {
                            collectionG = p174kotlin.collections.p.g(new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                        } else {
                            collectionG = EmptyList.f31207a;
                        }
                    } else if (Intrinsics.a(cameraId, "1") && (i10 == 34 || i10 == 35)) {
                        collectionG = p174kotlin.collections.p.g(new Size(2576, 1932), new Size(2560, 1440), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    } else {
                        collectionG = EmptyList.f31207a;
                    }
                }
            }
            Collection<?> collection = collectionG;
            if (!collection.isEmpty()) {
                arrayList.removeAll(collection);
            }
        }
        if (arrayList.isEmpty()) {
            h0.f("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
