package e1;

import a1.E;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import i1.C0805a;

/* renamed from: e1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0673a implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11510a;

    /* renamed from: b, reason: collision with root package name */
    public final q f11511b;

    public C0673a(int i9, byte b9) {
        this.f11510a = i9;
        switch (i9) {
            case 1:
                this.f11511b = new E(35152, 2, "image/png");
                break;
            default:
                this.f11511b = new E(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        switch (this.f11510a) {
            case 0:
                ((E) this.f11511b).a(j9, j10);
                break;
            case 1:
                ((E) this.f11511b).a(j9, j10);
                break;
            default:
                this.f11511b.a(j9, j10);
                break;
        }
    }

    @Override // a1.q
    public final int d(r rVar, u uVar) {
        switch (this.f11510a) {
            case 0:
                return ((E) this.f11511b).d(rVar, uVar);
            case 1:
                return ((E) this.f11511b).d(rVar, uVar);
            default:
                return this.f11511b.d(rVar, uVar);
        }
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        switch (this.f11510a) {
            case 0:
                return ((E) this.f11511b).i(rVar);
            case 1:
                return ((E) this.f11511b).i(rVar);
            default:
                return this.f11511b.i(rVar);
        }
    }

    @Override // a1.q
    public final void l(s sVar) {
        switch (this.f11510a) {
            case 0:
                ((E) this.f11511b).l(sVar);
                break;
            case 1:
                ((E) this.f11511b).l(sVar);
                break;
            default:
                this.f11511b.l(sVar);
                break;
        }
    }

    @Override // a1.q
    public final void release() {
        switch (this.f11510a) {
            case 0:
            case 1:
                break;
            default:
                this.f11511b.release();
                break;
        }
    }

    public C0673a(int i9) {
        this.f11510a = 2;
        if ((i9 & 1) != 0) {
            this.f11511b = new E(65496, 2, "image/jpeg");
        } else {
            this.f11511b = new C0805a();
        }
    }

    private final void b() {
    }

    private final void c() {
    }
}
