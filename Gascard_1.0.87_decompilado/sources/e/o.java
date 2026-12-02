package e;

import B0.C0052o;
import B0.O;
import B0.X;
import B0.Y;
import B0.j0;
import B0.k0;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import s5.C1686n;
import t5.AbstractC1729h;
import t5.AbstractC1735n;
import t5.C1727f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7237H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ w f7238L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(w wVar, int i6) {
        super(1);
        this.f7237H = i6;
        this.f7238L = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f7237H) {
            case 0:
                G5.i.f("backEvent", (C0910b) obj);
                w wVar = this.f7238L;
                C1727f c1727f = wVar.f7255b;
                ListIterator listIterator = c1727f.listIterator(c1727f.d());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((O) obj2).f426a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                O o6 = (O) obj2;
                if (wVar.f7256c != null) {
                    wVar.a();
                }
                wVar.f7256c = o6;
                if (o6 != null) {
                    Y y2 = o6.f429d;
                    if (Y.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + y2);
                    }
                    y2.x();
                    y2.y(new X(y2), false);
                }
                return C1686n.f12852a;
            default:
                C0910b c0910b = (C0910b) obj;
                G5.i.f("backEvent", c0910b);
                w wVar2 = this.f7238L;
                O o7 = wVar2.f7256c;
                if (o7 == null) {
                    C1727f c1727f2 = wVar2.f7255b;
                    ListIterator listIterator2 = c1727f2.listIterator(c1727f2.d());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((O) obj3).f426a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    o7 = (O) obj3;
                }
                if (o7 != null) {
                    Y y6 = o7.f429d;
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + y6);
                    }
                    if (y6.f462h != null) {
                        Iterator it = y6.f(new ArrayList(Collections.singletonList(y6.f462h)), 0, 1).iterator();
                        while (it.hasNext()) {
                            C0052o c0052o = (C0052o) it.next();
                            c0052o.getClass();
                            if (Y.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c0910b.f7190c);
                            }
                            ArrayList arrayList = c0052o.f606c;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                AbstractC1735n.h(((k0) it2.next()).f599k, arrayList2);
                            }
                            List x6 = AbstractC1729h.x(AbstractC1729h.A(arrayList2));
                            int size = x6.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                ((j0) x6.get(i6)).c(c0910b, c0052o.f604a);
                            }
                        }
                        Iterator it3 = y6.f466m.iterator();
                        if (it3.hasNext()) {
                            it3.next().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                return C1686n.f12852a;
        }
    }
}
