package h0;

import androidx.datastore.preferences.protobuf.d0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: h0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1434e extends C1439j implements Map {

    /* renamed from: V, reason: collision with root package name */
    public d0 f9879V;

    /* renamed from: W, reason: collision with root package name */
    public C1431b f9880W;

    /* renamed from: X, reason: collision with root package name */
    public C1433d f9881X;

    public C1434e() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        d0 d0Var = this.f9879V;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(5, this);
        this.f9879V = d0Var2;
        return d0Var2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i5 = this.f9899U;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i5 != this.f9899U;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1431b c1431b = this.f9880W;
        if (c1431b != null) {
            return c1431b;
        }
        C1431b c1431b2 = new C1431b(this);
        this.f9880W = c1431b2;
        return c1431b2;
    }

    public final boolean l(Collection collection) {
        int i5 = this.f9899U;
        for (int i6 = i5 - 1; i6 >= 0; i6--) {
            if (!collection.contains(f(i6))) {
                g(i6);
            }
        }
        return i5 != this.f9899U;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f9899U);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1433d c1433d = this.f9881X;
        if (c1433d != null) {
            return c1433d;
        }
        C1433d c1433d2 = new C1433d(this);
        this.f9881X = c1433d2;
        return c1433d2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1434e(C1439j c1439j) {
        super(0);
        int i5 = c1439j.f9899U;
        b(this.f9899U + i5);
        if (this.f9899U != 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                put(c1439j.f(i6), c1439j.i(i6));
            }
        } else if (i5 > 0) {
            G4.j.e(0, 0, i5, c1439j.f9897S, this.f9897S);
            G4.j.f(0, 0, i5 << 1, c1439j.f9898T, this.f9898T);
            this.f9899U = i5;
        }
    }
}
