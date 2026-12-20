package com.medallia.digital.medallia_digital;

import androidx.camera.camera2.pipe.internal.j;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nJ\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomParametersData;", "", Constants.PARAMETERS, "", "", "<init>", "(Ljava/util/Map;)V", "getParameters", "()Ljava/util/Map;", "toList", "", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomParametersData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<String, Object> parameters;

    /* JADX INFO: compiled from: platform_channels.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomParametersData$Companion;", "", "<init>", "()V", "fromList", "Lcom/medallia/digital/medallia_digital/CustomParametersData;", "pigeonVar_list", "", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CustomParametersData fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new CustomParametersData((Map) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>"));
        }
    }

    public CustomParametersData(@NotNull Map<String, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomParametersData copy$default(CustomParametersData customParametersData, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = customParametersData.parameters;
        }
        return customParametersData.copy(map);
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.parameters;
    }

    @NotNull
    public final CustomParametersData copy(@NotNull Map<String, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new CustomParametersData(parameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomParametersData) && Intrinsics.a(this.parameters, ((CustomParametersData) other).parameters);
    }

    @NotNull
    public final Map<String, Object> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        return this.parameters.hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return C2979o.c(this.parameters);
    }

    @NotNull
    public String toString() {
        return "CustomParametersData(parameters=" + this.parameters + ")";
    }
}
