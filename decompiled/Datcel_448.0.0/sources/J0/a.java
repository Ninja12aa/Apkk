package J0;

import L0.w;
import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f3270a;

    public a(c cVar) {
        this.f3270a = cVar;
    }

    @Override // J0.t
    public final void a() {
        this.f3270a.f3289e.remove(this);
    }

    @Override // J0.t
    public final boolean d(Uri uri, w wVar, boolean z8) {
        HashMap hashMap;
        b bVar;
        c cVar = this.f3270a;
        if (cVar.f3296y == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            o oVar = cVar.f3294w;
            String str = AbstractC1527v.f17731a;
            List list = oVar.f3384e;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int size = list.size();
                hashMap = cVar.f3288d;
                if (i9 >= size) {
                    break;
                }
                b bVar2 = (b) hashMap.get(((n) list.get(i9)).f3376a);
                if (bVar2 != null && elapsedRealtime < bVar2.f3278u) {
                    i10++;
                }
                i9++;
            }
            W0.h hVar = new W0.h(1, 0, cVar.f3294w.f3384e.size(), i10);
            cVar.f3287c.getClass();
            I1.f j9 = C1563d.j(hVar, wVar);
            if (j9 != null && j9.f3234a == 2 && (bVar = (b) hashMap.get(uri)) != null) {
                b.a(bVar, j9.f3235b);
            }
        }
        return false;
    }
}
