package androidx.recyclerview.widget;

import androidx.core.util.Pools$Pool;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ViewInfoStore {

    /* renamed from: a, reason: collision with root package name */
    final k.g f4181a = new k.g();

    /* renamed from: b, reason: collision with root package name */
    final k.d f4182b = new k.d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ProcessCallback {
        void a(RecyclerView.u uVar);

        void b(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2);

        void c(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2);

        void d(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d, reason: collision with root package name */
        static Pools$Pool f4183d = new androidx.core.util.d(20);

        /* renamed from: a, reason: collision with root package name */
        int f4184a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView.ItemAnimator.a f4185b;

        /* renamed from: c, reason: collision with root package name */
        RecyclerView.ItemAnimator.a f4186c;

        private a() {
        }

        static void a() {
            do {
            } while (f4183d.b() != null);
        }

        static a b() {
            a aVar = (a) f4183d.b();
            if (aVar == null) {
                return new a();
            }
            return aVar;
        }

        static void c(a aVar) {
            aVar.f4184a = 0;
            aVar.f4185b = null;
            aVar.f4186c = null;
            f4183d.a(aVar);
        }
    }

    private RecyclerView.ItemAnimator.a l(RecyclerView.u uVar, int i6) {
        a aVar;
        RecyclerView.ItemAnimator.a aVar2;
        int f6 = this.f4181a.f(uVar);
        if (f6 >= 0 && (aVar = (a) this.f4181a.m(f6)) != null) {
            int i7 = aVar.f4184a;
            if ((i7 & i6) != 0) {
                int i8 = (~i6) & i7;
                aVar.f4184a = i8;
                if (i6 == 4) {
                    aVar2 = aVar.f4185b;
                } else if (i6 == 8) {
                    aVar2 = aVar.f4186c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i8 & 12) == 0) {
                    this.f4181a.k(f6);
                    a.c(aVar);
                }
                return aVar2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar) {
        a aVar2 = (a) this.f4181a.get(uVar);
        if (aVar2 == null) {
            aVar2 = a.b();
            this.f4181a.put(uVar, aVar2);
        }
        aVar2.f4184a |= 2;
        aVar2.f4185b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.u uVar) {
        a aVar = (a) this.f4181a.get(uVar);
        if (aVar == null) {
            aVar = a.b();
            this.f4181a.put(uVar, aVar);
        }
        aVar.f4184a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j6, RecyclerView.u uVar) {
        this.f4182b.i(j6, uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar) {
        a aVar2 = (a) this.f4181a.get(uVar);
        if (aVar2 == null) {
            aVar2 = a.b();
            this.f4181a.put(uVar, aVar2);
        }
        aVar2.f4186c = aVar;
        aVar2.f4184a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar) {
        a aVar2 = (a) this.f4181a.get(uVar);
        if (aVar2 == null) {
            aVar2 = a.b();
            this.f4181a.put(uVar, aVar2);
        }
        aVar2.f4185b = aVar;
        aVar2.f4184a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f4181a.clear();
        this.f4182b.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.u g(long j6) {
        return (RecyclerView.u) this.f4182b.e(j6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(RecyclerView.u uVar) {
        a aVar = (a) this.f4181a.get(uVar);
        if (aVar != null && (aVar.f4184a & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(RecyclerView.u uVar) {
        a aVar = (a) this.f4181a.get(uVar);
        if (aVar != null && (aVar.f4184a & 4) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.u uVar) {
        p(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.ItemAnimator.a m(RecyclerView.u uVar) {
        return l(uVar, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.ItemAnimator.a n(RecyclerView.u uVar) {
        return l(uVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ProcessCallback processCallback) {
        for (int size = this.f4181a.size() - 1; size >= 0; size--) {
            RecyclerView.u uVar = (RecyclerView.u) this.f4181a.i(size);
            a aVar = (a) this.f4181a.k(size);
            int i6 = aVar.f4184a;
            if ((i6 & 3) == 3) {
                processCallback.a(uVar);
            } else if ((i6 & 1) != 0) {
                RecyclerView.ItemAnimator.a aVar2 = aVar.f4185b;
                if (aVar2 == null) {
                    processCallback.a(uVar);
                } else {
                    processCallback.c(uVar, aVar2, aVar.f4186c);
                }
            } else if ((i6 & 14) == 14) {
                processCallback.b(uVar, aVar.f4185b, aVar.f4186c);
            } else if ((i6 & 12) == 12) {
                processCallback.d(uVar, aVar.f4185b, aVar.f4186c);
            } else if ((i6 & 4) != 0) {
                processCallback.c(uVar, aVar.f4185b, null);
            } else if ((i6 & 8) != 0) {
                processCallback.b(uVar, aVar.f4185b, aVar.f4186c);
            }
            a.c(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(RecyclerView.u uVar) {
        a aVar = (a) this.f4181a.get(uVar);
        if (aVar == null) {
            return;
        }
        aVar.f4184a &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(RecyclerView.u uVar) {
        int l6 = this.f4182b.l() - 1;
        while (true) {
            if (l6 < 0) {
                break;
            }
            if (uVar == this.f4182b.m(l6)) {
                this.f4182b.k(l6);
                break;
            }
            l6--;
        }
        a aVar = (a) this.f4181a.remove(uVar);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
