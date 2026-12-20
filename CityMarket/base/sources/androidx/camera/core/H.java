package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FocusMeteringAction.java */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j0> f13470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<j0> f13471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<j0> f13472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13473d;

    /* JADX INFO: compiled from: FocusMeteringAction.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f13474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f13475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f13476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f13477d;

        public a(H h10) {
            ArrayList arrayList = new ArrayList();
            this.f13474a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f13475b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f13476c = arrayList3;
            this.f13477d = 5000L;
            arrayList.addAll(h10.f13470a);
            arrayList2.addAll(h10.f13471b);
            arrayList3.addAll(h10.f13472c);
            this.f13477d = h10.f13473d;
        }

        public a(j0 j0Var) {
            this(j0Var, 7);
        }

        public a(j0 j0Var, int i10) {
            ArrayList arrayList = new ArrayList();
            this.f13474a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f13475b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f13476c = arrayList3;
            this.f13477d = 5000L;
            D0.f.a("Point cannot be null.", j0Var != null);
            D0.f.a("Invalid metering mode " + i10, i10 >= 1 && i10 <= 7);
            if ((i10 & 1) != 0) {
                arrayList.add(j0Var);
            }
            if ((i10 & 2) != 0) {
                arrayList2.add(j0Var);
            }
            if ((i10 & 4) != 0) {
                arrayList3.add(j0Var);
            }
        }

        public final void a(int i10) {
            if ((i10 & 1) != 0) {
                this.f13474a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f13475b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f13476c.clear();
            }
        }
    }

    public H(a aVar) {
        this.f13470a = Collections.unmodifiableList(aVar.f13474a);
        this.f13471b = Collections.unmodifiableList(aVar.f13475b);
        this.f13472c = Collections.unmodifiableList(aVar.f13476c);
        this.f13473d = aVar.f13477d;
    }
}
