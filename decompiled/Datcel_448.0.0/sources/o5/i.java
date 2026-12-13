package o5;

import j5.AbstractC0876n;
import java.util.Map;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class i extends o {

    /* renamed from: c, reason: collision with root package name */
    public final Map f14681c;

    public i(Map map, s sVar) {
        super(sVar);
        this.f14681c = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f14681c.equals(iVar.f14681c) && this.f14689a.equals(iVar.f14689a);
    }

    @Override // o5.s
    public final Object getValue() {
        return this.f14681c;
    }

    public final int hashCode() {
        return this.f14689a.hashCode() + this.f14681c.hashCode();
    }

    @Override // o5.o
    public final /* bridge */ /* synthetic */ int i(o oVar) {
        return 0;
    }

    @Override // o5.s
    public final s j(s sVar) {
        AbstractC0876n.c(AbstractC1198l.l(sVar));
        return new i(this.f14681c, sVar);
    }

    @Override // o5.o
    public final int k() {
        return 1;
    }

    @Override // o5.s
    public final String n(int i9) {
        return v(i9) + "deferredValue:" + this.f14681c;
    }
}
