package androidx.camera.camera2.pipe.media;

import E.F;
import E.P;
import E.U;
import android.media.ImageWriter;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.compat.C1405x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: AndroidImageWriter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/media/c;", "", "Landroid/media/ImageWriter$OnImageReleasedListener;", "Landroid/media/ImageWriter;", "imageWriter", "LE/F;", "inputStreamId", "<init>", "(Landroid/media/ImageWriter;I)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements U, AutoCloseable, ImageWriter.OnImageReleasedListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f13322d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageWriter f13323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.e<p> f13325c;

    /* JADX INFO: compiled from: AndroidImageWriter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/media/c$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static c a(@NotNull Surface surface, int i10, int i11, @Nullable P p10, @NotNull Handler handler) {
            ImageWriter imageWriterNewInstance;
            Intrinsics.checkNotNullParameter(surface, "surface");
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (i11 <= 0) {
                throw new IllegalArgumentException(p183l7.i.h("Max images (", i11, ") must be > 0").toString());
            }
            if (i11 > 54) {
                throw new IllegalArgumentException("Max images for ImageWriters is restricted to 54 to prevent overloading downstream consumer components.");
            }
            int i12 = Build.VERSION.SDK_INT;
            int i13 = p10.f1384a;
            if (i12 >= 29) {
                int i14 = C1405x.f13096a;
                Intrinsics.checkNotNullParameter(surface, "surface");
                imageWriterNewInstance = ImageWriter.newInstance(surface, i11, i13);
                Intrinsics.checkNotNullExpressionValue(imageWriterNewInstance, "newInstance(...)");
            } else {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Ignoring format (" + ((Object) P.d(i13)) + ") for " + ((Object) F.a(i10)) + ". Android " + i12 + " does not support creating ImageWriters with formats. This may lead to unexpected behaviors.");
                }
                imageWriterNewInstance = ImageWriter.newInstance(surface, i11);
                Intrinsics.c(imageWriterNewInstance);
            }
            c cVar = new c(imageWriterNewInstance, i10, null);
            imageWriterNewInstance.setOnImageReleasedListener(cVar, handler);
            return cVar;
        }
    }

    private c(ImageWriter imageWriter, int i10) {
        this.f13323a = imageWriter;
        this.f13324b = i10;
        this.f13325c = p300se.b.d(null);
        imageWriter.getMaxImages();
        imageWriter.getFormat();
    }

    public /* synthetic */ c(ImageWriter imageWriter, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageWriter, i10);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13323a.close();
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.a(type, J.f31221a.b(ImageWriter.class))) {
            return (T) this.f13323a;
        }
        return null;
    }

    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(@Nullable ImageWriter imageWriter) {
        p pVar = this.f13325c.value;
        if (pVar != null) {
            pVar.a();
        }
    }

    @NotNull
    public final String toString() {
        return "ImageWriter-" + P.c(this.f13323a.getFormat()) + '-' + ((Object) F.a(this.f13324b));
    }
}
