package p053d5;

import B.q;
import B.r;
import D.e;
import U4.g;
import X4.h;
import X4.i;
import X4.n;
import Y4.k;
import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import p069e5.c;
import p069e5.j;
import p085f5.b;
import p100g5.a;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y4.d f26461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p069e5.d f26462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f26463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f26464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f26465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f26466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f26467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f26468i;

    public d(Context context, Y4.d dVar, p069e5.d dVar2, h hVar, Executor executor, b bVar, a aVar, a aVar2, c cVar) {
        this.f26460a = context;
        this.f26461b = dVar;
        this.f26462c = dVar2;
        this.f26463d = hVar;
        this.f26464e = executor;
        this.f26465f = bVar;
        this.f26466g = aVar;
        this.f26467h = aVar2;
        this.f26468i = cVar;
    }

    public final void a(n nVar, int i10) {
        b bVar;
        h hVar;
        com.google.android.datatransport.runtime.backends.a aVar;
        g gVar;
        k kVarA = this.f26461b.a(nVar.b());
        long jMax = 0;
        String str = null;
        new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, 0L, null);
        while (true) {
            e eVar = new e(12, this, nVar);
            bVar = this.f26465f;
            boolean zBooleanValue = ((Boolean) bVar.b(eVar)).booleanValue();
            hVar = this.f26463d;
            if (!zBooleanValue) {
                break;
            }
            Iterable<j> iterable = (Iterable) bVar.b(new W7.e(7, this, nVar));
            ArrayList arrayList = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (kVarA == null) {
                p021b5.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", nVar);
                aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L, str);
            } else {
                ArrayList arrayList2 = new ArrayList();
                j jVar = (j) iterable.iterator().next();
                String strK = jVar.a().k();
                String strL = jVar.a().l();
                for (j jVar2 : iterable) {
                    i iVarA = jVar2.a();
                    String strK2 = iVarA.k();
                    String strL2 = iVarA.l();
                    if (Objects.equals(strK, strK2) && Objects.equals(strL, strL2)) {
                        arrayList2.add(iVarA);
                        arrayList.add(jVar2);
                    }
                }
                if (nVar.c() != null) {
                    c cVar = this.f26468i;
                    Objects.requireNonNull(cVar);
                    p005a5.a aVar2 = (p005a5.a) bVar.b(new q(cVar, 25));
                    X4.b.C0127b c0127b = new X4.b.C0127b();
                    c0127b.f9373f = new HashMap();
                    c0127b.f9371d = Long.valueOf(this.f26466g.a());
                    c0127b.f9372e = Long.valueOf(this.f26467h.a());
                    c0127b.f9368a = "GDT_CLIENT_METRICS";
                    c0127b.f9375h = strK;
                    U4.c cVarA = U4.c.a("proto");
                    aVar2.getClass();
                    J7.e eVar2 = X4.k.f9408a;
                    eVar2.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        eVar2.a(byteArrayOutputStream, aVar2);
                    } catch (IOException unused) {
                    }
                    c0127b.f9370c = new h(cVarA, byteArrayOutputStream.toByteArray());
                    arrayList2.add(kVarA.b(c0127b.c()));
                }
                Y4.a.b bVar2 = new Y4.a.b();
                bVar2.f9884a = arrayList2;
                bVar2.f9885b = nVar.c();
                String str2 = bVar2.f9884a == null ? " events" : "";
                if (!str2.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(str2));
                }
                str = null;
                com.google.android.datatransport.runtime.backends.a aVarA = kVarA.a(new Y4.a(bVar2.f9884a, bVar2.f9885b));
                if (strL != null && aVarA.f17084c != null) {
                    try {
                        Class<?> cls = Class.forName(strL);
                        if (g.class.isAssignableFrom(cls) && (gVar = (g) cls.getConstructor(Context.class).newInstance(this.f26460a)) != null) {
                            gVar.a();
                        }
                    } catch (Exception e10) {
                        p021b5.a.c("Uploader", "Could not update pseudonymous id via ".concat(strL), e10);
                    }
                }
                aVar = aVarA;
            }
            BackendResponse.Status status = BackendResponse.Status.TRANSIENT_ERROR;
            BackendResponse.Status status2 = aVar.f17082a;
            if (status2 == status) {
                bVar.b(new p037c5.a(this, arrayList, nVar));
                hVar.a(nVar, i10 + 1, true);
                return;
            }
            bVar.b(new e(13, this, arrayList));
            if (status2 == BackendResponse.Status.OK) {
                jMax = Math.max(0L, aVar.f17083b);
                if (!(nVar.c() != null)) {
                    break;
                }
                bVar.b(new r(this, 23));
                break;
            }
            if (status2 == BackendResponse.Status.INVALID_PAYLOAD) {
                HashMap map = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strM = ((j) it.next()).a().m();
                    if (map.containsKey(strM)) {
                        map.put(strM, Integer.valueOf(((Integer) map.get(strM)).intValue() + 1));
                    } else {
                        map.put(strM, 1);
                    }
                }
                bVar.b(new Cc.a(5, this, map));
            }
            jMax = 0;
        }
        bVar.b(new p020b4.h(jMax, this, nVar));
        if (this.f26462c.z0(nVar)) {
            hVar.a(nVar, i10, true);
        }
    }
}
