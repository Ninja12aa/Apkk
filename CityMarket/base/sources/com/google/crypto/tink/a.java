package com.google.crypto.tink;

import B.l;
import V6.g;
import V6.m;
import V6.n;
import V6.o;
import V6.p;
import V6.q;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p055d7.D;
import p055d7.E;
import p055d7.F;
import p055d7.I;
import p055d7.k;
import p055d7.t;
import p183l7.i;

/* JADX INFO: compiled from: KeysetHandle.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f21094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, V6.b> f21095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f21096c;

    /* JADX INFO: renamed from: com.google.crypto.tink.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KeysetHandle.java */
    public static /* synthetic */ class C0243a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21097a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f21097a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21097a[KeyStatusType.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21097a[KeyStatusType.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f21098a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f21099b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f21100c = false;

        /* JADX INFO: renamed from: com.google.crypto.tink.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeysetHandle.java */
        public static final class C0244a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f21101a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final g f21102b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final V6.e f21103c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final m f21104d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public C0245b f21105e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public b f21106f;

            private C0244a(V6.e eVar) {
                this.f21102b = g.f8539b;
                this.f21105e = null;
                this.f21106f = null;
                this.f21103c = eVar;
                this.f21104d = null;
            }

            private C0244a(m mVar) {
                this.f21102b = g.f8539b;
                this.f21105e = null;
                this.f21106f = null;
                this.f21103c = null;
                this.f21104d = mVar;
            }

            public /* synthetic */ C0244a(m mVar, int i10) {
                this(mVar);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeysetHandle.java */
        public static class C0245b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0245b f21107b = new C0245b();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f21108a;

            private C0245b() {
                this.f21108a = 0;
            }

            private C0245b(int i10) {
                this.f21108a = i10;
            }
        }
    }

    /* JADX INFO: compiled from: KeysetHandle.java */
    public static final class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final l f21109h = new l(9);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V6.e f21110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final KeyStatusType f21111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g f21112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21115f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final InterfaceC0246a f21116g;

        /* JADX INFO: renamed from: com.google.crypto.tink.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeysetHandle.java */
        public interface InterfaceC0246a {
            void c(c cVar);
        }

        private c(V6.e eVar, KeyStatusType keyStatusType, int i10, boolean z10, boolean z11, InterfaceC0246a interfaceC0246a) {
            this.f21110a = eVar;
            this.f21111b = keyStatusType;
            int i11 = C0243a.f21097a[keyStatusType.ordinal()];
            this.f21112c = i11 != 1 ? i11 != 2 ? g.f8540c : g.f8541d : g.f8539b;
            this.f21113d = i10;
            this.f21114e = z10;
            this.f21115f = z11;
            this.f21116g = interfaceC0246a;
        }

        public /* synthetic */ c(V6.e eVar, KeyStatusType keyStatusType, int i10, boolean z10, boolean z11, InterfaceC0246a interfaceC0246a, int i11) {
            this(eVar, keyStatusType, i10, z10, z11, interfaceC0246a);
        }

        public final V6.e a() {
            this.f21116g.c(this);
            return this.f21110a;
        }
    }

    public /* synthetic */ a(ArrayList arrayList, HashMap map) {
        this((List<c>) arrayList, (Map<Class<?>, V6.b>) map);
    }

    private a(List<c> list, Map<Class<?>, V6.b> map) throws GeneralSecurityException {
        this.f21094a = list;
        this.f21095b = map;
        if (Z6.a.f10240a.f10241a.get()) {
            HashSet hashSet = new HashSet();
            boolean z10 = false;
            for (c cVar : list) {
                boolean zContains = hashSet.contains(Integer.valueOf(cVar.f21113d));
                int i10 = cVar.f21113d;
                if (zContains) {
                    throw new GeneralSecurityException(i.h("KeyID ", i10, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                }
                hashSet.add(Integer.valueOf(i10));
                if (cVar.f21114e) {
                    z10 = true;
                }
            }
            if (!z10) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
        this.f21096c = null;
    }

    private a(List<c> list, Map<Class<?>, V6.b> map, a aVar) {
        this.f21094a = list;
        this.f21095b = map;
        this.f21096c = aVar;
    }

    public static a a(a aVar) {
        Map<Class<?>, V6.b> map = aVar.f21095b;
        p055d7.m mVar = (p055d7.m) map.get(p055d7.m.class);
        if (mVar == null) {
            return aVar;
        }
        Dc.a aVar2 = new Dc.a(aVar, mVar);
        List<c> list = aVar.f21094a;
        ArrayList arrayList = new ArrayList(list.size());
        for (c cVar : list) {
            arrayList.add(new c(cVar.f21110a, cVar.f21111b, cVar.f21113d, cVar.f21114e, cVar.f21115f, aVar2, 0));
        }
        return new a(arrayList, map, aVar);
    }

    public static KeyStatusType b(g gVar) {
        if (g.f8539b.equals(gVar)) {
            return KeyStatusType.ENABLED;
        }
        if (g.f8540c.equals(gVar)) {
            return KeyStatusType.DISABLED;
        }
        if (g.f8541d.equals(gVar)) {
            return KeyStatusType.DESTROYED;
        }
        throw new IllegalStateException("Unknown key status");
    }

    public static com.google.crypto.tink.proto.a.c c(V6.e eVar, KeyStatusType keyStatusType, int i10) throws GeneralSecurityException {
        o.f8545b.getClass();
        n nVar = (n) (n.class.equals(n.class) ? n.class.cast(o.f8544a) : null);
        if (nVar == null) {
            throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
        }
        com.google.crypto.tink.c cVarB = nVar.b(eVar, p.f8546a);
        Integer numA = eVar.a();
        if (numA != null && numA.intValue() != i10) {
            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
        }
        com.google.crypto.tink.proto.a.c.C0248a c0248aS = com.google.crypto.tink.proto.a.c.S();
        KeyData.b bVarP = KeyData.P();
        String str = cVarB.f21118a;
        bVarP.r();
        KeyData.I((KeyData) bVarP.f21196b, str);
        bVarP.r();
        KeyData.J((KeyData) bVarP.f21196b, cVarB.f21119b);
        KeyData.KeyMaterialType keyMaterialTypeD = F.d(cVarB.f21120c);
        bVarP.r();
        KeyData.H((KeyData) bVarP.f21196b, keyMaterialTypeD);
        c0248aS.r();
        com.google.crypto.tink.proto.a.c.H((com.google.crypto.tink.proto.a.c) c0248aS.f21196b, bVarP.b());
        c0248aS.r();
        com.google.crypto.tink.proto.a.c.K((com.google.crypto.tink.proto.a.c) c0248aS.f21196b, keyStatusType);
        c0248aS.r();
        com.google.crypto.tink.proto.a.c.I((com.google.crypto.tink.proto.a.c) c0248aS.f21196b, i10);
        OutputPrefixType outputPrefixTypeE = F.e(cVarB.f21121d);
        c0248aS.r();
        com.google.crypto.tink.proto.a.c.J((com.google.crypto.tink.proto.a.c) c0248aS.f21196b, outputPrefixTypeE);
        return c0248aS.b();
    }

    public static final a d(com.google.crypto.tink.proto.a aVar) throws GeneralSecurityException {
        V6.e kVar;
        boolean z10;
        if (aVar.L() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(aVar.L());
        for (com.google.crypto.tink.proto.a.c cVar : aVar.M()) {
            int iN = cVar.N();
            try {
                com.google.crypto.tink.c cVarJ = j(cVar);
                o.f8545b.getClass();
                n nVar = (n) (n.class.equals(n.class) ? n.class.cast(o.f8544a) : null);
                if (nVar == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                kVar = nVar.a(cVarJ, p.f8546a);
                z10 = false;
            } catch (GeneralSecurityException e10) {
                if (Z6.a.f10240a.f10241a.get()) {
                    throw e10;
                }
                kVar = new k(j(cVar), p.f8546a);
                z10 = true;
            }
            if (Z6.a.f10240a.f10241a.get() && !i(cVar.P())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            arrayList.add(new c(kVar, cVar.P(), iN, iN == aVar.N(), z10, c.f21109h, 0));
        }
        return new a((List<c>) Collections.unmodifiableList(arrayList), new HashMap());
    }

    public static boolean i(KeyStatusType keyStatusType) {
        int i10 = C0243a.f21097a[keyStatusType.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    public static com.google.crypto.tink.c j(com.google.crypto.tink.proto.a.c cVar) {
        return com.google.crypto.tink.c.a(cVar.M().N(), cVar.M().O(), F.a(cVar.M().M()), F.b(cVar.O()), cVar.O() == OutputPrefixType.RAW ? null : Integer.valueOf(cVar.N()));
    }

    public final c e(int i10) {
        List<c> list = this.f21094a;
        if (i10 < 0 || i10 >= list.size()) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.c.e(i10, list.size(), "Invalid index ", " for keyset of size "));
        }
        c cVar = list.get(i10);
        if (!i(cVar.f21111b)) {
            throw new IllegalStateException(i.h("Keyset-Entry at position ", i10, " has wrong status"));
        }
        if (cVar.f21115f) {
            throw new IllegalStateException(i.h("Keyset-Entry at position ", i10, " didn't parse correctly"));
        }
        return list.get(i10);
    }

    public final com.google.crypto.tink.proto.a f() {
        try {
            com.google.crypto.tink.proto.a.b bVarO = com.google.crypto.tink.proto.a.O();
            for (c cVar : this.f21094a) {
                V6.e eVarA = cVar.a();
                int i10 = cVar.f21113d;
                com.google.crypto.tink.proto.a.c cVarC = c(eVarA, cVar.f21111b, i10);
                bVarO.r();
                com.google.crypto.tink.proto.a.H((com.google.crypto.tink.proto.a) bVarO.f21196b, cVarC);
                if (cVar.f21114e) {
                    bVarO.r();
                    com.google.crypto.tink.proto.a.I((com.google.crypto.tink.proto.a) bVarO.f21196b, i10);
                }
            }
            return bVarO.b();
        } catch (GeneralSecurityException e10) {
            throw new I(e10);
        }
    }

    public final c g() {
        for (c cVar : this.f21094a) {
            if (cVar != null && cVar.f21114e) {
                if (cVar.f21112c == g.f8539b) {
                    return cVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    @Deprecated
    public final <P> P h(Class<P> cls) throws GeneralSecurityException {
        o.a aVar = o.f8545b;
        a aVar2 = this.f21096c;
        com.google.crypto.tink.proto.a aVarF = (aVar2 == null ? this : aVar2).f();
        int i10 = q.f8547a;
        int iN = aVarF.N();
        int i11 = 0;
        boolean z10 = true;
        int i12 = 0;
        boolean z11 = false;
        for (com.google.crypto.tink.proto.a.c cVar : aVarF.M()) {
            if (cVar.P() == KeyStatusType.ENABLED) {
                if (!cVar.R()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.N())));
                }
                if (cVar.O() == OutputPrefixType.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.N())));
                }
                if (cVar.P() == KeyStatusType.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.N())));
                }
                if (cVar.N() == iN) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (cVar.M().M() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    z10 = false;
                }
                i12++;
            }
        }
        if (i12 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z11 && !z10) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        while (true) {
            List<c> list = this.f21094a;
            if (i11 >= list.size()) {
                if (aVar2 == null) {
                    aVar2 = this;
                }
                aVar.getClass();
                D d10 = t.f26552b.f26553a.get();
                HashMap map = d10.f26499b;
                if (!map.containsKey(cls)) {
                    throw new GeneralSecurityException("No wrapper found for ".concat(String.valueOf(cls)));
                }
                E e10 = (E) map.get(cls);
                return (P) e10.c(aVar2, new D.e(14, d10, e10));
            }
            if (list.get(i11).f21115f || !i(list.get(i11).f21111b)) {
                throw new GeneralSecurityException("Key parsing of key with index " + i11 + " and type_url " + aVarF.K(i11).M().N() + " failed, unable to get primitive");
            }
            i11++;
        }
    }

    public final String toString() {
        return q.a(f()).toString();
    }
}
