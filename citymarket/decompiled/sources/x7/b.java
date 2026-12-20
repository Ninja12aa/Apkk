package x7;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* loaded from: classes3.dex */
public class b implements ScaleGestureDetector.OnScaleGestureListener {

    /* renamed from: a, reason: collision with root package name */
    private float f36132a = 1.0f;

    /* renamed from: b, reason: collision with root package name */
    private float f36133b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    private float f36134c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f36135d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f36136e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    private float f36137f = 1.0f;

    /* renamed from: g, reason: collision with root package name */
    private final ScaleGestureDetector f36138g;

    /* renamed from: h, reason: collision with root package name */
    private a f36139h;

    public b(Context context, a aVar) {
        this.f36138g = new ScaleGestureDetector(context, this);
        this.f36139h = aVar;
    }

    private float a(float f10) {
        float f11 = f10 * (1.0f / this.f36132a);
        this.f36137f = f11;
        return f11;
    }

    public boolean b(MotionEvent motionEvent) {
        return this.f36138g.onTouchEvent(motionEvent);
    }

    public void c(float f10) {
        this.f36132a = f10;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float focusX = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        this.f36135d = focusX - this.f36133b;
        this.f36136e = focusY - this.f36134c;
        a aVar = this.f36139h;
        if (aVar == null) {
            return false;
        }
        aVar.b(scaleGestureDetector, a(scaleGestureDetector.getScaleFactor()), this.f36135d, this.f36136e);
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f36133b = scaleGestureDetector.getFocusX();
        this.f36134c = scaleGestureDetector.getFocusY();
        this.f36135d = 0.0f;
        this.f36136e = 0.0f;
        this.f36132a = scaleGestureDetector.getScaleFactor();
        a aVar = this.f36139h;
        if (aVar == null) {
            return true;
        }
        aVar.onScaleBegin(scaleGestureDetector);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        a aVar = this.f36139h;
        if (aVar != null) {
            aVar.a(scaleGestureDetector, this.f36135d, this.f36136e);
        }
    }
}
