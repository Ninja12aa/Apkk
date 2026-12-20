package Tb;

import com.appsflyer.AdRevenueScheme;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginProfileApplier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LTb/e;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f8069a = new e();

    /* JADX INFO: compiled from: LoginProfileApplier.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f8071b;

        static {
            int[] iArr = new int[SubscriptionObjectType.values().length];
            try {
                iArr[SubscriptionObjectType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubscriptionObjectType.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8070a = iArr;
            int[] iArr2 = new int[SubscriptionType.values().length];
            try {
                iArr2[SubscriptionType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SubscriptionType.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f8071b = iArr2;
        }
    }

    private e() {
    }

    public static void a(@NotNull Yb.d model, boolean z10) {
        Intrinsics.checkNotNullParameter(model, "model");
        SubscriptionStatus subscriptionStatus = z10 ? SubscriptionStatus.SUBSCRIBED : SubscriptionStatus.UNSUBSCRIBE;
        model.a0("status", subscriptionStatus != null ? subscriptionStatus.toString() : null, "HYDRATE", false);
        p136i9.g.V(model, "optedIn", z10, "HYDRATE", false, 8);
    }

    public static void b(@NotNull Sb.f op, @NotNull Jb.a response, @NotNull Pb.b identityModelStore, @NotNull Wb.b propertiesModelStore) {
        Map mapN;
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(identityModelStore, "identityModelStore");
        Intrinsics.checkNotNullParameter(propertiesModelStore, "propertiesModelStore");
        Pb.a aVarF = identityModelStore.f();
        for (Map.Entry entry : I.j(op.getAliases$com_onesignal_core(), response.f3856a).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!Sb.g.b(str)) {
                p136i9.g.f0(aVarF, str, str2, "HYDRATE", 8);
            }
        }
        Wb.a aVarF2 = propertiesModelStore.f();
        Jb.f fVar = response.f3857b;
        String str3 = fVar.f3865b;
        if (str3 != null) {
            p136i9.g.f0(aVarF2, "language", str3, "HYDRATE", 8);
        }
        String str4 = fVar.f3867d;
        if (str4 != null) {
            p136i9.g.f0(aVarF2, AdRevenueScheme.COUNTRY, str4, "HYDRATE", 8);
        }
        Map mapF = fVar.f3864a;
        if (mapF == null) {
            mapF = I.f();
        }
        ArrayList pairs = new ArrayList();
        for (Map.Entry entry2 : mapF.entrySet()) {
            String str5 = (String) entry2.getKey();
            String str6 = (String) entry2.getValue();
            Pair pair = str6 != null ? new Pair(str5, str6) : null;
            if (pair != null) {
                pairs.add(pair);
            }
        }
        p136i9.f<String> tags = aVarF2.getTags();
        Map<String, String> tags$com_onesignal_core = op.getTags$com_onesignal_core();
        Intrinsics.checkNotNullParameter(tags$com_onesignal_core, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        if (tags$com_onesignal_core.isEmpty()) {
            mapN = I.n(pairs);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(tags$com_onesignal_core);
            I.m(linkedHashMap, pairs);
            mapN = linkedHashMap;
        }
        for (Map.Entry entry3 : mapN.entrySet()) {
            p136i9.g.f0(tags, (String) entry3.getKey(), (String) entry3.getValue(), "HYDRATE", 8);
        }
    }

    public static boolean c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.a(key, "__profile_email") || Intrinsics.a(key, "__profile_sms");
    }

    public static void d(@NotNull Jb.h backend, @Nullable String str, @NotNull Yb.e subscriptionsModelStore, @Nullable Boolean bool) throws NoSuchAlgorithmException {
        Object next;
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(subscriptionsModelStore, "subscriptionsModelStore");
        String str2 = backend.f3875c;
        if (str2 != null) {
            str = str2;
        }
        SubscriptionType subscriptionTypeE = e(backend.f3874b);
        String str3 = backend.f3873a;
        if (str3 == null || str == null || subscriptionTypeE == null) {
            return;
        }
        boolean z10 = subscriptionTypeE == SubscriptionType.EMAIL;
        p041c9.l.f16550a.getClass();
        String strA = p041c9.l.a(str);
        Iterator it = subscriptionsModelStore.u().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Yb.d dVar = (Yb.d) next;
            if (dVar.getType() == subscriptionTypeE && (p174kotlin.text.n.j(dVar.getAddress(), str, z10) || Intrinsics.a(dVar.getAddress(), strA))) {
                break;
            }
        }
        Yb.d dVar2 = (Yb.d) next;
        if (dVar2 != null) {
            p136i9.g.f0(dVar2, "id", str3, "HYDRATE", 8);
            if (bool != null) {
                a(dVar2, bool.booleanValue());
                return;
            }
            return;
        }
        Yb.d dVar3 = new Yb.d();
        dVar3.W(str3);
        dVar3.o0(subscriptionTypeE);
        dVar3.h0(str);
        a(dVar3, bool != null ? bool.booleanValue() : true);
        subscriptionsModelStore.F(dVar3, "HYDRATE");
    }

    @Nullable
    public static SubscriptionType e(@Nullable SubscriptionObjectType subscriptionObjectType) {
        int i10 = subscriptionObjectType == null ? -1 : a.f8070a[subscriptionObjectType.ordinal()];
        if (i10 == 1) {
            return SubscriptionType.EMAIL;
        }
        if (i10 != 2) {
            return null;
        }
        return SubscriptionType.SMS;
    }
}
