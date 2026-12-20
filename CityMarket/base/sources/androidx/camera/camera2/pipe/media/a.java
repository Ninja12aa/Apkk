package androidx.camera.camera2.pipe.media;

import E.P;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.os.Build;
import androidx.camera.camera2.pipe.compat.C1403w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;

/* JADX INFO: compiled from: AndroidImage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/media/a;", "Landroidx/camera/camera2/pipe/media/o;", "Landroid/media/Image;", "image", "<init>", "(Landroid/media/Image;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Image f13308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13312e;

    public a(@NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.f13308a = image;
        this.f13309b = image.getFormat();
        this.f13310c = image.getWidth();
        this.f13311d = image.getHeight();
        this.f13312e = image.getTimestamp();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13308a.close();
    }

    @Override // androidx.camera.camera2.pipe.media.o
    /* JADX INFO: renamed from: getTimestamp, reason: from getter */
    public final long getF13312e() {
        return this.f13312e;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.media.Image, java.lang.Object] */
    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        K k10 = J.f31221a;
        boolean zA = Intrinsics.a(type, k10.b(Image.class));
        ?? image = (T) this.f13308a;
        if (zA) {
            Intrinsics.d(image, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.media.AndroidImage.unwrapAs");
            return image;
        }
        if (Build.VERSION.SDK_INT > 27) {
            int i10 = C1403w.f13083a;
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.a(type, k10.b(HardwareBuffer.class))) {
                return (T) image.getHardwareBuffer();
            }
        }
        return null;
    }

    @NotNull
    public final String toString() {
        return "Image-" + P.c(this.f13309b) + "-w" + this.f13310c + 'h' + this.f13311d + "-t" + this.f13312e;
    }
}
