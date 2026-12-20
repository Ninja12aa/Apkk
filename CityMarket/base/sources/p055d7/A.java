package p055d7;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PrefixMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class A<P> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p166k7.a f26488b = p166k7.a.b(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<p166k7.a, List<P>> f26489a;

    /* JADX INFO: compiled from: PrefixMap.java */
    public class a implements Iterable<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f26490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f26491b;

        public a(A a10, List list, List list2) {
            this.f26490a = list;
            this.f26491b = list2;
        }

        @Override // java.lang.Iterable
        public final Iterator<P> iterator() {
            return new c(this.f26490a.iterator(), this.f26491b.iterator(), 0);
        }
    }

    /* JADX INFO: compiled from: PrefixMap.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f26492a = new HashMap();

        public final void a(p166k7.a aVar, Object obj) throws GeneralSecurityException {
            List list;
            byte[] bArr = aVar.f31069a;
            if (bArr.length != 0 && bArr.length != 5) {
                throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
            }
            HashMap map = this.f26492a;
            if (map.containsKey(aVar)) {
                list = (List) map.get(aVar);
            } else {
                ArrayList arrayList = new ArrayList();
                map.put(aVar, arrayList);
                list = arrayList;
            }
            list.add(obj);
        }
    }

    /* JADX INFO: compiled from: PrefixMap.java */
    public static class c<P> implements Iterator<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<P> f26493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<P> f26494b;

        private c(Iterator<P> it, Iterator<P> it2) {
            this.f26493a = it;
            this.f26494b = it2;
        }

        public /* synthetic */ c(Iterator it, Iterator it2, int i10) {
            this(it, it2);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f26493a.hasNext() || this.f26494b.hasNext();
        }

        @Override // java.util.Iterator
        public final P next() {
            Iterator<P> it = this.f26493a;
            return it.hasNext() ? it.next() : this.f26494b.next();
        }
    }

    public /* synthetic */ A(HashMap map) {
        this((Map) map);
    }

    private A(Map<p166k7.a, List<P>> map) {
        this.f26489a = map;
    }

    public final Iterable<P> a(byte[] bArr) {
        Map<p166k7.a, List<P>> map = this.f26489a;
        List<P> list = map.get(f26488b);
        List<P> list2 = bArr.length >= 5 ? map.get(p166k7.a.a(5, bArr)) : null;
        if (list == null && list2 == null) {
            return new ArrayList();
        }
        if (list == null) {
            return list2;
        }
        return list2 == null ? list : new a(this, list2, list);
    }
}
