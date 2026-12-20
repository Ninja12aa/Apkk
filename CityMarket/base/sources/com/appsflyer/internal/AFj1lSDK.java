package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1lSDK {

    @NotNull
    final Intent getMediationNetwork;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1lSDK$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "getCurrencyIso4217Code", "()Ljava/lang/String;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function0<String> {
        private /* synthetic */ String $getMonetizationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(0);
            this.$getMonetizationNetwork = str;
        }

        @Override // p174kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return AFj1lSDK.this.getMediationNetwork.getStringExtra(this.$getMonetizationNetwork);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1lSDK$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "getRevenue", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function0<Boolean> {
        private /* synthetic */ String $AFAdRevenueData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str) {
            super(0);
            this.$AFAdRevenueData = str;
        }

        @Override // p174kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AFj1lSDK.this.getMediationNetwork.hasExtra(this.$AFAdRevenueData));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1lSDK$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/os/Parcelable;", "T", "J_", "()Landroid/os/Parcelable;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass3<T> extends Lambda implements Function0<T> {
        private /* synthetic */ String $getMediationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str) {
            super(0);
            this.$getMediationNetwork = str;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // p174kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: J_, reason: merged with bridge method [inline-methods] */
        public final Parcelable invoke() {
            return AFj1lSDK.this.getMediationNetwork.getParcelableExtra(this.$getMediationNetwork);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1lSDK$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/Intent;", "K_", "()Landroid/content/Intent;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass4 extends Lambda implements Function0<Intent> {
        private /* synthetic */ long $getMonetizationNetwork;
        private /* synthetic */ String $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, long j10) {
            super(0);
            this.$getRevenue = str;
            this.$getMonetizationNetwork = j10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: K_, reason: merged with bridge method [inline-methods] */
        public final Intent invoke() {
            return AFj1lSDK.this.getMediationNetwork.putExtra(this.$getRevenue, this.$getMonetizationNetwork);
        }
    }

    public AFj1lSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.getMediationNetwork = intent;
    }

    private final <T> T getMediationNetwork(Function0<? extends T> function0, String str, T t10, boolean z10) {
        T tInvoke;
        Object objA;
        synchronized (this.getMediationNetwork) {
            try {
                Result.a aVar = Result.f10350b;
                tInvoke = function0.invoke();
            } catch (Throwable th) {
                Result.a aVar2 = Result.f10350b;
                tInvoke = (T) q.a(th);
            }
            K k10 = J.f31221a;
            p174kotlin.reflect.c[] cVarArr = {k10.b(ConcurrentModificationException.class), k10.b(ArrayIndexOutOfBoundsException.class)};
            Throwable thB = Result.b(tInvoke);
            if (thB != null) {
                try {
                    if (!C2978n.q(cVarArr, k10.b(thB.getClass()))) {
                        throw thB;
                    }
                    if (z10) {
                        objA = getMediationNetwork(function0, str, t10, false);
                    } else {
                        AFLogger.afErrorLog(str, thB, false, false);
                        objA = t10;
                    }
                    tInvoke = objA;
                } catch (Throwable th2) {
                    Result.a aVar3 = Result.f10350b;
                    objA = q.a(th2);
                }
            }
            Throwable thB2 = Result.b(tInvoke);
            if (thB2 == null) {
                t10 = (T) tInvoke;
            } else {
                AFLogger.afErrorLog(str, thB2, false, false);
            }
        }
        return t10;
    }

    public final boolean AFAdRevenueData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) getMediationNetwork(new AnonymousClass2(str), android.support.v4.media.session.c.k("Error while trying to check presence of ", str, " extra from intent"), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Nullable
    public final <T extends Parcelable> T H_(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) getMediationNetwork(new AnonymousClass3(str), android.support.v4.media.session.c.k("Error while trying to read ", str, " extra from intent"), null, true);
    }

    @Nullable
    public final Intent I_(@NotNull String str, long j10) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) getMediationNetwork(new AnonymousClass4(str, j10), android.support.v4.media.session.c.k("Error while trying to write ", str, " extra to intent"), null, true);
    }

    @Nullable
    public final String getCurrencyIso4217Code(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) getMediationNetwork(new AnonymousClass1(str), android.support.v4.media.session.c.k("Error while trying to read ", str, " extra from intent"), null, true);
    }
}
