package g5;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class K extends s8.k {

    /* renamed from: t, reason: collision with root package name */
    public final E f12157t;

    /* renamed from: u, reason: collision with root package name */
    public final C0764g f12158u;

    public K(E e9, C0764g c0764g) {
        super(9);
        this.f12157t = e9;
        this.f12158u = c0764g;
    }

    @Override // s8.k
    public final s8.k j(o5.c cVar) {
        return new K(this.f12157t, this.f12158u.v(cVar));
    }

    @Override // s8.k
    public final o5.s q() {
        return this.f12157t.i(this.f12158u, new ArrayList());
    }
}
