package q5;

import Y2.AbstractC0411f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final o5.d[] f11567a = new o5.d[0];

    /* renamed from: b, reason: collision with root package name */
    public static final m5.a[] f11568b = new m5.a[0];

    public static final Set a(o5.d dVar) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        if (dVar instanceof b) {
            return ((b) dVar).f();
        }
        HashSet hashSet = new HashSet(dVar.d());
        int d4 = dVar.d();
        for (int i5 = 0; i5 < d4; i5++) {
            hashSet.add(dVar.e(i5));
        }
        return hashSet;
    }

    public static final o5.d[] b(List list) {
        o5.d[] dVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (dVarArr = (o5.d[]) list.toArray(new o5.d[0])) == null) ? f11567a : dVarArr;
    }

    public static final int c(o5.d dVar, o5.d[] typeParams) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        kotlin.jvm.internal.l.f(typeParams, "typeParams");
        int hashCode = (dVar.b().hashCode() * 31) + Arrays.hashCode(typeParams);
        int d4 = dVar.d();
        int i5 = 1;
        while (true) {
            int i6 = 0;
            if (!(d4 > 0)) {
                break;
            }
            int i7 = d4 - 1;
            int i8 = i5 * 31;
            String b2 = dVar.i(dVar.d() - d4).b();
            if (b2 != null) {
                i6 = b2.hashCode();
            }
            i5 = i8 + i6;
            d4 = i7;
        }
        int d6 = dVar.d();
        int i9 = 1;
        while (true) {
            if (!(d6 > 0)) {
                return (((hashCode * 31) + i5) * 31) + i9;
            }
            int i10 = d6 - 1;
            int i11 = i9 * 31;
            AbstractC0411f0 c6 = dVar.i(dVar.d() - d6).c();
            i9 = i11 + (c6 != null ? c6.hashCode() : 0);
            d6 = i10;
        }
    }

    public static final void d(int i5, int i6, o5.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i7 = (~i5) & i6;
        for (int i8 = 0; i8 < 32; i8++) {
            if ((i7 & 1) != 0) {
                arrayList.add(descriptor.e(i8));
            }
            i7 >>>= 1;
        }
        String serialName = descriptor.b();
        kotlin.jvm.internal.l.f(serialName, "serialName");
        throw new m5.b(arrayList, arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + serialName + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }
}
