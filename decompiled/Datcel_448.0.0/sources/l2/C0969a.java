package l2;

import Z6.r;
import a1.C0355g;
import android.content.Context;
import b5.m;
import java.util.HashSet;
import l0.AbstractActivityC0918A;
import q.f1;

/* renamed from: l2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0969a implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public C0970b f14026a;

    /* renamed from: b, reason: collision with root package name */
    public r f14027b;

    /* renamed from: c, reason: collision with root package name */
    public W6.b f14028c;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        f1 f1Var = (f1) bVar;
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) f1Var.f15288a;
        C0970b c0970b = this.f14026a;
        if (c0970b != null) {
            c0970b.f14031c = abstractActivityC0918A;
        }
        this.f14028c = bVar;
        f1Var.a(c0970b);
        ((f1) this.f14028c).b(this.f14026a);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Context context = aVar.f7106a;
        this.f14026a = new C0970b(context);
        r rVar = new r(aVar.f7108c, "flutter.baseflow.com/permissions/methods");
        this.f14027b = rVar;
        rVar.b(new m(context, new Y7.b(25), this.f14026a, new C0355g(25)));
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        C0970b c0970b = this.f14026a;
        if (c0970b != null) {
            c0970b.f14031c = null;
        }
        W6.b bVar = this.f14028c;
        if (bVar != null) {
            ((f1) bVar).i(c0970b);
            W6.b bVar2 = this.f14028c;
            ((HashSet) ((f1) bVar2).f15290c).remove(this.f14026a);
        }
        this.f14028c = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14027b.b(null);
        this.f14027b = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        onAttachedToActivity(bVar);
    }
}
