package C4;

import B2.v;
import N4.Y;
import N4.a0;
import N4.b0;
import N4.r0;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.D;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f1110a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f1111b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f1112c;

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f1113d;

    static {
        Logger.getLogger(o.class.getName());
        f1110a = new AtomicReference(new e());
        f1111b = new ConcurrentHashMap();
        f1112c = new ConcurrentHashMap();
        new ConcurrentHashMap();
        f1113d = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        r6 = (java.util.Map.Entry) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (C4.o.f1113d.containsKey(r6.getKey()) == false) goto L38;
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
    
        if (C4.o.f1113d.containsKey(r5.getKey()) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + ((java.lang.String) r5.getKey()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0041, code lost:
    
        if (((C4.e) C4.o.f1110a.get()).f1087a.containsKey(r4) == false) goto L25;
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
    public static synchronized void a(String str, Map map, boolean z8) {
        synchronized (o.class) {
            if (z8) {
                try {
                    ConcurrentHashMap concurrentHashMap = f1112c;
                    if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                        throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                    }
                } finally {
                }
            }
        }
    }

    public static Object b(b bVar, Class cls) {
        K4.a aVar;
        q qVar = (q) com.google.crypto.tink.internal.k.f10764b.f10765a.get();
        qVar.getClass();
        com.google.crypto.tink.internal.p pVar = new com.google.crypto.tink.internal.p(bVar.getClass(), cls);
        HashMap hashMap = qVar.f10774a;
        if (!hashMap.containsKey(pVar)) {
            throw new GeneralSecurityException("No PrimitiveConstructor for " + pVar + " available");
        }
        switch (((com.google.crypto.tink.internal.o) hashMap.get(pVar)).f10771b.f1435a) {
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                aVar = new K4.a();
                if (!v.a(1)) {
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                return aVar;
            default:
                aVar = new K4.a();
                if (!v.b(2)) {
                    throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                }
                return aVar;
        }
    }

    public static Object c(String str, AbstractC0593i abstractC0593i, Class cls) {
        e eVar = (e) f1110a.get();
        eVar.getClass();
        d a2 = eVar.a(str);
        boolean contains = a2.f1085a.f10759b.keySet().contains(cls);
        com.google.crypto.tink.internal.h hVar = a2.f1085a;
        if (!contains) {
            StringBuilder sb = new StringBuilder("Primitive type ");
            sb.append(cls.getName());
            sb.append(" not supported by key manager of type ");
            sb.append(hVar.getClass());
            sb.append(", supported primitives: ");
            Set<Class> keySet = hVar.f10759b.keySet();
            StringBuilder sb2 = new StringBuilder();
            boolean z8 = true;
            for (Class cls2 : keySet) {
                if (!z8) {
                    sb2.append(", ");
                }
                sb2.append(cls2.getCanonicalName());
                z8 = false;
            }
            sb.append(sb2.toString());
            throw new GeneralSecurityException(sb.toString());
        }
        try {
            if (!hVar.f10759b.keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + hVar.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                AbstractC0585a f9 = hVar.f(abstractC0593i);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                hVar.g(f9);
                return hVar.c(f9, cls);
            } catch (D e9) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(hVar.f10758a.getName()), e9);
            }
        } catch (IllegalArgumentException e10) {
            throw new GeneralSecurityException("Primitive type not supported", e10);
        }
    }

    public static Object d(String str, byte[] bArr) {
        C0592h c0592h = AbstractC0593i.f10868b;
        return c(str, AbstractC0593i.w(bArr, 0, bArr.length), a.class);
    }

    public static synchronized Y e(b0 b0Var) {
        Y e9;
        synchronized (o.class) {
            com.google.crypto.tink.internal.h hVar = ((e) f1110a.get()).a(b0Var.B()).f1085a;
            f fVar = new f(hVar, hVar.f10760c);
            if (!((Boolean) f1112c.get(b0Var.B())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.B());
            }
            e9 = fVar.e(b0Var.C());
        }
        return e9;
    }

    public static synchronized void f(com.google.crypto.tink.internal.h hVar, boolean z8) {
        synchronized (o.class) {
            try {
                AtomicReference atomicReference = f1110a;
                e eVar = new e((e) atomicReference.get());
                eVar.b(hVar);
                String b9 = hVar.b();
                a(b9, z8 ? hVar.d().e() : Collections.EMPTY_MAP, z8);
                if (!((e) atomicReference.get()).f1087a.containsKey(b9)) {
                    f1111b.put(b9, new i4.e(3));
                    if (z8) {
                        g(b9, hVar.d().e());
                    }
                }
                f1112c.put(b9, Boolean.valueOf(z8));
                atomicReference.set(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void g(String str, Map map) {
        r0 r0Var;
        for (Map.Entry entry : map.entrySet()) {
            ConcurrentHashMap concurrentHashMap = f1113d;
            String str2 = (String) entry.getKey();
            byte[] e9 = ((com.google.crypto.tink.internal.f) entry.getValue()).f10755a.e();
            int i9 = ((com.google.crypto.tink.internal.f) entry.getValue()).f10756b;
            a0 D8 = b0.D();
            D8.e();
            b0.w((b0) D8.f10919b, str);
            C0592h w9 = AbstractC0593i.w(e9, 0, e9.length);
            D8.e();
            b0.x((b0) D8.f10919b, w9);
            int d4 = B.j.d(i9);
            if (d4 == 0) {
                r0Var = r0.TINK;
            } else if (d4 == 1) {
                r0Var = r0.LEGACY;
            } else if (d4 == 2) {
                r0Var = r0.RAW;
            } else {
                if (d4 != 3) {
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
                r0Var = r0.CRUNCHY;
            }
            D8.e();
            b0.y((b0) D8.f10919b, r0Var);
            concurrentHashMap.put(str2, new g((b0) D8.b()));
        }
    }

    public static synchronized void h(n nVar) {
        synchronized (o.class) {
            com.google.crypto.tink.internal.k kVar = com.google.crypto.tink.internal.k.f10764b;
            synchronized (kVar) {
                b5.m mVar = new b5.m((q) kVar.f10765a.get());
                mVar.Z(nVar);
                kVar.f10765a.set(new q(mVar));
            }
        }
    }
}
