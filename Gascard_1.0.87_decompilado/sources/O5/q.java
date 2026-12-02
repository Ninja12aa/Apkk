package O5;

import P5.C0598s;
import P5.InterfaceC0590j;
import P5.S;
import P5.a0;
import U5.r;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function2 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3321H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f3322L;

    public /* synthetic */ q(int i6, Object obj) {
        this.f3321H = i6;
        this.f3322L = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        C1678f c1678f;
        Object obj4;
        switch (this.f3321H) {
            case 0:
                List list = (List) this.f3322L;
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                G5.i.f("$this$DelimitedRangesSequence", charSequence);
                if (list.size() == 1) {
                    int size = list.size();
                    if (size != 0) {
                        if (size == 1) {
                            String str = (String) list.get(0);
                            int l4 = h.l(charSequence, str, intValue, false, 4);
                            if (l4 >= 0) {
                                c1678f = new C1678f(Integer.valueOf(l4), str);
                                if (c1678f == null) {
                                    return null;
                                }
                                return new C1678f(c1678f.f12839H, Integer.valueOf(((String) c1678f.f12840L).length()));
                            }
                            c1678f = null;
                            if (c1678f == null) {
                            }
                        } else {
                            throw new IllegalArgumentException("List has more than one element.");
                        }
                    } else {
                        throw new NoSuchElementException("List is empty.");
                    }
                } else {
                    if (intValue < 0) {
                        intValue = 0;
                    }
                    L5.d dVar = new L5.d(intValue, charSequence.length(), 1);
                    boolean z3 = charSequence instanceof String;
                    int i6 = dVar.f1945M;
                    int i7 = dVar.f1944L;
                    if (z3) {
                        if ((i6 > 0 && intValue <= i7) || (i6 < 0 && i7 <= intValue)) {
                            int i8 = intValue;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str2 = (String) obj4;
                                        if (p.e(0, i8, str2.length(), str2, (String) charSequence, false)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str3 = (String) obj4;
                                if (str3 != null) {
                                    c1678f = new C1678f(Integer.valueOf(i8), str3);
                                } else if (i8 != i7) {
                                    i8 += i6;
                                }
                            }
                        }
                        c1678f = null;
                        if (c1678f == null) {
                        }
                    } else {
                        if ((i6 > 0 && intValue <= i7) || (i6 < 0 && i7 <= intValue)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str4 = (String) obj3;
                                        if (h.o(str4, charSequence, intValue, str4.length(), false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str5 = (String) obj3;
                                if (str5 != null) {
                                    c1678f = new C1678f(Integer.valueOf(intValue), str5);
                                } else if (intValue != i7) {
                                    intValue += i6;
                                }
                            }
                            if (c1678f == null) {
                            }
                        }
                        c1678f = null;
                        if (c1678f == null) {
                        }
                    }
                }
            default:
                T5.k kVar = (T5.k) this.f3322L;
                int intValue2 = ((Integer) obj).intValue();
                v5.h hVar = (v5.h) obj2;
                v5.i key = hVar.getKey();
                v5.h c6 = kVar.f4283X.c(key);
                if (key != C0598s.f3816L) {
                    if (hVar != c6) {
                        intValue2 = Integer.MIN_VALUE;
                    }
                    intValue2++;
                } else {
                    S s6 = (S) c6;
                    S s7 = (S) hVar;
                    while (true) {
                        S s8 = null;
                        if (s7 == null) {
                            s7 = null;
                        } else if (s7 != s6 && (s7 instanceof r)) {
                            InterfaceC0590j interfaceC0590j = (InterfaceC0590j) a0.f3781L.get((r) s7);
                            if (interfaceC0590j != null) {
                                s8 = interfaceC0590j.getParent();
                            }
                            s7 = s8;
                        }
                    }
                    if (s7 != s6) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + s7 + ", expected child of " + s6 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                return Integer.valueOf(intValue2);
        }
    }
}
