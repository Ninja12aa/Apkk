package p192m2;

import android.app.Application;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083f3.d;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: EmarsysConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019¨\u0006,"}, d2 = {"Lcom/emarsys/config/EmarsysConfig;", "", "application", "Landroid/app/Application;", "applicationCode", "", "merchantId", "experimentalFeatures", "", "Lcom/emarsys/core/api/experimental/FlipperFeature;", "automaticPushTokenSendingEnabled", "", "sharedPackageNames", "sharedSecret", "verboseConsoleLoggingEnabled", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Z)V", "getApplication", "()Landroid/app/Application;", "getApplicationCode", "()Ljava/lang/String;", "getMerchantId", "getExperimentalFeatures", "()Ljava/util/List;", "getAutomaticPushTokenSendingEnabled", "()Z", "getSharedPackageNames", "getSharedSecret", "getVerboseConsoleLoggingEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Builder", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f33201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f33203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<p272r2.a> f33204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final List<String> f33206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f33207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f33208h;

    /* JADX INFO: compiled from: EmarsysConfig.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007J\u001f\u0010\u0016\u001a\u00020\u00002\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0017\"\u00020\u000b¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0000J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007J\u0014\u0010\u000f\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u0006\u0010\u001a\u001a\u00020\u0000J\u0006\u0010\u001b\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/emarsys/config/EmarsysConfig$Builder;", "", "<init>", "()V", "application", "Landroid/app/Application;", "applicationCode", "", "merchantId", "experimentalFeatures", "", "Lcom/emarsys/core/api/experimental/FlipperFeature;", "automaticPushTokenSending", "", "sharedSecret", "sharedPackageNames", "verboseConsoleLoggingEnabled", "from", "baseConfig", "Lcom/emarsys/config/EmarsysConfig;", "mobileEngageApplicationCode", "predictMerchantId", "enableExperimentalFeatures", "", "([Lcom/emarsys/core/api/experimental/FlipperFeature;)Lcom/emarsys/config/EmarsysConfig$Builder;", "disableAutomaticPushTokenSending", "enableVerboseConsoleLogging", "build", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Application f33209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f33210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f33211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public List<? extends p272r2.a> f33212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33213e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public String f33214f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public List<String> f33215g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33216h;

        @NotNull
        public final k a() {
            List<? extends p272r2.a> list = this.f33212d;
            if (list == null) {
                list = EmptyList.f31207a;
            }
            List<? extends p272r2.a> list2 = list;
            this.f33212d = list2;
            Application application = this.f33209a;
            if (application == null) {
                Intrinsics.l("application");
                throw null;
            }
            String str = this.f33210b;
            String str2 = this.f33211c;
            Intrinsics.c(list2);
            return new k(application, str, str2, list2, this.f33213e, this.f33215g, this.f33214f, this.f33216h);
        }

        @NotNull
        public final void b(@NotNull String sharedSecret) {
            Intrinsics.checkNotNullParameter(sharedSecret, "sharedSecret");
            if (sharedSecret.length() != 0) {
                this.f33214f = sharedSecret;
            } else {
                d.a.c(d.f27256h, new p098g3.k(a.class, "sharedSecret", C1443e.r("sharedSecret", sharedSecret), C1443e.r("message", "Shared secret is empty, it will be set to null.")));
                this.f33214f = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull Application application, @Nullable String str, @Nullable String str2, @NotNull List<? extends p272r2.a> experimentalFeatures, boolean z10, @Nullable List<String> list, @Nullable String str3, boolean z11) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(experimentalFeatures, "experimentalFeatures");
        this.f33201a = application;
        this.f33202b = str;
        this.f33203c = str2;
        this.f33204d = experimentalFeatures;
        this.f33205e = z10;
        this.f33206f = list;
        this.f33207g = str3;
        this.f33208h = z11;
    }

    public k(Application application, String str, String str2, List list, boolean z10, List list2, String str3, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? EmptyList.f31207a : list, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? null : list2, (i10 & 64) == 0 ? str3 : null, (i10 & 128) != 0 ? false : z11);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof k)) {
            return false;
        }
        k kVar = (k) other;
        return Intrinsics.a(this.f33201a, kVar.f33201a) && Intrinsics.a(this.f33202b, kVar.f33202b) && Intrinsics.a(this.f33203c, kVar.f33203c) && Intrinsics.a(this.f33204d, kVar.f33204d) && this.f33205e == kVar.f33205e && Intrinsics.a(this.f33206f, kVar.f33206f) && Intrinsics.a(this.f33207g, kVar.f33207g) && this.f33208h == kVar.f33208h;
    }

    public final int hashCode() {
        int iHashCode = this.f33201a.hashCode() * 31;
        String str = this.f33202b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33203c;
        int iF = h.f(Dc.a.h((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f33204d), 31, this.f33205e);
        List<String> list = this.f33206f;
        int iHashCode3 = (iF + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f33207g;
        return Boolean.hashCode(this.f33208h) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "EmarsysConfig(application=" + this.f33201a + ", applicationCode=" + this.f33202b + ", merchantId=" + this.f33203c + ", experimentalFeatures=" + this.f33204d + ", automaticPushTokenSendingEnabled=" + this.f33205e + ", sharedPackageNames=" + this.f33206f + ", sharedSecret=" + this.f33207g + ", verboseConsoleLoggingEnabled=" + this.f33208h + ")";
    }
}
