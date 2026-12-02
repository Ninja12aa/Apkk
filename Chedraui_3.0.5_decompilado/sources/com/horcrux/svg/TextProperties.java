package com.horcrux.svg;

import com.facebook.react.uimanager.ViewProps;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;

/* loaded from: classes2.dex */
class TextProperties {

    /* loaded from: classes2.dex */
    enum Direction {
        ltr,
        rtl
    }

    /* loaded from: classes2.dex */
    enum FontStyle {
        normal,
        italic,
        oblique
    }

    /* loaded from: classes2.dex */
    enum FontVariantLigatures {
        normal,
        none
    }

    /* loaded from: classes2.dex */
    enum TextAnchor {
        start,
        middle,
        end
    }

    /* loaded from: classes2.dex */
    enum TextLengthAdjust {
        spacing,
        spacingAndGlyphs
    }

    /* loaded from: classes2.dex */
    enum TextPathMethod {
        align,
        stretch
    }

    /* loaded from: classes2.dex */
    enum TextPathMidLine {
        sharp,
        smooth
    }

    /* loaded from: classes2.dex */
    enum TextPathSide {
        left,
        right
    }

    /* loaded from: classes2.dex */
    enum TextPathSpacing {
        auto,
        exact
    }

    TextProperties() {
    }

    /* loaded from: classes2.dex */
    enum AlignmentBaseline {
        baseline("baseline"),
        textBottom("text-bottom"),
        alphabetic("alphabetic"),
        ideographic("ideographic"),
        middle("middle"),
        central("central"),
        mathematical("mathematical"),
        textTop("text-top"),
        bottom(ViewProps.BOTTOM),
        center("center"),
        top(ViewProps.TOP),
        textBeforeEdge("text-before-edge"),
        textAfterEdge("text-after-edge"),
        beforeEdge("before-edge"),
        afterEdge("after-edge"),
        hanging("hanging");

        private static final Map<String, AlignmentBaseline> alignmentToEnum = new HashMap();
        private final String alignment;

        static {
            for (AlignmentBaseline alignmentBaseline : values()) {
                alignmentToEnum.put(alignmentBaseline.alignment, alignmentBaseline);
            }
        }

        AlignmentBaseline(String alignment) {
            this.alignment = alignment;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static AlignmentBaseline getEnum(String strVal) {
            Map<String, AlignmentBaseline> map = alignmentToEnum;
            if (!map.containsKey(strVal)) {
                throw new IllegalArgumentException("Unknown String Value: " + strVal);
            }
            return map.get(strVal);
        }

        @Override // java.lang.Enum
        @Nonnull
        public String toString() {
            return this.alignment;
        }
    }

    /* loaded from: classes2.dex */
    enum FontWeight {
        Normal("normal"),
        Bold("bold"),
        w100("100"),
        w200("200"),
        w300("300"),
        w400("400"),
        w500("500"),
        w600("600"),
        w700("700"),
        w800("800"),
        w900("900"),
        Bolder("bolder"),
        Lighter("lighter");

        private static final Map<String, FontWeight> weightToEnum = new HashMap();
        private final String weight;

        static {
            for (FontWeight fontWeight : values()) {
                weightToEnum.put(fontWeight.weight, fontWeight);
            }
        }

        FontWeight(String weight) {
            this.weight = weight;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static boolean hasEnum(String strVal) {
            return weightToEnum.containsKey(strVal);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static FontWeight get(String strVal) {
            return weightToEnum.get(strVal);
        }

        @Override // java.lang.Enum
        @Nonnull
        public String toString() {
            return this.weight;
        }
    }

    /* loaded from: classes2.dex */
    enum TextDecoration {
        None(ViewProps.NONE),
        Underline("underline"),
        Overline("overline"),
        LineThrough("line-through"),
        Blink("blink");

        private static final Map<String, TextDecoration> decorationToEnum = new HashMap();
        private final String decoration;

        static {
            for (TextDecoration textDecoration : values()) {
                decorationToEnum.put(textDecoration.decoration, textDecoration);
            }
        }

        TextDecoration(String decoration) {
            this.decoration = decoration;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static TextDecoration getEnum(String strVal) {
            Map<String, TextDecoration> map = decorationToEnum;
            if (!map.containsKey(strVal)) {
                throw new IllegalArgumentException("Unknown String Value: " + strVal);
            }
            return map.get(strVal);
        }

        @Override // java.lang.Enum
        @Nonnull
        public String toString() {
            return this.decoration;
        }
    }
}
