package b5;

import V4.AbstractActivityC0630d;
import V4.C0627a;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public FlutterMutatorsStack f6265H;

    /* renamed from: L, reason: collision with root package name */
    public final float f6266L;

    /* renamed from: M, reason: collision with root package name */
    public int f6267M;

    /* renamed from: Q, reason: collision with root package name */
    public int f6268Q;

    /* renamed from: a0, reason: collision with root package name */
    public final C0627a f6269a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Paint f6270b0;

    /* renamed from: c0, reason: collision with root package name */
    public ViewTreeObserverOnGlobalFocusChangeListenerC0738a f6271c0;

    public b(AbstractActivityC0630d abstractActivityC0630d, float f2, C0627a c0627a) {
        super(abstractActivityC0630d, null);
        this.f6266L = f2;
        this.f6269a0 = c0627a;
        this.f6270b0 = new Paint();
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f6265H.getFinalMatrix());
        float f2 = this.f6266L;
        matrix.preScale(1.0f / f2, 1.0f / f2);
        matrix.postTranslate(-this.f6267M, -this.f6268Q);
        return matrix;
    }

    public final void a() {
        ViewTreeObserverOnGlobalFocusChangeListenerC0738a viewTreeObserverOnGlobalFocusChangeListenerC0738a;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalFocusChangeListenerC0738a = this.f6271c0) != null) {
            this.f6271c0 = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0738a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f6265H.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f6267M, -this.f6268Q);
            canvas.clipPath(path);
        }
        int finalOpacity = (int) (this.f6265H.getFinalOpacity() * 255.0f);
        Paint paint = this.f6270b0;
        if (paint.getAlpha() != finalOpacity) {
            paint.setAlpha((int) (this.f6265H.getFinalOpacity() * 255.0f));
            setLayerType(2, paint);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0627a c0627a = this.f6269a0;
        if (c0627a == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate(getLeft(), getTop());
        c0627a.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt != null && childAt.getImportantForAccessibility() == 4) {
            return false;
        }
        return super.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f6271c0 == null) {
            ViewTreeObserverOnGlobalFocusChangeListenerC0738a viewTreeObserverOnGlobalFocusChangeListenerC0738a = new ViewTreeObserverOnGlobalFocusChangeListenerC0738a(onFocusChangeListener, this);
            this.f6271c0 = viewTreeObserverOnGlobalFocusChangeListenerC0738a;
            viewTreeObserver.addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0738a);
        }
    }
}
