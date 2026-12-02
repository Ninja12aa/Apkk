package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class m {

    /* renamed from: g, reason: collision with root package name */
    static int f2053g;

    /* renamed from: b, reason: collision with root package name */
    int f2055b;

    /* renamed from: d, reason: collision with root package name */
    int f2057d;

    /* renamed from: a, reason: collision with root package name */
    ArrayList f2054a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    boolean f2056c = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f2058e = null;

    /* renamed from: f, reason: collision with root package name */
    private int f2059f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        WeakReference f2060a;

        /* renamed from: b, reason: collision with root package name */
        int f2061b;

        /* renamed from: c, reason: collision with root package name */
        int f2062c;

        /* renamed from: d, reason: collision with root package name */
        int f2063d;

        /* renamed from: e, reason: collision with root package name */
        int f2064e;

        /* renamed from: f, reason: collision with root package name */
        int f2065f;

        /* renamed from: g, reason: collision with root package name */
        int f2066g;

        public a(n.e eVar, LinearSystem linearSystem, int i6) {
            this.f2060a = new WeakReference(eVar);
            this.f2061b = linearSystem.x(eVar.O);
            this.f2062c = linearSystem.x(eVar.P);
            this.f2063d = linearSystem.x(eVar.Q);
            this.f2064e = linearSystem.x(eVar.R);
            this.f2065f = linearSystem.x(eVar.S);
            this.f2066g = i6;
        }
    }

    public m(int i6) {
        int i7 = f2053g;
        f2053g = i7 + 1;
        this.f2055b = i7;
        this.f2057d = i6;
    }

    private String e() {
        int i6 = this.f2057d;
        if (i6 == 0) {
            return "Horizontal";
        }
        if (i6 == 1) {
            return "Vertical";
        }
        if (i6 == 2) {
            return "Both";
        }
        return "Unknown";
    }

    private int j(LinearSystem linearSystem, ArrayList arrayList, int i6) {
        int x6;
        int x7;
        n.f fVar = (n.f) ((n.e) arrayList.get(0)).K();
        linearSystem.D();
        fVar.g(linearSystem, false);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((n.e) arrayList.get(i7)).g(linearSystem, false);
        }
        if (i6 == 0 && fVar.W0 > 0) {
            n.b.b(fVar, linearSystem, arrayList, 0);
        }
        if (i6 == 1 && fVar.X0 > 0) {
            n.b.b(fVar, linearSystem, arrayList, 1);
        }
        try {
            linearSystem.z();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        this.f2058e = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            this.f2058e.add(new a((n.e) arrayList.get(i8), linearSystem, i6));
        }
        if (i6 == 0) {
            x6 = linearSystem.x(fVar.O);
            x7 = linearSystem.x(fVar.Q);
            linearSystem.D();
        } else {
            x6 = linearSystem.x(fVar.P);
            x7 = linearSystem.x(fVar.R);
            linearSystem.D();
        }
        return x7 - x6;
    }

    public boolean a(n.e eVar) {
        if (this.f2054a.contains(eVar)) {
            return false;
        }
        this.f2054a.add(eVar);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.f2054a.size();
        if (this.f2059f != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                m mVar = (m) arrayList.get(i6);
                if (this.f2059f == mVar.f2055b) {
                    g(this.f2057d, mVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f2055b;
    }

    public int d() {
        return this.f2057d;
    }

    public int f(LinearSystem linearSystem, int i6) {
        if (this.f2054a.size() == 0) {
            return 0;
        }
        return j(linearSystem, this.f2054a, i6);
    }

    public void g(int i6, m mVar) {
        ArrayList arrayList = this.f2054a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            n.e eVar = (n.e) obj;
            mVar.a(eVar);
            if (i6 == 0) {
                eVar.I0 = mVar.c();
            } else {
                eVar.J0 = mVar.c();
            }
        }
        this.f2059f = mVar.f2055b;
    }

    public void h(boolean z6) {
        this.f2056c = z6;
    }

    public void i(int i6) {
        this.f2057d = i6;
    }

    public String toString() {
        String str = e() + " [" + this.f2055b + "] <";
        ArrayList arrayList = this.f2054a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            str = str + " " + ((n.e) obj).t();
        }
        return str + " >";
    }
}
