package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformInfoWindow;", "", "title", "", "snippet", "anchor", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformDoublePair;)V", "getTitle", "()Ljava/lang/String;", "getSnippet", "getAnchor", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformInfoWindow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformDoublePair anchor;

    @Nullable
    private final String snippet;

    @Nullable
    private final String title;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformInfoWindow$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformInfoWindow;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformInfoWindow fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            String str = (String) pigeonVar_list.get(0);
            String str2 = (String) pigeonVar_list.get(1);
            Object obj = pigeonVar_list.get(2);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
            return new PlatformInfoWindow(str, str2, (PlatformDoublePair) obj);
        }
    }

    public PlatformInfoWindow(@Nullable String str, @Nullable String str2, @NotNull PlatformDoublePair anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.title = str;
        this.snippet = str2;
        this.anchor = anchor;
    }

    public /* synthetic */ PlatformInfoWindow(String str, String str2, PlatformDoublePair platformDoublePair, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, platformDoublePair);
    }

    public static /* synthetic */ PlatformInfoWindow copy$default(PlatformInfoWindow platformInfoWindow, String str, String str2, PlatformDoublePair platformDoublePair, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = platformInfoWindow.title;
        }
        if ((i10 & 2) != 0) {
            str2 = platformInfoWindow.snippet;
        }
        if ((i10 & 4) != 0) {
            platformDoublePair = platformInfoWindow.anchor;
        }
        return platformInfoWindow.copy(str, str2, platformDoublePair);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSnippet() {
        return this.snippet;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    @NotNull
    public final PlatformInfoWindow copy(@Nullable String title, @Nullable String snippet, @NotNull PlatformDoublePair anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return new PlatformInfoWindow(title, snippet, anchor);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformInfoWindow.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformInfoWindow platformInfoWindow = (PlatformInfoWindow) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.title, platformInfoWindow.title) && messagesPigeonUtils.deepEquals(this.snippet, platformInfoWindow.snippet) && messagesPigeonUtils.deepEquals(this.anchor, platformInfoWindow.anchor);
    }

    @NotNull
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    @Nullable
    public final String getSnippet() {
        return this.snippet;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = PlatformInfoWindow.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(this.title)) * 31) + messagesPigeonUtils.deepHash(this.snippet)) * 31) + messagesPigeonUtils.deepHash(this.anchor);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.title, this.snippet, this.anchor);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.snippet;
        PlatformDoublePair platformDoublePair = this.anchor;
        StringBuilder sbM = B.l.m("PlatformInfoWindow(title=", str, ", snippet=", str2, ", anchor=");
        sbM.append(platformDoublePair);
        sbM.append(")");
        return sbM.toString();
    }
}
