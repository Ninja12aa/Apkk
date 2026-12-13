package w0;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import x4.i0;
import y0.AbstractC1506a;

/* renamed from: w0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1405d {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f17233a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f17234b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f17235c = new ByteBuffer[0];

    /* renamed from: d, reason: collision with root package name */
    public boolean f17236d;

    public C1405d(i0 i0Var) {
        this.f17233a = i0Var;
        C1406e c1406e = C1406e.f17237e;
        this.f17236d = false;
    }

    public final C1406e a(C1406e c1406e) {
        if (c1406e.equals(C1406e.f17237e)) {
            throw new C1407f(c1406e);
        }
        int i9 = 0;
        while (true) {
            i0 i0Var = this.f17233a;
            if (i9 >= i0Var.f17554d) {
                return c1406e;
            }
            InterfaceC1408g interfaceC1408g = (InterfaceC1408g) i0Var.get(i9);
            C1406e d4 = interfaceC1408g.d(c1406e);
            if (interfaceC1408g.isActive()) {
                AbstractC1506a.i(!d4.equals(C1406e.f17237e));
                c1406e = d4;
            }
            i9++;
        }
    }

    public final void b() {
        ArrayList arrayList = this.f17234b;
        arrayList.clear();
        this.f17236d = false;
        int i9 = 0;
        while (true) {
            i0 i0Var = this.f17233a;
            if (i9 >= i0Var.f17554d) {
                break;
            }
            InterfaceC1408g interfaceC1408g = (InterfaceC1408g) i0Var.get(i9);
            interfaceC1408g.flush();
            if (interfaceC1408g.isActive()) {
                arrayList.add(interfaceC1408g);
            }
            i9++;
        }
        this.f17235c = new ByteBuffer[arrayList.size()];
        for (int i10 = 0; i10 <= c(); i10++) {
            this.f17235c[i10] = ((InterfaceC1408g) arrayList.get(i10)).c();
        }
    }

    public final int c() {
        return this.f17235c.length - 1;
    }

    public final boolean d() {
        return this.f17236d && ((InterfaceC1408g) this.f17234b.get(c())).b() && !this.f17235c[c()].hasRemaining();
    }

    public final boolean e() {
        return !this.f17234b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1405d) {
            C1405d c1405d = (C1405d) obj;
            i0 i0Var = this.f17233a;
            if (i0Var.f17554d == c1405d.f17233a.f17554d) {
                for (int i9 = 0; i9 < i0Var.f17554d; i9++) {
                    if (i0Var.get(i9) == c1405d.f17233a.get(i9)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(ByteBuffer byteBuffer) {
        boolean z8;
        for (boolean z9 = true; z9; z9 = z8) {
            z8 = false;
            int i9 = 0;
            while (i9 <= c()) {
                if (!this.f17235c[i9].hasRemaining()) {
                    ArrayList arrayList = this.f17234b;
                    InterfaceC1408g interfaceC1408g = (InterfaceC1408g) arrayList.get(i9);
                    if (!interfaceC1408g.b()) {
                        ByteBuffer byteBuffer2 = i9 > 0 ? this.f17235c[i9 - 1] : byteBuffer.hasRemaining() ? byteBuffer : InterfaceC1408g.f17242a;
                        long remaining = byteBuffer2.remaining();
                        interfaceC1408g.f(byteBuffer2);
                        this.f17235c[i9] = interfaceC1408g.c();
                        z8 |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.f17235c[i9].hasRemaining();
                    } else if (!this.f17235c[i9].hasRemaining() && i9 < c()) {
                        ((InterfaceC1408g) arrayList.get(i9 + 1)).e();
                    }
                }
                i9++;
            }
        }
    }

    public final int hashCode() {
        return this.f17233a.hashCode();
    }
}
