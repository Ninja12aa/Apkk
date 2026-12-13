package io.flutter.plugin.platform;

import android.view.View;

/* loaded from: classes.dex */
public final class y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12861a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12862b;

    public /* synthetic */ y(Object obj, int i9) {
        this.f12861a = i9;
        this.f12862b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12861a) {
            case 0:
                e2.i iVar = (e2.i) this.f12862b;
                ((View) iVar.f11521b).postDelayed((l) iVar.f11522c, 128L);
                break;
            default:
                z zVar = (z) this.f12862b;
                zVar.f12863a.getViewTreeObserver().removeOnDrawListener(zVar);
                break;
        }
    }
}
