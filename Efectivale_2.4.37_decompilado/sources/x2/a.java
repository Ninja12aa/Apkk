package x2;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* renamed from: b, reason: collision with root package name */
    private final Dialog f15466b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15467e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15468f;

    /* renamed from: g, reason: collision with root package name */
    private final int f15469g;

    public a(Dialog dialog, Rect rect) {
        this.f15466b = dialog;
        this.f15467e = rect.left;
        this.f15468f = rect.top;
        this.f15469g = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = this.f15467e + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        if (new RectF(left, this.f15468f + findViewById.getTop(), width, findViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i6 = this.f15469g;
            obtain.setLocation((-i6) - 1, (-i6) - 1);
        }
        view.performClick();
        return this.f15466b.onTouchEvent(obtain);
    }
}
