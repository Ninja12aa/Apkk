package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MediaSelectionOptions {
    public static final Companion Companion = new Companion(null);
    private final ImageSelectionOptions imageSelectionOptions;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final MediaSelectionOptions fromList(List<? extends Object> list) {
            return new MediaSelectionOptions((ImageSelectionOptions) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions"));
        }

        private Companion() {
        }
    }

    public MediaSelectionOptions(ImageSelectionOptions imageSelectionOptions) {
        l.f(imageSelectionOptions, "imageSelectionOptions");
        this.imageSelectionOptions = imageSelectionOptions;
    }

    public static /* synthetic */ MediaSelectionOptions copy$default(MediaSelectionOptions mediaSelectionOptions, ImageSelectionOptions imageSelectionOptions, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            imageSelectionOptions = mediaSelectionOptions.imageSelectionOptions;
        }
        return mediaSelectionOptions.copy(imageSelectionOptions);
    }

    public final ImageSelectionOptions component1() {
        return this.imageSelectionOptions;
    }

    public final MediaSelectionOptions copy(ImageSelectionOptions imageSelectionOptions) {
        l.f(imageSelectionOptions, "imageSelectionOptions");
        return new MediaSelectionOptions(imageSelectionOptions);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(MediaSelectionOptions.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.imageSelectionOptions, ((MediaSelectionOptions) obj).imageSelectionOptions);
    }

    public final ImageSelectionOptions getImageSelectionOptions() {
        return this.imageSelectionOptions;
    }

    public int hashCode() {
        return (MediaSelectionOptions.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.imageSelectionOptions);
    }

    public final List<Object> toList() {
        return G4.l.e(this.imageSelectionOptions);
    }

    public String toString() {
        return "MediaSelectionOptions(imageSelectionOptions=" + this.imageSelectionOptions + ")";
    }
}
