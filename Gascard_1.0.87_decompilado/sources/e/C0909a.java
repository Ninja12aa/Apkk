package e;

import android.window.BackEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0909a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0909a f7187a = new Object();

    public final BackEvent a(float f2, float f6, float f7, int i6) {
        return new BackEvent(f2, f6, f7, i6);
    }

    public final float b(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        return backEvent.getTouchY();
    }
}
