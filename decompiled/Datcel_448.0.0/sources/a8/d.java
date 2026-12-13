package a8;

import a.AbstractC0345a;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public e f8484a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f8485b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8486c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8487d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8488e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8489f;

    /* renamed from: t, reason: collision with root package name */
    public a f8490t;

    /* renamed from: u, reason: collision with root package name */
    public float f8491u;

    /* renamed from: v, reason: collision with root package name */
    public C6.c f8492v;

    /* renamed from: w, reason: collision with root package name */
    public c f8493w;

    private Camera.Size getOptimalPreviewSize() {
        e eVar = this.f8484a;
        Camera.Size size = null;
        if (eVar == null) {
            return null;
        }
        List<Camera.Size> supportedPreviewSizes = eVar.f8494a.getParameters().getSupportedPreviewSizes();
        int width = getWidth();
        int height = getHeight();
        if (AbstractC0345a.l(getContext()) == 1) {
            height = width;
            width = height;
        }
        double d4 = width / height;
        if (supportedPreviewSizes == null) {
            return null;
        }
        double d7 = Double.MAX_VALUE;
        double d9 = Double.MAX_VALUE;
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (Math.abs((size2.width / size2.height) - d4) <= this.f8491u && Math.abs(size2.height - height) < d9) {
                d9 = Math.abs(size2.height - height);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : supportedPreviewSizes) {
                if (Math.abs(size3.height - height) < d7) {
                    size = size3;
                    d7 = Math.abs(size3.height - height);
                }
            }
        }
        return size;
    }

    public final void a() {
        try {
            this.f8484a.f8494a.autoFocus(this.f8493w);
        } catch (RuntimeException unused) {
            this.f8485b.postDelayed(this.f8492v, 1000L);
        }
    }

    public final void b(int i9, int i10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getDisplayOrientation() % 180 != 0) {
            i10 = i9;
            i9 = i10;
        }
        if (this.f8489f) {
            float f9 = i9;
            float width = ((View) getParent()).getWidth() / f9;
            float f10 = i10;
            float height = ((View) getParent()).getHeight() / f10;
            if (width <= height) {
                width = height;
            }
            i9 = Math.round(f9 * width);
            i10 = Math.round(f10 * width);
        }
        layoutParams.width = i9;
        layoutParams.height = i10;
        setLayoutParams(layoutParams);
    }

    public final void c() {
        Camera.Size optimalPreviewSize = getOptimalPreviewSize();
        Camera.Parameters parameters = this.f8484a.f8494a.getParameters();
        parameters.setPreviewSize(optimalPreviewSize.width, optimalPreviewSize.height);
        this.f8484a.f8494a.setParameters(parameters);
        Point point = new Point(getWidth(), getHeight());
        if (getDisplayOrientation() % 180 != 0) {
            point = new Point(point.y, point.x);
        }
        float f9 = optimalPreviewSize.width / optimalPreviewSize.height;
        int i9 = point.x;
        float f10 = i9;
        int i10 = point.y;
        float f11 = i10;
        if (f10 / f11 > f9) {
            b((int) (f11 * f9), i10);
        } else {
            b(i9, (int) (f10 / f9));
        }
    }

    public final void d() {
        if (this.f8484a != null) {
            try {
                this.f8486c = false;
                getHolder().removeCallback(this);
                this.f8484a.f8494a.cancelAutoFocus();
                this.f8484a.f8494a.setOneShotPreviewCallback(null);
                this.f8484a.f8494a.stopPreview();
            } catch (Exception e9) {
                Log.e("CameraPreview", e9.toString(), e9);
            }
        }
    }

    public int getDisplayOrientation() {
        int i9 = 0;
        if (this.f8484a == null) {
            return 0;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i10 = this.f8484a.f8495b;
        if (i10 == -1) {
            Camera.getCameraInfo(0, cameraInfo);
        } else {
            Camera.getCameraInfo(i10, cameraInfo);
        }
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i9 = 90;
            } else if (rotation == 2) {
                i9 = 180;
            } else if (rotation == 3) {
                i9 = 270;
            }
        }
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i9) % 360)) % 360 : ((cameraInfo.orientation - i9) + 360) % 360;
    }

    public void setAspectTolerance(float f9) {
        this.f8491u = f9;
    }

    public void setAutoFocus(boolean z8) {
        if (this.f8484a == null || !this.f8486c || z8 == this.f8487d) {
            return;
        }
        this.f8487d = z8;
        if (!z8) {
            Log.v("CameraPreview", "Cancelling autofocus");
            this.f8484a.f8494a.cancelAutoFocus();
        } else if (!this.f8488e) {
            this.f8485b.postDelayed(this.f8492v, 1000L);
        } else {
            Log.v("CameraPreview", "Starting autofocus");
            a();
        }
    }

    public void setShouldScaleToFill(boolean z8) {
        this.f8489f = z8;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        d();
        if (this.f8484a != null) {
            try {
                getHolder().addCallback(this);
                this.f8486c = true;
                c();
                this.f8484a.f8494a.setPreviewDisplay(getHolder());
                this.f8484a.f8494a.setDisplayOrientation(getDisplayOrientation());
                this.f8484a.f8494a.setOneShotPreviewCallback(this.f8490t);
                this.f8484a.f8494a.startPreview();
                if (this.f8487d) {
                    if (this.f8488e) {
                        a();
                    } else {
                        this.f8485b.postDelayed(this.f8492v, 1000L);
                    }
                }
            } catch (Exception e9) {
                Log.e("CameraPreview", e9.toString(), e9);
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f8488e = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f8488e = false;
        d();
    }
}
