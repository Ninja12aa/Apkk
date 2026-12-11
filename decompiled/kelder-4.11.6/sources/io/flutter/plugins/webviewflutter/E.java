package io.flutter.plugins.webviewflutter;

import Y2.S4;
import android.webkit.ValueCallback;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.util.List;
import x1.C1873u;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10183S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f10184T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10185U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f10186V;

    public /* synthetic */ E(int i5, Object obj, Object obj2, boolean z2) {
        this.f10183S = i5;
        this.f10185U = obj;
        this.f10184T = z2;
        this.f10186V = obj2;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        F4.p lambda$onShowFileChooser$5;
        Object obj2 = this.f10186V;
        boolean z2 = this.f10184T;
        Object obj3 = this.f10185U;
        switch (this.f10183S) {
            case 0:
                lambda$onShowFileChooser$5 = ((WebChromeClientProxyApi.WebChromeClientImpl) obj3).lambda$onShowFileChooser$5(z2, (ValueCallback) obj2, (ResultCompat) obj);
                return lambda$onShowFileChooser$5;
            default:
                if (!((List) obj).isEmpty()) {
                    x1.F f6 = ((C1873u) obj3).f12578Y;
                    if (f6 == null) {
                        kotlin.jvm.internal.l.k("cameraState");
                        throw null;
                    }
                    f6.f12420b0 = z2;
                }
                j5.e eVar = c5.E.f6563a;
                d5.d dVar = h5.o.f9947a;
                Boolean valueOf = Boolean.valueOf(!r6.isEmpty());
                Throwable a3 = F4.j.a(valueOf);
                BasicMessageChannel.Reply reply = ((io.flutter.plugins.firebase.analytics.b) obj2).f10063T;
                if (a3 != null) {
                    reply.reply(S4.a(a3));
                } else {
                    reply.reply(G4.l.e(valueOf));
                }
                return F4.p.f1660a;
        }
    }
}
