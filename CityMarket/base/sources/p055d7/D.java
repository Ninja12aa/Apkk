package p055d7;

import V6.e;
import android.support.v4.media.session.c;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: PrimitiveRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f26499b;

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f26500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f26501b;

        private a() {
            this.f26500a = new HashMap();
            this.f26501b = new HashMap();
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        private a(D d10) {
            this.f26500a = new HashMap(d10.f26498a);
            this.f26501b = new HashMap(d10.f26499b);
        }

        public /* synthetic */ a(D d10, int i10) {
            this(d10);
        }

        public final void a(C c10) throws GeneralSecurityException {
            if (c10 == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            b bVar = new b(c10.f26496a, c10.f26497b, 0);
            HashMap map = this.f26500a;
            if (!map.containsKey(bVar)) {
                map.put(bVar, c10);
                return;
            }
            C c11 = (C) map.get(bVar);
            if (!c11.equals(c10) || !c10.equals(c11)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(String.valueOf(bVar)));
            }
        }

        public final void b(E e10) throws GeneralSecurityException {
            if (e10 == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class clsA = e10.a();
            HashMap map = this.f26501b;
            if (!map.containsKey(clsA)) {
                map.put(clsA, e10);
                return;
            }
            E e11 = (E) map.get(clsA);
            if (!e11.equals(e10) || !e10.equals(e11)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(String.valueOf(clsA)));
            }
        }
    }

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f26502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<?> f26503b;

        private b(Class<?> cls, Class<?> cls2) {
            this.f26502a = cls;
            this.f26503b = cls2;
        }

        public /* synthetic */ b(Class cls, Class cls2, int i10) {
            this(cls, cls2);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f26502a.equals(this.f26502a) && bVar.f26503b.equals(this.f26503b);
        }

        public final int hashCode() {
            return Objects.hash(this.f26502a, this.f26503b);
        }

        public final String toString() {
            return Dc.a.l(this.f26502a.getSimpleName(), " with primitive type: ", this.f26503b.getSimpleName());
        }
    }

    private D(a aVar) {
        this.f26498a = new HashMap(aVar.f26500a);
        this.f26499b = new HashMap(aVar.f26501b);
    }

    public /* synthetic */ D(a aVar, int i10) {
        this(aVar);
    }

    public final <KeyT extends e, PrimitiveT> PrimitiveT a(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        b bVar = new b(keyt.getClass(), cls, 0);
        HashMap map = this.f26498a;
        if (map.containsKey(bVar)) {
            return (PrimitiveT) ((C) map.get(bVar)).a(keyt);
        }
        throw new GeneralSecurityException(c.k("No PrimitiveConstructor for ", String.valueOf(bVar), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }
}
