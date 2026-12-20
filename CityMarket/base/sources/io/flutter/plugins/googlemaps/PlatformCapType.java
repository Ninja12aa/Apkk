package io.flutter.plugins.googlemaps;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCapType;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "BUTT_CAP", "ROUND_CAP", "SQUARE_CAP", "CUSTOM_CAP", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PlatformCapType {
    BUTT_CAP(0),
    ROUND_CAP(1),
    SQUARE_CAP(2),
    CUSTOM_CAP(3);

    private final int raw;
    private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCapType$Companion;", "", "<init>", "()V", "ofRaw", "Lio/flutter/plugins/googlemaps/PlatformCapType;", "raw", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PlatformCapType ofRaw(int raw) {
            for (PlatformCapType platformCapType : PlatformCapType.values()) {
                if (platformCapType.getRaw() == raw) {
                    return platformCapType;
                }
            }
            return null;
        }
    }

    PlatformCapType(int i10) {
        this.raw = i10;
    }

    @NotNull
    public static p092fd.a<PlatformCapType> getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
