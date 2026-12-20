package d5;

import android.util.Pair;
import e3.h0;
import java.util.ArrayDeque;
import java.util.Queue;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public class h extends e {

    /* renamed from: i, reason: collision with root package name */
    private final s4.j f26179i;

    /* renamed from: j, reason: collision with root package name */
    private final Queue f26180j;

    public h(h1 h1Var, s4.j jVar) {
        super(h1Var);
        this.f26179i = jVar;
        this.f26180j = new ArrayDeque();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Pair pair) {
        a((e3.a) pair.first, (b) pair.second);
    }

    private void F() {
        while (!this.f26180j.isEmpty()) {
            final Pair pair = (Pair) this.f26180j.remove();
            g0.f34458c.m(new Runnable() { // from class: d5.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.E(pair);
                }
            });
        }
    }

    @Override // d5.c
    public boolean a(e3.a aVar, b bVar) {
        if (g() == null) {
            this.f26180j.add(new Pair(aVar, bVar));
            return true;
        }
        this.f26179i.a(aVar, bVar);
        return true;
    }

    @Override // d5.e
    protected h0 f() {
        return this.f26179i.getDefinition();
    }

    @Override // d5.e
    public void n(r3.b bVar) {
        boolean z10 = g() == null;
        super.n(bVar);
        if (bVar == null) {
            this.f26180j.clear();
        } else if (z10) {
            F();
        }
    }
}
