package x2;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* renamed from: b, reason: collision with root package name */
    private final Dialog f15452b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15453e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15454f;

    /* renamed from: g, reason: collision with root package name */
    private final int f15455g;

    public a(Dialog dialog, Rect rect) {
        this.f15452b = dialog;
        this.f15453e = rect.left;
        this.f15454f = rect.top;
        this.f15455g = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = this.f15453e + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        if (new RectF(left, this.f15454f + findViewById.getTop(), width, findViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i6 = this.f15455g;
            obtain.setLocation((-i6) - 1, (-i6) - 1);
        }
        view.performClick();
        return this.f15452b.onTouchEvent(obtain);
    }
}
