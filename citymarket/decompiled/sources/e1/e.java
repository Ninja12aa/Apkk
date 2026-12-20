package e1;

import android.content.Context;
import android.os.Build;
import androidx.work.l;
import androidx.work.m;
import f1.i;
import h1.p;

/* loaded from: classes.dex */
public class e extends c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f26552e = l.f("NetworkMeteredCtrlr");

    public e(Context context, j1.a aVar) {
        super(i.c(context, aVar).d());
    }

    @Override // e1.c
    boolean b(p pVar) {
        return pVar.f28368j.b() == m.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e1.c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(d1.b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar.a() && bVar.b()) ? false : true;
        }
        l.c().a(f26552e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }
}
