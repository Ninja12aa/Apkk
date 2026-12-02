package F3;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f986a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f987b;

    public /* synthetic */ d(e eVar, int i6) {
        this.f986a = i6;
        this.f987b = eVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String byteArrayOutputStream;
        switch (this.f986a) {
            case 0:
                e eVar = this.f987b;
                synchronized (eVar) {
                    ((j) eVar.f988a.get()).m(((Q3.b) eVar.f990c.get()).a(), System.currentTimeMillis());
                }
                return null;
            default:
                e eVar2 = this.f987b;
                synchronized (eVar2) {
                    try {
                        j jVar = (j) eVar2.f988a.get();
                        ArrayList d6 = jVar.d();
                        jVar.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i6 = 0; i6 < d6.size(); i6++) {
                            a aVar = (a) d6.get(i6);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", aVar.f979a);
                            jSONObject.put("dates", new JSONArray((Collection) aVar.f980b));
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
                        } catch (Throwable th) {
                            try {
                                base64OutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return byteArrayOutputStream;
        }
    }
}
