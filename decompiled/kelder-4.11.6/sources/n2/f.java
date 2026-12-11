package n2;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final U.g f11320a;

    /* renamed from: b, reason: collision with root package name */
    public final d f11321b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f11322c;

    public f(Context context, d dVar) {
        U.g gVar = new U.g(context, 29);
        this.f11322c = new HashMap();
        this.f11320a = gVar;
        this.f11321b = dVar;
    }

    public final synchronized h a(String str) {
        if (this.f11322c.containsKey(str)) {
            return (h) this.f11322c.get(str);
        }
        CctBackendFactory h6 = this.f11320a.h(str);
        if (h6 == null) {
            return null;
        }
        d dVar = this.f11321b;
        h create = h6.create(new C1643b(dVar.f11315a, dVar.f11316b, dVar.f11317c, str));
        this.f11322c.put(str, create);
        return create;
    }
}
