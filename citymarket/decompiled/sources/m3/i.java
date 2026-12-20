package m3;

import android.util.Pair;
import e3.s0;
import java.util.ArrayList;
import u3.g0;

/* loaded from: classes.dex */
public class i implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final l3.g f30996a;

    public i(l3.g gVar) {
        this.f30996a = gVar;
    }

    @Override // l3.h
    public void a() {
        t3.a f10 = this.f30996a.f();
        ArrayList<Pair> arrayList = new ArrayList();
        for (int i10 = 0; i10 < f10.length(); i10++) {
            t3.b M = f10.M(i10);
            s0 s0Var = new s0(M);
            g0.f34456a.getDefinition().K(s0Var);
            arrayList.add(new Pair(s0Var, M));
        }
        for (Pair pair : arrayList) {
            ((s0) pair.first).g0((t3.b) pair.second);
        }
    }
}
