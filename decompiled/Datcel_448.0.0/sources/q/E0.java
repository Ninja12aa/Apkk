package q;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class E0 implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f15118a;

    public E0(F0 f02) {
        this.f15118a = f02;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1149z c1149z;
        int action = motionEvent.getAction();
        int x8 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        F0 f02 = this.f15118a;
        if (action == 0 && (c1149z = f02.f15139M) != null && c1149z.isShowing() && x8 >= 0 && x8 < f02.f15139M.getWidth() && y8 >= 0 && y8 < f02.f15139M.getHeight()) {
            f02.f15135I.postDelayed(f02.f15131E, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        f02.f15135I.removeCallbacks(f02.f15131E);
        return false;
    }
}
