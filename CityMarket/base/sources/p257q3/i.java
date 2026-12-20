package p257q3;

import A3.b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p241p3.a;

/* JADX INFO: compiled from: NotificationSettingsCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00072>\u0010\n\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\u000bj\u0002`\u0011H\u0016J\u0018\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007*\u00020\u0013H\u0002J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/config/NotificationSettingsCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "<init>", "()V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "toNotificationSettingsMap", "Lcom/emarsys/core/api/notification/NotificationSettings;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class i implements a {
    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        p288s2.b bVarH = c.b().h();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("areNotificationsEnabled", Boolean.valueOf(bVarH.c()));
        linkedHashMap.put("importance", Integer.valueOf(bVarH.b()));
        ArrayList<p288s2.a> arrayListA = bVarH.a();
        ArrayList arrayList = new ArrayList(q.m(arrayListA, 10));
        for (p288s2.a aVar : arrayListA) {
            arrayList.add(I.h(new Pair("channelId", aVar.f35753a), new Pair("importance", Integer.valueOf(aVar.f35754b)), new Pair("isCanBypassDnd", Boolean.valueOf(aVar.f35755c)), new Pair("isCanShowBadge", Boolean.valueOf(aVar.f35756d)), new Pair("isShouldVibrate", Boolean.valueOf(aVar.f35757e)), new Pair("isShouldShowLights", Boolean.valueOf(aVar.f35758f))));
        }
        linkedHashMap.put("channelSettings", arrayList);
        resultCallback.invoke(H.d(new Pair("android", I.o(linkedHashMap))), null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return i.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return i.class.hashCode();
    }
}
