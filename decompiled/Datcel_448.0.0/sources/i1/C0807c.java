package i1;

import F0.l;
import a1.B;
import a1.C;
import a1.D;
import a1.x;

/* renamed from: i1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807c extends x {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f12452b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f12453c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0807c(l lVar, C c3, C c9) {
        super(c3);
        this.f12453c = lVar;
        this.f12452b = c9;
    }

    @Override // a1.x, a1.C
    public final B h(long j9) {
        B h9 = this.f12452b.h(j9);
        D d4 = h9.f8255a;
        long j10 = d4.f8258a;
        long j11 = this.f12453c.f2179b;
        D d7 = new D(j10, d4.f8259b + j11);
        D d9 = h9.f8256b;
        return new B(d7, new D(d9.f8258a, d9.f8259b + j11));
    }
}
