package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class n extends Transition {
    int O;
    private ArrayList M = new ArrayList();
    private boolean N = true;
    boolean P = false;
    private int Q = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Transition f4643a;

        a(Transition transition) {
            this.f4643a = transition;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            this.f4643a.S();
            transition.O(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends k {

        /* renamed from: a, reason: collision with root package name */
        n f4645a;

        b(n nVar) {
            this.f4645a = nVar;
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void a(Transition transition) {
            n nVar = this.f4645a;
            if (!nVar.P) {
                nVar.Z();
                this.f4645a.P = true;
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            n nVar = this.f4645a;
            int i6 = nVar.O - 1;
            nVar.O = i6;
            if (i6 == 0) {
                nVar.P = false;
                nVar.o();
            }
            transition.O(this);
        }
    }

    private void e0(Transition transition) {
        this.M.add(transition);
        transition.f4556u = this;
    }

    private void n0() {
        b bVar = new b(this);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((Transition) obj).a(bVar);
        }
        this.O = this.M.size();
    }

    @Override // androidx.transition.Transition
    public void M(View view) {
        super.M(view);
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Transition) this.M.get(i6)).M(view);
        }
    }

    @Override // androidx.transition.Transition
    public void Q(View view) {
        super.Q(view);
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Transition) this.M.get(i6)).Q(view);
        }
    }

    @Override // androidx.transition.Transition
    protected void S() {
        if (this.M.isEmpty()) {
            Z();
            o();
            return;
        }
        n0();
        int i6 = 0;
        if (!this.N) {
            for (int i7 = 1; i7 < this.M.size(); i7++) {
                ((Transition) this.M.get(i7 - 1)).a(new a((Transition) this.M.get(i7)));
            }
            Transition transition = (Transition) this.M.get(0);
            if (transition != null) {
                transition.S();
                return;
            }
            return;
        }
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((Transition) obj).S();
        }
    }

    @Override // androidx.transition.Transition
    public void U(Transition.e eVar) {
        super.U(eVar);
        this.Q |= 8;
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Transition) this.M.get(i6)).U(eVar);
        }
    }

    @Override // androidx.transition.Transition
    public void W(f fVar) {
        super.W(fVar);
        this.Q |= 4;
        if (this.M != null) {
            for (int i6 = 0; i6 < this.M.size(); i6++) {
                ((Transition) this.M.get(i6)).W(fVar);
            }
        }
    }

    @Override // androidx.transition.Transition
    public void X(m mVar) {
        super.X(mVar);
        this.Q |= 2;
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Transition) this.M.get(i6)).X(mVar);
        }
    }

    @Override // androidx.transition.Transition
    String a0(String str) {
        String a02 = super.a0(str);
        for (int i6 = 0; i6 < this.M.size(); i6++) {
            StringBuilder sb = new StringBuilder();
            sb.append(a02);
            sb.append("\n");
            sb.append(((Transition) this.M.get(i6)).a0(str + "  "));
            a02 = sb.toString();
        }
        return a02;
    }

    @Override // androidx.transition.Transition
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public n a(Transition.TransitionListener transitionListener) {
        return (n) super.a(transitionListener);
    }

    @Override // androidx.transition.Transition
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public n b(View view) {
        for (int i6 = 0; i6 < this.M.size(); i6++) {
            ((Transition) this.M.get(i6)).b(view);
        }
        return (n) super.b(view);
    }

    public n d0(Transition transition) {
        e0(transition);
        long j6 = this.f4541f;
        if (j6 >= 0) {
            transition.T(j6);
        }
        if ((this.Q & 1) != 0) {
            transition.V(r());
        }
        if ((this.Q & 2) != 0) {
            v();
            transition.X(null);
        }
        if ((this.Q & 4) != 0) {
            transition.W(u());
        }
        if ((this.Q & 8) != 0) {
            transition.U(q());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public void f(p pVar) {
        if (F(pVar.f4650b)) {
            ArrayList arrayList = this.M;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                Transition transition = (Transition) obj;
                if (transition.F(pVar.f4650b)) {
                    transition.f(pVar);
                    pVar.f4651c.add(transition);
                }
            }
        }
    }

    public Transition f0(int i6) {
        if (i6 >= 0 && i6 < this.M.size()) {
            return (Transition) this.M.get(i6);
        }
        return null;
    }

    public int g0() {
        return this.M.size();
    }

    @Override // androidx.transition.Transition
    void h(p pVar) {
        super.h(pVar);
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Transition) this.M.get(i6)).h(pVar);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public n O(Transition.TransitionListener transitionListener) {
        return (n) super.O(transitionListener);
    }

    @Override // androidx.transition.Transition
    public void i(p pVar) {
        if (F(pVar.f4650b)) {
            ArrayList arrayList = this.M;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                Transition transition = (Transition) obj;
                if (transition.F(pVar.f4650b)) {
                    transition.i(pVar);
                    pVar.f4651c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public n P(View view) {
        for (int i6 = 0; i6 < this.M.size(); i6++) {
            ((Transition) this.M.get(i6)).P(view);
        }
        return (n) super.P(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public n T(long j6) {
        ArrayList arrayList;
        super.T(j6);
        if (this.f4541f >= 0 && (arrayList = this.M) != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Transition) this.M.get(i6)).T(j6);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public n V(TimeInterpolator timeInterpolator) {
        this.Q |= 1;
        ArrayList arrayList = this.M;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Transition) this.M.get(i6)).V(timeInterpolator);
            }
        }
        return (n) super.V(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        n nVar = (n) super.clone();
        nVar.M = new ArrayList();
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            nVar.e0(((Transition) this.M.get(i6)).clone());
        }
        return nVar;
    }

    public n l0(int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                this.N = false;
                return this;
            }
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i6);
        }
        this.N = true;
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public n Y(long j6) {
        return (n) super.Y(j6);
    }

    @Override // androidx.transition.Transition
    protected void n(ViewGroup viewGroup, q qVar, q qVar2, ArrayList arrayList, ArrayList arrayList2) {
        long x6 = x();
        int size = this.M.size();
        for (int i6 = 0; i6 < size; i6++) {
            Transition transition = (Transition) this.M.get(i6);
            if (x6 > 0 && (this.N || i6 == 0)) {
                long x7 = transition.x();
                if (x7 > 0) {
                    transition.Y(x7 + x6);
                } else {
                    transition.Y(x6);
                }
            }
            transition.n(viewGroup, qVar, qVar2, arrayList, arrayList2);
        }
    }
}
