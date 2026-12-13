package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class J extends L {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f11306c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.protobuf.L
    public final void a(Object obj, long j9) {
        Object unmodifiableList;
        List list = (List) v0.f11403c.i(obj, j9);
        if (list instanceof I) {
            unmodifiableList = ((I) list).b();
        } else {
            if (f11306c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC0616b0) && (list instanceof C)) {
                AbstractC0615b abstractC0615b = (AbstractC0615b) ((C) list);
                boolean z8 = abstractC0615b.f11335a;
                if (z8 && z8) {
                    abstractC0615b.f11335a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        v0.o(obj, j9, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.L
    public final void b(Object obj, long j9, Object obj2) {
        H h9;
        u0 u0Var = v0.f11403c;
        List list = (List) u0Var.i(obj2, j9);
        int size = list.size();
        List list2 = (List) u0Var.i(obj, j9);
        if (list2.isEmpty()) {
            list2 = list2 instanceof I ? new H(size) : ((list2 instanceof InterfaceC0616b0) && (list2 instanceof C)) ? ((C) list2).a(size) : new ArrayList(size);
            v0.o(obj, j9, list2);
        } else {
            if (f11306c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                v0.o(obj, j9, arrayList);
                h9 = arrayList;
            } else if (list2 instanceof q0) {
                H h10 = new H(list2.size() + size);
                h10.addAll((q0) list2);
                v0.o(obj, j9, h10);
                h9 = h10;
            } else if ((list2 instanceof InterfaceC0616b0) && (list2 instanceof C)) {
                C c3 = (C) list2;
                if (!((AbstractC0615b) c3).f11335a) {
                    list2 = c3.a(list2.size() + size);
                    v0.o(obj, j9, list2);
                }
            }
            list2 = h9;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        v0.o(obj, j9, list);
    }
}
