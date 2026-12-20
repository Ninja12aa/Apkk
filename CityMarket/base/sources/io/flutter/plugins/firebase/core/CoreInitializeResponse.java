package io.flutter.plugins.firebase.core;

import androidx.camera.camera2.pipe.internal.j;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAndroidFirebaseCore.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0019\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tHÆ\u0003JH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0006\u0010\u0010R!\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lio/flutter/plugins/firebase/core/CoreInitializeResponse;", "", Constants.NAME, "", "options", "Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;", "isAutomaticDataCollectionEnabled", "", "pluginConstants", "", "<init>", "(Ljava/lang/String;Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;Ljava/lang/Boolean;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getOptions", "()Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPluginConstants", "()Ljava/util/Map;", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;Ljava/lang/Boolean;Ljava/util/Map;)Lio/flutter/plugins/firebase/core/CoreInitializeResponse;", "toString", "Companion", "firebase_core_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CoreInitializeResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Boolean isAutomaticDataCollectionEnabled;

    @NotNull
    private final String name;

    @NotNull
    private final CoreFirebaseOptions options;

    @NotNull
    private final Map<String, Object> pluginConstants;

    /* JADX INFO: compiled from: GeneratedAndroidFirebaseCore.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/firebase/core/CoreInitializeResponse$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/firebase/core/CoreInitializeResponse;", "pigeonVar_list", "", "firebase_core_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CoreInitializeResponse fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.firebase.core.CoreFirebaseOptions");
            Boolean bool = (Boolean) pigeonVar_list.get(2);
            Object obj2 = pigeonVar_list.get(3);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String?, kotlin.Any?>");
            return new CoreInitializeResponse(str, (CoreFirebaseOptions) obj, bool, (Map) obj2);
        }
    }

    public CoreInitializeResponse(@NotNull String name, @NotNull CoreFirebaseOptions options, @Nullable Boolean bool, @NotNull Map<String, ? extends Object> pluginConstants) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pluginConstants, "pluginConstants");
        this.name = name;
        this.options = options;
        this.isAutomaticDataCollectionEnabled = bool;
        this.pluginConstants = pluginConstants;
    }

    public /* synthetic */ CoreInitializeResponse(String str, CoreFirebaseOptions coreFirebaseOptions, Boolean bool, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, coreFirebaseOptions, (i10 & 4) != 0 ? null : bool, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoreInitializeResponse copy$default(CoreInitializeResponse coreInitializeResponse, String str, CoreFirebaseOptions coreFirebaseOptions, Boolean bool, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coreInitializeResponse.name;
        }
        if ((i10 & 2) != 0) {
            coreFirebaseOptions = coreInitializeResponse.options;
        }
        if ((i10 & 4) != 0) {
            bool = coreInitializeResponse.isAutomaticDataCollectionEnabled;
        }
        if ((i10 & 8) != 0) {
            map = coreInitializeResponse.pluginConstants;
        }
        return coreInitializeResponse.copy(str, coreFirebaseOptions, bool, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CoreFirebaseOptions getOptions() {
        return this.options;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsAutomaticDataCollectionEnabled() {
        return this.isAutomaticDataCollectionEnabled;
    }

    @NotNull
    public final Map<String, Object> component4() {
        return this.pluginConstants;
    }

    @NotNull
    public final CoreInitializeResponse copy(@NotNull String name, @NotNull CoreFirebaseOptions options, @Nullable Boolean isAutomaticDataCollectionEnabled, @NotNull Map<String, ? extends Object> pluginConstants) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pluginConstants, "pluginConstants");
        return new CoreInitializeResponse(name, options, isAutomaticDataCollectionEnabled, pluginConstants);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(CoreInitializeResponse.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        CoreInitializeResponse coreInitializeResponse = (CoreInitializeResponse) other;
        GeneratedAndroidFirebaseCorePigeonUtils generatedAndroidFirebaseCorePigeonUtils = GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE;
        return generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.name, coreInitializeResponse.name) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.options, coreInitializeResponse.options) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.isAutomaticDataCollectionEnabled, coreInitializeResponse.isAutomaticDataCollectionEnabled) && generatedAndroidFirebaseCorePigeonUtils.deepEquals(this.pluginConstants, coreInitializeResponse.pluginConstants);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final CoreFirebaseOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final Map<String, Object> getPluginConstants() {
        return this.pluginConstants;
    }

    public int hashCode() {
        int iHashCode = CoreInitializeResponse.class.hashCode() * 31;
        GeneratedAndroidFirebaseCorePigeonUtils generatedAndroidFirebaseCorePigeonUtils = GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.name)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.options)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.isAutomaticDataCollectionEnabled)) * 31) + generatedAndroidFirebaseCorePigeonUtils.deepHash(this.pluginConstants);
    }

    @Nullable
    public final Boolean isAutomaticDataCollectionEnabled() {
        return this.isAutomaticDataCollectionEnabled;
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.name, this.options, this.isAutomaticDataCollectionEnabled, this.pluginConstants);
    }

    @NotNull
    public String toString() {
        return "CoreInitializeResponse(name=" + this.name + ", options=" + this.options + ", isAutomaticDataCollectionEnabled=" + this.isAutomaticDataCollectionEnabled + ", pluginConstants=" + this.pluginConstants + ")";
    }
}
