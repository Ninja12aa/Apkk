package a8;

import P7.i;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public abstract class a extends FrameLayout implements Camera.PreviewCallback {

    /* renamed from: A, reason: collision with root package name */
    public int f8464A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8465B;

    /* renamed from: C, reason: collision with root package name */
    public int f8466C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f8467D;

    /* renamed from: E, reason: collision with root package name */
    public float f8468E;

    /* renamed from: a, reason: collision with root package name */
    public e f8469a;

    /* renamed from: b, reason: collision with root package name */
    public d f8470b;

    /* renamed from: c, reason: collision with root package name */
    public g f8471c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f8472d;

    /* renamed from: e, reason: collision with root package name */
    public b f8473e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f8474f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8475t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8476u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8477v;

    /* renamed from: w, reason: collision with root package name */
    public int f8478w;

    /* renamed from: x, reason: collision with root package name */
    public int f8479x;

    /* renamed from: y, reason: collision with root package name */
    public int f8480y;

    /* renamed from: z, reason: collision with root package name */
    public int f8481z;

    public final void a(int i9) {
        if (this.f8473e == null) {
            b bVar = new b("CameraHandlerThread");
            bVar.f8482a = this;
            bVar.start();
            this.f8473e = bVar;
        }
        b bVar2 = this.f8473e;
        bVar2.getClass();
        new Handler(bVar2.getLooper()).post(new R.a(bVar2, i9, 1));
    }

    public boolean getFlash() {
        e eVar = this.f8469a;
        return eVar != null && i.p(eVar.f8494a) && this.f8469a.f8494a.getParameters().getFlashMode().equals("torch");
    }

    public int getRotationCount() {
        return this.f8470b.getDisplayOrientation() / 90;
    }

    public void setAspectTolerance(float f9) {
        this.f8468E = f9;
    }

    public void setAutoFocus(boolean z8) {
        this.f8475t = z8;
        d dVar = this.f8470b;
        if (dVar != null) {
            dVar.setAutoFocus(z8);
        }
    }

    public void setBorderAlpha(float f9) {
        this.f8471c.setBorderAlpha(f9);
        this.f8471c.a();
    }

    public void setBorderColor(int i9) {
        this.f8479x = i9;
        this.f8471c.setBorderColor(i9);
        this.f8471c.a();
    }

    public void setBorderCornerRadius(int i9) {
        this.f8466C = i9;
        this.f8471c.setBorderCornerRadius(i9);
        this.f8471c.a();
    }

    public void setBorderLineLength(int i9) {
        this.f8464A = i9;
        this.f8471c.setBorderLineLength(i9);
        this.f8471c.a();
    }

    public void setBorderStrokeWidth(int i9) {
        this.f8481z = i9;
        this.f8471c.setBorderStrokeWidth(i9);
        this.f8471c.a();
    }

    public void setFlash(boolean z8) {
        this.f8474f = Boolean.valueOf(z8);
        e eVar = this.f8469a;
        if (eVar == null || !i.p(eVar.f8494a)) {
            return;
        }
        Camera.Parameters parameters = this.f8469a.f8494a.getParameters();
        if (z8) {
            if (parameters.getFlashMode().equals("torch")) {
                return;
            } else {
                parameters.setFlashMode("torch");
            }
        } else if (parameters.getFlashMode().equals("off")) {
            return;
        } else {
            parameters.setFlashMode("off");
        }
        this.f8469a.f8494a.setParameters(parameters);
    }

    public void setIsBorderCornerRounded(boolean z8) {
        this.f8465B = z8;
        this.f8471c.setBorderCornerRounded(z8);
        this.f8471c.a();
    }

    public void setLaserColor(int i9) {
        this.f8478w = i9;
        this.f8471c.setLaserColor(i9);
        this.f8471c.a();
    }

    public void setLaserEnabled(boolean z8) {
        this.f8477v = z8;
        this.f8471c.setLaserEnabled(z8);
        this.f8471c.a();
    }

    public void setMaskColor(int i9) {
        this.f8480y = i9;
        this.f8471c.setMaskColor(i9);
        this.f8471c.a();
    }

    public void setShouldScaleToFill(boolean z8) {
        this.f8476u = z8;
    }

    public void setSquareViewFinder(boolean z8) {
        this.f8467D = z8;
        this.f8471c.setSquareViewFinder(z8);
        this.f8471c.a();
    }

    public void setupCameraPreview(e eVar) {
        this.f8469a = eVar;
        if (eVar != null) {
            setupLayout(eVar);
            this.f8471c.a();
            Boolean bool = this.f8474f;
            if (bool != null) {
                setFlash(bool.booleanValue());
            }
            setAutoFocus(this.f8475t);
        }
    }

    public final void setupLayout(e eVar) {
        removeAllViews();
        d dVar = new d(getContext());
        dVar.f8486c = true;
        dVar.f8487d = true;
        dVar.f8488e = false;
        dVar.f8489f = true;
        dVar.f8491u = 0.1f;
        dVar.f8492v = new C6.c(dVar, 9);
        dVar.f8493w = new c(dVar);
        dVar.f8484a = eVar;
        dVar.f8490t = this;
        dVar.f8485b = new Handler();
        dVar.getHolder().addCallback(dVar);
        dVar.getHolder().setType(3);
        this.f8470b = dVar;
        dVar.setAspectTolerance(this.f8468E);
        this.f8470b.setShouldScaleToFill(this.f8476u);
        if (this.f8476u) {
            addView(this.f8470b);
        } else {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setGravity(17);
            relativeLayout.setBackgroundColor(-16777216);
            relativeLayout.addView(this.f8470b);
            addView(relativeLayout);
        }
        View view = this.f8471c;
        if (view == null) {
            throw new IllegalArgumentException("IViewFinder object returned by 'createViewFinderView()' should be instance of android.view.View");
        }
        addView(view);
    }
}
