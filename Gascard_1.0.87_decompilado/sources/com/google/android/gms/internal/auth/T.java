package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T extends V {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f6576c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.android.gms.internal.auth.V
    public final void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) w0.d(j, obj);
        if (list instanceof S) {
            unmodifiableList = ((S) list).a();
        } else if (f6576c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = Collections.unmodifiableList(list);
        }
        w0.j(j, obj, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.V
    public final void b(long j, Object obj, Object obj2) {
        Q q6;
        List list = (List) w0.d(j, obj2);
        int size = list.size();
        List list2 = (List) w0.d(j, obj);
        if (list2.isEmpty()) {
            if (list2 instanceof S) {
                list2 = new Q(size);
            } else {
                list2 = new ArrayList(size);
            }
            w0.j(j, obj, list2);
        } else {
            if (f6576c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                w0.j(j, obj, arrayList);
                q6 = arrayList;
            } else if (list2 instanceof r0) {
                Q q7 = new Q(list2.size() + size);
                q7.addAll(q7.f6575L.size(), (r0) list2);
                w0.j(j, obj, q7);
                q6 = q7;
            }
            list2 = q6;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        w0.j(j, obj, list);
    }
}
