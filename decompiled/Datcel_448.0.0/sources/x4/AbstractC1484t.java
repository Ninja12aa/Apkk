package x4;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import org.apache.tika.fork.ForkServer;

/* renamed from: x4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1484t {
    public static int a(int i9) {
        if (i9 >= 3) {
            return i9 < 1073741824 ? (int) Math.ceil(i9 / 0.75d) : com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        d(i9, "expectedSize");
        return i9 + 1;
    }

    public static void b(int i9, Object[] objArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(h.e.i(i10, "at index "));
            }
        }
    }

    public static void c(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void d(int i9, String str) {
        if (i9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i9);
    }

    public static Object e(int i9) {
        if (i9 < 2 || i9 > 1073741824 || Integer.highestOneBit(i9) != i9) {
            throw new IllegalArgumentException(h.e.i(i9, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i9 <= 256 ? new byte[i9] : i9 <= 65536 ? new short[i9] : new int[i9];
    }

    public static boolean f(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean g(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static s0 h(Set set, w4.e eVar) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof s0)) {
                set.getClass();
                return new s0(set, eVar);
            }
            s0 s0Var = (s0) set;
            w4.e eVar2 = s0Var.f17599b;
            eVar2.getClass();
            return new s0(s0Var.f17598a, new w4.f(Arrays.asList(eVar2, eVar)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof s0)) {
            set2.getClass();
            return new t0(set2, eVar);
        }
        s0 s0Var2 = (s0) set2;
        w4.e eVar3 = s0Var2.f17599b;
        eVar3.getClass();
        return new t0((SortedSet) s0Var2.f17598a, new w4.f(Arrays.asList(eVar3, eVar)));
    }

    public static Object i(AbstractCollection abstractCollection, String str) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object j(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static int k(Set set) {
        Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i9 = ~(~(i9 + (next != null ? next.hashCode() : 0)));
        }
        return i9;
    }

    public static r0 l(AbstractC1461W abstractC1461W, AbstractC1461W abstractC1461W2) {
        if (abstractC1461W == null) {
            throw new NullPointerException("set1");
        }
        if (abstractC1461W2 != null) {
            return new r0(abstractC1461W, abstractC1461W2);
        }
        throw new NullPointerException("set2");
    }

    public static int m(int i9, int i10, int i11) {
        return (i9 & (~i11)) | (i10 & i11);
    }

    public static ArrayList n(Object... objArr) {
        int length = objArr.length;
        d(length, "arraySize");
        ArrayList arrayList = new ArrayList(D3.c.U(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r9 = r6 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r5 != (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        t(r12, r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r13[r5] = m(r13[r5], r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int o(Object obj, Object obj2, int i9, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int r9 = r(obj);
        int i10 = r9 & i9;
        int s5 = s(i10, obj3);
        if (s5 != 0) {
            int i11 = ~i9;
            int i12 = r9 & i11;
            int i13 = -1;
            while (true) {
                int i14 = s5 - 1;
                int i15 = iArr[i14];
                if ((i15 & i11) != i12 || !t2.c.i(obj, objArr[i14]) || (objArr2 != null && !t2.c.i(obj2, objArr2[i14]))) {
                    int i16 = i15 & i9;
                    if (i16 == 0) {
                        break;
                    }
                    i13 = i14;
                    s5 = i16;
                }
            }
        }
        return -1;
    }

    public static void p(List list, w4.e eVar, int i9, int i10) {
        for (int size = list.size() - 1; size > i10; size--) {
            if (eVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            list.remove(i11);
        }
    }

    public static int q(int i9) {
        return (int) (Integer.rotateLeft((int) (i9 * (-862048943)), 15) * 461845907);
    }

    public static int r(Object obj) {
        return q(obj == null ? 0 : obj.hashCode());
    }

    public static int s(int i9, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i9] & ForkServer.ERROR : obj instanceof short[] ? ((short[]) obj)[i9] & 65535 : ((int[]) obj)[i9];
    }

    public static void t(Object obj, int i9, int i10) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i9] = (byte) i10;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i9] = (short) i10;
        } else {
            ((int[]) obj)[i9] = i10;
        }
    }

    public static AbstractList u(List list, w4.d dVar) {
        return list != null ? new b0(list, dVar) : new c0(list, dVar);
    }
}
