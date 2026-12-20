package E0;

import android.view.View;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class K extends L.b<Boolean> {
    public K(int i10, Class cls, int i11) {
        super(i10, cls, i11);
    }

    @Override // E0.L.b
    public final Boolean a(View view) {
        return Boolean.valueOf(L.g.c(view));
    }

    @Override // E0.L.b
    public final void b(View view, Boolean bool) {
        L.g.g(view, bool.booleanValue());
    }

    @Override // E0.L.b
    public final boolean e(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
    }
}
