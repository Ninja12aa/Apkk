package V4;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import f5.C0979b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0629c implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0630d f4701a;

    public C0629c(AbstractActivityC0630d abstractActivityC0630d) {
        this.f4701a = abstractActivityC0630d;
    }

    public final void onBackCancelled() {
        AbstractActivityC0630d abstractActivityC0630d = this.f4701a;
        if (abstractActivityC0630d.m("cancelBackGesture")) {
            C0634h c0634h = abstractActivityC0630d.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                cVar.j.f7537a.a("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC0630d abstractActivityC0630d = this.f4701a;
        if (abstractActivityC0630d.m("commitBackGesture")) {
            C0634h c0634h = abstractActivityC0630d.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                cVar.j.f7537a.a("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0630d abstractActivityC0630d = this.f4701a;
        if (abstractActivityC0630d.m("updateBackGestureProgress")) {
            C0634h c0634h = abstractActivityC0630d.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                cVar.j.f7537a.a("updateBackGestureProgress", C0979b.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0630d abstractActivityC0630d = this.f4701a;
        if (abstractActivityC0630d.m("startBackGesture")) {
            C0634h c0634h = abstractActivityC0630d.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                cVar.j.f7537a.a("startBackGesture", C0979b.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }
}
