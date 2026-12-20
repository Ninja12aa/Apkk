package j4;

import i4.v;
import j4.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e extends j4.a {

    /* renamed from: g, reason: collision with root package name */
    private List f29548g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f29549h;

    /* renamed from: i, reason: collision with root package name */
    public Float f29550i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f29551j;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f29552a;

        /* renamed from: b, reason: collision with root package name */
        private Float f29553b;

        /* renamed from: c, reason: collision with root package name */
        private int[] f29554c;

        /* renamed from: d, reason: collision with root package name */
        private v f29555d;

        public e a() {
            e eVar = new e();
            eVar.f29549h = this.f29552a;
            eVar.f29550i = this.f29553b;
            eVar.f29551j = this.f29554c;
            eVar.c(this.f29555d);
            return eVar;
        }

        public a b(int[] iArr) {
            this.f29554c = iArr;
            return this;
        }

        public final a c(v vVar) {
            this.f29555d = vVar;
            return this;
        }

        public a d(Float f10) {
            this.f29553b = f10;
            return this;
        }

        public a e(Integer num) {
            this.f29552a = num;
            return this;
        }
    }

    public e() {
        super(a.EnumC0238a.Polyline);
        this.f29548g = new ArrayList();
    }

    @Override // j4.a
    public List b() {
        return this.f29548g;
    }

    @Override // j4.a
    public void d(List list) {
        this.f29548g = list;
    }
}
