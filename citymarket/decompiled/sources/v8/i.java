package v8;

import aa.k;
import aa.l;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class i {

    static final class a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final a f34821b = new a();

        a() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.f j(Iterable iterable) {
            Object obj;
            k.g(iterable, "receiver$0");
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                int b10 = ((m8.f) next).b();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    int b11 = ((m8.f) next2).b();
                    if (b10 < b11) {
                        next = next2;
                        b10 = b11;
                    }
                }
                obj = next;
            } else {
                obj = null;
            }
            return (m8.f) obj;
        }
    }

    public static final z9.l a() {
        return a.f34821b;
    }
}
