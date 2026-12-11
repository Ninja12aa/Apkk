package m4;

import java.util.ArrayList;
import java.util.List;
import l4.C1561c;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static ArrayList f10975a = new ArrayList();

    public static synchronized void a() {
        synchronized (h.class) {
            o4.d.a("m4.h");
            f10975a = new ArrayList();
            C1561c c1561c = C1561c.f10722a;
        }
    }

    public static synchronized List b() {
        ArrayList arrayList;
        synchronized (h.class) {
            arrayList = f10975a;
            f10975a = new ArrayList();
            C1561c c1561c = C1561c.f10722a;
        }
        return arrayList;
    }
}
