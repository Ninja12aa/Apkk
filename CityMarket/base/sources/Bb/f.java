package Bb;

import com.onesignal.core.internal.application.AppEntryAction;
import com.onesignal.session.internal.influence.InfluenceType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import p041c9.i;
import p174kotlin.Metadata;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.h;

/* JADX INFO: compiled from: InfluenceManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LBb/f;", "LAb/a;", "LFb/a;", "LFb/b;", "_sessionService", "Ln9/e;", "_applicationService", "Lt9/b;", "_configModelStore", "LJ9/a;", "preferences", "LN9/a;", "timeProvider", "<init>", "(LFb/b;Ln9/e;Lt9/b;LJ9/a;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements Ab.a, Fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Fb.b f618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p215n9.e f619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, a> f620c;

    public f(@NotNull Fb.b _sessionService, @NotNull p215n9.e _applicationService, @NotNull p311t9.b _configModelStore, @NotNull J9.a preferences, @NotNull N9.a timeProvider) {
        Intrinsics.checkNotNullParameter(_sessionService, "_sessionService");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f618a = _sessionService;
        this.f619b = _applicationService;
        ConcurrentHashMap<String, a> concurrentHashMap = new ConcurrentHashMap<>();
        this.f620c = concurrentHashMap;
        e eVar = new e(preferences, _configModelStore);
        d.f613a.getClass();
        concurrentHashMap.put(d.f614b, new c(eVar, timeProvider));
        concurrentHashMap.put(d.f615c, new g(eVar, timeProvider));
        _sessionService.q(this);
        Collection<a> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).r();
        }
    }

    @Override // Ab.a
    public final void a(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        S9.a.b("InfluenceManager.onInAppMessageReceived(messageId: " + messageId + ')');
        b bVarI = i();
        bVarI.a(messageId);
        bVarI.l();
    }

    @Override // Ab.a
    public final void b(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        S9.a.b("InfluenceManager.onDirectInfluenceFromIAM(messageId: " + messageId + ')');
        k(i(), InfluenceType.DIRECT, messageId, null);
    }

    @Override // Ab.a
    @NotNull
    public final ArrayList c() {
        Collection<a> collectionValues = this.f620c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<a> collection = collectionValues;
        ArrayList arrayList = new ArrayList(q.m(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).m());
        }
        return arrayList;
    }

    @Override // Ab.a
    public final void d(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        S9.a.b("InfluenceManager.onDirectInfluenceFromNotification(notificationId: " + notificationId + ')');
        if (notificationId.length() == 0) {
            return;
        }
        g(AppEntryAction.NOTIFICATION_CLICK, notificationId);
    }

    @Override // Ab.a
    public final void e(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        S9.a.b("InfluenceManager.onNotificationReceived(notificationId: " + notificationId + ')');
        if (notificationId.length() == 0) {
            return;
        }
        j().a(notificationId);
    }

    @Override // Ab.a
    public final void f() {
        S9.a.b("InfluenceManager.onInAppMessageDismissed()");
        i().l();
    }

    public final void g(AppEntryAction appEntryAction, String str) {
        boolean zK;
        com.onesignal.session.internal.influence.a aVarM;
        S9.a.b("InfluenceManager.attemptSessionUpgrade(entryAction: " + appEntryAction + ", directId: " + str + ')');
        b bVarJ = appEntryAction.isNotificationClick() ? j() : null;
        ArrayList<b> arrayListH = h(appEntryAction);
        ArrayList arrayList = new ArrayList();
        if (bVarJ != null) {
            aVarM = bVarJ.m();
            InfluenceType influenceType = InfluenceType.DIRECT;
            if (str == null) {
                str = bVarJ.getF612e();
            }
            zK = k(bVarJ, influenceType, str, null);
        } else {
            zK = false;
            aVarM = null;
        }
        if (zK) {
            S9.a.b("InfluenceManager.attemptSessionUpgrade: channel updated, search for ending direct influences on channels: " + arrayListH);
            Intrinsics.c(aVarM);
            arrayList.add(aVarM);
            for (b bVar : arrayListH) {
                InfluenceType f610c = bVar.getF610c();
                if (f610c != null && f610c.isDirect()) {
                    arrayList.add(bVar.m());
                    bVar.l();
                }
            }
        }
        S9.a.b("InfluenceManager.attemptSessionUpgrade: try UNATTRIBUTED to INDIRECT upgrade");
        for (b bVar2 : arrayListH) {
            InfluenceType f610c2 = bVar2.getF610c();
            if (f610c2 != null && f610c2.isUnattributed()) {
                JSONArray jSONArrayK = bVar2.k();
                if (jSONArrayK.length() > 0 && !appEntryAction.isAppClose()) {
                    com.onesignal.session.internal.influence.a aVarM2 = bVar2.m();
                    if (k(bVar2, InfluenceType.INDIRECT, null, jSONArrayK)) {
                        arrayList.add(aVarM2);
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("InfluenceManager.attemptSessionUpgrade: Trackers after update attempt: ");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(j());
        arrayList2.add(i());
        sb2.append(arrayList2);
        S9.a.b(sb2.toString());
    }

    public final ArrayList h(AppEntryAction appEntryAction) {
        ArrayList arrayList = new ArrayList();
        if (appEntryAction.isAppClose()) {
            return arrayList;
        }
        b bVarJ = appEntryAction.isAppOpen() ? j() : null;
        if (bVarJ != null) {
            arrayList.add(bVarJ);
        }
        arrayList.add(i());
        return arrayList;
    }

    public final b i() {
        d.f613a.getClass();
        a aVar = this.f620c.get(d.f614b);
        Intrinsics.c(aVar);
        return aVar;
    }

    public final b j() {
        d.f613a.getClass();
        a aVar = this.f620c.get(d.f615c);
        Intrinsics.c(aVar);
        return aVar;
    }

    public final boolean k(b bVar, InfluenceType influenceType, String str, JSONArray jSONArray) {
        InfluenceType f610c;
        int i10;
        if (influenceType == bVar.getF610c() && ((f610c = bVar.getF610c()) == null || !f610c.isDirect() || bVar.getF612e() == null || Intrinsics.a(bVar.getF612e(), str))) {
            if (f610c != null && f610c.isIndirect() && bVar.getF611d() != null) {
                JSONArray f611d = bVar.getF611d();
                Intrinsics.c(f611d);
                if (f611d.length() > 0) {
                    i iVar = i.f16544a;
                    JSONArray f611d2 = bVar.getF611d();
                    iVar.getClass();
                    if (f611d2 != null || jSONArray != null) {
                        if (f611d2 != null && jSONArray != null && f611d2.length() == jSONArray.length()) {
                            try {
                                int length = f611d2.length();
                                for (int i11 = 0; i11 < length; i11++) {
                                    int length2 = jSONArray.length();
                                    while (true) {
                                        if (i10 < length2) {
                                            Object obj = f611d2.get(i11);
                                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                            Object objF = i.f(obj);
                                            Object obj2 = jSONArray.get(i10);
                                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                            i10 = objF.equals(i.f(obj2)) ? 0 : i10 + 1;
                                        }
                                    }
                                }
                            } catch (JSONException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                }
            }
            return false;
        }
        S9.a.b(h.b("\n            ChannelTracker changed: " + bVar.d() + "\n            from:\n            influenceType: " + bVar.getF610c() + ", directNotificationId: " + bVar.getF612e() + ", indirectNotificationIds: " + bVar.getF611d() + "\n            to:\n            influenceType: " + influenceType + ", directNotificationId: " + str + ", indirectNotificationIds: " + jSONArray + "\n            "));
        bVar.b(influenceType);
        bVar.c(str);
        bVar.j(jSONArray);
        bVar.i();
        StringBuilder sb2 = new StringBuilder("InfluenceManager.setSessionTracker: Trackers changed to: ");
        ArrayList arrayList = new ArrayList();
        arrayList.add(j());
        arrayList.add(i());
        sb2.append(arrayList);
        S9.a.b(sb2.toString());
        return true;
    }

    @Override // Fb.a
    public final void l() {
        AppEntryAction f25774d = this.f619b.getF25774d();
        ArrayList<b> arrayListH = h(f25774d);
        ArrayList arrayList = new ArrayList();
        S9.a.b("InfluenceManager.restartSessionIfNeeded(entryAction: " + f25774d + "):\n channelTrackers: " + arrayListH);
        for (b bVar : arrayListH) {
            JSONArray jSONArrayK = bVar.k();
            S9.a.b("InfluenceManager.restartSessionIfNeeded: lastIds: " + jSONArrayK);
            com.onesignal.session.internal.influence.a aVarM = bVar.m();
            if (jSONArrayK.length() > 0 ? k(bVar, InfluenceType.INDIRECT, null, jSONArrayK) : k(bVar, InfluenceType.UNATTRIBUTED, null, null)) {
                arrayList.add(aVarM);
            }
        }
    }

    @Override // Fb.a
    public final void n(long j10) {
    }

    @Override // Fb.a
    public final void v() {
        g(this.f619b.getF25774d(), null);
    }
}
