package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class H extends J {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f10808c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(long j9, Object obj, int i9) {
        List list = (List) p0.f10902c.i(obj, j9);
        if (list.isEmpty()) {
            List f9 = list instanceof G ? new F(i9) : ((list instanceof Z) && (list instanceof A)) ? ((A) list).a(i9) : new ArrayList(i9);
            p0.p(obj, j9, f9);
            return f9;
        }
        if (f10808c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i9);
            arrayList.addAll(list);
            p0.p(obj, j9, arrayList);
            return arrayList;
        }
        if (list instanceof k0) {
            F f10 = new F(list.size() + i9);
            f10.addAll((k0) list);
            p0.p(obj, j9, f10);
            return f10;
        }
        if ((list instanceof Z) && (list instanceof A)) {
            A a2 = (A) list;
            if (!((AbstractC0586b) a2).f10841a) {
                A a4 = a2.a(list.size() + i9);
                p0.p(obj, j9, a4);
                return a4;
            }
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void a(Object obj, long j9) {
        Object unmodifiableList;
        List list = (List) p0.f10902c.i(obj, j9);
        if (list instanceof G) {
            unmodifiableList = ((G) list).b();
        } else {
            if (f10808c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof Z) && (list instanceof A)) {
                AbstractC0586b abstractC0586b = (AbstractC0586b) ((A) list);
                if (abstractC0586b.f10841a) {
                    abstractC0586b.f10841a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        p0.p(obj, j9, unmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void b(Object obj, long j9, Object obj2) {
        List list = (List) p0.f10902c.i(obj2, j9);
        List d4 = d(j9, obj, list.size());
        int size = d4.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d4.addAll(list);
        }
        if (size > 0) {
            list = d4;
        }
        p0.p(obj, j9, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final List c(Object obj, long j9) {
        return d(j9, obj, 10);
    }
}
