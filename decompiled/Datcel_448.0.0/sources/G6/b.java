package G6;

import Z6.r;
import de.mintware.barcode_scan.ChannelHandler;
import l0.AbstractActivityC0918A;
import q.f1;

/* loaded from: classes.dex */
public final class b implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public ChannelHandler f2449a;

    /* renamed from: b, reason: collision with root package name */
    public a f2450b;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        if (this.f2449a == null) {
            return;
        }
        a aVar = this.f2450b;
        kotlin.jvm.internal.k.c(aVar);
        f1 f1Var = (f1) binding;
        f1Var.a(aVar);
        a aVar2 = this.f2450b;
        kotlin.jvm.internal.k.c(aVar2);
        f1Var.b(aVar2);
        a aVar3 = this.f2450b;
        kotlin.jvm.internal.k.c(aVar3);
        aVar3.f2446b = (AbstractActivityC0918A) f1Var.f15288a;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        kotlin.jvm.internal.k.f(flutterPluginBinding, "flutterPluginBinding");
        a aVar = new a(flutterPluginBinding.f7106a);
        this.f2450b = aVar;
        ChannelHandler channelHandler = new ChannelHandler(aVar);
        this.f2449a = channelHandler;
        Z6.f fVar = flutterPluginBinding.f7108c;
        kotlin.jvm.internal.k.e(fVar, "getBinaryMessenger(...)");
        if (channelHandler.f11493b != null) {
            channelHandler.c();
        }
        r rVar = new r(fVar, "de.mintware.barcode_scan");
        rVar.b(channelHandler);
        channelHandler.f11493b = rVar;
        if (channelHandler.f11494c != null) {
            channelHandler.c();
        }
        Z6.j jVar = new Z6.j(fVar, "de.mintware.barcode_scan/events");
        jVar.a(channelHandler);
        channelHandler.f11494c = jVar;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        if (this.f2449a == null) {
            return;
        }
        a aVar = this.f2450b;
        kotlin.jvm.internal.k.c(aVar);
        aVar.f2446b = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        ChannelHandler channelHandler = this.f2449a;
        if (channelHandler == null) {
            return;
        }
        kotlin.jvm.internal.k.c(channelHandler);
        channelHandler.c();
        this.f2449a = null;
        this.f2450b = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
