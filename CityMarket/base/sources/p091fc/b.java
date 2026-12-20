package p091fc;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: BaseReadOperation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements e {
    @Override // p091fc.e
    public boolean b() {
        return Boolean.TRUE.equals(a("noResult"));
    }

    @NonNull
    public final String toString() {
        return d() + " " + ((String) a("sql")) + " " + ((List) a("arguments"));
    }
}
