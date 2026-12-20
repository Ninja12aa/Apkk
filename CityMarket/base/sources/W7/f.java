package W7;

import android.content.Context;
import p155jc.h;
import p261q7.i;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String c(Context context);
    }

    private f() {
    }

    public static p261q7.a<?> a(String str, String str2) {
        W7.a aVar = new W7.a(str, str2);
        q7.a.b bVarA = p261q7.a.a(d.class);
        bVarA.f35216e = 1;
        bVarA.f35217f = new h(aVar, 5);
        return bVarA.b();
    }

    public static p261q7.a<?> b(String str, a<Context> aVar) {
        q7.a.b bVarA = p261q7.a.a(d.class);
        bVarA.f35216e = 1;
        bVarA.a(i.e(Context.class));
        bVarA.f35217f = new e(0, str, aVar);
        return bVarA.b();
    }
}
