package A5;

import O5.o;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f128a;

    public d(a aVar) {
        Objects.requireNonNull(aVar);
        this.f128a = aVar;
    }

    public final void a(o oVar) {
        a aVar = this.f128a;
        aVar.f123a = oVar;
        Iterator it = aVar.f125c.iterator();
        while (it.hasNext()) {
            ((i) it.next()).e();
        }
        aVar.f125c.clear();
        aVar.f124b = null;
    }
}
