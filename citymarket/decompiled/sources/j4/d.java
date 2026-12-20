package j4;

import i4.v;
import j4.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class d extends j4.a {

    /* renamed from: g, reason: collision with root package name */
    private List f29537g;

    /* renamed from: h, reason: collision with root package name */
    public List f29538h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f29539i;

    /* renamed from: j, reason: collision with root package name */
    public Float f29540j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f29541k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f29542l;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f29543a;

        /* renamed from: b, reason: collision with root package name */
        private Float f29544b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f29545c;

        /* renamed from: d, reason: collision with root package name */
        private int[] f29546d;

        /* renamed from: e, reason: collision with root package name */
        private v f29547e;

        public d a() {
            d dVar = new d();
            dVar.f29539i = this.f29543a;
            dVar.f29540j = this.f29544b;
            dVar.f29541k = this.f29545c;
            dVar.f29542l = this.f29546d;
            dVar.c(this.f29547e);
            return dVar;
        }

        public a b(int[] iArr) {
            this.f29546d = iArr;
            return this;
        }

        public final a c(v vVar) {
            this.f29547e = vVar;
            return this;
        }

        public a d(Integer num) {
            this.f29545c = num;
            return this;
        }

        public a e(Float f10) {
            this.f29544b = f10;
            return this;
        }

        public a f(Integer num) {
            this.f29543a = num;
            return this;
        }
    }

    public d() {
        super(a.EnumC0238a.Polygon);
        this.f29537g = new ArrayList();
        this.f29538h = new ArrayList();
    }

    @Override // j4.a
    public List b() {
        return this.f29537g;
    }

    @Override // j4.a
    public void d(List list) {
        this.f29537g = list;
    }
}
