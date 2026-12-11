package F;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class l implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    public final Enumeration f1446a;

    public l(m mVar) {
        this.f1446a = Collections.enumeration(mVar.f1451a);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f1446a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        return new HashMap((Map) this.f1446a.nextElement());
    }
}
