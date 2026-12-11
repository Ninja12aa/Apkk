package m4;

import Y2.O;
import android.app.Application;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import l4.C1561c;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final c4.a f10974a = new c4.a(g.class.getCanonicalName(), C1561c.f10729h, 4);

    public static synchronized void a(ArrayList arrayList) {
        int size;
        synchronized (g.class) {
            o4.d.a("m4.g");
            c4.a aVar = f10974a;
            aVar.a("Tried to persist to disk", new Object[0]);
            if (!C1561c.d()) {
                aVar.a("Quit persisting to disk because global switch is turned off", new Object[0]);
                return;
            }
            List b2 = h.b();
            f b4 = b();
            ArrayList arrayList2 = (ArrayList) b2;
            if (arrayList2.isEmpty() && b4.f10973S.isEmpty() && (arrayList == null || arrayList.isEmpty())) {
                return;
            }
            f fVar = new f();
            if (arrayList != null) {
                fVar.a(arrayList);
            }
            fVar.a(b4.f10973S);
            fVar.a(arrayList2);
            if (!fVar.f10973S.isEmpty() && (size = fVar.f10973S.size()) > 500) {
                aVar.a("Way too many events(%d), slim it!", Integer.valueOf(size));
                int i5 = e.f10961i;
                throw null;
            }
            c(fVar);
        }
    }

    public static synchronized f b() {
        synchronized (g.class) {
            long currentTimeMillis = System.currentTimeMillis();
            o4.d.a("m4.g");
            Application c6 = C1561c.c();
            File file = new File(c6.getFilesDir(), "events_cache");
            if (!file.exists()) {
                return new f();
            }
            f fVar = new f();
            try {
                FileInputStream openFileInput = c6.openFileInput("events_cache");
                try {
                    fVar = O.b(openFileInput);
                    f10974a.a("disk read data: %s", fVar);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (openFileInput != null) {
                        openFileInput.close();
                    }
                } catch (Throwable th) {
                    if (openFileInput != null) {
                        try {
                            openFileInput.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                if (file.exists()) {
                    file.delete();
                }
                l.a(2, "m4.g", e6);
            }
            try {
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject put = o4.d.c(Long.valueOf(currentTimeMillis2)).put("latency", currentTimeMillis2 - currentTimeMillis).put("size", fVar.f10973S.size());
                C1561c.a().getClass();
                e.f(put, "file_r");
            } catch (Exception unused) {
            }
            return fVar;
        }
    }

    public static void c(f fVar) {
        if (fVar.f10973S.isEmpty()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(C1561c.c().openFileOutput("events_cache", 0)));
            try {
                objectOutputStream.writeObject(fVar);
                f10974a.a("Saving %d events to disk", Integer.valueOf(fVar.f10973S.size()));
                z2 = true;
                objectOutputStream.close();
            } finally {
            }
        } catch (Exception e6) {
            l.a(2, "m4.g", e6);
        }
        try {
            JSONObject put = o4.d.c(Long.valueOf(currentTimeMillis)).put("latency", System.currentTimeMillis() - currentTimeMillis).put(FirebaseAnalytics.Param.SUCCESS, z2).put("size", fVar.f10973S.size());
            C1561c.a().getClass();
            e.f(put, "file_w");
        } catch (Exception unused) {
        }
    }
}
