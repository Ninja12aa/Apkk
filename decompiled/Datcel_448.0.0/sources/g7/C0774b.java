package g7;

import C0.C0010c;
import Z6.h;
import Z6.i;
import Z6.j;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.f;
import com.google.firebase.storage.s;
import com.google.firebase.storage.t;
import e3.g;
import g5.C0758a;
import g5.C0771n;
import g5.J;
import g7.C0774b;
import j7.C0879a;
import j7.C0880b;
import j7.m;
import j7.n;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import r2.AbstractC1192f;

/* renamed from: g7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774b implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12288a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12289b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12290c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12291d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12292e;

    public C0774b(C0010c c0010c, g gVar) {
        this.f12289b = c0010c;
        this.f12290c = gVar;
    }

    @Override // Z6.i
    public final void a() {
        Object obj = this.f12289b;
        switch (this.f12288a) {
            case 0:
                g gVar = (g) this.f12290c;
                HashMap hashMap = d.f12297e;
                ((j) gVar.f11555b).a(null);
                C0773a c0773a = (C0773a) this.f12291d;
                C0010c c0010c = (C0010c) obj;
                C0771n c0771n = (C0771n) c0010c.f819b;
                if (c0773a != null) {
                    c0010c.q(new J(c0771n, c0773a, c0010c.k()));
                    this.f12291d = null;
                }
                C0773a c0773a2 = (C0773a) this.f12292e;
                if (c0773a2 != null) {
                    c0010c.q(new C0758a(c0771n, c0773a2, c0010c.k()));
                    this.f12292e = null;
                    break;
                }
                break;
            default:
                t tVar = (t) this.f12291d;
                if (!tVar.isCanceled()) {
                    tVar.p(new int[]{256, 32}, true);
                }
                C0880b c0880b = (C0880b) obj;
                if (!c0880b.f13433k.booleanValue()) {
                    c0880b.b();
                }
                HashMap hashMap2 = C0879a.f13419c;
                String str = (String) this.f12292e;
                j jVar = (j) hashMap2.get(str);
                if (jVar != null) {
                    jVar.a(null);
                    hashMap2.remove(str);
                }
                HashMap hashMap3 = C0879a.f13420d;
                if (hashMap3.get(str) != null) {
                    hashMap3.remove(str);
                    break;
                }
                break;
        }
    }

    @Override // Z6.i
    public final void b(Object obj, final h hVar) {
        switch (this.f12288a) {
            case 0:
                Object obj2 = ((Map) obj).get("eventType");
                Objects.requireNonNull(obj2);
                String str = (String) obj2;
                boolean equals = MimeTypesReaderMetKeys.MATCH_VALUE_ATTR.equals(str);
                C0010c c0010c = (C0010c) this.f12289b;
                C0771n c0771n = (C0771n) c0010c.f819b;
                if (!equals) {
                    C0773a c0773a = new C0773a(hVar, str);
                    this.f12292e = c0773a;
                    c0010c.a(new C0758a(c0771n, c0773a, c0010c.k()));
                    break;
                } else {
                    C0773a c0773a2 = new C0773a(hVar, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                    this.f12291d = c0773a2;
                    c0010c.a(new J(c0771n, c0773a2, c0010c.k()));
                    break;
                }
            default:
                m mVar = new m(this, hVar);
                t tVar = (t) this.f12291d;
                tVar.getClass();
                tVar.f11067f.d(null, null, mVar);
                tVar.f11068g.d(null, null, new n(this, hVar));
                tVar.f11063b.d(null, null, new OnSuccessListener() { // from class: j7.o
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj3) {
                        s sVar = (s) obj3;
                        C0774b c0774b = C0774b.this;
                        C0880b c0880b = (C0880b) c0774b.f12289b;
                        if (c0880b.f13433k.booleanValue()) {
                            return;
                        }
                        HashMap c3 = c0774b.c(sVar, null);
                        c3.put("taskState", 2);
                        hVar.b(c3);
                        c0880b.b();
                    }
                });
                tVar.f11066e.d(null, null, new OnCanceledListener() { // from class: j7.p
                    @Override // com.google.android.gms.tasks.OnCanceledListener
                    public final void onCanceled() {
                        C0774b c0774b = C0774b.this;
                        Z6.h hVar2 = hVar;
                        if (((C0880b) c0774b.f12289b).f13433k.booleanValue()) {
                            return;
                        }
                        HashMap c3 = c0774b.c(null, null);
                        c3.put("taskState", 4);
                        HashMap hashMap = new HashMap();
                        hashMap.put("code", "canceled");
                        hashMap.put("message", "User cancelled the operation.");
                        c3.put("error", hashMap);
                        hVar2.b(c3);
                        C0880b c0880b = (C0880b) c0774b.f12289b;
                        synchronized (c0880b.f13431i) {
                            c0880b.f13431i.notifyAll();
                        }
                        ((C0880b) c0774b.f12289b).b();
                    }
                });
                tVar.f11064c.d(null, null, new OnFailureListener() { // from class: j7.q
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        C0774b c0774b = C0774b.this;
                        C0880b c0880b = (C0880b) c0774b.f12289b;
                        if (c0880b.f13433k.booleanValue()) {
                            return;
                        }
                        HashMap c3 = c0774b.c(null, exc);
                        c3.put("taskState", 4);
                        hVar.b(c3);
                        c0880b.b();
                    }
                });
                break;
        }
    }

    public HashMap c(Object obj, Exception exc) {
        HashMap hashMap = new HashMap();
        Q4.i iVar = ((f) this.f12290c).f11009a;
        iVar.b();
        hashMap.put("appName", iVar.f5449b);
        if (obj != null) {
            hashMap.put("snapshot", C0880b.d(obj));
        }
        if (exc != null) {
            HashMap hashMap2 = C0879a.f13419c;
            HashMap hashMap3 = new HashMap();
            j7.f m = AbstractC1192f.m(exc);
            hashMap3.put("code", m.f13437a);
            hashMap3.put("message", m.getMessage());
            hashMap.put("error", hashMap3);
        }
        return hashMap;
    }

    public C0774b(C0880b c0880b, f fVar, t tVar, String str) {
        this.f12289b = c0880b;
        this.f12290c = fVar;
        this.f12291d = tVar;
        this.f12292e = str;
    }
}
