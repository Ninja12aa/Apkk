package io.sentry.android.core.performance;

import E1.i;
import android.view.Window;
import io.sentry.android.core.internal.gestures.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends j {

    /* renamed from: L, reason: collision with root package name */
    public final i f9393L;

    public h(Window.Callback callback, i iVar) {
        super(callback);
        this.f9393L = iVar;
    }

    @Override // io.sentry.android.core.internal.gestures.j, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        this.f9393L.run();
    }
}
