package R4;

import B.RunnableC0004c;
import android.os.Handler;
import android.os.Looper;
import android.view.OrientationEventListener;
import f5.EnumC0992o;
import g5.C1013g;
import g5.InterfaceC1014h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends OrientationEventListener implements InterfaceC1014h {

    /* renamed from: H, reason: collision with root package name */
    public C1013g f3923H;

    /* renamed from: L, reason: collision with root package name */
    public EnumC0992o f3924L;

    @Override // g5.InterfaceC1014h
    public final void n(Object obj, C1013g c1013g) {
        this.f3923H = c1013g;
    }

    @Override // g5.InterfaceC1014h
    public final void onCancel() {
        this.f3923H = null;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i6) {
        EnumC0992o enumC0992o;
        if (i6 != -1) {
            if (45 <= i6 && i6 < 135) {
                enumC0992o = EnumC0992o.LANDSCAPE_RIGHT;
            } else if (135 <= i6 && i6 < 225) {
                enumC0992o = EnumC0992o.PORTRAIT_DOWN;
            } else if (225 <= i6 && i6 < 315) {
                enumC0992o = EnumC0992o.LANDSCAPE_LEFT;
            } else {
                enumC0992o = EnumC0992o.PORTRAIT_UP;
            }
            if (enumC0992o != this.f3924L) {
                this.f3924L = enumC0992o;
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this, 25, enumC0992o));
            }
        }
    }
}
