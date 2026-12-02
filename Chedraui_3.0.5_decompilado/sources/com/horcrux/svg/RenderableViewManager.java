package com.horcrux.svg;

import android.graphics.Matrix;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.MatrixMathHelper;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.TransformHelper;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Array;
import java.util.Locale;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
class RenderableViewManager extends ViewGroupManager<VirtualView> {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = 5.0f;
    private static final double EPSILON = 1.0E-5d;
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private final String mClassName;
    private final SVGClass svgClass;
    private static final MatrixDecompositionContext sMatrixDecompositionContext = new MatrixDecompositionContext();
    private static final double[] sTransformDecompositionArray = new double[16];
    private static final SparseArray<RenderableView> mTagToRenderableView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum SVGClass {
        RNSVGGroup,
        RNSVGPath,
        RNSVGText,
        RNSVGTSpan,
        RNSVGTextPath,
        RNSVGImage,
        RNSVGCircle,
        RNSVGEllipse,
        RNSVGLine,
        RNSVGRect,
        RNSVGClipPath,
        RNSVGDefs,
        RNSVGUse,
        RNSVGSymbol,
        RNSVGLinearGradient,
        RNSVGRadialGradient,
        RNSVGPattern,
        RNSVGMask,
        RNSVGMarker,
        RNSVGForeignObject
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class RenderableShadowNode extends LayoutShadowNode {
        @ReactPropGroup(names = {ViewProps.ALIGN_SELF, ViewProps.ALIGN_ITEMS, ViewProps.COLLAPSABLE, ViewProps.FLEX, ViewProps.FLEX_BASIS, ViewProps.FLEX_DIRECTION, ViewProps.FLEX_GROW, ViewProps.FLEX_SHRINK, ViewProps.FLEX_WRAP, ViewProps.JUSTIFY_CONTENT, ViewProps.OVERFLOW, ViewProps.ALIGN_CONTENT, "display", ViewProps.POSITION, ViewProps.RIGHT, ViewProps.TOP, ViewProps.BOTTOM, ViewProps.LEFT, ViewProps.START, ViewProps.END, "width", "height", ViewProps.MIN_WIDTH, ViewProps.MAX_WIDTH, ViewProps.MIN_HEIGHT, ViewProps.MAX_HEIGHT, ViewProps.MARGIN, ViewProps.MARGIN_VERTICAL, ViewProps.MARGIN_HORIZONTAL, ViewProps.MARGIN_LEFT, ViewProps.MARGIN_RIGHT, ViewProps.MARGIN_TOP, ViewProps.MARGIN_BOTTOM, ViewProps.MARGIN_START, ViewProps.MARGIN_END, ViewProps.PADDING, ViewProps.PADDING_VERTICAL, ViewProps.PADDING_HORIZONTAL, ViewProps.PADDING_LEFT, ViewProps.PADDING_RIGHT, ViewProps.PADDING_TOP, ViewProps.PADDING_BOTTOM, ViewProps.PADDING_START, ViewProps.PADDING_END, ViewProps.BORDER_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH})
        public void ignoreLayoutProps(int index, Dynamic value) {
        }

        RenderableShadowNode() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new RenderableShadowNode();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<RenderableShadowNode> getShadowNodeClass() {
        return RenderableShadowNode.class;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class MatrixDecompositionContext extends MatrixMathHelper.MatrixDecompositionContext {
        final double[] perspective = new double[4];
        final double[] scale = new double[3];
        final double[] skew = new double[3];
        final double[] translation = new double[3];
        final double[] rotationDegrees = new double[3];

        MatrixDecompositionContext() {
        }
    }

    private static boolean isZero(double d) {
        return !Double.isNaN(d) && Math.abs(d) < 1.0E-5d;
    }

    private static void decomposeMatrix() {
        MatrixDecompositionContext matrixDecompositionContext = sMatrixDecompositionContext;
        double[] dArr = matrixDecompositionContext.perspective;
        double[] dArr2 = matrixDecompositionContext.scale;
        double[] dArr3 = matrixDecompositionContext.skew;
        double[] dArr4 = matrixDecompositionContext.translation;
        double[] dArr5 = matrixDecompositionContext.rotationDegrees;
        if (isZero(sTransformDecompositionArray[15])) {
            return;
        }
        double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) double.class, 4, 4);
        double[] dArr7 = new double[16];
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                double[] dArr8 = sTransformDecompositionArray;
                int i3 = (i * 4) + i2;
                double d = dArr8[i3] / dArr8[15];
                dArr6[i][i2] = d;
                if (i2 == 3) {
                    d = 0.0d;
                }
                dArr7[i3] = d;
            }
        }
        dArr7[15] = 1.0d;
        if (isZero(MatrixMathHelper.determinant(dArr7))) {
            return;
        }
        if (!isZero(dArr6[0][3]) || !isZero(dArr6[1][3]) || !isZero(dArr6[2][3])) {
            MatrixMathHelper.multiplyVectorByMatrix(new double[]{dArr6[0][3], dArr6[1][3], dArr6[2][3], dArr6[3][3]}, MatrixMathHelper.transpose(MatrixMathHelper.inverse(dArr7)), dArr);
        } else {
            dArr[2] = 0.0d;
            dArr[1] = 0.0d;
            dArr[0] = 0.0d;
            dArr[3] = 1.0d;
        }
        System.arraycopy(dArr6[3], 0, dArr4, 0, 3);
        double[][] dArr9 = (double[][]) Array.newInstance((Class<?>) double.class, 3, 3);
        for (int i4 = 0; i4 < 3; i4++) {
            dArr9[i4][0] = dArr6[i4][0];
            dArr9[i4][1] = dArr6[i4][1];
            dArr9[i4][2] = dArr6[i4][2];
        }
        dArr2[0] = MatrixMathHelper.v3Length(dArr9[0]);
        dArr9[0] = MatrixMathHelper.v3Normalize(dArr9[0], dArr2[0]);
        dArr3[0] = MatrixMathHelper.v3Dot(dArr9[0], dArr9[1]);
        dArr9[1] = MatrixMathHelper.v3Combine(dArr9[1], dArr9[0], 1.0d, -dArr3[0]);
        dArr3[0] = MatrixMathHelper.v3Dot(dArr9[0], dArr9[1]);
        dArr9[1] = MatrixMathHelper.v3Combine(dArr9[1], dArr9[0], 1.0d, -dArr3[0]);
        dArr2[1] = MatrixMathHelper.v3Length(dArr9[1]);
        dArr9[1] = MatrixMathHelper.v3Normalize(dArr9[1], dArr2[1]);
        dArr3[0] = dArr3[0] / dArr2[1];
        dArr3[1] = MatrixMathHelper.v3Dot(dArr9[0], dArr9[2]);
        dArr9[2] = MatrixMathHelper.v3Combine(dArr9[2], dArr9[0], 1.0d, -dArr3[1]);
        dArr3[2] = MatrixMathHelper.v3Dot(dArr9[1], dArr9[2]);
        dArr9[2] = MatrixMathHelper.v3Combine(dArr9[2], dArr9[1], 1.0d, -dArr3[2]);
        dArr2[2] = MatrixMathHelper.v3Length(dArr9[2]);
        dArr9[2] = MatrixMathHelper.v3Normalize(dArr9[2], dArr2[2]);
        dArr3[1] = dArr3[1] / dArr2[2];
        dArr3[2] = dArr3[2] / dArr2[2];
        if (MatrixMathHelper.v3Dot(dArr9[0], MatrixMathHelper.v3Cross(dArr9[1], dArr9[2])) < 0.0d) {
            for (int i5 = 0; i5 < 3; i5++) {
                dArr2[i5] = dArr2[i5] * (-1.0d);
                double[] dArr10 = dArr9[i5];
                dArr10[0] = dArr10[0] * (-1.0d);
                double[] dArr11 = dArr9[i5];
                dArr11[1] = dArr11[1] * (-1.0d);
                double[] dArr12 = dArr9[i5];
                dArr12[2] = dArr12[2] * (-1.0d);
            }
        }
        dArr5[0] = MatrixMathHelper.roundTo3Places((-Math.atan2(dArr9[2][1], dArr9[2][2])) * 57.29577951308232d);
        dArr5[1] = MatrixMathHelper.roundTo3Places((-Math.atan2(-dArr9[2][0], Math.sqrt((dArr9[2][1] * dArr9[2][1]) + (dArr9[2][2] * dArr9[2][2])))) * 57.29577951308232d);
        dArr5[2] = MatrixMathHelper.roundTo3Places((-Math.atan2(dArr9[1][0], dArr9[0][0])) * 57.29577951308232d);
    }

    private static void setTransformProperty(View view, ReadableArray transforms) {
        TransformHelper.processTransform(transforms, sTransformDecompositionArray);
        decomposeMatrix();
        MatrixDecompositionContext matrixDecompositionContext = sMatrixDecompositionContext;
        view.setTranslationX(PixelUtil.toPixelFromDIP((float) matrixDecompositionContext.translation[0]));
        view.setTranslationY(PixelUtil.toPixelFromDIP((float) matrixDecompositionContext.translation[1]));
        view.setRotation((float) matrixDecompositionContext.rotationDegrees[2]);
        view.setRotationX((float) matrixDecompositionContext.rotationDegrees[0]);
        view.setRotationY((float) matrixDecompositionContext.rotationDegrees[1]);
        view.setScaleX((float) matrixDecompositionContext.scale[0]);
        view.setScaleY((float) matrixDecompositionContext.scale[1]);
        double[] dArr = matrixDecompositionContext.perspective;
        if (dArr.length > 2) {
            float f = (float) dArr[2];
            if (f == 0.0f) {
                f = 7.8125E-4f;
            }
            float f2 = (-1.0f) / f;
            float f3 = DisplayMetricsHolder.getScreenDisplayMetrics().density;
            view.setCameraDistance(f3 * f3 * f2 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        }
    }

    private static void resetTransformProperty(View view) {
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setCameraDistance(0.0f);
    }

    /* loaded from: classes2.dex */
    static class GroupViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public GroupViewManager() {
            super(SVGClass.RNSVGGroup);
        }

        GroupViewManager(SVGClass svgClass) {
            super(svgClass);
        }

        @ReactProp(name = "font")
        public void setFont(GroupView node, @Nullable ReadableMap font) {
            node.setFont(font);
        }

        @ReactProp(name = ViewProps.FONT_SIZE)
        public void setFontSize(GroupView node, Dynamic fontSize) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = AnonymousClass2.$SwitchMap$com$facebook$react$bridge$ReadableType[fontSize.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble(ViewProps.FONT_SIZE, fontSize.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString(ViewProps.FONT_SIZE, fontSize.asString());
            }
            node.setFont(javaOnlyMap);
        }

        @ReactProp(name = ViewProps.FONT_WEIGHT)
        public void setFontWeight(GroupView node, Dynamic fontWeight) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = AnonymousClass2.$SwitchMap$com$facebook$react$bridge$ReadableType[fontWeight.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble(ViewProps.FONT_WEIGHT, fontWeight.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString(ViewProps.FONT_WEIGHT, fontWeight.asString());
            }
            node.setFont(javaOnlyMap);
        }
    }

    /* loaded from: classes2.dex */
    static class PathViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public PathViewManager() {
            super(SVGClass.RNSVGPath);
        }

        @ReactProp(name = "d")
        public void setD(PathView node, String d) {
            node.setD(d);
        }
    }

    /* loaded from: classes2.dex */
    static class TextViewManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public TextViewManager() {
            super(SVGClass.RNSVGText);
        }

        TextViewManager(SVGClass svgClass) {
            super(svgClass);
        }

        @ReactProp(name = "inlineSize")
        public void setInlineSize(TextView node, Dynamic inlineSize) {
            node.setInlineSize(inlineSize);
        }

        @ReactProp(name = "textLength")
        public void setTextLength(TextView node, Dynamic length) {
            node.setTextLength(length);
        }

        @ReactProp(name = "lengthAdjust")
        public void setLengthAdjust(TextView node, @Nullable String adjustment) {
            node.setLengthAdjust(adjustment);
        }

        @ReactProp(name = "alignmentBaseline")
        public void setMethod(TextView node, @Nullable String alignment) {
            node.setMethod(alignment);
        }

        @ReactProp(name = "baselineShift")
        public void setBaselineShift(TextView node, Dynamic baselineShift) {
            node.setBaselineShift(baselineShift);
        }

        @ReactProp(name = "verticalAlign")
        public void setVerticalAlign(TextView node, @Nullable String verticalAlign) {
            node.setVerticalAlign(verticalAlign);
        }

        @ReactProp(name = "rotate")
        public void setRotate(TextView node, Dynamic rotate) {
            node.setRotate(rotate);
        }

        @ReactProp(name = "dx")
        public void setDeltaX(TextView node, Dynamic deltaX) {
            node.setDeltaX(deltaX);
        }

        @ReactProp(name = "dy")
        public void setDeltaY(TextView node, Dynamic deltaY) {
            node.setDeltaY(deltaY);
        }

        @ReactProp(name = "x")
        public void setX(TextView node, Dynamic positionX) {
            node.setPositionX(positionX);
        }

        @ReactProp(name = "y")
        public void setY(TextView node, Dynamic positionY) {
            node.setPositionY(positionY);
        }

        @ReactProp(name = "font")
        public void setFont(TextView node, @Nullable ReadableMap font) {
            node.setFont(font);
        }
    }

    /* loaded from: classes2.dex */
    static class TSpanViewManager extends TextViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public TSpanViewManager() {
            super(SVGClass.RNSVGTSpan);
        }

        @ReactProp(name = "content")
        public void setContent(TSpanView node, @Nullable String content) {
            node.setContent(content);
        }
    }

    /* loaded from: classes2.dex */
    static class TextPathViewManager extends TextViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public TextPathViewManager() {
            super(SVGClass.RNSVGTextPath);
        }

        @ReactProp(name = "href")
        public void setHref(TextPathView node, String href) {
            node.setHref(href);
        }

        @ReactProp(name = "startOffset")
        public void setStartOffset(TextPathView node, Dynamic startOffset) {
            node.setStartOffset(startOffset);
        }

        @ReactProp(name = FirebaseAnalytics.Param.METHOD)
        public void setMethod(TextPathView node, @Nullable String method) {
            node.setMethod(method);
        }

        @ReactProp(name = "spacing")
        public void setSpacing(TextPathView node, @Nullable String spacing) {
            node.setSpacing(spacing);
        }

        @ReactProp(name = "side")
        public void setSide(TextPathView node, @Nullable String side) {
            node.setSide(side);
        }

        @ReactProp(name = "midLine")
        public void setSharp(TextPathView node, @Nullable String midLine) {
            node.setSharp(midLine);
        }
    }

    /* loaded from: classes2.dex */
    static class ImageViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ImageViewManager() {
            super(SVGClass.RNSVGImage);
        }

        @ReactProp(name = "x")
        public void setX(ImageView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(ImageView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(ImageView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(ImageView node, Dynamic height) {
            node.setHeight(height);
        }

        @ReactProp(name = "src")
        public void setSrc(ImageView node, @Nullable ReadableMap src) {
            node.setSrc(src);
        }

        @ReactProp(name = "align")
        public void setAlign(ImageView node, String align) {
            node.setAlign(align);
        }

        @ReactProp(name = "meetOrSlice")
        public void setMeetOrSlice(ImageView node, int meetOrSlice) {
            node.setMeetOrSlice(meetOrSlice);
        }
    }

    /* loaded from: classes2.dex */
    static class CircleViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public CircleViewManager() {
            super(SVGClass.RNSVGCircle);
        }

        @ReactProp(name = "cx")
        public void setCx(CircleView node, Dynamic cx) {
            node.setCx(cx);
        }

        @ReactProp(name = "cy")
        public void setCy(CircleView node, Dynamic cy) {
            node.setCy(cy);
        }

        @ReactProp(name = "r")
        public void setR(CircleView node, Dynamic r) {
            node.setR(r);
        }
    }

    /* loaded from: classes2.dex */
    static class EllipseViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public EllipseViewManager() {
            super(SVGClass.RNSVGEllipse);
        }

        @ReactProp(name = "cx")
        public void setCx(EllipseView node, Dynamic cx) {
            node.setCx(cx);
        }

        @ReactProp(name = "cy")
        public void setCy(EllipseView node, Dynamic cy) {
            node.setCy(cy);
        }

        @ReactProp(name = "rx")
        public void setRx(EllipseView node, Dynamic rx) {
            node.setRx(rx);
        }

        @ReactProp(name = "ry")
        public void setRy(EllipseView node, Dynamic ry) {
            node.setRy(ry);
        }
    }

    /* loaded from: classes2.dex */
    static class LineViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public LineViewManager() {
            super(SVGClass.RNSVGLine);
        }

        @ReactProp(name = "x1")
        public void setX1(LineView node, Dynamic x1) {
            node.setX1(x1);
        }

        @ReactProp(name = "y1")
        public void setY1(LineView node, Dynamic y1) {
            node.setY1(y1);
        }

        @ReactProp(name = "x2")
        public void setX2(LineView node, Dynamic x2) {
            node.setX2(x2);
        }

        @ReactProp(name = "y2")
        public void setY2(LineView node, Dynamic y2) {
            node.setY2(y2);
        }
    }

    /* loaded from: classes2.dex */
    static class RectViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public RectViewManager() {
            super(SVGClass.RNSVGRect);
        }

        @ReactProp(name = "x")
        public void setX(RectView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(RectView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(RectView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(RectView node, Dynamic height) {
            node.setHeight(height);
        }

        @ReactProp(name = "rx")
        public void setRx(RectView node, Dynamic rx) {
            node.setRx(rx);
        }

        @ReactProp(name = "ry")
        public void setRy(RectView node, Dynamic ry) {
            node.setRy(ry);
        }
    }

    /* loaded from: classes2.dex */
    static class ClipPathViewManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public ClipPathViewManager() {
            super(SVGClass.RNSVGClipPath);
        }
    }

    /* loaded from: classes2.dex */
    static class DefsViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public DefsViewManager() {
            super(SVGClass.RNSVGDefs);
        }
    }

    /* loaded from: classes2.dex */
    static class UseViewManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public UseViewManager() {
            super(SVGClass.RNSVGUse);
        }

        @ReactProp(name = "href")
        public void setHref(UseView node, String href) {
            node.setHref(href);
        }

        @ReactProp(name = "x")
        public void setX(UseView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(UseView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(UseView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(UseView node, Dynamic height) {
            node.setHeight(height);
        }
    }

    /* loaded from: classes2.dex */
    static class SymbolManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public SymbolManager() {
            super(SVGClass.RNSVGSymbol);
        }

        @ReactProp(name = "minX")
        public void setMinX(SymbolView node, float minX) {
            node.setMinX(minX);
        }

        @ReactProp(name = "minY")
        public void setMinY(SymbolView node, float minY) {
            node.setMinY(minY);
        }

        @ReactProp(name = "vbWidth")
        public void setVbWidth(SymbolView node, float vbWidth) {
            node.setVbWidth(vbWidth);
        }

        @ReactProp(name = "vbHeight")
        public void setVbHeight(SymbolView node, float vbHeight) {
            node.setVbHeight(vbHeight);
        }

        @ReactProp(name = "align")
        public void setAlign(SymbolView node, String align) {
            node.setAlign(align);
        }

        @ReactProp(name = "meetOrSlice")
        public void setMeetOrSlice(SymbolView node, int meetOrSlice) {
            node.setMeetOrSlice(meetOrSlice);
        }
    }

    /* loaded from: classes2.dex */
    static class PatternManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public PatternManager() {
            super(SVGClass.RNSVGPattern);
        }

        @ReactProp(name = "x")
        public void setX(PatternView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(PatternView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(PatternView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(PatternView node, Dynamic height) {
            node.setHeight(height);
        }

        @ReactProp(name = "patternUnits")
        public void setPatternUnits(PatternView node, int patternUnits) {
            node.setPatternUnits(patternUnits);
        }

        @ReactProp(name = "patternContentUnits")
        public void setPatternContentUnits(PatternView node, int patternContentUnits) {
            node.setPatternContentUnits(patternContentUnits);
        }

        @ReactProp(name = "patternTransform")
        public void setPatternTransform(PatternView node, @Nullable ReadableArray matrixArray) {
            node.setPatternTransform(matrixArray);
        }

        @ReactProp(name = "minX")
        public void setMinX(PatternView node, float minX) {
            node.setMinX(minX);
        }

        @ReactProp(name = "minY")
        public void setMinY(PatternView node, float minY) {
            node.setMinY(minY);
        }

        @ReactProp(name = "vbWidth")
        public void setVbWidth(PatternView node, float vbWidth) {
            node.setVbWidth(vbWidth);
        }

        @ReactProp(name = "vbHeight")
        public void setVbHeight(PatternView node, float vbHeight) {
            node.setVbHeight(vbHeight);
        }

        @ReactProp(name = "align")
        public void setAlign(PatternView node, String align) {
            node.setAlign(align);
        }

        @ReactProp(name = "meetOrSlice")
        public void setMeetOrSlice(PatternView node, int meetOrSlice) {
            node.setMeetOrSlice(meetOrSlice);
        }
    }

    /* loaded from: classes2.dex */
    static class MaskManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public MaskManager() {
            super(SVGClass.RNSVGMask);
        }

        @ReactProp(name = "x")
        public void setX(MaskView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(MaskView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(MaskView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(MaskView node, Dynamic height) {
            node.setHeight(height);
        }

        @ReactProp(name = "maskUnits")
        public void setMaskUnits(MaskView node, int maskUnits) {
            node.setMaskUnits(maskUnits);
        }

        @ReactProp(name = "maskContentUnits")
        public void setMaskContentUnits(MaskView node, int maskContentUnits) {
            node.setMaskContentUnits(maskContentUnits);
        }

        @ReactProp(name = "maskTransform")
        public void setMaskTransform(MaskView node, @Nullable ReadableArray matrixArray) {
            node.setMaskTransform(matrixArray);
        }
    }

    /* loaded from: classes2.dex */
    static class ForeignObjectManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public ForeignObjectManager() {
            super(SVGClass.RNSVGForeignObject);
        }

        @ReactProp(name = "x")
        public void setX(ForeignObjectView node, Dynamic x) {
            node.setX(x);
        }

        @ReactProp(name = "y")
        public void setY(ForeignObjectView node, Dynamic y) {
            node.setY(y);
        }

        @ReactProp(name = "width")
        public void setWidth(ForeignObjectView node, Dynamic width) {
            node.setWidth(width);
        }

        @ReactProp(name = "height")
        public void setHeight(ForeignObjectView node, Dynamic height) {
            node.setHeight(height);
        }
    }

    /* loaded from: classes2.dex */
    static class MarkerManager extends GroupViewManager {
        /* JADX INFO: Access modifiers changed from: package-private */
        public MarkerManager() {
            super(SVGClass.RNSVGMarker);
        }

        @ReactProp(name = "refX")
        public void setRefX(MarkerView node, Dynamic refX) {
            node.setRefX(refX);
        }

        @ReactProp(name = "refY")
        public void setRefY(MarkerView node, Dynamic refY) {
            node.setRefY(refY);
        }

        @ReactProp(name = "markerWidth")
        public void setMarkerWidth(MarkerView node, Dynamic markerWidth) {
            node.setMarkerWidth(markerWidth);
        }

        @ReactProp(name = "markerHeight")
        public void setMarkerHeight(MarkerView node, Dynamic markerHeight) {
            node.setMarkerHeight(markerHeight);
        }

        @ReactProp(name = "markerUnits")
        public void setMarkerUnits(MarkerView node, String markerUnits) {
            node.setMarkerUnits(markerUnits);
        }

        @ReactProp(name = "orient")
        public void setOrient(MarkerView node, String orient) {
            node.setOrient(orient);
        }

        @ReactProp(name = "minX")
        public void setMinX(MarkerView node, float minX) {
            node.setMinX(minX);
        }

        @ReactProp(name = "minY")
        public void setMinY(MarkerView node, float minY) {
            node.setMinY(minY);
        }

        @ReactProp(name = "vbWidth")
        public void setVbWidth(MarkerView node, float vbWidth) {
            node.setVbWidth(vbWidth);
        }

        @ReactProp(name = "vbHeight")
        public void setVbHeight(MarkerView node, float vbHeight) {
            node.setVbHeight(vbHeight);
        }

        @ReactProp(name = "align")
        public void setAlign(MarkerView node, String align) {
            node.setAlign(align);
        }

        @ReactProp(name = "meetOrSlice")
        public void setMeetOrSlice(MarkerView node, int meetOrSlice) {
            node.setMeetOrSlice(meetOrSlice);
        }
    }

    /* loaded from: classes2.dex */
    static class LinearGradientManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public LinearGradientManager() {
            super(SVGClass.RNSVGLinearGradient);
        }

        @ReactProp(name = "x1")
        public void setX1(LinearGradientView node, Dynamic x1) {
            node.setX1(x1);
        }

        @ReactProp(name = "y1")
        public void setY1(LinearGradientView node, Dynamic y1) {
            node.setY1(y1);
        }

        @ReactProp(name = "x2")
        public void setX2(LinearGradientView node, Dynamic x2) {
            node.setX2(x2);
        }

        @ReactProp(name = "y2")
        public void setY2(LinearGradientView node, Dynamic y2) {
            node.setY2(y2);
        }

        @ReactProp(name = "gradient")
        public void setGradient(LinearGradientView node, ReadableArray gradient) {
            node.setGradient(gradient);
        }

        @ReactProp(name = "gradientUnits")
        public void setGradientUnits(LinearGradientView node, int gradientUnits) {
            node.setGradientUnits(gradientUnits);
        }

        @ReactProp(name = "gradientTransform")
        public void setGradientTransform(LinearGradientView node, @Nullable ReadableArray matrixArray) {
            node.setGradientTransform(matrixArray);
        }
    }

    /* loaded from: classes2.dex */
    static class RadialGradientManager extends RenderableViewManager {
        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull View view) {
            super.addEventEmitters(reactContext, (VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ ReactShadowNode createShadowNodeInstance() {
            return super.createShadowNodeInstance();
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        @Nonnull
        protected /* bridge */ /* synthetic */ View createViewInstance(@Nonnull ThemedReactContext reactContext) {
            return super.createViewInstance(reactContext);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        protected /* bridge */ /* synthetic */ void onAfterUpdateTransaction(@Nonnull View node) {
            super.onAfterUpdateTransaction((VirtualView) node);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.ViewManager
        public /* bridge */ /* synthetic */ void onDropViewInstance(@Nonnull View view) {
            super.onDropViewInstance((VirtualView) view);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
        @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
        public /* bridge */ /* synthetic */ void setOpacity(@Nonnull View node, float opacity) {
            super.setOpacity((VirtualView) node, opacity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public RadialGradientManager() {
            super(SVGClass.RNSVGRadialGradient);
        }

        @ReactProp(name = "fx")
        public void setFx(RadialGradientView node, Dynamic fx) {
            node.setFx(fx);
        }

        @ReactProp(name = "fy")
        public void setFy(RadialGradientView node, Dynamic fy) {
            node.setFy(fy);
        }

        @ReactProp(name = "rx")
        public void setRx(RadialGradientView node, Dynamic rx) {
            node.setRx(rx);
        }

        @ReactProp(name = "ry")
        public void setRy(RadialGradientView node, Dynamic ry) {
            node.setRy(ry);
        }

        @ReactProp(name = "cx")
        public void setCx(RadialGradientView node, Dynamic cx) {
            node.setCx(cx);
        }

        @ReactProp(name = "cy")
        public void setCy(RadialGradientView node, Dynamic cy) {
            node.setCy(cy);
        }

        @ReactProp(name = "gradient")
        public void setGradient(RadialGradientView node, ReadableArray gradient) {
            node.setGradient(gradient);
        }

        @ReactProp(name = "gradientUnits")
        public void setGradientUnits(RadialGradientView node, int gradientUnits) {
            node.setGradientUnits(gradientUnits);
        }

        @ReactProp(name = "gradientTransform")
        public void setGradientTransform(RadialGradientView node, @Nullable ReadableArray matrixArray) {
            node.setGradientTransform(matrixArray);
        }
    }

    private RenderableViewManager(SVGClass svgclass) {
        this.svgClass = svgclass;
        this.mClassName = svgclass.toString();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return this.mClassName;
    }

    @ReactProp(name = "mask")
    public void setMask(VirtualView node, String mask) {
        node.setMask(mask);
    }

    @ReactProp(name = "markerStart")
    public void setMarkerStart(VirtualView node, String markerStart) {
        node.setMarkerStart(markerStart);
    }

    @ReactProp(name = "markerMid")
    public void setMarkerMid(VirtualView node, String markerMid) {
        node.setMarkerMid(markerMid);
    }

    @ReactProp(name = "markerEnd")
    public void setMarkerEnd(VirtualView node, String markerEnd) {
        node.setMarkerEnd(markerEnd);
    }

    @ReactProp(name = "clipPath")
    public void setClipPath(VirtualView node, String clipPath) {
        node.setClipPath(clipPath);
    }

    @ReactProp(name = "clipRule")
    public void setClipRule(VirtualView node, int clipRule) {
        node.setClipRule(clipRule);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
    public void setOpacity(@Nonnull VirtualView node, float opacity) {
        node.setOpacity(opacity);
    }

    @ReactProp(name = "fill")
    public void setFill(RenderableView node, @Nullable Dynamic fill) {
        node.setFill(fill);
    }

    @ReactProp(defaultFloat = 1.0f, name = "fillOpacity")
    public void setFillOpacity(RenderableView node, float fillOpacity) {
        node.setFillOpacity(fillOpacity);
    }

    @ReactProp(defaultInt = 1, name = "fillRule")
    public void setFillRule(RenderableView node, int fillRule) {
        node.setFillRule(fillRule);
    }

    @ReactProp(name = "stroke")
    public void setStroke(RenderableView node, @Nullable Dynamic strokeColors) {
        node.setStroke(strokeColors);
    }

    @ReactProp(defaultFloat = 1.0f, name = "strokeOpacity")
    public void setStrokeOpacity(RenderableView node, float strokeOpacity) {
        node.setStrokeOpacity(strokeOpacity);
    }

    @ReactProp(name = "strokeDasharray")
    public void setStrokeDasharray(RenderableView node, @Nullable ReadableArray strokeDasharray) {
        node.setStrokeDasharray(strokeDasharray);
    }

    @ReactProp(name = "strokeDashoffset")
    public void setStrokeDashoffset(RenderableView node, float strokeDashoffset) {
        node.setStrokeDashoffset(strokeDashoffset);
    }

    @ReactProp(name = "strokeWidth")
    public void setStrokeWidth(RenderableView node, Dynamic strokeWidth) {
        node.setStrokeWidth(strokeWidth);
    }

    @ReactProp(defaultFloat = 4.0f, name = "strokeMiterlimit")
    public void setStrokeMiterlimit(RenderableView node, float strokeMiterlimit) {
        node.setStrokeMiterlimit(strokeMiterlimit);
    }

    @ReactProp(defaultInt = 1, name = "strokeLinecap")
    public void setStrokeLinecap(RenderableView node, int strokeLinecap) {
        node.setStrokeLinecap(strokeLinecap);
    }

    @ReactProp(defaultInt = 1, name = "strokeLinejoin")
    public void setStrokeLinejoin(RenderableView node, int strokeLinejoin) {
        node.setStrokeLinejoin(strokeLinejoin);
    }

    @ReactProp(name = "vectorEffect")
    public void setVectorEffect(RenderableView node, int vectorEffect) {
        node.setVectorEffect(vectorEffect);
    }

    @ReactProp(name = "matrix")
    public void setMatrix(VirtualView node, Dynamic matrixArray) {
        node.setMatrix(matrixArray);
    }

    @ReactProp(name = ViewProps.TRANSFORM)
    public void setTransform(VirtualView node, Dynamic matrix) {
        if (matrix.getType() != ReadableType.Array) {
            return;
        }
        ReadableArray asArray = matrix.asArray();
        if (asArray == null) {
            resetTransformProperty(node);
        } else {
            setTransformProperty(node, asArray);
        }
        Matrix matrix2 = node.getMatrix();
        node.mTransform = matrix2;
        node.mTransformInvertible = matrix2.invert(node.mInvTransform);
    }

    @ReactProp(name = "propList")
    public void setPropList(RenderableView node, @Nullable ReadableArray propList) {
        node.setPropList(propList);
    }

    @ReactProp(name = "responsible")
    public void setResponsible(VirtualView node, boolean responsible) {
        node.setResponsible(responsible);
    }

    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(VirtualView view, String pointerEventsStr) {
        if (pointerEventsStr == null) {
            view.setPointerEvents(PointerEvents.AUTO);
        } else {
            view.setPointerEvents(PointerEvents.valueOf(pointerEventsStr.toUpperCase(Locale.US).replace("-", "_")));
        }
    }

    @ReactProp(name = ViewProps.ON_LAYOUT)
    public void setOnLayout(VirtualView node, boolean onLayout) {
        node.setOnLayout(onLayout);
    }

    @ReactProp(name = AppMeasurementSdk.ConditionalUserProperty.NAME)
    public void setName(VirtualView node, String name) {
        node.setName(name);
    }

    @ReactProp(name = "display")
    public void setDisplay(VirtualView node, String display) {
        node.setDisplay(display);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidateSvgView(VirtualView node) {
        SvgView svgView = node.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
        if (node instanceof TextView) {
            ((TextView) node).getTextContainer().clearChildCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@Nonnull ThemedReactContext reactContext, @Nonnull VirtualView view) {
        super.addEventEmitters(reactContext, (ThemedReactContext) view);
        view.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.horcrux.svg.RenderableViewManager.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view2, View view1) {
                if (view2 instanceof VirtualView) {
                    RenderableViewManager.this.invalidateSvgView((VirtualView) view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view2, View view1) {
                if (view2 instanceof VirtualView) {
                    RenderableViewManager.this.invalidateSvgView((VirtualView) view2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@Nonnull VirtualView node) {
        super.onAfterUpdateTransaction((RenderableViewManager) node);
        invalidateSvgView(node);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.horcrux.svg.RenderableViewManager$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass;

        static {
            int[] iArr = new int[SVGClass.values().length];
            $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass = iArr;
            try {
                iArr[SVGClass.RNSVGGroup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGPath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGCircle.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGEllipse.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGLine.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGRect.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGText.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGTSpan.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGTextPath.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGImage.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGClipPath.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGDefs.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGUse.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGSymbol.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGLinearGradient.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGRadialGradient.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGPattern.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGMask.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGMarker.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[SVGClass.RNSVGForeignObject.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            int[] iArr2 = new int[ReadableType.values().length];
            $SwitchMap$com$facebook$react$bridge$ReadableType = iArr2;
            try {
                iArr2[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    @Nonnull
    public VirtualView createViewInstance(@Nonnull ThemedReactContext reactContext) {
        switch (AnonymousClass2.$SwitchMap$com$horcrux$svg$RenderableViewManager$SVGClass[this.svgClass.ordinal()]) {
            case 1:
                return new GroupView(reactContext);
            case 2:
                return new PathView(reactContext);
            case 3:
                return new CircleView(reactContext);
            case 4:
                return new EllipseView(reactContext);
            case 5:
                return new LineView(reactContext);
            case 6:
                return new RectView(reactContext);
            case 7:
                return new TextView(reactContext);
            case 8:
                return new TSpanView(reactContext);
            case 9:
                return new TextPathView(reactContext);
            case 10:
                return new ImageView(reactContext);
            case 11:
                return new ClipPathView(reactContext);
            case 12:
                return new DefsView(reactContext);
            case 13:
                return new UseView(reactContext);
            case 14:
                return new SymbolView(reactContext);
            case 15:
                return new LinearGradientView(reactContext);
            case 16:
                return new RadialGradientView(reactContext);
            case 17:
                return new PatternView(reactContext);
            case 18:
                return new MaskView(reactContext);
            case 19:
                return new MarkerView(reactContext);
            case 20:
                return new ForeignObjectView(reactContext);
            default:
                throw new IllegalStateException("Unexpected type " + this.svgClass.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setRenderableView(int tag, RenderableView svg) {
        mTagToRenderableView.put(tag, svg);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(tag);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(tag);
        }
    }

    static void runWhenViewIsAvailable(int tag, Runnable task) {
        mTagToRunnable.put(tag, task);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static RenderableView getRenderableViewByTag(int tag) {
        return mTagToRenderableView.get(tag);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@Nonnull VirtualView view) {
        super.onDropViewInstance((RenderableViewManager) view);
        mTagToRenderableView.remove(view.getId());
    }
}
