package io.sentry.android.core.internal.util;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ View f9274H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ i f9275L;

    public h(i iVar, View view) {
        this.f9275L = iVar;
        this.f9274H = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f9274H;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        view.getViewTreeObserver().removeOnDrawListener(this.f9275L);
    }
}
