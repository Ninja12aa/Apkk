package H0;

import B.B0;
import C0.C0058o;
import X2.E;
import X2.F;
import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e extends E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1772a;

    public e(f fVar) {
        this.f1772a = fVar;
    }

    @Override // X2.E
    public final void a(Throwable th) {
        this.f1772a.f1773a.d(th);
    }

    @Override // X2.E
    public final void b(C0058o c0058o) {
        f fVar = this.f1772a;
        fVar.f1775c = c0058o;
        C0058o c0058o2 = fVar.f1775c;
        i iVar = fVar.f1773a;
        fVar.f1774b = new B0(c0058o2, iVar.f1783g, iVar.f1785i, Build.VERSION.SDK_INT >= 34 ? m.a() : F.a());
        i iVar2 = fVar.f1773a;
        iVar2.getClass();
        ArrayList arrayList = new ArrayList();
        iVar2.f1777a.writeLock().lock();
        try {
            iVar2.f1779c = 1;
            arrayList.addAll(iVar2.f1778b);
            iVar2.f1778b.clear();
            iVar2.f1777a.writeLock().unlock();
            iVar2.f1780d.post(new E2.m(arrayList, iVar2.f1779c, null));
        } catch (Throwable th) {
            iVar2.f1777a.writeLock().unlock();
            throw th;
        }
    }
}
