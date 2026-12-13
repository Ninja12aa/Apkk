package z5;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: z5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1561b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1562c f18053b;

    public /* synthetic */ CallableC1561b(C1562c c1562c, int i9) {
        this.f18052a = i9;
        this.f18053b = c1562c;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String byteArrayOutputStream;
        switch (this.f18052a) {
            case 0:
                C1562c c1562c = this.f18053b;
                synchronized (c1562c) {
                    try {
                        g gVar = (g) c1562c.f18054a.get();
                        ArrayList c3 = gVar.c();
                        gVar.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i9 = 0; i9 < c3.size(); i9++) {
                            C1560a c1560a = (C1560a) c3.get(i9);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c1560a.f18050a);
                            jSONObject.put("dates", new JSONArray((Collection) c1560a.f18051b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return byteArrayOutputStream;
            default:
                C1562c c1562c2 = this.f18053b;
                synchronized (c1562c2) {
                    ((g) c1562c2.f18054a.get()).h(((L5.b) c1562c2.f18056c.get()).a(), System.currentTimeMillis());
                }
                return null;
        }
    }
}
