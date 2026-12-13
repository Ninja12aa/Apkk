package l5;

import b5.C0445b;
import g5.AbstractC0763f;
import g5.C0764g;
import o5.m;

/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final int f14172a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0763f f14173b;

    /* renamed from: c, reason: collision with root package name */
    public final C0445b f14174c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14175d;

    public d(int i9, AbstractC0763f abstractC0763f, C0445b c0445b, String str) {
        this.f14172a = i9;
        this.f14173b = abstractC0763f;
        this.f14174c = c0445b;
        this.f14175d = str;
    }

    @Override // l5.e
    public final void a() {
        this.f14173b.d(this);
    }

    @Override // l5.e
    public final String toString() {
        C0445b c0445b = this.f14174c;
        m mVar = c0445b.f9425a;
        int i9 = this.f14172a;
        if (i9 == 5) {
            StringBuilder sb = new StringBuilder();
            C0764g c0764g = (C0764g) c0445b.f9426b.f820c;
            if (i9 != 5) {
                c0764g = c0764g.A();
            }
            sb.append(c0764g);
            sb.append(": ");
            sb.append(h.e.r(i9));
            sb.append(": ");
            sb.append(mVar.f14685a.s(true));
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        C0764g c0764g2 = (C0764g) c0445b.f9426b.f820c;
        if (i9 != 5) {
            c0764g2 = c0764g2.A();
        }
        sb2.append(c0764g2);
        sb2.append(": ");
        sb2.append(h.e.r(i9));
        sb2.append(": { ");
        sb2.append(c0445b.f9426b.y());
        sb2.append(": ");
        sb2.append(mVar.f14685a.s(true));
        sb2.append(" }");
        return sb2.toString();
    }
}
