package f;

import x7.C1502k;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11893a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f11894b;

    public /* synthetic */ p(v vVar, int i9) {
        this.f11893a = i9;
        this.f11894b = vVar;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f11893a) {
            case 0:
                this.f11894b.c();
                break;
            case 1:
                this.f11894b.b();
                break;
            default:
                this.f11894b.c();
                break;
        }
        return C1502k.f17666a;
    }
}
