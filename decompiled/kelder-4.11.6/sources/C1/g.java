package C1;

import B.AbstractC0020i;
import E1.o;
import X2.AbstractC0258i;
import android.location.Location;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import h4.C1448b;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import k3.AbstractC1497j;
import k3.InterfaceC1491d;
import k3.InterfaceC1492e;
import k3.InterfaceC1493f;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements D1.a, o, InterfaceC1493f, InterfaceC1492e, InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f787S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f788T;

    public /* synthetic */ g(C1448b c1448b, MethodChannel.Result result) {
        this.f787S = 5;
        this.f788T = result;
    }

    @Override // E1.o
    public void a(Location location) {
        this.f788T.success(AbstractC0258i.a(location));
    }

    @Override // D1.a
    public void b(int i5) {
        switch (this.f787S) {
            case 1:
                this.f788T.error(AbstractC0020i.b(i5), AbstractC0020i.a(i5), null);
                break;
            default:
                this.f788T.error(AbstractC0020i.b(i5), AbstractC0020i.a(i5), null);
                break;
        }
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        FlutterFirebaseCrashlyticsPlugin.lambda$onMethodCall$11(this.f788T, abstractC1497j);
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        this.f788T.error("TextRecognizerError", exc.toString(), null);
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.List] */
    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        AbstractList<O3.b> abstractList;
        AbstractList<O3.a> abstractList2;
        ?? r13;
        MethodChannel.Result result = this.f788T;
        O3.f fVar = (O3.f) obj;
        HashMap hashMap = new HashMap();
        hashMap.put(ViewHierarchyConstants.TEXT_KEY, fVar.f2828b);
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableList(fVar.f2827a).iterator();
        while (it.hasNext()) {
            O3.e eVar = (O3.e) it.next();
            HashMap hashMap2 = new HashMap();
            C1448b.a(hashMap2, eVar.a(), eVar.f2823b, eVar.f2824c, eVar.f2825d, null, null);
            ArrayList arrayList2 = new ArrayList();
            synchronized (eVar) {
                abstractList = eVar.f2826e;
            }
            for (O3.b bVar : abstractList) {
                HashMap hashMap3 = new HashMap();
                C1448b.a(hashMap3, bVar.a(), bVar.f2823b, bVar.f2824c, bVar.f2825d, Float.valueOf(bVar.f2818f), Float.valueOf(bVar.f2819g));
                ArrayList arrayList3 = new ArrayList();
                synchronized (bVar) {
                    abstractList2 = bVar.f2817e;
                }
                for (O3.a aVar : abstractList2) {
                    HashMap hashMap4 = new HashMap();
                    C1448b.a(hashMap4, aVar.a(), aVar.f2823b, aVar.f2824c, aVar.f2825d, Float.valueOf(aVar.f2815f), Float.valueOf(aVar.f2816g));
                    ArrayList arrayList4 = new ArrayList();
                    synchronized (aVar) {
                        r13 = aVar.f2814e;
                    }
                    for (O3.c cVar : r13) {
                        HashMap hashMap5 = new HashMap();
                        C1448b.a(hashMap5, cVar.a(), cVar.f2823b, cVar.f2824c, cVar.f2825d, Float.valueOf(cVar.f2820e), Float.valueOf(cVar.f2821f));
                        arrayList4.add(hashMap5);
                        it = it;
                    }
                    hashMap4.put("symbols", arrayList4);
                    arrayList3.add(hashMap4);
                    it = it;
                }
                hashMap3.put("elements", arrayList3);
                arrayList2.add(hashMap3);
            }
            hashMap2.put("lines", arrayList2);
            arrayList.add(hashMap2);
        }
        hashMap.put("blocks", arrayList);
        result.success(hashMap);
    }

    public /* synthetic */ g(MethodChannel.Result result, int i5) {
        this.f787S = i5;
        this.f788T = result;
    }
}
