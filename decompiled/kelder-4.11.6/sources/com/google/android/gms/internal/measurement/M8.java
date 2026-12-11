package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class M8 extends AbstractC0792c {

    /* renamed from: b, reason: collision with root package name */
    public final Map f7041b;

    public M8(AbstractC0842h abstractC0842h, AbstractC0842h abstractC0842h2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, abstractC0842h);
        d(linkedHashMap, abstractC0842h2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((r8) entry.getKey()).f7539c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f7041b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, AbstractC0842h abstractC0842h) {
        for (int i5 = 0; i5 < abstractC0842h.a(); i5++) {
            r8 h6 = abstractC0842h.h(i5);
            Object obj = linkedHashMap.get(h6);
            boolean z2 = h6.f7539c;
            Class cls = h6.f7538b;
            if (z2) {
                List list = (List) obj;
                if (list == null) {
                    list = new ArrayList();
                    linkedHashMap.put(h6, list);
                }
                list.add(cls.cast(abstractC0842h.i(i5)));
            } else {
                linkedHashMap.put(h6, cls.cast(abstractC0842h.i(i5)));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final void a(I8 i8, D8 d8) {
        for (Map.Entry entry : this.f7041b.entrySet()) {
            r8 r8Var = (r8) entry.getKey();
            Object value = entry.getValue();
            if (r8Var.f7539c) {
                i8.b(r8Var, ((List) value).iterator(), d8);
            } else {
                i8.a(r8Var, value, d8);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final int b() {
        return this.f7041b.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0792c
    public final Set c() {
        return this.f7041b.keySet();
    }
}
