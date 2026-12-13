package L6;

import A0.l;
import C4.k;
import F6.e;
import Z6.r;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractActivityC0918A;
import o4.AbstractC1032b;
import q.f1;

/* loaded from: classes.dex */
public final class b implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public k f4342a;

    /* renamed from: b, reason: collision with root package name */
    public c f4343b;

    /* renamed from: c, reason: collision with root package name */
    public r f4344c;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        c cVar = this.f4343b;
        if (cVar == null) {
            kotlin.jvm.internal.k.k("manager");
            throw null;
        }
        f1 f1Var = (f1) binding;
        f1Var.a(cVar);
        k kVar = this.f4342a;
        if (kVar != null) {
            kVar.f1097b = (AbstractActivityC0918A) f1Var.f15288a;
        } else {
            kotlin.jvm.internal.k.k("share");
            throw null;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        this.f4344c = new r(binding.f7108c, "dev.fluttercommunity.plus/share");
        Context context = binding.f7106a;
        kotlin.jvm.internal.k.e(context, "getApplicationContext(...)");
        c manager = new c();
        manager.f4347c = new AtomicBoolean(true);
        this.f4343b = manager;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(manager, "manager");
        k kVar = new k();
        kVar.f1096a = context;
        kVar.f1097b = null;
        kVar.f1098c = manager;
        kVar.f1099d = AbstractC1032b.D(new e(kVar, 1));
        kVar.f1100e = AbstractC1032b.D(new a(0));
        this.f4342a = kVar;
        c cVar = this.f4343b;
        if (cVar == null) {
            kotlin.jvm.internal.k.k("manager");
            throw null;
        }
        l lVar = new l(kVar, cVar);
        r rVar = this.f4344c;
        if (rVar != null) {
            rVar.b(lVar);
        } else {
            kotlin.jvm.internal.k.k("methodChannel");
            throw null;
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        k kVar = this.f4342a;
        if (kVar != null) {
            kVar.f1097b = null;
        } else {
            kotlin.jvm.internal.k.k("share");
            throw null;
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        r rVar = this.f4344c;
        if (rVar != null) {
            rVar.b(null);
        } else {
            kotlin.jvm.internal.k.k("methodChannel");
            throw null;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
