package io.flutter.plugin.platform;

import android.os.Build;

/* loaded from: classes.dex */
public final class v implements io.flutter.view.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f12854a;

    public v(w wVar) {
        this.f12854a = wVar;
    }

    @Override // io.flutter.view.o
    public final void onTrimMemory(int i9) {
        if (i9 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f12854a.f12860f = true;
    }
}
