package x;

import androidx.datastore.preferences.protobuf.c0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: x.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1427e extends C1432j implements Map {

    /* renamed from: d, reason: collision with root package name */
    public c0 f17350d;

    /* renamed from: e, reason: collision with root package name */
    public C1424b f17351e;

    /* renamed from: f, reason: collision with root package name */
    public C1426d f17352f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1427e(C1432j c1432j) {
        super(0);
        int i9 = c1432j.f17364c;
        b(this.f17364c + i9);
        if (this.f17364c != 0) {
            for (int i10 = 0; i10 < i9; i10++) {
                put(c1432j.f(i10), c1432j.j(i10));
            }
        } else if (i9 > 0) {
            y7.f.A(0, 0, i9, c1432j.f17362a, this.f17362a);
            y7.f.B(c1432j.f17363b, 0, this.f17363b, 0, i9 << 1);
            this.f17364c = i9;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        c0 c0Var = this.f17350d;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(2, this);
        this.f17350d = c0Var2;
        return c0Var2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1424b c1424b = this.f17351e;
        if (c1424b != null) {
            return c1424b;
        }
        C1424b c1424b2 = new C1424b(this);
        this.f17351e = c1424b2;
        return c1424b2;
    }

    public final boolean l(Collection collection) {
        int i9 = this.f17364c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i9 != this.f17364c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f17364c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1426d c1426d = this.f17352f;
        if (c1426d != null) {
            return c1426d;
        }
        C1426d c1426d2 = new C1426d(this);
        this.f17352f = c1426d2;
        return c1426d2;
    }
}
