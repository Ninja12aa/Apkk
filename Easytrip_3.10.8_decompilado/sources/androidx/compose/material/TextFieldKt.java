package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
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
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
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

/* compiled from: TextField.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a¢\u0001\u0010\u0005\u001a\u00020\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\t2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0002\b\t2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0087\u0002\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010 \u001a\u00020!2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\b\b\u0002\u0010$\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u000202H\u0007¢\u0006\u0002\u00103\u001a\u0087\u0002\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u0002042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010 \u001a\u00020!2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\b\b\u0002\u0010$\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u000202H\u0007¢\u0006\u0002\u00105\u001a\u009d\u0002\u00106\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020&2\u0006\u0010-\u001a\u00020.2\u0019\u00107\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0002\b\t2\u0013\u00108\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0002\b\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u00132\u0006\u0010/\u001a\u000200H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b>\u0010?\u001aU\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0016H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bJ\u0010K\u001aE\u0010L\u001a\u00020,2\u0006\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020,2\u0006\u0010O\u001a\u00020,2\u0006\u0010P\u001a\u00020,2\u0006\u0010Q\u001a\u00020,2\u0006\u0010G\u001a\u00020HH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bR\u0010S\u001a)\u0010T\u001a\u00020\r*\u00020\r2\u0006\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020\u0013H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bW\u0010X\u001at\u0010Y\u001a\u00020\u0006*\u00020Z2\u0006\u0010[\u001a\u00020,2\u0006\u0010\\\u001a\u00020,2\u0006\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010`\u001a\u0004\u0018\u00010^2\b\u0010a\u001a\u0004\u0018\u00010^2\b\u0010b\u001a\u0004\u0018\u00010^2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010c\u001a\u00020,2\u0006\u0010d\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u0016H\u0002\u001aR\u0010e\u001a\u00020\u0006*\u00020Z2\u0006\u0010[\u001a\u00020,2\u0006\u0010\\\u001a\u00020,2\u0006\u0010f\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010^2\b\u0010a\u001a\u0004\u0018\u00010^2\b\u0010b\u001a\u0004\u0018\u00010^2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u0016H\u0002\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u0013\u0010\u0003\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u0013\u0010\u0004\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006g"}, d2 = {"FirstBaselineOffset", "Landroidx/compose/ui/unit/Dp;", "F", "LastBaselineOffset", "TextFieldTopPadding", "IconsWithTextFieldLayout", "", "textField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "label", "placeholder", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "leading", "trailing", "singleLine", "", "leadingColor", "Landroidx/compose/ui/graphics/Color;", "trailingColor", "animationProgress", "", "IconsWithTextFieldLayout-SxpAMN0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZJJFLandroidx/compose/runtime/Composer;I)V", TextFieldImplKt.TextFieldId, "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "modifier", "enabled", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "leadingIcon", "trailingIcon", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "maxLines", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "TextFieldLayout", "decoratedPlaceholder", "decoratedLabel", "labelProgress", "indicatorWidth", "indicatorColor", "backgroundColor", "cursorColor", "TextFieldLayout-uBqXD2s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/text/TextStyle;ZILandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFFJJJLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;IIII)V", "calculateHeight", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-YbqEFUw", "(IZIIIIJF)I", "calculateWidth", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "calculateWidth-VsPV1Ek", "(IIIIIJ)I", "drawIndicatorLine", "lineWidth", "color", "drawIndicatorLine-H2RKhps", "(Landroidx/compose/ui/Modifier;FJ)Landroidx/compose/ui/Modifier;", "placeWithLabel", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "textfieldPlaceable", "Landroidx/compose/ui/layout/Placeable;", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "placeWithoutLabel", "textPlaceable", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldKt {
    private static final float FirstBaselineOffset = Dp.m3412constructorimpl(20);
    private static final float LastBaselineOffset = Dp.m3412constructorimpl(10);
    private static final float TextFieldTopPadding = Dp.m3412constructorimpl(4);

    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b6, code lost:
    
        if (r0.changed(r86) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04c9  */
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
    /* JADX WARN: Removed duplicated region for block: B:156:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a4  */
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
    /* JADX WARN: Removed duplicated region for block: B:94:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextField(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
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
        Composer startRestartGroup = composer.startRestartGroup(-833028745);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextField)P(17,10,9,1,12,15,6,11,7,16,3,18,5,4,14,8,2,13)160@8206L7,171@8760L39,173@8842L6,174@8967L17,176@9020L57,183@9270L137,179@9147L779:TextField.kt#jmzs0o");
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
                            keyboardActions2 = new KeyboardActions(null, null, null, null, null, null, 63, null);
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
                            cornerBasedShape = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
                            i25 = (-29360129) & i25;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                            cornerBasedShape = shape;
                        }
                        if ((262144 & i4) != 0) {
                            mutableInteractionSource4 = mutableInteractionSource3;
                            shape2 = cornerBasedShape;
                            textFieldColors3 = TextFieldDefaults.INSTANCE.m1055textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, 0, 48, 2097151);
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
                    TextFieldValue m3269copy3r_uNRQ$default = TextFieldValue.m3269copy3r_uNRQ$default(m1060TextField$lambda2(mutableState), value, 0L, (TextRange) null, 6, (Object) null);
                    startRestartGroup.startReplaceableGroup(-3686095);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(mutableState) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextField$2$1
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
                    TextField(m3269copy3r_uNRQ$default, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions4, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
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
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextField$3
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
                        TextFieldKt.TextField(value, onValueChange, modifier4, z12, z11, textStyle4, function212, function29, function210, function211, z10, visualTransformation3, keyboardOptions3, keyboardActions5, z16, i21, mutableInteractionSource5, shape3, textFieldColors4, composer2, i2 | 1, i3, i4);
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
            TextFieldValue m3269copy3r_uNRQ$default2 = TextFieldValue.m3269copy3r_uNRQ$default(m1060TextField$lambda2(mutableState2), value, 0L, (TextRange) null, 6, (Object) null);
            startRestartGroup.startReplaceableGroup(-3686095);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(mutableState2) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
            KeyboardOptions keyboardOptions42 = keyboardOptions2;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextField$2$1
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
            TextField(m3269copy3r_uNRQ$default2, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions42, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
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
        TextFieldValue m3269copy3r_uNRQ$default22 = TextFieldValue.m3269copy3r_uNRQ$default(m1060TextField$lambda2(mutableState22), value, 0L, (TextRange) null, 6, (Object) null);
        startRestartGroup.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(mutableState22) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
        KeyboardOptions keyboardOptions422 = keyboardOptions2;
        rememberedValue2 = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextField$2$1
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
        TextField(m3269copy3r_uNRQ$default22, (Function1<? super TextFieldValue, Unit>) rememberedValue2, modifier3, z7, z5, textStyle3, function25, function26, function28, function27, z9, visualTransformation2, keyboardOptions422, keyboardActions4, z8, i18, mutableInteractionSource4, shape2, textFieldColors3, startRestartGroup, i19 & 2147483520, (i20 & UcsErrorCode.KEYSTORE_ERROR) | (KeyboardActions.$stable << 9) | (i20 & 7168) | (i20 & 57344) | (i20 & Opcodes.ASM7) | (i20 & 3670016) | (i20 & 29360128) | (i20 & 234881024), 0);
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

    /* renamed from: TextField$lambda-2, reason: not valid java name */
    private static final TextFieldValue m1060TextField$lambda2(MutableState<TextFieldValue> mutableState) {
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
    /* JADX WARN: Removed duplicated region for block: B:163:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0480  */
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
    public static final void TextField(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function2<? super Composer, ? super Integer, Unit> function24, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSource mutableInteractionSource, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i2, final int i3, final int i4) {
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
        Composer startRestartGroup = composer.startRestartGroup(-833022333);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextField)P(17,10,9,1,12,15,6,11,7,16,3,18,5,4,14,8,2,13)278@14634L7,289@15188L39,291@15270L6,292@15395L17,294@15421L679:TextField.kt#jmzs0o");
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
                            shape2 = CornerBasedShape.copy$default(MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall(), null, null, CornerSizeKt.getZeroCornerSize(), CornerSizeKt.getZeroCornerSize(), 3, null);
                        }
                        if ((262144 & i4) != 0) {
                            i24 &= -234881025;
                            modifier3 = modifier2;
                            z7 = z6;
                            keyboardActions3 = keyboardActions5;
                            function26 = function25;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            textFieldColors3 = TextFieldDefaults.INSTANCE.m1055textFieldColorsdx8h9Zs(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, 0, 48, 2097151);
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
                            TextFieldType textFieldType = TextFieldType.Filled;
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
                    TextFieldType textFieldType2 = TextFieldType.Filled;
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
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextField$5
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
                        TextFieldKt.TextField(TextFieldValue.this, onValueChange, modifier4, z10, z13, textStyle4, function210, function211, function212, function213, z11, visualTransformation3, keyboardOptions4, keyboardActions4, z12, i20, mutableInteractionSource4, shape4, textFieldColors4, composer3, i2 | 1, i3, i4);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x034a  */
    /* renamed from: TextFieldLayout-uBqXD2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1062TextFieldLayoutuBqXD2s(final Modifier modifier, final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, final boolean z, final boolean z2, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final TextStyle textStyle, final boolean z3, int i, final VisualTransformation visualTransformation, final MutableInteractionSource interactionSource, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final long j, final long j2, final float f, final float f2, final long j3, final long j4, final long j5, final Shape shape, Composer composer, final int i2, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j6;
        int i11;
        long j7;
        long j8;
        Composer composer2;
        final int i12;
        ScopeUpdateScope endRestartGroup;
        int i13;
        int i14;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(keyboardOptions, "keyboardOptions");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(visualTransformation, "visualTransformation");
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Composer startRestartGroup = composer.startRestartGroup(2075840620);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextFieldLayout)P(14,22,15,4,16,9,8,19,18,13,23,7,3,2,11,20,12:c#ui.graphics.Color,21:c#ui.graphics.Color,10,6:c#ui.unit.Dp,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)346@16941L1355:TextField.kt#jmzs0o");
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
                    i14 = (i2 & 3670016) == 0 ? startRestartGroup.changed(keyboardActions) ? 1048576 : 524288 : 1572864;
                    if ((i5 & 128) != 0) {
                        i13 = (29360128 & i2) == 0 ? startRestartGroup.changed(textStyle) ? 8388608 : 4194304 : 12582912;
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
                                    if ((i5 & 16384) == 0) {
                                        i9 |= CpioConstants.C_ISBLK;
                                    } else if ((i3 & 57344) == 0) {
                                        i9 |= startRestartGroup.changed(function22) ? 16384 : 8192;
                                        if ((i5 & 32768) != 0) {
                                            i9 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                        } else if ((i3 & Opcodes.ASM7) == 0) {
                                            i9 |= startRestartGroup.changed(function23) ? 131072 : 65536;
                                        }
                                        if ((i5 & 65536) != 0) {
                                            i9 |= 1572864;
                                        } else if ((i3 & 3670016) == 0) {
                                            i9 |= startRestartGroup.changed(j) ? 1048576 : 524288;
                                        }
                                        if ((i5 & 131072) != 0) {
                                            i9 |= 12582912;
                                        } else if ((i3 & 29360128) == 0) {
                                            i9 |= startRestartGroup.changed(j2) ? 8388608 : 4194304;
                                        }
                                        if ((i5 & 262144) != 0) {
                                            i9 |= 100663296;
                                        } else if ((i3 & 234881024) == 0) {
                                            i9 |= startRestartGroup.changed(f) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                                        }
                                        if ((i5 & 524288) != 0) {
                                            i10 = LZMA2Options.DICT_SIZE_MAX;
                                        } else {
                                            if ((i3 & 1879048192) == 0) {
                                                i10 = startRestartGroup.changed(f2) ? 536870912 : 268435456;
                                            }
                                            if ((i5 & 1048576) == 0) {
                                                i11 = i4 | 6;
                                                j6 = j3;
                                            } else {
                                                j6 = j3;
                                                if ((i4 & 14) == 0) {
                                                    i11 = i4 | (startRestartGroup.changed(j6) ? 4 : 2);
                                                } else {
                                                    i11 = i4;
                                                }
                                            }
                                            if ((i5 & 2097152) == 0) {
                                                i11 |= 48;
                                                j7 = j4;
                                            } else {
                                                j7 = j4;
                                                if ((i4 & 112) == 0) {
                                                    i11 |= startRestartGroup.changed(j7) ? 32 : 16;
                                                }
                                            }
                                            int i15 = i11;
                                            if ((i5 & 4194304) == 0) {
                                                i15 |= 384;
                                            } else if ((i4 & 896) == 0) {
                                                j8 = j5;
                                                i15 |= startRestartGroup.changed(j8) ? 256 : 128;
                                                if ((i5 & 8388608) != 0) {
                                                    i15 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                                                } else if ((i4 & 7168) == 0) {
                                                    i15 |= startRestartGroup.changed(shape) ? 2048 : 1024;
                                                }
                                                if (((1533916891 & i6) ^ 306783378) == 0 || ((1533916891 & i9) ^ 306783378) != 0 || ((i15 & 5851) ^ 1170) != 0 || !startRestartGroup.getSkipping()) {
                                                    int i16 = i8 != 0 ? Integer.MAX_VALUE : i;
                                                    final int i17 = i9;
                                                    final int i18 = i6;
                                                    int i19 = i6 << 3;
                                                    composer2 = startRestartGroup;
                                                    BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                                            int i21;
                                                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                            ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                                            if ((i20 & 14) == 0) {
                                                                i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                                            } else {
                                                                i21 = i20;
                                                            }
                                                            if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                                Function2<Composer, Integer, Unit> function24 = function2;
                                                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                                Function2<Composer, Integer, Unit> function25 = function22;
                                                                Function2<Composer, Integer, Unit> function26 = function23;
                                                                boolean z4 = z3;
                                                                long j9 = j;
                                                                long j10 = j2;
                                                                float f3 = f;
                                                                int i22 = i17;
                                                                TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i18 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                                                return;
                                                            }
                                                            composer3.skipToGroupEnd();
                                                        }
                                                    }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19 & 3670016) | (KeyboardActions.$stable << 21) | (i19 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                                    i12 = i16;
                                                } else {
                                                    startRestartGroup.skipToGroupEnd();
                                                    i12 = i;
                                                    composer2 = startRestartGroup;
                                                }
                                                endRestartGroup = composer2.endRestartGroup();
                                                if (endRestartGroup == null) {
                                                    return;
                                                }
                                                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$2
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
                                                        TextFieldKt.m1062TextFieldLayoutuBqXD2s(Modifier.this, value, onValueChange, z, z2, keyboardOptions, keyboardActions, textStyle, z3, i12, visualTransformation, interactionSource, function3, function2, function22, function23, j, j2, f, f2, j3, j4, j5, shape, composer3, i2 | 1, i3, i4, i5);
                                                    }
                                                });
                                                return;
                                            }
                                            j8 = j5;
                                            if ((i5 & 8388608) != 0) {
                                            }
                                            if (((1533916891 & i6) ^ 306783378) == 0) {
                                            }
                                            if (i8 != 0) {
                                            }
                                            final int i172 = i9;
                                            final int i182 = i6;
                                            int i192 = i6 << 3;
                                            composer2 = startRestartGroup;
                                            BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                                    int i21;
                                                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                    ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                                    if ((i20 & 14) == 0) {
                                                        i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                                    } else {
                                                        i21 = i20;
                                                    }
                                                    if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                        Function2<Composer, Integer, Unit> function24 = function2;
                                                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                        Function2<Composer, Integer, Unit> function25 = function22;
                                                        Function2<Composer, Integer, Unit> function26 = function23;
                                                        boolean z4 = z3;
                                                        long j9 = j;
                                                        long j10 = j2;
                                                        float f3 = f;
                                                        int i22 = i172;
                                                        TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i182 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                                        return;
                                                    }
                                                    composer3.skipToGroupEnd();
                                                }
                                            }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192 & 3670016) | (KeyboardActions.$stable << 21) | (i192 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                            i12 = i16;
                                            endRestartGroup = composer2.endRestartGroup();
                                            if (endRestartGroup == null) {
                                            }
                                        }
                                        i9 |= i10;
                                        if ((i5 & 1048576) == 0) {
                                        }
                                        if ((i5 & 2097152) == 0) {
                                        }
                                        int i152 = i11;
                                        if ((i5 & 4194304) == 0) {
                                        }
                                        j8 = j5;
                                        if ((i5 & 8388608) != 0) {
                                        }
                                        if (((1533916891 & i6) ^ 306783378) == 0) {
                                        }
                                        if (i8 != 0) {
                                        }
                                        final int i1722 = i9;
                                        final int i1822 = i6;
                                        int i1922 = i6 << 3;
                                        composer2 = startRestartGroup;
                                        BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                                int i21;
                                                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                                ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                                if ((i20 & 14) == 0) {
                                                    i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                                } else {
                                                    i21 = i20;
                                                }
                                                if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                    Function2<Composer, Integer, Unit> function24 = function2;
                                                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                    Function2<Composer, Integer, Unit> function25 = function22;
                                                    Function2<Composer, Integer, Unit> function26 = function23;
                                                    boolean z4 = z3;
                                                    long j9 = j;
                                                    long j10 = j2;
                                                    float f3 = f;
                                                    int i22 = i1722;
                                                    TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i1822 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                                    return;
                                                }
                                                composer3.skipToGroupEnd();
                                            }
                                        }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922 & 3670016) | (KeyboardActions.$stable << 21) | (i1922 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                        i12 = i16;
                                        endRestartGroup = composer2.endRestartGroup();
                                        if (endRestartGroup == null) {
                                        }
                                    }
                                    if ((i5 & 32768) != 0) {
                                    }
                                    if ((i5 & 65536) != 0) {
                                    }
                                    if ((i5 & 131072) != 0) {
                                    }
                                    if ((i5 & 262144) != 0) {
                                    }
                                    if ((i5 & 524288) != 0) {
                                    }
                                    i9 |= i10;
                                    if ((i5 & 1048576) == 0) {
                                    }
                                    if ((i5 & 2097152) == 0) {
                                    }
                                    int i1522 = i11;
                                    if ((i5 & 4194304) == 0) {
                                    }
                                    j8 = j5;
                                    if ((i5 & 8388608) != 0) {
                                    }
                                    if (((1533916891 & i6) ^ 306783378) == 0) {
                                    }
                                    if (i8 != 0) {
                                    }
                                    final int i17222 = i9;
                                    final int i18222 = i6;
                                    int i19222 = i6 << 3;
                                    composer2 = startRestartGroup;
                                    BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                            int i21;
                                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                            ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                            if ((i20 & 14) == 0) {
                                                i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                            } else {
                                                i21 = i20;
                                            }
                                            if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                Function2<Composer, Integer, Unit> function24 = function2;
                                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                                Function2<Composer, Integer, Unit> function25 = function22;
                                                Function2<Composer, Integer, Unit> function26 = function23;
                                                boolean z4 = z3;
                                                long j9 = j;
                                                long j10 = j2;
                                                float f3 = f;
                                                int i22 = i17222;
                                                TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i18222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                    i12 = i16;
                                    endRestartGroup = composer2.endRestartGroup();
                                    if (endRestartGroup == null) {
                                    }
                                }
                                if ((i5 & 16384) == 0) {
                                }
                                if ((i5 & 32768) != 0) {
                                }
                                if ((i5 & 65536) != 0) {
                                }
                                if ((i5 & 131072) != 0) {
                                }
                                if ((i5 & 262144) != 0) {
                                }
                                if ((i5 & 524288) != 0) {
                                }
                                i9 |= i10;
                                if ((i5 & 1048576) == 0) {
                                }
                                if ((i5 & 2097152) == 0) {
                                }
                                int i15222 = i11;
                                if ((i5 & 4194304) == 0) {
                                }
                                j8 = j5;
                                if ((i5 & 8388608) != 0) {
                                }
                                if (((1533916891 & i6) ^ 306783378) == 0) {
                                }
                                if (i8 != 0) {
                                }
                                final int i172222 = i9;
                                final int i182222 = i6;
                                int i192222 = i6 << 3;
                                composer2 = startRestartGroup;
                                BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                        int i21;
                                        Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                        ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                        if ((i20 & 14) == 0) {
                                            i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                        } else {
                                            i21 = i20;
                                        }
                                        if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                            Function2<Composer, Integer, Unit> function24 = function2;
                                            Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                            Function2<Composer, Integer, Unit> function25 = function22;
                                            Function2<Composer, Integer, Unit> function26 = function23;
                                            boolean z4 = z3;
                                            long j9 = j;
                                            long j10 = j2;
                                            float f3 = f;
                                            int i22 = i172222;
                                            TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i182222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                                i12 = i16;
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                }
                            }
                            if ((i5 & 8192) != 0) {
                            }
                            if ((i5 & 16384) == 0) {
                            }
                            if ((i5 & 32768) != 0) {
                            }
                            if ((i5 & 65536) != 0) {
                            }
                            if ((i5 & 131072) != 0) {
                            }
                            if ((i5 & 262144) != 0) {
                            }
                            if ((i5 & 524288) != 0) {
                            }
                            i9 |= i10;
                            if ((i5 & 1048576) == 0) {
                            }
                            if ((i5 & 2097152) == 0) {
                            }
                            int i152222 = i11;
                            if ((i5 & 4194304) == 0) {
                            }
                            j8 = j5;
                            if ((i5 & 8388608) != 0) {
                            }
                            if (((1533916891 & i6) ^ 306783378) == 0) {
                            }
                            if (i8 != 0) {
                            }
                            final int i1722222 = i9;
                            final int i1822222 = i6;
                            int i1922222 = i6 << 3;
                            composer2 = startRestartGroup;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                    int i21;
                                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                    ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                    if ((i20 & 14) == 0) {
                                        i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                    } else {
                                        i21 = i20;
                                    }
                                    if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                        Function2<Composer, Integer, Unit> function24 = function2;
                                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                        Function2<Composer, Integer, Unit> function25 = function22;
                                        Function2<Composer, Integer, Unit> function26 = function23;
                                        boolean z4 = z3;
                                        long j9 = j;
                                        long j10 = j2;
                                        float f3 = f;
                                        int i22 = i1722222;
                                        TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i1822222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922222 & 3670016) | (KeyboardActions.$stable << 21) | (i1922222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                            i12 = i16;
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
                        if ((i5 & 16384) == 0) {
                        }
                        if ((i5 & 32768) != 0) {
                        }
                        if ((i5 & 65536) != 0) {
                        }
                        if ((i5 & 131072) != 0) {
                        }
                        if ((i5 & 262144) != 0) {
                        }
                        if ((i5 & 524288) != 0) {
                        }
                        i9 |= i10;
                        if ((i5 & 1048576) == 0) {
                        }
                        if ((i5 & 2097152) == 0) {
                        }
                        int i1522222 = i11;
                        if ((i5 & 4194304) == 0) {
                        }
                        j8 = j5;
                        if ((i5 & 8388608) != 0) {
                        }
                        if (((1533916891 & i6) ^ 306783378) == 0) {
                        }
                        if (i8 != 0) {
                        }
                        final int i17222222 = i9;
                        final int i18222222 = i6;
                        int i19222222 = i6 << 3;
                        composer2 = startRestartGroup;
                        BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                                int i21;
                                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                                ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                                if ((i20 & 14) == 0) {
                                    i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                                } else {
                                    i21 = i20;
                                }
                                if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                    Function2<Composer, Integer, Unit> function24 = function2;
                                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                    Function2<Composer, Integer, Unit> function25 = function22;
                                    Function2<Composer, Integer, Unit> function26 = function23;
                                    boolean z4 = z3;
                                    long j9 = j;
                                    long j10 = j2;
                                    float f3 = f;
                                    int i22 = i17222222;
                                    TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i18222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                        i12 = i16;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i6 |= i13;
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
                    if ((i5 & 16384) == 0) {
                    }
                    if ((i5 & 32768) != 0) {
                    }
                    if ((i5 & 65536) != 0) {
                    }
                    if ((i5 & 131072) != 0) {
                    }
                    if ((i5 & 262144) != 0) {
                    }
                    if ((i5 & 524288) != 0) {
                    }
                    i9 |= i10;
                    if ((i5 & 1048576) == 0) {
                    }
                    if ((i5 & 2097152) == 0) {
                    }
                    int i15222222 = i11;
                    if ((i5 & 4194304) == 0) {
                    }
                    j8 = j5;
                    if ((i5 & 8388608) != 0) {
                    }
                    if (((1533916891 & i6) ^ 306783378) == 0) {
                    }
                    if (i8 != 0) {
                    }
                    final int i172222222 = i9;
                    final int i182222222 = i6;
                    int i192222222 = i6 << 3;
                    composer2 = startRestartGroup;
                    BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                            int i21;
                            Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                            ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                            if ((i20 & 14) == 0) {
                                i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                Function2<Composer, Integer, Unit> function24 = function2;
                                Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                                Function2<Composer, Integer, Unit> function25 = function22;
                                Function2<Composer, Integer, Unit> function26 = function23;
                                boolean z4 = z3;
                                long j9 = j;
                                long j10 = j2;
                                float f3 = f;
                                int i22 = i172222222;
                                TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i182222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                    i12 = i16;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i6 |= i14;
                if ((i5 & 128) != 0) {
                }
                i6 |= i13;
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
                if ((i5 & 16384) == 0) {
                }
                if ((i5 & 32768) != 0) {
                }
                if ((i5 & 65536) != 0) {
                }
                if ((i5 & 131072) != 0) {
                }
                if ((i5 & 262144) != 0) {
                }
                if ((i5 & 524288) != 0) {
                }
                i9 |= i10;
                if ((i5 & 1048576) == 0) {
                }
                if ((i5 & 2097152) == 0) {
                }
                int i152222222 = i11;
                if ((i5 & 4194304) == 0) {
                }
                j8 = j5;
                if ((i5 & 8388608) != 0) {
                }
                if (((1533916891 & i6) ^ 306783378) == 0) {
                }
                if (i8 != 0) {
                }
                final int i1722222222 = i9;
                final int i1822222222 = i6;
                int i1922222222 = i6 << 3;
                composer2 = startRestartGroup;
                BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                        int i21;
                        Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                        ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                        if ((i20 & 14) == 0) {
                            i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                            Function2<Composer, Integer, Unit> function24 = function2;
                            Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                            Function2<Composer, Integer, Unit> function25 = function22;
                            Function2<Composer, Integer, Unit> function26 = function23;
                            boolean z4 = z3;
                            long j9 = j;
                            long j10 = j2;
                            float f3 = f;
                            int i22 = i1722222222;
                            TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i1822222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i1922222222 & 3670016) | (KeyboardActions.$stable << 21) | (i1922222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
                i12 = i16;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i6 |= i7;
            if ((i5 & 64) == 0) {
            }
            i6 |= i14;
            if ((i5 & 128) != 0) {
            }
            i6 |= i13;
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
            if ((i5 & 16384) == 0) {
            }
            if ((i5 & 32768) != 0) {
            }
            if ((i5 & 65536) != 0) {
            }
            if ((i5 & 131072) != 0) {
            }
            if ((i5 & 262144) != 0) {
            }
            if ((i5 & 524288) != 0) {
            }
            i9 |= i10;
            if ((i5 & 1048576) == 0) {
            }
            if ((i5 & 2097152) == 0) {
            }
            int i1522222222 = i11;
            if ((i5 & 4194304) == 0) {
            }
            j8 = j5;
            if ((i5 & 8388608) != 0) {
            }
            if (((1533916891 & i6) ^ 306783378) == 0) {
            }
            if (i8 != 0) {
            }
            final int i17222222222 = i9;
            final int i18222222222 = i6;
            int i19222222222 = i6 << 3;
            composer2 = startRestartGroup;
            BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                    int i21;
                    Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                    ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                    if ((i20 & 14) == 0) {
                        i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                    } else {
                        i21 = i20;
                    }
                    if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                        Function2<Composer, Integer, Unit> function24 = function2;
                        Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                        Function2<Composer, Integer, Unit> function25 = function22;
                        Function2<Composer, Integer, Unit> function26 = function23;
                        boolean z4 = z3;
                        long j9 = j;
                        long j10 = j2;
                        float f3 = f;
                        int i22 = i17222222222;
                        TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i18222222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i19222222222 & 3670016) | (KeyboardActions.$stable << 21) | (i19222222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
            i12 = i16;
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
        i6 |= i14;
        if ((i5 & 128) != 0) {
        }
        i6 |= i13;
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
        if ((i5 & 16384) == 0) {
        }
        if ((i5 & 32768) != 0) {
        }
        if ((i5 & 65536) != 0) {
        }
        if ((i5 & 131072) != 0) {
        }
        if ((i5 & 262144) != 0) {
        }
        if ((i5 & 524288) != 0) {
        }
        i9 |= i10;
        if ((i5 & 1048576) == 0) {
        }
        if ((i5 & 2097152) == 0) {
        }
        int i15222222222 = i11;
        if ((i5 & 4194304) == 0) {
        }
        j8 = j5;
        if ((i5 & 8388608) != 0) {
        }
        if (((1533916891 & i6) ^ 306783378) == 0) {
        }
        if (i8 != 0) {
        }
        final int i172222222222 = i9;
        final int i182222222222 = i6;
        int i192222222222 = i6 << 3;
        composer2 = startRestartGroup;
        BasicTextFieldKt.BasicTextField(value, onValueChange, m1069drawIndicatorLineH2RKhps(BackgroundKt.m200backgroundbw27NRU(SizeKt.m439defaultMinSizeVpY3zN4(modifier, TextFieldDefaults.INSTANCE.m1053getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m1052getMinHeightD9Ej5fM()), j7, shape), f2, j6), z, z2, textStyle, keyboardOptions, keyboardActions, z3, i16, visualTransformation, (Function1<? super TextLayoutResult, Unit>) null, interactionSource, new SolidColor(j8, null), ComposableLambdaKt.composableLambda(startRestartGroup, -819911731, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$TextFieldLayout$1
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

            public final void invoke(Function2<? super Composer, ? super Integer, Unit> coreTextField, Composer composer3, int i20) {
                int i21;
                Intrinsics.checkNotNullParameter(coreTextField, "coreTextField");
                ComposerKt.sourceInformation(composer3, "C368@17851L429:TextField.kt#jmzs0o");
                if ((i20 & 14) == 0) {
                    i21 = i20 | (composer3.changed(coreTextField) ? 4 : 2);
                } else {
                    i21 = i20;
                }
                if (((i21 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                    Function2<Composer, Integer, Unit> function24 = function2;
                    Function3<Modifier, Composer, Integer, Unit> function32 = function3;
                    Function2<Composer, Integer, Unit> function25 = function22;
                    Function2<Composer, Integer, Unit> function26 = function23;
                    boolean z4 = z3;
                    long j9 = j;
                    long j10 = j2;
                    float f3 = f;
                    int i22 = i172222222222;
                    TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(coreTextField, function24, function32, function25, function26, z4, j9, j10, f3, composer3, (i22 & 234881024) | (i21 & 14) | ((i22 >> 6) & 112) | (i22 & 896) | ((i22 >> 3) & 7168) | ((i22 >> 3) & 57344) | ((i182222222222 >> 9) & Opcodes.ASM7) | (3670016 & i22) | (29360128 & i22));
                    return;
                }
                composer3.skipToGroupEnd();
            }
        }), composer2, ((i6 >> 3) & 126) | (i6 & 7168) | (i6 & 57344) | ((i6 >> 6) & Opcodes.ASM7) | (i192222222222 & 3670016) | (KeyboardActions.$stable << 21) | (i192222222222 & 29360128) | (234881024 & i6) | (1879048192 & i6), (i9 & 14) | CpioConstants.C_ISBLK | ((i9 << 3) & 896), 2048);
        i12 = i16;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IconsWithTextFieldLayout-SxpAMN0, reason: not valid java name */
    public static final void m1059IconsWithTextFieldLayoutSxpAMN0(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final boolean z, final long j, final long j2, final float f, Composer composer, final int i) {
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        String str3;
        String str4;
        Composer composer2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Composer startRestartGroup = composer.startRestartGroup(178502533);
        ComposerKt.sourceInformation(startRestartGroup, "C(IconsWithTextFieldLayout)P(6,1,4,2,7,5,3:c#ui.graphics.Color,8:c#ui.graphics.Color)399@18807L109,402@18921L1634:TextField.kt#jmzs0o");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= startRestartGroup.changed(function22) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= startRestartGroup.changed(function3) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= startRestartGroup.changed(function23) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= startRestartGroup.changed(function24) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= startRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= startRestartGroup.changed(j) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= startRestartGroup.changed(j2) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i2 |= startRestartGroup.changed(f) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i5 = i2;
        if (((191739611 & i5) ^ 38347922) != 0 || !startRestartGroup.getSkipping()) {
            Boolean valueOf = Boolean.valueOf(z);
            Float valueOf2 = Float.valueOf(f);
            int i6 = i5 >> 21;
            startRestartGroup.startReplaceableGroup(-3686552);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
            boolean changed = startRestartGroup.changed(valueOf) | startRestartGroup.changed(valueOf2);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new TextFieldMeasurePolicy(z, f);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            TextFieldMeasurePolicy textFieldMeasurePolicy = (TextFieldMeasurePolicy) rememberedValue;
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
            Updater.m1122setimpl(m1115constructorimpl, textFieldMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
            startRestartGroup.enableReusing();
            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            startRestartGroup.startReplaceableGroup(-804089035);
            ComposerKt.sourceInformation(startRestartGroup, "C438@20317L183:TextField.kt#jmzs0o");
            startRestartGroup.startReplaceableGroup(-804089035);
            ComposerKt.sourceInformation(startRestartGroup, "405@19000L338");
            if (function23 != null) {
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
                startRestartGroup.startReplaceableGroup(-447676355);
                ComposerKt.sourceInformation(startRestartGroup, "C409@19192L128:TextField.kt#jmzs0o");
                str = "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh";
                i3 = -1990474327;
                i4 = i5;
                str2 = "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo";
                str3 = "C:CompositionLocal.kt#9igjgp";
                str4 = "C72@3384L9:Box.kt#2w3rfo";
                composer2 = startRestartGroup;
                TextFieldImplKt.m1056DecorationeuL9pac(j, null, null, function23, startRestartGroup, ((i5 >> 18) & 14) | (i5 & 7168), 6);
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            } else {
                i3 = -1990474327;
                str = "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh";
                i4 = i5;
                str2 = "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo";
                str3 = "C:CompositionLocal.kt#9igjgp";
                str4 = "C72@3384L9:Box.kt#2w3rfo";
                composer2 = startRestartGroup;
            }
            composer2.endReplaceableGroup();
            composer2.startReplaceableGroup(-804088631);
            ComposerKt.sourceInformation(composer2, "416@19405L341");
            if (function24 != null) {
                Modifier then2 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.TrailingId).then(TextFieldImplKt.getIconDefaultSizeModifier());
                Alignment center2 = Alignment.INSTANCE.getCenter();
                composer2.startReplaceableGroup(i3);
                str6 = str2;
                ComposerKt.sourceInformation(composer2, str6);
                MeasurePolicy rememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer2, 6);
                composer2.startReplaceableGroup(1376089394);
                String str11 = str;
                ComposerKt.sourceInformation(composer2, str11);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                String str12 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str12);
                Object consume7 = composer2.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Density density3 = (Density) consume7;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str12);
                Object consume8 = composer2.consume(localLayoutDirection3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LayoutDirection layoutDirection3 = (LayoutDirection) consume8;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration3 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str12);
                Object consume9 = composer2.consume(localViewConfiguration3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ViewConfiguration viewConfiguration3 = (ViewConfiguration) consume9;
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf3 = LayoutKt.materializerOf(then2);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                composer2.disableReusing();
                Composer m1115constructorimpl3 = Updater.m1115constructorimpl(composer2);
                Updater.m1122setimpl(m1115constructorimpl3, rememberBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl3, density3, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl3, layoutDirection3, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl3, viewConfiguration3, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                composer2.enableReusing();
                materializerOf3.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                composer2.startReplaceableGroup(-1253629305);
                String str13 = str4;
                ComposerKt.sourceInformation(composer2, str13);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                composer2.startReplaceableGroup(-447675949);
                ComposerKt.sourceInformation(composer2, "C420@19598L130:TextField.kt#jmzs0o");
                str8 = str13;
                str7 = str12;
                str5 = str11;
                TextFieldImplKt.m1056DecorationeuL9pac(j2, null, null, function24, composer2, (i6 & 14) | ((i4 >> 3) & 7168), 6);
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            } else {
                str5 = str;
                str6 = str2;
                str7 = str3;
                str8 = str4;
            }
            composer2.endReplaceableGroup();
            float m3412constructorimpl = Dp.m3412constructorimpl(TextFieldImplKt.getTextFieldPadding() - TextFieldImplKt.getHorizontalIconPadding());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float textFieldPadding = function23 != null ? m3412constructorimpl : TextFieldImplKt.getTextFieldPadding();
            if (function24 == null) {
                m3412constructorimpl = TextFieldImplKt.getTextFieldPadding();
            }
            Modifier m417paddingqDBjuR0$default = PaddingKt.m417paddingqDBjuR0$default(companion2, textFieldPadding, 0.0f, m3412constructorimpl, 0.0f, 10, null);
            composer2.startReplaceableGroup(-804087929);
            ComposerKt.sourceInformation(composer2, "433@20110L59");
            if (function3 != null) {
                function3.invoke(LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.PlaceholderId).then(m417paddingqDBjuR0$default), composer2, Integer.valueOf((i4 >> 3) & 112));
            }
            composer2.endReplaceableGroup();
            composer2.startReplaceableGroup(-804087800);
            ComposerKt.sourceInformation(composer2, "436@20233L57");
            if (function22 != null) {
                Modifier then3 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.LabelId).then(m417paddingqDBjuR0$default);
                composer2.startReplaceableGroup(-1990474327);
                ComposerKt.sourceInformation(composer2, str6);
                MeasurePolicy rememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                composer2.startReplaceableGroup(1376089394);
                ComposerKt.sourceInformation(composer2, str5);
                ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
                str10 = str7;
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
                Object consume10 = composer2.consume(localDensity4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Density density4 = (Density) consume10;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection4 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
                Object consume11 = composer2.consume(localLayoutDirection4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LayoutDirection layoutDirection4 = (LayoutDirection) consume11;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration4 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
                Object consume12 = composer2.consume(localViewConfiguration4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ViewConfiguration viewConfiguration4 = (ViewConfiguration) consume12;
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf4 = LayoutKt.materializerOf(then3);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                composer2.disableReusing();
                Composer m1115constructorimpl4 = Updater.m1115constructorimpl(composer2);
                Updater.m1122setimpl(m1115constructorimpl4, rememberBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl4, density4, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl4, layoutDirection4, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl4, viewConfiguration4, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                composer2.enableReusing();
                materializerOf4.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                composer2.startReplaceableGroup(-1253629305);
                str9 = str8;
                ComposerKt.sourceInformation(composer2, str9);
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                composer2.startReplaceableGroup(-447675266);
                ComposerKt.sourceInformation(composer2, "C436@20281L7:TextField.kt#jmzs0o");
                function22.invoke(composer2, Integer.valueOf((i4 >> 3) & 14));
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            } else {
                str9 = str8;
                str10 = str7;
            }
            composer2.endReplaceableGroup();
            Modifier then4 = LayoutIdKt.layoutId(Modifier.INSTANCE, TextFieldImplKt.TextFieldId).then(m417paddingqDBjuR0$default);
            composer2.startReplaceableGroup(-1990474327);
            ComposerKt.sourceInformation(composer2, str6);
            MeasurePolicy rememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, composer2, 48);
            composer2.startReplaceableGroup(1376089394);
            ComposerKt.sourceInformation(composer2, str5);
            ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
            Object consume13 = composer2.consume(localDensity5);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Density density5 = (Density) consume13;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection5 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
            Object consume14 = composer2.consume(localLayoutDirection5);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            LayoutDirection layoutDirection5 = (LayoutDirection) consume14;
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration5 = CompositionLocalsKt.getLocalViewConfiguration();
            ComposerKt.sourceInformationMarkerStart(composer2, 103361330, str10);
            Object consume15 = composer2.consume(localViewConfiguration5);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ViewConfiguration viewConfiguration5 = (ViewConfiguration) consume15;
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf5 = LayoutKt.materializerOf(then4);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor5);
            } else {
                composer2.useNode();
            }
            composer2.disableReusing();
            Composer m1115constructorimpl5 = Updater.m1115constructorimpl(composer2);
            Updater.m1122setimpl(m1115constructorimpl5, rememberBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m1122setimpl(m1115constructorimpl5, density5, ComposeUiNode.INSTANCE.getSetDensity());
            Updater.m1122setimpl(m1115constructorimpl5, layoutDirection5, ComposeUiNode.INSTANCE.getSetLayoutDirection());
            Updater.m1122setimpl(m1115constructorimpl5, viewConfiguration5, ComposeUiNode.INSTANCE.getSetViewConfiguration());
            composer2.enableReusing();
            materializerOf5.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            composer2.startReplaceableGroup(-1253629305);
            ComposerKt.sourceInformation(composer2, str9);
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            composer2.startReplaceableGroup(-447675072);
            ComposerKt.sourceInformation(composer2, "C442@20475L11:TextField.kt#jmzs0o");
            function2.invoke(composer2, Integer.valueOf(i4 & 14));
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldKt$IconsWithTextFieldLayout$2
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

            public final void invoke(Composer composer3, int i7) {
                TextFieldKt.m1059IconsWithTextFieldLayoutSxpAMN0(function2, function22, function3, function23, function24, z, j, j2, f, composer3, i | 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateWidth-VsPV1Ek, reason: not valid java name */
    public static final int m1068calculateWidthVsPV1Ek(int i, int i2, int i3, int i4, int i5, long j) {
        return Math.max(i + Math.max(i3, Math.max(i4, i5)) + i2, Constraints.m3382getMinWidthimpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: calculateHeight-YbqEFUw, reason: not valid java name */
    public static final int m1067calculateHeightYbqEFUw(int i, boolean z, int i2, int i3, int i4, int i5, long j, float f) {
        float f2 = LastBaselineOffset * f;
        float f3 = TextFieldTopPadding * f;
        float textFieldPadding = TextFieldImplKt.getTextFieldPadding() * f;
        int max = Math.max(i, i5);
        return Math.max(MathKt.roundToInt(z ? i2 + f3 + max + f2 : (textFieldPadding * 2) + max), Math.max(Math.max(i3, i4), Constraints.m3381getMinHeightimpl(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeWithLabel(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, boolean z, int i3, int i4, float f, float f2) {
        int roundToInt = MathKt.roundToInt(TextFieldImplKt.getTextFieldPadding() * f2);
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, 0, Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable5 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, i - placeable5.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable5.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable2 != null) {
            if (z) {
                roundToInt = Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i2);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, TextFieldImplKt.widthOrZero(placeable4), roundToInt - MathKt.roundToInt((roundToInt - i3) * f), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, TextFieldImplKt.widthOrZero(placeable4), i4, 0.0f, 4, null);
        if (placeable3 == null) {
            return;
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, TextFieldImplKt.widthOrZero(placeable4), i4, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeWithoutLabel(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, boolean z, float f) {
        int roundToInt = MathKt.roundToInt(TextFieldImplKt.getTextFieldPadding() * f);
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, Alignment.INSTANCE.getCenterVertically().align(placeable3.getHeight(), i2), 0.0f, 4, null);
        }
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i - placeable4.getWidth(), Alignment.INSTANCE.getCenterVertically().align(placeable4.getHeight(), i2), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, TextFieldImplKt.widthOrZero(placeable3), z ? Alignment.INSTANCE.getCenterVertically().align(placeable.getHeight(), i2) : roundToInt, 0.0f, 4, null);
        if (placeable2 == null) {
            return;
        }
        if (z) {
            roundToInt = Alignment.INSTANCE.getCenterVertically().align(placeable2.getHeight(), i2);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, TextFieldImplKt.widthOrZero(placeable3), roundToInt, 0.0f, 4, null);
    }

    /* renamed from: drawIndicatorLine-H2RKhps, reason: not valid java name */
    public static final Modifier m1069drawIndicatorLineH2RKhps(Modifier drawIndicatorLine, final float f, final long j) {
        Intrinsics.checkNotNullParameter(drawIndicatorLine, "$this$drawIndicatorLine");
        return DrawModifierKt.drawBehind(drawIndicatorLine, new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.TextFieldKt$drawIndicatorLine$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                invoke2(drawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DrawScope drawBehind) {
                Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                float density = f * drawBehind.getDensity();
                float m1282getHeightimpl = Size.m1282getHeightimpl(drawBehind.mo1857getSizeNHjbRc()) - (density / 2);
                DrawScope.DefaultImpls.m1898drawLineNGM6Ib0$default(drawBehind, j, OffsetKt.Offset(0.0f, m1282getHeightimpl), OffsetKt.Offset(Size.m1285getWidthimpl(drawBehind.mo1857getSizeNHjbRc()), m1282getHeightimpl), density, 0, null, 0.0f, null, 0, 496, null);
            }
        });
    }
}
