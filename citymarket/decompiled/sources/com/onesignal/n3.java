package com.onesignal;

import com.onesignal.i1;
import com.onesignal.m3;
import com.onesignal.w3;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
class n3 {

    /* renamed from: a, reason: collision with root package name */
    i1 f25395a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f25396b = new ConcurrentHashMap();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25397a;

        static {
            int[] iArr = new int[m3.b.values().length];
            f25397a = iArr;
            try {
                iArr[m3.b.EQUAL_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25397a[m3.b.NOT_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25397a[m3.b.EXISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25397a[m3.b.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25397a[m3.b.NOT_EXISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25397a[m3.b.LESS_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25397a[m3.b.GREATER_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25397a[m3.b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25397a[m3.b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    n3(i1.c cVar) {
        this.f25395a = new i1(cVar);
    }

    private boolean a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!c((m3) it.next())) {
                return false;
            }
        }
        return true;
    }

    private boolean c(m3 m3Var) {
        m3.a aVar = m3Var.f25363b;
        if (aVar == m3.a.UNKNOWN) {
            return false;
        }
        if (aVar != m3.a.CUSTOM) {
            return this.f25395a.c(m3Var);
        }
        m3.b bVar = m3Var.f25365d;
        Object obj = this.f25396b.get(m3Var.f25364c);
        if (obj == null) {
            if (bVar == m3.b.NOT_EXISTS) {
                return true;
            }
            return bVar == m3.b.NOT_EQUAL_TO && m3Var.f25366e != null;
        }
        if (bVar == m3.b.EXISTS) {
            return true;
        }
        if (bVar == m3.b.NOT_EXISTS) {
            return false;
        }
        if (bVar == m3.b.CONTAINS) {
            return (obj instanceof Collection) && ((Collection) obj).contains(m3Var.f25366e);
        }
        if (obj instanceof String) {
            Object obj2 = m3Var.f25366e;
            if ((obj2 instanceof String) && i((String) obj2, (String) obj, bVar)) {
                return true;
            }
        }
        Object obj3 = m3Var.f25366e;
        return ((obj3 instanceof Number) && (obj instanceof Number) && g((Number) obj3, (Number) obj, bVar)) || f(m3Var.f25366e, obj, bVar);
    }

    private boolean f(Object obj, Object obj2, m3.b bVar) {
        if (obj == null) {
            return false;
        }
        if (!bVar.a()) {
            if ((obj2 instanceof String) && (obj instanceof Number)) {
                return h((Number) obj, (String) obj2, bVar);
            }
            return false;
        }
        String obj3 = obj.toString();
        String obj4 = obj2.toString();
        if (obj2 instanceof Number) {
            obj4 = new DecimalFormat("0.#").format(obj2);
        }
        return i(obj3, obj4, bVar);
    }

    private boolean g(Number number, Number number2, m3.b bVar) {
        double doubleValue = number.doubleValue();
        double doubleValue2 = number2.doubleValue();
        switch (a.f25397a[bVar.ordinal()]) {
            case 1:
                if (doubleValue2 == doubleValue) {
                }
                break;
            case 2:
                if (doubleValue2 != doubleValue) {
                }
                break;
            case 3:
            case 4:
            case 5:
                w3.g1(w3.w.ERROR, "Attempted to use an invalid operator with a numeric value: " + bVar.toString());
                break;
            case 6:
                if (doubleValue2 < doubleValue) {
                }
                break;
            case 7:
                if (doubleValue2 > doubleValue) {
                }
                break;
            case 8:
                if (doubleValue2 < doubleValue || doubleValue2 == doubleValue) {
                }
                break;
            case 9:
                if (doubleValue2 > doubleValue || doubleValue2 == doubleValue) {
                }
                break;
        }
        return false;
    }

    private boolean h(Number number, String str, m3.b bVar) {
        try {
            return g(Double.valueOf(number.doubleValue()), Double.valueOf(Double.parseDouble(str)), bVar);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean i(String str, String str2, m3.b bVar) {
        int i10 = a.f25397a[bVar.ordinal()];
        if (i10 == 1) {
            return str.equals(str2);
        }
        if (i10 == 2) {
            return !str.equals(str2);
        }
        w3.g1(w3.w.ERROR, "Attempted to use an invalid operator for a string trigger comparison: " + bVar.toString());
        return false;
    }

    boolean b(s1 s1Var) {
        if (s1Var.f25557c.size() == 0) {
            return true;
        }
        Iterator it = s1Var.f25557c.iterator();
        while (it.hasNext()) {
            if (a((ArrayList) it.next())) {
                return true;
            }
        }
        return false;
    }

    boolean d(s1 s1Var, Collection collection) {
        if (s1Var.f25557c == null) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = s1Var.f25557c.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((ArrayList) it2.next()).iterator();
                while (it3.hasNext()) {
                    m3 m3Var = (m3) it3.next();
                    if (str.equals(m3Var.f25364c) || str.equals(m3Var.f25362a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean e(s1 s1Var) {
        ArrayList arrayList = s1Var.f25557c;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = s1Var.f25557c.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) it.next()).iterator();
            while (it2.hasNext()) {
                m3.a aVar = ((m3) it2.next()).f25363b;
                if (aVar == m3.a.CUSTOM || aVar == m3.a.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }
}
