package p228o6;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: InsetDialogOnTouchListener.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Dialog f33933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33936d;

    public a(@NonNull Dialog dialog, @NonNull Rect rect) {
        this.f33933a = dialog;
        this.f33934b = rect.left;
        this.f33935c = rect.top;
        this.f33936d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f33934b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f33935c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f33936d;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f33933a.onTouchEvent(motionEventObtain);
    }
}
