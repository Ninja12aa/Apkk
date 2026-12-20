package io.flutter.plugins.firebase.core;

import B.l;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.List;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAndroidFirebaseCore.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 92\u00020\u0001:\u00019B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010'\u001a\u00020(H\u0096\u0080\u0004J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J©\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006:"}, d2 = {"Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;", "", "apiKey", "", "appId", "messagingSenderId", "projectId", "authDomain", "databaseURL", "storageBucket", "measurementId", "trackingId", "deepLinkURLScheme", "androidClientId", "iosClientId", "iosBundleId", "appGroupId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getAppId", "getMessagingSenderId", "getProjectId", "getAuthDomain", "getDatabaseURL", "getStorageBucket", "getMeasurementId", "getTrackingId", "getDeepLinkURLScheme", "getAndroidClientId", "getIosClientId", "getIosBundleId", "getAppGroupId", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "toString", "Companion", "firebase_core_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CoreFirebaseOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String androidClientId;

    @NotNull
    private final String apiKey;

    @Nullable
    private final String appGroupId;

    @NotNull
    private final String appId;

    @Nullable
    private final String authDomain;

    @Nullable
    private final String databaseURL;

    @Nullable
    private final String deepLinkURLScheme;

    @Nullable
    private final String iosBundleId;

    @Nullable
    private final String iosClientId;

    @Nullable
    private final String measurementId;

    @NotNull
    private final String messagingSenderId;

    @NotNull
    private final String projectId;

    @Nullable
    private final String storageBucket;

    @Nullable
    private final String trackingId;

    /* JADX INFO: compiled from: GeneratedAndroidFirebaseCore.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/firebase/core/CoreFirebaseOptions$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;", "pigeonVar_list", "", "firebase_core_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CoreFirebaseOptions fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj2;
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            return new CoreFirebaseOptions(str, str2, str3, (String) obj3, (String) pigeonVar_list.get(4), (String) pigeonVar_list.get(5), (String) pigeonVar_list.get(6), (String) pigeonVar_list.get(7), (String) pigeonVar_list.get(8), (String) pigeonVar_list.get(9), (String) pigeonVar_list.get(10), (String) pigeonVar_list.get(11), (String) pigeonVar_list.get(12), (String) pigeonVar_list.get(13));
        }
    }

    public CoreFirebaseOptions(@NotNull String apiKey, @NotNull String appId, @NotNull String messagingSenderId, @NotNull String projectId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(messagingSenderId, "messagingSenderId");
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        this.apiKey = apiKey;
        this.appId = appId;
        this.messagingSenderId = messagingSenderId;
        this.projectId = projectId;
        this.authDomain = str;
        this.databaseURL = str2;
        this.storageBucket = str3;
        this.measurementId = str4;
        this.trackingId = str5;
        this.deepLinkURLScheme = str6;
        this.androidClientId = str7;
        this.iosClientId = str8;
        this.iosBundleId = str9;
        this.appGroupId = str10;
    }

    public /* synthetic */ CoreFirebaseOptions(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) != 0 ? null : str10, (i10 & 1024) != 0 ? null : str11, (i10 & 2048) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & Segment.SIZE) != 0 ? null : str14);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeepLinkURLScheme() {
        return this.deepLinkURLScheme;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAndroidClientId() {
        return this.androidClientId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIosClientId() {
        return this.iosClientId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIosBundleId() {
        return this.iosBundleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAppGroupId() {
        return this.appGroupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessagingSenderId() {
        return this.messagingSenderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuthDomain() {
        return this.authDomain;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDatabaseURL() {
        return this.databaseURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStorageBucket() {
        return this.storageBucket;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMeasurementId() {
        return this.measurementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    @NotNull
    public final CoreFirebaseOptions copy(@NotNull String apiKey, @NotNull String appId, @NotNull String messagingSenderId, @NotNull String projectId, @Nullable String authDomain, @Nullable String databaseURL, @Nullable String storageBucket, @Nullable String measurementId, @Nullable String trackingId, @Nullable String deepLinkURLScheme, @Nullable String androidClientId, @Nullable String iosClientId, @Nullable String iosBundleId, @Nullable String appGroupId) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(messagingSenderId, "messagingSenderId");
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        return new CoreFirebaseOptions(apiKey, appId, messagingSenderId, projectId, authDomain, databaseURL, storageBucket, measurementId, trackingId, deepLinkURLScheme, androidClientId, iosClientId, iosBundleId, appGroupId);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(CoreFirebaseOptions.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        CoreFirebaseOptions coreFirebaseOptions = (CoreFirebaseOptions) other;
        GeneratedAndroidFirebaseCorePigeonUtils generatedAndroidFirebaseCorePigeonUtils = GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE;
        return generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.apiKey, coreFirebaseOptions.apiKey) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.appId, coreFirebaseOptions.appId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.messagingSenderId, coreFirebaseOptions.messagingSenderId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.projectId, coreFirebaseOptions.projectId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.authDomain, coreFirebaseOptions.authDomain) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.databaseURL, coreFirebaseOptions.databaseURL) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.storageBucket, coreFirebaseOptions.storageBucket) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.measurementId, coreFirebaseOptions.measurementId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.trackingId, coreFirebaseOptions.trackingId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.deepLinkURLScheme, coreFirebaseOptions.deepLinkURLScheme) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.androidClientId, coreFirebaseOptions.androidClientId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.iosClientId, coreFirebaseOptions.iosClientId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.iosBundleId, coreFirebaseOptions.iosBundleId) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.appGroupId, coreFirebaseOptions.appGroupId);
    }

    @Nullable
    public final String getAndroidClientId() {
        return this.androidClientId;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    @Nullable
    public final String getAppGroupId() {
        return this.appGroupId;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getAuthDomain() {
        return this.authDomain;
    }

    @Nullable
    public final String getDatabaseURL() {
        return this.databaseURL;
    }

    @Nullable
    public final String getDeepLinkURLScheme() {
        return this.deepLinkURLScheme;
    }

    @Nullable
    public final String getIosBundleId() {
        return this.iosBundleId;
    }

    @Nullable
    public final String getIosClientId() {
        return this.iosClientId;
    }

    @Nullable
    public final String getMeasurementId() {
        return this.measurementId;
    }

    @NotNull
    public final String getMessagingSenderId() {
        return this.messagingSenderId;
    }

    @NotNull
    public final String getProjectId() {
        return this.projectId;
    }

    @Nullable
    public final String getStorageBucket() {
        return this.storageBucket;
    }

    @Nullable
    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        int iHashCode = CoreFirebaseOptions.class.hashCode() * 31;
        GeneratedAndroidFirebaseCorePigeonUtils generatedAndroidFirebaseCorePigeonUtils = GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((((iHashCode + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.apiKey)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.appId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.messagingSenderId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.projectId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.authDomain)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.databaseURL)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.storageBucket)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.measurementId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.trackingId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.deepLinkURLScheme)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.androidClientId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.iosClientId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.iosBundleId)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.appGroupId);
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.apiKey, this.appId, this.messagingSenderId, this.projectId, this.authDomain, this.databaseURL, this.storageBucket, this.measurementId, this.trackingId, this.deepLinkURLScheme, this.androidClientId, this.iosClientId, this.iosBundleId, this.appGroupId);
    }

    @NotNull
    public String toString() {
        String str = this.apiKey;
        String str2 = this.appId;
        String str3 = this.messagingSenderId;
        String str4 = this.projectId;
        String str5 = this.authDomain;
        String str6 = this.databaseURL;
        String str7 = this.storageBucket;
        String str8 = this.measurementId;
        String str9 = this.trackingId;
        String str10 = this.deepLinkURLScheme;
        String str11 = this.androidClientId;
        String str12 = this.iosClientId;
        String str13 = this.iosBundleId;
        String str14 = this.appGroupId;
        StringBuilder sbM = l.m("CoreFirebaseOptions(apiKey=", str, ", appId=", str2, ", messagingSenderId=");
        Dc.a.q(sbM, str3, ", projectId=", str4, ", authDomain=");
        Dc.a.q(sbM, str5, ", databaseURL=", str6, ", storageBucket=");
        Dc.a.q(sbM, str7, ", measurementId=", str8, ", trackingId=");
        Dc.a.q(sbM, str9, ", deepLinkURLScheme=", str10, ", androidClientId=");
        Dc.a.q(sbM, str11, ", iosClientId=", str12, ", iosBundleId=");
        return C1443e.o(sbM, str13, ", appGroupId=", str14, ")");
    }
}
