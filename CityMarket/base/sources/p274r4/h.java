package p274r4;

import C2.c;
import C2.d;
import Z2.a;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.g;
import p052d4.b;
import p174kotlin.Metadata;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnEventActionResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/OnEventActionResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "actionCommandFactory", "Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "repository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/mobileengage/notification/ActionCommandFactory;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/mobileengage/event/EventServiceInternal;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p194m4.a f35464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<p115h4.a, d> f35465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y3.c f35466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Q2.a f35467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final J2.a f35468e;

    public h(@NotNull p194m4.a actionCommandFactory, @NotNull c<p115h4.a, d> repository, @NotNull Y3.c eventServiceInternal, @NotNull Q2.a timestampProvider, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(actionCommandFactory, "actionCommandFactory");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f35464a = actionCommandFactory;
        this.f35465b = repository;
        this.f35466c = eventServiceInternal;
        this.f35467d = timestampProvider;
        this.f35468e = concurrentHandlerHolder;
    }

    @Override // Z2.a
    public final void a(@NotNull Z2.c responseModel) {
        J2.a aVar = this.f35468e;
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        try {
            JSONObject jSONObjectB = responseModel.b();
            Intrinsics.c(jSONObjectB);
            JSONObject jSONObject = jSONObjectB.getJSONObject("onEventAction");
            String string = jSONObject.getString("campaignId");
            g gVar = g.f26445a;
            JSONArray jSONArray = jSONObject.getJSONArray("actions");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            gVar.getClass();
            Intrinsics.checkNotNullParameter(jSONArray, "<this>");
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(jSONArray.getJSONObject(i10));
            }
            ArrayList<Runnable> arrayList2 = new ArrayList(q.m(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(this.f35464a.a((JSONObject) it.next(), null));
            }
            for (Runnable runnable : arrayList2) {
                if (runnable != null) {
                    runnable.run();
                }
            }
            b bVar = new b(aVar, this.f35465b, this.f35467d);
            Intrinsics.c(string);
            bVar.a(string, null, null);
            new p052d4.c(aVar, this.f35466c).a(string, null, null);
        } catch (JSONException e10) {
            f3.d.a aVar2 = p083f3.d.f27256h;
            p098g3.b bVar2 = new p098g3.b(e10, null, 2, null);
            aVar2.getClass();
            f3.d.a.b(bVar2);
        }
    }

    @Override // Z2.a
    public final boolean b(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        try {
            JSONObject jSONObjectB = responseModel.b();
            JSONObject jSONObject = jSONObjectB != null ? jSONObjectB.getJSONObject("onEventAction") : null;
            if (jSONObject != null) {
                return jSONObject.has("actions");
            }
            return false;
        } catch (JSONException unused) {
            return false;
        }
    }
}
