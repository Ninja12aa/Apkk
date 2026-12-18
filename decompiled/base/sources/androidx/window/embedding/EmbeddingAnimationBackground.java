package androidx.window.embedding;

import android.graphics.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: EmbeddingAnimationBackground.kt */
/* loaded from: classes.dex */
public abstract class EmbeddingAnimationBackground {
    public static final Companion Companion = new Companion(null);
    public static final EmbeddingAnimationBackground DEFAULT = new DefaultBackground();

    public /* synthetic */ EmbeddingAnimationBackground(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final ColorBackground createColorBackground(int i) {
        return Companion.createColorBackground(i);
    }

    private EmbeddingAnimationBackground() {
    }

    /* compiled from: EmbeddingAnimationBackground.kt */
    /* loaded from: classes.dex */
    public static final class ColorBackground extends EmbeddingAnimationBackground {
        private final int color;

        public final int getColor() {
            return this.color;
        }

        public ColorBackground(int i) {
            super(null);
            this.color = i;
            if (Color.alpha(i) != 255) {
                throw new IllegalArgumentException("Background color must be opaque");
            }
        }

        public String toString() {
            return "ColorBackground{color:" + Integer.toHexString(this.color) + '}';
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof ColorBackground) && this.color == ((ColorBackground) obj).color;
        }

        public int hashCode() {
            return Integer.hashCode(this.color);
        }
    }

    /* compiled from: EmbeddingAnimationBackground.kt */
    /* loaded from: classes.dex */
    private static final class DefaultBackground extends EmbeddingAnimationBackground {
        public DefaultBackground() {
            super(null);
        }

        public String toString() {
            return "DefaultBackground";
        }
    }

    /* compiled from: EmbeddingAnimationBackground.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ColorBackground createColorBackground(int i) {
            return new ColorBackground(i);
        }

        public final EmbeddingAnimationBackground buildFromValue$window_release(int i) {
            if (Color.alpha(i) != 255) {
                return EmbeddingAnimationBackground.DEFAULT;
            }
            return createColorBackground(i);
        }
    }
}
