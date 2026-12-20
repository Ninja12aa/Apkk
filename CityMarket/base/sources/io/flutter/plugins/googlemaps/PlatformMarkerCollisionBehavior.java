package io.flutter.plugins.googlemaps;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "REQUIRED_DISPLAY", "OPTIONAL_AND_HIDES_LOWER_PRIORITY", "REQUIRED_AND_HIDES_OPTIONAL", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PlatformMarkerCollisionBehavior {
    REQUIRED_DISPLAY(0),
    OPTIONAL_AND_HIDES_LOWER_PRIORITY(1),
    REQUIRED_AND_HIDES_OPTIONAL(2);

    private final int raw;
    private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior$Companion;", "", "<init>", "()V", "ofRaw", "Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior;", "raw", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PlatformMarkerCollisionBehavior ofRaw(int raw) {
            for (PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior : PlatformMarkerCollisionBehavior.values()) {
                if (platformMarkerCollisionBehavior.getRaw() == raw) {
                    return platformMarkerCollisionBehavior;
                }
            }
            return null;
        }
    }

    PlatformMarkerCollisionBehavior(int i10) {
        this.raw = i10;
    }

    @NotNull
    public static p092fd.a<PlatformMarkerCollisionBehavior> getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
