package P1;

import H.C0097r0;
import M1.Q;
import M1.T;
import O1.e;
import O2.AbstractC0206f1;
import O2.AbstractC0216g1;
import O2.X0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f3401a = new AtomicBoolean(false);

    public static final void a() {
        File[] listFiles;
        if (!R1.a.b(c.class)) {
            try {
                if (T.w()) {
                    return;
                }
                File b6 = AbstractC0216g1.b();
                if (b6 == null) {
                    listFiles = new File[0];
                } else {
                    listFiles = b6.listFiles(new Q(2));
                    if (listFiles == null) {
                        listFiles = new File[0];
                    }
                }
                ArrayList arrayList = new ArrayList(listFiles.length);
                for (File file : listFiles) {
                    arrayList.add(AbstractC0206f1.c(file));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((e) next).a()) {
                        arrayList2.add(next);
                    }
                }
                List v6 = AbstractC1729h.v(arrayList2, new C0097r0(1));
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = X0.a(0, Math.min(v6.size(), 5)).iterator();
                while (((L5.b) it2).f1941Q) {
                    jSONArray.put(v6.get(((L5.b) it2).nextInt()));
                }
                AbstractC0216g1.f("anr_reports", jSONArray, new b(0, v6));
            } catch (Throwable th) {
                R1.a.a(th, c.class);
            }
        }
    }
}
