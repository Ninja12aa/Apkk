package Y;

import D.InterfaceC0105s0;
import V.J;
import c0.C0732u;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements InterfaceC0105s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0732u f4053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f4054b;

    public b(c cVar, C0732u c0732u) {
        this.f4054b = cVar;
        this.f4053a = c0732u;
    }

    @Override // D.InterfaceC0105s0
    public final void a(Object obj) {
        X.b bVar = (X.b) obj;
        Objects.requireNonNull(bVar);
        c cVar = this.f4054b;
        if (cVar.f4065l == this.f4053a) {
            B5.a.b("AudioSource", "Receive BufferProvider state change: " + cVar.f4062h + " to " + bVar);
            if (cVar.f4062h != bVar) {
                cVar.f4062h = bVar;
                cVar.f();
            }
        }
    }

    @Override // D.InterfaceC0105s0
    public final void onError(Throwable th) {
        c cVar = this.f4054b;
        if (cVar.f4065l == this.f4053a) {
            G.k kVar = cVar.j;
            U.g gVar = cVar.f4064k;
            if (kVar == null || gVar == null) {
                return;
            }
            kVar.execute(new J(2, gVar, th));
        }
    }
}
