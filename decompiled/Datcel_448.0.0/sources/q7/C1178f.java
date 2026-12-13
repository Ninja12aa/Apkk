package q7;

import android.content.Context;
import android.util.Log;
import l0.AbstractActivityC0918A;
import o0.C1022c;
import q.f1;

/* renamed from: q7.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1178f implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public C1022c f15642a;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        C1022c c1022c = this.f15642a;
        if (c1022c == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c1022c.f14496c = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Context context = aVar.f7106a;
        e3.g gVar = new e3.g(context, 6);
        C1022c c1022c = new C1022c();
        c1022c.f14494a = context;
        c1022c.f14495b = gVar;
        this.f15642a = c1022c;
        C1022c.j(aVar.f7108c, c1022c);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        C1022c c1022c = this.f15642a;
        if (c1022c == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c1022c.f14496c = null;
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        if (this.f15642a == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
        } else {
            C1022c.j(aVar.f7108c, null);
            this.f15642a = null;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        onAttachedToActivity(bVar);
    }
}
