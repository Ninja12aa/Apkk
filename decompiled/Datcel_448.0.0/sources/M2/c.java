package M2;

import E2.e;
import J2.L;
import J2.N;
import L2.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import r2.AbstractC1192f;
import y7.g;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f4366a = new AtomicBoolean(false);

    public static final void a() {
        File[] listFiles;
        if (O2.a.b(c.class)) {
            return;
        }
        try {
            if (N.A()) {
                return;
            }
            File p9 = e.p();
            if (p9 == null) {
                listFiles = new File[0];
            } else {
                listFiles = p9.listFiles(new L(2));
                if (listFiles == null) {
                    listFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (File file : listFiles) {
                arrayList.add(D3.c.P(file));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((d) next).a()) {
                    arrayList2.add(next);
                }
            }
            List X6 = g.X(arrayList2, new F0.a(4));
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = AbstractC1192f.u(0, Math.min(X6.size(), 5)).iterator();
            while (((M7.e) it2).f4416c) {
                jSONArray.put(X6.get(((M7.e) it2).a()));
            }
            e.I("anr_reports", jSONArray, new b(0, X6));
        } catch (Throwable th) {
            O2.a.a(th, c.class);
        }
    }
}
