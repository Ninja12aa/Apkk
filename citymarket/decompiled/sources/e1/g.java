package e1;

import android.content.Context;
import android.os.Build;
import androidx.work.m;
import f1.i;
import h1.p;

/* loaded from: classes.dex */
public class g extends c {
    public g(Context context, j1.a aVar) {
        super(i.c(context, aVar).d());
    }

    @Override // e1.c
    boolean b(p pVar) {
        return pVar.f28368j.b() == m.UNMETERED || (Build.VERSION.SDK_INT >= 30 && pVar.f28368j.b() == m.TEMPORARILY_UNMETERED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e1.c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(d1.b bVar) {
        return !bVar.a() || bVar.b();
    }
}
