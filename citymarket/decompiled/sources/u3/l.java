package u3;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.net.CookieManager;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import y3.n0;
import y3.o0;

/* loaded from: classes.dex */
public interface l {
    f0 a(String str, File file, n0 n0Var);

    o0 b(String str, List list);

    boolean c(String str);

    boolean d();

    boolean e(String str, String str2);

    f0 f(String str, List list, t3.b bVar);

    void g(Context context);

    String h(String str);

    JSONArray i(String str);

    String j(IOException iOException);

    CookieManager k();

    f0 l(String str, List list, t3.b bVar);

    f0 m(String str, List list);

    f0 n(String str, List list, t3.b bVar);

    f0 o(String str, JSONArray jSONArray);

    JSONObject p(String str);

    f0 q(String str, JSONObject jSONObject);

    l3.k r();

    f0 s(String str, JSONObject jSONObject);

    long t(long j10);

    int u();

    o0 v(String str, Date date, boolean z10);

    f0 w(String str, Map map, String str2);

    String x(String str);

    JSONObject y(String str);

    f0 z(String str, JSONArray jSONArray, String str2);
}
