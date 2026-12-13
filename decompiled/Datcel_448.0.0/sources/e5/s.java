package e5;

import H1.E;
import I.RunnableC0054c;
import g5.C0764g;
import g5.C0771n;
import j5.AbstractC0876n;
import j5.C0864b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import l5.C0978a;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: H, reason: collision with root package name */
    public static long f11624H;

    /* renamed from: A, reason: collision with root package name */
    public String f11625A;

    /* renamed from: F, reason: collision with root package name */
    public long f11630F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f11631G;

    /* renamed from: a, reason: collision with root package name */
    public final C0771n f11632a;

    /* renamed from: b, reason: collision with root package name */
    public final I0.f f11633b;

    /* renamed from: c, reason: collision with root package name */
    public String f11634c;

    /* renamed from: f, reason: collision with root package name */
    public long f11637f;

    /* renamed from: g, reason: collision with root package name */
    public E f11638g;
    public final HashMap l;
    public final ArrayList m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f11643n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentHashMap f11644o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f11645p;

    /* renamed from: q, reason: collision with root package name */
    public String f11646q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f11647r;

    /* renamed from: s, reason: collision with root package name */
    public String f11648s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11649t;

    /* renamed from: u, reason: collision with root package name */
    public final L1.a f11650u;

    /* renamed from: v, reason: collision with root package name */
    public final D0.b f11651v;

    /* renamed from: w, reason: collision with root package name */
    public final D0.b f11652w;

    /* renamed from: x, reason: collision with root package name */
    public final C0864b f11653x;

    /* renamed from: y, reason: collision with root package name */
    public final s3.k f11654y;

    /* renamed from: z, reason: collision with root package name */
    public final f5.a f11655z;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f11635d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public boolean f11636e = true;

    /* renamed from: h, reason: collision with root package name */
    public m f11639h = m.f11601a;

    /* renamed from: i, reason: collision with root package name */
    public long f11640i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f11641j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f11642k = 0;

    /* renamed from: B, reason: collision with root package name */
    public long f11626B = 0;

    /* renamed from: C, reason: collision with root package name */
    public int f11627C = 0;

    /* renamed from: D, reason: collision with root package name */
    public int f11628D = 0;

    /* renamed from: E, reason: collision with root package name */
    public ScheduledFuture f11629E = null;

    public s(L1.a aVar, I0.f fVar, C0771n c0771n) {
        this.f11632a = c0771n;
        this.f11650u = aVar;
        C0864b c0864b = (C0864b) aVar.f4278c;
        this.f11653x = c0864b;
        this.f11651v = (D0.b) aVar.f4279d;
        this.f11652w = (D0.b) aVar.f4280e;
        this.f11633b = fVar;
        this.f11645p = new HashMap();
        this.l = new HashMap();
        this.f11643n = new HashMap();
        this.f11644o = new ConcurrentHashMap();
        this.m = new ArrayList();
        L0.w wVar = (L0.w) aVar.f4281f;
        this.f11655z = new f5.a(c0864b, new s3.k(wVar, "ConnectionRetryHelper", (Object) null, 29));
        long j9 = f11624H;
        f11624H = 1 + j9;
        this.f11654y = new s3.k(wVar, "PersistentConnection", "pc_" + j9, 29);
        this.f11625A = null;
        b();
    }

    public final boolean a() {
        m mVar = this.f11639h;
        return mVar == m.f11604d || mVar == m.f11605e;
    }

    public final void b() {
        if (!d()) {
            if (this.f11635d.contains("connection_idle")) {
                AbstractC1195i.k(!d(), StringUtils.EMPTY, new Object[0]);
                h("connection_idle");
                return;
            }
            return;
        }
        ScheduledFuture scheduledFuture = this.f11629E;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f11629E = this.f11653x.schedule(new C6.c(this, 16), 60000L, TimeUnit.MILLISECONDS);
    }

    public final void c(String str) {
        s3.k kVar = this.f11654y;
        if (kVar.N()) {
            kVar.t("Connection interrupted for: ".concat(str), null, new Object[0]);
        }
        this.f11635d.add(str);
        E e9 = this.f11638g;
        f5.a aVar = this.f11655z;
        if (e9 != null) {
            e9.e(2);
            this.f11638g = null;
        } else {
            ScheduledFuture scheduledFuture = aVar.f11996h;
            s3.k kVar2 = aVar.f11990b;
            if (scheduledFuture != null) {
                kVar2.t("Cancelling existing retry attempt", null, new Object[0]);
                aVar.f11996h.cancel(false);
                aVar.f11996h = null;
            } else {
                kVar2.t("No existing retry attempt to cancel", null, new Object[0]);
            }
            aVar.f11997i = 0L;
            this.f11639h = m.f11601a;
        }
        aVar.f11998j = true;
        aVar.f11997i = 0L;
    }

    public final boolean d() {
        return this.f11645p.isEmpty() && this.f11644o.isEmpty() && this.l.isEmpty() && !this.f11631G && this.f11643n.isEmpty();
    }

    public final void e(String str, ArrayList arrayList, Object obj, String str2, u uVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("p", AbstractC1195i.o(arrayList));
        hashMap.put("d", obj);
        if (str2 != null) {
            hashMap.put("h", str2);
        }
        long j9 = this.f11640i;
        this.f11640i = 1 + j9;
        HashMap hashMap2 = this.f11643n;
        Long valueOf = Long.valueOf(j9);
        q qVar = new q();
        qVar.f11618a = str;
        qVar.f11619b = hashMap;
        qVar.f11620c = uVar;
        hashMap2.put(valueOf, qVar);
        if (this.f11639h == m.f11605e) {
            n(j9);
        }
        this.f11630F = System.currentTimeMillis();
        b();
    }

    public final p f(r rVar) {
        s3.k kVar = this.f11654y;
        if (kVar.N()) {
            kVar.t("removing query " + rVar, null, new Object[0]);
        }
        HashMap hashMap = this.f11645p;
        if (hashMap.containsKey(rVar)) {
            p pVar = (p) hashMap.get(rVar);
            hashMap.remove(rVar);
            b();
            return pVar;
        }
        if (kVar.N()) {
            kVar.t("Trying to remove listener for QuerySpec " + rVar + " but no listener exists.", null, new Object[0]);
        }
        return null;
    }

    public final void g() {
        m mVar = this.f11639h;
        AbstractC1195i.k(mVar == m.f11605e, "Should be connected if we're restoring state, but we are: %s", mVar);
        s3.k kVar = this.f11654y;
        if (kVar.N()) {
            kVar.t("Restoring outstanding listens", null, new Object[0]);
        }
        for (p pVar : this.f11645p.values()) {
            if (kVar.N()) {
                kVar.t("Restoring listen " + pVar.f11615b, null, new Object[0]);
            }
            l(pVar);
        }
        if (kVar.N()) {
            kVar.t("Restoring writes.", null, new Object[0]);
        }
        ArrayList arrayList = new ArrayList(this.f11643n.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n(((Long) it.next()).longValue());
        }
        ArrayList arrayList2 = this.m;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            n nVar = (n) it2.next();
            m(nVar.f11607a, nVar.f11608b, nVar.f11609c, nVar.f11610d);
        }
        arrayList2.clear();
        if (kVar.N()) {
            kVar.t("Restoring reads.", null, new Object[0]);
        }
        ArrayList arrayList3 = new ArrayList(this.f11644o.keySet());
        Collections.sort(arrayList3);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            k((Long) it3.next());
        }
    }

    public final void h(String str) {
        s3.k kVar = this.f11654y;
        if (kVar.N()) {
            kVar.t("Connection no longer interrupted for: ".concat(str), null, new Object[0]);
        }
        this.f11635d.remove(str);
        if (this.f11635d.size() == 0 && this.f11639h == m.f11601a) {
            p();
        }
    }

    public final void i(final boolean z8) {
        if (this.f11648s == null) {
            g();
            return;
        }
        AbstractC1195i.k(a(), "Must be connected to send auth, but was: %s", this.f11639h);
        s3.k kVar = this.f11654y;
        if (kVar.N()) {
            kVar.t("Sending app check.", null, new Object[0]);
        }
        l lVar = new l() { // from class: e5.f
            @Override // e5.l
            public final void a(Map map) {
                s sVar = s.this;
                sVar.getClass();
                String str = (String) map.get("s");
                if (str.equals("ok")) {
                    sVar.f11628D = 0;
                } else {
                    sVar.f11648s = null;
                    sVar.f11649t = true;
                    sVar.f11654y.t(B2.v.l("App check failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
                }
                if (z8) {
                    sVar.g();
                }
            }
        };
        HashMap hashMap = new HashMap();
        AbstractC1195i.k(this.f11648s != null, "App check token must be set!", new Object[0]);
        hashMap.put("token", this.f11648s);
        o("appcheck", true, hashMap, lVar);
    }

    public final void j(boolean z8) {
        AbstractC1195i.k(a(), "Must be connected to send auth, but was: %s", this.f11639h);
        s3.k kVar = this.f11654y;
        l5.g gVar = null;
        if (kVar.N()) {
            kVar.t("Sending auth.", null, new Object[0]);
        }
        l hVar = new h(this, z8);
        HashMap hashMap = new HashMap();
        String str = this.f11646q;
        if (str.startsWith("gauth|")) {
            try {
                HashMap u6 = p8.a.u(str.substring(6));
                gVar = new l5.g(9, (String) u6.get("token"), (Map) u6.get("auth"));
            } catch (IOException e9) {
                throw new RuntimeException("Failed to parse gauth token", e9);
            }
        }
        if (gVar == null) {
            hashMap.put("cred", this.f11646q);
            o("auth", true, hashMap, hVar);
            return;
        }
        hashMap.put("cred", (String) gVar.f14178b);
        Map map = (Map) gVar.f14179c;
        if (map != null) {
            hashMap.put("authvar", map);
        }
        o("gauth", true, hashMap, hVar);
    }

    public final void k(Long l) {
        AbstractC1195i.k(this.f11639h == m.f11605e, "sendGet called when we can't send gets", new Object[0]);
        o oVar = (o) this.f11644o.get(l);
        if (oVar.f11613c) {
            s3.k kVar = this.f11654y;
            if (kVar.N()) {
                kVar.t("get" + l + " cancelled, ignoring.", null, new Object[0]);
                return;
            }
        } else {
            oVar.f11613c = true;
        }
        o("g", false, oVar.f11611a, new j(this, l, oVar));
    }

    public final void l(p pVar) {
        l5.g gVar;
        HashMap hashMap = new HashMap();
        hashMap.put("p", AbstractC1195i.o(pVar.f11615b.f11622a));
        Long l = pVar.f11617d;
        if (l != null) {
            hashMap.put("q", pVar.f11615b.f11623b);
            hashMap.put("t", l);
        }
        l5.j jVar = (l5.j) pVar.f11616c.f12161a;
        hashMap.put("h", ((C0978a) jVar.f14193c.f14179c).f14161a.f14685a.u());
        if (p8.a.g(((C0978a) jVar.f14193c.f14179c).f14161a.f14685a) > 1024) {
            o5.s sVar = ((C0978a) jVar.f14193c.f14179c).f14161a.f14685a;
            a1.u uVar = new a1.u();
            uVar.f8384a = Math.max(512L, (long) Math.sqrt(p8.a.g(sVar) * 100));
            if (sVar.isEmpty()) {
                gVar = new l5.g(Collections.EMPTY_LIST, Collections.singletonList(StringUtils.EMPTY));
            } else {
                o5.h hVar = new o5.h(uVar);
                l5.g.t(sVar, hVar);
                AbstractC0876n.b("Can't finish hashing in the middle processing a child", hVar.f14676d == 0);
                if (hVar.f14673a != null) {
                    hVar.b();
                }
                ArrayList arrayList = hVar.f14679g;
                arrayList.add(StringUtils.EMPTY);
                gVar = new l5.g(hVar.f14678f, arrayList);
            }
            List unmodifiableList = Collections.unmodifiableList((List) gVar.f14178b);
            ArrayList arrayList2 = new ArrayList(unmodifiableList.size());
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C0764g) it.next()).i());
            }
            List unmodifiableList2 = Collections.unmodifiableList((List) gVar.f14179c);
            if (arrayList2.size() != unmodifiableList2.size() - 1) {
                throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = Collections.unmodifiableList(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList3.add(AbstractC1195i.o((List) it2.next()));
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("hs", Collections.unmodifiableList(unmodifiableList2));
            hashMap2.put("ps", arrayList3);
            hashMap.put("ch", hashMap2);
        }
        o("q", false, hashMap, new k(this, pVar));
    }

    public final void m(String str, ArrayList arrayList, Object obj, u uVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("p", AbstractC1195i.o(arrayList));
        hashMap.put("d", obj);
        o(str, false, hashMap, new g(uVar, 0));
    }

    public final void n(long j9) {
        AbstractC1195i.k(this.f11639h == m.f11605e, "sendPut called when we can't send writes (we're disconnected or writes are paused).", new Object[0]);
        q qVar = (q) this.f11643n.get(Long.valueOf(j9));
        u uVar = qVar.f11620c;
        qVar.f11621d = true;
        String str = qVar.f11618a;
        o(str, false, qVar.f11619b, new i(this, str, j9, qVar, uVar));
    }

    public final void o(String str, boolean z8, Map map, l lVar) {
        String[] strArr;
        long j9 = this.f11642k;
        this.f11642k = 1 + j9;
        HashMap hashMap = new HashMap();
        hashMap.put("r", Long.valueOf(j9));
        hashMap.put("a", str);
        hashMap.put("b", map);
        E e9 = this.f11638g;
        e9.getClass();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("t", "d");
        hashMap2.put("d", hashMap);
        int i9 = e9.f2519b;
        s3.k kVar = (s3.k) e9.f2523f;
        if (i9 != 2) {
            kVar.t("Tried to send on an unconnected connection", null, new Object[0]);
        } else {
            if (z8) {
                kVar.t("Sending data (contents hidden)", null, new Object[0]);
            } else {
                kVar.t("Sending data: %s", null, hashMap2);
            }
            x xVar = (x) e9.f2521d;
            xVar.e();
            try {
                String z9 = p8.a.z(hashMap2);
                if (z9.length() <= 16384) {
                    strArr = new String[]{z9};
                } else {
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < z9.length()) {
                        int i11 = i10 + 16384;
                        arrayList.add(z9.substring(i10, Math.min(i11, z9.length())));
                        i10 = i11;
                    }
                    strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                }
                if (strArr.length > 1) {
                    xVar.f11664a.b0(StringUtils.EMPTY + strArr.length);
                }
                for (String str2 : strArr) {
                    xVar.f11664a.b0(str2);
                }
            } catch (IOException e10) {
                xVar.f11673j.z("Failed to serialize message: " + hashMap2.toString(), e10);
                xVar.f();
            }
        }
        this.l.put(Long.valueOf(j9), lVar);
    }

    public final void p() {
        if (this.f11635d.size() == 0) {
            m mVar = this.f11639h;
            AbstractC1195i.k(mVar == m.f11601a, "Not in disconnected state: %s", mVar);
            boolean z8 = this.f11647r;
            boolean z9 = this.f11649t;
            this.f11654y.t("Scheduling connection attempt", null, new Object[0]);
            this.f11647r = false;
            this.f11649t = false;
            RunnableC0683b runnableC0683b = new RunnableC0683b(this, z8, z9);
            f5.a aVar = this.f11655z;
            aVar.getClass();
            RunnableC0054c runnableC0054c = new RunnableC0054c(22, aVar, runnableC0683b, false);
            ScheduledFuture scheduledFuture = aVar.f11996h;
            s3.k kVar = aVar.f11990b;
            if (scheduledFuture != null) {
                kVar.t("Cancelling previous scheduled retry", null, new Object[0]);
                aVar.f11996h.cancel(false);
                aVar.f11996h = null;
            }
            long j9 = 0;
            if (!aVar.f11998j) {
                long j10 = aVar.f11997i;
                if (j10 == 0) {
                    aVar.f11997i = aVar.f11991c;
                } else {
                    aVar.f11997i = Math.min((long) (j10 * aVar.f11994f), aVar.f11992d);
                }
                double d4 = aVar.f11993e;
                double d7 = aVar.f11997i;
                j9 = (long) ((aVar.f11995g.nextDouble() * d4 * d7) + ((1.0d - d4) * d7));
            }
            aVar.f11998j = false;
            kVar.t("Scheduling retry in %dms", null, Long.valueOf(j9));
            aVar.f11996h = aVar.f11989a.schedule(runnableC0054c, j9, TimeUnit.MILLISECONDS);
        }
    }
}
