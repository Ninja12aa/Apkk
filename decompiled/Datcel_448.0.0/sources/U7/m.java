package U7;

import Q7.E;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class m extends B7.c implements T7.e {

    /* renamed from: a, reason: collision with root package name */
    public final T7.e f6870a;

    /* renamed from: b, reason: collision with root package name */
    public final z7.k f6871b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6872c;

    /* renamed from: d, reason: collision with root package name */
    public z7.k f6873d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1572f f6874e;

    public m(T7.e eVar, z7.k kVar) {
        super(j.f6867a, z7.l.f18074a);
        this.f6870a = eVar;
        this.f6871b = kVar;
        this.f6872c = ((Number) kVar.fold(0, l.f6869a)).intValue();
    }

    @Override // T7.e
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        try {
            Object b9 = b(interfaceC1572f, obj);
            return b9 == A7.a.f168a ? b9 : C1502k.f17666a;
        } catch (Throwable th) {
            this.f6873d = new h(th, interfaceC1572f.getContext());
            throw th;
        }
    }

    public final Object b(InterfaceC1572f interfaceC1572f, Object obj) {
        Comparable comparable;
        String str;
        z7.k context = interfaceC1572f.getContext();
        E.g(context);
        z7.k kVar = this.f6873d;
        if (kVar != context) {
            int i9 = 0;
            if (kVar instanceof h) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((h) kVar).f6865a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                kotlin.jvm.internal.k.f(str2, "<this>");
                List L8 = O7.g.L(new O7.h(str2, 2));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : L8) {
                    if (!P7.h.J((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(y7.i.L(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    int length = str3.length();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        }
                        char charAt = str3.charAt(i10);
                        if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 == -1) {
                        i10 = str3.length();
                    }
                    arrayList2.add(Integer.valueOf(i10));
                }
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    comparable = (Comparable) it2.next();
                    while (it2.hasNext()) {
                        Comparable comparable2 = (Comparable) it2.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int intValue = num != null ? num.intValue() : 0;
                int length2 = str2.length();
                L8.size();
                int J8 = y7.h.J(L8);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : L8) {
                    int i11 = i9 + 1;
                    if (i9 < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str4 = (String) obj3;
                    if ((i9 == 0 || i9 == J8) && P7.h.J(str4)) {
                        str = null;
                    } else {
                        kotlin.jvm.internal.k.f(str4, "<this>");
                        if (intValue < 0) {
                            throw new IllegalArgumentException(U4.e.g("Requested character count ", intValue, " is less than zero.").toString());
                        }
                        int length3 = str4.length();
                        if (intValue <= length3) {
                            length3 = intValue;
                        }
                        str = str4.substring(length3);
                        kotlin.jvm.internal.k.e(str, "substring(...)");
                    }
                    if (str != null) {
                        arrayList3.add(str);
                    }
                    i9 = i11;
                }
                StringBuilder sb = new StringBuilder(length2);
                y7.g.S(arrayList3, sb, "\n", StringUtils.EMPTY, StringUtils.EMPTY, "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new p(this, 0))).intValue() != this.f6872c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f6871b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f6873d = context;
        }
        this.f6874e = interfaceC1572f;
        n nVar = o.f6876a;
        T7.e eVar = this.f6870a;
        kotlin.jvm.internal.k.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        nVar.getClass();
        Object a2 = eVar.a(obj, this);
        if (!kotlin.jvm.internal.k.a(a2, A7.a.f168a)) {
            this.f6874e = null;
        }
        return a2;
    }

    @Override // B7.a, B7.d
    public final B7.d getCallerFrame() {
        InterfaceC1572f interfaceC1572f = this.f6874e;
        if (interfaceC1572f instanceof B7.d) {
            return (B7.d) interfaceC1572f;
        }
        return null;
    }

    @Override // B7.c, z7.InterfaceC1572f
    public final z7.k getContext() {
        z7.k kVar = this.f6873d;
        return kVar == null ? z7.l.f18074a : kVar;
    }

    @Override // B7.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Throwable a2 = C1498g.a(obj);
        if (a2 != null) {
            this.f6873d = new h(a2, getContext());
        }
        InterfaceC1572f interfaceC1572f = this.f6874e;
        if (interfaceC1572f != null) {
            interfaceC1572f.resumeWith(obj);
        }
        return A7.a.f168a;
    }
}
