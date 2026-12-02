package e;

import B0.O;
import t5.C1727f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements InterfaceC0911c {

    /* renamed from: H, reason: collision with root package name */
    public final O f7251H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ w f7252L;

    public u(w wVar, O o6) {
        G5.i.f("onBackPressedCallback", o6);
        this.f7252L = wVar;
        this.f7251H = o6;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [G5.g, kotlin.jvm.functions.Function0] */
    @Override // e.InterfaceC0911c
    public final void cancel() {
        w wVar = this.f7252L;
        C1727f c1727f = wVar.f7255b;
        O o6 = this.f7251H;
        c1727f.remove(o6);
        if (G5.i.a(wVar.f7256c, o6)) {
            o6.a();
            wVar.f7256c = null;
        }
        o6.f427b.remove(this);
        ?? r02 = o6.f428c;
        if (r02 != 0) {
            r02.invoke();
        }
        o6.f428c = null;
    }
}
