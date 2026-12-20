package j4;

import i4.m;
import i4.v;
import i4.w;
import j4.a;
import java.util.ArrayList;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class c extends j4.a {

    /* renamed from: g, reason: collision with root package name */
    private m f29529g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f29530h;

    /* renamed from: i, reason: collision with root package name */
    public w.a f29531i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f29532j;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f29533a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f29534b;

        /* renamed from: c, reason: collision with root package name */
        private w.a f29535c;

        /* renamed from: d, reason: collision with root package name */
        private v f29536d;

        public c a() {
            c cVar = new c();
            cVar.f29530h = this.f29533a;
            cVar.f29532j = this.f29534b;
            cVar.f29531i = this.f29535c;
            cVar.c(this.f29536d);
            return cVar;
        }

        public final a b(v vVar) {
            this.f29536d = vVar;
            return this;
        }

        public a c(w.a aVar) {
            this.f29535c = aVar;
            return this;
        }
    }

    public c() {
        this(null);
    }

    @Override // j4.a
    public List b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f29529g);
        return arrayList;
    }

    @Override // j4.a
    public void d(List list) {
        if (list.size() != 1) {
            throw new IllegalArgumentException("Point list must have exactly one location");
        }
        this.f29529g = (m) list.get(0);
    }

    public void e(m mVar) {
        this.f29529g = mVar;
    }

    public c(String str) {
        super(a.EnumC0238a.Point, str);
        this.f29529g = g0.f34466k.f(0.0d, 0.0d);
    }
}
