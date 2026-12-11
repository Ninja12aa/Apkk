package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class VideoSelectionOptions {
    public static final Companion Companion = new Companion(null);
    private final Long maxDurationSeconds;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final VideoSelectionOptions fromList(List<? extends Object> pigeonVar_list) {
            l.f(pigeonVar_list, "pigeonVar_list");
            return new VideoSelectionOptions((Long) pigeonVar_list.get(0));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoSelectionOptions() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VideoSelectionOptions copy$default(VideoSelectionOptions videoSelectionOptions, Long l6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            l6 = videoSelectionOptions.maxDurationSeconds;
        }
        return videoSelectionOptions.copy(l6);
    }

    public final Long component1() {
        return this.maxDurationSeconds;
    }

    public final VideoSelectionOptions copy(Long l6) {
        return new VideoSelectionOptions(l6);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(VideoSelectionOptions.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.maxDurationSeconds, ((VideoSelectionOptions) obj).maxDurationSeconds);
    }

    public final Long getMaxDurationSeconds() {
        return this.maxDurationSeconds;
    }

    public int hashCode() {
        return (VideoSelectionOptions.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.maxDurationSeconds);
    }

    public final List<Object> toList() {
        return G4.l.e(this.maxDurationSeconds);
    }

    public String toString() {
        return "VideoSelectionOptions(maxDurationSeconds=" + this.maxDurationSeconds + ")";
    }

    public VideoSelectionOptions(Long l6) {
        this.maxDurationSeconds = l6;
    }

    public /* synthetic */ VideoSelectionOptions(Long l6, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : l6);
    }
}
