package androidx.camera.camera2.pipe.media;

import E.H;
import E.P;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.pipe.compat.C1403w;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.text.CharsKt;

/* JADX INFO: compiled from: AndroidImageReaders.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\rB)\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/media/b;", "Landroidx/camera/camera2/pipe/media/l;", "Landroid/media/ImageReader$OnImageAvailableListener;", "Landroid/media/ImageReader;", "imageReader", "", "capacity", "LE/Q;", "streamId", "LE/H;", "outputId", "<init>", "(Landroid/media/ImageReader;III)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements l, ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f13313i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageReader f13314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Set<H> f13318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Surface f13319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.e f13320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p300se.e f13321h;

    /* JADX INFO: compiled from: AndroidImageReaders.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/media/b$a;", "", "<init>", "()V", "", "IMAGEREADER_MAX_CAPACITY", "I", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private b(ImageReader imageReader, int i10, int i11, int i12) {
        this.f13314a = imageReader;
        this.f13315b = i10;
        this.f13316c = i11;
        this.f13317d = i12;
        this.f13318e = M.b(H.a(i12));
        Surface surface = imageReader.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        this.f13319f = surface;
        this.f13320g = p300se.b.d(null);
        this.f13321h = p300se.b.d(null);
    }

    public /* synthetic */ b(ImageReader imageReader, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageReader, i10, i11, i12);
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void N0(@Nullable j jVar) {
        this.f13321h.c(jVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13314a.close();
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void flush() {
        ImageReader imageReader = this.f13314a;
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            imageAcquireLatestImage.close();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int i10 = C1403w.f13083a;
            Intrinsics.checkNotNullParameter(imageReader, "imageReader");
            imageReader.discardFreeBuffers();
        }
    }

    @Override // androidx.camera.camera2.pipe.media.l
    @NotNull
    /* JADX INFO: renamed from: getSurface, reason: from getter */
    public final Surface getF13319f() {
        return this.f13319f;
    }

    @Override // androidx.camera.camera2.pipe.media.l
    public final void h0(@Nullable ImageReaderImageSource.a aVar) {
        this.f13320g.c(aVar);
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.a(type, J.f31221a.b(ImageReader.class))) {
            return (T) this.f13314a;
        }
        return null;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(@Nullable ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader != null ? imageReader.acquireNextImage() : null;
        if (imageAcquireNextImage != null) {
            l.b bVar = (l.b) this.f13320g.value;
            if (bVar == null) {
                imageAcquireNextImage.close();
                return;
            }
            l.a aVar = (l.a) this.f13321h.value;
            if (aVar != null) {
                aVar.a(imageAcquireNextImage.getTimestamp(), this.f13318e);
            }
            bVar.a(this.f13316c, this.f13317d, new androidx.camera.camera2.pipe.media.a(imageAcquireNextImage));
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageReader@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        sb2.append('-');
        ImageReader imageReader = this.f13314a;
        sb2.append(P.c(imageReader.getImageFormat()));
        sb2.append("-w");
        sb2.append(imageReader.getWidth());
        sb2.append('h');
        sb2.append(imageReader.getHeight());
        return sb2.toString();
    }
}
