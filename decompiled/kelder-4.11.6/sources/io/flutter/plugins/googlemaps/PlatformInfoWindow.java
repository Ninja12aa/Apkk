package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformInfoWindow {
    public static final Companion Companion = new Companion(null);
    private final PlatformDoublePair anchor;
    private final String snippet;
    private final String title;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformInfoWindow fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
            String str = (String) pigeonVar_list.get(0);
            String str2 = (String) pigeonVar_list.get(1);
            Object obj = pigeonVar_list.get(2);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
            return new PlatformInfoWindow(str, str2, (PlatformDoublePair) obj);
        }

        private Companion() {
        }
    }

    public PlatformInfoWindow(String str, String str2, PlatformDoublePair anchor) {
        kotlin.jvm.internal.l.f(anchor, "anchor");
        this.title = str;
        this.snippet = str2;
        this.anchor = anchor;
    }

    public static /* synthetic */ PlatformInfoWindow copy$default(PlatformInfoWindow platformInfoWindow, String str, String str2, PlatformDoublePair platformDoublePair, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformInfoWindow.title;
        }
        if ((i5 & 2) != 0) {
            str2 = platformInfoWindow.snippet;
        }
        if ((i5 & 4) != 0) {
            platformDoublePair = platformInfoWindow.anchor;
        }
        return platformInfoWindow.copy(str, str2, platformDoublePair);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.snippet;
    }

    public final PlatformDoublePair component3() {
        return this.anchor;
    }

    public final PlatformInfoWindow copy(String str, String str2, PlatformDoublePair anchor) {
        kotlin.jvm.internal.l.f(anchor, "anchor");
        return new PlatformInfoWindow(str, str2, anchor);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformInfoWindow.class)) {
            if (this == obj) {
                return true;
            }
            PlatformInfoWindow platformInfoWindow = (PlatformInfoWindow) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.title, platformInfoWindow.title) && messagesPigeonUtils.deepEquals(this.snippet, platformInfoWindow.snippet) && messagesPigeonUtils.deepEquals(this.anchor, platformInfoWindow.anchor)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    public final String getSnippet() {
        return this.snippet;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = PlatformInfoWindow.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.title)) * 31) + messagesPigeonUtils.deepHash(this.snippet)) * 31) + messagesPigeonUtils.deepHash(this.anchor);
    }

    public final List<Object> toList() {
        return G4.l.f(this.title, this.snippet, this.anchor);
    }

    public String toString() {
        return "PlatformInfoWindow(title=" + this.title + ", snippet=" + this.snippet + ", anchor=" + this.anchor + ")";
    }

    public /* synthetic */ PlatformInfoWindow(String str, String str2, PlatformDoublePair platformDoublePair, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? null : str2, platformDoublePair);
    }
}
