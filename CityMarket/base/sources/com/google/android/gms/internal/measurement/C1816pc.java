package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import android.util.Pair;
import com.google.common.collect.AbstractC2395t;
import com.google.common.collect.AbstractC2397v;
import com.google.common.io.Files;
import com.google.common.util.concurrent.AbstractRunnableC2402a;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.android.SystemUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.pc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1816pc {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1782nc f18232i = new C1782nc(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Vb f18233j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile C1580bd f18234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1898ua f18235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC2397v f18239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bc f18240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1597cd f18241h;

    static {
        C1647fc c1647fc = new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.fc
            @Override // com.google.common.base.g
            public final /* synthetic */ Object apply(Object obj) {
                C1782nc c1782nc = C1816pc.f18232i;
                return "";
            }
        };
        int i10 = AbstractC2397v.f20891c;
        f18233j = new Vb(c1647fc, false, false, false, false, com.google.common.collect.X.f20821j);
    }

    public C1816pc(C1898ua c1898ua, Vb vb2, String str, byte[] bArr) {
        this.f18235b = c1898ua;
        String strA = vb2.a(c1898ua.f18416b);
        this.f18236c = strA;
        this.f18237d = "";
        this.f18238e = vb2.f17769b;
        this.f18239f = vb2.f17770c;
        this.f18234a = null;
        this.f18240g = new Bc();
        this.f18241h = new C1597cd(c1898ua, strA, "", false);
    }

    public final C1580bd a() {
        C1580bd c1580bd = this.f18234a;
        if (c1580bd == null) {
            synchronized (this) {
                try {
                    c1580bd = this.f18234a;
                    if (c1580bd == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                        try {
                            C1580bd c1580bdA = this.f18241h.a();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            int i10 = c1580bdA.f17916e.f17884c - 2;
                            if (i10 != 15 && i10 != 16) {
                                C1898ua c1898ua = this.f18235b;
                                c1898ua.f18421g.a();
                                if (c1580bdA.f17916e.f17882a && c1580bdA.f17913b.isEmpty()) {
                                    c1898ua.a().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.Xb
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f17823a.b();
                                        }
                                    });
                                    c1580bdA = C1580bd.b(C1631ed.G(), c1580bdA);
                                } else {
                                    c1898ua.a().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.gc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AbstractRunnableC2402a.C0241a c0241aB;
                                            final C1816pc c1816pc = this.f18030a;
                                            final C1580bd c1580bdA2 = c1816pc.a();
                                            C1898ua c1898ua2 = c1816pc.f18235b;
                                            Vc vcB = c1898ua2.f18421g.b();
                                            com.google.common.base.A a10 = c1898ua2.f18418d;
                                            boolean z10 = vcB.f17781j;
                                            String str = c1580bdA2.f17913b;
                                            if (z10) {
                                                boolean zA = com.google.common.base.n.a(str);
                                                boolean z11 = vcB.f17780i;
                                                if (zA && !z11) {
                                                    com.google.common.util.concurrent.x xVar = com.google.common.util.concurrent.x.f21085b;
                                                    return;
                                                }
                                                Ma maZ = Pa.z();
                                                C1563ad c1563ad = c1580bdA2.f17916e;
                                                c1563ad.getClass();
                                                Na naY = Oa.y();
                                                naY.m();
                                                ((Oa) naY.f17495b).A(c1563ad.f17883b);
                                                naY.m();
                                                ((Oa) naY.f17495b).B(c1563ad.f17884c);
                                                Oa oa2 = (Oa) naY.p();
                                                maZ.m();
                                                ((Pa) maZ.f17495b).B(oa2);
                                                if (!com.google.common.base.n.a(str)) {
                                                    maZ.m();
                                                    ((Pa) maZ.f17495b).A(str);
                                                }
                                                if (z11) {
                                                    maZ.m();
                                                    ((Pa) maZ.f17495b).C(c1816pc.f18236c);
                                                }
                                                c0241aB = ((Ua) a10.get()).c((Pa) maZ.p());
                                            } else {
                                                if (com.google.common.base.n.a(str)) {
                                                    com.google.common.util.concurrent.x xVar2 = com.google.common.util.concurrent.x.f21085b;
                                                    return;
                                                }
                                                c0241aB = ((Ua) a10.get()).b(str);
                                            }
                                            com.google.common.util.concurrent.t.a(c0241aB, Va.class, new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.ac
                                                @Override // com.google.common.util.concurrent.j
                                                public final ListenableFuture apply(Object obj) {
                                                    C1816pc c1816pc2 = c1816pc;
                                                    c1816pc2.getClass();
                                                    int i11 = ((Va) obj).f17767a;
                                                    if ((i11 == 29501 || i11 == 29537 || i11 == 29538 || i11 == 29539 || i11 == 29540 || i11 == 29541 || i11 == 29542 || i11 == 29543 || i11 == 29544 || i11 == 29547) && c1580bdA2.f17916e.f17882a) {
                                                        c1816pc2.b();
                                                    }
                                                    return com.google.common.util.concurrent.x.f21085b;
                                                }
                                            }, c1898ua2.a());
                                        }
                                    });
                                    c1898ua.f18415a.a(c1580bdA.f17914c, this.f18239f, this.f18236c);
                                    if (!this.f18237d.equals("")) {
                                        c1898ua.a().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.Yb
                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r5v32, types: [com.google.android.gms.internal.measurement.Cc] */
                                            @Override // java.lang.Runnable
                                            public final void run() throws IOException {
                                                String string;
                                                String strConcat;
                                                Uri uri;
                                                Cb cb2;
                                                Ae ae2;
                                                final C1816pc c1816pc = this.f17838a;
                                                C1898ua c1898ua2 = c1816pc.f18235b;
                                                String str = c1816pc.f18236c;
                                                C1633ef c1633ef = Dc.f17359a;
                                                C1716je c1716je = new C1716je();
                                                c1716je.f18103d = Ae.f17282a;
                                                byte b10 = (byte) (c1716je.f18105f | 2);
                                                c1716je.f18104e = true;
                                                c1716je.f18105f = (byte) (b10 | 1);
                                                Context context = c1898ua2.f18416b;
                                                Pattern pattern = Kd.f17531a;
                                                Jd jd2 = new Jd(context, null);
                                                Ca.a(Kd.f17531a.matcher("phenotype").matches(), "Module must match [a-z]+(_[a-z]+)*: %s", "phenotype");
                                                Ca.a(!Kd.f17533c.contains("phenotype"), "Module name is reserved and cannot be used: %s", "phenotype");
                                                jd2.f17515c = "all_accounts.pb";
                                                Account account = Ed.f17386a;
                                                Account account2 = jd2.f17514b;
                                                Ca.a(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
                                                Ca.a(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
                                                Ca.a(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
                                                if (Ed.f17386a.equals(account2)) {
                                                    string = "shared";
                                                } else {
                                                    String str2 = account2.type;
                                                    String str3 = account2.name;
                                                    StringBuilder sb2 = new StringBuilder(p183l7.i.e(1, str2) + String.valueOf(str3).length());
                                                    sb2.append(str2);
                                                    sb2.append(':');
                                                    sb2.append(str3);
                                                    string = sb2.toString();
                                                }
                                                String str4 = jd2.f17515c;
                                                StringBuilder sb3 = new StringBuilder(string.length() + 18 + String.valueOf(str4).length());
                                                sb3.append("/files/phenotype/");
                                                sb3.append(string);
                                                sb3.append('/');
                                                sb3.append(str4);
                                                String string2 = sb3.toString();
                                                com.google.common.collect.V vF = jd2.f17516d.f();
                                                Pattern pattern2 = Yd.f17840a;
                                                if (vF.isEmpty()) {
                                                    strConcat = null;
                                                } else {
                                                    com.google.common.base.j jVarB = com.google.common.base.j.b("+");
                                                    Iterator it = vF.iterator();
                                                    StringBuilder sb4 = new StringBuilder();
                                                    jVarB.a(sb4, it);
                                                    strConcat = "transform=".concat(String.valueOf(sb4.toString()));
                                                }
                                                Uri uriBuild = new Uri.Builder().scheme("android").authority(jd2.f17513a).path(string2).encodedFragment(strConcat).build();
                                                if (uriBuild == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                c1716je.f18100a = uriBuild;
                                                Cb cbZ = Cb.z();
                                                if (cbZ == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                c1716je.f18101b = cbZ;
                                                C1633ef c1633ef2 = Dc.f17359a;
                                                c1633ef2.getClass();
                                                com.google.common.base.t tVar = new com.google.common.base.t(c1633ef2);
                                                byte b11 = (byte) (c1716je.f18105f | 2);
                                                c1716je.f18105f = b11;
                                                if (c1716je.f18102c == null) {
                                                    AbstractC2395t.b bVar = AbstractC2395t.f20876b;
                                                    c1716je.f18102c = com.google.common.collect.V.f20803e;
                                                }
                                                if (b11 != 3 || (uri = c1716je.f18100a) == null || (cb2 = c1716je.f18101b) == null || (ae2 = c1716je.f18103d) == null) {
                                                    StringBuilder sb5 = new StringBuilder();
                                                    if (c1716je.f18100a == null) {
                                                        sb5.append(" uri");
                                                    }
                                                    if (c1716je.f18101b == null) {
                                                        sb5.append(" schema");
                                                    }
                                                    if (c1716je.f18103d == null) {
                                                        sb5.append(" variantConfig");
                                                    }
                                                    if ((c1716je.f18105f & 1) == 0) {
                                                        sb5.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((c1716je.f18105f & 2) == 0) {
                                                        sb5.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb5.toString()));
                                                }
                                                C1733ke c1733ke = new C1733ke(uri, cb2, tVar, c1716je.f18102c, ae2, c1716je.f18104e, false, null);
                                                C1953xe c1953xe = Dc.f17361c;
                                                if (c1953xe == null) {
                                                    synchronized (Dc.f17360b) {
                                                        try {
                                                            c1953xe = Dc.f17361c;
                                                            if (c1953xe == null) {
                                                                C1970ye c1970ye = new C1970ye();
                                                                c1970ye.f18504a = c1898ua2.a();
                                                                c1970ye.f18505b = (Dd) c1898ua2.f18420f.get();
                                                                Be be2 = Be.f17314a;
                                                                zzvj.ALLOWED.getClass();
                                                                HashMap map = c1970ye.f18506c;
                                                                com.google.common.base.o.c("singleproc", !map.containsKey("singleproc"), "There is already a factory registered for the ID %s");
                                                                map.put("singleproc", be2);
                                                                C1953xe c1953xe2 = new C1953xe(c1970ye.f18504a, c1970ye.f18505b, c1970ye.f18507d, c1970ye.f18506c, null);
                                                                Dc.f17361c = c1953xe2;
                                                                c1953xe = c1953xe2;
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                ConcurrentHashMap concurrentHashMap = c1953xe.f18476a;
                                                Uri uri2 = c1733ke.f18121a;
                                                Pair pairCreate = (Pair) concurrentHashMap.get(uri2);
                                                if (pairCreate == null) {
                                                    Uri uri3 = c1733ke.f18121a;
                                                    com.google.common.base.o.c(uri3, uri3.isHierarchical(), "Uri must be hierarchical: %s");
                                                    String lastPathSegment = uri3.getLastPathSegment();
                                                    int i11 = com.google.common.base.n.f20535a;
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    com.google.common.base.o.c(uri3, (iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s");
                                                    com.google.common.base.o.d("Handler cannot be null", c1733ke.f18123c != null);
                                                    AbstractC1565af abstractC1565af = (AbstractC1565af) c1953xe.f18480e.get("singleproc");
                                                    com.google.common.base.o.c("singleproc", abstractC1565af != null, "No XDataStoreVariantFactory registered for ID %s");
                                                    String lastPathSegment2 = c1733ke.f18121a.getLastPathSegment();
                                                    if (lastPathSegment2 == null) {
                                                        lastPathSegment2 = "";
                                                    }
                                                    int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                                                    if (iLastIndexOf2 != -1) {
                                                        lastPathSegment2 = lastPathSegment2.substring(0, iLastIndexOf2);
                                                    }
                                                    String str5 = lastPathSegment2;
                                                    com.google.common.util.concurrent.g.a aVarF = com.google.common.util.concurrent.t.f(com.google.common.util.concurrent.t.c(c1733ke.f18121a), c1953xe.f18479d, com.google.common.util.concurrent.C.a());
                                                    zzvj zzvjVar = zzvj.ALLOWED;
                                                    Executor executor = c1953xe.f18477b;
                                                    Ne neB = abstractC1565af.b(c1733ke, str5, executor, c1953xe.f18478c, zzvjVar);
                                                    abstractC1565af.a(zzvjVar);
                                                    C1885te c1885te = new C1885te(neB, c1953xe.f18481f, aVarF, false, "singleproc");
                                                    AbstractC2395t abstractC2395t = c1733ke.f18124d;
                                                    if (!abstractC2395t.isEmpty()) {
                                                        C1868se c1868seA = C1868se.a(abstractC2395t, executor);
                                                        synchronized (c1885te.f17847g) {
                                                            c1885te.f17849i.add(c1868seA);
                                                        }
                                                    }
                                                    pairCreate = Pair.create(c1885te, c1733ke);
                                                    Pair pair = (Pair) concurrentHashMap.putIfAbsent(uri2, pairCreate);
                                                    if (pair != null) {
                                                        pairCreate = pair;
                                                    }
                                                }
                                                C1885te c1885te2 = (C1885te) pairCreate.first;
                                                AbstractC1919ve abstractC1919ve = (AbstractC1919ve) pairCreate.second;
                                                if (c1733ke.equals(abstractC1919ve)) {
                                                    final com.google.common.util.concurrent.g.b bVarA = c1885te2.a(new com.google.common.base.g(str, "") { // from class: com.google.android.gms.internal.measurement.Cc

                                                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                                                        public final /* synthetic */ String f17324a;

                                                        @Override // com.google.common.base.g
                                                        public final Object apply(Object obj) {
                                                            Cb cb3 = (Cb) obj;
                                                            C1633ef c1633ef3 = Dc.f17359a;
                                                            Ab abZ = Ab.z();
                                                            String str6 = this.f17324a;
                                                            C1984zb c1984zb = (C1984zb) cb3.y(str6, abZ).p();
                                                            if (!Collections.unmodifiableList(((Ab) c1984zb.f17495b).y()).contains("")) {
                                                                c1984zb.m();
                                                                ((Ab) c1984zb.f17495b).A("");
                                                            }
                                                            Bb bb2 = (Bb) cb3.p();
                                                            c1984zb.m();
                                                            ((Ab) c1984zb.f17495b).B("");
                                                            Ab ab2 = (Ab) c1984zb.p();
                                                            bb2.m();
                                                            ((Cb) bb2.f17495b).A().put(str6, ab2);
                                                            return (Cb) bb2.p();
                                                        }
                                                    }, c1898ua2.a());
                                                    bVarA.c(new Runnable() { // from class: com.google.android.gms.internal.measurement.bc
                                                        @Override // java.lang.Runnable
                                                        public final /* synthetic */ void run() {
                                                            ListenableFuture listenableFuture = bVarA;
                                                            C1816pc c1816pc2 = c1816pc;
                                                            c1816pc2.getClass();
                                                            try {
                                                                com.google.common.util.concurrent.t.b(listenableFuture);
                                                            } catch (Exception e10) {
                                                                String str6 = c1816pc2.f18236c;
                                                                Log.w("FlagStore", Dc.a.m(new StringBuilder(String.valueOf(str6).length() + 73), "Failed to store account on flag read for: ", str6, " which may lead to stale flags."), e10);
                                                            }
                                                        }
                                                    }, c1898ua2.a());
                                                    return;
                                                }
                                                String strA = com.google.common.base.z.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", c1733ke.f18122b.getClass().getSimpleName(), c1733ke.f18121a);
                                                com.google.common.base.o.c("uri", c1733ke.f18121a.equals(abstractC1919ve.a()), strA);
                                                com.google.common.base.o.c("schema", c1733ke.f18122b.equals(abstractC1919ve.b()), strA);
                                                com.google.common.base.o.c("handler", c1733ke.f18123c.equals(abstractC1919ve.c()), strA);
                                                com.google.common.base.o.c("migrations", c1733ke.f18124d.equals(abstractC1919ve.d()), strA);
                                                com.google.common.base.o.c("variantConfig", c1733ke.f18125e.equals(abstractC1919ve.e()), strA);
                                                com.google.common.base.o.c("useGeneratedExtensionRegistry", c1733ke.f18126f == abstractC1919ve.f(), strA);
                                                throw new IllegalArgumentException(com.google.common.base.z.a(strA, SystemUtils.UNKNOWN));
                                            }
                                        });
                                    }
                                    C1834qd c1834qd = this.f18241h.f17944a.f18421g;
                                    zzaea zzaeaVar = zzaea.FILE;
                                    C1848rb c1848rbD = c1834qd.d();
                                    if (c1848rbD.A() && c1848rbD.F().contains(zzaeaVar) && !c1848rbD.L()) {
                                        c1898ua.a().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.Zb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                final ListenableFuture listenableFutureD;
                                                C1816pc c1816pc = this.f17864a;
                                                final Nc nc2 = c1816pc.f18235b.f18423i;
                                                zzaea zzaeaVar2 = zzaea.FILE;
                                                boolean z10 = c1816pc.f18238e;
                                                C1596cc c1596cc = new Lc() { // from class: com.google.android.gms.internal.measurement.cc
                                                    /* JADX WARN: Code duplicated, block: B:41:0x006c A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:27:0x004f, B:29:0x0053, B:31:0x0057, B:36:0x0061, B:41:0x006c, B:42:0x0076), top: B:49:0x004f }] */
                                                    @Override // com.google.android.gms.internal.measurement.Lc
                                                    public final boolean a(Y1 y10) {
                                                        C1782nc c1782nc = C1816pc.f18232i;
                                                        c1782nc.getClass();
                                                        if (y10 == null || y10.isEmpty()) {
                                                            return false;
                                                        }
                                                        Iterator<E> it = y10.iterator();
                                                        boolean z11 = false;
                                                        while (it.hasNext()) {
                                                            Wb wb2 = (Wb) c1782nc.f18185a.get((String) it.next());
                                                            if (wb2 != null) {
                                                                C1816pc c1816pc2 = wb2.f17799a;
                                                                boolean z12 = true;
                                                                if (c1816pc2.f18238e) {
                                                                    C1580bd c1580bd2 = c1816pc2.f18234a;
                                                                    if (c1580bd2 != null && (c1580bd2.f17912a || c1580bd2.f17916e.f17883b == 3 || c1816pc2.f18241h.b())) {
                                                                        synchronized (c1816pc2) {
                                                                            try {
                                                                                C1580bd c1580bd3 = c1816pc2.f18234a;
                                                                                if (c1580bd3 != null) {
                                                                                    if (c1580bd3.f17912a) {
                                                                                        c1816pc2.f18234a = null;
                                                                                        c1816pc2.f18240g.f17308a.incrementAndGet();
                                                                                    } else {
                                                                                        if (c1580bd3.f17916e.f17883b != 3) {
                                                                                            z12 = false;
                                                                                        }
                                                                                        if (z12 || c1816pc2.f18241h.b()) {
                                                                                            c1816pc2.f18234a = null;
                                                                                            c1816pc2.f18240g.f17308a.incrementAndGet();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                    z12 = false;
                                                                }
                                                                z11 |= z12;
                                                            }
                                                        }
                                                        return z11;
                                                    }
                                                };
                                                final Uc uc2 = (Uc) nc2.f17595c.get();
                                                if (uc2 == null && !z10) {
                                                    com.google.common.util.concurrent.x xVar = com.google.common.util.concurrent.x.f21085b;
                                                    return;
                                                }
                                                int iZza = 1 << zzaeaVar2.zza();
                                                if ((nc2.f17597e & iZza) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = nc2.f17598f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i11 = nc2.f17597e;
                                                            if ((i11 & iZza) == 0) {
                                                                copyOnWriteArrayList.add(c1596cc);
                                                                nc2.f17597e = iZza | i11;
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                if (nc2.f17600h == null) {
                                                    synchronized (nc2.f17599g) {
                                                        try {
                                                            if (nc2.f17600h == null) {
                                                                if (uc2 == null) {
                                                                    uc2 = new Uc() { // from class: com.google.android.gms.internal.measurement.Kc
                                                                        @Override // com.google.android.gms.internal.measurement.Uc
                                                                        public final /* synthetic */ void zza() {
                                                                        }
                                                                    };
                                                                }
                                                                Context context = nc2.f17593a;
                                                                if (C1696ia.b(context)) {
                                                                    listenableFutureD = ((Ua) nc2.f17596d.get()).d(new Mc(nc2, uc2));
                                                                    nc2.f17600h = listenableFutureD;
                                                                } else {
                                                                    Ic ic2 = new Runnable() { // from class: com.google.android.gms.internal.measurement.Ic
                                                                        @Override // java.lang.Runnable
                                                                        public final /* synthetic */ void run() {
                                                                        }
                                                                    };
                                                                    com.google.common.base.A a10 = nc2.f17594b;
                                                                    listenableFutureD = com.google.common.util.concurrent.t.f(C1696ia.a(context, Executors.callable(ic2, null), (Executor) a10.get()), new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Jc
                                                                        @Override // com.google.common.util.concurrent.j
                                                                        public final ListenableFuture apply(Object obj) {
                                                                            Nc nc3 = nc2;
                                                                            return ((Ua) nc3.f17596d.get()).d(new Mc(nc3, uc2));
                                                                        }
                                                                    }, (Executor) a10.get());
                                                                    nc2.f17600h = listenableFutureD;
                                                                }
                                                                listenableFutureD.c(new Runnable() { // from class: com.google.android.gms.internal.measurement.Gc
                                                                    @Override // java.lang.Runnable
                                                                    public final /* synthetic */ void run() {
                                                                        try {
                                                                            com.google.common.util.concurrent.t.b(listenableFutureD);
                                                                        } catch (Exception e10) {
                                                                            Log.i("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e10);
                                                                        }
                                                                    }
                                                                }, (Executor) nc2.f17594b.get());
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                            if (!this.f18238e || c1580bdA.f17916e.f17884c != 17) {
                                this.f18234a = c1580bdA;
                            }
                            c1580bd = c1580bdA;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c1580bd;
    }

    public final void b() {
        final C1597cd c1597cd = this.f18241h;
        C1898ua c1898ua = c1597cd.f17944a;
        final com.google.common.util.concurrent.g.b bVarE = com.google.common.util.concurrent.t.e(((Ua) c1898ua.f18418d.get()).a(c1597cd.f17946c), new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.Yc
            @Override // com.google.common.base.g
            public final Object apply(Object obj) {
                Ra ra2 = (Ra) obj;
                C1614dd c1614ddF = C1631ed.F();
                if (ra2 == null) {
                    return (C1631ed) c1614ddF.p();
                }
                for (Ta ta2 : ra2.C()) {
                    C1648fd c1648fdE = C1665gd.E();
                    String strY = ta2.y();
                    c1648fdE.m();
                    ((C1665gd) c1648fdE.f17495b).F(strY);
                    int iN = ta2.N();
                    int i10 = iN - 1;
                    if (iN == 0) {
                        throw null;
                    }
                    if (i10 == 0) {
                        long jZ = ta2.z();
                        c1648fdE.m();
                        ((C1665gd) c1648fdE.f17495b).G(jZ);
                    } else if (i10 == 1) {
                        boolean zA = ta2.A();
                        c1648fdE.m();
                        ((C1665gd) c1648fdE.f17495b).H(zA);
                    } else if (i10 == 2) {
                        double dB = ta2.B();
                        c1648fdE.m();
                        ((C1665gd) c1648fdE.f17495b).I(dB);
                    } else if (i10 == 3) {
                        String strC = ta2.C();
                        c1648fdE.m();
                        ((C1665gd) c1648fdE.f17495b).J(strC);
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("No known flag type");
                        }
                        AbstractC1754m1 abstractC1754m1D = ta2.D();
                        c1648fdE.m();
                        ((C1665gd) c1648fdE.f17495b).K(abstractC1754m1D);
                    }
                    C1665gd c1665gd = (C1665gd) c1648fdE.p();
                    c1614ddF.m();
                    ((C1631ed) c1614ddF.f17495b).L(c1665gd);
                }
                String strB = ra2.B();
                c1614ddF.m();
                ((C1631ed) c1614ddF.f17495b).J(strB);
                String strY2 = ra2.y();
                c1614ddF.m();
                ((C1631ed) c1614ddF.f17495b).H(strY2);
                long jD = ra2.D();
                c1614ddF.m();
                ((C1631ed) c1614ddF.f17495b).K(jD);
                if (ra2.z()) {
                    AbstractC1754m1 abstractC1754m1A = ra2.A();
                    c1614ddF.m();
                    ((C1631ed) c1614ddF.f17495b).I(abstractC1754m1A);
                }
                return (C1631ed) c1614ddF.p();
            }
        }, c1898ua.a());
        com.google.common.util.concurrent.j jVar = new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.oc
            @Override // com.google.common.util.concurrent.j
            public final ListenableFuture apply(Object obj) {
                final C1631ed c1631ed = (C1631ed) obj;
                final C1597cd c1597cd2 = c1597cd;
                c1597cd2.getClass();
                Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.Xc
                    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        File fileCreateTempFile;
                        C1631ed c1631ed2 = c1631ed;
                        C1597cd c1597cd3 = c1597cd2;
                        c1597cd3.getClass();
                        try {
                            File file = new File((String) c1597cd3.f17945b.get());
                            Files.a(file);
                            fileCreateTempFile = File.createTempFile("snapshot", ".pb", file.getParentFile());
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                try {
                                    c1631ed2.c(fileOutputStream);
                                    fileOutputStream.flush();
                                    fileOutputStream.getFD().sync();
                                    fileOutputStream.close();
                                    if (fileCreateTempFile.renameTo(file)) {
                                        return null;
                                    }
                                    String strValueOf = String.valueOf(fileCreateTempFile);
                                    String string = file.toString();
                                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25 + string.length());
                                    sb2.append(strValueOf);
                                    sb2.append(" could not be renamed to ");
                                    sb2.append(string);
                                    throw new IOException(sb2.toString());
                                } catch (Throwable th) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                if (fileCreateTempFile != null) {
                                    try {
                                        fileCreateTempFile.delete();
                                    } catch (SecurityException e11) {
                                        e.addSuppressed(e11);
                                    }
                                }
                                Ka.a(Level.WARNING, c1597cd3.f17944a.a(), e, "Failed to update snapshot for %s flags may be stale.", c1597cd3.f17946c);
                            } catch (RuntimeException e12) {
                                e = e12;
                                if (fileCreateTempFile != null) {
                                    fileCreateTempFile.delete();
                                }
                                Ka.a(Level.WARNING, c1597cd3.f17944a.a(), e, "Failed to update snapshot for %s flags may be stale.", c1597cd3.f17946c);
                            }
                        } catch (IOException | RuntimeException e13) {
                            e = e13;
                            fileCreateTempFile = null;
                        }
                    }
                };
                com.google.common.util.concurrent.A a10 = c1597cd2.f17944a.a();
                com.google.common.util.concurrent.E e10 = new com.google.common.util.concurrent.E(callable);
                a10.execute(e10);
                return e10;
            }
        };
        C1898ua c1898ua2 = this.f18235b;
        com.google.common.util.concurrent.t.f(bVarE, jVar, c1898ua2.a()).c(new Runnable() { // from class: com.google.android.gms.internal.measurement.dc
            /* JADX WARN: Code duplicated, block: B:20:0x0039 A[Catch: CancellationException -> 0x0022, ExecutionException -> 0x0024, TryCatch #3 {CancellationException -> 0x0022, ExecutionException -> 0x0024, blocks: (B:3:0x0007, B:5:0x001d, B:18:0x002f, B:20:0x0039, B:22:0x0045, B:28:0x0055, B:30:0x0059, B:12:0x0026, B:33:0x0086), top: B:39:0x0007 }] */
            /* JADX WARN: Code duplicated, block: B:22:0x0045 A[Catch: CancellationException -> 0x0022, ExecutionException -> 0x0024, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0022, ExecutionException -> 0x0024, blocks: (B:3:0x0007, B:5:0x001d, B:18:0x002f, B:20:0x0039, B:22:0x0045, B:28:0x0055, B:30:0x0059, B:12:0x0026, B:33:0x0086), top: B:39:0x0007 }] */
            /* JADX WARN: Code duplicated, block: B:36:0x008f  */
            /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public final void run() {
                C1580bd c1580bd;
                Uc uc2;
                final C1816pc c1816pc = this.f17967a;
                ListenableFuture listenableFuture = bVarE;
                c1816pc.getClass();
                try {
                    C1631ed c1631ed = (C1631ed) com.google.common.util.concurrent.t.b(listenableFuture);
                    C1580bd c1580bdA = C1580bd.a(c1631ed, new C1563ad(6, 2, false));
                    boolean z10 = c1816pc.f18238e;
                    if (z10 || (c1580bd = c1816pc.f18234a) == null) {
                        synchronized (c1816pc) {
                            if (!z10) {
                                c1580bd = c1816pc.f18234a;
                                if (c1580bd != null) {
                                    if (!c1580bd.f17915d.equals(c1580bdA.f17915d)) {
                                        uc2 = (Uc) c1816pc.f18235b.f18419e.get();
                                        if (uc2 != null) {
                                            uc2.zza();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            c1816pc.f18234a = c1580bdA;
                            c1816pc.f18240g.f17308a.incrementAndGet();
                        }
                    } else if (!c1580bd.f17915d.equals(c1580bdA.f17915d)) {
                        uc2 = (Uc) c1816pc.f18235b.f18419e.get();
                        if (uc2 != null) {
                            uc2.zza();
                            return;
                        }
                        return;
                    }
                    if (c1816pc.f18238e) {
                        C1898ua c1898ua3 = c1816pc.f18235b;
                        AbstractRunnableC2402a.C0241a c0241aB = ((Ua) c1898ua3.f18418d.get()).b(c1631ed.y());
                        com.google.common.base.g gVar = new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.ec
                            @Override // com.google.common.base.g
                            public final /* synthetic */ Object apply(Object obj) {
                                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(c1816pc.f18236c)), (Throwable) obj);
                                return null;
                            }
                        };
                        com.google.common.util.concurrent.A a10 = c1898ua3.a();
                        int i10 = AbstractRunnableC2402a.f21018l;
                        AbstractRunnableC2402a.b bVar = new AbstractRunnableC2402a.b(c0241aB, Throwable.class, gVar);
                        c0241aB.c(bVar, com.google.common.util.concurrent.C.b(a10, bVar));
                    }
                } catch (CancellationException e10) {
                    e = e10;
                    if (e.getCause() instanceof SecurityException) {
                    }
                    String str = c1816pc.f18236c;
                    Log.w("FlagStore", Dc.a.m(new StringBuilder(String.valueOf(str).length() + 64), "Unable to update local snapshot for ", str, ", may result in stale flags."), e);
                } catch (ExecutionException e11) {
                    e = e11;
                    if (e.getCause() instanceof SecurityException) {
                        String str2 = c1816pc.f18236c;
                        Log.w("FlagStore", Dc.a.m(new StringBuilder(String.valueOf(str2).length() + 64), "Unable to update local snapshot for ", str2, ", may result in stale flags."), e);
                    }
                }
            }
        }, c1898ua2.a());
    }
}
