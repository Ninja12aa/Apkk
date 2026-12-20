package p273r3;

import A3.b;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p241p3.a;

/* JADX INFO: compiled from: RegisteredGeofencesCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J`\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t2>\u0010\f\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u0013H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/geofence/RegisteredGeofencesCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "geofenceMapper", "Lcom/emarsys/emarsys_sdk/mapper/GeofenceMapper;", "<init>", "(Lcom/emarsys/emarsys_sdk/mapper/GeofenceMapper;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B3.a f35447a;

    public e(@NotNull B3.a geofenceMapper) {
        Intrinsics.checkNotNullParameter(geofenceMapper, "geofenceMapper");
        this.f35447a = geofenceMapper;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) throws JSONException {
        Map mapO;
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        List<Q3.a> result = c.c().c();
        this.f35447a.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        List<Q3.a> list = result;
        int i10 = 10;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Q3.a aVar = (Q3.a) it.next();
            Pair pair = new Pair("id", aVar.f6111a);
            Pair pair2 = new Pair("lat", Double.valueOf(aVar.f6112b));
            Pair pair3 = new Pair("lon", Double.valueOf(aVar.f6113c));
            Pair pair4 = new Pair("radius", Double.valueOf(aVar.f6114d));
            List<Q3.b> list2 = aVar.f6116f;
            ArrayList arrayList2 = new ArrayList(q.m(list2, i10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Q3.b bVar = (Q3.b) it2.next();
                Iterator it3 = it;
                Iterator it4 = it2;
                LinkedHashMap linkedHashMapI = I.i(new Pair("id", bVar.f6117a), new Pair(S0.f24292a, bVar.f6118b.name()), new Pair("loiteringDelay", Integer.valueOf(bVar.f6119c)));
                JSONObject jSONObject = bVar.f6120d;
                if (jSONObject.length() != 0) {
                    LinkedHashMap linkedHashMapI2 = I.i(new Pair("id", jSONObject.get("id")), new Pair(S0.f24292a, jSONObject.get(S0.f24292a)));
                    Object obj = jSONObject.get(S0.f24292a);
                    if (Intrinsics.a(obj, "OpenExternalUrl")) {
                        linkedHashMapI2.put("url", jSONObject.get("url"));
                    } else if (Intrinsics.a(obj, "MECustomEvent") || Intrinsics.a(obj, "MEAppEvent")) {
                        linkedHashMapI2.put(Constants.NAME, jSONObject.get(Constants.NAME));
                        Object obj2 = jSONObject.get("payload");
                        Intrinsics.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        linkedHashMapI2.put("payload", G3.a.b((JSONObject) obj2));
                    }
                    mapO = I.o(linkedHashMapI2);
                } else {
                    mapO = null;
                }
                if (mapO != null) {
                    linkedHashMapI.put("action", mapO);
                }
                arrayList2.add(linkedHashMapI);
                it = it3;
                it2 = it4;
            }
            Iterator it5 = it;
            LinkedHashMap linkedHashMapI3 = I.i(pair, pair2, pair3, pair4, new Pair("triggers", CollectionsKt.i0(arrayList2)));
            Double d10 = aVar.f6115e;
            if (d10 != null) {
                linkedHashMapI3.put("waitInterval", Double.valueOf(d10.doubleValue()));
            }
            arrayList.add(I.o(linkedHashMapI3));
            it = it5;
            i10 = 10;
        }
        resultCallback.invoke(arrayList, null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return e.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return e.class.hashCode();
    }
}
