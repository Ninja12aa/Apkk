package e3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.G;
import j$.util.concurrent.ConcurrentHashMap;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import n3.C1485a;
import q3.A0;
import q3.C1615w0;
import q3.C1621z0;
import q3.X0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f7349a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f7350b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f7351c;

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f7352d;

    static {
        Logger.getLogger(s.class.getName());
        f7349a = new AtomicReference(new f());
        f7350b = new ConcurrentHashMap();
        f7351c = new ConcurrentHashMap();
        new ConcurrentHashMap();
        f7352d = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        r6 = (java.util.Map.Entry) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (e3.s.f7352d.containsKey(r6.getKey()) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0088, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted to register a new key template " + ((java.lang.String) r6.getKey()) + " from an existing key manager of type " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
    
        r4 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r4.hasNext() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        r5 = (java.util.Map.Entry) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (e3.s.f7352d.containsKey(r5.getKey()) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + ((java.lang.String) r5.getKey()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0041, code lost:
    
        if (((e3.f) e3.s.f7349a.get()).f7324a.containsKey(r4) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0043, code lost:
    
        r5 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        if (r5.hasNext() == false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void a(String str, Map map, boolean z3) {
        synchronized (s.class) {
            if (z3) {
                try {
                    ConcurrentHashMap concurrentHashMap = f7351c;
                    if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                        throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                    }
                } finally {
                }
            }
        }
    }

    public static Object b(AbstractC0924c abstractC0924c, Class cls) {
        Object obj;
        l3.p pVar = (l3.p) l3.j.f11512b.f11513a.get();
        pVar.getClass();
        l3.o oVar = new l3.o(abstractC0924c.getClass(), cls);
        HashMap hashMap = pVar.f11522a;
        if (hashMap.containsKey(oVar)) {
            switch (((l3.n) hashMap.get(oVar)).f11519b.f9353H) {
                case 11:
                    obj = new Object();
                    if (!C1485a.f12159a.a()) {
                        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                    }
                    return obj;
                default:
                    obj = new Object();
                    if (!n3.b.f12160a.a()) {
                        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                    }
                    return obj;
            }
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + oVar + " available");
    }

    public static Object c(String str, AbstractC0880h abstractC0880h, Class cls) {
        f fVar = (f) f7349a.get();
        fVar.getClass();
        e a6 = fVar.a(str);
        Set keySet = ((Map) a6.f7322a.f11505c).keySet();
        l3.e eVar = a6.f7322a;
        if (keySet.contains(cls)) {
            try {
                if (!((Map) eVar.f11505c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + eVar.toString() + " does not support primitive class " + cls.getName());
                }
                try {
                    AbstractC0873a g6 = eVar.g(abstractC0880h);
                    if (!Void.class.equals(cls)) {
                        eVar.i(g6);
                        return eVar.d(g6, cls);
                    }
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                } catch (G e5) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) eVar.f11503a).getName()), e5);
                }
            } catch (IllegalArgumentException e6) {
                throw new GeneralSecurityException("Primitive type not supported", e6);
            }
        }
        StringBuilder sb = new StringBuilder("Primitive type ");
        sb.append(cls.getName());
        sb.append(" not supported by key manager of type ");
        sb.append(eVar.getClass());
        sb.append(", supported primitives: ");
        Set<Class> keySet2 = ((Map) eVar.f11505c).keySet();
        StringBuilder sb2 = new StringBuilder();
        boolean z3 = true;
        for (Class cls2 : keySet2) {
            if (!z3) {
                sb2.append(", ");
            }
            sb2.append(cls2.getCanonicalName());
            z3 = false;
        }
        sb.append(sb2.toString());
        throw new GeneralSecurityException(sb.toString());
    }

    public static Object d(String str, byte[] bArr) {
        C0879g c0879g = AbstractC0880h.f7017L;
        return c(str, AbstractC0880h.f(bArr, 0, bArr.length), InterfaceC0922a.class);
    }

    public static synchronized C1615w0 e(A0 a02) {
        C1615w0 e5;
        synchronized (s.class) {
            l3.e eVar = ((f) f7349a.get()).a(a02.B()).f7322a;
            g gVar = new g(eVar, (Class) eVar.f11504b);
            if (((Boolean) f7351c.get(a02.B())).booleanValue()) {
                e5 = gVar.e(a02.C());
            } else {
                throw new GeneralSecurityException("newKey-operation not permitted for key type " + a02.B());
            }
        }
        return e5;
    }

    public static synchronized void f(l3.e eVar, boolean z3) {
        Map map;
        synchronized (s.class) {
            try {
                AtomicReference atomicReference = f7349a;
                f fVar = new f((f) atomicReference.get());
                fVar.b(eVar);
                String c6 = eVar.c();
                if (z3) {
                    map = eVar.e().k();
                } else {
                    map = Collections.EMPTY_MAP;
                }
                a(c6, map, z3);
                if (!((f) atomicReference.get()).f7324a.containsKey(c6)) {
                    f7350b.put(c6, new n1.h(9));
                    if (z3) {
                        g(c6, eVar.e().k());
                    }
                }
                f7351c.put(c6, Boolean.valueOf(z3));
                atomicReference.set(fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void g(String str, Map map) {
        X0 x02;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            byte[] e5 = ((AbstractC0873a) ((l3.d) entry.getValue()).f11501a).e();
            i iVar = ((l3.d) entry.getValue()).f11502b;
            C1621z0 D4 = A0.D();
            D4.e();
            A0.w((A0) D4.f7077L, str);
            C0879g f2 = AbstractC0880h.f(e5, 0, e5.length);
            D4.e();
            A0.x((A0) D4.f7077L, f2);
            int i6 = h.f7331b[iVar.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            x02 = X0.CRUNCHY;
                        } else {
                            throw new IllegalArgumentException("Unknown output prefix type");
                        }
                    } else {
                        x02 = X0.RAW;
                    }
                } else {
                    x02 = X0.LEGACY;
                }
            } else {
                x02 = X0.TINK;
            }
            D4.e();
            A0.y((A0) D4.f7077L, x02);
            f7352d.put(str2, new j((A0) D4.b()));
        }
    }

    public static synchronized void h(r rVar) {
        synchronized (s.class) {
            l3.j jVar = l3.j.f11512b;
            synchronized (jVar) {
                d4.d dVar = new d4.d((l3.p) jVar.f11513a.get());
                dVar.b(rVar);
                jVar.f11513a.set(new l3.p(dVar));
            }
        }
    }
}
