package i4;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class f0 extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof e0) {
            return l((e0) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof e0) {
            return o((e0) obj);
        }
        return -1;
    }

    public /* bridge */ boolean l(e0 e0Var) {
        return super.contains(e0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof e0) {
            return q((e0) obj);
        }
        return -1;
    }

    public /* bridge */ int m() {
        return super.size();
    }

    public /* bridge */ int o(e0 e0Var) {
        return super.indexOf(e0Var);
    }

    public /* bridge */ int q(e0 e0Var) {
        return super.lastIndexOf(e0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof e0) {
            return s((e0) obj);
        }
        return false;
    }

    public /* bridge */ boolean s(e0 e0Var) {
        return super.remove(e0Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m();
    }

    public final JSONArray t(h4.d dVar) {
        aa.k.f(dVar, "apiType");
        JSONArray jSONArray = new JSONArray();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            jSONArray.put(((e0) it.next()).e(dVar));
        }
        return jSONArray;
    }
}
