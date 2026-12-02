package O2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import s0.C1647e;
import s0.C1649g;
import s0.C1654l;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class B7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0085 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(List list, C1654l c1654l, AbstractC1903c abstractC1903c) {
        C1647e c1647e;
        int i6;
        List list2;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        if (abstractC1903c instanceof C1647e) {
            C1647e c1647e2 = (C1647e) abstractC1903c;
            int i7 = c1647e2.f12676Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1647e2.f12676Z = i7 - Integer.MIN_VALUE;
                c1647e = c1647e2;
                Object obj = c1647e.f12675Y;
                Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1647e.f12676Z;
                if (i6 == 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            it = c1647e.f12674X;
                            ref$ObjectRef = (Ref$ObjectRef) c1647e.f12673Q;
                            try {
                                J7.b(obj);
                                ref$ObjectRef = ref$ObjectRef;
                            } catch (Throwable th2) {
                                Object obj3 = ref$ObjectRef.f11428H;
                                if (obj3 == null) {
                                    ref$ObjectRef.f11428H = th2;
                                    ref$ObjectRef = ref$ObjectRef;
                                } else {
                                    H7.a((Throwable) obj3, th2);
                                    ref$ObjectRef = ref$ObjectRef;
                                }
                            }
                            while (it.hasNext()) {
                                Function1 function1 = (Function1) it.next();
                                c1647e.f12673Q = ref$ObjectRef;
                                c1647e.f12674X = it;
                                c1647e.f12676Z = 2;
                                if (function1.invoke(c1647e) == obj2) {
                                    return obj2;
                                }
                            }
                            th = (Throwable) ref$ObjectRef.f11428H;
                            if (th == null) {
                                return C1686n.f12852a;
                            }
                            throw th;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) c1647e.f12673Q;
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    ArrayList arrayList = new ArrayList();
                    C1649g c1649g = new C1649g(list, arrayList, null);
                    c1647e.f12673Q = arrayList;
                    c1647e.f12676Z = 1;
                    if (c1654l.a(c1649g, c1647e) != obj2) {
                        list2 = arrayList;
                    } else {
                        return obj2;
                    }
                }
                Object obj4 = new Object();
                it = list2.iterator();
                ref$ObjectRef = obj4;
                while (it.hasNext()) {
                }
                th = (Throwable) ref$ObjectRef.f11428H;
                if (th == null) {
                }
            }
        }
        c1647e = new AbstractC1903c(abstractC1903c);
        Object obj5 = c1647e.f12675Y;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1647e.f12676Z;
        if (i6 == 0) {
        }
        Object obj42 = new Object();
        it = list2.iterator();
        ref$ObjectRef = obj42;
        while (it.hasNext()) {
        }
        th = (Throwable) ref$ObjectRef.f11428H;
        if (th == null) {
        }
    }
}
