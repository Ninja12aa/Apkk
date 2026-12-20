package e1;

import android.content.Context;
import android.os.Build;
import androidx.work.l;
import androidx.work.m;
import f1.i;
import h1.p;

/* loaded from: classes.dex */
public class f extends c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f26553e = l.f("NetworkNotRoamingCtrlr");

    public f(Context context, j1.a aVar) {
        super(i.c(context, aVar).d());
    }

    @Override // e1.c
    boolean b(p pVar) {
        return pVar.f28368j.b() == m.NOT_ROAMING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e1.c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(d1.b bVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            return (bVar.a() && bVar.c()) ? false : true;
        }
        l.c().a(f26553e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }
}
