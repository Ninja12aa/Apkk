package V4;

import O2.L5;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0638l extends View implements io.flutter.embedding.engine.renderer.o {

    /* renamed from: H, reason: collision with root package name */
    public ImageReader f4724H;

    /* renamed from: L, reason: collision with root package name */
    public Image f4725L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f4726M;

    /* renamed from: Q, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f4727Q;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f4728a0;

    /* renamed from: b0, reason: collision with root package name */
    public final EnumC0637k f4729b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f4730c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0638l(Context context, int i6, int i7, EnumC0637k enumC0637k) {
        super(context, null);
        ImageReader d6 = d(i6, i7);
        this.f4728a0 = false;
        this.f4730c0 = false;
        this.f4724H = d6;
        this.f4729b0 = enumC0637k;
        setAlpha(0.0f);
        this.f4728a0 = L5.a(getContext());
    }

    public static ImageReader d(int i6, int i7) {
        int i8;
        int i9;
        if (i6 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i6 + ", set width=1");
            i8 = 1;
        } else {
            i8 = i6;
        }
        if (i7 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i7 + ", set height=1");
            i9 = 1;
        } else {
            i9 = i7;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return ImageReader.newInstance(i8, i9, 1, 3, 768L);
        }
        return ImageReader.newInstance(i8, i9, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void a() {
        if (!this.f4730c0) {
            return;
        }
        setAlpha(0.0f);
        c();
        this.f4726M = null;
        Image image = this.f4725L;
        if (image != null) {
            image.close();
            this.f4725L = null;
        }
        invalidate();
        this.f4730c0 = false;
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void b(io.flutter.embedding.engine.renderer.l lVar) {
        if (this.f4729b0.ordinal() == 0) {
            Surface surface = this.f4724H.getSurface();
            lVar.f7796c = surface;
            lVar.f7794a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f4727Q = lVar;
        this.f4730c0 = true;
    }

    public final boolean c() {
        if (this.f4730c0) {
            Image acquireLatestImage = this.f4724H.acquireLatestImage();
            if (acquireLatestImage != null) {
                Image image = this.f4725L;
                if (image != null) {
                    image.close();
                    this.f4725L = null;
                }
                this.f4725L = acquireLatestImage;
                invalidate();
            }
            if (acquireLatestImage != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(int i6, int i7) {
        if (this.f4727Q != null) {
            if (i6 == this.f4724H.getWidth() && i7 == this.f4724H.getHeight()) {
                return;
            }
            Image image = this.f4725L;
            if (image != null) {
                image.close();
                this.f4725L = null;
            }
            this.f4724H.close();
            this.f4724H = d(i6, i7);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f4727Q;
    }

    public ImageReader getImageReader() {
        return this.f4724H;
    }

    public Surface getSurface() {
        return this.f4724H.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f4725L;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f4726M = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f4725L.getHeight();
                    Bitmap bitmap = this.f4726M;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f4726M.getHeight() != height) {
                        this.f4726M = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f4726M.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f4726M;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f4728a0) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i7);
            int i9 = 0;
            if (mode2 == 0) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            int max = Math.max(size2, i8);
            if (mode == 0) {
                i9 = 1;
            }
            setMeasuredDimension(Math.max(size, i9), max);
            return;
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        if ((i6 != this.f4724H.getWidth() || i7 != this.f4724H.getHeight()) && this.f4729b0 == EnumC0637k.background && this.f4730c0) {
            e(i6, i7);
            io.flutter.embedding.engine.renderer.l lVar = this.f4727Q;
            Surface surface = this.f4724H.getSurface();
            lVar.f7796c = surface;
            lVar.f7794a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void pause() {
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void resume() {
    }
}
