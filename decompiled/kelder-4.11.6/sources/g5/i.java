package g5;

import F4.p;
import G4.s;
import a5.o;
import c5.AbstractC0767v;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class i extends K4.c implements f5.f {

    /* renamed from: S, reason: collision with root package name */
    public final f5.f f9849S;

    /* renamed from: T, reason: collision with root package name */
    public final I4.k f9850T;

    /* renamed from: U, reason: collision with root package name */
    public final int f9851U;

    /* renamed from: V, reason: collision with root package name */
    public I4.k f9852V;

    /* renamed from: W, reason: collision with root package name */
    public I4.f f9853W;

    public i(f5.f fVar, I4.k kVar) {
        super(g.f9847S, I4.l.f2130S);
        this.f9849S = fVar;
        this.f9850T = kVar;
        this.f9851U = ((Number) kVar.q(0, new I4.c(5))).intValue();
    }

    public final Object a(I4.f fVar, Object obj) {
        List list;
        int i5;
        Comparable comparable;
        String str;
        I4.k context = fVar.getContext();
        AbstractC0767v.d(context);
        I4.k kVar = this.f9852V;
        if (kVar != context) {
            if (kVar instanceof e) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((e) kVar).f9846T + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                kotlin.jvm.internal.l.f(str2, "<this>");
                a5.d dVar = new a5.d(str2);
                if (dVar.hasNext()) {
                    Object next = dVar.next();
                    if (dVar.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (dVar.hasNext()) {
                            arrayList.add(dVar.next());
                        }
                        list = arrayList;
                    } else {
                        list = G4.l.e(next);
                    }
                } else {
                    list = s.f1729S;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!o.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(G4.m.i(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (true) {
                    i5 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str3 = (String) it.next();
                    int length = str3.length();
                    while (true) {
                        if (i5 >= length) {
                            i5 = -1;
                            break;
                        }
                        char charAt = str3.charAt(i5);
                        if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                            break;
                        }
                        i5++;
                    }
                    if (i5 == -1) {
                        i5 = str3.length();
                    }
                    arrayList3.add(Integer.valueOf(i5));
                }
                Iterator it2 = arrayList3.iterator();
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
                list.size();
                int d4 = G4.l.d(list);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        G4.l.h();
                        throw null;
                    }
                    String str4 = (String) obj3;
                    if ((i5 == 0 || i5 == d4) && o.h(str4)) {
                        str = null;
                    } else {
                        kotlin.jvm.internal.l.f(str4, "<this>");
                        if (intValue < 0) {
                            throw new IllegalArgumentException(AbstractC1781v.c(intValue, "Requested character count ", " is less than zero.").toString());
                        }
                        int length3 = str4.length();
                        if (intValue <= length3) {
                            length3 = intValue;
                        }
                        str = str4.substring(length3);
                        kotlin.jvm.internal.l.e(str, "substring(...)");
                    }
                    if (str != null) {
                        arrayList4.add(str);
                    }
                    i5 = i6;
                }
                StringBuilder sb = new StringBuilder(length2);
                G4.k.o(arrayList4, sb, "\n", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.q(0, new a5.n(1, this))).intValue() != this.f9851U) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f9850T + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f9852V = context;
        }
        this.f9853W = fVar;
        j jVar = k.f9855a;
        f5.f fVar2 = this.f9849S;
        kotlin.jvm.internal.l.d(fVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        jVar.getClass();
        Object emit = fVar2.emit(obj, this);
        if (!kotlin.jvm.internal.l.a(emit, J4.a.f2168S)) {
            this.f9853W = null;
        }
        return emit;
    }

    @Override // f5.f
    public final Object emit(Object obj, I4.f fVar) {
        try {
            Object a3 = a(fVar, obj);
            return a3 == J4.a.f2168S ? a3 : p.f1660a;
        } catch (Throwable th) {
            this.f9852V = new e(fVar.getContext(), th);
            throw th;
        }
    }

    @Override // K4.a, K4.d
    public final K4.d getCallerFrame() {
        I4.f fVar = this.f9853W;
        if (fVar instanceof K4.d) {
            return (K4.d) fVar;
        }
        return null;
    }

    @Override // K4.c, I4.f
    public final I4.k getContext() {
        I4.k kVar = this.f9852V;
        return kVar == null ? I4.l.f2130S : kVar;
    }

    @Override // K4.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Throwable a3 = F4.j.a(obj);
        if (a3 != null) {
            this.f9852V = new e(getContext(), a3);
        }
        I4.f fVar = this.f9853W;
        if (fVar != null) {
            fVar.resumeWith(obj);
        }
        return J4.a.f2168S;
    }
}
