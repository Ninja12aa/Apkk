package com.horcrux.svg;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.ReactFontManager;
import com.horcrux.svg.TextProperties;
import java.text.Bidi;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class TSpanView extends TextView {
    private static final String FONTS = "fonts/";
    private static final String OTF = ".otf";
    private static final String TTF = ".ttf";
    static final String additionalLigatures = "'hlig', 'cala', ";
    static final String defaultFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', ";
    static final String disableDiscretionaryLigatures = "'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, ";
    static final String fontWeightTag = "'wght' ";
    private static final double radToDeg = 57.29577951308232d;
    static final String requiredFontFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk',";
    private static final double tau = 6.283185307179586d;
    private final AssetManager assets;
    private final ArrayList<String> emoji;
    private final ArrayList<Matrix> emojiTransforms;
    private Path mCachedPath;

    @Nullable
    String mContent;
    private TextPathView textPath;

    public TSpanView(ReactContext reactContext) {
        super(reactContext);
        this.emoji = new ArrayList<>();
        this.emojiTransforms = new ArrayList<>();
        this.assets = this.mContext.getResources().getAssets();
    }

    @ReactProp(name = "content")
    public void setContent(@Nullable String content) {
        this.mContent = content;
        invalidate();
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        this.mCachedPath = null;
        super.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView
    public void clearCache() {
        this.mCachedPath = null;
        super.clearCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float opacity) {
        if (this.mContent != null) {
            if (this.mInlineSize != null && this.mInlineSize.value != 0.0d) {
                if (setupFillPaint(paint, this.fillOpacity * opacity)) {
                    drawWrappedText(canvas, paint);
                }
                if (setupStrokePaint(paint, opacity * this.strokeOpacity)) {
                    drawWrappedText(canvas, paint);
                    return;
                }
                return;
            }
            int size = this.emoji.size();
            if (size > 0) {
                applyTextPropertiesToPaint(paint, getTextRootGlyphContext().getFont());
                for (int i = 0; i < size; i++) {
                    String str = this.emoji.get(i);
                    Matrix matrix = this.emojiTransforms.get(i);
                    canvas.save();
                    canvas.concat(matrix);
                    canvas.drawText(str, 0.0f, 0.0f, paint);
                    canvas.restore();
                }
            }
            drawPath(canvas, paint, opacity);
            return;
        }
        clip(canvas, paint);
        drawGroup(canvas, paint, opacity);
    }

    private void drawWrappedText(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        pushGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        TextPaint textPaint = new TextPaint(paint);
        applyTextPropertiesToPaint(textPaint, font);
        applySpacingAndFeatures(textPaint, font);
        double fontSize = textRootGlyphContext.getFontSize();
        int i = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[font.textAnchor.ordinal()];
        if (i == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i != 3) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout staticLayout = getStaticLayout(textPaint, alignment, true, new SpannableString(this.mContent), (int) PropHelper.fromRelative(this.mInlineSize, canvas.getWidth(), 0.0d, this.mScale, fontSize));
        int lineAscent = staticLayout.getLineAscent(0);
        float nextX = (float) textRootGlyphContext.nextX(0.0d);
        float nextY = (float) (textRootGlyphContext.nextY() + lineAscent);
        popGlyphContext();
        canvas.save();
        canvas.translate(nextX, nextY);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private StaticLayout getStaticLayout(TextPaint tp, Layout.Alignment align, boolean includeFontPadding, SpannableString text, int width) {
        if (Build.VERSION.SDK_INT < 23) {
            return new StaticLayout(text, tp, width, align, 1.0f, 0.0f, includeFontPadding);
        }
        return StaticLayout.Builder.obtain(text, 0, text.length(), tp, width).setAlignment(align).setLineSpacing(0.0f, 1.0f).setIncludePad(includeFontPadding).setBreakStrategy(1).setHyphenationFrequency(1).build();
    }

    public static String visualToLogical(String text) {
        if (text == null || text.length() == 0) {
            return text;
        }
        Bidi bidi = new Bidi(text, -2);
        if (bidi.isLeftToRight()) {
            return text;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i = 0; i < runCount; i++) {
            bArr[i] = (byte) bidi.getRunLevel(i);
            numArr[i] = Integer.valueOf(i);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < runCount; i2++) {
            int intValue = numArr[i2].intValue();
            int runStart = bidi.getRunStart(intValue);
            int runLimit = bidi.getRunLimit(intValue);
            if ((bArr[intValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        sb.append(text.charAt(runLimit));
                    }
                }
            } else {
                sb.append((CharSequence) text, runStart, runLimit);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mCachedPath;
        if (path != null) {
            return path;
        }
        if (this.mContent == null) {
            Path groupPath = getGroupPath(canvas, paint);
            this.mCachedPath = groupPath;
            return groupPath;
        }
        setupTextPath();
        pushGlyphContext();
        this.mCachedPath = getLinePath(visualToLogical(this.mContent), paint, canvas);
        popGlyphContext();
        return this.mCachedPath;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.horcrux.svg.TextView
    public double getSubtreeTextChunksTotalAdvance(Paint paint) {
        if (!Double.isNaN(this.cachedAdvance)) {
            return this.cachedAdvance;
        }
        String str = this.mContent;
        double d = 0.0d;
        if (str == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof TextView) {
                    d += ((TextView) childAt).getSubtreeTextChunksTotalAdvance(paint);
                }
            }
            this.cachedAdvance = d;
            return d;
        }
        if (str.length() == 0) {
            this.cachedAdvance = 0.0d;
            return 0.0d;
        }
        FontData font = getTextRootGlyphContext().getFont();
        applyTextPropertiesToPaint(paint, font);
        applySpacingAndFeatures(paint, font);
        this.cachedAdvance = paint.measureText(str);
        return this.cachedAdvance;
    }

    private void applySpacingAndFeatures(Paint paint, FontData font) {
        if (Build.VERSION.SDK_INT >= 21) {
            double d = font.letterSpacing;
            paint.setLetterSpacing((float) (d / (font.fontSize * this.mScale)));
            if (d == 0.0d && font.fontVariantLigatures == TextProperties.FontVariantLigatures.normal) {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
            } else {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Path getLinePath(String line, Paint paint, Canvas canvas) {
        PathMeasure pathMeasure;
        double d;
        boolean z;
        boolean[] zArr;
        float[] fArr;
        GlyphContext glyphContext;
        GlyphPathBag glyphPathBag;
        double d2;
        double d3;
        int i;
        boolean z2;
        double d4;
        int i2;
        boolean z3;
        int i3;
        String str;
        boolean z4;
        int i4;
        double d5;
        double d6;
        TSpanView tSpanView;
        Paint paint2;
        GlyphContext glyphContext2;
        double d7;
        PathMeasure pathMeasure2;
        int i5;
        int i6;
        float[] fArr2;
        float[] fArr3;
        int i7;
        double d8;
        double d9;
        Path path;
        GlyphPathBag glyphPathBag2;
        Matrix matrix;
        char c;
        double d10;
        GlyphContext glyphContext3;
        PathMeasure pathMeasure3;
        double d11;
        String str2;
        Path orCreateAndCache;
        int i8;
        double d12;
        int i9;
        char c2;
        double d13;
        TSpanView tSpanView2 = this;
        Paint paint3 = paint;
        int length = line.length();
        Path path2 = new Path();
        tSpanView2.emoji.clear();
        tSpanView2.emojiTransforms.clear();
        if (length == 0) {
            return path2;
        }
        boolean z5 = tSpanView2.textPath != null;
        if (z5) {
            PathMeasure pathMeasure4 = new PathMeasure(tSpanView2.textPath.getTextPath(canvas, paint3), false);
            double length2 = pathMeasure4.getLength();
            boolean isClosed = pathMeasure4.isClosed();
            if (length2 == 0.0d) {
                return path2;
            }
            pathMeasure = pathMeasure4;
            d = length2;
            z = isClosed;
        } else {
            pathMeasure = null;
            d = 0.0d;
            z = false;
        }
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        tSpanView2.applyTextPropertiesToPaint(paint3, font);
        GlyphPathBag glyphPathBag3 = new GlyphPathBag(paint3);
        boolean[] zArr2 = new boolean[length];
        char[] charArray = line.toCharArray();
        Path path3 = path2;
        double d14 = font.kerning;
        double d15 = font.wordSpacing;
        double d16 = font.letterSpacing;
        boolean z6 = !font.manualKerning;
        boolean z7 = d16 == 0.0d && font.fontVariantLigatures == TextProperties.FontVariantLigatures.normal;
        if (Build.VERSION.SDK_INT >= 21) {
            if (z7) {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
            } else {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint3.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
            }
        }
        ReadableMap readableMap = font.fontData;
        float[] fArr4 = new float[length];
        paint3.getTextWidths(line, fArr4);
        TextProperties.TextAnchor textAnchor = font.textAnchor;
        PathMeasure pathMeasure5 = pathMeasure;
        double d17 = d16;
        double subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint3);
        double textAnchorOffset = tSpanView2.getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
        double fontSize = textRootGlyphContext.getFontSize();
        if (z5) {
            boolean z8 = tSpanView2.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp;
            int i10 = tSpanView2.textPath.getSide() == TextProperties.TextPathSide.right ? -1 : 1;
            boolean z9 = z8;
            zArr = zArr2;
            fArr = fArr4;
            glyphContext = textRootGlyphContext;
            glyphPathBag = glyphPathBag3;
            double absoluteStartOffset = getAbsoluteStartOffset(tSpanView2.textPath.getStartOffset(), d, fontSize);
            textAnchorOffset += absoluteStartOffset;
            if (z) {
                d3 = absoluteStartOffset + (textAnchor == TextProperties.TextAnchor.middle ? -(d / 2.0d) : 0.0d);
                d2 = d3 + d;
            } else {
                d2 = d;
                d3 = 0.0d;
            }
            i = i10;
            z2 = z9;
        } else {
            zArr = zArr2;
            fArr = fArr4;
            glyphContext = textRootGlyphContext;
            glyphPathBag = glyphPathBag3;
            d2 = d;
            d3 = 0.0d;
            i = 1;
            z2 = false;
        }
        double d18 = 1.0d;
        double d19 = d;
        if (tSpanView2.mTextLength != null) {
            d4 = d3;
            double fromRelative = PropHelper.fromRelative(tSpanView2.mTextLength, canvas.getWidth(), 0.0d, tSpanView2.mScale, fontSize);
            if (fromRelative < 0.0d) {
                throw new IllegalArgumentException("Negative textLength value");
            }
            if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView2.mLengthAdjust.ordinal()] != 2) {
                d17 += (fromRelative - subtreeTextChunksTotalAdvance) / (length - 1);
            } else {
                d18 = fromRelative / subtreeTextChunksTotalAdvance;
            }
        } else {
            d4 = d3;
        }
        double d20 = i;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        double d21 = fontMetrics.descent;
        int i11 = i;
        double d22 = d18 * d20;
        double d23 = fontMetrics.leading + d21;
        boolean z10 = z2;
        double d24 = (-fontMetrics.ascent) + fontMetrics.leading;
        double d25 = d2;
        double d26 = -fontMetrics.top;
        double d27 = d26 + d23;
        String baselineShift = getBaselineShift();
        TextProperties.AlignmentBaseline alignmentBaseline = getAlignmentBaseline();
        if (alignmentBaseline != null) {
            switch (alignmentBaseline) {
                case textBottom:
                case afterEdge:
                case textAfterEdge:
                case ideographic:
                    d23 = -d21;
                    break;
                case middle:
                    paint3.getTextBounds("x", 0, 1, new Rect());
                    d23 = r2.height() / 2.0d;
                    break;
                case central:
                    d23 = (d24 - d21) / 2.0d;
                    break;
                case mathematical:
                    d13 = 0.5d;
                    d23 = d24 * d13;
                    break;
                case hanging:
                    d13 = 0.8d;
                    d23 = d24 * d13;
                    break;
                case textTop:
                case beforeEdge:
                case textBeforeEdge:
                    d23 = d24;
                    break;
                case center:
                    d23 = d27 / 2.0d;
                    break;
                case top:
                    d23 = d26;
                    break;
            }
            if (baselineShift != null && !baselineShift.isEmpty() && (i9 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) != 14 && i9 != 16) {
                baselineShift.hashCode();
                switch (baselineShift.hashCode()) {
                    case -1720785339:
                        if (baselineShift.equals("baseline")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 114240:
                        if (baselineShift.equals("sub")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 109801339:
                        if (baselineShift.equals("super")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        break;
                    case 1:
                        if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                            int i12 = readableMap.getInt("unitsPerEm");
                            ReadableMap map = readableMap.getMap("tables");
                            if (map.hasKey("os2")) {
                                ReadableMap map2 = map.getMap("os2");
                                if (map2.hasKey("ySubscriptYOffset")) {
                                    d23 += ((tSpanView2.mScale * fontSize) * map2.getDouble("ySubscriptYOffset")) / i12;
                                    break;
                                }
                            }
                        }
                        break;
                    case 2:
                        if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                            int i13 = readableMap.getInt("unitsPerEm");
                            ReadableMap map3 = readableMap.getMap("tables");
                            if (map3.hasKey("os2")) {
                                ReadableMap map4 = map3.getMap("os2");
                                if (map4.hasKey("ySuperscriptYOffset")) {
                                    d23 -= ((tSpanView2.mScale * fontSize) * map4.getDouble("ySuperscriptYOffset")) / i13;
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        d23 -= PropHelper.fromRelative(baselineShift, tSpanView2.mScale * fontSize, tSpanView2.mScale, fontSize);
                        break;
                }
            }
            double d28 = d23;
            Matrix matrix2 = new Matrix();
            Matrix matrix3 = new Matrix();
            Matrix matrix4 = new Matrix();
            float[] fArr5 = new float[9];
            float[] fArr6 = new float[9];
            i2 = 0;
            while (i2 < length) {
                char c3 = charArray[i2];
                String valueOf = String.valueOf(c3);
                boolean z11 = zArr[i2];
                if (z11) {
                    str = "";
                    i3 = length;
                    z3 = false;
                } else {
                    String str3 = valueOf;
                    int i14 = i2;
                    z3 = false;
                    while (true) {
                        int i15 = i14 + 1;
                        if (i15 < length && fArr[i15] <= 0.0f) {
                            str3 = str3 + charArray[i15];
                            zArr[i15] = true;
                            i14 = i15;
                            length = length;
                            z3 = true;
                        }
                    }
                    i3 = length;
                    str = str3;
                }
                double measureText = paint3.measureText(str) * d18;
                String str4 = str;
                if (z6) {
                    z4 = z3;
                    i4 = i2;
                    d14 = (fArr[i2] * d18) - measureText;
                } else {
                    z4 = z3;
                    i4 = i2;
                }
                boolean z12 = c3 == ' ';
                double d29 = (z12 ? d15 : 0.0d) + d17 + measureText;
                if (z11) {
                    d5 = d28;
                    d6 = 0.0d;
                } else {
                    d5 = d28;
                    d6 = d14 + d29;
                }
                double nextX = glyphContext.nextX(d6);
                float[] fArr7 = fArr6;
                float[] fArr8 = fArr5;
                double nextY = glyphContext.nextY();
                double nextDeltaX = glyphContext.nextDeltaX();
                double nextDeltaY = glyphContext.nextDeltaY();
                double nextRotation = glyphContext.nextRotation();
                if (!z11 && !z12) {
                    double d30 = measureText * d20;
                    double d31 = (textAnchorOffset + ((nextX + nextDeltaX) * d20)) - (d29 * d20);
                    if (z5) {
                        double d32 = d31 + d30;
                        double d33 = d30 / 2.0d;
                        c = c3;
                        double d34 = d31 + d33;
                        if (d34 <= d25 && d34 >= d4) {
                            glyphContext3 = glyphContext;
                            if (z10) {
                                PathMeasure pathMeasure6 = pathMeasure5;
                                pathMeasure6.getMatrix((float) d34, matrix3, 3);
                                pathMeasure3 = pathMeasure6;
                                d10 = nextRotation;
                            } else {
                                pathMeasure3 = pathMeasure5;
                                if (d31 < 0.0d) {
                                    d10 = nextRotation;
                                    pathMeasure3.getMatrix(0.0f, matrix2, 3);
                                    matrix2.preTranslate((float) d31, 0.0f);
                                    i8 = 1;
                                } else {
                                    d10 = nextRotation;
                                    i8 = 1;
                                    pathMeasure3.getMatrix((float) d31, matrix2, 1);
                                }
                                pathMeasure3.getMatrix((float) d34, matrix3, i8);
                                if (d32 > d19) {
                                    d12 = d19;
                                    pathMeasure3.getMatrix((float) d12, matrix4, 3);
                                    matrix4.preTranslate((float) (d32 - d12), 0.0f);
                                } else {
                                    d12 = d19;
                                    pathMeasure3.getMatrix((float) d32, matrix4, i8);
                                }
                                matrix2.getValues(fArr8);
                                matrix4.getValues(fArr7);
                                double d35 = fArr8[2];
                                d19 = d12;
                                double d36 = fArr8[5];
                                fArr8 = fArr8;
                                matrix3.preRotate((float) (Math.atan2(fArr7[5] - d36, fArr7[2] - d35) * radToDeg * d20));
                            }
                            matrix3.preTranslate((float) (-d33), (float) (nextDeltaY + d5));
                            d11 = d22;
                            i7 = i11;
                            matrix3.preScale((float) d11, i7);
                            matrix3.postTranslate(0.0f, (float) nextY);
                        }
                    } else {
                        c = c3;
                        d10 = nextRotation;
                        glyphContext3 = glyphContext;
                        pathMeasure3 = pathMeasure5;
                        i7 = i11;
                        d11 = d22;
                        matrix3.setTranslate((float) d31, (float) (nextY + nextDeltaY + d5));
                    }
                    matrix3.preRotate((float) d10);
                    if (z4) {
                        orCreateAndCache = new Path();
                        pathMeasure2 = pathMeasure3;
                        i6 = i4;
                        fArr3 = fArr7;
                        d8 = d11;
                        d7 = d15;
                        fArr2 = fArr8;
                        Path path4 = path3;
                        matrix = matrix4;
                        d9 = d20;
                        path = path4;
                        i5 = i3;
                        paint.getTextPath(str4, 0, str4.length(), 0.0f, 0.0f, orCreateAndCache);
                        str2 = str4;
                        glyphPathBag2 = glyphPathBag;
                    } else {
                        d7 = d15;
                        char c4 = c;
                        i5 = i3;
                        str2 = str4;
                        i6 = i4;
                        fArr2 = fArr8;
                        d8 = d11;
                        pathMeasure2 = pathMeasure3;
                        fArr3 = fArr7;
                        d9 = d20;
                        path = path3;
                        glyphPathBag2 = glyphPathBag;
                        matrix = matrix4;
                        orCreateAndCache = glyphPathBag2.getOrCreateAndCache(c4, str2);
                    }
                    RectF rectF = new RectF();
                    orCreateAndCache.computeBounds(rectF, true);
                    if (rectF.width() == 0.0f) {
                        canvas.save();
                        glyphContext2 = glyphContext3;
                        canvas.concat(matrix3);
                        tSpanView = this;
                        tSpanView.emoji.add(str2);
                        tSpanView.emojiTransforms.add(new Matrix(matrix3));
                        paint2 = paint;
                        canvas.drawText(str2, 0.0f, 0.0f, paint2);
                        canvas.restore();
                    } else {
                        tSpanView = this;
                        paint2 = paint;
                        glyphContext2 = glyphContext3;
                        orCreateAndCache.transform(matrix3);
                        path.addPath(orCreateAndCache);
                    }
                    int i16 = i6 + 1;
                    glyphPathBag = glyphPathBag2;
                    i11 = i7;
                    tSpanView2 = tSpanView;
                    length = i5;
                    matrix4 = matrix;
                    d15 = d7;
                    pathMeasure5 = pathMeasure2;
                    d22 = d8;
                    path3 = path;
                    i2 = i16;
                    paint3 = paint2;
                    d20 = d9;
                    fArr5 = fArr2;
                    d28 = d5;
                    float[] fArr9 = fArr3;
                    glyphContext = glyphContext2;
                    fArr6 = fArr9;
                }
                tSpanView = this;
                paint2 = paint;
                glyphContext2 = glyphContext;
                d7 = d15;
                pathMeasure2 = pathMeasure5;
                i5 = i3;
                i6 = i4;
                fArr2 = fArr8;
                fArr3 = fArr7;
                i7 = i11;
                d8 = d22;
                d9 = d20;
                path = path3;
                glyphPathBag2 = glyphPathBag;
                matrix = matrix4;
                int i162 = i6 + 1;
                glyphPathBag = glyphPathBag2;
                i11 = i7;
                tSpanView2 = tSpanView;
                length = i5;
                matrix4 = matrix;
                d15 = d7;
                pathMeasure5 = pathMeasure2;
                d22 = d8;
                path3 = path;
                i2 = i162;
                paint3 = paint2;
                d20 = d9;
                fArr5 = fArr2;
                d28 = d5;
                float[] fArr92 = fArr3;
                glyphContext = glyphContext2;
                fArr6 = fArr92;
            }
            return path3;
        }
        d23 = 0.0d;
        if (baselineShift != null) {
            baselineShift.hashCode();
            switch (baselineShift.hashCode()) {
                case -1720785339:
                    break;
                case 114240:
                    break;
                case 109801339:
                    break;
            }
            switch (c2) {
            }
        }
        double d282 = d23;
        Matrix matrix22 = new Matrix();
        Matrix matrix32 = new Matrix();
        Matrix matrix42 = new Matrix();
        float[] fArr52 = new float[9];
        float[] fArr62 = new float[9];
        i2 = 0;
        while (i2 < length) {
        }
        return path3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.horcrux.svg.TSpanView$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust;

        static {
            int[] iArr = new int[TextProperties.AlignmentBaseline.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline = iArr;
            try {
                iArr[TextProperties.AlignmentBaseline.baseline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.afterEdge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textAfterEdge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.alphabetic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.ideographic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.middle.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.central.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.mathematical.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.hanging.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.beforeEdge.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.bottom.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.center.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.top.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[TextProperties.TextLengthAdjust.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust = iArr2;
            try {
                iArr2[TextProperties.TextLengthAdjust.spacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[TextProperties.TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr3 = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr3;
            try {
                iArr3[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    private double getAbsoluteStartOffset(SVGLength startOffset, double distance, double fontSize) {
        return PropHelper.fromRelative(startOffset, distance, 0.0d, this.mScale, fontSize);
    }

    private double getTextAnchorOffset(TextProperties.TextAnchor textAnchor, double textMeasure) {
        int i = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
        if (i == 2) {
            return (-textMeasure) / 2.0d;
        }
        if (i != 3) {
            return 0.0d;
        }
        return -textMeasure;
    }

    private void applyTextPropertiesToPaint(Paint paint, FontData font) {
        int i = 0;
        boolean z = font.fontWeight == TextProperties.FontWeight.Bold || font.absoluteFontWeight >= 550;
        boolean z2 = font.fontStyle == TextProperties.FontStyle.italic;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 1;
        } else if (z2) {
            i = 2;
        }
        Typeface typeface = null;
        int i2 = font.absoluteFontWeight;
        String str = font.fontFamily;
        if (str != null && str.length() > 0) {
            String str2 = FONTS + str + OTF;
            String str3 = FONTS + str + TTF;
            if (Build.VERSION.SDK_INT >= 26) {
                Typeface.Builder builder = new Typeface.Builder(this.assets, str2);
                builder.setFontVariationSettings(fontWeightTag + i2 + font.fontVariationSettings);
                builder.setWeight(i2);
                builder.setItalic(z2);
                typeface = builder.build();
                if (typeface == null) {
                    Typeface.Builder builder2 = new Typeface.Builder(this.assets, str3);
                    builder2.setFontVariationSettings(fontWeightTag + i2 + font.fontVariationSettings);
                    builder2.setWeight(i2);
                    builder2.setItalic(z2);
                    typeface = builder2.build();
                }
            } else {
                try {
                    try {
                        typeface = Typeface.create(Typeface.createFromAsset(this.assets, str2), i);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    typeface = Typeface.create(Typeface.createFromAsset(this.assets, str3), i);
                }
            }
        }
        if (typeface == null) {
            try {
                typeface = ReactFontManager.getInstance().getTypeface(str, i, this.assets);
            } catch (Exception unused3) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i2, z2);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        paint.setTextSize((float) (font.fontSize * this.mScale));
        if (Build.VERSION.SDK_INT >= 21) {
            paint.setLetterSpacing(0.0f);
        }
    }

    private void setupTextPath() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass() == TextPathView.class) {
                this.textPath = (TextPathView) parent;
                return;
            } else {
                if (!(parent instanceof TextView)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public int hitTest(final float[] src) {
        if (this.mContent == null) {
            return super.hitTest(src);
        }
        if (this.mPath != null && this.mInvertible && this.mTransformInvertible) {
            float[] fArr = new float[2];
            this.mInvMatrix.mapPoints(fArr, src);
            this.mInvTransform.mapPoints(fArr);
            int round = Math.round(fArr[0]);
            int round2 = Math.round(fArr[1]);
            initBounds();
            if ((this.mRegion != null && this.mRegion.contains(round, round2)) || (this.mStrokeRegion != null && this.mStrokeRegion.contains(round, round2))) {
                if (getClipPath() == null || this.mClipRegion.contains(round, round2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }
}
