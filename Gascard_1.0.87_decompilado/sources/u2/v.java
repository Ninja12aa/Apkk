package u2;

import O2.RunnableC0225h0;
import java.util.Set;
import t2.InterfaceC1708d;
import v2.InterfaceC1840b;
import v2.InterfaceC1845g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v implements InterfaceC1840b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1708d f13569a;

    /* renamed from: b, reason: collision with root package name */
    public final C1803b f13570b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1845g f13571c = null;

    /* renamed from: d, reason: collision with root package name */
    public Set f13572d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13573e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1807f f13574f;

    public v(C1807f c1807f, InterfaceC1708d interfaceC1708d, C1803b c1803b) {
        this.f13574f = c1807f;
        this.f13569a = interfaceC1708d;
        this.f13570b = c1803b;
    }

    @Override // v2.InterfaceC1840b
    public final void a(s2.b bVar) {
        this.f13574f.f13532n.post(new RunnableC0225h0(this, bVar, 10, false));
    }

    public final void b(s2.b bVar) {
        t tVar = (t) this.f13574f.j.get(this.f13570b);
        if (tVar != null) {
            tVar.p(bVar);
        }
    }
}
