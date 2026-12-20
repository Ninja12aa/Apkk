package com.usdk.android;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.emvco.threeds.core.Warning;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Attribute> f26252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Warning> f26253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScaDeviceInfo f26254c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X f26255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f26256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f26257c;

        public b(X x10) {
            this.f26255a = x10;
        }
    }

    private o0(List<Attribute> list, List<Warning> list2) {
        this.f26252a = list;
        this.f26253b = list2;
    }

    public final String toString() {
        Object code;
        Object code2;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (Attribute attribute : this.f26252a) {
            Attribute.Value value = attribute.f26020d;
            Object obj = value.f26021a;
            boolean z10 = (obj == null && value.f26022b == null) ? false : true;
            String str = attribute.f26017a;
            if (z10) {
                Attribute.Value.NoValueReason noValueReason = value.f26023c;
                if (noValueReason != null) {
                    code = noValueReason.getCode();
                } else {
                    Object obj2 = value.f26022b;
                    if (obj2 != null) {
                        obj = obj2;
                    }
                    code = obj;
                }
                map.put(str, code);
            } else {
                Attribute.Value.NoValueReason noValueReason2 = value.f26023c;
                if (noValueReason2 != null) {
                    code2 = noValueReason2.getCode();
                } else {
                    Object obj3 = value.f26022b;
                    if (obj3 != null) {
                        obj = obj3;
                    }
                    code2 = obj;
                }
                map2.put(str, (String) code2);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Warning> it = this.f26253b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f34121a);
        }
        HashMap map3 = new HashMap();
        if (!map.isEmpty()) {
            map3.put("DD", map);
        }
        if (!map2.isEmpty()) {
            map3.put("DPNA", map2);
        }
        if (!arrayList.isEmpty()) {
            map3.put("SW", arrayList);
        }
        map3.put("DV", "1.6");
        ScaDeviceInfo scaDeviceInfo = this.f26254c;
        if (scaDeviceInfo != null) {
            map3.put("SCA", scaDeviceInfo);
        }
        return a0.f26128b.toJson(map3);
    }
}
