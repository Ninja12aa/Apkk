package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K extends M {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f6969c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(int i6, long j, Object obj) {
        List arrayList;
        List list = (List) u0.f7068c.i(j, obj);
        if (list.isEmpty()) {
            if (list instanceof J) {
                arrayList = new I(i6);
            } else if ((list instanceof c0) && (list instanceof E)) {
                arrayList = ((E) list).o(i6);
            } else {
                arrayList = new ArrayList(i6);
            }
            u0.p(j, obj, arrayList);
            return arrayList;
        }
        if (f6969c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList2 = new ArrayList(list.size() + i6);
            arrayList2.addAll(list);
            u0.p(j, obj, arrayList2);
            return arrayList2;
        }
        if (list instanceof p0) {
            I i7 = new I(list.size() + i6);
            i7.addAll((p0) list);
            u0.p(j, obj, i7);
            return i7;
        }
        if ((list instanceof c0) && (list instanceof E)) {
            E e5 = (E) list;
            if (!((AbstractC0874b) e5).f7000H) {
                E o6 = e5.o(list.size() + i6);
                u0.p(j, obj, o6);
                return o6;
            }
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) u0.f7068c.i(j, obj);
        if (list instanceof J) {
            unmodifiableList = ((J) list).t();
        } else if (!f6969c.isAssignableFrom(list.getClass())) {
            if ((list instanceof c0) && (list instanceof E)) {
                AbstractC0874b abstractC0874b = (AbstractC0874b) ((E) list);
                if (abstractC0874b.f7000H) {
                    abstractC0874b.f7000H = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        } else {
            return;
        }
        u0.p(j, obj, unmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final void b(long j, Object obj, Object obj2) {
        List list = (List) u0.f7068c.i(j, obj2);
        List d6 = d(list.size(), j, obj);
        int size = d6.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d6.addAll(list);
        }
        if (size > 0) {
            list = d6;
        }
        u0.p(j, obj, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final List c(long j, Object obj) {
        return d(10, j, obj);
    }
}
