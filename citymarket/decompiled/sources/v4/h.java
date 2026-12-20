package v4;

import e3.b0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f34620a;

    /* renamed from: b, reason: collision with root package name */
    private final b2.g f34621b;

    private static class a implements s3.c {

        /* renamed from: a, reason: collision with root package name */
        private List f34622a;

        /* renamed from: b, reason: collision with root package name */
        private final int f34623b;

        /* renamed from: c, reason: collision with root package name */
        private final String f34624c;

        public a(String str) {
            this.f34622a = new ArrayList();
            this.f34623b = 2;
            this.f34624c = str;
        }

        @Override // s3.c
        public String a() {
            return this.f34624c;
        }

        @Override // s3.c
        public int b() {
            return this.f34623b;
        }

        @Override // s3.c
        public boolean c() {
            return this.f34623b == 0;
        }

        @Override // s3.c
        public boolean d() {
            return false;
        }

        @Override // s3.c
        public Date e() {
            return null;
        }

        @Override // s3.c
        public List getData() {
            return this.f34622a;
        }

        public a(List list) {
            this.f34622a = list;
            this.f34623b = 0;
            this.f34624c = "";
        }
    }

    public h(b0 b0Var) {
        this.f34620a = b0Var;
        this.f34621b = d.g(b0Var.getName());
    }

    private s3.c a(r3.k kVar) {
        Object a10 = kVar.a("Gx_Output");
        ArrayList arrayList = new ArrayList();
        if (a10 instanceof r3.b) {
            arrayList.add((r3.b) a10);
        } else if (a10 instanceof List) {
            for (Object obj : (List) a10) {
                if (obj instanceof r3.b) {
                    arrayList.add((r3.b) obj);
                }
            }
        }
        return new a(arrayList);
    }

    public s3.c b(s3.a aVar, int i10, int i11, int i12) {
        if (this.f34621b == null) {
            return new a(k.d(this.f34620a.getName()));
        }
        r3.k kVar = new r3.k();
        for (Map.Entry entry : aVar.j(i10, i11, i12).entrySet()) {
            kVar.b((String) entry.getKey(), k.h(entry.getValue()));
        }
        k.a();
        try {
            this.f34621b.a(kVar);
            k.c();
            return a(kVar);
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }
}
