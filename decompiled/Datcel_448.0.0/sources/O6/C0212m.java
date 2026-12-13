package O6;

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

/* renamed from: O6.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0212m extends View implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a, reason: collision with root package name */
    public ImageReader f5118a;

    /* renamed from: b, reason: collision with root package name */
    public Image f5119b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f5120c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f5121d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5122e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5123f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5124t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0212m(Context context, int i9, int i10, int i11) {
        super(context, null);
        ImageReader f9 = f(i9, i10);
        this.f5122e = false;
        this.f5124t = false;
        this.f5118a = f9;
        this.f5123f = i11;
        setAlpha(0.0f);
        this.f5122e = B2.x.q(getContext());
    }

    public static ImageReader f(int i9, int i10) {
        ImageReader newInstance;
        if (i9 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i9 + ", set width=1");
            i9 = 1;
        }
        if (i10 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i10 + ", set height=1");
            i10 = 1;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return ImageReader.newInstance(i9, i10, 1, 3);
        }
        newInstance = ImageReader.newInstance(i9, i10, 1, 3, 768L);
        return newInstance;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f5124t) {
            setAlpha(0.0f);
            e();
            this.f5120c = null;
            Image image = this.f5119b;
            if (image != null) {
                image.close();
                this.f5119b = null;
            }
            invalidate();
            this.f5124t = false;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c(io.flutter.embedding.engine.renderer.j jVar) {
        if (B.j.d(this.f5123f) == 0) {
            Surface surface = this.f5118a.getSurface();
            jVar.f12696c = surface;
            jVar.f12694a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f5121d = jVar;
        this.f5124t = true;
    }

    public final boolean e() {
        if (!this.f5124t) {
            return false;
        }
        Image acquireLatestImage = this.f5118a.acquireLatestImage();
        if (acquireLatestImage != null) {
            Image image = this.f5119b;
            if (image != null) {
                image.close();
                this.f5119b = null;
            }
            this.f5119b = acquireLatestImage;
            invalidate();
        }
        return acquireLatestImage != null;
    }

    public final void g(int i9, int i10) {
        if (this.f5121d == null) {
            return;
        }
        if (i9 == this.f5118a.getWidth() && i10 == this.f5118a.getHeight()) {
            return;
        }
        Image image = this.f5119b;
        if (image != null) {
            image.close();
            this.f5119b = null;
        }
        this.f5118a.close();
        this.f5118a = f(i9, i10);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f5121d;
    }

    public ImageReader getImageReader() {
        return this.f5118a;
    }

    public Surface getSurface() {
        return this.f5118a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        HardwareBuffer hardwareBuffer;
        ColorSpace colorSpace;
        Bitmap wrapHardwareBuffer;
        ColorSpace.Named unused;
        super.onDraw(canvas);
        Image image = this.f5119b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                hardwareBuffer = image.getHardwareBuffer();
                unused = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
                this.f5120c = wrapHardwareBuffer;
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f5119b.getHeight();
                    Bitmap bitmap = this.f5120c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f5120c.getHeight() != height) {
                        this.f5120c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f5120c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f5120c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (!this.f5122e) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i9), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i10), View.MeasureSpec.getMode(i10) == 0 ? 1 : 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        if (!(i9 == this.f5118a.getWidth() && i10 == this.f5118a.getHeight()) && this.f5123f == 1 && this.f5124t) {
            g(i9, i10);
            io.flutter.embedding.engine.renderer.j jVar = this.f5121d;
            Surface surface = this.f5118a.getSurface();
            jVar.f12696c = surface;
            jVar.f12694a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
    }
}
