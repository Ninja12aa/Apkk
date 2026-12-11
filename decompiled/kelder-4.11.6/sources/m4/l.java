package m4;

import Y2.N;
import Y2.O;
import com.facebook.appevents.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import l4.C1561c;
import o4.AbstractC1668a;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final c4.a f10983a = new c4.a(l.class.getCanonicalName(), C1561c.f10729h, 4);

    /* renamed from: b, reason: collision with root package name */
    public static k f10984b = new k();

    public static void a(int i5, String str, Throwable th) {
        JSONObject e6;
        StringBuilder sb = new StringBuilder("Error caused by sdk at ");
        sb.append(str);
        sb.append("\n");
        sb.append(th.getMessage());
        sb.append("\n");
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb2.append(stackTraceElement.toString());
            sb2.append("\n");
        }
        sb.append(sb2.toString());
        f10983a.c(sb.toString(), new Object[0], th);
        JSONObject jSONObject = null;
        try {
            e6 = N.e();
        } catch (Exception unused) {
        }
        try {
            c4.a aVar = o4.d.f11440a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(Constants.GP_IAP_TYPE, io.flutter.plugins.firebase.crashlytics.Constants.EXCEPTION);
                jSONObject2.put(io.flutter.plugins.firebase.analytics.Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.EXCEPTION);
                jSONObject2.put("meta", o4.d.b(th, null, i5));
                jSONObject2.put("extra", (Object) null);
            } catch (Exception unused2) {
            }
            e6.put("monitor", jSONObject2);
            k kVar = f10984b;
            String jSONObject3 = e6.toString();
            System.currentTimeMillis();
            kVar.a(0, jSONObject3);
            d(f10984b);
            f10984b = new k();
        } catch (Exception unused3) {
            jSONObject = e6;
            if (jSONObject != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jSONObject);
                JSONObject c6 = N.c();
                try {
                    c6.put("batch", new JSONArray((Collection) arrayList));
                } catch (Exception unused4) {
                }
                p.c(c6);
            }
        }
    }

    public static void b() {
        k kVar = new k();
        try {
            FileInputStream openFileInput = C1561c.c().openFileInput("tt_crash_log");
            kVar = O.c(openFileInput);
            openFileInput.close();
        } catch (Exception unused) {
        }
        if (kVar != null) {
            f10984b.f10982S.addAll(kVar.f10982S);
            try {
                File file = new File(C1561c.c().getFilesDir(), "tt_crash_log");
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused2) {
            }
        }
        k c6 = c(f10984b);
        f10984b = c6;
        d(c6);
        f10984b = new k();
    }

    public static k c(k kVar) {
        if (kVar.f10982S.size() == 0) {
            return kVar;
        }
        k kVar2 = new k();
        int i5 = 0;
        while (true) {
            ArrayList arrayList = kVar.f10982S;
            if (i5 >= arrayList.size()) {
                return kVar2;
            }
            int i6 = i5 + 5;
            List<j> subList = arrayList.subList(i5, i6 > arrayList.size() ? arrayList.size() : i6);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = subList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList2.add(new JSONObject(((j) it.next()).f10980S));
                } catch (Exception unused) {
                }
            }
            JSONObject c6 = N.c();
            try {
                c6.put("batch", new JSONArray((Collection) arrayList2));
            } catch (Exception unused2) {
            }
            if (AbstractC1668a.c(p.c(c6)) != 0) {
                for (j jVar : subList) {
                    String str = jVar.f10980S;
                    System.currentTimeMillis();
                    kVar2.a(jVar.f10981T + 1, str);
                }
            }
            i5 = i6;
        }
    }

    public static void d(k kVar) {
        try {
            FileOutputStream openFileOutput = C1561c.c().openFileOutput("tt_crash_log", 0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(openFileOutput);
            objectOutputStream.writeObject(kVar);
            objectOutputStream.close();
            openFileOutput.close();
        } catch (Exception unused) {
            c(kVar);
        }
    }
}
