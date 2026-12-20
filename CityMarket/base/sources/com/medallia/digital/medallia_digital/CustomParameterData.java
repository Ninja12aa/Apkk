package com.medallia.digital.medallia_digital;

import androidx.camera.camera2.pipe.internal.j;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomParameterData;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "toList", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomParameterData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String name;

    @NotNull
    private final Object value;

    /* JADX INFO: compiled from: platform_channels.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomParameterData$Companion;", "", "<init>", "()V", "fromList", "Lcom/medallia/digital/medallia_digital/CustomParameterData;", "pigeonVar_list", "", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CustomParameterData fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Any");
            return new CustomParameterData(str, obj);
        }
    }

    public CustomParameterData(@NotNull String name, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
    }

    public static /* synthetic */ CustomParameterData copy$default(CustomParameterData customParameterData, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = customParameterData.name;
        }
        if ((i10 & 2) != 0) {
            obj = customParameterData.value;
        }
        return customParameterData.copy(str, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    @NotNull
    public final CustomParameterData copy(@NotNull String name, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new CustomParameterData(name, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomParameterData)) {
            return false;
        }
        CustomParameterData customParameterData = (CustomParameterData) other;
        return Intrinsics.a(this.name, customParameterData.name) && Intrinsics.a(this.value, customParameterData.value);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.name, this.value);
    }

    @NotNull
    public String toString() {
        return "CustomParameterData(name=" + this.name + ", value=" + this.value + ")";
    }
}
