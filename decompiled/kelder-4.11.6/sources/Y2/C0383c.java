package Y2;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: Y2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0383c extends AbstractMap {

    /* renamed from: S, reason: collision with root package name */
    public transient C0365a f4659S;

    /* renamed from: T, reason: collision with root package name */
    public transient C0482n f4660T;

    /* renamed from: U, reason: collision with root package name */
    public final transient C0491o f4661U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0446j f4662V;

    public C0383c(C0446j c0446j, C0491o c0491o) {
        this.f4662V = c0446j;
        this.f4661U = c0491o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C0491o c0491o = this.f4662V.f4753U;
        if (this.f4661U == c0491o) {
            Iterator it = c0491o.values().iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).clear();
            }
            c0491o.clear();
            return;
        }
        C0374b c0374b = new C0374b(this);
        while (c0374b.hasNext()) {
            c0374b.next();
            c0374b.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        C0491o c0491o = this.f4661U;
        c0491o.getClass();
        try {
            return c0491o.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0365a c0365a = this.f4659S;
        if (c0365a != null) {
            return c0365a;
        }
        C0365a c0365a2 = new C0365a(this);
        this.f4659S = c0365a2;
        return c0365a2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f4661U.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        C0491o c0491o = this.f4661U;
        c0491o.getClass();
        try {
            obj2 = c0491o.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        C0446j c0446j = this.f4662V;
        List list = (List) collection;
        return list instanceof RandomAccess ? new C0401e(c0446j, obj, list, null) : new C0419g(c0446j, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f4661U.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0446j c0446j = this.f4662V;
        C0365a c0365a = c0446j.f4741S;
        if (c0365a != null) {
            return c0365a;
        }
        C0365a c0365a2 = new C0365a(c0446j, c0446j.f4753U);
        c0446j.f4741S = c0365a2;
        return c0365a2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f4661U.remove(obj);
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4661U.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f4661U.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0482n c0482n = this.f4660T;
        if (c0482n != null) {
            return c0482n;
        }
        C0482n c0482n2 = new C0482n(this);
        this.f4660T = c0482n2;
        return c0482n2;
    }
}
