package n;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: n.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1594c0 implements View.OnTouchListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ AbstractC1596d0 f11110S;

    public ViewOnTouchListenerC1594c0(AbstractC1596d0 abstractC1596d0) {
        this.f11110S = abstractC1596d0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        r rVar;
        int action = motionEvent.getAction();
        int x6 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        AbstractC1596d0 abstractC1596d0 = this.f11110S;
        if (action == 0 && (rVar = abstractC1596d0.f11132n0) != null && rVar.isShowing() && x6 >= 0 && x6 < abstractC1596d0.f11132n0.getWidth() && y6 >= 0 && y6 < abstractC1596d0.f11132n0.getHeight()) {
            abstractC1596d0.f11129j0.postDelayed(abstractC1596d0.f11125f0, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        abstractC1596d0.f11129j0.removeCallbacks(abstractC1596d0.f11125f0);
        return false;
    }
}
