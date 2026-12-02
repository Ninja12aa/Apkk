package io.flutter.plugin.platform;

import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B implements io.flutter.view.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f7882a;

    public B(C c6) {
        this.f7882a = c6;
    }

    @Override // io.flutter.view.s
    public final void onTrimMemory(int i6) {
        if (i6 == 80 && Build.VERSION.SDK_INT >= 29) {
            this.f7882a.f7888Y = true;
        }
    }
}
