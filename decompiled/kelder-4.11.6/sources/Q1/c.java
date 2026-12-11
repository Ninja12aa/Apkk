package Q1;

import D.C0109u0;
import G4.k;
import N1.H;
import N1.K;
import X2.AbstractC0333u3;
import X2.L2;
import X2.M2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f2942a = new AtomicBoolean(false);

    public static final void a() {
        File[] listFiles;
        if (S1.a.b(c.class)) {
            return;
        }
        try {
            if (K.w()) {
                return;
            }
            File b2 = M2.b();
            if (b2 == null) {
                listFiles = new File[0];
            } else {
                listFiles = b2.listFiles(new H(2));
                if (listFiles == null) {
                    listFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (File file : listFiles) {
                arrayList.add(L2.c(file));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((P1.c) next).a()) {
                    arrayList2.add(next);
                }
            }
            List r6 = k.r(arrayList2, new C0109u0(1));
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = AbstractC0333u3.a(0, Math.min(r6.size(), 5)).iterator();
            while (((X4.b) it2).f4047U) {
                jSONArray.put(r6.get(((X4.b) it2).a()));
            }
            M2.f("anr_reports", jSONArray, new b(r6, 0));
        } catch (Throwable th) {
            S1.a.a(c.class, th);
        }
    }
}
