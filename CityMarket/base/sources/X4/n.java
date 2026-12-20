package X4;

import android.util.Base64;
import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: compiled from: TransportContext.java */
    public static abstract class a {
    }

    public static d.b a() {
        d.b bVar = new d.b();
        bVar.c(Priority.DEFAULT);
        return bVar;
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract Priority d();

    public final n e(Priority priority) {
        d.b bVarA = a();
        bVarA.b(b());
        bVarA.c(priority);
        bVarA.f9394b = c();
        return bVarA.a();
    }

    public final String toString() {
        String strB = b();
        Priority priorityD = d();
        String strEncodeToString = c() == null ? "" : Base64.encodeToString(c(), 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(strB);
        sb2.append(", ");
        sb2.append(priorityD);
        sb2.append(", ");
        return p246p8.a.h(strEncodeToString, ")", sb2);
    }
}
