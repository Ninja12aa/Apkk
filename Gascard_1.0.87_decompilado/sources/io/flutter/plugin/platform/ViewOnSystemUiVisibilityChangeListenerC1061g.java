package io.flutter.plugin.platform;

import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugin.platform.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC1061g implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7914a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7915b;

    public ViewOnSystemUiVisibilityChangeListenerC1061g(i iVar, View view) {
        this.f7915b = iVar;
        this.f7914a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i6) {
        this.f7914a.post(new RunnableC1060f(this, i6, 0));
    }
}
