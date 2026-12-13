package e3;

import C0.C0030x;
import X2.l;
import X2.n;
import X2.t;
import X2.u;
import X2.w;
import Y2.k;
import Y2.m;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import b3.C0436a;
import com.google.crypto.tink.internal.r;
import g3.InterfaceC0754b;
import h3.InterfaceC0781a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import o0.C1022c;
import org.apache.tika.utils.StringUtils;
import q.f1;
import u7.AbstractC1330t;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11559a;

    /* renamed from: b, reason: collision with root package name */
    public final Z2.f f11560b;

    /* renamed from: c, reason: collision with root package name */
    public final f3.d f11561c;

    /* renamed from: d, reason: collision with root package name */
    public final c f11562d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f11563e;

    /* renamed from: f, reason: collision with root package name */
    public final g3.c f11564f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0781a f11565g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0781a f11566h;

    /* renamed from: i, reason: collision with root package name */
    public final f3.c f11567i;

    public i(Context context, Z2.f fVar, f3.d dVar, c cVar, Executor executor, g3.c cVar2, InterfaceC0781a interfaceC0781a, InterfaceC0781a interfaceC0781a2, f3.c cVar3) {
        this.f11559a = context;
        this.f11560b = fVar;
        this.f11561c = dVar;
        this.f11562d = cVar;
        this.f11563e = executor;
        this.f11564f = cVar2;
        this.f11565g = interfaceC0781a;
        this.f11566h = interfaceC0781a2;
        this.f11567i = cVar3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03dc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Y2.i iVar, int i9) {
        long j9;
        Z2.a aVar;
        String str;
        Z2.a aVar2;
        int i10;
        K0.g j10;
        String str2;
        Integer num;
        f1 f1Var;
        int i11;
        int i12;
        int i13;
        final i iVar2 = this;
        final Y2.i iVar3 = iVar;
        final int i14 = 1;
        final int i15 = 0;
        Z2.g a2 = iVar2.f11560b.a(iVar3.f7864a);
        long j11 = 0;
        while (true) {
            InterfaceC0754b interfaceC0754b = new InterfaceC0754b(iVar2) { // from class: e3.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f11552b;

                {
                    this.f11552b = iVar2;
                }

                @Override // g3.InterfaceC0754b
                public final Object c() {
                    Boolean bool;
                    switch (i15) {
                        case 0:
                            Y2.i iVar4 = iVar3;
                            f3.h hVar = (f3.h) this.f11552b.f11561c;
                            SQLiteDatabase a4 = hVar.a();
                            a4.beginTransaction();
                            try {
                                Long b9 = f3.h.b(a4, iVar4);
                                if (b9 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = hVar.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b9.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a4.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a4.endTransaction();
                            }
                        default:
                            f3.h hVar2 = (f3.h) this.f11552b.f11561c;
                            hVar2.getClass();
                            return (Iterable) hVar2.c(new D0.b(11, hVar2, iVar3));
                    }
                }
            };
            f3.h hVar = (f3.h) iVar2.f11564f;
            if (!((Boolean) hVar.f(interfaceC0754b)).booleanValue()) {
                hVar.f(new h(iVar2, j11, iVar3));
                return;
            }
            Iterable iterable = (Iterable) hVar.f(new InterfaceC0754b(iVar2) { // from class: e3.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f11552b;

                {
                    this.f11552b = iVar2;
                }

                @Override // g3.InterfaceC0754b
                public final Object c() {
                    Boolean bool;
                    switch (i14) {
                        case 0:
                            Y2.i iVar4 = iVar3;
                            f3.h hVar2 = (f3.h) this.f11552b.f11561c;
                            SQLiteDatabase a4 = hVar2.a();
                            a4.beginTransaction();
                            try {
                                Long b9 = f3.h.b(a4, iVar4);
                                if (b9 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = hVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b9.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a4.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a4.endTransaction();
                            }
                        default:
                            f3.h hVar22 = (f3.h) this.f11552b.f11561c;
                            hVar22.getClass();
                            return (Iterable) hVar22.c(new D0.b(11, hVar22, iVar3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            byte[] bArr = iVar3.f7865b;
            if (a2 == null) {
                AbstractC1404c.d(iVar3, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                aVar2 = new Z2.a(3, -1L);
                j9 = j11;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((f3.b) it.next()).f11951c);
                }
                if ((bArr != null ? i14 : i15) != 0) {
                    f3.c cVar = iVar2.f11567i;
                    Objects.requireNonNull(cVar);
                    C0436a c0436a = (C0436a) hVar.f(new C0030x(cVar, 28));
                    r rVar = new r();
                    rVar.f10780e = new HashMap();
                    rVar.f10778c = Long.valueOf(iVar2.f11565g.d());
                    rVar.f10779d = Long.valueOf(iVar2.f11566h.d());
                    rVar.f10776a = "GDT_CLIENT_METRICS";
                    V2.c cVar2 = new V2.c("proto");
                    c0436a.getClass();
                    C1022c c1022c = m.f7876a;
                    c1022c.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c1022c.d(byteArrayOutputStream, c0436a);
                    } catch (IOException unused) {
                    }
                    rVar.f10777b = new k(cVar2, byteArrayOutputStream.toByteArray());
                    arrayList.add(((W2.b) a2).a(rVar.d()));
                }
                W2.b bVar = (W2.b) a2;
                HashMap hashMap = new HashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Y2.h hVar2 = (Y2.h) it2.next();
                    String str3 = hVar2.f7858a;
                    if (hashMap.containsKey(str3)) {
                        ((List) hashMap.get(str3)).add(hVar2);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hVar2);
                        hashMap.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = hashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Y2.h hVar3 = (Y2.h) ((List) entry.getValue()).get(0);
                    w wVar = w.f7410a;
                    long d4 = bVar.f7266f.d();
                    long d7 = bVar.f7265e.d();
                    X2.j jVar = new X2.j(new X2.h(Integer.valueOf(hVar3.b("sdk-version")), hVar3.a("model"), hVar3.a("hardware"), hVar3.a("device"), hVar3.a("product"), hVar3.a("os-uild"), hVar3.a("manufacturer"), hVar3.a("fingerprint"), hVar3.a("locale"), hVar3.a("country"), hVar3.a("mcc_mnc"), hVar3.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Y2.h hVar4 : (List) entry.getValue()) {
                        Iterator it4 = it3;
                        k kVar = hVar4.f7860c;
                        V2.c cVar3 = kVar.f7873a;
                        long j12 = j11;
                        boolean equals = cVar3.equals(new V2.c("proto"));
                        byte[] bArr2 = kVar.f7874b;
                        if (equals) {
                            f1Var = new f1();
                            f1Var.f15291d = bArr2;
                        } else if (cVar3.equals(new V2.c("json"))) {
                            String str4 = new String(bArr2, Charset.forName("UTF-8"));
                            f1 f1Var2 = new f1();
                            f1Var2.f15292e = str4;
                            f1Var = f1Var2;
                        } else {
                            String o8 = AbstractC1404c.o("CctTransportBackend");
                            if (Log.isLoggable(o8, 5)) {
                                Log.w(o8, "Received event of unsupported encoding " + cVar3 + ". Skipping...");
                            }
                            it3 = it4;
                            j11 = j12;
                        }
                        f1Var.f15288a = Long.valueOf(hVar4.f7861d);
                        f1Var.f15290c = Long.valueOf(hVar4.f7862e);
                        String str5 = (String) hVar4.f7863f.get("tz-offset");
                        f1Var.f15293f = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        f1Var.f15294t = new n((u) u.f7408a.get(hVar4.b("net-type")), (t) t.f7406a.get(hVar4.b("mobile-subtype")));
                        Integer num2 = hVar4.f7859b;
                        if (num2 != null) {
                            f1Var.f15289b = num2;
                        }
                        String str6 = ((Long) f1Var.f15288a) == null ? " eventTimeMs" : StringUtils.EMPTY;
                        if (((Long) f1Var.f15290c) == null) {
                            str6 = str6.concat(" eventUptimeMs");
                        }
                        if (((Long) f1Var.f15293f) == null) {
                            str6 = AbstractC1330t.c(str6, " timezoneOffsetSeconds");
                        }
                        if (!str6.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(str6));
                        }
                        arrayList4.add(new X2.k(((Long) f1Var.f15288a).longValue(), (Integer) f1Var.f15289b, ((Long) f1Var.f15290c).longValue(), (byte[]) f1Var.f15291d, (String) f1Var.f15292e, ((Long) f1Var.f15293f).longValue(), (n) f1Var.f15294t));
                        it3 = it4;
                        j11 = j12;
                    }
                    arrayList3.add(new l(d4, d7, jVar, num, str2, arrayList4));
                    it3 = it3;
                    j11 = j11;
                }
                j9 = j11;
                X2.i iVar4 = new X2.i(arrayList3);
                URL url = bVar.f7264d;
                if (bArr != null) {
                    try {
                        W2.a a4 = W2.a.a(bArr);
                        str = a4.f7260b;
                        if (str == null) {
                            str = null;
                        }
                        String str7 = a4.f7259a;
                        if (str7 != null) {
                            url = W2.b.b(str7);
                        }
                    } catch (IllegalArgumentException unused3) {
                        aVar = new Z2.a(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    p2.b bVar2 = new p2.b(url, iVar4, str);
                    C0030x c0030x = new C0030x(bVar, 22);
                    int i16 = 5;
                    do {
                        j10 = c0030x.j(bVar2);
                        URL url2 = (URL) j10.f4037c;
                        if (url2 != null) {
                            AbstractC1404c.d(url2, "CctTransportBackend", "Following redirect to: %s");
                            bVar2 = new p2.b(url2, (X2.i) bVar2.f14914d, (String) bVar2.f14912b);
                        } else {
                            bVar2 = null;
                        }
                        if (bVar2 == null) {
                            break;
                        } else {
                            i16--;
                        }
                    } while (i16 >= 1);
                    int i17 = j10.f4035a;
                    if (i17 == 200) {
                        aVar2 = new Z2.a(1, j10.f4036b);
                    } else {
                        if (i17 >= 500 || i17 == 404) {
                            aVar = new Z2.a(2, -1L);
                        } else if (i17 == 400) {
                            try {
                                aVar = new Z2.a(4, -1L);
                            } catch (IOException e9) {
                                e = e9;
                                AbstractC1404c.h(e, "CctTransportBackend", "Could not make request to the backend");
                                i10 = 2;
                                aVar2 = new Z2.a(2, -1L);
                                i11 = aVar2.f8108a;
                                if (i11 != i10) {
                                }
                            }
                        } else {
                            aVar = new Z2.a(3, -1L);
                        }
                        aVar2 = aVar;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
            }
            i10 = 2;
            i11 = aVar2.f8108a;
            if (i11 != i10) {
                hVar.f(new a5.b(this, iterable, iVar, j9));
                this.f11562d.a(iVar, i9 + 1, true);
                return;
            }
            iVar2 = this;
            iVar3 = iVar;
            j11 = j9;
            hVar.f(new D0.b(9, iVar2, iterable));
            if (i11 == 1) {
                j11 = Math.max(j11, aVar2.f8109b);
                if (bArr != null) {
                    i12 = 0;
                    hVar.f(new g(iVar2, i12));
                } else {
                    i12 = 0;
                }
            } else {
                i12 = 0;
                if (i11 == 4) {
                    HashMap hashMap2 = new HashMap();
                    Iterator it5 = iterable.iterator();
                    while (it5.hasNext()) {
                        String str8 = ((f3.b) it5.next()).f11951c.f7858a;
                        if (hashMap2.containsKey(str8)) {
                            hashMap2.put(str8, Integer.valueOf(((Integer) hashMap2.get(str8)).intValue() + 1));
                        } else {
                            hashMap2.put(str8, 1);
                        }
                    }
                    i13 = 1;
                    hVar.f(new D0.b(10, iVar2, hashMap2));
                    i15 = i12;
                    i14 = i13;
                }
            }
            i13 = 1;
            i15 = i12;
            i14 = i13;
        }
    }
}
