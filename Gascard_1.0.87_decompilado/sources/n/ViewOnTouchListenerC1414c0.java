package n;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1414c0 implements View.OnTouchListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ AbstractC1416d0 f11908H;

    public ViewOnTouchListenerC1414c0(AbstractC1416d0 abstractC1416d0) {
        this.f11908H = abstractC1416d0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        AbstractC1416d0 abstractC1416d0 = this.f11908H;
        Z z3 = abstractC1416d0.f11924g0;
        Handler handler = abstractC1416d0.f11927k0;
        r rVar = abstractC1416d0.f11931o0;
        int action = motionEvent.getAction();
        int x6 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        if (action == 0 && rVar != null && rVar.isShowing() && x6 >= 0 && x6 < rVar.getWidth() && y2 >= 0 && y2 < rVar.getHeight()) {
            handler.postDelayed(z3, 250L);
            return false;
        }
        if (action == 1) {
            handler.removeCallbacks(z3);
            return false;
        }
        return false;
    }
}
