package W4;

import android.util.SparseArray;
import io.flutter.plugin.platform.t;
import io.flutter.plugin.platform.u;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f4924a;

    public a(c cVar) {
        this.f4924a = cVar;
    }

    @Override // W4.b
    public final void b() {
        c cVar = this.f4924a;
        Iterator it = cVar.f4947v.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
        u uVar = cVar.f4944s;
        SparseArray sparseArray = uVar.f7974e0;
        while (sparseArray.size() > 0) {
            uVar.f7984p0.G(sparseArray.keyAt(0));
        }
        t tVar = cVar.f4945t;
        SparseArray sparseArray2 = tVar.f7954b0;
        while (sparseArray2.size() > 0) {
            tVar.f7961j0.G(sparseArray2.keyAt(0));
        }
        cVar.f4936k.f7502b = null;
    }

    @Override // W4.b
    public final void a() {
    }
}
