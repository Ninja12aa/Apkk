package p091fc;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: BaseOperation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends b {
    @Override // p091fc.f
    public final void c(Serializable serializable) {
        g().c(serializable);
    }

    @Override // p091fc.f
    public final void f(String str, HashMap map) {
        g().f(str, map);
    }

    public abstract f g();
}
