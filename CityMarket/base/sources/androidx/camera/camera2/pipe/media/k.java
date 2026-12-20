package androidx.camera.camera2.pipe.media;

import E.D;
import E.H;
import G.y;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.A;
import androidx.camera.camera2.pipe.compat.C1405x;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageReaderImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/media/k;", "Landroidx/camera/camera2/pipe/media/n;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/h$e;", "cameraPipeConfig", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/h$e;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final y f13339a;

    public k(@NotNull y threads, @NotNull androidx.camera.camera2.pipe.h.e cameraPipeConfig) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipeConfig, "cameraPipeConfig");
        this.f13339a = threads;
        cameraPipeConfig.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
    @Override // androidx.camera.camera2.pipe.media.n
    @NotNull
    public final ImageReaderImageSource a(@NotNull androidx.camera.camera2.pipe.k cameraStream, @NotNull D imageSourceConfig) {
        ImageReader imageReaderNewInstance;
        int i10;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(cameraStream, "cameraStream");
        Intrinsics.checkNotNullParameter(imageSourceConfig, "imageSourceConfig");
        int i13 = imageSourceConfig.f1326a;
        Intrinsics.checkNotNullParameter(cameraStream, "cameraStream");
        List<androidx.camera.camera2.pipe.s> list = cameraStream.f13290b;
        if (list.isEmpty()) {
            throw new IllegalArgumentException((cameraStream + " must have outputs.").toString());
        }
        if (i13 <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("Capacity (", i13, ") must be > 0").toString());
        }
        if (i13 > 52) {
            throw new IllegalArgumentException("Capacity for creating new ImageReaderImageSources is restricted to 52. Android has undocumented internal limits that can vary per device.");
        }
        int i14 = i13 + 2;
        int size = list.size();
        y yVar = this.f13339a;
        Long l9 = imageSourceConfig.f1327b;
        Integer num = imageSourceConfig.f1328c;
        Integer num2 = imageSourceConfig.f1329d;
        if (size != 1) {
            int i15 = Build.VERSION.SDK_INT;
            if (i15 < 31) {
                throw new IllegalStateException("Failed to create an ImageSource for " + cameraStream + '!');
            }
            if (l9 == null || i15 < 36) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Ignoring usageFlags (" + l9 + ") for " + cameraStream + ". MultiResolutionImageReader does not support setting usage flags.");
                }
                l9 = null;
            }
            if (num != null) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Ignoring DataSpace (" + num.intValue() + ") for " + cameraStream + ". MultiResolutionImageReader does not support setting the default DataSpace.");
                }
            }
            if (num2 != null) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Ignoring HardwareBufferFormat (" + num2.intValue() + ") for " + cameraStream + ". MultiResolutionImageReader does not support setting the default HardwareBufferFormat.");
                }
            }
            e.a aVar = e.f13326k;
            Executor executor = yVar.f2396g;
            aVar.getClass();
            e imageReader = e.a.a(cameraStream, i13, executor, l9);
            ImageReaderImageSource.f13294h.getClass();
            Intrinsics.checkNotNullParameter(imageReader, "imageReader");
            return new ImageReaderImageSource(imageReader, imageReader.f13329c - 2);
        }
        androidx.camera.camera2.pipe.s sVar = (androidx.camera.camera2.pipe.s) CollectionsKt.Z(list);
        Handler handler = yVar.a();
        b.a aVar2 = b.f13313i;
        int width = sVar.getF2715b().getWidth();
        int height = sVar.getF2715b().getHeight();
        int f2716c = sVar.getF2716c();
        int f2714a = sVar.getF2714a();
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (width <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("Width (", width, ") must be > 0").toString());
        }
        if (height <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("Height (", height, ") must be > 0").toString());
        }
        if (i14 <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("Capacity (", i14, ") must be > 0").toString());
        }
        if (i14 > 54) {
            throw new IllegalArgumentException("Capacity for creating new ImageSources is restricted to 54. Android has undocumented internal limits that are different depending on which device the ImageReader is created on.");
        }
        if (l9 != null && (i12 = Build.VERSION.SDK_INT) < 29) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring ImageReader usage (" + l9.longValue() + ") for " + ((Object) H.b(f2714a)) + ". Android " + i12 + " does not support creating ImageReaders with usage flags. This may lead to unexpected behaviors.");
            }
        }
        if (num != null && (i11 = Build.VERSION.SDK_INT) < 33) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring defaultDataSpace (" + num.intValue() + ") for " + ((Object) H.b(f2714a)) + ". Android " + i11 + " does not support creating ImageReaders with defaultDataSpace. This may lead to unexpected behaviors.");
            }
        }
        if (num2 != null && (i10 = Build.VERSION.SDK_INT) < 33) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Ignoring defaultHardwareBufferFormat (" + num2.intValue() + ") for " + ((Object) H.b(f2714a)) + ". Android " + i10 + " does not support creating ImageReaders with defaultHardwareBufferFormat. This may lead to unexpected behaviors.");
            }
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 33) {
            A a10 = A.f12482a;
            ImageReader.Builder builderE = C.c.e(width, height);
            builderE.setImageFormat(f2716c);
            builderE.setMaxImages(i14);
            if (l9 != null) {
                builderE.setUsage(l9.longValue());
            }
            if (num != null) {
                builderE.setDefaultDataSpace(num.intValue());
            }
            if (num2 != null) {
                builderE.setDefaultHardwareBufferFormat(num2.intValue());
            }
            imageReaderNewInstance = builderE.build();
            Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "build(...)");
        } else if (i16 < 29) {
            imageReaderNewInstance = ImageReader.newInstance(width, height, f2716c, i14);
            Intrinsics.c(imageReaderNewInstance);
        } else if (l9 != null) {
            long jLongValue = l9.longValue();
            int i17 = C1405x.f13096a;
            imageReaderNewInstance = ImageReader.newInstance(width, height, f2716c, i14, jLongValue);
            Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        } else {
            imageReaderNewInstance = ImageReader.newInstance(width, height, f2716c, i14);
            Intrinsics.c(imageReaderNewInstance);
        }
        b imageReader2 = new b(imageReaderNewInstance, i14, cameraStream.f13289a, f2714a, null);
        imageReaderNewInstance.setOnImageAvailableListener(imageReader2, handler);
        ImageReaderImageSource.f13294h.getClass();
        Intrinsics.checkNotNullParameter(imageReader2, "imageReader");
        return new ImageReaderImageSource(imageReader2, imageReader2.f13315b - 2);
    }
}
