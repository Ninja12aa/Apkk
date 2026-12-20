package h2;

import com.google.common.net.HttpHeaders;
import java.util.Hashtable;

/* loaded from: classes.dex */
public final class z0 extends w0 {

    /* renamed from: h, reason: collision with root package name */
    public static String f28619h = "server.cfg";

    /* renamed from: i, reason: collision with root package name */
    private static Hashtable f28620i = new Hashtable();

    private z0(Class cls) {
        super(cls, f28619h, HttpHeaders.SERVER);
    }

    public static z0 B(Class cls) {
        String I0 = g.I0(cls);
        z0 z0Var = (z0) f28620i.get(I0);
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0Var2 = new z0(cls);
        f28620i.put(I0, z0Var2);
        return z0Var2;
    }
}
