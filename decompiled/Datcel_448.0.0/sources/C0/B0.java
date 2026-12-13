package C0;

import android.content.Context;
import android.os.Looper;
import g5.C0759b;
import g5.C0764g;
import j5.AbstractC0876n;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import l5.C0978a;
import y0.AbstractC1506a;
import y0.C1523r;
import z5.C1563d;

/* loaded from: classes.dex */
public final class B0 implements i5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f619a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f620b;

    public B0(int i9) {
        this.f619a = i9;
        switch (i9) {
            case 4:
                break;
            default:
                this.f620b = false;
                break;
        }
    }

    @Override // i5.b
    public void a(C0764g c0764g, C0759b c0759b) {
        r();
    }

    @Override // i5.b
    public void b(C0764g c0764g, C0759b c0759b) {
        r();
    }

    @Override // i5.b
    public void c(l5.i iVar, o5.s sVar) {
        r();
    }

    @Override // i5.b
    public void d(l5.i iVar) {
        r();
    }

    @Override // i5.b
    public Object e(Callable callable) {
        AbstractC0876n.b("runInTransaction called when an existing transaction is already in progress.", !this.f620b);
        this.f620b = true;
        try {
            return callable.call();
        } finally {
        }
    }

    @Override // i5.b
    public void f(l5.i iVar, HashSet hashSet) {
        r();
    }

    @Override // i5.b
    public void g() {
        r();
    }

    @Override // i5.b
    public void h(long j9) {
        r();
    }

    @Override // i5.b
    public C0978a i(l5.i iVar) {
        return new C0978a(new o5.m(o5.k.f14683e, iVar.f14190b.f14187g), false, false);
    }

    @Override // i5.b
    public void j(l5.i iVar) {
        r();
    }

    @Override // i5.b
    public List k() {
        return Collections.EMPTY_LIST;
    }

    @Override // i5.b
    public void l(l5.i iVar) {
        r();
    }

    @Override // i5.b
    public void m(C0764g c0764g, o5.s sVar, long j9) {
        r();
    }

    @Override // i5.b
    public void n(l5.i iVar, HashSet hashSet, HashSet hashSet2) {
        r();
    }

    @Override // i5.b
    public void o(long j9, C0759b c0759b, C0764g c0764g) {
        r();
    }

    @Override // i5.b
    public void p(C0764g c0764g, o5.s sVar) {
        r();
    }

    public void q(boolean z8) {
        switch (this.f619a) {
            case 0:
                if (this.f620b != z8) {
                    this.f620b = z8;
                    break;
                }
                break;
            default:
                if (this.f620b != z8) {
                    this.f620b = z8;
                    break;
                }
                break;
        }
    }

    public void r() {
        AbstractC0876n.b("Transaction expected to already be in progress.", this.f620b);
    }

    public B0(Context context, Looper looper, C1523r c1523r, int i9) {
        this.f619a = i9;
        switch (i9) {
            case 1:
                new C1563d(context.getApplicationContext(), 2);
                c1523r.a(looper, null);
                break;
            default:
                new i4.e(context.getApplicationContext(), 2);
                c1523r.a(looper, null);
                break;
        }
    }

    public B0(boolean z8) {
        this.f619a = 2;
        this.f620b = z8;
    }

    public B0(z0.o oVar, z0.q qVar) {
        this.f619a = 5;
        int i9 = qVar.f17966a;
        AbstractC1506a.c(i9 == 6 || i9 == 3);
        ByteBuffer byteBuffer = qVar.f17967b;
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        a1.K k2 = new a1.K(bArr, min);
        oVar.getClass();
        if (k2.h()) {
            this.f620b = false;
            return;
        }
        int i10 = k2.i(2);
        if (!k2.h()) {
            this.f620b = true;
            return;
        }
        if (i10 != 3 && i10 != 0) {
            k2.h();
        }
        k2.s();
        throw new z0.p();
    }
}
