package m6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import l6.AbstractC0981a;

/* renamed from: m6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0994a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f14255a = new HashMap();

    public final int[] a() {
        ArrayList arrayList = new ArrayList();
        int i9 = -1;
        for (Map.Entry entry : this.f14255a.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > i9) {
                i9 = ((Integer) entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (((Integer) entry.getValue()).intValue() == i9) {
                arrayList.add(entry.getKey());
            }
        }
        return AbstractC0981a.a(arrayList);
    }

    public final void b(int i9) {
        HashMap hashMap = this.f14255a;
        Integer num = (Integer) hashMap.get(Integer.valueOf(i9));
        if (num == null) {
            num = 0;
        }
        hashMap.put(Integer.valueOf(i9), Integer.valueOf(num.intValue() + 1));
    }
}
