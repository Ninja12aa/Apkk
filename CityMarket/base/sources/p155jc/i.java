package p155jc;

import A3.b;
import O3.e;
import R3.a;
import android.app.Activity;
import android.util.Log;
import com.mastercard.gateway.android.sdk.GatewayMap;
import com.medallia.digital.mobilesdk.S0;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p304t2.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30777c;

    public /* synthetic */ i(int i10, Object obj, Object obj2) {
        this.f30775a = i10;
        this.f30776b = obj;
        this.f30777c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, android.app.Activity, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.f30777c;
        Object obj3 = this.f30776b;
        switch (this.f30775a) {
            case 0:
                GatewayMap response = (GatewayMap) obj;
                int i10 = MainActivity.f26368x;
                Intrinsics.checkNotNullParameter(response, "response");
                Log.d(((MainActivity) obj3).f26370v, "Session updated successfully: " + response);
                ((MethodChannel.Result) obj2).success(response.toString());
                break;
            case 1:
                ?? it = (Activity) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((I) obj3).f31220a = it;
                ((CountDownLatch) obj2).countDown();
                break;
            default:
                c result = (c) obj;
                Intrinsics.checkNotNullParameter(result, "result");
                Throwable th = result.f36036b;
                b bVar = (b) obj3;
                Object obj4 = null;
                if (th != null) {
                    bVar.invoke(null, th);
                } else {
                    B3.b bVar2 = ((p337v3.b) obj2).f36624a;
                    T t10 = result.f36035a;
                    Intrinsics.d(t10, "null cannot be cast to non-null type com.emarsys.mobileengage.api.inbox.InboxResult");
                    a input = (a) t10;
                    bVar2.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    List<R3.b> list = input.f6467a;
                    int i11 = 10;
                    ArrayList arrayList = new ArrayList(q.m(list, 10));
                    for (R3.b bVar3 : list) {
                        LinkedHashMap linkedHashMapI = p174kotlin.collections.I.i(new Pair("id", bVar3.f6468a), new Pair("campaignId", bVar3.f6469b), new Pair("title", bVar3.f6471d), new Pair("body", bVar3.f6472e), new Pair("receivedAt", Long.valueOf(bVar3.f6475h)));
                        Iterable iterable = bVar3.f6480m;
                        if (iterable == null) {
                            iterable = EmptyList.f31207a;
                        }
                        Intrinsics.c(iterable);
                        Iterable<O3.a> iterable2 = iterable;
                        ArrayList arrayList2 = new ArrayList(q.m(iterable2, i11));
                        for (O3.a aVar : iterable2) {
                            LinkedHashMap linkedHashMapI2 = p174kotlin.collections.I.i(new Pair("id", aVar.getF5456a()), new Pair("title", aVar.getF5457b()), new Pair(S0.f24292a, aVar.getF5458c()));
                            if (aVar instanceof O3.b) {
                                O3.b bVar4 = (O3.b) aVar;
                                linkedHashMapI2.put(Constants.NAME, bVar4.f5446d);
                                linkedHashMapI2.put("payload", bVar4.f5447e);
                            } else if (aVar instanceof O3.c) {
                                O3.c cVar = (O3.c) aVar;
                                linkedHashMapI2.put(Constants.NAME, cVar.f5451d);
                                linkedHashMapI2.put("payload", cVar.f5452e);
                            } else if (aVar instanceof e) {
                                linkedHashMapI2.put("url", ((e) aVar).f5459d.toString());
                            }
                            arrayList2.add(p174kotlin.collections.I.o(linkedHashMapI2));
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                        if (arrayList2 != null) {
                            linkedHashMapI.put("actions", arrayList2);
                        }
                        String str = bVar3.f6470c;
                        if (str != null) {
                            linkedHashMapI.put("collapseId", str);
                        }
                        String str2 = bVar3.f6473f;
                        if (str2 != null) {
                            linkedHashMapI.put("imageUrl", str2);
                        }
                        String str3 = bVar3.f6474g;
                        if (str3 != null) {
                            linkedHashMapI.put("imageAltText", str3);
                        }
                        Long l9 = bVar3.f6476i;
                        if (l9 != null) {
                            linkedHashMapI.put("updatedAt", Long.valueOf(l9.longValue()));
                        }
                        List<String> list2 = bVar3.f6478k;
                        if (list2 != null) {
                            linkedHashMapI.put("tags", list2);
                        }
                        Map<String, String> map = bVar3.f6479l;
                        if (map != null) {
                            linkedHashMapI.put("properties", map);
                        }
                        Long l10 = bVar3.f6477j;
                        if (l10 != null) {
                            linkedHashMapI.put("expiresAt", Long.valueOf(l10.longValue()));
                        }
                        arrayList.add(p174kotlin.collections.I.o(linkedHashMapI));
                        i11 = 10;
                        obj4 = null;
                    }
                    bVar.invoke(arrayList, obj4);
                }
                break;
        }
        return Unit.f31176a;
    }
}
