package l5;

import g5.AbstractC0763f;
import g5.C0764g;

/* renamed from: l5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0979b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final C0764g f14164a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0763f f14165b;

    /* renamed from: c, reason: collision with root package name */
    public final b5.c f14166c;

    public C0979b(AbstractC0763f abstractC0763f, b5.c cVar, C0764g c0764g) {
        this.f14165b = abstractC0763f;
        this.f14164a = c0764g;
        this.f14166c = cVar;
    }

    @Override // l5.e
    public final void a() {
        this.f14165b.c(this.f14166c);
    }

    @Override // l5.e
    public final String toString() {
        return this.f14164a + ":CANCEL";
    }
}
