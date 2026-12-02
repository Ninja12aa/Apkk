package androidx.coordinatorlayout.widget;

import androidx.core.util.Pools$Pool;
import androidx.core.util.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import k.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Pools$Pool f2554a = new d(10);

    /* renamed from: b, reason: collision with root package name */
    private final g f2555b = new g();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f2556c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet f2557d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (!hashSet.contains(obj)) {
            hashSet.add(obj);
            ArrayList arrayList2 = (ArrayList) this.f2555b.get(obj);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    e(arrayList2.get(i6), arrayList, hashSet);
                }
            }
            hashSet.remove(obj);
            arrayList.add(obj);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f2554a.b();
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    private void k(ArrayList arrayList) {
        arrayList.clear();
        this.f2554a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (this.f2555b.containsKey(obj) && this.f2555b.containsKey(obj2)) {
            ArrayList arrayList = (ArrayList) this.f2555b.get(obj);
            if (arrayList == null) {
                arrayList = f();
                this.f2555b.put(obj, arrayList);
            }
            arrayList.add(obj2);
            return;
        }
        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
    }

    public void b(Object obj) {
        if (!this.f2555b.containsKey(obj)) {
            this.f2555b.put(obj, null);
        }
    }

    public void c() {
        int size = this.f2555b.size();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList arrayList = (ArrayList) this.f2555b.m(i6);
            if (arrayList != null) {
                k(arrayList);
            }
        }
        this.f2555b.clear();
    }

    public boolean d(Object obj) {
        return this.f2555b.containsKey(obj);
    }

    public List g(Object obj) {
        return (List) this.f2555b.get(obj);
    }

    public List h(Object obj) {
        int size = this.f2555b.size();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList arrayList2 = (ArrayList) this.f2555b.m(i6);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2555b.i(i6));
            }
        }
        return arrayList;
    }

    public ArrayList i() {
        this.f2556c.clear();
        this.f2557d.clear();
        int size = this.f2555b.size();
        for (int i6 = 0; i6 < size; i6++) {
            e(this.f2555b.i(i6), this.f2556c, this.f2557d);
        }
        return this.f2556c;
    }

    public boolean j(Object obj) {
        int size = this.f2555b.size();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList arrayList = (ArrayList) this.f2555b.m(i6);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
