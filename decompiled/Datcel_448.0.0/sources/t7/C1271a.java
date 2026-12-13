package t7;

import C0.InterfaceC0028v;
import C0.L;
import a7.C0363a;
import h.e;
import java.util.ArrayList;
import java.util.Objects;
import l5.g;
import r7.h;
import r7.j;
import v0.C1372o;
import v0.a0;

/* renamed from: t7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1271a extends h {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16324d;

    public C1271a(InterfaceC0028v interfaceC0028v, C0363a c0363a, boolean z8) {
        super(interfaceC0028v, c0363a);
        this.f16324d = z8;
    }

    @Override // r7.h
    public final void d() {
        L l = (L) this.f15781b;
        l.Y();
        a0 a0Var = l.f670c0;
        int i9 = a0Var.f16866a;
        int i10 = 1;
        int i11 = a0Var.f16867b;
        if (i9 != 0 && i11 != 0 && !this.f16324d) {
            l.Y();
            C1372o c1372o = l.f655O;
            Objects.requireNonNull(c1372o);
            try {
                i10 = e.b(c1372o.f16982z);
            } catch (IllegalArgumentException unused) {
            }
        }
        long x8 = l.x();
        C0363a c0363a = this.f15782c;
        j jVar = new j(x8, i9, i11, e.c(i10));
        g gVar = (g) c0363a.f8461b;
        ((ArrayList) gVar.f14179c).add(jVar);
        gVar.q();
    }
}
