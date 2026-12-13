package v1;

import R2.C;
import S0.d0;
import a1.AbstractC0350b;
import a1.w;
import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.C1521p;

/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: n, reason: collision with root package name */
    public w f17054n;

    /* renamed from: o, reason: collision with root package name */
    public d0 f17055o;

    @Override // v1.h
    public final long b(C1521p c1521p) {
        byte[] bArr = c1521p.f17717a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i9 = (bArr[2] & ForkServer.ERROR) >> 4;
        if (i9 == 6 || i9 == 7) {
            c1521p.K(4);
            c1521p.E();
        }
        int w9 = AbstractC0350b.w(i9, c1521p);
        c1521p.J(0);
        return w9;
    }

    @Override // v1.h
    public final boolean c(C1521p c1521p, long j9, l5.g gVar) {
        byte[] bArr = c1521p.f17717a;
        w wVar = this.f17054n;
        if (wVar == null) {
            w wVar2 = new w(bArr, 17);
            this.f17054n = wVar2;
            C1371n a2 = wVar2.c(Arrays.copyOfRange(bArr, 9, c1521p.f17719c), null).a();
            a2.l = AbstractC1341D.n("audio/ogg");
            gVar.f14178b = new C1372o(a2);
            return true;
        }
        byte b9 = bArr[0];
        if ((b9 & Byte.MAX_VALUE) != 3) {
            if (b9 != -1) {
                return true;
            }
            d0 d0Var = this.f17055o;
            if (d0Var != null) {
                d0Var.f6036a = j9;
                gVar.f14179c = d0Var;
            }
            ((C1372o) gVar.f14178b).getClass();
            return false;
        }
        C x8 = AbstractC0350b.x(c1521p);
        w wVar3 = new w(wVar.f8388a, wVar.f8389b, wVar.f8390c, wVar.f8391d, wVar.f8392e, wVar.f8394g, wVar.f8395h, wVar.f8397j, x8, wVar.l);
        this.f17054n = wVar3;
        d0 d0Var2 = new d0();
        d0Var2.f6038c = wVar3;
        d0Var2.f6039d = x8;
        d0Var2.f6036a = -1L;
        d0Var2.f6037b = -1L;
        this.f17055o = d0Var2;
        return true;
    }

    @Override // v1.h
    public final void d(boolean z8) {
        super.d(z8);
        if (z8) {
            this.f17054n = null;
            this.f17055o = null;
        }
    }
}
