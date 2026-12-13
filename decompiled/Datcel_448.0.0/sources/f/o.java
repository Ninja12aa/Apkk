package f;

import O6.C0207h;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import l0.C0929L;
import l0.C0930M;
import l0.C0954m;
import l0.Z;
import l0.a0;
import x7.C1502k;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f11892b;

    public /* synthetic */ o(v vVar, int i9) {
        this.f11891a = i9;
        this.f11892b = vVar;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        C0710a backEvent = (C0710a) obj;
        switch (this.f11891a) {
            case 0:
                kotlin.jvm.internal.k.f(backEvent, "backEvent");
                v vVar = this.f11892b;
                y7.e eVar = vVar.f11909b;
                eVar.getClass();
                ListIterator listIterator = eVar.listIterator(eVar.f17857c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((C0207h) obj2).f5087a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0207h c0207h = (C0207h) obj2;
                if (vVar.f11910c != null) {
                    vVar.b();
                }
                vVar.f11910c = c0207h;
                if (c0207h != null) {
                    switch (c0207h.f5090d) {
                        case 1:
                            boolean J8 = C0930M.J(3);
                            C0930M c0930m = (C0930M) c0207h.f5091e;
                            if (J8) {
                                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + c0930m);
                            }
                            c0930m.w();
                            c0930m.x(new C0929L(c0930m), false);
                            break;
                        default:
                            kotlin.jvm.internal.k.f(backEvent, "backEvent");
                            break;
                    }
                }
                return C1502k.f17666a;
            default:
                kotlin.jvm.internal.k.f(backEvent, "backEvent");
                v vVar2 = this.f11892b;
                C0207h c0207h2 = vVar2.f11910c;
                if (c0207h2 == null) {
                    y7.e eVar2 = vVar2.f11909b;
                    eVar2.getClass();
                    ListIterator listIterator2 = eVar2.listIterator(eVar2.f17857c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((C0207h) obj3).f5087a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    c0207h2 = (C0207h) obj3;
                }
                if (c0207h2 != null) {
                    switch (c0207h2.f5090d) {
                        case 1:
                            boolean J9 = C0930M.J(2);
                            C0930M c0930m2 = (C0930M) c0207h2.f5091e;
                            if (J9) {
                                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + c0930m2);
                            }
                            if (c0930m2.f13777h != null) {
                                Iterator it = c0930m2.f(new ArrayList(Collections.singletonList(c0930m2.f13777h)), 0, 1).iterator();
                                while (it.hasNext()) {
                                    C0954m c0954m = (C0954m) it.next();
                                    c0954m.getClass();
                                    kotlin.jvm.internal.k.f(backEvent, "backEvent");
                                    if (C0930M.J(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f11839c);
                                    }
                                    ArrayList arrayList = c0954m.f13921c;
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        y7.m.M(arrayList2, ((a0) it2.next()).f13881k);
                                    }
                                    List c02 = y7.g.c0(y7.g.g0(arrayList2));
                                    int size = c02.size();
                                    for (int i9 = 0; i9 < size; i9++) {
                                        ((Z) c02.get(i9)).c(backEvent, c0954m.f13919a);
                                    }
                                }
                                Iterator it3 = c0930m2.f13781n.iterator();
                                if (it3.hasNext()) {
                                    it3.next().getClass();
                                    throw new ClassCastException();
                                }
                            }
                            break;
                        default:
                            kotlin.jvm.internal.k.f(backEvent, "backEvent");
                            break;
                    }
                }
                return C1502k.f17666a;
        }
    }
}
