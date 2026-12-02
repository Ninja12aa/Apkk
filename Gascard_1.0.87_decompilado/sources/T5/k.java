package T5;

import B.AbstractC0025m0;
import O2.U7;
import O5.q;
import P5.AbstractC0603x;
import P5.C0596p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s5.AbstractC1680h;
import s5.C1686n;
import t5.AbstractC1729h;
import t5.AbstractC1730i;
import t5.AbstractC1731j;
import t5.p;
import w5.EnumC1877a;
import x5.AbstractC1903c;
import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1903c implements S5.e {

    /* renamed from: Q, reason: collision with root package name */
    public final S5.e f4282Q;

    /* renamed from: X, reason: collision with root package name */
    public final v5.j f4283X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f4284Y;

    /* renamed from: Z, reason: collision with root package name */
    public v5.j f4285Z;

    /* renamed from: a0, reason: collision with root package name */
    public v5.e f4286a0;

    public k(S5.e eVar, v5.j jVar) {
        super(i.f4280H, v5.k.f13850H);
        this.f4282Q = eVar;
        this.f4283X = jVar;
        this.f4284Y = ((Number) jVar.E(0, new C0596p(3))).intValue();
    }

    @Override // S5.e
    public final Object c(Object obj, v5.e eVar) {
        try {
            Object k6 = k(eVar, obj);
            if (k6 == EnumC1877a.COROUTINE_SUSPENDED) {
                return k6;
            }
            return C1686n.f12852a;
        } catch (Throwable th) {
            this.f4285Z = new g(th, eVar.getContext());
            throw th;
        }
    }

    @Override // x5.AbstractC1901a, x5.InterfaceC1904d
    public final InterfaceC1904d d() {
        v5.e eVar = this.f4286a0;
        if (eVar instanceof InterfaceC1904d) {
            return (InterfaceC1904d) eVar;
        }
        return null;
    }

    @Override // x5.AbstractC1901a
    public final StackTraceElement g() {
        return null;
    }

    @Override // x5.AbstractC1903c, v5.e
    public final v5.j getContext() {
        v5.j jVar = this.f4285Z;
        if (jVar == null) {
            return v5.k.f13850H;
        }
        return jVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        Throwable a6 = AbstractC1680h.a(obj);
        if (a6 != null) {
            this.f4285Z = new g(a6, getContext());
        }
        v5.e eVar = this.f4286a0;
        if (eVar != null) {
            eVar.resumeWith(obj);
        }
        return EnumC1877a.COROUTINE_SUSPENDED;
    }

    public final Object k(v5.e eVar, Object obj) {
        List list;
        Comparable comparable;
        int i6;
        String str;
        v5.j context = eVar.getContext();
        AbstractC0603x.b(context);
        v5.j jVar = this.f4285Z;
        if (jVar != context) {
            int i7 = 0;
            if (jVar instanceof g) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((g) jVar).f4279L + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                G5.i.f("<this>", str2);
                O5.d dVar = new O5.d(str2);
                if (!dVar.hasNext()) {
                    list = p.f13078H;
                } else {
                    Object next = dVar.next();
                    if (!dVar.hasNext()) {
                        list = U7.a(next);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (dVar.hasNext()) {
                            arrayList.add(dVar.next());
                        }
                        list = arrayList;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!O5.h.m((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    int length = str3.length();
                    int i8 = 0;
                    while (true) {
                        if (i8 < length) {
                            char charAt = str3.charAt(i8);
                            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                                break;
                            }
                            i8++;
                        } else {
                            i8 = -1;
                            break;
                        }
                    }
                    if (i8 == -1) {
                        i8 = str3.length();
                    }
                    arrayList3.add(Integer.valueOf(i8));
                }
                Iterator it2 = arrayList3.iterator();
                if (!it2.hasNext()) {
                    comparable = null;
                } else {
                    comparable = (Comparable) it2.next();
                    while (it2.hasNext()) {
                        Comparable comparable2 = (Comparable) it2.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                }
                Integer num = (Integer) comparable;
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = 0;
                }
                int length2 = str2.length();
                list.size();
                int c6 = AbstractC1730i.c(list);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list) {
                    int i9 = i7 + 1;
                    if (i7 >= 0) {
                        String str4 = (String) obj3;
                        if ((i7 == 0 || i7 == c6) && O5.h.m(str4)) {
                            str = null;
                        } else {
                            G5.i.f("<this>", str4);
                            if (i6 >= 0) {
                                int length3 = str4.length();
                                if (i6 <= length3) {
                                    length3 = i6;
                                }
                                str = str4.substring(length3);
                                G5.i.e("substring(...)", str);
                            } else {
                                throw new IllegalArgumentException(AbstractC0025m0.k("Requested character count ", i6, " is less than zero.").toString());
                            }
                        }
                        if (str != null) {
                            arrayList4.add(str);
                        }
                        i7 = i9;
                    } else {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                }
                StringBuilder sb = new StringBuilder(length2);
                AbstractC1729h.p(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.E(0, new q(1, this))).intValue() == this.f4284Y) {
                this.f4285Z = context;
            } else {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f4283X + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
        }
        this.f4286a0 = eVar;
        F5.n nVar = m.f4288a;
        S5.e eVar2 = this.f4282Q;
        G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>", eVar2);
        Object a6 = nVar.a(eVar2, obj, this);
        if (!G5.i.a(a6, EnumC1877a.COROUTINE_SUSPENDED)) {
            this.f4286a0 = null;
        }
        return a6;
    }
}
