package Z2;

import R2.C;
import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final C f8119a;

    /* renamed from: b, reason: collision with root package name */
    public final d f8120b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8121c;

    public f(Context context, d dVar) {
        C c3 = new C(context);
        this.f8121c = new HashMap();
        this.f8119a = c3;
        this.f8120b = dVar;
    }

    public final synchronized g a(String str) {
        if (this.f8121c.containsKey(str)) {
            return (g) this.f8121c.get(str);
        }
        CctBackendFactory i9 = this.f8119a.i(str);
        if (i9 == null) {
            return null;
        }
        d dVar = this.f8120b;
        g create = i9.create(new b(dVar.f8114a, dVar.f8115b, dVar.f8116c, str));
        this.f8121c.put(str, create);
        return create;
    }
}
