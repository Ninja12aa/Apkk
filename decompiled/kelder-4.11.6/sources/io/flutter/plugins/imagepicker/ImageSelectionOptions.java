package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ImageSelectionOptions {
    public static final Companion Companion = new Companion(null);
    private final Double maxHeight;
    private final Double maxWidth;
    private final long quality;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final ImageSelectionOptions fromList(List<? extends Object> pigeonVar_list) {
            l.f(pigeonVar_list, "pigeonVar_list");
            Double d4 = (Double) pigeonVar_list.get(0);
            Double d6 = (Double) pigeonVar_list.get(1);
            Object obj = pigeonVar_list.get(2);
            l.d(obj, "null cannot be cast to non-null type kotlin.Long");
            return new ImageSelectionOptions(d4, d6, ((Long) obj).longValue());
        }

        private Companion() {
        }
    }

    public ImageSelectionOptions(Double d4, Double d6, long j) {
        this.maxWidth = d4;
        this.maxHeight = d6;
        this.quality = j;
    }

    public static /* synthetic */ ImageSelectionOptions copy$default(ImageSelectionOptions imageSelectionOptions, Double d4, Double d6, long j, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = imageSelectionOptions.maxWidth;
        }
        if ((i5 & 2) != 0) {
            d6 = imageSelectionOptions.maxHeight;
        }
        if ((i5 & 4) != 0) {
            j = imageSelectionOptions.quality;
        }
        return imageSelectionOptions.copy(d4, d6, j);
    }

    public final Double component1() {
        return this.maxWidth;
    }

    public final Double component2() {
        return this.maxHeight;
    }

    public final long component3() {
        return this.quality;
    }

    public final ImageSelectionOptions copy(Double d4, Double d6, long j) {
        return new ImageSelectionOptions(d4, d6, j);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(ImageSelectionOptions.class)) {
            if (this == obj) {
                return true;
            }
            ImageSelectionOptions imageSelectionOptions = (ImageSelectionOptions) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.maxWidth, imageSelectionOptions.maxWidth) && messagesPigeonUtils.deepEquals(this.maxHeight, imageSelectionOptions.maxHeight) && messagesPigeonUtils.deepEquals(Long.valueOf(this.quality), Long.valueOf(imageSelectionOptions.quality))) {
                return true;
            }
        }
        return false;
    }

    public final Double getMaxHeight() {
        return this.maxHeight;
    }

    public final Double getMaxWidth() {
        return this.maxWidth;
    }

    public final long getQuality() {
        return this.quality;
    }

    public int hashCode() {
        int hashCode = ImageSelectionOptions.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.maxWidth)) * 31) + messagesPigeonUtils.deepHash(this.maxHeight)) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.quality));
    }

    public final List<Object> toList() {
        return G4.l.f(this.maxWidth, this.maxHeight, Long.valueOf(this.quality));
    }

    public String toString() {
        Double d4 = this.maxWidth;
        Double d6 = this.maxHeight;
        long j = this.quality;
        StringBuilder sb = new StringBuilder("ImageSelectionOptions(maxWidth=");
        sb.append(d4);
        sb.append(", maxHeight=");
        sb.append(d6);
        sb.append(", quality=");
        return android.support.v4.media.session.a.o(sb, j, ")");
    }

    public /* synthetic */ ImageSelectionOptions(Double d4, Double d6, long j, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : d4, (i5 & 2) != 0 ? null : d6, j);
    }
}
