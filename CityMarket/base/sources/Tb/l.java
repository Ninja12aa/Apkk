package Tb;

import com.onesignal.user.internal.backend.SubscriptionObjectType;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    @Nullable
    public static final Jb.h a(@NotNull LinkedHashSet remaining, @NotNull String localId, @NotNull Jb.h local) throws NoSuchAlgorithmException {
        Jb.h hVar;
        Object next;
        Jb.h hVar2;
        String str;
        Object next2;
        Intrinsics.checkNotNullParameter(remaining, "remaining");
        Intrinsics.checkNotNullParameter(localId, "localId");
        Intrinsics.checkNotNullParameter(local, "local");
        Iterator it = remaining.iterator();
        do {
            hVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((Jb.h) next).f3873a, localId));
        Jb.h hVar3 = (Jb.h) next;
        if (hVar3 != null) {
            return hVar3;
        }
        String str2 = local.f3875c;
        SubscriptionObjectType subscriptionObjectType = local.f3874b;
        if (str2 == null || StringsKt.G(str2)) {
            hVar2 = null;
        } else {
            boolean z10 = subscriptionObjectType == SubscriptionObjectType.EMAIL;
            p041c9.l.f16550a.getClass();
            String strA = p041c9.l.a(str2);
            Iterator it2 = remaining.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                String str3 = ((Jb.h) next2).f3875c;
                if (str3 != null && !StringsKt.G(str3) && (p174kotlin.text.n.j(str3, str2, z10) || str3.equals(strA))) {
                    break;
                }
            }
            hVar2 = (Jb.h) next2;
        }
        if (hVar2 != null) {
            return hVar2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : remaining) {
            if (((Jb.h) obj).f3874b == subscriptionObjectType) {
                arrayList.add(obj);
            }
        }
        if (subscriptionObjectType == SubscriptionObjectType.EMAIL || subscriptionObjectType == SubscriptionObjectType.SMS) {
            Jb.h hVar4 = (Jb.h) CollectionsKt.b0(arrayList);
            if (hVar4 != null && ((str = hVar4.f3875c) == null || StringsKt.G(str))) {
                hVar = hVar4;
            }
        } else {
            hVar = (Jb.h) CollectionsKt.firstOrNull(arrayList);
        }
        return hVar;
    }
}
