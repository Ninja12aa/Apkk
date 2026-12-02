package w0;

import O2.AbstractC0293n8;
import O2.AbstractC0303o8;
import O3.y;
import android.os.Build;
import java.util.ArrayList;
import java.util.Set;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1859e extends AbstractC0293n8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2.l f13880a;

    public C1859e(u2.l lVar) {
        this.f13880a = lVar;
    }

    @Override // O2.AbstractC0293n8
    public final void a(Throwable th) {
        ((C1863i) this.f13880a.f13536a).d(th);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, v.u] */
    @Override // O2.AbstractC0293n8
    public final void b(y yVar) {
        Set<int[]> a6;
        u2.l lVar = this.f13880a;
        lVar.f13538c = yVar;
        y yVar2 = (y) lVar.f13538c;
        C1863i c1863i = (C1863i) lVar.f13536a;
        C1402a c1402a = c1863i.f13888g;
        C1858d c1858d = c1863i.f13890i;
        if (Build.VERSION.SDK_INT >= 34) {
            a6 = AbstractC1866l.a();
        } else {
            a6 = AbstractC0303o8.a();
        }
        ?? obj = new Object();
        obj.f13680a = c1402a;
        obj.f13681b = yVar2;
        obj.f13682c = c1858d;
        if (!a6.isEmpty()) {
            for (int[] iArr : a6) {
                String str = new String(iArr, 0, iArr.length);
                obj.d(str, 0, str.length(), 1, true, new U3.e(str));
            }
        }
        lVar.f13537b = obj;
        C1863i c1863i2 = (C1863i) lVar.f13536a;
        c1863i2.getClass();
        ArrayList arrayList = new ArrayList();
        c1863i2.f13882a.writeLock().lock();
        try {
            c1863i2.f13884c = 1;
            arrayList.addAll(c1863i2.f13883b);
            c1863i2.f13883b.clear();
            c1863i2.f13882a.writeLock().unlock();
            c1863i2.f13885d.post(new c4.c(arrayList, c1863i2.f13884c, (Throwable) null));
        } catch (Throwable th) {
            c1863i2.f13882a.writeLock().unlock();
            throw th;
        }
    }
}
