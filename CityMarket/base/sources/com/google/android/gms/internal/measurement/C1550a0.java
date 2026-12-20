package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1550a0 extends AbstractC1567b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f17871b;

    public C1550a0(I i10, I i11, byte[] bArr) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, i10);
        d(linkedHashMap, i11);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((C1786o) entry.getKey()).f18191c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f17871b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, I i10) {
        for (int i11 = 0; i11 < i10.a(); i11++) {
            C1786o c1786oB = i10.b(i11);
            Object obj = linkedHashMap.get(c1786oB);
            boolean z10 = c1786oB.f18191c;
            Class cls = c1786oB.f18190b;
            if (z10) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(c1786oB, arrayList);
                }
                arrayList.add(cls.cast(i10.c(i11)));
            } else {
                linkedHashMap.put(c1786oB, cls.cast(i10.c(i11)));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final void a(P p10, D d10) {
        for (Map.Entry entry : this.f17871b.entrySet()) {
            C1786o c1786o = (C1786o) entry.getKey();
            Object value = entry.getValue();
            if (c1786o.f18191c) {
                p10.b(c1786o, ((List) value).iterator(), d10);
            } else {
                p10.a(c1786o, value, d10);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final int b() {
        return this.f17871b.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1567b0
    public final Set c() {
        return this.f17871b.keySet();
    }
}
