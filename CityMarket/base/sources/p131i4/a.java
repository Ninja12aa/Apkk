package p131i4;

import C2.c;
import C2.d;
import W2.b;
import androidx.camera.camera2.pipe.internal.j;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p051d3.m;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestRepositoryProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bk\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002J\u0016\u0010 \u001a\u00020!2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002J$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%0#2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002J!\u0010&\u001a\b\u0012\u0004\u0012\u00020$0'2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/emarsys/mobileengage/iam/model/requestRepositoryProxy/RequestRepositoryProxy;", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "requestRepository", "iamRepository", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "buttonClickedRepository", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "inAppEventHandlerInternal", "Lcom/emarsys/mobileengage/iam/InAppEventHandlerInternal;", "eventServiceProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/mobileengage/iam/InAppEventHandlerInternal;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "add", "", "item", "remove", "specification", "isEmpty", "", "query", "", "collectCustomEvents", "models", "createCompositeCustomEvent", "Lcom/emarsys/core/request/model/CompositeRequestModel;", "createCompositePayload", "", "", "", "collectRequestIds", "", "(Ljava/util/List;)[Ljava/lang/String;", "update", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c<b, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c<b, d> f28718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<p115h4.a, d> f28719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c<p099g4.a, d> f28720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Q2.a f28721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final R2.a f28722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p020b4.d f28723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final H2.b f28724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p338v4.a f28725h;

    public a(@NotNull c<b, d> requestRepository, @NotNull c<p115h4.a, d> iamRepository, @NotNull c<p099g4.a, d> buttonClickedRepository, @NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull p020b4.d inAppEventHandlerInternal, @NotNull H2.b eventServiceProvider, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(requestRepository, "requestRepository");
        Intrinsics.checkNotNullParameter(iamRepository, "iamRepository");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(inAppEventHandlerInternal, "inAppEventHandlerInternal");
        Intrinsics.checkNotNullParameter(eventServiceProvider, "eventServiceProvider");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f28718a = requestRepository;
        this.f28719b = iamRepository;
        this.f28720c = buttonClickedRepository;
        this.f28721d = timestampProvider;
        this.f28722e = uuidProvider;
        this.f28723f = inAppEventHandlerInternal;
        this.f28724g = eventServiceProvider;
        this.f28725h = requestModelHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C2.c
    public final int a(F2.a aVar, F2.d specification) {
        b item = (b) aVar;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(specification, "specification");
        throw new UnsupportedOperationException("update method is not supported in RequestRepositoryProxy");
    }

    @Override // C2.c
    public final void add(b bVar) {
        b item = bVar;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof W2.a) {
            return;
        }
        this.f28718a.add(item);
    }

    @Override // C2.c
    public final void b(C2.a specification) {
        Intrinsics.checkNotNullParameter(specification, "specification");
        this.f28718a.b(specification);
    }

    @Override // C2.c
    public final ArrayList c(Object obj) {
        d specification = (d) obj;
        Intrinsics.checkNotNullParameter(specification, "specification");
        c<b, d> cVar = this.f28718a;
        ArrayList<b> arrayListJ0 = CollectionsKt.j0(cVar.c(specification));
        ArrayList arrayList = new ArrayList();
        for (b bVar : arrayListJ0) {
            if (this.f28725h.a(bVar)) {
                arrayList.add(bVar);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayListC = cVar.c(new X2.b(j.l(this.f28724g.a(), "%")));
            if (!arrayListC.isEmpty()) {
                b bVar2 = (b) arrayListC.get(0);
                ArrayList events = new ArrayList();
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    Map<String, Object> map = ((b) it.next()).f8813b;
                    Intrinsics.c(map);
                    Object obj2 = map.get("events");
                    if (obj2 != null && (obj2 instanceof List)) {
                        events.addAll((Collection) obj2);
                    }
                }
                ArrayList<p115h4.a> displayedIams = this.f28719b.c(new D2.a());
                ArrayList buttonClicks = this.f28720c.c(new D2.a());
                boolean z10 = this.f28723f.f16236a;
                p338v4.b bVar3 = p338v4.b.f36629a;
                Intrinsics.checkNotNullParameter(events, "events");
                Intrinsics.checkNotNullParameter(displayedIams, "displayedIams");
                Intrinsics.checkNotNullParameter(buttonClicks, "buttonClicks");
                ArrayList arrayList2 = new ArrayList();
                for (p115h4.a aVar : displayedIams) {
                    HashMap map2 = new HashMap();
                    map2.put("campaignId", aVar.f28650a);
                    map2.put(Constants.TIMESTAMP, m.a(aVar.f28651b));
                    arrayList2.add(map2);
                }
                LinkedHashMap linkedHashMapI = I.i(new Pair("viewedMessages", arrayList2), new Pair("clicks", p084f4.a.a(buttonClicks)));
                if (z10) {
                    linkedHashMapI.put("dnd", Boolean.TRUE);
                }
                linkedHashMapI.put("events", events);
                ArrayList arrayList3 = new ArrayList(q.m(arrayListC, 10));
                Iterator it2 = arrayListC.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((b) it2.next()).f8817f);
                }
                String[] originalRequestIds = (String[]) arrayList3.toArray(new String[0]);
                W2.a.C0118a c0118a = new W2.a.C0118a(this.f28721d, this.f28722e);
                String string = bVar2.f8818g.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c0118a.j(string);
                c0118a.h(bVar2.f8812a);
                c0118a.i(linkedHashMapI);
                c0118a.g(bVar2.f8814c);
                c0118a.f8824f = Long.MAX_VALUE;
                Intrinsics.checkNotNullParameter(originalRequestIds, "originalRequestIds");
                c0118a.f8811i = originalRequestIds;
                arrayListJ0.add(arrayListJ0.indexOf((b) arrayList.get(0)), c0118a.f());
                arrayListJ0.removeAll(arrayList);
            }
        }
        return arrayListJ0;
    }

    @Override // C2.c
    public final boolean isEmpty() {
        return this.f28718a.isEmpty();
    }
}
