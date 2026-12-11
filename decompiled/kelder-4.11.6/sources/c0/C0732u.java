package c0;

import D.InterfaceC0105s0;
import D.InterfaceC0107t0;
import D.RunnableC0092l0;
import V.J;
import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: c0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0732u implements InterfaceC0722k, InterfaceC0107t0 {

    /* renamed from: S, reason: collision with root package name */
    public final LinkedHashMap f6468S = new LinkedHashMap();

    /* renamed from: T, reason: collision with root package name */
    public X.b f6469T = X.b.f3643T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f6470U = new ArrayList();

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0736y f6471V;

    public C0732u(C0736y c0736y) {
        this.f6471V = c0736y;
    }

    @Override // D.InterfaceC0107t0
    public final void a(Executor executor, InterfaceC0105s0 interfaceC0105s0) {
        this.f6471V.f6502h.execute(new RunnableC0092l0(this, interfaceC0105s0, executor, 18));
    }

    public final void b(boolean z2) {
        X.b bVar = X.b.f3643T;
        X.b bVar2 = z2 ? X.b.f3642S : bVar;
        if (this.f6469T == bVar2) {
            return;
        }
        this.f6469T = bVar2;
        if (bVar2 == bVar) {
            ArrayList arrayList = this.f6470U;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(true);
            }
            arrayList.clear();
        }
        for (Map.Entry entry : this.f6468S.entrySet()) {
            try {
                ((Executor) entry.getValue()).execute(new J(11, entry, bVar2));
            } catch (RejectedExecutionException e6) {
                B5.a.d(this.f6471V.f6495a, "Unable to post to the supplied executor.", e6);
            }
        }
    }

    @Override // D.InterfaceC0107t0
    public final ListenableFuture c() {
        return K3.a(new C0730s(this, 0));
    }

    @Override // D.InterfaceC0107t0
    public final void k(InterfaceC0105s0 interfaceC0105s0) {
        this.f6471V.f6502h.execute(new J(12, this, interfaceC0105s0));
    }
}
