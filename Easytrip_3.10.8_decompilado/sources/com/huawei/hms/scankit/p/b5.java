package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MultiFormatUPCEANReader.java */
/* loaded from: classes5.dex */
public final class b5 extends g5 {
    private final q7[] a;

    public b5(Map<l1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(l1.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new o2());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new l7());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new q2());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new s7());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new o2());
            arrayList.add(new q2());
            arrayList.add(new s7());
        }
        this.a = (q7[]) arrayList.toArray(new q7[arrayList.size()]);
    }

    @Override // com.huawei.hms.scankit.p.g5
    public s6 a(int i, r rVar, Map<l1, ?> map) throws a {
        boolean z;
        Iterator<int[]> it = q7.b(rVar).iterator();
        while (it.hasNext()) {
            int[] next = it.next();
            for (q7 q7Var : this.a) {
                try {
                    s6 a = q7Var.a(i, rVar, next, map);
                    boolean z2 = a.c() == BarcodeFormat.EAN_13 && a.k().charAt(0) == '0';
                    Collection collection = map == null ? null : (Collection) map.get(l1.POSSIBLE_FORMATS);
                    if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                        z = false;
                        return (z2 || !z) ? a : new s6(a.k().substring(1), a.i(), a.j(), BarcodeFormat.UPC_A);
                    }
                    z = true;
                    if (z2) {
                    }
                } catch (a unused) {
                }
            }
        }
        throw a.a();
    }
}
