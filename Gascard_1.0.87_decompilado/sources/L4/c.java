package L4;

import android.content.SharedPreferences;
import android.util.Log;
import com.it_nomads.fluttersecurestorage.ciphers.e;
import io.flutter.plugin.common.MethodCall;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final MethodCall f1928H;

    /* renamed from: L, reason: collision with root package name */
    public final b f1929L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ d f1930M;

    public c(d dVar, MethodCall methodCall, b bVar) {
        this.f1930M = dVar;
        this.f1928H = methodCall;
        this.f1929L = bVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0046. Please report as an issue. */
    @Override // java.lang.Runnable
    public final void run() {
        MethodCall methodCall = this.f1928H;
        b bVar = this.f1929L;
        d dVar = this.f1930M;
        try {
            dVar.f1932L.f1921e = (Map) ((Map) methodCall.f7811b).get(RRWebOptionsEvent.EVENT_TAG);
            dVar.f1932L.h();
            a aVar = dVar.f1932L;
            if (!((Map) aVar.f1921e).containsKey("resetOnError") || ((Map) aVar.f1921e).get("resetOnError").equals("true")) {
            }
            String str = methodCall.f7810a;
            switch (str.hashCode()) {
                case -1335458389:
                    if (str.equals("delete")) {
                        String a6 = d.a(dVar, methodCall);
                        a aVar2 = dVar.f1932L;
                        aVar2.g();
                        SharedPreferences.Editor edit = ((SharedPreferences) aVar2.f1922f).edit();
                        edit.remove(a6);
                        edit.apply();
                        bVar.a(null);
                        return;
                    }
                    bVar.b();
                    return;
                case -358737930:
                    if (str.equals("deleteAll")) {
                        a aVar3 = dVar.f1932L;
                        aVar3.g();
                        SharedPreferences.Editor edit2 = ((SharedPreferences) aVar3.f1922f).edit();
                        edit2.clear();
                        if (!aVar3.j()) {
                            e eVar = (e) aVar3.f1924h;
                            edit2.putString("FlutterSecureSAlgorithmKey", eVar.f7107c.name());
                            edit2.putString("FlutterSecureSAlgorithmStorage", eVar.f7108d.name());
                        }
                        edit2.apply();
                        bVar.a(null);
                        return;
                    }
                    bVar.b();
                    return;
                case 3496342:
                    if (str.equals("read")) {
                        String a7 = d.a(dVar, methodCall);
                        a aVar4 = dVar.f1932L;
                        aVar4.g();
                        if (((SharedPreferences) aVar4.f1922f).contains(a7)) {
                            a aVar5 = dVar.f1932L;
                            aVar5.g();
                            String string = ((SharedPreferences) aVar5.f1922f).getString(a7, null);
                            if (!aVar5.j()) {
                                string = aVar5.f(string);
                            }
                            bVar.a(string);
                            return;
                        }
                        bVar.a(null);
                        return;
                    }
                    bVar.b();
                    return;
                case 113399775:
                    if (str.equals("write")) {
                        String a8 = d.a(dVar, methodCall);
                        String str2 = (String) ((Map) methodCall.f7811b).get("value");
                        if (str2 != null) {
                            dVar.f1932L.q(a8, str2);
                            bVar.a(null);
                            return;
                        } else {
                            bVar.c("null", null, null);
                            return;
                        }
                    }
                    bVar.b();
                    return;
                case 208013248:
                    if (str.equals("containsKey")) {
                        String a9 = d.a(dVar, methodCall);
                        a aVar6 = dVar.f1932L;
                        aVar6.g();
                        bVar.a(Boolean.valueOf(((SharedPreferences) aVar6.f1922f).contains(a9)));
                        return;
                    }
                    bVar.b();
                    return;
                case 1080375339:
                    if (str.equals("readAll")) {
                        bVar.a(dVar.f1932L.n());
                        return;
                    }
                    bVar.b();
                    return;
                default:
                    bVar.b();
                    return;
            }
        } catch (FileNotFoundException e5) {
            Log.i("Creating sharedPrefs", e5.getLocalizedMessage());
        } catch (Exception e6) {
            if (0 != 0) {
                try {
                    a aVar7 = dVar.f1932L;
                    aVar7.g();
                    SharedPreferences.Editor edit3 = ((SharedPreferences) aVar7.f1922f).edit();
                    edit3.clear();
                    if (!aVar7.j()) {
                        e eVar2 = (e) aVar7.f1924h;
                        edit3.putString("FlutterSecureSAlgorithmKey", eVar2.f7107c.name());
                        edit3.putString("FlutterSecureSAlgorithmStorage", eVar2.f7108d.name());
                    }
                    edit3.apply();
                    bVar.a("Data has been reset");
                    return;
                } catch (Exception e7) {
                    StringWriter stringWriter = new StringWriter();
                    e7.printStackTrace(new PrintWriter(stringWriter));
                    bVar.c("Exception encountered", methodCall.f7810a, stringWriter.toString());
                    return;
                }
            }
            StringWriter stringWriter2 = new StringWriter();
            e6.printStackTrace(new PrintWriter(stringWriter2));
            bVar.c("Exception encountered", methodCall.f7810a, stringWriter2.toString());
        }
    }
}
