package x3;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

/* loaded from: classes.dex */
public final class g implements Collection, ba.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f36050d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final List f36051a;

    /* renamed from: b, reason: collision with root package name */
    private final n9.h f36052b;

    /* renamed from: c, reason: collision with root package name */
    private final int f36053c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List d(androidx.core.os.i iVar) {
            ArrayList arrayList = new ArrayList();
            int h10 = iVar.h();
            for (int i10 = 0; i10 < h10; i10++) {
                Locale d10 = iVar.d(i10);
                if (d10 != null) {
                    arrayList.add(d10);
                }
            }
            return arrayList;
        }

        public final g b() {
            if (Build.VERSION.SDK_INT < 24) {
                return new g(o9.n.d(Locale.getDefault()));
            }
            androidx.core.os.i e10 = androidx.core.os.i.e();
            aa.k.e(e10, "getDefault()");
            return new g(e10);
        }

        public final Locale c(Context context) {
            aa.k.f(context, "context");
            return androidx.core.app.o.c(context).d(0);
        }
    }

    static final class b extends aa.l implements z9.a {
        b() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.core.os.i b() {
            Locale[] localeArr = (Locale[]) g.this.f36051a.toArray(new Locale[0]);
            return androidx.core.os.i.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(androidx.core.os.i iVar) {
        this(f36050d.d(iVar));
        aa.k.f(iVar, "listCompat");
    }

    private final androidx.core.os.i s() {
        return (androidx.core.os.i) this.f36052b.getValue();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Locale) {
            return m((Locale) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        aa.k.f(collection, "elements");
        return this.f36051a.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return aa.k.a(s(), obj instanceof androidx.core.os.i ? (androidx.core.os.i) obj : obj instanceof g ? ((g) obj).s() : null);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return s().hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return s().g();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f36051a.iterator();
    }

    public boolean m(Locale locale) {
        aa.k.f(locale, "element");
        return this.f36051a.contains(locale);
    }

    public final Locale o(int i10) {
        return s().d(i10);
    }

    public final Locale q() {
        return o(0);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return t();
    }

    public int t() {
        return this.f36053c;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return aa.f.a(this);
    }

    public String toString() {
        String iVar = s().toString();
        aa.k.e(iVar, "listCompat.toString()");
        return iVar;
    }

    public final androidx.core.os.i u() {
        androidx.core.os.i s10 = s();
        aa.k.e(s10, "listCompat");
        return s10;
    }

    public g(List list) {
        n9.h a10;
        aa.k.f(list, "list");
        this.f36051a = list;
        a10 = n9.j.a(new b());
        this.f36052b = a10;
        this.f36053c = s().h();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        aa.k.f(objArr, "array");
        return aa.f.b(this, objArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Locale locale) {
        this(o9.n.d(locale));
        aa.k.f(locale, "locale");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(Locale[] localeArr) {
        this(r2);
        List u10;
        aa.k.f(localeArr, "array");
        u10 = o9.k.u(localeArr);
    }
}
