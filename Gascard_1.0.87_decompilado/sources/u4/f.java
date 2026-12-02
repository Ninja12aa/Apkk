package u4;

import L0.C0115b;
import M4.j;
import O2.B8;
import O2.C0;
import O2.C0370v6;
import O2.C8;
import O2.D;
import O2.EnumC0241i6;
import O2.EnumC0251j6;
import O2.EnumC0261k6;
import O2.EnumC0350t6;
import O2.EnumC0360u6;
import O2.T5;
import O2.U5;
import O2.Y5;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import k4.C1373a;
import n.H0;
import o4.l;
import q4.C1623b;
import v2.C1847i;
import v2.m;
import v2.v;
import v4.C1853a;
import w4.C1871a;
import w4.C1872b;
import x2.C1886b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends l3.e {
    public static final C1872b j = C1872b.f13988b;

    /* renamed from: k, reason: collision with root package name */
    public static boolean f13605k = true;

    /* renamed from: d, reason: collision with root package name */
    public final C1623b f13606d;

    /* renamed from: e, reason: collision with root package name */
    public final g f13607e;

    /* renamed from: f, reason: collision with root package name */
    public final C8 f13608f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f13609g;

    /* renamed from: h, reason: collision with root package name */
    public final C1871a f13610h = new C1871a();

    /* renamed from: i, reason: collision with root package name */
    public boolean f13611i;

    public f(o4.f fVar, C1623b c1623b, g gVar, C8 c8) {
        v.h("MlKitContext can not be null", fVar);
        v.h("BarcodeScannerOptions can not be null", c1623b);
        this.f13606d = c1623b;
        this.f13607e = gVar;
        this.f13608f = c8;
        this.f13609g = new io.sentry.internal.debugmeta.b(fVar.b());
    }

    @Override // l3.e
    public final List h(C1853a c1853a) {
        f fVar;
        C1853a c1853a2;
        EnumC0251j6 enumC0251j6;
        ArrayList a6;
        synchronized (this) {
            try {
                try {
                    C1871a c1871a = this.f13610h;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    c1871a.a(c1853a);
                    try {
                        a6 = this.f13607e.a(c1853a);
                        fVar = this;
                        c1853a2 = c1853a;
                    } catch (C1373a e5) {
                        e = e5;
                        fVar = this;
                        c1853a2 = c1853a;
                    }
                    try {
                        fVar.j(EnumC0251j6.NO_ERROR, elapsedRealtime, c1853a2, a6);
                        f13605k = false;
                        return a6;
                    } catch (C1373a e6) {
                        e = e6;
                        C1373a c1373a = e;
                        if (c1373a.f11424H == 14) {
                            enumC0251j6 = EnumC0251j6.MODEL_NOT_DOWNLOADED;
                        } else {
                            enumC0251j6 = EnumC0251j6.UNKNOWN_ERROR;
                        }
                        fVar.j(enumC0251j6, elapsedRealtime, c1853a2, null);
                        throw c1373a;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [H.i, java.lang.Object] */
    public final void j(final EnumC0251j6 enumC0251j6, long j6, final C1853a c1853a, List list) {
        int i6;
        final D d6 = new D();
        final D d7 = new D();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                s4.g gVar = (s4.g) it.next();
                int format = gVar.f12832a.getFormat();
                if (format > 4096 || format == 0) {
                    format = -1;
                }
                EnumC0350t6 enumC0350t6 = (EnumC0350t6) AbstractC1814a.f13585a.get(format);
                if (enumC0350t6 == null) {
                    enumC0350t6 = EnumC0350t6.FORMAT_UNKNOWN;
                }
                d6.a(enumC0350t6);
                EnumC0360u6 enumC0360u6 = (EnumC0360u6) AbstractC1814a.f13586b.get(gVar.f12832a.u());
                if (enumC0360u6 == null) {
                    enumC0360u6 = EnumC0360u6.TYPE_UNKNOWN;
                }
                d7.a(enumC0360u6);
            }
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j6;
        this.f13608f.b(new B8() { // from class: u4.e
            /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, n.H0] */
            /* JADX WARN: Type inference failed for: r7v0, types: [H.i, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v0, types: [H.i, java.lang.Object] */
            @Override // O2.B8
            public final j a() {
                int limit;
                T5 t52;
                EnumC0241i6 enumC0241i6;
                f fVar = f.this;
                long j7 = elapsedRealtime;
                EnumC0251j6 enumC0251j62 = enumC0251j6;
                D d8 = d6;
                D d9 = d7;
                C1853a c1853a2 = c1853a;
                ?? obj = new Object();
                ?? obj2 = new Object();
                obj2.f1326H = Long.valueOf(j7 & Long.MAX_VALUE);
                obj2.f1327L = enumC0251j62;
                obj2.f1328M = Boolean.valueOf(f.f13605k);
                Boolean bool = Boolean.TRUE;
                obj2.f1329Q = bool;
                obj2.f1330X = bool;
                obj.f1326H = new Y5(obj2);
                obj.f1327L = AbstractC1814a.a(fVar.f13606d);
                obj.f1328M = d8.c();
                obj.f1329Q = d9.c();
                int i7 = c1853a2.f13842f;
                f.j.getClass();
                int i8 = c1853a2.f13842f;
                if (i8 == -1) {
                    Bitmap bitmap = c1853a2.f13837a;
                    v.g(bitmap);
                    limit = bitmap.getAllocationByteCount();
                } else if (i8 != 17 && i8 != 842094169) {
                    if (i8 != 35) {
                        limit = 0;
                    } else {
                        Image.Plane[] b6 = c1853a2.b();
                        v.g(b6);
                        limit = (b6[0].getBuffer().limit() * 3) / 2;
                    }
                } else {
                    v.g(null);
                    throw null;
                }
                io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(16, false);
                if (i7 != -1) {
                    if (i7 != 35) {
                        if (i7 != 842094169) {
                            if (i7 != 16) {
                                if (i7 != 17) {
                                    t52 = T5.UNKNOWN_FORMAT;
                                } else {
                                    t52 = T5.NV21;
                                }
                            } else {
                                t52 = T5.NV16;
                            }
                        } else {
                            t52 = T5.YV12;
                        }
                    } else {
                        t52 = T5.YUV_420_888;
                    }
                } else {
                    t52 = T5.BITMAP;
                }
                bVar.f9933L = t52;
                bVar.f9934M = Integer.valueOf(Integer.MAX_VALUE & limit);
                obj.f1330X = new U5(bVar);
                ?? obj3 = new Object();
                if (fVar.f13611i) {
                    enumC0241i6 = EnumC0241i6.TYPE_THICK;
                } else {
                    enumC0241i6 = EnumC0241i6.TYPE_THIN;
                }
                obj3.f11849M = enumC0241i6;
                obj3.f11850Q = new C0370v6(obj);
                return new j((H0) obj3, 0);
            }
        }, EnumC0261k6.ON_DEVICE_BARCODE_DETECT);
        ?? obj = new Object();
        obj.f1326H = enumC0251j6;
        obj.f1327L = Boolean.valueOf(f13605k);
        obj.f1328M = AbstractC1814a.a(this.f13606d);
        obj.f1329Q = d6.c();
        obj.f1330X = d7.c();
        final C0 c02 = new C0(obj);
        final io.flutter.plugin.editing.a aVar = new io.flutter.plugin.editing.a(17, this);
        final C8 c8 = this.f13608f;
        final EnumC0261k6 enumC0261k6 = EnumC0261k6.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        l.zza.execute(new Runnable() { // from class: O2.A8
            @Override // java.lang.Runnable
            public final void run() {
                final C8 c82 = C8.this;
                HashMap hashMap = c82.j;
                final EnumC0261k6 enumC0261k62 = enumC0261k6;
                if (!hashMap.containsKey(enumC0261k62)) {
                    hashMap.put(enumC0261k62, new C0363v());
                }
                ((C0363v) hashMap.get(enumC0261k62)).d(c02, Long.valueOf(elapsedRealtime));
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (!c82.d(enumC0261k62, elapsedRealtime2)) {
                    return;
                }
                c82.f2342i.put(enumC0261k62, Long.valueOf(elapsedRealtime2));
                o4.l lVar = o4.l.zza;
                final io.flutter.plugin.editing.a aVar2 = aVar;
                lVar.execute(new Runnable() { // from class: O2.z8
                    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, l3.q] */
                    /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object, n.H0] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        r rVar;
                        EnumC0241i6 enumC0241i6;
                        C8 c83 = C8.this;
                        HashMap hashMap2 = c83.j;
                        EnumC0261k6 enumC0261k63 = enumC0261k62;
                        C0363v c0363v = (C0363v) hashMap2.get(enumC0261k63);
                        if (c0363v != null) {
                            Iterator it2 = ((C0294o) c0363v.b()).iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                Object obj2 = (Collection) c0363v.f3082Q.get(next);
                                if (obj2 == null) {
                                    obj2 = new ArrayList(3);
                                }
                                List list2 = (List) obj2;
                                if (list2 instanceof RandomAccess) {
                                    rVar = new r(c0363v, next, list2, null);
                                } else {
                                    rVar = new r(c0363v, next, list2, null);
                                }
                                ArrayList arrayList = new ArrayList(rVar);
                                Collections.sort(arrayList);
                                ?? obj3 = new Object();
                                Iterator it3 = arrayList.iterator();
                                long j7 = 0;
                                while (it3.hasNext()) {
                                    j7 += ((Long) it3.next()).longValue();
                                }
                                obj3.f11526M = Long.valueOf((j7 / arrayList.size()) & Long.MAX_VALUE);
                                obj3.f11524H = Long.valueOf(C8.a(arrayList, 100.0d) & Long.MAX_VALUE);
                                obj3.f11529Y = Long.valueOf(C8.a(arrayList, 75.0d) & Long.MAX_VALUE);
                                obj3.f11528X = Long.valueOf(C8.a(arrayList, 50.0d) & Long.MAX_VALUE);
                                obj3.f11527Q = Long.valueOf(C8.a(arrayList, 25.0d) & Long.MAX_VALUE);
                                obj3.f11525L = Long.valueOf(C8.a(arrayList, 0.0d) & Long.MAX_VALUE);
                                P5 p52 = new P5(obj3);
                                int size = arrayList.size();
                                u4.f fVar = (u4.f) aVar2.f7823L;
                                C0 c03 = (C0) next;
                                ?? obj4 = new Object();
                                if (fVar.f13611i) {
                                    enumC0241i6 = EnumC0241i6.TYPE_THICK;
                                } else {
                                    enumC0241i6 = EnumC0241i6.TYPE_THIN;
                                }
                                obj4.f11849M = enumC0241i6;
                                C0374w0 c0374w0 = new C0374w0(2);
                                c0374w0.f3113M = Integer.valueOf(size & Integer.MAX_VALUE);
                                c0374w0.f3112L = c03;
                                c0374w0.f3114Q = p52;
                                obj4.f11852Y = new D0(c0374w0);
                                o4.l.zza.execute(new RunnableC0402y8(c83, new M4.j((n.H0) obj4, 0), enumC0261k63, c83.c(), 0));
                            }
                            hashMap2.remove(enumC0261k63);
                        }
                    }
                });
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        boolean z3 = this.f13611i;
        long j7 = currentTimeMillis - elapsedRealtime;
        io.sentry.internal.debugmeta.b bVar = this.f13609g;
        if (true != z3) {
            i6 = 24301;
        } else {
            i6 = 24302;
        }
        int i7 = i6;
        int a6 = enumC0251j6.a();
        synchronized (bVar) {
            AtomicLong atomicLong = (AtomicLong) bVar.f9934M;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && elapsedRealtime2 - ((AtomicLong) bVar.f9934M).get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            ((C1886b) bVar.f9933L).e(new m(0, Arrays.asList(new C1847i(i7, a6, 0, j7, currentTimeMillis, null, null, 0, -1)))).j(new C0115b(1, elapsedRealtime2, bVar));
        }
    }
}
