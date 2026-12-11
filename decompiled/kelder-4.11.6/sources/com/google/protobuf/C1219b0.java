package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219b0 extends AbstractC1223d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f8333c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(Object obj, long j, int i5) {
        List list = (List) R0.f8292c.k(j, obj);
        if (list.isEmpty()) {
            List z2 = list instanceof InterfaceC1217a0 ? new Z(i5) : ((list instanceof InterfaceC1260w0) && (list instanceof U)) ? ((U) list).d(i5) : new ArrayList(i5);
            R0.p(j, obj, z2);
            return z2;
        }
        if (f8333c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i5);
            arrayList.addAll(list);
            R0.p(j, obj, arrayList);
            return arrayList;
        }
        if (list instanceof M0) {
            Z z6 = new Z(list.size() + i5);
            z6.addAll((M0) list);
            R0.p(j, obj, z6);
            return z6;
        }
        if ((list instanceof InterfaceC1260w0) && (list instanceof U)) {
            U u3 = (U) list;
            if (!((AbstractC1222d) u3).f8334S) {
                U d4 = u3.d(list.size() + i5);
                R0.p(j, obj, d4);
                return d4;
            }
        }
        return list;
    }

    @Override // com.google.protobuf.AbstractC1223d0
    public final void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) R0.f8292c.k(j, obj);
        if (list instanceof InterfaceC1217a0) {
            unmodifiableList = ((InterfaceC1217a0) list).h();
        } else {
            if (f8333c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC1260w0) && (list instanceof U)) {
                AbstractC1222d abstractC1222d = (AbstractC1222d) ((U) list);
                boolean z2 = abstractC1222d.f8334S;
                if (z2 && z2) {
                    abstractC1222d.f8334S = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        R0.p(j, obj, unmodifiableList);
    }

    @Override // com.google.protobuf.AbstractC1223d0
    public final void b(long j, Object obj, Object obj2) {
        List list = (List) R0.f8292c.k(j, obj2);
        List d4 = d(obj, j, list.size());
        int size = d4.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d4.addAll(list);
        }
        if (size > 0) {
            list = d4;
        }
        R0.p(j, obj, list);
    }

    @Override // com.google.protobuf.AbstractC1223d0
    public final List c(long j, Object obj) {
        return d(obj, j, 10);
    }
}
