package p055d7;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: SerializationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f26508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f26509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f26510d;

    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f26511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f26512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f26513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap f26514d;

        public a() {
            this.f26511a = new HashMap();
            this.f26512b = new HashMap();
            this.f26513c = new HashMap();
            this.f26514d = new HashMap();
        }

        public a(H h10) {
            this.f26511a = new HashMap(h10.f26507a);
            this.f26512b = new HashMap(h10.f26508b);
            this.f26513c = new HashMap(h10.f26509c);
            this.f26514d = new HashMap(h10.f26510d);
        }

        public final void a(AbstractC2687i abstractC2687i) throws GeneralSecurityException {
            Object obj = abstractC2687i.f26531a;
            HashMap map = this.f26511a;
            boolean zContainsKey = map.containsKey(obj);
            Object obj2 = abstractC2687i.f26531a;
            if (!zContainsKey) {
                map.put(obj2, abstractC2687i);
                return;
            }
            AbstractC2687i abstractC2687i2 = (AbstractC2687i) map.get(obj2);
            if (!abstractC2687i2.equals(abstractC2687i) || !abstractC2687i.equals(abstractC2687i2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(obj2)));
            }
        }

        public final void b(z zVar) throws GeneralSecurityException {
            Object obj = zVar.f26560a;
            HashMap map = this.f26513c;
            boolean zContainsKey = map.containsKey(obj);
            Object obj2 = zVar.f26560a;
            if (!zContainsKey) {
                map.put(obj2, zVar);
                return;
            }
            z zVar2 = (z) map.get(obj2);
            if (!zVar2.equals(zVar) || !zVar.equals(zVar2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(obj2)));
            }
        }
    }

    private H(a aVar) {
        this.f26507a = new HashMap(aVar.f26511a);
        this.f26508b = new HashMap(aVar.f26512b);
        this.f26509c = new HashMap(aVar.f26513c);
        this.f26510d = new HashMap(aVar.f26514d);
    }

    public /* synthetic */ H(a aVar, int i10) {
        this(aVar);
    }
}
