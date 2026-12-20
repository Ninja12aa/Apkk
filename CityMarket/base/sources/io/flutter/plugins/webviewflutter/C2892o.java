package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2892o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f29154b;

    public /* synthetic */ C2892o(BasicMessageChannel.Reply reply, int i10) {
        this.f29153a = i10;
        this.f29154b = reply;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29153a) {
            case 0:
                return PigeonApiCookieManager.Companion.setUpMessageHandlers$lambda$2$0$0(this.f29154b, (Result) obj);
            default:
                return PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0$0(this.f29154b, (Result) obj);
        }
    }
}
