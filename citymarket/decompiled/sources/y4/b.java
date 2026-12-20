package y4;

import android.content.Context;
import android.content.res.TypedArray;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import com.google.common.net.HttpHeaders;
import i2.q;
import i2.s;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f36430a = new HashMap(22);

    /* renamed from: b, reason: collision with root package name */
    private static Integer f36431b;

    static {
        a(new a("Insert", s.f29064i, s.f29065j, false));
        a(new a("Update", s.f29074s, s.f29075t, false));
        a(new a("Edit", s.f29074s, s.f29075t, false));
        a(new a(FileBaseAPI.METHOD_DELETE, s.f29058c, s.f29059d, false));
        a(new a("Save", s.f29068m, s.f29069n, false));
        a(new a("Cancel", s.f29056a, s.f29057b, false));
        a(new a(HttpHeaders.REFRESH, s.f29066k, s.f29067l, false));
        a(new a("Search", s.f29070o, s.f29071p, false));
        a(new a("Filter", s.f29062g, s.f29063h, false));
        a(new a("Share", s.f29072q, s.f29073r, false));
        a(new a("SendEmail", s.f29078w, s.f29079x, false));
        a(new a("LocateAddress", s.A, s.B, false));
        a(new a("LocateGeoLocation", s.A, s.B, false));
        a(new a("CallNumber", s.f29076u, s.f29077v, false));
        a(new a("ViewAudio", s.C, s.D, false));
        a(new a("ViewVideo", s.C, s.D, false));
        a(new a("ViewUrl", s.f29080y, s.f29081z, false));
        a(new a("GxData::Autolink", s.F, s.G, true));
        a(new a("GxData::Prompt", s.H, s.I, false));
        a(new a("imageStub", s.P, s.O, false));
        a(new a("audioStub", s.R, s.Q, false));
        a(new a("videoStub", s.T, s.S, false));
    }

    private static void a(a aVar) {
        f36430a.put(aVar.c(), aVar);
    }

    public static int b(Context context, String str, int i10) {
        a aVar = (a) f36430a.get(str);
        if (aVar == null) {
            return 0;
        }
        return ((Integer) c(context, Integer.valueOf(aVar.a()), Integer.valueOf(aVar.b()), Integer.valueOf(i10 == 1 ? aVar.a() : aVar.b()))).intValue();
    }

    public static Object c(Context context, Object obj, Object obj2, Object obj3) {
        if (f36431b == null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{q.f29052i});
            if (!obtainStyledAttributes.hasValue(0)) {
                throw new IllegalStateException("The theme must inherit from one of the followings: Theme.Genexus.Dark, Theme.Genexus.Light, Theme.Genexus.Light.DarkActionBar");
            }
            f36431b = Integer.valueOf(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
        int intValue = f36431b.intValue();
        return intValue != 1 ? intValue != 2 ? obj : obj3 : obj2;
    }

    public static void d() {
        f36431b = null;
    }

    public static boolean e(String str) {
        a aVar = (a) f36430a.get(str);
        if (aVar == null) {
            return false;
        }
        return aVar.d();
    }
}
