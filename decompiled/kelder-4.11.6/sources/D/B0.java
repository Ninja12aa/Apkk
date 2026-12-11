package D;

import V.C0195k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class B0 implements InterfaceC0105s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f893a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f894b;

    public /* synthetic */ B0(int i5, Object obj) {
        this.f893a = i5;
        this.f894b = obj;
    }

    @Override // D.InterfaceC0105s0
    public final void a(Object obj) {
        switch (this.f893a) {
            case 0:
                ((v0.a) this.f894b).accept(obj);
                return;
            case 1:
                ((V.E) this.f894b).f3249b.e((Boolean) obj);
                return;
            default:
                C0195k c0195k = (C0195k) obj;
                if (c0195k == null) {
                    throw new IllegalArgumentException("StreamInfo can't be null");
                }
                V.O o6 = (V.O) this.f894b;
                if (o6.f3306u == 3) {
                    return;
                }
                B5.a.b("VideoCapture", "Stream info update: old: " + o6.f3302q + " new: " + c0195k);
                C0195k c0195k2 = o6.f3302q;
                o6.f3302q = c0195k;
                C0091l c0091l = o6.f104g;
                c0091l.getClass();
                int i5 = c0195k2.f3373a;
                Set set = C0195k.f3371e;
                boolean contains = set.contains(Integer.valueOf(i5));
                int i6 = c0195k.f3373a;
                if ((!contains && !set.contains(Integer.valueOf(i6)) && i5 != i6) || (o6.f3310y && c0195k2.f3375c != null && c0195k.f3375c == null)) {
                    o6.M();
                    return;
                }
                int i7 = c0195k2.f3373a;
                if ((i7 != -1 && i6 == -1) || (i7 == -1 && i6 != -1)) {
                    o6.G(o6.f3303r, c0195k, c0091l);
                    Object[] objArr = {o6.f3303r.d()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    o6.D(Collections.unmodifiableList(arrayList));
                    o6.p();
                    return;
                }
                if (c0195k2.f3374b != c0195k.f3374b) {
                    o6.G(o6.f3303r, c0195k, c0091l);
                    Object[] objArr2 = {o6.f3303r.d()};
                    ArrayList arrayList2 = new ArrayList(1);
                    Object obj3 = objArr2[0];
                    Objects.requireNonNull(obj3);
                    arrayList2.add(obj3);
                    o6.D(Collections.unmodifiableList(arrayList2));
                    Iterator it = o6.f98a.iterator();
                    while (it.hasNext()) {
                        ((B.F0) it.next()).h(o6);
                    }
                    return;
                }
                return;
        }
    }

    @Override // D.InterfaceC0105s0
    public final void onError(Throwable th) {
        switch (this.f893a) {
            case 0:
                B5.a.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                break;
            case 1:
                C0102q0 c0102q0 = ((V.E) this.f894b).f3249b;
                c0102q0.getClass();
                c0102q0.e(new C0089k(th));
                break;
            default:
                B5.a.i("VideoCapture", "Receive onError from StreamState observer", th);
                break;
        }
    }
}
