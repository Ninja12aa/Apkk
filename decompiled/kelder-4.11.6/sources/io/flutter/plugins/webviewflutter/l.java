package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.webviewflutter.PigeonApiCookieManager;
import io.flutter.plugins.webviewflutter.PigeonApiWebView;
import io.flutter.plugins.webviewflutter.ResultCompat;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10223S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10224T;

    public /* synthetic */ l(int i5, Object obj) {
        this.f10223S = i5;
        this.f10224T = obj;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        F4.p upMessageHandlers$lambda$6$lambda$5$lambda$4;
        F4.p upMessageHandlers$lambda$28$lambda$27$lambda$26;
        F4.p asCompatCallback$lambda$0;
        switch (this.f10223S) {
            case 0:
                upMessageHandlers$lambda$6$lambda$5$lambda$4 = PigeonApiCookieManager.Companion.setUpMessageHandlers$lambda$6$lambda$5$lambda$4((BasicMessageChannel.Reply) this.f10224T, (F4.j) obj);
                return upMessageHandlers$lambda$6$lambda$5$lambda$4;
            case 1:
                upMessageHandlers$lambda$28$lambda$27$lambda$26 = PigeonApiWebView.Companion.setUpMessageHandlers$lambda$28$lambda$27$lambda$26((BasicMessageChannel.Reply) this.f10224T, (F4.j) obj);
                return upMessageHandlers$lambda$28$lambda$27$lambda$26;
            default:
                asCompatCallback$lambda$0 = ResultCompat.Companion.asCompatCallback$lambda$0((R4.l) this.f10224T, (F4.j) obj);
                return asCompatCallback$lambda$0;
        }
    }
}
