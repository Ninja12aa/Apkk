package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: OutlinedTextField.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÖ\u0001\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b2\u0019\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0017H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0087\u0002\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020'2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010*\u001a\u00020\u00102\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u00105\u001a\u000206H\u0007¢\u0006\u0002\u00107\u001a\u0087\u0002\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u0002082\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020'2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010*\u001a\u00020\u00102\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u00105\u001a\u000206H\u0007¢\u0006\u0002\u00109\u001a\u009d\u0002\u0010:\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010&\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u0002022\u0006\u0010+\u001a\u00020,2\u0006\u00103\u001a\u0002042\u0019\u0010;\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0002\b\b2\u0013\u0010<\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bB\u0010C\u001aM\u0010D\u001a\u0002022\u0006\u0010E\u001a\u0002022\u0006\u0010F\u001a\u0002022\u0006\u0010G\u001a\u0002022\u0006\u0010H\u001a\u0002022\u0006\u0010I\u001a\u0002022\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bM\u0010N\u001aE\u0010O\u001a\u0002022\u0006\u0010P\u001a\u0002022\u0006\u0010Q\u001a\u0002022\u0006\u0010R\u001a\u0002022\u0006\u0010S\u001a\u0002022\u0006\u0010T\u001a\u0002022\u0006\u0010J\u001a\u00020KH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bU\u0010V\u001a!\u0010W\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bX\u0010Y\u001a9\u0010Z\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0017H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b[\u0010\\\u001al\u0010]\u001a\u00020\u0005*\u00020^2\u0006\u0010_\u001a\u0002022\u0006\u0010`\u001a\u0002022\b\u0010a\u001a\u0004\u0018\u00010b2\b\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010d\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010b2\b\u0010f\u001a\u0004\u0018\u00010b2\u0006\u0010g\u001a\u00020b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\u0015H\u0002\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u0013\u0010\u0003\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006h"}, d2 = {"OutlinedTextFieldInnerPadding", "Landroidx/compose/ui/unit/Dp;", "F", "OutlinedTextFieldTopPadding", "IconsWithTextFieldLayout", "", "textField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "label", "leading", "trailing", "singleLine", "", "leadingColor", "Landroidx/compose/ui/graphics/Color;", "trailingColor", "animationProgress", "", "onLabelMeasured", "Landroidx/compose/ui/geometry/Size;", "shape", "Landroidx/compose/ui/graphics/Shape;", "borderWidth", "borderColor", "labelSize", "IconsWithTextFieldLayout-T2E5_Oc", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZJJFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;FJJLandroidx/compose/runtime/Composer;II)V", "OutlinedTextField", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "modifier", "enabled", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "leadingIcon", "trailingIcon", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "maxLines", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "OutlinedTextFieldLayout", "decoratedPlaceholder", "decoratedLabel", "labelProgress", "indicatorWidth", "indicatorColor", "cursorColor", "backgroundColor", "OutlinedTextFieldLayout-uBqXD2s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/text/TextStyle;ZILandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFFJJJLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;IIII)V", "calculateHeight", "leadingPlaceableHeight", "trailingPlaceableHeight", "textFieldPlaceableHeight", "labelPlaceableHeight", "placeholderPlaceableHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-MK6IjOU", "(IIIIIJF)I", "calculateWidth", "leadingPlaceableWidth", "trailingPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "calculateWidth-VsPV1Ek", "(IIIIIJ)I", "outlineCutout", "outlineCutout-d16Qtg0", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "outlinedBorder", "outlinedBorder-gLEpSso", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;FJJ)Landroidx/compose/ui/Modifier;", "place", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "borderPlaceable", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class OutlinedTextFieldKt {
    private static final float OutlinedTextFieldInnerPadding = Dp.m3412constructorimpl(4);
    private static final float OutlinedTextFieldTopPadding = Dp.m3412constructorimpl(8);

    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b6, code lost:
    
        if (r0.changed(r86) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        TextFieldColors textFieldColors2;
        boolean z5;
        Modifier modifier2;
        boolean z6;
        TextStyle textStyle2;
        Function2<? super Composer, ? super Integer, Unit> function25;
        Function2<? super Composer, ? super Integer, Unit> function26;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i18;
        int i19;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        CornerBasedShape cornerBasedShape;
        boolean z7;
        MutableInteractionSource mutableInteractionSource4;
        TextFieldColors textFieldColors3;
        Shape shape2;
        int i20;
        boolean z8;
        Modifier modifier3;
        KeyboardActions keyboardActions3;
        VisualTransformation visualTransformation2;
        boolean z9;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Function2<? super Composer, ? super Integer, Unit> function28;
        TextStyle textStyle3;
        Object rememberedValue;
        KeyboardActions keyboardActions4;
        boolean changed;
        Object rememberedValue2;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions5;
        final boolean z10;
        final VisualTransformation visualTransformation3;
        final Function2<? super Composer, ? super Integer, Unit> function29;
        final MutableInteractionSource mutableInteractionSource5;
        final Shape shape3;
        final TextFieldColors textFieldColors4;
        final int i21;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final boolean z11;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final TextStyle textStyle4;
        final boolean z12;
        final Modifier modifier4;
        ScopeUpdateScope endRestartGroup;
        int i22;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(1961393918);
        ComposerKt.sourceInformation(startRestartGroup, "C(OutlinedTextField)P(17,10,9,1,12,15,6,11,7,16,3,18,5,4,14,8,2,13)138@7579L7,149@8139L39,150@8213L6,151@8275L25,153@8336L57,160@8594L137,156@8463L787:OutlinedTextField.kt#jmzs0o");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (startRestartGroup.changed(value) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 112) == 0) {
            i5 |= startRestartGroup.changed(onValueChange) ? 32 : 16;
        }
        int i23 = i4 & 4;
        if (i23 != 0) {
            i5 |= 384;
        } else if ((i2 & 896) == 0) {
            i5 |= startRestartGroup.changed(modifier) ? 256 : 128;
            i6 = i4 & 8;
            int i24 = 2048;
            if (i6 == 0) {
                i5 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i5 |= startRestartGroup.changed(z) ? 2048 : 1024;
                i7 = i4 & 16;
                if (i7 != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & 57344) == 0) {
                    i5 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                }
                if ((i2 & Opcodes.ASM7) == 0) {
                    i5 |= ((i4 & 32) == 0 && startRestartGroup.changed(textStyle)) ? 131072 : 65536;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i5 |= startRestartGroup.changed(function2) ? 1048576 : 524288;
                }
                i9 = i4 & 128;
                if (i9 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i5 |= startRestartGroup.changed(function22) ? 8388608 : 4194304;
                }
                i10 = i4 & 256;
                if (i10 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(function23) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i11 = i4 & 512;
                if (i11 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(function24) ? 536870912 : 268435456;
                }
                i12 = i4 & 1024;
                if (i12 != 0) {
                    i13 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    i13 = i3 | (startRestartGroup.changed(z3) ? 4 : 2);
                } else {
                    i13 = i3;
                }
                i14 = i4 & 2048;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i3 & 112) == 0) {
                    i13 |= startRestartGroup.changed(visualTransformation) ? 32 : 16;
                }
                if ((i3 & 896) == 0) {
                    if ((i4 & 4096) == 0 && startRestartGroup.changed(keyboardOptions)) {
                        i22 = 256;
                        i13 |= i22;
                    }
                    i22 = 128;
                    i13 |= i22;
                }
                if ((i3 & 7168) == 0) {
                    if ((i4 & 8192) != 0) {
                    }
                    i24 = 1024;
                    i13 |= i24;
                }
                int i25 = i13;
                i15 = i4 & 16384;
                if (i15 != 0) {
                    i25 |= CpioConstants.C_ISBLK;
                } else if ((i3 & 57344) == 0) {
                    i25 |= startRestartGroup.changed(z4) ? 16384 : 8192;
                }
                i16 = i4 & 32768;
                if (i16 != 0) {
                    i25 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & Opcodes.ASM7) == 0) {
                    i25 |= startRestartGroup.changed(i) ? 131072 : 65536;
                }
                i17 = i4 & 65536;
                if (i17 != 0) {
                    i25 |= 1572864;
                } else if ((i3 & 3670016) == 0) {
                    i25 |= startRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
                }
                if ((i3 & 29360128) == 0) {
                    i25 |= ((i4 & 131072) == 0 && startRestartGroup.changed(shape)) ? 8388608 : 4194304;
                }
                if ((i3 & 234881024) == 0) {
                    textFieldColors2 = textFieldColors;
                    i25 |= ((i4 & 262144) == 0 && startRestartGroup.changed(textFieldColors2)) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                } else {
                    textFieldColors2 = textFieldColors;
                }
                if (((i5 & 1533916891) ^ 306783378) == 0 || ((i25 & 191739611) ^ 38347922) != 0 || !startRestartGroup.getSkipping()) {
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                        Modifier.Companion companion = i23 != 0 ? Modifier.INSTANCE : modifier;
                        boolean z13 = i6 != 0 ? true : z;
                        z5 = i7 != 0 ? false : z2;
                        if ((i4 & 32) != 0) {
                            ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
                            modifier2 = companion;
                            z6 = z13;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localTextStyle);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            textStyle2 = (TextStyle) consume;
                            i5 &= -458753;
                        } else {
                            modifier2 = companion;
                            z6 = z13;
                            textStyle2 = textStyle;
                        }
                        function25 = i8 != 0 ? null : function2;
                        function26 = i9 != 0 ? null : function22;
                        Function2<? super Composer, ? super Integer, Unit> function213 = i10 != 0 ? null : function23;
                        Function2<? super Composer, ? super Integer, Unit> function214 = i11 != 0 ? null : function24;
                        boolean z14 = i12 != 0 ? false : z3;
                        VisualTransformation none = i14 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                        if ((i4 & 4096) != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            i25 &= -897;
                        } else {
                            keyboardOptions2 = keyboardOptions;
                        }
                        TextStyle textStyle5 = textStyle2;
                        if ((i4 & 8192) != 0) {
                            keyboardActions2 = KeyboardActions.INSTANCE.getDefault();
                            i25 &= -7169;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        boolean z15 = i15 != 0 ? false : z4;
                        i18 = i16 != 0 ? Integer.MAX_VALUE : i;
                        KeyboardActions keyboardActions6 = keyboardActions2;
                        if (i17 != 0) {
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            Object rememberedValue3 = startRestartGroup.rememberedValue();
                            i19 = i5;
                            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            startRestartGroup.endReplaceableGroup();
                            mutableInteractionSource2 = (MutableInteractionSource) rememberedValue3;
                        } else {
                            i19 = i5;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i4 & 131072) != 0) {
                            mutableInteractionSource3 = mutableInteractionSource2;
                            cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall();
                            i25 = (-29360129) & i25;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                            cornerBasedShape = shape;
                        }
                        if ((262144 & i4) != 0) {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            shape2 = cornerBasedShape;
                            textFieldColors3 = TextFieldDefaults.INSTANCE.m1054outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, 0, 48, 2097151);
                            i20 = i25 & (-234881025);
                            z8 = z15;
                            modifier3 = modifier2;
                            z7 = z6;
                        } else {
                            z7 = z6;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            textFieldColors3 = textFieldColors;
                            shape2 = cornerBasedShape;
                            i20 = i25;
                            z8 = z15;
                            modifier3 = modifier2;
                        }
                        keyboardActions3 = keyboardActions6;
                        visualTransformation2 = none;
                        z9 = z14;
                        function27 = function214;
                        function28 = function213;
                        textStyle3 = textStyle5;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i4 & 4096) != 0) {
                            i25 &= -897;
                        }
                        if ((i4 & 8192) != 0) {
                            i25 &= -7169;
                        }
                        if ((i4 & 131072) != 0) {
                            i25 &= -29360129;
                        }
                        if ((262144 & i4) != 0) {
                            i25 &= -234881025;
                        }
                        modifier3 = modifier;
                        z5 = z2;
                        textStyle3 = textStyle;
                        function25 = function2;
                        function26 = function22;
                        function28 = function23;
                        function27 = function24;
                        z9 = z3;
                        keyboardOptions2 = keyboardOptions;
                        keyboardActions3 = keyboardActions;
                        z8 = z4;
                        i18 = i;
                        mutableInteractionSource4 = mutableInteractionSource;
                        shape2 = shape;
                        textFieldColors3 = textFieldColors;
                        i19 = i5;
                        i20 = i25;
                        z7 = z;
                        visualTransformation2 = visualTransformation;
                    }
                    startRestartGroup.endDefaults();
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        keyboardActions4 = keyboardActions3;
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(value, 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    } else {
                        keyboardActions4 = keyboardActions3;
                    }
                    startRestartGroup.endReplaceableGroup();
                    final MutableState mutableState = (MutableState) rememberedValue;
                    TextFieldValue m3269copy3r_uNRQ$default = TextFieldValue.m3269copy3r_uNRQ$default(m949OutlinedTextField$lambda2(mutableState), value, 0L, (TextRange) null, 6, (Object) null);
                    startRestartGroup.startReplaceableGroup(-3686095);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(mutableState) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$2$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                mutableState.setValue(it);
                                if (Intrinsics.areEqual(value, it.getText())) {
                                    return;
                                }
                                onValueChange.invoke(it.getText());
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    startRestartGroup.endReplaceableGroup();
                    OutlinedTextField(m3269copy3r_uNRQ$default, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions4, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
                    keyboardOptions3 = keyboardOptions4;
                    keyboardActions5 = keyboardActions4;
                    z10 = z9;
                    visualTransformation3 = visualTransformation2;
                    function29 = function26;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    shape3 = shape2;
                    textFieldColors4 = textFieldColors3;
                    i21 = i18;
                    function210 = function28;
                    function211 = function27;
                    z11 = z5;
                    function212 = function25;
                    textStyle4 = textStyle3;
                    z12 = z7;
                    modifier4 = modifier3;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    modifier4 = modifier;
                    z12 = z;
                    z11 = z2;
                    textStyle4 = textStyle;
                    function212 = function2;
                    function29 = function22;
                    function210 = function23;
                    function211 = function24;
                    z10 = z3;
                    visualTransformation3 = visualTransformation;
                    keyboardOptions3 = keyboardOptions;
                    keyboardActions5 = keyboardActions;
                    z8 = z4;
                    i21 = i;
                    mutableInteractionSource5 = mutableInteractionSource;
                    shape3 = shape;
                    textFieldColors4 = textFieldColors2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                }
                final boolean z16 = z8;
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i26) {
                        OutlinedTextFieldKt.OutlinedTextField(value, onValueChange, modifier4, z12, z11, textStyle4, function212, function29, function210, function211, z10, visualTransformation3, keyboardOptions3, keyboardActions5, z16, i21, mutableInteractionSource5, shape3, textFieldColors4, composer2, i2 | 1, i3, i4);
                    }
                });
                return;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
            }
            if ((i2 & Opcodes.ASM7) == 0) {
            }
            i8 = i4 & 64;
            if (i8 != 0) {
            }
            i9 = i4 & 128;
            if (i9 != 0) {
            }
            i10 = i4 & 256;
            if (i10 != 0) {
            }
            i11 = i4 & 512;
            if (i11 != 0) {
            }
            i12 = i4 & 1024;
            if (i12 != 0) {
            }
            i14 = i4 & 2048;
            if (i14 != 0) {
            }
            if ((i3 & 896) == 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            int i252 = i13;
            i15 = i4 & 16384;
            if (i15 != 0) {
            }
            i16 = i4 & 32768;
            if (i16 != 0) {
            }
            i17 = i4 & 65536;
            if (i17 != 0) {
            }
            if ((i3 & 29360128) == 0) {
            }
            if ((i3 & 234881024) == 0) {
            }
            if (((i5 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i23 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if ((i4 & 32) != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if ((i4 & 4096) != 0) {
            }
            TextStyle textStyle52 = textStyle2;
            if ((i4 & 8192) != 0) {
            }
            if (i15 != 0) {
            }
            if (i16 != 0) {
            }
            KeyboardActions keyboardActions62 = keyboardActions2;
            if (i17 != 0) {
            }
            if ((i4 & 131072) != 0) {
            }
            if ((262144 & i4) != 0) {
            }
            keyboardActions3 = keyboardActions62;
            visualTransformation2 = none;
            z9 = z14;
            function27 = function214;
            function28 = function213;
            textStyle3 = textStyle52;
            startRestartGroup.endDefaults();
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            final MutableState<TextFieldValue> mutableState2 = (MutableState) rememberedValue;
            TextFieldValue m3269copy3r_uNRQ$default2 = TextFieldValue.m3269copy3r_uNRQ$default(m949OutlinedTextField$lambda2(mutableState2), value, 0L, (TextRange) null, 6, (Object) null);
            startRestartGroup.startReplaceableGroup(-3686095);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(mutableState2) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
            KeyboardOptions keyboardOptions42 = keyboardOptions2;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$2$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                    invoke2(textFieldValue);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TextFieldValue it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    mutableState2.setValue(it);
                    if (Intrinsics.areEqual(value, it.getText())) {
                        return;
                    }
                    onValueChange.invoke(it.getText());
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue2);
            startRestartGroup.endReplaceableGroup();
            OutlinedTextField(m3269copy3r_uNRQ$default2, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions42, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
            keyboardOptions3 = keyboardOptions42;
            keyboardActions5 = keyboardActions4;
            z10 = z9;
            visualTransformation3 = visualTransformation2;
            function29 = function26;
            mutableInteractionSource5 = mutableInteractionSource4;
            shape3 = shape2;
            textFieldColors4 = textFieldColors3;
            i21 = i18;
            function210 = function28;
            function211 = function27;
            z11 = z5;
            function212 = function25;
            textStyle4 = textStyle3;
            z12 = z7;
            modifier4 = modifier3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i6 = i4 & 8;
        int i242 = 2048;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        if (i7 != 0) {
        }
        if ((i2 & Opcodes.ASM7) == 0) {
        }
        i8 = i4 & 64;
        if (i8 != 0) {
        }
        i9 = i4 & 128;
        if (i9 != 0) {
        }
        i10 = i4 & 256;
        if (i10 != 0) {
        }
        i11 = i4 & 512;
        if (i11 != 0) {
        }
        i12 = i4 & 1024;
        if (i12 != 0) {
        }
        i14 = i4 & 2048;
        if (i14 != 0) {
        }
        if ((i3 & 896) == 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        int i2522 = i13;
        i15 = i4 & 16384;
        if (i15 != 0) {
        }
        i16 = i4 & 32768;
        if (i16 != 0) {
        }
        i17 = i4 & 65536;
        if (i17 != 0) {
        }
        if ((i3 & 29360128) == 0) {
        }
        if ((i3 & 234881024) == 0) {
        }
        if (((i5 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i23 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if ((i4 & 32) != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if ((i4 & 4096) != 0) {
        }
        TextStyle textStyle522 = textStyle2;
        if ((i4 & 8192) != 0) {
        }
        if (i15 != 0) {
        }
        if (i16 != 0) {
        }
        KeyboardActions keyboardActions622 = keyboardActions2;
        if (i17 != 0) {
        }
        if ((i4 & 131072) != 0) {
        }
        if ((262144 & i4) != 0) {
        }
        keyboardActions3 = keyboardActions622;
        visualTransformation2 = none;
        z9 = z14;
        function27 = function214;
        function28 = function213;
        textStyle3 = textStyle522;
        startRestartGroup.endDefaults();
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        final MutableState<TextFieldValue> mutableState22 = (MutableState) rememberedValue;
        TextFieldValue m3269copy3r_uNRQ$default22 = TextFieldValue.m3269copy3r_uNRQ$default(m949OutlinedTextField$lambda2(mutableState22), value, 0L, (TextRange) null, 6, (Object) null);
        startRestartGroup.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(mutableState22) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
        KeyboardOptions keyboardOptions422 = keyboardOptions2;
        rememberedValue2 = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                invoke2(textFieldValue);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TextFieldValue it) {
                Intrinsics.checkNotNullParameter(it, "it");
                mutableState22.setValue(it);
                if (Intrinsics.areEqual(value, it.getText())) {
                    return;
                }
                onValueChange.invoke(it.getText());
            }
        };
        startRestartGroup.updateRememberedValue(rememberedValue2);
        startRestartGroup.endReplaceableGroup();
        OutlinedTextField(m3269copy3r_uNRQ$default22, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions422, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
        keyboardOptions3 = keyboardOptions422;
        keyboardActions5 = keyboardActions4;
        z10 = z9;
        visualTransformation3 = visualTransformation2;
        function29 = function26;
        mutableInteractionSource5 = mutableInteractionSource4;
        shape3 = shape2;
        textFieldColors4 = textFieldColors3;
        i21 = i18;
        function210 = function28;
        function211 = function27;
        z11 = z5;
        function212 = function25;
        textStyle4 = textStyle3;
        z12 = z7;
        modifier4 = modifier3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* renamed from: OutlinedTextField$lambda-2, reason: not valid java name */
    private static final TextFieldValue m949OutlinedTextField$lambda2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b4, code lost:
    
        if (r10.changed(r85) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Shape shape2;
        TextFieldColors textFieldColors2;
        boolean z5;
        Modifier modifier2;
        boolean z6;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        int i18;
        Function2<? super Composer, ? super Integer, Unit> function25;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        boolean z7;
        int i19;
        KeyboardActions keyboardActions3;
        Function2<? super Composer, ? super Integer, Unit> function26;
        TextFieldColors textFieldColors3;
        MutableInteractionSource mutableInteractionSource3;
        boolean z8;
        TextStyle textStyle3;
        VisualTransformation visualTransformation2;
        KeyboardOptions keyboardOptions3;
        Function2<? super Composer, ? super Integer, Unit> function27;
        boolean z9;
        Function2<? super Composer, ? super Integer, Unit> function28;
        Function2<? super Composer, ? super Integer, Unit> function29;
        Shape shape3;
        Composer composer2;
        final int i20;
        final MutableInteractionSource mutableInteractionSource4;
        final Shape shape4;
        final TextFieldColors textFieldColors4;
        final Modifier modifier4;
        final boolean z10;
        final TextStyle textStyle4;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function2<? super Composer, ? super Integer, Unit> function211;
        final Function2<? super Composer, ? super Integer, Unit> function212;
        final Function2<? super Composer, ? super Integer, Unit> function213;
        final boolean z11;
        final VisualTransformation visualTransformation3;
        final KeyboardOptions keyboardOptions4;
        final KeyboardActions keyboardActions4;
        final boolean z12;
        final boolean z13;
        int i21;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(1961400318);
        ComposerKt.sourceInformation(startRestartGroup, "C(OutlinedTextField)P(17,10,9,1,12,15,6,11,7,16,3,18,5,4,14,8,2,13)254@13995L7,265@14549L39,266@14623L6,267@14685L25,269@14719L681:OutlinedTextField.kt#jmzs0o");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (startRestartGroup.changed(value) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 112) == 0) {
            i5 |= startRestartGroup.changed(onValueChange) ? 32 : 16;
        }
        int i22 = i4 & 4;
        if (i22 != 0) {
            i5 |= 384;
        } else if ((i2 & 896) == 0) {
            i5 |= startRestartGroup.changed(modifier) ? 256 : 128;
            i6 = i4 & 8;
            int i23 = 2048;
            if (i6 == 0) {
                i5 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i5 |= startRestartGroup.changed(z) ? 2048 : 1024;
                i7 = i4 & 16;
                if (i7 != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & 57344) == 0) {
                    i5 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                }
                if ((i2 & Opcodes.ASM7) == 0) {
                    i5 |= ((i4 & 32) == 0 && startRestartGroup.changed(textStyle)) ? 131072 : 65536;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i5 |= startRestartGroup.changed(function2) ? 1048576 : 524288;
                }
                i9 = i4 & 128;
                if (i9 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i5 |= startRestartGroup.changed(function22) ? 8388608 : 4194304;
                }
                i10 = i4 & 256;
                if (i10 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(function23) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i11 = i4 & 512;
                if (i11 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(function24) ? 536870912 : 268435456;
                }
                i12 = i4 & 1024;
                if (i12 != 0) {
                    i13 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    i13 = i3 | (startRestartGroup.changed(z3) ? 4 : 2);
                } else {
                    i13 = i3;
                }
                i14 = i4 & 2048;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i3 & 112) == 0) {
                    i13 |= startRestartGroup.changed(visualTransformation) ? 32 : 16;
                }
                if ((i3 & 896) == 0) {
                    if ((i4 & 4096) == 0 && startRestartGroup.changed(keyboardOptions)) {
                        i21 = 256;
                        i13 |= i21;
                    }
                    i21 = 128;
                    i13 |= i21;
                }
                if ((i3 & 7168) == 0) {
                    if ((i4 & 8192) != 0) {
                    }
                    i23 = 1024;
                    i13 |= i23;
                }
                int i24 = i13;
                i15 = i4 & 16384;
                if (i15 != 0) {
                    i24 |= CpioConstants.C_ISBLK;
                } else if ((i3 & 57344) == 0) {
                    i24 |= startRestartGroup.changed(z4) ? 16384 : 8192;
                }
                i16 = i4 & 32768;
                if (i16 != 0) {
                    i24 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & Opcodes.ASM7) == 0) {
                    i24 |= startRestartGroup.changed(i) ? 131072 : 65536;
                }
                i17 = i4 & 65536;
                if (i17 != 0) {
                    i24 |= 1572864;
                } else if ((i3 & 3670016) == 0) {
                    i24 |= startRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
                }
                if ((i3 & 29360128) == 0) {
                    shape2 = shape;
                    i24 |= ((i4 & 131072) == 0 && startRestartGroup.changed(shape2)) ? 8388608 : 4194304;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 234881024) == 0) {
                    textFieldColors2 = textFieldColors;
                    i24 |= ((i4 & 262144) == 0 && startRestartGroup.changed(textFieldColors2)) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                } else {
                    textFieldColors2 = textFieldColors;
                }
                if (((i5 & 1533916891) ^ 306783378) == 0 || ((i24 & 191739611) ^ 38347922) != 0 || !startRestartGroup.getSkipping()) {
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                        Modifier.Companion companion = i22 != 0 ? Modifier.INSTANCE : modifier;
                        boolean z14 = i6 != 0 ? true : z;
                        z5 = i7 != 0 ? false : z2;
                        if ((i4 & 32) != 0) {
                            ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
                            modifier2 = companion;
                            z6 = z14;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localTextStyle);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            textStyle2 = (TextStyle) consume;
                            i5 &= -458753;
                        } else {
                            modifier2 = companion;
                            z6 = z14;
                            textStyle2 = textStyle;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function214 = i8 != 0 ? null : function2;
                        Function2<? super Composer, ? super Integer, Unit> function215 = i9 != 0 ? null : function22;
                        Function2<? super Composer, ? super Integer, Unit> function216 = i10 != 0 ? null : function23;
                        Function2<? super Composer, ? super Integer, Unit> function217 = i11 == 0 ? function24 : null;
                        boolean z15 = i12 != 0 ? false : z3;
                        VisualTransformation none = i14 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                        if ((i4 & 4096) != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            i24 &= -897;
                        } else {
                            keyboardOptions2 = keyboardOptions;
                        }
                        int i25 = i5;
                        if ((i4 & 8192) != 0) {
                            keyboardActions2 = new KeyboardActions(null, null, null, null, null, null, 63, null);
                            i24 &= -7169;
                        } else {
                            keyboardActions2 = keyboardActions;
                        }
                        boolean z16 = i15 != 0 ? false : z4;
                        i18 = i16 != 0 ? Integer.MAX_VALUE : i;
                        KeyboardActions keyboardActions5 = keyboardActions2;
                        if (i17 != 0) {
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            function25 = function216;
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            startRestartGroup.endReplaceableGroup();
                            mutableInteractionSource2 = (MutableInteractionSource) rememberedValue;
                        } else {
                            function25 = function216;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i4 & 131072) != 0) {
                            i24 &= -29360129;
                            shape2 = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall();
                        }
                        if ((262144 & i4) != 0) {
                            i24 &= -234881025;
                            modifier3 = modifier2;
                            z7 = z6;
                            keyboardActions3 = keyboardActions5;
                            function26 = function25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textFieldColors3 = TextFieldDefaults.INSTANCE.m1054outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, 0, 48, 2097151);
                            z8 = z15;
                            textStyle3 = textStyle2;
                            visualTransformation2 = none;
                            keyboardOptions3 = keyboardOptions2;
                            function27 = function215;
                            z9 = z16;
                            function28 = function217;
                            function29 = function214;
                            shape3 = shape2;
                            i19 = i25;
                            startRestartGroup.endDefaults();
                            TextFieldType textFieldType = TextFieldType.Outlined;
                            int i26 = i19 >> 6;
                            int i27 = i19 << 9;
                            int i28 = (i26 & 896) | (i26 & 112) | 6 | (i27 & 7168) | (i27 & 57344) | (i27 & Opcodes.ASM7);
                            int i29 = i24 << 6;
                            int i30 = i19 << 6;
                            int i31 = i28 | (i29 & 3670016) | (i30 & 29360128) | (i30 & 234881024) | (i30 & 1879048192);
                            int i32 = i24 << 3;
                            composer2 = startRestartGroup;
                            i20 = i18;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            shape4 = shape3;
                            textFieldColors4 = textFieldColors3;
                            TextFieldImplKt.TextFieldImpl(textFieldType, z7, z5, value, onValueChange, modifier3, z9, textStyle3, function29, function27, function26, function28, z8, visualTransformation2, keyboardOptions3, keyboardActions3, i20, mutableInteractionSource4, shape4, textFieldColors4, composer2, i31, ((i19 >> 24) & 126) | (i29 & 896) | (i29 & 7168) | (i29 & 57344) | (KeyboardActions.$stable << 15) | (i29 & Opcodes.ASM7) | (i32 & 3670016) | (i32 & 29360128) | (i32 & 234881024) | (i32 & 1879048192), 0);
                            modifier4 = modifier3;
                            z10 = z7;
                            textStyle4 = textStyle3;
                            function210 = function29;
                            function211 = function27;
                            function212 = function26;
                            function213 = function28;
                            z11 = z8;
                            visualTransformation3 = visualTransformation2;
                            keyboardOptions4 = keyboardOptions3;
                            keyboardActions4 = keyboardActions3;
                            z12 = z9;
                            z13 = z5;
                        } else {
                            modifier3 = modifier2;
                            z7 = z6;
                            i19 = i25;
                            keyboardActions3 = keyboardActions5;
                            function26 = function25;
                            textFieldColors3 = textFieldColors;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            z8 = z15;
                            textStyle3 = textStyle2;
                            visualTransformation2 = none;
                            keyboardOptions3 = keyboardOptions2;
                            function27 = function215;
                            z9 = z16;
                            function28 = function217;
                            function29 = function214;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i4 & 4096) != 0) {
                            i24 &= -897;
                        }
                        if ((i4 & 8192) != 0) {
                            i24 &= -7169;
                        }
                        if ((i4 & 131072) != 0) {
                            i24 &= -29360129;
                        }
                        if ((262144 & i4) != 0) {
                            i24 &= -234881025;
                        }
                        modifier3 = modifier;
                        z7 = z;
                        z5 = z2;
                        textStyle3 = textStyle;
                        function29 = function2;
                        function27 = function22;
                        function26 = function23;
                        function28 = function24;
                        z8 = z3;
                        visualTransformation2 = visualTransformation;
                        keyboardOptions3 = keyboardOptions;
                        keyboardActions3 = keyboardActions;
                        z9 = z4;
                        i18 = i;
                        mutableInteractionSource3 = mutableInteractionSource;
                        textFieldColors3 = textFieldColors;
                        i19 = i5;
                    }
                    shape3 = shape2;
                    startRestartGroup.endDefaults();
                    TextFieldType textFieldType2 = TextFieldType.Outlined;
                    int i262 = i19 >> 6;
                    int i272 = i19 << 9;
                    int i282 = (i262 & 896) | (i262 & 112) | 6 | (i272 & 7168) | (i272 & 57344) | (i272 & Opcodes.ASM7);
                    int i292 = i24 << 6;
                    int i302 = i19 << 6;
                    int i312 = i282 | (i292 & 3670016) | (i302 & 29360128) | (i302 & 234881024) | (i302 & 1879048192);
                    int i322 = i24 << 3;
                    composer2 = startRestartGroup;
                    i20 = i18;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    shape4 = shape3;
                    textFieldColors4 = textFieldColors3;
                    TextFieldImplKt.TextFieldImpl(textFieldType2, z7, z5, value, onValueChange, modifier3, z9, textStyle3, function29, function27, function26, function28, z8, visualTransformation2, keyboardOptions3, keyboardActions3, i20, mutableInteractionSource4, shape4, textFieldColors4, composer2, i312, ((i19 >> 24) & 126) | (i292 & 896) | (i292 & 7168) | (i292 & 57344) | (KeyboardActions.$stable << 15) | (i292 & Opcodes.ASM7) | (i322 & 3670016) | (i322 & 29360128) | (i322 & 234881024) | (i322 & 1879048192), 0);
                    modifier4 = modifier3;
                    z10 = z7;
                    textStyle4 = textStyle3;
                    function210 = function29;
                    function211 = function27;
                    function212 = function26;
                    function213 = function28;
                    z11 = z8;
                    visualTransformation3 = visualTransformation2;
                    keyboardOptions4 = keyboardOptions3;
                    keyboardActions4 = keyboardActions3;
                    z12 = z9;
                    z13 = z5;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    modifier4 = modifier;
                    z10 = z;
                    z13 = z2;
                    textStyle4 = textStyle;
                    function210 = function2;
                    function211 = function22;
                    function212 = function23;
                    z11 = z3;
                    keyboardOptions4 = keyboardOptions;
                    z12 = z4;
                    i20 = i;
                    mutableInteractionSource4 = mutableInteractionSource;
                    composer2 = startRestartGroup;
                    textFieldColors4 = textFieldColors2;
                    shape4 = shape2;
                    function213 = function24;
                    visualTransformation3 = visualTransformation;
                    keyboardActions4 = keyboardActions;
                }
                ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                }
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextField$5
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i33) {
                        OutlinedTextFieldKt.OutlinedTextField(TextFieldValue.this, onValueChange, modifier4, z10, z13, textStyle4, function210, function211, function212, function213, z11, visualTransformation3, keyboardOptions4, keyboardActions4, z12, i20, mutableInteractionSource4, shape4, textFieldColors4, composer3, i2 | 1, i3, i4);
                    }
                });
                return;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
            }
            if ((i2 & Opcodes.ASM7) == 0) {
            }
            i8 = i4 & 64;
            if (i8 != 0) {
            }
            i9 = i4 & 128;
            if (i9 != 0) {
            }
            i10 = i4 & 256;
            if (i10 != 0) {
            }
            i11 = i4 & 512;
            if (i11 != 0) {
            }
            i12 = i4 & 1024;
            if (i12 != 0) {
            }
            i14 = i4 & 2048;
            if (i14 != 0) {
            }
            if ((i3 & 896) == 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            int i242 = i13;
            i15 = i4 & 16384;
            if (i15 != 0) {
            }
            i16 = i4 & 32768;
            if (i16 != 0) {
            }
            i17 = i4 & 65536;
            if (i17 != 0) {
            }
            if ((i3 & 29360128) == 0) {
            }
            if ((i3 & 234881024) == 0) {
            }
            if (((i5 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i22 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if ((i4 & 32) != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 == 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if ((i4 & 4096) != 0) {
            }
            int i252 = i5;
            if ((i4 & 8192) != 0) {
            }
            if (i15 != 0) {
            }
            if (i16 != 0) {
            }
            KeyboardActions keyboardActions52 = keyboardActions2;
            if (i17 != 0) {
            }
            if ((i4 & 131072) != 0) {
            }
            if ((262144 & i4) != 0) {
            }
        }
        i6 = i4 & 8;
        int i232 = 2048;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        if (i7 != 0) {
        }
        if ((i2 & Opcodes.ASM7) == 0) {
        }
        i8 = i4 & 64;
        if (i8 != 0) {
        }
        i9 = i4 & 128;
        if (i9 != 0) {
        }
        i10 = i4 & 256;
        if (i10 != 0) {
        }
        i11 = i4 & 512;
        if (i11 != 0) {
        }
        i12 = i4 & 1024;
        if (i12 != 0) {
        }
        i14 = i4 & 2048;
        if (i14 != 0) {
        }
        if ((i3 & 896) == 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        int i2422 = i13;
        i15 = i4 & 16384;
        if (i15 != 0) {
        }
        i16 = i4 & 32768;
        if (i16 != 0) {
        }
        i17 = i4 & 65536;
        if (i17 != 0) {
        }
        if ((i3 & 29360128) == 0) {
        }
        if ((i3 & 234881024) == 0) {
        }
        if (((i5 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i22 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if ((i4 & 32) != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 == 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if ((i4 & 4096) != 0) {
        }
        int i2522 = i5;
        if ((i4 & 8192) != 0) {
        }
        if (i15 != 0) {
        }
        if (i16 != 0) {
        }
        KeyboardActions keyboardActions522 = keyboardActions2;
        if (i17 != 0) {
        }
        if ((i4 & 131072) != 0) {
        }
        if ((262144 & i4) != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x034b  */
    /* renamed from: OutlinedTextFieldLayout-uBqXD2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m951OutlinedTextFieldLayoutuBqXD2s(final Modifier modifier, final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, final boolean z, final boolean z2, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final TextStyle textStyle, final boolean z3, int i, final VisualTransformation visualTransformation, final MutableInteractionSource interactionSource, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final long j, final long j2, final float f, final float f2, final long j3, final long j4, final long j5, final Shape shape, Composer composer, final int i2, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j6;
        long j7;
        Shape shape2;
        Object rememberedValue;
        Modifier.Companion companion;
        Composer composer2;
        final int i11;
        ScopeUpdateScope endRestartGroup;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(keyboardOptions, "keyboardOptions");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(visualTransformation, "visualTransformation");
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Composer startRestartGroup = composer.startRestartGroup(-614217678);
        ComposerKt.sourceInformation(startRestartGroup, "C(OutlinedTextFieldLayout)P(14,22,15,4,16,9,8,19,18,13,23,7,3,2,11,20,12:c#ui.graphics.Color,21:c#ui.graphics.Color,10,6:c#ui.unit.Dp,5:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color)320@16264L38,321@16307L2065:OutlinedTextField.kt#jmzs0o");
        if ((i5 & 1) != 0) {
            i6 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i6 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i6 = i2;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i2 & 112) == 0) {
            i6 |= startRestartGroup.changed(value) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i2 & 896) == 0) {
            i6 |= startRestartGroup.changed(onValueChange) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i6 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
        } else if ((i2 & 7168) == 0) {
            i6 |= startRestartGroup.changed(z) ? 2048 : 1024;
            if ((i5 & 16) == 0) {
                i6 |= CpioConstants.C_ISBLK;
            } else if ((i2 & 57344) == 0) {
                i6 |= startRestartGroup.changed(z2) ? 16384 : 8192;
            }
            if ((i5 & 32) == 0) {
                i7 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else {
                if ((i2 & Opcodes.ASM7) == 0) {
                    i7 = startRestartGroup.changed(keyboardOptions) ? 131072 : 65536;
                }
                if ((i5 & 64) == 0) {
                    i13 = (i2 & 3670016) == 0 ? startRestartGroup.changed(keyboardActions) ? 1048576 : 524288 : 1572864;
                    if ((i5 & 128) != 0) {
                        i12 = (29360128 & i2) == 0 ? startRestartGroup.changed(textStyle) ? 8388608 : 4194304 : 12582912;
                        if ((i5 & 256) != 0) {
                            i6 |= 100663296;
                        } else if ((234881024 & i2) == 0) {
                            i6 |= startRestartGroup.changed(z3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                            i8 = i5 & 512;
                            if (i8 == 0) {
                                i6 |= LZMA2Options.DICT_SIZE_MAX;
                            } else if ((i2 & 1879048192) == 0) {
                                i6 |= startRestartGroup.changed(i) ? 536870912 : 268435456;
                            }
                            if ((i5 & 1024) == 0) {
                                i9 = i3 | 6;
                            } else if ((i3 & 14) == 0) {
                                i9 = (startRestartGroup.changed(visualTransformation) ? 4 : 2) | i3;
                            } else {
                                i9 = i3;
                            }
                            if ((i5 & 2048) == 0) {
                                i9 |= 48;
                            } else if ((i3 & 112) == 0) {
                                i9 |= startRestartGroup.changed(interactionSource) ? 32 : 16;
                            }
                            if ((i5 & 4096) == 0) {
                                i9 |= 384;
                            } else if ((i3 & 896) == 0) {
                                i9 |= startRestartGroup.changed(function3) ? 256 : 128;
                                if ((i5 & 8192) != 0) {
                                    i9 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                                } else if ((i3 & 7168) == 0) {
                                    i9 |= startRestartGroup.changed(function2) ? 2048 : 1024;
                                }
                                if ((i5 & 16384) != 0) {
                                    i9 |= CpioConstants.C_ISBLK;
                                } else if ((i3 & 57344) == 0) {
                                    i9 |= startRestartGroup.changed(function22) ? 16384 : 8192;
                                    if ((i5 & 32768) == 0) {
                                        i9 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else if ((i3 & Opcodes.ASM7) == 0) {
                                        i9 |= startRestartGroup.changed(function23) ? 131072 : 65536;
                                    }
                                    if ((i5 & 65536) == 0) {
                                        i9 |= 1572864;
                                    } else if ((i3 & 3670016) == 0) {
                                        i9 |= startRestartGroup.changed(j) ? 1048576 : 524288;
                                    }
                                    if ((i5 & 131072) == 0) {
                                        i9 |= 12582912;
                                    } else if ((i3 & 29360128) == 0) {
                                        i9 |= startRestartGroup.changed(j2) ? 8388608 : 4194304;
                                    }
                                    if ((i5 & 262144) == 0) {
                                        i9 |= 100663296;
                                    } else if ((i3 & 234881024) == 0) {
                                        i9 |= startRestartGroup.changed(f) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                                    }
                                    if ((524288 & i5) == 0) {
                                        i9 |= LZMA2Options.DICT_SIZE_MAX;
                                    } else if ((1879048192 & i3) == 0) {
                                        i9 |= startRestartGroup.changed(f2) ? 536870912 : 268435456;
                                        if ((i5 & 1048576) != 0) {
                                            i10 = i4 | 6;
                                        } else if ((i4 & 14) == 0) {
                                            i10 = i4 | (startRestartGroup.changed(j3) ? 4 : 2);
                                        } else {
                                            i10 = i4;
                                        }
                                        if ((i5 & 2097152) != 0) {
                                            i10 |= 48;
                                            j6 = j4;
                                        } else {
                                            j6 = j4;
                                            if ((i4 & 112) == 0) {
                                                i10 |= startRestartGroup.changed(j6) ? 32 : 16;
                                            }
                                        }
                                        int i14 = i10;
                                        if ((i5 & 4194304) != 0) {
                                            i14 |= 384;
                                        } else if ((i4 & 896) == 0) {
                                            j7 = j5;
                                            i14 |= startRestartGroup.changed(j7) ? 256 : 128;
                                            if ((i5 & 8388608) == 0) {
                                                i14 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                                            } else if ((i4 & 7168) == 0) {
                                                shape2 = shape;
                                                i14 |= startRestartGroup.changed(shape2) ? 2048 : 1024;
                                                if (((i6 & 1533916891) ^ 306783378) == 0 || ((i9 & 1533916891) ^ 306783378) != 0 || ((i14 & 5851) ^ 1170) != 0 || !startRestartGroup.getSkipping()) {
                                                    int i15 = i8 != 0 ? Integer.MAX_VALUE : i;
                                                    startRestartGroup.startReplaceableGroup(-3687241);
                                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                                    rememberedValue = startRestartGroup.rememberedValue();
                                                    final int i16 = i14;
                                                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1273boximpl(Size.INSTANCE.m1294getZeroNHjbRc()), null, 2, null);
                                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                                    }
                                                    startRestartGroup.endReplaceableGroup();
                                                    final MutableState mutableState = (MutableState) rememberedValue;
                                                    if (function2 != null) {
                                                        companion = PaddingKt.m417paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, OutlinedTextFieldTopPadding, 0.0f, 0.0f, 13, null);
                                                    } else {
                                                        companion = Modifier.INSTANCE;
                                                    }
                                                    Modifier m200backgroundbw27NRU = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                                                    SolidColor solidColor = new SolidColor(j6, null);
                                                    final int i17 = i9;
                                                    final int i18 = i6;
                                                    ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                                            invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i19) {
                                                            int i20;
                                                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                            ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                                            if ((i19 & 14) == 0) {
                                                                i20 = i19 | (composer3.changed(coreTextField) ? 4 : 2);
                                                            } else {
                                                                i20 = i19;
                                                            }
                                                            if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                                long packedValue = mutableState.getValue().getPackedValue();
                                                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                                Function2<Composer, Integer, Unit> function24 = function2;
                                                                Function2<Composer, Integer, Unit> function25 = function22;
                                                                Function2<Composer, Integer, Unit> function26 = function23;
                                                                boolean z4 = z3;
                                                                long j8 = j;
                                                                long j9 = j2;
                                                                float f3 = f;
                                                                Object valueOf = Float.valueOf(f3);
                                                                final MutableState<Size> mutableState2 = mutableState;
                                                                final float f4 = f;
                                                                composer3.startReplaceableGroup(-3686552);
                                                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                                boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState2);
                                                                Object rememberedValue2 = composer3.rememberedValue();
                                                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                                    rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        {
                                                                            super(1);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                                            m960invokeuvyYCjk(size.getPackedValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                                        public final void m960invokeuvyYCjk(long j10) {
                                                                            float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                                            float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                                            if (Size.m1285getWidthimpl(mutableState2.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState2.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                                                return;
                                                                            }
                                                                            mutableState2.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                                        }
                                                                    };
                                                                    composer3.updateRememberedValue(rememberedValue2);
                                                                }
                                                                composer3.endReplaceableGroup();
                                                                Shape shape3 = shape;
                                                                float f5 = f2;
                                                                long j10 = j3;
                                                                int i21 = i20 & 14;
                                                                int i22 = i17;
                                                                int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i18 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                                                int i24 = i16;
                                                                OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                                                return;
                                                            }
                                                            composer3.skipToGroupEnd();
                                                        }
                                                    });
                                                    int i19 = i6 << 3;
                                                    composer2 = startRestartGroup;
                                                    BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor, composableLambda, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19 & 3670016) | (KeyboardActions.$stable << 21) | (i19 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                                    i11 = i15;
                                                } else {
                                                    startRestartGroup.skipToGroupEnd();
                                                    i11 = i;
                                                    composer2 = startRestartGroup;
                                                }
                                                endRestartGroup = composer2.endRestartGroup();
                                                if (endRestartGroup == null) {
                                                    return;
                                                }
                                                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$2
                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                        invoke(composer3, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer3, int i20) {
                                                        OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(Modifier.this, value, onValueChange, z, z2, keyboardOptions, keyboardActions, textStyle, z3, i11, visualTransformation, interactionSource, function3, function2, function22, function23, j, j2, f, f2, j3, j4, j5, shape, composer3, i2 | 1, i3, i4, i5);
                                                    }
                                                });
                                                return;
                                            }
                                            shape2 = shape;
                                            if (((i6 & 1533916891) ^ 306783378) == 0) {
                                            }
                                            if (i8 != 0) {
                                            }
                                            startRestartGroup.startReplaceableGroup(-3687241);
                                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                            rememberedValue = startRestartGroup.rememberedValue();
                                            final int i162 = i14;
                                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                            }
                                            startRestartGroup.endReplaceableGroup();
                                            final MutableState<Size> mutableState2 = (MutableState) rememberedValue;
                                            if (function2 != null) {
                                            }
                                            Modifier m200backgroundbw27NRU2 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                                            SolidColor solidColor2 = new SolidColor(j6, null);
                                            final int i172 = i9;
                                            final int i182 = i6;
                                            ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                                    invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i192) {
                                                    int i20;
                                                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                    ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                                    if ((i192 & 14) == 0) {
                                                        i20 = i192 | (composer3.changed(coreTextField) ? 4 : 2);
                                                    } else {
                                                        i20 = i192;
                                                    }
                                                    if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                        long packedValue = mutableState2.getValue().getPackedValue();
                                                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                        Function2<Composer, Integer, Unit> function24 = function2;
                                                        Function2<Composer, Integer, Unit> function25 = function22;
                                                        Function2<Composer, Integer, Unit> function26 = function23;
                                                        boolean z4 = z3;
                                                        long j8 = j;
                                                        long j9 = j2;
                                                        float f3 = f;
                                                        Object valueOf = Float.valueOf(f3);
                                                        final MutableState<Size> mutableState22 = mutableState2;
                                                        final float f4 = f;
                                                        composer3.startReplaceableGroup(-3686552);
                                                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                        boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState22);
                                                        Object rememberedValue2 = composer3.rememberedValue();
                                                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                            rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                                    m960invokeuvyYCjk(size.getPackedValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                                public final void m960invokeuvyYCjk(long j10) {
                                                                    float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                                    float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                                    if (Size.m1285getWidthimpl(mutableState22.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState22.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                                        return;
                                                                    }
                                                                    mutableState22.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                                }
                                                            };
                                                            composer3.updateRememberedValue(rememberedValue2);
                                                        }
                                                        composer3.endReplaceableGroup();
                                                        Shape shape3 = shape;
                                                        float f5 = f2;
                                                        long j10 = j3;
                                                        int i21 = i20 & 14;
                                                        int i22 = i172;
                                                        int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i182 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                                        int i24 = i162;
                                                        OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                                        return;
                                                    }
                                                    composer3.skipToGroupEnd();
                                                }
                                            });
                                            int i192 = i6 << 3;
                                            composer2 = startRestartGroup;
                                            BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU2, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor2, composableLambda2, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192 & 3670016) | (KeyboardActions.$stable << 21) | (i192 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                            i11 = i15;
                                            endRestartGroup = composer2.endRestartGroup();
                                            if (endRestartGroup == null) {
                                            }
                                        }
                                        j7 = j5;
                                        if ((i5 & 8388608) == 0) {
                                        }
                                        shape2 = shape;
                                        if (((i6 & 1533916891) ^ 306783378) == 0) {
                                        }
                                        if (i8 != 0) {
                                        }
                                        startRestartGroup.startReplaceableGroup(-3687241);
                                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                        rememberedValue = startRestartGroup.rememberedValue();
                                        final int i1622 = i14;
                                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        }
                                        startRestartGroup.endReplaceableGroup();
                                        final MutableState<Size> mutableState22 = (MutableState) rememberedValue;
                                        if (function2 != null) {
                                        }
                                        Modifier m200backgroundbw27NRU22 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                                        SolidColor solidColor22 = new SolidColor(j6, null);
                                        final int i1722 = i9;
                                        final int i1822 = i6;
                                        ComposableLambda composableLambda22 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                                invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i1922) {
                                                int i20;
                                                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                                if ((i1922 & 14) == 0) {
                                                    i20 = i1922 | (composer3.changed(coreTextField) ? 4 : 2);
                                                } else {
                                                    i20 = i1922;
                                                }
                                                if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                    long packedValue = mutableState22.getValue().getPackedValue();
                                                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                    Function2<Composer, Integer, Unit> function24 = function2;
                                                    Function2<Composer, Integer, Unit> function25 = function22;
                                                    Function2<Composer, Integer, Unit> function26 = function23;
                                                    boolean z4 = z3;
                                                    long j8 = j;
                                                    long j9 = j2;
                                                    float f3 = f;
                                                    Object valueOf = Float.valueOf(f3);
                                                    final MutableState<Size> mutableState222 = mutableState22;
                                                    final float f4 = f;
                                                    composer3.startReplaceableGroup(-3686552);
                                                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                    boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState222);
                                                    Object rememberedValue2 = composer3.rememberedValue();
                                                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                        rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                            /* JADX INFO: Access modifiers changed from: package-private */
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                                m960invokeuvyYCjk(size.getPackedValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                            public final void m960invokeuvyYCjk(long j10) {
                                                                float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                                float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                                if (Size.m1285getWidthimpl(mutableState222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                                    return;
                                                                }
                                                                mutableState222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                            }
                                                        };
                                                        composer3.updateRememberedValue(rememberedValue2);
                                                    }
                                                    composer3.endReplaceableGroup();
                                                    Shape shape3 = shape;
                                                    float f5 = f2;
                                                    long j10 = j3;
                                                    int i21 = i20 & 14;
                                                    int i22 = i1722;
                                                    int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i1822 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                                    int i24 = i1622;
                                                    OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                                    return;
                                                }
                                                composer3.skipToGroupEnd();
                                            }
                                        });
                                        int i1922 = i6 << 3;
                                        composer2 = startRestartGroup;
                                        BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU22, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor22, composableLambda22, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922 & 3670016) | (KeyboardActions.$stable << 21) | (i1922 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                        i11 = i15;
                                        endRestartGroup = composer2.endRestartGroup();
                                        if (endRestartGroup == null) {
                                        }
                                    }
                                    if ((i5 & 1048576) != 0) {
                                    }
                                    if ((i5 & 2097152) != 0) {
                                    }
                                    int i142 = i10;
                                    if ((i5 & 4194304) != 0) {
                                    }
                                    j7 = j5;
                                    if ((i5 & 8388608) == 0) {
                                    }
                                    shape2 = shape;
                                    if (((i6 & 1533916891) ^ 306783378) == 0) {
                                    }
                                    if (i8 != 0) {
                                    }
                                    startRestartGroup.startReplaceableGroup(-3687241);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                    rememberedValue = startRestartGroup.rememberedValue();
                                    final int i16222 = i142;
                                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    final MutableState<Size> mutableState222 = (MutableState) rememberedValue;
                                    if (function2 != null) {
                                    }
                                    Modifier m200backgroundbw27NRU222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                                    SolidColor solidColor222 = new SolidColor(j6, null);
                                    final int i17222 = i9;
                                    final int i18222 = i6;
                                    ComposableLambda composableLambda222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                            invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i19222) {
                                            int i20;
                                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                            ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                            if ((i19222 & 14) == 0) {
                                                i20 = i19222 | (composer3.changed(coreTextField) ? 4 : 2);
                                            } else {
                                                i20 = i19222;
                                            }
                                            if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                long packedValue = mutableState222.getValue().getPackedValue();
                                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                Function2<Composer, Integer, Unit> function24 = function2;
                                                Function2<Composer, Integer, Unit> function25 = function22;
                                                Function2<Composer, Integer, Unit> function26 = function23;
                                                boolean z4 = z3;
                                                long j8 = j;
                                                long j9 = j2;
                                                float f3 = f;
                                                Object valueOf = Float.valueOf(f3);
                                                final MutableState<Size> mutableState2222 = mutableState222;
                                                final float f4 = f;
                                                composer3.startReplaceableGroup(-3686552);
                                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState2222);
                                                Object rememberedValue2 = composer3.rememberedValue();
                                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                    rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                            m960invokeuvyYCjk(size.getPackedValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                        public final void m960invokeuvyYCjk(long j10) {
                                                            float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                            float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                            if (Size.m1285getWidthimpl(mutableState2222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState2222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                                return;
                                                            }
                                                            mutableState2222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                        }
                                                    };
                                                    composer3.updateRememberedValue(rememberedValue2);
                                                }
                                                composer3.endReplaceableGroup();
                                                Shape shape3 = shape;
                                                float f5 = f2;
                                                long j10 = j3;
                                                int i21 = i20 & 14;
                                                int i22 = i17222;
                                                int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i18222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                                int i24 = i16222;
                                                OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    });
                                    int i19222 = i6 << 3;
                                    composer2 = startRestartGroup;
                                    BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor222, composableLambda222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                    i11 = i15;
                                    endRestartGroup = composer2.endRestartGroup();
                                    if (endRestartGroup == null) {
                                    }
                                }
                                if ((i5 & 32768) == 0) {
                                }
                                if ((i5 & 65536) == 0) {
                                }
                                if ((i5 & 131072) == 0) {
                                }
                                if ((i5 & 262144) == 0) {
                                }
                                if ((524288 & i5) == 0) {
                                }
                                if ((i5 & 1048576) != 0) {
                                }
                                if ((i5 & 2097152) != 0) {
                                }
                                int i1422 = i10;
                                if ((i5 & 4194304) != 0) {
                                }
                                j7 = j5;
                                if ((i5 & 8388608) == 0) {
                                }
                                shape2 = shape;
                                if (((i6 & 1533916891) ^ 306783378) == 0) {
                                }
                                if (i8 != 0) {
                                }
                                startRestartGroup.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                rememberedValue = startRestartGroup.rememberedValue();
                                final int i162222 = i1422;
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                final MutableState<Size> mutableState2222 = (MutableState) rememberedValue;
                                if (function2 != null) {
                                }
                                Modifier m200backgroundbw27NRU2222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                                SolidColor solidColor2222 = new SolidColor(j6, null);
                                final int i172222 = i9;
                                final int i182222 = i6;
                                ComposableLambda composableLambda2222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                        invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i192222) {
                                        int i20;
                                        Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                        ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                        if ((i192222 & 14) == 0) {
                                            i20 = i192222 | (composer3.changed(coreTextField) ? 4 : 2);
                                        } else {
                                            i20 = i192222;
                                        }
                                        if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                            long packedValue = mutableState2222.getValue().getPackedValue();
                                            Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                            Function2<Composer, Integer, Unit> function24 = function2;
                                            Function2<Composer, Integer, Unit> function25 = function22;
                                            Function2<Composer, Integer, Unit> function26 = function23;
                                            boolean z4 = z3;
                                            long j8 = j;
                                            long j9 = j2;
                                            float f3 = f;
                                            Object valueOf = Float.valueOf(f3);
                                            final MutableState<Size> mutableState22222 = mutableState2222;
                                            final float f4 = f;
                                            composer3.startReplaceableGroup(-3686552);
                                            ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                            boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState22222);
                                            Object rememberedValue2 = composer3.rememberedValue();
                                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                        m960invokeuvyYCjk(size.getPackedValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                    public final void m960invokeuvyYCjk(long j10) {
                                                        float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                        float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                        if (Size.m1285getWidthimpl(mutableState22222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState22222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                            return;
                                                        }
                                                        mutableState22222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue2);
                                            }
                                            composer3.endReplaceableGroup();
                                            Shape shape3 = shape;
                                            float f5 = f2;
                                            long j10 = j3;
                                            int i21 = i20 & 14;
                                            int i22 = i172222;
                                            int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i182222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                            int i24 = i162222;
                                            OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                });
                                int i192222 = i6 << 3;
                                composer2 = startRestartGroup;
                                BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU2222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor2222, composableLambda2222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                i11 = i15;
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                }
                            }
                            if ((i5 & 8192) != 0) {
                            }
                            if ((i5 & 16384) != 0) {
                            }
                            if ((i5 & 32768) == 0) {
                            }
                            if ((i5 & 65536) == 0) {
                            }
                            if ((i5 & 131072) == 0) {
                            }
                            if ((i5 & 262144) == 0) {
                            }
                            if ((524288 & i5) == 0) {
                            }
                            if ((i5 & 1048576) != 0) {
                            }
                            if ((i5 & 2097152) != 0) {
                            }
                            int i14222 = i10;
                            if ((i5 & 4194304) != 0) {
                            }
                            j7 = j5;
                            if ((i5 & 8388608) == 0) {
                            }
                            shape2 = shape;
                            if (((i6 & 1533916891) ^ 306783378) == 0) {
                            }
                            if (i8 != 0) {
                            }
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            final int i1622222 = i14222;
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            final MutableState<Size> mutableState22222 = (MutableState) rememberedValue;
                            if (function2 != null) {
                            }
                            Modifier m200backgroundbw27NRU22222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                            SolidColor solidColor22222 = new SolidColor(j6, null);
                            final int i1722222 = i9;
                            final int i1822222 = i6;
                            ComposableLambda composableLambda22222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                    invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i1922222) {
                                    int i20;
                                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                    ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                    if ((i1922222 & 14) == 0) {
                                        i20 = i1922222 | (composer3.changed(coreTextField) ? 4 : 2);
                                    } else {
                                        i20 = i1922222;
                                    }
                                    if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                        long packedValue = mutableState22222.getValue().getPackedValue();
                                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                        Function2<Composer, Integer, Unit> function24 = function2;
                                        Function2<Composer, Integer, Unit> function25 = function22;
                                        Function2<Composer, Integer, Unit> function26 = function23;
                                        boolean z4 = z3;
                                        long j8 = j;
                                        long j9 = j2;
                                        float f3 = f;
                                        Object valueOf = Float.valueOf(f3);
                                        final MutableState<Size> mutableState222222 = mutableState22222;
                                        final float f4 = f;
                                        composer3.startReplaceableGroup(-3686552);
                                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                        boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState222222);
                                        Object rememberedValue2 = composer3.rememberedValue();
                                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                    m960invokeuvyYCjk(size.getPackedValue());
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                                public final void m960invokeuvyYCjk(long j10) {
                                                    float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                    float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                    if (Size.m1285getWidthimpl(mutableState222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                        return;
                                                    }
                                                    mutableState222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                                }
                                            };
                                            composer3.updateRememberedValue(rememberedValue2);
                                        }
                                        composer3.endReplaceableGroup();
                                        Shape shape3 = shape;
                                        float f5 = f2;
                                        long j10 = j3;
                                        int i21 = i20 & 14;
                                        int i22 = i1722222;
                                        int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i1822222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                        int i24 = i1622222;
                                        OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            });
                            int i1922222 = i6 << 3;
                            composer2 = startRestartGroup;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU22222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor22222, composableLambda22222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922222 & 3670016) | (KeyboardActions.$stable << 21) | (i1922222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                            i11 = i15;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                            }
                        }
                        i8 = i5 & 512;
                        if (i8 == 0) {
                        }
                        if ((i5 & 1024) == 0) {
                        }
                        if ((i5 & 2048) == 0) {
                        }
                        if ((i5 & 4096) == 0) {
                        }
                        if ((i5 & 8192) != 0) {
                        }
                        if ((i5 & 16384) != 0) {
                        }
                        if ((i5 & 32768) == 0) {
                        }
                        if ((i5 & 65536) == 0) {
                        }
                        if ((i5 & 131072) == 0) {
                        }
                        if ((i5 & 262144) == 0) {
                        }
                        if ((524288 & i5) == 0) {
                        }
                        if ((i5 & 1048576) != 0) {
                        }
                        if ((i5 & 2097152) != 0) {
                        }
                        int i142222 = i10;
                        if ((i5 & 4194304) != 0) {
                        }
                        j7 = j5;
                        if ((i5 & 8388608) == 0) {
                        }
                        shape2 = shape;
                        if (((i6 & 1533916891) ^ 306783378) == 0) {
                        }
                        if (i8 != 0) {
                        }
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue = startRestartGroup.rememberedValue();
                        final int i16222222 = i142222;
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        final MutableState<Size> mutableState222222 = (MutableState) rememberedValue;
                        if (function2 != null) {
                        }
                        Modifier m200backgroundbw27NRU222222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                        SolidColor solidColor222222 = new SolidColor(j6, null);
                        final int i17222222 = i9;
                        final int i18222222 = i6;
                        ComposableLambda composableLambda222222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                                invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i19222222) {
                                int i20;
                                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                                if ((i19222222 & 14) == 0) {
                                    i20 = i19222222 | (composer3.changed(coreTextField) ? 4 : 2);
                                } else {
                                    i20 = i19222222;
                                }
                                if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                    long packedValue = mutableState222222.getValue().getPackedValue();
                                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                    Function2<Composer, Integer, Unit> function24 = function2;
                                    Function2<Composer, Integer, Unit> function25 = function22;
                                    Function2<Composer, Integer, Unit> function26 = function23;
                                    boolean z4 = z3;
                                    long j8 = j;
                                    long j9 = j2;
                                    float f3 = f;
                                    Object valueOf = Float.valueOf(f3);
                                    final MutableState<Size> mutableState2222222 = mutableState222222;
                                    final float f4 = f;
                                    composer3.startReplaceableGroup(-3686552);
                                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                    boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState2222222);
                                    Object rememberedValue2 = composer3.rememberedValue();
                                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                                m960invokeuvyYCjk(size.getPackedValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                            public final void m960invokeuvyYCjk(long j10) {
                                                float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                                float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                                if (Size.m1285getWidthimpl(mutableState2222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState2222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                    return;
                                                }
                                                mutableState2222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                            }
                                        };
                                        composer3.updateRememberedValue(rememberedValue2);
                                    }
                                    composer3.endReplaceableGroup();
                                    Shape shape3 = shape;
                                    float f5 = f2;
                                    long j10 = j3;
                                    int i21 = i20 & 14;
                                    int i22 = i17222222;
                                    int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i18222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                    int i24 = i16222222;
                                    OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        });
                        int i19222222 = i6 << 3;
                        composer2 = startRestartGroup;
                        BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU222222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor222222, composableLambda222222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                        i11 = i15;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i6 |= i12;
                    if ((i5 & 256) != 0) {
                    }
                    i8 = i5 & 512;
                    if (i8 == 0) {
                    }
                    if ((i5 & 1024) == 0) {
                    }
                    if ((i5 & 2048) == 0) {
                    }
                    if ((i5 & 4096) == 0) {
                    }
                    if ((i5 & 8192) != 0) {
                    }
                    if ((i5 & 16384) != 0) {
                    }
                    if ((i5 & 32768) == 0) {
                    }
                    if ((i5 & 65536) == 0) {
                    }
                    if ((i5 & 131072) == 0) {
                    }
                    if ((i5 & 262144) == 0) {
                    }
                    if ((524288 & i5) == 0) {
                    }
                    if ((i5 & 1048576) != 0) {
                    }
                    if ((i5 & 2097152) != 0) {
                    }
                    int i1422222 = i10;
                    if ((i5 & 4194304) != 0) {
                    }
                    j7 = j5;
                    if ((i5 & 8388608) == 0) {
                    }
                    shape2 = shape;
                    if (((i6 & 1533916891) ^ 306783378) == 0) {
                    }
                    if (i8 != 0) {
                    }
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    final int i162222222 = i1422222;
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    final MutableState<Size> mutableState2222222 = (MutableState) rememberedValue;
                    if (function2 != null) {
                    }
                    Modifier m200backgroundbw27NRU2222222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                    SolidColor solidColor2222222 = new SolidColor(j6, null);
                    final int i172222222 = i9;
                    final int i182222222 = i6;
                    ComposableLambda composableLambda2222222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                            invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i192222222) {
                            int i20;
                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                            ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                            if ((i192222222 & 14) == 0) {
                                i20 = i192222222 | (composer3.changed(coreTextField) ? 4 : 2);
                            } else {
                                i20 = i192222222;
                            }
                            if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                long packedValue = mutableState2222222.getValue().getPackedValue();
                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                Function2<Composer, Integer, Unit> function24 = function2;
                                Function2<Composer, Integer, Unit> function25 = function22;
                                Function2<Composer, Integer, Unit> function26 = function23;
                                boolean z4 = z3;
                                long j8 = j;
                                long j9 = j2;
                                float f3 = f;
                                Object valueOf = Float.valueOf(f3);
                                final MutableState<Size> mutableState22222222 = mutableState2222222;
                                final float f4 = f;
                                composer3.startReplaceableGroup(-3686552);
                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState22222222);
                                Object rememberedValue2 = composer3.rememberedValue();
                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                            m960invokeuvyYCjk(size.getPackedValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                        public final void m960invokeuvyYCjk(long j10) {
                                            float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                            float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                            if (Size.m1285getWidthimpl(mutableState22222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState22222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                                return;
                                            }
                                            mutableState22222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue2);
                                }
                                composer3.endReplaceableGroup();
                                Shape shape3 = shape;
                                float f5 = f2;
                                long j10 = j3;
                                int i21 = i20 & 14;
                                int i22 = i172222222;
                                int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i182222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                                int i24 = i162222222;
                                OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    });
                    int i192222222 = i6 << 3;
                    composer2 = startRestartGroup;
                    BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU2222222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor2222222, composableLambda2222222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                    i11 = i15;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i6 |= i13;
                if ((i5 & 128) != 0) {
                }
                i6 |= i12;
                if ((i5 & 256) != 0) {
                }
                i8 = i5 & 512;
                if (i8 == 0) {
                }
                if ((i5 & 1024) == 0) {
                }
                if ((i5 & 2048) == 0) {
                }
                if ((i5 & 4096) == 0) {
                }
                if ((i5 & 8192) != 0) {
                }
                if ((i5 & 16384) != 0) {
                }
                if ((i5 & 32768) == 0) {
                }
                if ((i5 & 65536) == 0) {
                }
                if ((i5 & 131072) == 0) {
                }
                if ((i5 & 262144) == 0) {
                }
                if ((524288 & i5) == 0) {
                }
                if ((i5 & 1048576) != 0) {
                }
                if ((i5 & 2097152) != 0) {
                }
                int i14222222 = i10;
                if ((i5 & 4194304) != 0) {
                }
                j7 = j5;
                if ((i5 & 8388608) == 0) {
                }
                shape2 = shape;
                if (((i6 & 1533916891) ^ 306783378) == 0) {
                }
                if (i8 != 0) {
                }
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue = startRestartGroup.rememberedValue();
                final int i1622222222 = i14222222;
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                final MutableState<Size> mutableState22222222 = (MutableState) rememberedValue;
                if (function2 != null) {
                }
                Modifier m200backgroundbw27NRU22222222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
                SolidColor solidColor22222222 = new SolidColor(j6, null);
                final int i1722222222 = i9;
                final int i1822222222 = i6;
                ComposableLambda composableLambda22222222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                        invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i1922222222) {
                        int i20;
                        Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                        ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                        if ((i1922222222 & 14) == 0) {
                            i20 = i1922222222 | (composer3.changed(coreTextField) ? 4 : 2);
                        } else {
                            i20 = i1922222222;
                        }
                        if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                            long packedValue = mutableState22222222.getValue().getPackedValue();
                            Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                            Function2<Composer, Integer, Unit> function24 = function2;
                            Function2<Composer, Integer, Unit> function25 = function22;
                            Function2<Composer, Integer, Unit> function26 = function23;
                            boolean z4 = z3;
                            long j8 = j;
                            long j9 = j2;
                            float f3 = f;
                            Object valueOf = Float.valueOf(f3);
                            final MutableState<Size> mutableState222222222 = mutableState22222222;
                            final float f4 = f;
                            composer3.startReplaceableGroup(-3686552);
                            ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                            boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState222222222);
                            Object rememberedValue2 = composer3.rememberedValue();
                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                        m960invokeuvyYCjk(size.getPackedValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                    public final void m960invokeuvyYCjk(long j10) {
                                        float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                        float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                        if (Size.m1285getWidthimpl(mutableState222222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState222222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                            return;
                                        }
                                        mutableState222222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                    }
                                };
                                composer3.updateRememberedValue(rememberedValue2);
                            }
                            composer3.endReplaceableGroup();
                            Shape shape3 = shape;
                            float f5 = f2;
                            long j10 = j3;
                            int i21 = i20 & 14;
                            int i22 = i1722222222;
                            int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i1822222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                            int i24 = i1622222222;
                            OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                });
                int i1922222222 = i6 << 3;
                composer2 = startRestartGroup;
                BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU22222222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor22222222, composableLambda22222222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922222222 & 3670016) | (KeyboardActions.$stable << 21) | (i1922222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                i11 = i15;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i6 |= i7;
            if ((i5 & 64) == 0) {
            }
            i6 |= i13;
            if ((i5 & 128) != 0) {
            }
            i6 |= i12;
            if ((i5 & 256) != 0) {
            }
            i8 = i5 & 512;
            if (i8 == 0) {
            }
            if ((i5 & 1024) == 0) {
            }
            if ((i5 & 2048) == 0) {
            }
            if ((i5 & 4096) == 0) {
            }
            if ((i5 & 8192) != 0) {
            }
            if ((i5 & 16384) != 0) {
            }
            if ((i5 & 32768) == 0) {
            }
            if ((i5 & 65536) == 0) {
            }
            if ((i5 & 131072) == 0) {
            }
            if ((i5 & 262144) == 0) {
            }
            if ((524288 & i5) == 0) {
            }
            if ((i5 & 1048576) != 0) {
            }
            if ((i5 & 2097152) != 0) {
            }
            int i142222222 = i10;
            if ((i5 & 4194304) != 0) {
            }
            j7 = j5;
            if ((i5 & 8388608) == 0) {
            }
            shape2 = shape;
            if (((i6 & 1533916891) ^ 306783378) == 0) {
            }
            if (i8 != 0) {
            }
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue = startRestartGroup.rememberedValue();
            final int i16222222222 = i142222222;
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            final MutableState<Size> mutableState222222222 = (MutableState) rememberedValue;
            if (function2 != null) {
            }
            Modifier m200backgroundbw27NRU222222222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
            SolidColor solidColor222222222 = new SolidColor(j6, null);
            final int i17222222222 = i9;
            final int i18222222222 = i6;
            ComposableLambda composableLambda222222222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i19222222222) {
                    int i20;
                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                    ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                    if ((i19222222222 & 14) == 0) {
                        i20 = i19222222222 | (composer3.changed(coreTextField) ? 4 : 2);
                    } else {
                        i20 = i19222222222;
                    }
                    if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                        long packedValue = mutableState222222222.getValue().getPackedValue();
                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                        Function2<Composer, Integer, Unit> function24 = function2;
                        Function2<Composer, Integer, Unit> function25 = function22;
                        Function2<Composer, Integer, Unit> function26 = function23;
                        boolean z4 = z3;
                        long j8 = j;
                        long j9 = j2;
                        float f3 = f;
                        Object valueOf = Float.valueOf(f3);
                        final MutableState<Size> mutableState2222222222 = mutableState222222222;
                        final float f4 = f;
                        composer3.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                        boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState2222222222);
                        Object rememberedValue2 = composer3.rememberedValue();
                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                    m960invokeuvyYCjk(size.getPackedValue());
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                                public final void m960invokeuvyYCjk(long j10) {
                                    float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                    float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                    if (Size.m1285getWidthimpl(mutableState2222222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState2222222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                        return;
                                    }
                                    mutableState2222222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue2);
                        }
                        composer3.endReplaceableGroup();
                        Shape shape3 = shape;
                        float f5 = f2;
                        long j10 = j3;
                        int i21 = i20 & 14;
                        int i22 = i17222222222;
                        int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i18222222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                        int i24 = i16222222222;
                        OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            });
            int i19222222222 = i6 << 3;
            composer2 = startRestartGroup;
            BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU222222222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor222222222, composableLambda222222222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222222222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
            i11 = i15;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i5 & 16) == 0) {
        }
        if ((i5 & 32) == 0) {
        }
        i6 |= i7;
        if ((i5 & 64) == 0) {
        }
        i6 |= i13;
        if ((i5 & 128) != 0) {
        }
        i6 |= i12;
        if ((i5 & 256) != 0) {
        }
        i8 = i5 & 512;
        if (i8 == 0) {
        }
        if ((i5 & 1024) == 0) {
        }
        if ((i5 & 2048) == 0) {
        }
        if ((i5 & 4096) == 0) {
        }
        if ((i5 & 8192) != 0) {
        }
        if ((i5 & 16384) != 0) {
        }
        if ((i5 & 32768) == 0) {
        }
        if ((i5 & 65536) == 0) {
        }
        if ((i5 & 131072) == 0) {
        }
        if ((i5 & 262144) == 0) {
        }
        if ((524288 & i5) == 0) {
        }
        if ((i5 & 1048576) != 0) {
        }
        if ((i5 & 2097152) != 0) {
        }
        int i1422222222 = i10;
        if ((i5 & 4194304) != 0) {
        }
        j7 = j5;
        if ((i5 & 8388608) == 0) {
        }
        shape2 = shape;
        if (((i6 & 1533916891) ^ 306783378) == 0) {
        }
        if (i8 != 0) {
        }
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue = startRestartGroup.rememberedValue();
        final int i162222222222 = i1422222222;
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        final MutableState<Size> mutableState2222222222 = (MutableState) rememberedValue;
        if (function2 != null) {
        }
        Modifier m200backgroundbw27NRU2222222222 = BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier.then(companion), TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape2);
        SolidColor solidColor2222222222 = new SolidColor(j6, null);
        final int i172222222222 = i9;
        final int i182222222222 = i6;
        ComposableLambda composableLambda2222222222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819911221, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function24, Composer composer3, Integer num) {
                invoke((Function2<? super Composer, ? super Integer, Unit>) function24, composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i192222222222) {
                int i20;
                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                ComposerKt.sourceInformation(composer3, "C356@17643L388,349@17335L1021:OutlinedTextField.kt#jmzs0o");
                if ((i192222222222 & 14) == 0) {
                    i20 = i192222222222 | (composer3.changed(coreTextField) ? 4 : 2);
                } else {
                    i20 = i192222222222;
                }
                if (((i20 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                    long packedValue = mutableState2222222222.getValue().getPackedValue();
                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                    Function2<Composer, Integer, Unit> function24 = function2;
                    Function2<Composer, Integer, Unit> function25 = function22;
                    Function2<Composer, Integer, Unit> function26 = function23;
                    boolean z4 = z3;
                    long j8 = j;
                    long j9 = j2;
                    float f3 = f;
                    Object valueOf = Float.valueOf(f3);
                    final MutableState<Size> mutableState22222222222 = mutableState2222222222;
                    final float f4 = f;
                    composer3.startReplaceableGroup(-3686552);
                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                    boolean changed = composer3.changed(valueOf) | composer3.changed(mutableState22222222222);
                    Object rememberedValue2 = composer3.rememberedValue();
                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = (Function1) new Function1<Size, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$OutlinedTextFieldLayout$1$1$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Size size) {
                                m960invokeuvyYCjk(size.getPackedValue());
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke-uvyYCjk, reason: not valid java name */
                            public final void m960invokeuvyYCjk(long j10) {
                                float m1285getWidthimpl = Size.m1285getWidthimpl(j10) * f4;
                                float m1282getHeightimpl = Size.m1282getHeightimpl(j10) * f4;
                                if (Size.m1285getWidthimpl(mutableState22222222222.getValue().getPackedValue()) == m1285getWidthimpl && Size.m1282getHeightimpl(mutableState22222222222.getValue().getPackedValue()) == m1282getHeightimpl) {
                                    return;
                                }
                                mutableState22222222222.setValue(Size.m1273boximpl(androidx.compose.ui.geometry.SizeKt.Size(m1285getWidthimpl, m1282getHeightimpl)));
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue2);
                    }
                    composer3.endReplaceableGroup();
                    Shape shape3 = shape;
                    float f5 = f2;
                    long j10 = j3;
                    int i21 = i20 & 14;
                    int i22 = i172222222222;
                    int i23 = i21 | ((i22 >> 3) & 112) | ((i22 >> 3) & 896) | ((i22 >> 3) & 7168) | (57344 & (i22 >> 3)) | ((i182222222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22);
                    int i24 = i162222222222;
                    OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(coreTextField, function32, function24, function25, function26, z4, j8, j9, f3, (Function1) rememberedValue2, shape3, f5, j10, packedValue, composer3, i23, ((i22 >> 24) & 112) | ((i24 >> 9) & 14) | ((i24 << 6) & 896));
                    return;
                }
                composer3.skipToGroupEnd();
            }
        });
        int i192222222222 = i6 << 3;
        composer2 = startRestartGroup;
        BasicTextFieldKt.BasicTextField(value, onValueChange, m200backgroundbw27NRU2222222222, z, z2, textStyle, keyboardOptions, keyboardActions, z3, i15, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, solidColor2222222222, composableLambda2222222222, composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222222222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
        i11 = i15;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IconsWithTextFieldLayout-T2E5_Oc, reason: not valid java name */
    public static final void m948IconsWithTextFieldLayoutT2E5_Oc(final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final boolean z, final long j, final long j2, final float f, final Function1<? super Size, Unit> function1, final Shape shape, final float f2, final long j3, final long j4, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        String str;
        String str2;
        Composer composer2;
        String str3;
        int i6;
        Composer composer3;
        String str4;
        String str5;
        int i7;
        Composer startRestartGroup = composer.startRestartGroup(178502739);
        ComposerKt.sourceInformation(startRestartGroup, "C(IconsWithTextFieldLayout)P(11,8,3,5,12,10,6:c#ui.graphics.Color,13:c#ui.graphics.Color!1,7,9,2:c#ui.unit.Dp,1:c#ui.graphics.Color,4:c#ui.geometry.Size)400@19134L151,403@19290L2243:OutlinedTextField.kt#jmzs0o");
        if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(function2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= startRestartGroup.changed(function3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= startRestartGroup.changed(function22) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= startRestartGroup.changed(function23) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= startRestartGroup.changed(function24) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= startRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= startRestartGroup.changed(j) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= startRestartGroup.changed(j2) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i3 |= startRestartGroup.changed(f) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= startRestartGroup.changed(function1) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = (startRestartGroup.changed(shape) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= startRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= startRestartGroup.changed(j3) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= startRestartGroup.changed(j4) ? 2048 : 1024;
        }
        if (((1533916891 & i3) ^ 306783378) != 0 || ((i4 & 5851) ^ 1170) != 0 || !startRestartGroup.getSkipping()) {
            Boolean valueOf = Boolean.valueOf(z);
            Float valueOf2 = Float.valueOf(f);
            int i8 = i3 >> 18;
            startRestartGroup.startReplaceableGroup(-3686095);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
            boolean changed = startRestartGroup.changed(valueOf) | startRestartGroup.changed(function1) | startRestartGroup.changed(valueOf2);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new OutlinedTextFieldMeasurePolicy(function1, z, f);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = (OutlinedTextFieldMeasurePolicy) rememberedValue;
            startRestartGroup.startReplaceableGroup(1376089394);
            ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
            Modifier.Companion companion = Modifier.INSTANCE;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Density density = (Density) consume;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LayoutDirection layoutDirection = (LayoutDirection) consume2;
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume3 = startRestartGroup.consume(localViewConfiguration);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(companion);
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            startRestartGroup.disableReusing();
            Composer m1115constructorimpl = Updater.m1115constructorimpl(startRestartGroup);
            Updater.m1122setimpl(m1115constructorimpl, outlinedTextFieldMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
            startRestartGroup.enableReusing();
            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            startRestartGroup.startReplaceableGroup(-804088231);
            ComposerKt.sourceInformation(startRestartGroup, "C410@19765L163,447@21177L182,455@21410L54:OutlinedTextField.kt#jmzs0o");
            BoxKt.Box(m959outlinedBordergLEpSso(LayoutIdKt.layoutId(Modifier.INSTANCE, "border"), shape, f2, j3, j4), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-804088054);
            ComposerKt.sourceInformation(startRestartGroup, "417@19981L338");
            if (function23 == null) {
                i5 = i3;
                str = "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo";
                str2 = "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh";
                composer2 = startRestartGroup;
                str3 = "C72@3384L9:Box.kt#2w3rfo";
                i6 = 6;
            } else {
                Modifier then = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.LeadingId).then(TextFieldImplKt.getIconDefaultSizeModifier());
                Alignment center = Alignment.INSTANCE.getCenter();
                startRestartGroup.startReplaceableGroup(-1990474327);
                ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, startRestartGroup, 6);
                startRestartGroup.startReplaceableGroup(1376089394);
                ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume4 = startRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Density density2 = (Density) consume4;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume5 = startRestartGroup.consume(localLayoutDirection2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LayoutDirection layoutDirection2 = (LayoutDirection) consume5;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration2 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume6 = startRestartGroup.consume(localViewConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) consume6;
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf2 = LayoutKt.materializerOf(then);
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                startRestartGroup.disableReusing();
                Composer m1115constructorimpl2 = Updater.m1115constructorimpl(startRestartGroup);
                Updater.m1122setimpl(m1115constructorimpl2, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl2, density2, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl2, layoutDirection2, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl2, viewConfiguration2, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                startRestartGroup.enableReusing();
                materializerOf2.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(2058660585);
                startRestartGroup.startReplaceableGroup(-1253629305);
                ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                startRestartGroup.startReplaceableGroup(-447675374);
                ComposerKt.sourceInformation(startRestartGroup, "C421@20173L128:OutlinedTextField.kt#jmzs0o");
                i5 = i3;
                str = "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo";
                str2 = "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh";
                composer2 = startRestartGroup;
                str3 = "C72@3384L9:Box.kt#2w3rfo";
                i6 = 6;
                TextFieldImplKt.m1056DecorationeuL9pac(j, null, null, function23, startRestartGroup, (i8 & 14) | (i3 & 7168), 6);
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            }
            composer2.endReplaceableGroup();
            composer3 = composer2;
            composer3.startReplaceableGroup(-804087650);
            ComposerKt.sourceInformation(composer3, "428@20386L341");
            if (function24 != null) {
                Modifier then2 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.TrailingId).then(TextFieldImplKt.getIconDefaultSizeModifier());
                Alignment center2 = Alignment.INSTANCE.getCenter();
                composer3.startReplaceableGroup(-1990474327);
                String str6 = str;
                ComposerKt.sourceInformation(composer3, str6);
                MeasurePolicy rememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer3, i6);
                composer3.startReplaceableGroup(1376089394);
                String str7 = str2;
                ComposerKt.sourceInformation(composer3, str7);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume7 = composer3.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Density density3 = (Density) consume7;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume8 = composer3.consume(localLayoutDirection3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LayoutDirection layoutDirection3 = (LayoutDirection) consume8;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration3 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume9 = composer3.consume(localViewConfiguration3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) consume9;
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf3 = LayoutKt.materializerOf(then2);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                composer3.disableReusing();
                Composer m1115constructorimpl3 = Updater.m1115constructorimpl(composer3);
                Updater.m1122setimpl(m1115constructorimpl3, rememberBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl3, density3, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl3, layoutDirection3, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl3, viewConfiguration3, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                composer3.enableReusing();
                materializerOf3.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                composer3.startReplaceableGroup(-1253629305);
                String str8 = str3;
                ComposerKt.sourceInformation(composer3, str8);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                composer3.startReplaceableGroup(-447674968);
                ComposerKt.sourceInformation(composer3, "C432@20579L130:OutlinedTextField.kt#jmzs0o");
                str5 = str7;
                str4 = str6;
                str3 = str8;
                i7 = -1990474327;
                TextFieldImplKt.m1056DecorationeuL9pac(j2, null, null, function24, composer3, ((i5 >> 21) & 14) | ((i5 >> 3) & 7168), 6);
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            } else {
                str4 = str;
                str5 = str2;
                i7 = -1990474327;
            }
            composer3.endReplaceableGroup();
            float m3412constructorimpl = Dp.m3412constructorimpl(TextFieldImplKt.getTextFieldPadding() - TextFieldImplKt.getHorizontalIconPadding());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float textFieldPadding = function23 != null ? m3412constructorimpl : TextFieldImplKt.getTextFieldPadding();
            if (function24 == null) {
                m3412constructorimpl = TextFieldImplKt.getTextFieldPadding();
            }
            Modifier m417paddingqDBjuR0$default = PaddingKt.m417paddingqDBjuR0$default(companion2, textFieldPadding, 0.0f, m3412constructorimpl, 0.0f, 10, null);
            composer3.startReplaceableGroup(-804086949);
            ComposerKt.sourceInformation(composer3, "444@21090L59");
            if (function3 != null) {
                function3.invoke(LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.PlaceholderId).then(m417paddingqDBjuR0$default), composer3, Integer.valueOf(i5 & 112));
            }
            composer3.endReplaceableGroup();
            Modifier then3 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.TextFieldId).then(m417paddingqDBjuR0$default);
            composer3.startReplaceableGroup(i7);
            String str9 = str4;
            ComposerKt.sourceInformation(composer3, str9);
            MeasurePolicy rememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer3, 48);
            composer3.startReplaceableGroup(1376089394);
            ComposerKt.sourceInformation(composer3, str5);
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume10 = composer3.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Density density4 = (Density) consume10;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection4 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume11 = composer3.consume(localLayoutDirection4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            LayoutDirection layoutDirection4 = (LayoutDirection) consume11;
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration4 = CompositionLocalsKt.getLocalViewConfiguration();
            ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume12 = composer3.consume(localViewConfiguration4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ViewConfiguration viewConfiguration4 = (ViewConfiguration) consume12;
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf4 = LayoutKt.materializerOf(then3);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor4);
            } else {
                composer3.useNode();
            }
            composer3.disableReusing();
            Composer m1115constructorimpl4 = Updater.m1115constructorimpl(composer3);
            Updater.m1122setimpl(m1115constructorimpl4, rememberBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m1122setimpl(m1115constructorimpl4, density4, ComposeUiNode.INSTANCE.getSetDensity());
            Updater.m1122setimpl(m1115constructorimpl4, layoutDirection4, ComposeUiNode.INSTANCE.getSetLayoutDirection());
            Updater.m1122setimpl(m1115constructorimpl4, viewConfiguration4, ComposeUiNode.INSTANCE.getSetViewConfiguration());
            composer3.enableReusing();
            materializerOf4.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            composer3.startReplaceableGroup(-1253629305);
            String str10 = str3;
            ComposerKt.sourceInformation(composer3, str10);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            composer3.startReplaceableGroup(-447674213);
            ComposerKt.sourceInformation(composer3, "C451@21334L11:OutlinedTextField.kt#jmzs0o");
            function2.invoke(composer3, Integer.valueOf(i5 & 14));
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            if (function22 != null) {
                Modifier layoutId = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.LabelId);
                composer3.startReplaceableGroup(i7);
                ComposerKt.sourceInformation(composer3, str9);
                MeasurePolicy rememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer3, 0);
                composer3.startReplaceableGroup(1376089394);
                ComposerKt.sourceInformation(composer3, str5);
                ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume13 = composer3.consume(localDensity5);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Density density5 = (Density) consume13;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection5 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume14 = composer3.consume(localLayoutDirection5);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LayoutDirection layoutDirection5 = (LayoutDirection) consume14;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration5 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume15 = composer3.consume(localViewConfiguration5);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ViewConfiguration viewConfiguration5 = (ViewConfiguration) consume15;
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf5 = LayoutKt.materializerOf(layoutId);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                composer3.disableReusing();
                Composer m1115constructorimpl5 = Updater.m1115constructorimpl(composer3);
                Updater.m1122setimpl(m1115constructorimpl5, rememberBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl5, density5, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl5, layoutDirection5, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl5, viewConfiguration5, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                composer3.enableReusing();
                materializerOf5.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                composer3.startReplaceableGroup(-1253629305);
                ComposerKt.sourceInformation(composer3, str10);
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                composer3.startReplaceableGroup(-447674092);
                ComposerKt.sourceInformation(composer3, "C455@21455L7:OutlinedTextField.kt#jmzs0o");
                function22.invoke(composer3, Integer.valueOf((i5 >> 6) & 14));
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            }
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
        } else {
            startRestartGroup.skipToGroupEnd();
            composer3 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer3.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$IconsWithTextFieldLayout$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                invoke(composer4, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer4, int i9) {
                OutlinedTextFieldKt.m948IconsWithTextFieldLayoutT2E5_Oc(function2, function3, function22, function23, function24, z, j, j2, f, function1, shape, f2, j3, j4, composer4, i | 1, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateWidth-VsPV1Ek, reason: not valid java name */
    public static final int m957calculateWidthVsPV1Ek(int i, int i2, int i3, int i4, int i5, long j) {
        return Math.max(i + Math.max(i3, Math.max(i4, i5)) + i2, Constraints.m3382getMinWidthimpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateHeight-MK6IjOU, reason: not valid java name */
    public static final int m956calculateHeightMK6IjOU(int i, int i2, int i3, int i4, int i5, long j, float f) {
        int max = Math.max(i3, i5);
        float textFieldPadding = TextFieldImplKt.getTextFieldPadding() * f;
        return Math.max(Constraints.m3381getMinHeightimpl(j), Math.max(i, Math.max(i2, MathKt.roundToInt(max + textFieldPadding + Math.max(textFieldPadding, i4 / 2.0f)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void place(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, Placeable placeable6, float f, boolean z, float f2) {
        int roundToInt = MathKt.roundToInt(TextFieldImplKt.getTextFieldPadding() * f2);
        float horizontalIconPadding = TextFieldImplKt.getHorizontalIconPadding() * f2;
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, Alignment.INSTANCE.getCenterVertically().align(placeable.getHeight(), i), 0.0f, 4, null);
        }
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i2 - placeable2.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i), 0.0f, 4, null);
        }
        if (placeable4 != null) {
            float f3 = 1 - f;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, MathKt.roundToInt(placeable == null ? 0.0f : f3 * (TextFieldImplKt.widthOrZero(placeable) - horizontalIconPadding)) + roundToInt, MathKt.roundToInt(((z ? Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i) : roundToInt) * f3) - ((placeable4.getHeight() / 2) * f)), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, TextFieldImplKt.widthOrZero(placeable), z ? Alignment.INSTANCE.getCenterVertically().align(placeable3.getHeight(), i) : roundToInt, 0.0f, 4, null);
        if (placeable5 != null) {
            if (z) {
                roundToInt = Alignment.INSTANCE.getCenterVertically().align(placeable5.getHeight(), i);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, TextFieldImplKt.widthOrZero(placeable), roundToInt, 0.0f, 4, null);
        }
        Placeable.PlacementScope.m2877place70tqf50$default(placementScope, placeable6, IntOffset.INSTANCE.m3540getZeronOccac(), 0.0f, 2, null);
    }

    /* renamed from: outlinedBorder-gLEpSso, reason: not valid java name */
    private static final Modifier m959outlinedBordergLEpSso(Modifier modifier, Shape shape, float f, long j, long j2) {
        return BorderKt.m206borderxT4_qwU(m958outlineCutoutd16Qtg0(modifier, j2), f, j, shape);
    }

    /* renamed from: outlineCutout-d16Qtg0, reason: not valid java name */
    private static final Modifier m958outlineCutoutd16Qtg0(Modifier modifier, final long j) {
        return DrawModifierKt.drawWithContent(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldKt$outlineCutout$1

            /* compiled from: OutlinedTextField.kt */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            /* loaded from: classes.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LayoutDirection.values().length];
                    iArr[LayoutDirection.Ltr.ordinal()] = 1;
                    iArr[LayoutDirection.Rtl.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContentDrawScope drawWithContent) {
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
                float m1285getWidthimpl = Size.m1285getWidthimpl(j);
                if (m1285getWidthimpl > 0.0f) {
                    f = OutlinedTextFieldKt.OutlinedTextFieldInnerPadding;
                    float f3 = drawWithContent.mo326toPx0680j_4(f);
                    float f4 = drawWithContent.mo326toPx0680j_4(TextFieldImplKt.getTextFieldPadding()) - f3;
                    float f5 = 2;
                    float f6 = m1285getWidthimpl + f4 + (f3 * f5);
                    int i = WhenMappings.$EnumSwitchMapping$0[drawWithContent.getLayoutDirection().ordinal()];
                    if (i == 1) {
                        f2 = f4;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f2 = Size.m1285getWidthimpl(drawWithContent.mo1857getSizeNHjbRc()) - f6;
                    }
                    int i2 = WhenMappings.$EnumSwitchMapping$0[drawWithContent.getLayoutDirection().ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f6 = Size.m1285getWidthimpl(drawWithContent.mo1857getSizeNHjbRc()) - f4;
                    }
                    float f7 = f6;
                    float m1282getHeightimpl = Size.m1282getHeightimpl(j);
                    int m1457getDifferencertfAjoo = ClipOp.INSTANCE.m1457getDifferencertfAjoo();
                    DrawContext drawContext = drawWithContent.getDrawContext();
                    long mo1863getSizeNHjbRc = drawContext.mo1863getSizeNHjbRc();
                    drawContext.getCanvas().save();
                    drawContext.getTransform().mo1866clipRectN_I0leg(f2, (-m1282getHeightimpl) / f5, f7, m1282getHeightimpl / f5, m1457getDifferencertfAjoo);
                    drawWithContent.drawContent();
                    drawContext.getCanvas().restore();
                    drawContext.mo1864setSizeuvyYCjk(mo1863getSizeNHjbRc);
                    return;
                }
                drawWithContent.drawContent();
            }
        });
    }
}
