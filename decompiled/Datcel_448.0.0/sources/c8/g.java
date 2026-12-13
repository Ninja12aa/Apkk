package c8;

import Z6.r;
import android.content.Context;
import b5.m;
import l0.AbstractActivityC0918A;
import q.f1;

/* loaded from: classes.dex */
public class g implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public Context f9877a;

    /* renamed from: b, reason: collision with root package name */
    public r f9878b;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        r rVar;
        if (this.f9877a != null) {
            this.f9877a = null;
        }
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        this.f9877a = abstractActivityC0918A;
        if (abstractActivityC0918A == null || (rVar = this.f9878b) == null) {
            return;
        }
        rVar.b(new m(4, abstractActivityC0918A, rVar));
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        this.f9877a = aVar.f7106a;
        r rVar = new r(aVar.f7108c, "net.nfet.printing");
        this.f9878b = rVar;
        Context context = this.f9877a;
        if (context != null) {
            rVar.b(new m(4, context, rVar));
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f9878b.b(null);
        this.f9877a = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f9878b.b(null);
        this.f9878b = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        r rVar;
        this.f9877a = null;
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        this.f9877a = abstractActivityC0918A;
        if (abstractActivityC0918A == null || (rVar = this.f9878b) == null) {
            return;
        }
        rVar.b(new m(4, abstractActivityC0918A, rVar));
    }
}
