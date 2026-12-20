package androidx.recyclerview.widget;

/* loaded from: classes.dex */
public class e implements p {

    /* renamed from: a, reason: collision with root package name */
    final p f4291a;

    /* renamed from: b, reason: collision with root package name */
    int f4292b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f4293c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f4294d = -1;

    /* renamed from: e, reason: collision with root package name */
    Object f4295e = null;

    public e(p pVar) {
        this.f4291a = pVar;
    }

    @Override // androidx.recyclerview.widget.p
    public void a(int i10, int i11) {
        e();
        this.f4291a.a(i10, i11);
    }

    @Override // androidx.recyclerview.widget.p
    public void b(int i10, int i11) {
        int i12;
        if (this.f4292b == 1 && i10 >= (i12 = this.f4293c)) {
            int i13 = this.f4294d;
            if (i10 <= i12 + i13) {
                this.f4294d = i13 + i11;
                this.f4293c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f4293c = i10;
        this.f4294d = i11;
        this.f4292b = 1;
    }

    @Override // androidx.recyclerview.widget.p
    public void c(int i10, int i11) {
        int i12;
        if (this.f4292b == 2 && (i12 = this.f4293c) >= i10 && i12 <= i10 + i11) {
            this.f4294d += i11;
            this.f4293c = i10;
        } else {
            e();
            this.f4293c = i10;
            this.f4294d = i11;
            this.f4292b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.p
    public void d(int i10, int i11, Object obj) {
        int i12;
        if (this.f4292b == 3) {
            int i13 = this.f4293c;
            int i14 = this.f4294d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f4295e == obj) {
                this.f4293c = Math.min(i10, i13);
                this.f4294d = Math.max(i14 + i13, i12) - this.f4293c;
                return;
            }
        }
        e();
        this.f4293c = i10;
        this.f4294d = i11;
        this.f4295e = obj;
        this.f4292b = 3;
    }

    public void e() {
        int i10 = this.f4292b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f4291a.b(this.f4293c, this.f4294d);
        } else if (i10 == 2) {
            this.f4291a.c(this.f4293c, this.f4294d);
        } else if (i10 == 3) {
            this.f4291a.d(this.f4293c, this.f4294d, this.f4295e);
        }
        this.f4295e = null;
        this.f4292b = 0;
    }
}
