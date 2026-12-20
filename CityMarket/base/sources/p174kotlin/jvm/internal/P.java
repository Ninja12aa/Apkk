package p174kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.f;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p203md.g;
import p203md.h;
import p203md.i;
import p203md.j;
import p203md.k;
import p203md.l;
import p203md.m;
import p203md.n;
import p203md.o;
import p203md.p;
import p203md.q;
import p203md.r;
import p203md.s;
import p203md.t;
import p219nd.a;
import p219nd.b;
import p219nd.c;
import p219nd.d;
import p219nd.e;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes3.dex */
public class P {
    public static Collection a(Collection collection) {
        if ((collection instanceof a) && !(collection instanceof b)) {
            g(collection, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return collection;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, P.class.getName());
            throw e10;
        }
    }

    public static List b(List list) {
        if ((list instanceof a) && !(list instanceof c)) {
            g(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, P.class.getName());
            throw e10;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof a) && !(obj instanceof d)) {
            g(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, P.class.getName());
            throw e10;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof a) && !(obj instanceof e)) {
            g(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, P.class.getName());
            throw e10;
        }
    }

    public static void e(int i10, Object obj) {
        if (obj == null || f(i10, obj)) {
            return;
        }
        g(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static boolean f(int i10, Object obj) {
        int arity;
        if (!(obj instanceof f)) {
            return false;
        }
        if (obj instanceof InterfaceC2985n) {
            arity = ((InterfaceC2985n) obj).getArity();
        } else if (obj instanceof Function0) {
            arity = 0;
        } else if (obj instanceof Function1) {
            arity = 1;
        } else if (obj instanceof Function2) {
            arity = 2;
        } else if (obj instanceof n) {
            arity = 3;
        } else if (obj instanceof o) {
            arity = 4;
        } else if (obj instanceof p) {
            arity = 5;
        } else if (obj instanceof q) {
            arity = 6;
        } else if (obj instanceof r) {
            arity = 7;
        } else if (obj instanceof s) {
            arity = 8;
        } else if (obj instanceof t) {
            arity = 9;
        } else if (obj instanceof p203md.a) {
            arity = 10;
        } else if (obj instanceof p203md.b) {
            arity = 11;
        } else if (obj instanceof p203md.c) {
            arity = 12;
        } else if (obj instanceof p203md.d) {
            arity = 13;
        } else if (obj instanceof p203md.e) {
            arity = 14;
        } else if (obj instanceof p203md.f) {
            arity = 15;
        } else if (obj instanceof g) {
            arity = 16;
        } else if (obj instanceof h) {
            arity = 17;
        } else if (obj instanceof i) {
            arity = 18;
        } else if (obj instanceof j) {
            arity = 19;
        } else if (obj instanceof k) {
            arity = 20;
        } else if (obj instanceof l) {
            arity = 21;
        } else {
            arity = obj instanceof m ? 22 : -1;
        }
        return arity == i10;
    }

    public static void g(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(Dc.a.l(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        Intrinsics.i(classCastException, P.class.getName());
        throw classCastException;
    }
}
