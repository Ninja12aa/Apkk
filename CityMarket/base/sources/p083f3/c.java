package p083f3;

import android.content.Context;
import android.os.Handler;
import com.emarsys.core.util.log.LogLevel;
import io.flutter.embedding.engine.loader.FlutterLoader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p019b3.a;
import p098g3.e;
import p098g3.f;
import p174kotlin.Pair;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f27253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27255f;

    public /* synthetic */ c(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i10) {
        this.f27250a = i10;
        this.f27251b = obj;
        this.f27252c = obj2;
        this.f27253d = serializable;
        this.f27254e = obj3;
        this.f27255f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map mapF;
        switch (this.f27250a) {
            case 0:
                d dVar = (d) this.f27251b;
                a.C0208a c0208a = new a.C0208a(dVar.f27260c, dVar.f27261d);
                e eVar = (e) this.f27252c;
                c0208a.f16225b = eVar.a();
                T2.a.f7943a.getClass();
                String str = T2.a.f7944b;
                Intrinsics.checkNotNullParameter(eVar, "<this>");
                LogLevel logLevel = (LogLevel) this.f27253d;
                Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                String currentThreadName = (String) this.f27254e;
                Intrinsics.checkNotNullParameter(currentThreadName, "currentThreadName");
                LinkedHashMap linkedHashMapI = I.i(new Pair("level", logLevel.name()), new Pair("thread", currentThreadName));
                if (str != null) {
                    linkedHashMapI.put("wrapper", str);
                }
                linkedHashMapI.putAll(eVar.getData());
                LogLevel logLevel2 = LogLevel.ERROR;
                ArrayDeque<e> arrayDeque = d.f27257i;
                if (logLevel == logLevel2) {
                    ArrayList arrayList = new ArrayList(q.m(arrayDeque, 10));
                    Iterator<e> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        arrayList.add(f.a(it.next()));
                    }
                    mapF = H.d(new Pair("breadcrumbs", arrayList));
                } else {
                    mapF = I.f();
                }
                c0208a.f16226c.putAll(I.j(linkedHashMapI, mapF));
                dVar.f27259b.add(c0208a.a());
                if (logLevel == LogLevel.ERROR) {
                    arrayDeque.clear();
                }
                Function0 function0 = (Function0) this.f27255f;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                ((FlutterLoader) this.f27251b).lambda$ensureInitializationCompleteAsync$0((Context) this.f27252c, (String[]) this.f27253d, (Handler) this.f27254e, (Runnable) this.f27255f);
                break;
        }
    }
}
