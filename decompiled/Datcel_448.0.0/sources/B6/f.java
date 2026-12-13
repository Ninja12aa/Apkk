package B6;

import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import y7.C1548d;

/* loaded from: classes.dex */
public final class f implements V6.b, p {

    /* renamed from: c, reason: collision with root package name */
    public static Map f453c;

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f454d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public r f455a;

    /* renamed from: b, reason: collision with root package name */
    public a f456b;

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        Z6.f fVar = flutterPluginBinding.f7108c;
        k.e(fVar, "getBinaryMessenger(...)");
        r rVar = new r(fVar, "com.ryanheise.audio_session");
        this.f455a = rVar;
        rVar.b(this);
        Context context = flutterPluginBinding.f7106a;
        k.e(context, "getApplicationContext(...)");
        a aVar = new a();
        if (a.f439b == null) {
            a.f439b = new e(context);
        }
        aVar.f440a = new r(fVar, "com.ryanheise.android_audio_manager");
        e eVar = a.f439b;
        k.c(eVar);
        eVar.f445a.add(aVar);
        r rVar2 = aVar.f440a;
        k.c(rVar2);
        rVar2.b(aVar);
        this.f456b = aVar;
        f454d.add(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f455a;
        k.c(rVar);
        rVar.b(null);
        this.f455a = null;
        a aVar = this.f456b;
        k.c(aVar);
        r rVar2 = aVar.f440a;
        k.c(rVar2);
        rVar2.b(null);
        e eVar = a.f439b;
        k.c(eVar);
        eVar.f445a.remove(aVar);
        e eVar2 = a.f439b;
        k.c(eVar2);
        if (eVar2.f445a.size() == 0) {
            e eVar3 = a.f439b;
            k.c(eVar3);
            eVar3.a();
            AudioManager audioManager = eVar3.f450f;
            k.c(audioManager);
            audioManager.unregisterAudioDeviceCallback(eVar3.f451g);
            eVar3.f449e = null;
            eVar3.f450f = null;
            a.f439b = null;
        }
        aVar.f440a = null;
        this.f456b = null;
        f454d.remove(this);
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        k.f(call, "call");
        Object obj = call.f8215b;
        k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj;
        String str = call.f8214a;
        if (!k.a(str, "setConfiguration")) {
            if (!k.a(str, "getConfiguration")) {
                ((i) qVar).b();
                return;
            } else {
                ((i) qVar).c(f453c);
                return;
            }
        }
        f453c = (Map) list.get(0);
        ((i) qVar).c(null);
        Map map = f453c;
        k.c(map);
        Object[] objArr = {map};
        Iterator it = f454d.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            ArrayList arrayList = new ArrayList(new C1548d(objArr, false));
            r rVar = fVar.f455a;
            k.c(rVar);
            rVar.a("onConfigurationChanged", arrayList, null);
        }
    }
}
