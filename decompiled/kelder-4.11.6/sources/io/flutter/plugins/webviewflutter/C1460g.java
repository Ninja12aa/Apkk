package io.flutter.plugins.webviewflutter;

import android.webkit.ValueCallback;

/* renamed from: io.flutter.plugins.webviewflutter.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1460g implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4.l f10211b;

    public /* synthetic */ C1460g(R4.l lVar, int i5) {
        this.f10210a = i5;
        this.f10211b = lVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f10210a) {
            case 0:
                ResultCompat.success((Boolean) obj, this.f10211b);
                break;
            default:
                ResultCompat.success((String) obj, this.f10211b);
                break;
        }
    }
}
