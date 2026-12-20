package com.medallia.digital.mobilesdk;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Queue<O0> f24478a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Queue<O0> f24479b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected U0 f24480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24481d;

    public class a implements U0 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.U0
        public void a(O0 o10) {
            Y0.this.b(o10 != null ? o10.getFormId() : null);
            U0 u10 = Y0.this.f24480c;
            if (u10 != null) {
                u10.a(o10);
            }
            Y0 y10 = Y0.this;
            y10.a(y10.a());
        }
    }

    private List<O0> a(Map<String, List<O0>> map, String str) {
        List<O0> list = map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        map.put(str, arrayList);
        return arrayList;
    }

    private void a(String str) {
        Boolean boolB = L0.b(str);
        if (boolB != null) {
            AnalyticsBridge.getInstance().reportDeleteStorageEvent(str, boolB.booleanValue());
        }
    }

    private void a(LinkedHashMap<String, O0> linkedHashMap) {
        int i10 = 0;
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.FormData, new Object[0]);
        if (arrayListC != null) {
            int size = arrayListC.size();
            while (i10 < size) {
                A a10 = arrayListC.get(i10);
                i10++;
                O0 o10 = (O0) a10;
                if (linkedHashMap.get(o10.getFormId()) == null) {
                    C2541i0.a().a(o10);
                    J1.b("Cleaned unused forms");
                    List<ResourceContract> listF = o10.f();
                    if (listF != null) {
                        for (ResourceContract resourceContract : listF) {
                            C2541i0.a().a(resourceContract);
                            a(resourceContract.getLocalUrl());
                            J1.b("Cleaned non global resources");
                        }
                    }
                }
            }
        }
    }

    private void a(List<O0> list, String str, O0.a aVar) {
        for (O0 o10 : list) {
            o10.c(str);
            o10.a(aVar);
            C2541i0.a().c(o10);
            U0 u10 = this.f24480c;
            if (u10 != null) {
                u10.a(o10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, int i10, Map map2, O0 o10) {
        U0 u10 = this.f24480c;
        if (u10 != null) {
            u10.a(o10);
        }
        List<O0> list = (List) map.get(o10.h());
        if (list != null) {
            a(list, o10.g(), o10.c());
        }
        if (i10 == map2.size() - 1) {
            J1.b("LoadForms - finished updating forms");
            AnalyticsBridge.getInstance().setFormResourcesReady(true);
            AnalyticsBridge.getInstance().reportResourcesSizeEvent();
        }
    }

    private void a(@NonNull Queue<O0> queue) {
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        for (O0 o10 : queue) {
            if (map.containsKey(o10.h())) {
                a(map2, o10.h()).add(o10);
            } else {
                map.put(o10.h(), o10);
            }
        }
        Iterator it = map.values().iterator();
        final int i10 = 0;
        while (it.hasNext()) {
            new R0((O0) it.next(), new U0() { // from class: com.medallia.digital.mobilesdk.F4
                @Override // com.medallia.digital.mobilesdk.U0
                public final void a(O0 o11) {
                    HashMap map3 = map;
                    this.f23537a.a(map2, i10, map3, o11);
                }
            }).a();
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (!this.f24479b.isEmpty() && ((this.f24479b.element().getFormId() != null && this.f24479b.element().getFormId().equals(str)) || this.f24478a.isEmpty())) {
            this.f24479b.remove();
        } else {
            if (this.f24478a.isEmpty()) {
                return;
            }
            this.f24478a.remove();
        }
    }

    public O0 a() {
        if (!this.f24479b.isEmpty()) {
            return this.f24479b.element();
        }
        if (this.f24478a.isEmpty()) {
            return null;
        }
        return this.f24478a.element();
    }

    public void a(O0 o10) {
        if (o10 != null) {
            new R0(o10, new a()).a();
            return;
        }
        J1.b("LoadForms - finished updating forms");
        AnalyticsBridge.getInstance().setFormResourcesReady(true);
        AnalyticsBridge.getInstance().reportResourcesSizeEvent();
    }

    public void a(HashMap<String, L3> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (L3 l9 : map.values()) {
            J1.b("Deleted unused Template: " + l9.a());
            C2541i0.a().a(l9);
            a(l9.a());
        }
    }

    public void a(HashMap<String, L3> map, O0 o10) {
        L3 l9;
        if (map == null || o10 == null || o10.h() == null || (l9 = map.get(o10.h())) == null || l9.b() == null || !l9.b().equals(o10.h())) {
            return;
        }
        map.remove(l9.b());
    }

    public void a(LinkedHashMap<String, O0> linkedHashMap, U0 u10) {
        if (linkedHashMap == null) {
            return;
        }
        this.f24480c = u10;
        int i10 = 0;
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.Template, new Object[0]);
        HashMap<String, L3> map = new HashMap<>();
        int size = arrayListC.size();
        while (i10 < size) {
            A a10 = arrayListC.get(i10);
            i10++;
            L3 l9 = (L3) a10;
            map.put(l9.b(), l9);
        }
        a(linkedHashMap);
        this.f24478a = new LinkedList();
        for (Map.Entry<String, O0> entry : linkedHashMap.entrySet()) {
            a(map, entry.getValue());
            this.f24478a.add(entry.getValue());
        }
        a(map);
        if (this.f24478a != null) {
            if (b()) {
                a(this.f24478a);
            } else {
                a(a());
            }
        }
    }

    public void a(boolean z10) {
        this.f24481d = z10;
    }

    public boolean b() {
        return this.f24481d;
    }

    public boolean b(O0 o10) {
        if (o10 == null || b() || !this.f24478a.contains(o10)) {
            return false;
        }
        O0 o0Element = this.f24478a.element();
        if (o0Element == null || o0Element.getFormId().equals(o10.getFormId())) {
            return true;
        }
        this.f24478a.remove(o10);
        this.f24479b.add(o10);
        J1.b("Promoting form " + o10.getFormId());
        if (!this.f24478a.isEmpty()) {
            return true;
        }
        a(a());
        return true;
    }
}
