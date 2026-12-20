package p382y1;

import B.l;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import p302t0.j;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f37772A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f37773B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<n> f37774x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37775y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f37776z;

    /* JADX INFO: compiled from: TransitionSet.java */
    public class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f37777a;

        public a(s sVar, n nVar) {
            this.f37777a = nVar;
        }

        @Override // p382y1.q, y1.n.d
        public final void c(@NonNull n nVar) {
            this.f37777a.z();
            nVar.w(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    public static class b extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f37778a;

        public b(s sVar) {
            this.f37778a = sVar;
        }

        @Override // p382y1.q, y1.n.d
        public final void c(@NonNull n nVar) {
            s sVar = this.f37778a;
            int i10 = sVar.f37776z - 1;
            sVar.f37776z = i10;
            if (i10 == 0) {
                sVar.f37772A = false;
                sVar.o();
            }
            nVar.w(this);
        }

        @Override // p382y1.q, y1.n.d
        public final void e(@NonNull n nVar) {
            s sVar = this.f37778a;
            if (sVar.f37772A) {
                return;
            }
            sVar.G();
            sVar.f37772A = true;
        }
    }

    public s() {
        this.f37774x = new ArrayList<>();
        this.f37775y = true;
        this.f37772A = false;
        this.f37773B = 0;
    }

    @SuppressLint({"RestrictedApi"})
    public s(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37774x = new ArrayList<>();
        this.f37775y = true;
        this.f37772A = false;
        this.f37773B = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f37733e);
        J(j.c(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // p382y1.n
    @NonNull
    public final void A(long j10) {
        ArrayList<n> arrayList;
        this.f37739c = j10;
        if (j10 < 0 || (arrayList = this.f37774x) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).A(j10);
        }
    }

    @Override // p382y1.n
    public final void B(n.c cVar) {
        this.f37755s = cVar;
        this.f37773B |= 8;
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).B(cVar);
        }
    }

    @Override // p382y1.n
    @NonNull
    public final void C(TimeInterpolator timeInterpolator) {
        this.f37773B |= 1;
        ArrayList<n> arrayList = this.f37774x;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f37774x.get(i10).C(timeInterpolator);
            }
        }
        this.f37740d = timeInterpolator;
    }

    @Override // p382y1.n
    public final void D(n.a aVar) {
        super.D(aVar);
        this.f37773B |= 4;
        if (this.f37774x != null) {
            for (int i10 = 0; i10 < this.f37774x.size(); i10++) {
                this.f37774x.get(i10).D(aVar);
            }
        }
    }

    @Override // p382y1.n
    public final void E() {
        this.f37773B |= 2;
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).E();
        }
    }

    @Override // p382y1.n
    @NonNull
    public final void F(long j10) {
        this.f37738b = j10;
    }

    @Override // p382y1.n
    public final String H(String str) {
        String strH = super.H(str);
        for (int i10 = 0; i10 < this.f37774x.size(); i10++) {
            StringBuilder sbL = l.l(strH, "\n");
            sbL.append(this.f37774x.get(i10).H(str + "  "));
            strH = sbL.toString();
        }
        return strH;
    }

    @NonNull
    public final void I(@NonNull n nVar) {
        this.f37774x.add(nVar);
        nVar.f37745i = this;
        long j10 = this.f37739c;
        if (j10 >= 0) {
            nVar.A(j10);
        }
        if ((this.f37773B & 1) != 0) {
            nVar.C(this.f37740d);
        }
        if ((this.f37773B & 2) != 0) {
            nVar.E();
        }
        if ((this.f37773B & 4) != 0) {
            nVar.D(this.f37756t);
        }
        if ((this.f37773B & 8) != 0) {
            nVar.B(this.f37755s);
        }
    }

    @NonNull
    public final void J(int i10) {
        if (i10 == 0) {
            this.f37775y = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException(Dc.a.k(i10, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f37775y = false;
        }
    }

    @Override // p382y1.n
    @NonNull
    public final void c(@NonNull View view) {
        for (int i10 = 0; i10 < this.f37774x.size(); i10++) {
            this.f37774x.get(i10).c(view);
        }
        this.f37742f.add(view);
    }

    @Override // p382y1.n
    public final void cancel() {
        super.cancel();
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).cancel();
        }
    }

    @Override // p382y1.n
    public final void f(@NonNull u uVar) {
        if (u(uVar.f37783b)) {
            for (n nVar : this.f37774x) {
                if (nVar.u(uVar.f37783b)) {
                    nVar.f(uVar);
                    uVar.f37784c.add(nVar);
                }
            }
        }
    }

    @Override // p382y1.n
    public final void h(u uVar) {
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).h(uVar);
        }
    }

    @Override // p382y1.n
    public final void i(@NonNull u uVar) {
        if (u(uVar.f37783b)) {
            for (n nVar : this.f37774x) {
                if (nVar.u(uVar.f37783b)) {
                    nVar.i(uVar);
                    uVar.f37784c.add(nVar);
                }
            }
        }
    }

    @Override // p382y1.n
    /* JADX INFO: renamed from: l */
    public final n clone() {
        s sVar = (s) super.clone();
        sVar.f37774x = new ArrayList<>();
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVarClone = this.f37774x.get(i10).clone();
            sVar.f37774x.add(nVarClone);
            nVarClone.f37745i = sVar;
        }
        return sVar;
    }

    @Override // p382y1.n
    public final void n(ViewGroup viewGroup, v vVar, v vVar2, ArrayList<u> arrayList, ArrayList<u> arrayList2) {
        long j10 = this.f37738b;
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = this.f37774x.get(i10);
            if (j10 > 0 && (this.f37775y || i10 == 0)) {
                long j11 = nVar.f37738b;
                if (j11 > 0) {
                    nVar.F(j11 + j10);
                } else {
                    nVar.F(j10);
                }
            }
            nVar.n(viewGroup, vVar, vVar2, arrayList, arrayList2);
        }
    }

    @Override // p382y1.n
    public final void v(ViewGroup viewGroup) {
        super.v(viewGroup);
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).v(viewGroup);
        }
    }

    @Override // p382y1.n
    @NonNull
    public final void x(@NonNull View view) {
        for (int i10 = 0; i10 < this.f37774x.size(); i10++) {
            this.f37774x.get(i10).x(view);
        }
        this.f37742f.remove(view);
    }

    @Override // p382y1.n
    public final void y(View view) {
        super.y(view);
        int size = this.f37774x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37774x.get(i10).y(view);
        }
    }

    @Override // p382y1.n
    public final void z() {
        if (this.f37774x.isEmpty()) {
            G();
            o();
            return;
        }
        b bVar = new b(this);
        Iterator<n> it = this.f37774x.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.f37776z = this.f37774x.size();
        if (this.f37775y) {
            Iterator<n> it2 = this.f37774x.iterator();
            while (it2.hasNext()) {
                it2.next().z();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f37774x.size(); i10++) {
            this.f37774x.get(i10 - 1).a(new a(this, this.f37774x.get(i10)));
        }
        n nVar = this.f37774x.get(0);
        if (nVar != null) {
            nVar.z();
        }
    }
}
