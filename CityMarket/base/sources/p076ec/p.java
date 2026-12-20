package p076ec;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p091fc.c;
import p091fc.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26965a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f26966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MethodCall f26967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f26968d;

    public /* synthetic */ p(f fVar, MethodCall methodCall, MethodChannel.Result result) {
        this.f26966b = fVar;
        this.f26967c = methodCall;
        this.f26968d = result;
    }

    public /* synthetic */ p(MethodCall methodCall, MethodChannel.Result result, f fVar) {
        this.f26967c = methodCall;
        this.f26968d = result;
        this.f26966b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        MethodChannel.Result result = this.f26968d;
        MethodCall methodCall = this.f26967c;
        f fVar = this.f26966b;
        switch (this.f26965a) {
            case 0:
                HashMap map = u.f26988c;
                d dVar = new d(methodCall, result);
                fVar.l(dVar, new b(fVar, dVar, i10));
                break;
            default:
                HashMap map2 = u.f26988c;
                d dVar2 = new d(methodCall, result);
                boolean zB = dVar2.b();
                Boolean bool = Boolean.TRUE;
                MethodCall methodCall2 = dVar2.f27397b;
                boolean zEquals = bool.equals(methodCall2.argument("continueOnError"));
                List list = (List) methodCall2.argument("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c cVar = new c((Map) it.next(), zB);
                    String strD = cVar.d();
                    strD.getClass();
                    c.a aVar = cVar.f27390b;
                    switch (strD) {
                        case "execute":
                            if (fVar.g(cVar)) {
                                cVar.c(null);
                                cVar.i(arrayList);
                                break;
                            } else {
                                if (!zEquals) {
                                    result.error(aVar.f27393b, aVar.f27394c, aVar.f27395d);
                                } else {
                                    cVar.h(arrayList);
                                }
                                break;
                            }
                            break;
                        case "insert":
                            if (fVar.d(cVar)) {
                                cVar.i(arrayList);
                                break;
                            } else {
                                if (!zEquals) {
                                    result.error(aVar.f27393b, aVar.f27394c, aVar.f27395d);
                                } else {
                                    cVar.h(arrayList);
                                }
                                break;
                            }
                            break;
                        case "update":
                            if (fVar.f(cVar)) {
                                cVar.i(arrayList);
                                break;
                            } else {
                                if (!zEquals) {
                                    result.error(aVar.f27393b, aVar.f27394c, aVar.f27395d);
                                } else {
                                    cVar.h(arrayList);
                                }
                                break;
                            }
                            break;
                        case "query":
                            if (fVar.e(cVar)) {
                                cVar.i(arrayList);
                                break;
                            } else {
                                if (!zEquals) {
                                    result.error(aVar.f27393b, aVar.f27394c, aVar.f27395d);
                                } else {
                                    cVar.h(arrayList);
                                }
                                break;
                            }
                            break;
                        default:
                            result.error("bad_param", android.support.v4.media.session.c.k("Batch method '", strD, "' not supported"), null);
                            break;
                    }
                }
                if (!zB) {
                    result.success(arrayList);
                } else {
                    result.success(null);
                }
                break;
        }
    }
}
