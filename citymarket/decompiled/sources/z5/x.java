package z5;

import android.content.Context;
import i4.s;
import u3.g0;
import u3.s;

/* loaded from: classes.dex */
public final class x implements s.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36900a;

    public x(Context context) {
        this.f36900a = context;
    }

    @Override // u3.s.a
    public boolean a() {
        i4.s a10 = g0.f34466k.a();
        s.a aVar = a10 instanceof s.a ? (s.a) a10 : null;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    @Override // u3.s.a
    public i4.t getInstance() {
        i4.s a10 = g0.f34466k.a();
        s.a aVar = a10 instanceof s.a ? (s.a) a10 : null;
        if (aVar == null) {
            return null;
        }
        aVar.j(this.f36900a);
        return null;
    }
}
