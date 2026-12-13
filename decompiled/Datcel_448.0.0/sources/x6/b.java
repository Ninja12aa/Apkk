package x6;

import A6.n;
import D6.m;
import Y6.i;
import Z6.f;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* loaded from: classes.dex */
public class b implements p, V6.b {

    /* renamed from: a, reason: collision with root package name */
    public r f17651a;

    /* renamed from: b, reason: collision with root package name */
    public a f17652b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f17653c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f17654d;

    public static String a(b bVar, o oVar) {
        bVar.getClass();
        Map map = (Map) oVar.f8215b;
        a aVar = bVar.f17652b;
        return aVar.f17644c + "_" + ((String) map.get(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR));
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        f fVar = aVar.f7108c;
        try {
            this.f17652b = new a(aVar.f7106a, new HashMap());
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f17653c = handlerThread;
            handlerThread.start();
            this.f17654d = new Handler(this.f17653c.getLooper());
            r rVar = new r(fVar, "plugins.it_nomads.com/flutter_secure_storage");
            this.f17651a = rVar;
            rVar.b(this);
        } catch (Exception e9) {
            Log.e("FlutterSecureStoragePl", "Registration failed", e9);
        }
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        if (this.f17651a != null) {
            this.f17653c.quitSafely();
            this.f17653c = null;
            this.f17651a.b(null);
            this.f17651a = null;
        }
        this.f17652b = null;
    }

    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        this.f17654d.post(new m(this, oVar, new n((i) qVar, 1), 6));
    }
}
