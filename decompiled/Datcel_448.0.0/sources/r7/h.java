package r7;

import C0.InterfaceC0028v;
import C0.L;
import a7.C0363a;
import java.util.ArrayList;
import v0.AbstractC1343F;
import v0.InterfaceC1346I;
import v0.V;
import v0.W;
import x4.C1448I;

/* loaded from: classes.dex */
public abstract class h implements InterfaceC1346I {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15780a = false;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0028v f15781b;

    /* renamed from: c, reason: collision with root package name */
    public final C0363a f15782c;

    public h(InterfaceC0028v interfaceC0028v, C0363a c0363a) {
        this.f15781b = interfaceC0028v;
        this.f15782c = c0363a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        continue;
     */
    @Override // v0.InterfaceC1346I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(W w9) {
        String str;
        C1448I listIterator = w9.f16855a.listIterator(0);
        int i9 = 0;
        loop0: while (true) {
            if (!listIterator.hasNext()) {
                str = null;
                break;
            }
            V v9 = (V) listIterator.next();
            if (v9.f16850b.f16806c == 1) {
                boolean[] zArr = v9.f16853e;
                int length = zArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (zArr[i10]) {
                        for (int i11 = 0; i11 < v9.f16849a; i11++) {
                            if (zArr[i11]) {
                                str = i9 + "_" + i11;
                                break loop0;
                            }
                        }
                    } else {
                        i10++;
                    }
                }
            }
            i9++;
        }
        C0363a c0363a = this.f15782c;
        C1217d c1217d = new C1217d(str);
        l5.g gVar = (l5.g) c0363a.f8461b;
        ((ArrayList) gVar.f14179c).add(c1217d);
        gVar.q();
    }

    @Override // v0.InterfaceC1346I
    public final void G(boolean z8) {
        C0363a c0363a = this.f15782c;
        k kVar = new k(z8);
        l5.g gVar = (l5.g) c0363a.f8461b;
        ((ArrayList) gVar.f14179c).add(kVar);
        gVar.q();
    }

    public abstract void d();

    @Override // v0.InterfaceC1346I
    public final void h(AbstractC1343F abstractC1343F) {
        if (abstractC1343F.f16761a == 1002) {
            Object obj = this.f15781b;
            com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) obj;
            gVar.getClass();
            gVar.h(((L) gVar).s(), -9223372036854775807L, false);
            ((L) obj).G();
            return;
        }
        l5.g gVar2 = (l5.g) this.f15782c.f8461b;
        u uVar = new u();
        uVar.f15809a = "Video player had error " + abstractC1343F;
        ((ArrayList) gVar2.f14179c).add(uVar);
        gVar2.q();
    }

    @Override // v0.InterfaceC1346I
    public final void s(int i9) {
        o oVar = o.f15799t;
        if (i9 == 1) {
            oVar = o.f15795c;
        } else if (i9 == 2) {
            oVar = o.f15796d;
        } else if (i9 == 3) {
            oVar = o.f15797e;
            if (!this.f15780a) {
                this.f15780a = true;
                d();
            }
        } else if (i9 == 4) {
            oVar = o.f15798f;
        }
        C0363a c0363a = this.f15782c;
        t tVar = new t(oVar);
        l5.g gVar = (l5.g) c0363a.f8461b;
        ((ArrayList) gVar.f14179c).add(tVar);
        gVar.q();
    }
}
