package G;

import B.C0033v;
import B.C0036y;
import X2.AbstractC0239e4;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static volatile e f1681a;

    public static final boolean a(U.h hVar) {
        l.f(hVar, "<this>");
        Trace.beginSection(AbstractC0239e4.d("CX:getAvailableConcurrentCameraInfos"));
        try {
            Objects.requireNonNull(hVar.f3128e);
            C0036y c0036y = hVar.f3128e;
            l.c(c0036y);
            Objects.requireNonNull(c0036y.a().f12046b);
            C0036y c0036y2 = hVar.f3128e;
            l.c(c0036y2);
            ArrayList q2 = c0036y2.a().f12046b.q();
            ArrayList arrayList = new ArrayList();
            Iterator it = q2.iterator();
            while (it.hasNext()) {
                List<C0033v> list = (List) it.next();
                ArrayList arrayList2 = new ArrayList();
                for (C0033v cameraSelector : list) {
                    try {
                        l.e(cameraSelector, "cameraSelector");
                        arrayList2.add(hVar.e(cameraSelector));
                    } catch (IllegalArgumentException unused) {
                    }
                }
                arrayList.add(arrayList2);
            }
            Trace.endSection();
            Iterator it2 = arrayList.iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                if (((List) it2.next()).size() > 1) {
                    z2 = true;
                }
            }
            return z2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
