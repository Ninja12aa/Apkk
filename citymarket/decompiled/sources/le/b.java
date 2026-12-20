package le;

import je.i;

/* loaded from: classes3.dex */
public class b implements i {

    /* renamed from: a, reason: collision with root package name */
    private String f30726a;

    /* renamed from: b, reason: collision with root package name */
    private String f30727b;

    /* renamed from: c, reason: collision with root package name */
    private int f30728c;

    /* renamed from: d, reason: collision with root package name */
    private int f30729d;

    @Override // je.i
    public String a() {
        return this.f30726a;
    }

    @Override // je.i
    public int b() {
        return this.f30729d;
    }

    @Override // je.i
    public String c() {
        return this.f30727b;
    }

    public void d(int i10) {
        this.f30729d = i10;
    }

    public void e(int i10) {
        this.f30728c = i10;
    }

    @Override // je.i
    public int f() {
        return this.f30728c;
    }

    public void g(String str) {
        this.f30726a = str;
    }

    public void h(String str) {
        this.f30727b = str;
    }
}
