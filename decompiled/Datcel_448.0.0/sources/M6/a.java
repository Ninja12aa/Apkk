package M6;

import D0.n;
import E0.l;
import V6.b;
import Z6.f;
import defpackage.d;
import defpackage.e;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import q.f1;

/* loaded from: classes.dex */
public final class a implements b, e, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public n f4403a;

    public final void a(defpackage.b bVar) {
        n nVar = this.f4403a;
        k.c(nVar);
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) nVar.f1314b;
        if (abstractActivityC0918A == null) {
            throw new l();
        }
        k.c(abstractActivityC0918A);
        boolean z8 = (abstractActivityC0918A.getWindow().getAttributes().flags & 128) != 0;
        Boolean bool = bVar.f9297a;
        k.c(bool);
        if (bool.booleanValue()) {
            if (z8) {
                return;
            }
            abstractActivityC0918A.getWindow().addFlags(128);
        } else if (z8) {
            abstractActivityC0918A.getWindow().clearFlags(128);
        }
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        k.f(binding, "binding");
        n nVar = this.f4403a;
        if (nVar != null) {
            nVar.f1314b = (AbstractActivityC0918A) ((f1) binding).f15288a;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        f fVar = flutterPluginBinding.f7108c;
        k.e(fVar, "getBinaryMessenger(...)");
        d.a(e.f11498j, fVar, this);
        this.f4403a = new n(9, false);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        n nVar = this.f4403a;
        if (nVar != null) {
            nVar.f1314b = null;
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        f fVar = binding.f7108c;
        k.e(fVar, "getBinaryMessenger(...)");
        d.a(e.f11498j, fVar, null);
        this.f4403a = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        k.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
