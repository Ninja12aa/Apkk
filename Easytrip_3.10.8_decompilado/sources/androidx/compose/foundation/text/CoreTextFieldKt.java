package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.TextFieldDelegate;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.internal.ServerProtocol;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: CoreTextField.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aä\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001323\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0001¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010'\u001a\u0015\u0010(\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010)\u001a[\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000\u001a \u00103\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0013H\u0002\u001a\u001c\u00107\u001a\u00020\u0007*\u00020\u00072\u0006\u0010-\u001a\u00020.2\u0006\u0010$\u001a\u00020%H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, d2 = {"CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "", "maxLines", "", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SelectionToolbarAndHandles", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "notifyTextInputServiceOnFocusChange", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/compose/foundation/text/TextFieldState;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "previewKeyEventToDeselectOnBack", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CoreTextFieldKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x065c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0320 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0412  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoreTextField(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, Modifier modifier, TextStyle textStyle, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function1, MutableInteractionSource mutableInteractionSource, Brush brush, boolean z, int i, ImeOptions imeOptions, KeyboardActions keyboardActions, boolean z2, boolean z3, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2, final int i3, final int i4) {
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
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        Modifier modifier2;
        SolidColor solidColor;
        ImeOptions imeOptions2;
        Modifier modifier3;
        Brush brush2;
        boolean z4;
        KeyboardActions keyboardActions2;
        int i17;
        boolean z5;
        VisualTransformation visualTransformation2;
        ImeOptions imeOptions3;
        MutableInteractionSource mutableInteractionSource2;
        int i18;
        boolean z6;
        Function1<? super TextLayoutResult, Unit> function12;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33;
        TextStyle textStyle2;
        TextInputService textInputService;
        boolean changed;
        Object rememberedValue;
        boolean changed2;
        Object rememberedValue2;
        ImeOptions imeOptions4;
        TransformedText m639applyCompositionDecoration72CqOWE;
        Object rememberedValue3;
        Object rememberedValue4;
        Object rememberedValue5;
        UndoManager undoManager;
        Modifier modifier4;
        MutableInteractionSource mutableInteractionSource3;
        Function1<ImeAction, Unit> function13;
        Modifier pointerHoverIcon$default;
        final boolean z7;
        Modifier.Companion companion;
        Composer composer2;
        final Modifier modifier5;
        final TextStyle textStyle3;
        final Function1<? super TextLayoutResult, Unit> function14;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z8;
        final KeyboardActions keyboardActions3;
        final boolean z9;
        final VisualTransformation visualTransformation3;
        final int i19;
        final boolean z10;
        final ImeOptions imeOptions5;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function34;
        final Brush brush3;
        ScopeUpdateScope endRestartGroup;
        int i20;
        int i21;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(-55015061);
        ComposerKt.sourceInformation(startRestartGroup, "C(CoreTextField)P(13,9,7,12,14,8,4!1,11,6,3,5,2,10)182@10171L21,188@10478L7,189@10527L7,190@10595L7,191@10660L7,199@10969L42,196@10876L135,202@11052L254,212@11421L280,250@12533L26,253@12619L51,259@12923L7,260@12974L7,261@13031L7,459@20094L86,463@20186L517,508@21787L3261:CoreTextField.kt#423gt5");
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
            if (i6 == 0) {
                i5 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i5 |= startRestartGroup.changed(textStyle) ? 2048 : 1024;
                i7 = i4 & 16;
                if (i7 != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & 57344) == 0) {
                    i5 |= startRestartGroup.changed(visualTransformation) ? 16384 : 8192;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & Opcodes.ASM7) == 0) {
                    i5 |= startRestartGroup.changed(function1) ? 131072 : 65536;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i5 |= startRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
                }
                if ((i2 & 29360128) == 0) {
                    if ((i4 & 128) == 0 && startRestartGroup.changed(brush)) {
                        i21 = 8388608;
                        i5 |= i21;
                    }
                    i21 = 4194304;
                    i5 |= i21;
                }
                i10 = i4 & 256;
                if (i10 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(z) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i11 = i4 & 512;
                if (i11 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(i) ? 536870912 : 268435456;
                }
                if ((i3 & 14) == 0) {
                    if ((i4 & 1024) == 0 && startRestartGroup.changed(imeOptions)) {
                        i20 = 4;
                        i12 = i3 | i20;
                    }
                    i20 = 2;
                    i12 = i3 | i20;
                } else {
                    i12 = i3;
                }
                i13 = i4 & 2048;
                if (i13 != 0) {
                    i12 |= 48;
                } else if ((i3 & 112) == 0) {
                    i12 |= startRestartGroup.changed(keyboardActions) ? 32 : 16;
                }
                int i23 = i12;
                i14 = i4 & 4096;
                if (i14 != 0) {
                    i23 |= 384;
                } else if ((i3 & 896) == 0) {
                    i23 |= startRestartGroup.changed(z2) ? 256 : 128;
                    i15 = i4 & 8192;
                    if (i15 == 0) {
                        i23 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                    } else if ((i3 & 7168) == 0) {
                        i23 |= startRestartGroup.changed(z3) ? 2048 : 1024;
                        i16 = i4 & 16384;
                        if (i16 != 0) {
                            i23 |= CpioConstants.C_ISBLK;
                            function32 = function3;
                        } else {
                            function32 = function3;
                            if ((i3 & 57344) == 0) {
                                i23 |= startRestartGroup.changed(function32) ? 16384 : 8192;
                            }
                        }
                        if (((i5 & 1533916891) ^ 306783378) == 0 || ((46811 & i23) ^ 9362) != 0 || !startRestartGroup.getSkipping()) {
                            startRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                Modifier.Companion companion2 = i22 != 0 ? Modifier.INSTANCE : modifier;
                                TextStyle textStyle4 = i6 != 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                                VisualTransformation none = i7 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                CoreTextFieldKt$CoreTextField$1 coreTextFieldKt$CoreTextField$1 = i8 != 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$1
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(TextLayoutResult it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                        invoke2(textLayoutResult);
                                        return Unit.INSTANCE;
                                    }
                                } : function1;
                                MutableInteractionSource mutableInteractionSource5 = i9 != 0 ? null : mutableInteractionSource;
                                if ((i4 & 128) != 0) {
                                    modifier2 = companion2;
                                    solidColor = new SolidColor(Color.INSTANCE.m1505getUnspecified0d7_KjU(), null);
                                } else {
                                    modifier2 = companion2;
                                    solidColor = brush;
                                }
                                boolean z11 = i10 != 0 ? true : z;
                                int i24 = i11 != 0 ? Integer.MAX_VALUE : i;
                                if ((i4 & 1024) != 0) {
                                    imeOptions2 = ImeOptions.INSTANCE.getDefault();
                                    i23 &= -15;
                                } else {
                                    imeOptions2 = imeOptions;
                                }
                                KeyboardActions keyboardActions4 = i13 != 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                boolean z12 = i14 != 0 ? true : z2;
                                boolean z13 = i15 != 0 ? false : z3;
                                if (i16 != 0) {
                                    modifier3 = modifier2;
                                    brush2 = solidColor;
                                    z4 = z11;
                                    keyboardActions2 = keyboardActions4;
                                    i17 = i23;
                                    z5 = z13;
                                    visualTransformation2 = none;
                                    i18 = i24;
                                    z6 = z12;
                                    function33 = ComposableSingletons$CoreTextFieldKt.INSTANCE.m581getLambda1$foundation_release();
                                    imeOptions3 = imeOptions2;
                                    mutableInteractionSource2 = mutableInteractionSource5;
                                    function12 = coreTextFieldKt$CoreTextField$1;
                                } else {
                                    modifier3 = modifier2;
                                    brush2 = solidColor;
                                    z4 = z11;
                                    keyboardActions2 = keyboardActions4;
                                    i17 = i23;
                                    z5 = z13;
                                    visualTransformation2 = none;
                                    imeOptions3 = imeOptions2;
                                    mutableInteractionSource2 = mutableInteractionSource5;
                                    i18 = i24;
                                    z6 = z12;
                                    function12 = coreTextFieldKt$CoreTextField$1;
                                    function33 = function3;
                                }
                                textStyle2 = textStyle4;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                if ((i4 & 1024) != 0) {
                                    i23 &= -15;
                                }
                                modifier3 = modifier;
                                textStyle2 = textStyle;
                                visualTransformation2 = visualTransformation;
                                function12 = function1;
                                mutableInteractionSource2 = mutableInteractionSource;
                                brush2 = brush;
                                z4 = z;
                                i18 = i;
                                imeOptions3 = imeOptions;
                                keyboardActions2 = keyboardActions;
                                z6 = z2;
                                z5 = z3;
                                function33 = function3;
                                i17 = i23;
                            }
                            startRestartGroup.endDefaults();
                            final RecomposeScope currentRecomposeScope = ComposablesKt.getCurrentRecomposeScope(startRestartGroup, 0);
                            final FocusRequester focusRequester = new FocusRequester();
                            startRestartGroup.startReplaceableGroup(-55013850);
                            ComposerKt.sourceInformation(startRestartGroup, "187@10439L7");
                            if (z6 || z5) {
                                textInputService = null;
                            } else {
                                ProvidableCompositionLocal<TextInputService> localTextInputService = CompositionLocalsKt.getLocalTextInputService();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                                Object consume = startRestartGroup.consume(localTextInputService);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                textInputService = (TextInputService) consume;
                            }
                            startRestartGroup.endReplaceableGroup();
                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume2 = startRestartGroup.consume(localDensity);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Density density = (Density) consume2;
                            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function35 = function33;
                            ProvidableCompositionLocal<Font.ResourceLoader> localFontLoader = CompositionLocalsKt.getLocalFontLoader();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume3 = startRestartGroup.consume(localFontLoader);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Font.ResourceLoader resourceLoader = (Font.ResourceLoader) consume3;
                            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume4 = startRestartGroup.consume(localTextSelectionColors);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            long backgroundColor = ((TextSelectionColors) consume4).getBackgroundColor();
                            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume5 = startRestartGroup.consume(localFocusManager);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            FocusManager focusManager = (FocusManager) consume5;
                            final int i25 = i18;
                            Modifier modifier6 = modifier3;
                            final Orientation orientation = (i18 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
                            Object[] objArr = {orientation};
                            Saver<TextFieldScrollerPosition, Object> saver = TextFieldScrollerPosition.INSTANCE.getSaver();
                            final boolean z14 = z6;
                            startRestartGroup.startReplaceableGroup(-3686930);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            changed = startRestartGroup.changed(orientation);
                            MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = (Function0) new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final TextFieldScrollerPosition invoke() {
                                        return new TextFieldScrollerPosition(Orientation.this, 0.0f, 2, null);
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            startRestartGroup.endReplaceableGroup();
                            final TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) RememberSaveableKt.m1130rememberSaveable(objArr, (Saver) saver, (String) null, (Function0) rememberedValue, startRestartGroup, 72, 4);
                            startRestartGroup.startReplaceableGroup(-3686552);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                            changed2 = startRestartGroup.changed(value) | startRestartGroup.changed(visualTransformation2);
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (!changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                TransformedText filter = visualTransformation2.filter(value.getAnnotatedString());
                                TextRange composition = value.getComposition();
                                imeOptions4 = imeOptions3;
                                rememberedValue2 = (composition == null || (m639applyCompositionDecoration72CqOWE = TextFieldDelegate.INSTANCE.m639applyCompositionDecoration72CqOWE(composition.getPackedValue(), filter)) == null) ? filter : m639applyCompositionDecoration72CqOWE;
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            } else {
                                imeOptions4 = imeOptions3;
                            }
                            startRestartGroup.endReplaceableGroup();
                            final TransformedText transformedText = (TransformedText) rememberedValue2;
                            AnnotatedString text = transformedText.getText();
                            final OffsetMapping offsetMapping = transformedText.getOffsetMapping();
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new TextFieldState(new TextDelegate(text, textStyle2, 0, z4, 0, density, resourceLoader, null, 148, null));
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            startRestartGroup.endReplaceableGroup();
                            final TextFieldState textFieldState = (TextFieldState) rememberedValue3;
                            textFieldState.m663updateaKPrnQ(text, textStyle2, z4, density, resourceLoader, onValueChange, keyboardActions2, focusManager, backgroundColor);
                            final Function1<TextFieldValue, Unit> function15 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                    if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                                        TextFieldState.this.setHandleState(HandleState.None);
                                    }
                                    TextFieldState.this.getOnValueChange().invoke(it);
                                    currentRecomposeScope.invalidate();
                                }
                            };
                            final Function1<ImeAction, Unit> function16 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                                    m582invokeKlQnJC8(imeAction.getValue());
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke-KlQnJC8, reason: not valid java name */
                                public final void m582invokeKlQnJC8(int i26) {
                                    TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
                                }
                            };
                            textFieldState.getProcessor().reset(value, textFieldState.getInputSession());
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue4 = startRestartGroup.rememberedValue();
                            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new UndoManager(0, 1, null);
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            }
                            startRestartGroup.endReplaceableGroup();
                            UndoManager undoManager2 = (UndoManager) rememberedValue4;
                            UndoManager.snapshotIfNeeded$default(undoManager2, value, 0L, 2, null);
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue5 = startRestartGroup.rememberedValue();
                            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue5 = new TextFieldSelectionManager(undoManager2);
                                startRestartGroup.updateRememberedValue(rememberedValue5);
                            }
                            startRestartGroup.endReplaceableGroup();
                            final TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) rememberedValue5;
                            textFieldSelectionManager.setOffsetMapping$foundation_release(offsetMapping);
                            textFieldSelectionManager.setVisualTransformation$foundation_release(visualTransformation2);
                            textFieldSelectionManager.setOnValueChange$foundation_release(function15);
                            textFieldSelectionManager.setState$foundation_release(textFieldState);
                            textFieldSelectionManager.setValue$foundation_release(value);
                            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume6 = startRestartGroup.consume(localClipboardManager);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            textFieldSelectionManager.setClipboardManager$foundation_release((ClipboardManager) consume6);
                            ProvidableCompositionLocal<TextToolbar> localTextToolbar = CompositionLocalsKt.getLocalTextToolbar();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume7 = startRestartGroup.consume(localTextToolbar);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            textFieldSelectionManager.setTextToolbar((TextToolbar) consume7);
                            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume8 = startRestartGroup.consume(localHapticFeedback);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            textFieldSelectionManager.setHapticFeedBack((HapticFeedback) consume8);
                            textFieldSelectionManager.setFocusRequester(focusRequester);
                            textFieldSelectionManager.setEditable(!z5);
                            final TextInputService textInputService2 = textInputService;
                            final ImeOptions imeOptions6 = imeOptions4;
                            Modifier textFieldFocusModifier = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z14, focusRequester, mutableInteractionSource6, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                                        return;
                                    }
                                    TextFieldState.this.setHasFocus(it.isFocused());
                                    TextInputService textInputService3 = textInputService2;
                                    if (textInputService3 != null) {
                                        CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService3, TextFieldState.this, value, imeOptions6, function15, function16, offsetMapping);
                                    }
                                    if (it.isFocused()) {
                                        return;
                                    }
                                    TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
                                }
                            });
                            if (!TouchMode_androidKt.isInTouchMode()) {
                                modifier4 = textFieldFocusModifier;
                                Modifier longPressDragGestureFilter = TextFieldGestureModifiersKt.longPressDragGestureFilter(Modifier.INSTANCE, textFieldSelectionManager.getTouchSelectionObserver(), z14);
                                final boolean z15 = z5;
                                undoManager = undoManager2;
                                pointerHoverIcon$default = TextFieldPressGestureFilterKt.tapPressTextFieldModifier(Modifier.INSTANCE, mutableInteractionSource6, z14, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                                        m583invokek4lQ0M(offset.getPackedValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                                    public final void m583invokek4lQ0M(long j) {
                                        CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester, !z15);
                                        if (TextFieldState.this.getHasFocus()) {
                                            if (TextFieldState.this.getHandleState() != HandleState.Selection) {
                                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                if (layoutResult == null) {
                                                    return;
                                                }
                                                TextFieldState textFieldState2 = TextFieldState.this;
                                                TextFieldDelegate.INSTANCE.m641setCursorOffsetULxng0E$foundation_release(j, layoutResult, textFieldState2.getProcessor(), offsetMapping, function15);
                                                if (textFieldState2.getTextDelegate().getText().length() > 0) {
                                                    textFieldState2.setHandleState(HandleState.Cursor);
                                                    return;
                                                }
                                                return;
                                            }
                                            textFieldSelectionManager.m728deselect_kEHs6E$foundation_release(Offset.m1205boximpl(j));
                                        }
                                    }
                                }).then(longPressDragGestureFilter);
                                mutableInteractionSource3 = mutableInteractionSource6;
                                function13 = function16;
                            } else {
                                undoManager = undoManager2;
                                modifier4 = textFieldFocusModifier;
                                mutableInteractionSource3 = mutableInteractionSource6;
                                function13 = function16;
                                pointerHoverIcon$default = PointerIconKt.pointerHoverIcon$default(TextFieldGestureModifiersKt.mouseDragGestureDetector(Modifier.INSTANCE, textFieldSelectionManager.getMouseSelectionObserver(), z14), TextPointerIcon_androidKt.getTextPointerIcon(), false, 2, null);
                            }
                            final Modifier drawBehind = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
                                public final void invoke2(DrawScope drawBehind2) {
                                    Intrinsics.checkNotNullParameter(drawBehind2, "$this$drawBehind");
                                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                    if (layoutResult == null) {
                                        return;
                                    }
                                    TextFieldValue textFieldValue = value;
                                    OffsetMapping offsetMapping2 = offsetMapping;
                                    TextFieldState textFieldState2 = TextFieldState.this;
                                    TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind2.getDrawContext().getCanvas(), textFieldValue, offsetMapping2, layoutResult.getValue(), textFieldState2.getSelectionPaint());
                                }
                            });
                            final TextInputService textInputService3 = textInputService;
                            final Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                    invoke2(layoutCoordinates);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(LayoutCoordinates it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (TextInputService.this != null) {
                                        textFieldState.setLayoutCoordinates(it);
                                        if (textFieldState.getHandleState() == HandleState.Selection) {
                                            if (textFieldState.getShowFloatingToolbar()) {
                                                textFieldSelectionManager.showSelectionToolbar$foundation_release();
                                            } else {
                                                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                            }
                                            textFieldState.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
                                            textFieldState.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false));
                                        }
                                        TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                                        if (layoutResult != null) {
                                            TextFieldState textFieldState2 = textFieldState;
                                            TextFieldValue textFieldValue = value;
                                            OffsetMapping offsetMapping2 = offsetMapping;
                                            TextInputSession inputSession = textFieldState2.getInputSession();
                                            if (inputSession != null) {
                                                TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState2.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState2.getHasFocus(), offsetMapping2);
                                            }
                                        }
                                    }
                                    TextLayoutResultProxy layoutResult2 = textFieldState.getLayoutResult();
                                    if (layoutResult2 == null) {
                                        return;
                                    }
                                    layoutResult2.setInnerTextFieldCoordinates(it);
                                }
                            });
                            final boolean z16 = visualTransformation2 instanceof PasswordVisualTransformation;
                            final ImeOptions imeOptions7 = imeOptions4;
                            final boolean z17 = z5;
                            Modifier semantics = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver semantics2) {
                                    Intrinsics.checkNotNullParameter(semantics2, "$this$semantics");
                                    SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics2, ImeOptions.this.getImeAction());
                                    SemanticsPropertiesKt.setEditableText(semantics2, transformedText.getText());
                                    SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics2, value.getSelection());
                                    if (!z14) {
                                        SemanticsPropertiesKt.disabled(semantics2);
                                    }
                                    if (z16) {
                                        SemanticsPropertiesKt.password(semantics2);
                                    }
                                    final TextFieldState textFieldState2 = textFieldState;
                                    SemanticsPropertiesKt.getTextLayoutResult$default(semantics2, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Boolean invoke(List<TextLayoutResult> it) {
                                            boolean z18;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            if (TextFieldState.this.getLayoutResult() != null) {
                                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                Intrinsics.checkNotNull(layoutResult);
                                                it.add(layoutResult.getValue());
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            return Boolean.valueOf(z18);
                                        }
                                    }, 1, null);
                                    final Function1<TextFieldValue, Unit> function17 = function15;
                                    SemanticsPropertiesKt.setText$default(semantics2, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Boolean invoke(AnnotatedString it) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            function17.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                            return true;
                                        }
                                    }, 1, null);
                                    final OffsetMapping offsetMapping2 = offsetMapping;
                                    final boolean z18 = z14;
                                    final TextFieldValue textFieldValue = value;
                                    final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                    final Function1<TextFieldValue, Unit> function18 = function15;
                                    SemanticsPropertiesKt.setSelection$default(semantics2, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                            return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                                        }

                                        public final Boolean invoke(int i26, int i27, boolean z19) {
                                            if (!z19) {
                                                i26 = OffsetMapping.this.transformedToOriginal(i26);
                                            }
                                            if (!z19) {
                                                i27 = OffsetMapping.this.transformedToOriginal(i27);
                                            }
                                            boolean z20 = false;
                                            if (z18 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                                                if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                                    if (z19 || i26 == i27) {
                                                        textFieldSelectionManager2.exitSelectionMode$foundation_release();
                                                    } else {
                                                        textFieldSelectionManager2.enterSelectionMode$foundation_release();
                                                    }
                                                    function18.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                    z20 = true;
                                                } else {
                                                    textFieldSelectionManager2.exitSelectionMode$foundation_release();
                                                }
                                            }
                                            return Boolean.valueOf(z20);
                                        }
                                    }, 1, null);
                                    final TextFieldState textFieldState3 = textFieldState;
                                    final FocusRequester focusRequester2 = focusRequester;
                                    final boolean z19 = z17;
                                    SemanticsPropertiesKt.onClick$default(semantics2, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester2, !z19);
                                            return true;
                                        }
                                    }, 1, null);
                                    final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager;
                                    SemanticsPropertiesKt.onLongClick$default(semantics2, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                                            return true;
                                        }
                                    }, 1, null);
                                    if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z16) {
                                        final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager;
                                        SemanticsPropertiesKt.copyText$default(semantics2, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                                                return true;
                                            }
                                        }, 1, null);
                                        if (z14 && !z17) {
                                            final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager;
                                            SemanticsPropertiesKt.cutText$default(semantics2, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                                {
                                                    super(0);
                                                }

                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    TextFieldSelectionManager.this.cut$foundation_release();
                                                    return true;
                                                }
                                            }, 1, null);
                                        }
                                    }
                                    if (!z14 || z17) {
                                        return;
                                    }
                                    final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager;
                                    SemanticsPropertiesKt.pasteText$default(semantics2, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            TextFieldSelectionManager.this.paste$foundation_release();
                                            return true;
                                        }
                                    }, 1, null);
                                }
                            });
                            final Modifier cursor = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState, value, offsetMapping, brush2, (z14 || z5) ? false : true);
                            EffectsKt.DisposableEffect(textFieldSelectionManager, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                                    Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                    final TextFieldSelectionManager textFieldSelectionManager2 = TextFieldSelectionManager.this;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                                        }
                                    };
                                }
                            }, startRestartGroup, 8);
                            final TextInputService textInputService4 = textInputService;
                            final ImeOptions imeOptions8 = imeOptions4;
                            final Function1<ImeAction, Unit> function17 = function13;
                            EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                                    Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                    if (TextInputService.this != null && textFieldState.getHasFocus()) {
                                        textFieldState.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState.getProcessor(), imeOptions8, function15, function17));
                                    }
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                        }
                                    };
                                }
                            }, startRestartGroup, i17 & 14);
                            Modifier textFieldKeyInput = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState, textFieldSelectionManager, value, !z5, i25 != 1, offsetMapping, undoManager);
                            MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource3;
                            ImeOptions imeOptions9 = imeOptions4;
                            Modifier onGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier6, textFieldScrollerPosition, mutableInteractionSource7, z14).then(pointerHoverIcon$default).then(semantics).then(modifier4), textFieldState, textFieldSelectionManager).then(textFieldKeyInput), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                    invoke2(layoutCoordinates);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(LayoutCoordinates it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                    if (layoutResult == null) {
                                        return;
                                    }
                                    layoutResult.setDecorationBoxCoordinates(it);
                                }
                            });
                            z7 = !z14 && textFieldState.getHasFocus() && TouchMode_androidKt.isInTouchMode();
                            if (!z7) {
                                companion = TextFieldMagnifier_androidKt.textFieldMagnifier(Modifier.INSTANCE, textFieldSelectionManager);
                            } else {
                                companion = Modifier.INSTANCE;
                            }
                            final Modifier modifier7 = companion;
                            startRestartGroup.startReplaceableGroup(-1990474327);
                            ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                            MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
                            startRestartGroup.startReplaceableGroup(1376089394);
                            ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume9 = startRestartGroup.consume(localDensity2);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Density density2 = (Density) consume9;
                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume10 = startRestartGroup.consume(localLayoutDirection);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            LayoutDirection layoutDirection = (LayoutDirection) consume10;
                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume11 = startRestartGroup.consume(localViewConfiguration);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ViewConfiguration viewConfiguration = (ViewConfiguration) consume11;
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(onGloballyPositioned2);
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (!startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor);
                            } else {
                                startRestartGroup.useNode();
                            }
                            startRestartGroup.disableReusing();
                            Composer m1115constructorimpl = Updater.m1115constructorimpl(startRestartGroup);
                            Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m1122setimpl(m1115constructorimpl, density2, ComposeUiNode.INSTANCE.getSetDensity());
                            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                            startRestartGroup.enableReusing();
                            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
                            startRestartGroup.startReplaceableGroup(2058660585);
                            startRestartGroup.startReplaceableGroup(-1253629305);
                            ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            startRestartGroup.startReplaceableGroup(-1618010203);
                            ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
                            final TextStyle textStyle5 = textStyle2;
                            final VisualTransformation visualTransformation4 = visualTransformation2;
                            composer2 = startRestartGroup;
                            VisualTransformation visualTransformation5 = visualTransformation2;
                            final boolean z18 = z5;
                            final Function1<? super TextLayoutResult, Unit> function18 = function12;
                            function35.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

                                public final void invoke(Composer composer3, int i26) {
                                    ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                                    if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                        Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i25, textStyle5);
                                        TextFieldScrollerPosition textFieldScrollerPosition2 = textFieldScrollerPosition;
                                        TextFieldValue textFieldValue = value;
                                        VisualTransformation visualTransformation6 = visualTransformation4;
                                        final TextFieldState textFieldState2 = textFieldState;
                                        Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition2, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            public final TextLayoutResultProxy invoke() {
                                                return TextFieldState.this.getLayoutResult();
                                            }
                                        }).then(cursor).then(drawBehind), textStyle5).then(onGloballyPositioned).then(modifier7);
                                        final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                        final TextFieldState textFieldState3 = textFieldState;
                                        final boolean z19 = z7;
                                        final boolean z20 = z18;
                                        final Function1<TextLayoutResult, Unit> function19 = function18;
                                        SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                                            public final void invoke(Composer composer4, int i27) {
                                                ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                                                if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                    final TextFieldState textFieldState4 = textFieldState3;
                                                    final Function1<TextLayoutResult, Unit> function110 = function19;
                                                    MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                            return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                        }

                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                            return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                        }

                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                            return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                                        }

                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                        /* renamed from: measure-3p2s80s */
                                                        public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                                            Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                                            Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                            TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                                            TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                                            LayoutDirection layoutDirection2 = receiver.getLayoutDirection();
                                                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                            Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection2, layoutResult == null ? null : layoutResult.getValue());
                                                            int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                                            int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                                            TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                                            TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                                            if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                                                TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                                                function110.invoke(component3);
                                                            }
                                                            return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(Placeable.PlacementScope layout) {
                                                                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                                    invoke2(placementScope);
                                                                    return Unit.INSTANCE;
                                                                }
                                                            });
                                                        }

                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                                            Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                                            Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                            TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                            return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                                        }
                                                    };
                                                    composer4.startReplaceableGroup(1376089394);
                                                    ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                                    ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume12 = composer4.consume(localDensity3);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    Density density3 = (Density) consume12;
                                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume13 = composer4.consume(localLayoutDirection2);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    LayoutDirection layoutDirection2 = (LayoutDirection) consume13;
                                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration2 = CompositionLocalsKt.getLocalViewConfiguration();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume14 = composer4.consume(localViewConfiguration2);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    ViewConfiguration viewConfiguration2 = (ViewConfiguration) consume14;
                                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf2 = LayoutKt.materializerOf(companion3);
                                                    if (!(composer4.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor2);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    composer4.disableReusing();
                                                    Composer m1115constructorimpl2 = Updater.m1115constructorimpl(composer4);
                                                    Updater.m1122setimpl(m1115constructorimpl2, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m1122setimpl(m1115constructorimpl2, density3, ComposeUiNode.INSTANCE.getSetDensity());
                                                    Updater.m1122setimpl(m1115constructorimpl2, layoutDirection2, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                    Updater.m1122setimpl(m1115constructorimpl2, viewConfiguration2, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                    composer4.enableReusing();
                                                    boolean z21 = false;
                                                    materializerOf2.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    composer4.startReplaceableGroup(1017239479);
                                                    ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                                    if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                                        LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                                        Intrinsics.checkNotNull(layoutCoordinates);
                                                        if (layoutCoordinates.isAttached() && z19) {
                                                            z21 = true;
                                                        }
                                                    }
                                                    CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                                    if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                                        CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer4.skipToGroupEnd();
                                            }
                                        }), composer3, 48, 0);
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            modifier5 = modifier6;
                            textStyle3 = textStyle2;
                            function14 = function12;
                            mutableInteractionSource4 = mutableInteractionSource7;
                            z8 = z4;
                            keyboardActions3 = keyboardActions2;
                            z9 = z5;
                            visualTransformation3 = visualTransformation5;
                            i19 = i25;
                            z10 = z14;
                            imeOptions5 = imeOptions9;
                            function34 = function35;
                            brush3 = brush2;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            modifier5 = modifier;
                            textStyle3 = textStyle;
                            visualTransformation3 = visualTransformation;
                            function14 = function1;
                            mutableInteractionSource4 = mutableInteractionSource;
                            brush3 = brush;
                            z8 = z;
                            imeOptions5 = imeOptions;
                            z10 = z2;
                            z9 = z3;
                            composer2 = startRestartGroup;
                            function34 = function32;
                            i19 = i;
                            keyboardActions3 = keyboardActions;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            return;
                        }
                        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function36 = function34;
                        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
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

                            public final void invoke(Composer composer3, int i26) {
                                CoreTextFieldKt.CoreTextField(TextFieldValue.this, onValueChange, modifier5, textStyle3, visualTransformation3, function14, mutableInteractionSource4, brush3, z8, i19, imeOptions5, keyboardActions3, z10, z9, function36, composer3, i2 | 1, i3, i4);
                            }
                        });
                        return;
                    }
                    i16 = i4 & 16384;
                    if (i16 != 0) {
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
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if ((i4 & 128) != 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if ((i4 & 1024) != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i15 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    textStyle2 = textStyle4;
                    startRestartGroup.endDefaults();
                    final RecomposeScope currentRecomposeScope2 = ComposablesKt.getCurrentRecomposeScope(startRestartGroup, 0);
                    final FocusRequester focusRequester2 = new FocusRequester();
                    startRestartGroup.startReplaceableGroup(-55013850);
                    ComposerKt.sourceInformation(startRestartGroup, "187@10439L7");
                    if (z6) {
                    }
                    textInputService = null;
                    startRestartGroup.endReplaceableGroup();
                    ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume22 = startRestartGroup.consume(localDensity3);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Density density3 = (Density) consume22;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function352 = function33;
                    ProvidableCompositionLocal<Font.ResourceLoader> localFontLoader2 = CompositionLocalsKt.getLocalFontLoader();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume32 = startRestartGroup.consume(localFontLoader2);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Font.ResourceLoader resourceLoader2 = (Font.ResourceLoader) consume32;
                    ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors2 = TextSelectionColorsKt.getLocalTextSelectionColors();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume42 = startRestartGroup.consume(localTextSelectionColors2);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    long backgroundColor2 = ((TextSelectionColors) consume42).getBackgroundColor();
                    ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume52 = startRestartGroup.consume(localFocusManager2);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    FocusManager focusManager2 = (FocusManager) consume52;
                    final int i252 = i18;
                    Modifier modifier62 = modifier3;
                    final Orientation orientation2 = (i18 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
                    Object[] objArr2 = {orientation2};
                    Saver<TextFieldScrollerPosition, Object> saver2 = TextFieldScrollerPosition.INSTANCE.getSaver();
                    final boolean z142 = z6;
                    startRestartGroup.startReplaceableGroup(-3686930);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(orientation2);
                    MutableInteractionSource mutableInteractionSource62 = mutableInteractionSource2;
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue = (Function0) new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final TextFieldScrollerPosition invoke() {
                            return new TextFieldScrollerPosition(Orientation.this, 0.0f, 2, null);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                    startRestartGroup.endReplaceableGroup();
                    final TextFieldScrollerPosition textFieldScrollerPosition2 = (TextFieldScrollerPosition) RememberSaveableKt.m1130rememberSaveable(objArr2, (Saver) saver2, (String) null, (Function0) rememberedValue, startRestartGroup, 72, 4);
                    startRestartGroup.startReplaceableGroup(-3686552);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                    changed2 = startRestartGroup.changed(value) | startRestartGroup.changed(visualTransformation2);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changed2) {
                    }
                    TransformedText filter2 = visualTransformation2.filter(value.getAnnotatedString());
                    TextRange composition2 = value.getComposition();
                    imeOptions4 = imeOptions3;
                    if (composition2 == null) {
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                        startRestartGroup.endReplaceableGroup();
                        final TransformedText transformedText2 = (TransformedText) rememberedValue2;
                        AnnotatedString text2 = transformedText2.getText();
                        final OffsetMapping offsetMapping2 = transformedText2.getOffsetMapping();
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        final TextFieldState textFieldState2 = (TextFieldState) rememberedValue3;
                        textFieldState2.m663updateaKPrnQ(text2, textStyle2, z4, density3, resourceLoader2, onValueChange, keyboardActions2, focusManager2, backgroundColor2);
                        final Function1<? super TextFieldValue, Unit> function152 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                                    TextFieldState.this.setHandleState(HandleState.None);
                                }
                                TextFieldState.this.getOnValueChange().invoke(it);
                                currentRecomposeScope2.invalidate();
                            }
                        };
                        final Function1<? super ImeAction, Unit> function162 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                                m582invokeKlQnJC8(imeAction.getValue());
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke-KlQnJC8, reason: not valid java name */
                            public final void m582invokeKlQnJC8(int i26) {
                                TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
                            }
                        };
                        textFieldState2.getProcessor().reset(value, textFieldState2.getInputSession());
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        UndoManager undoManager22 = (UndoManager) rememberedValue4;
                        UndoManager.snapshotIfNeeded$default(undoManager22, value, 0L, 2, null);
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        final TextFieldSelectionManager textFieldSelectionManager2 = (TextFieldSelectionManager) rememberedValue5;
                        textFieldSelectionManager2.setOffsetMapping$foundation_release(offsetMapping2);
                        textFieldSelectionManager2.setVisualTransformation$foundation_release(visualTransformation2);
                        textFieldSelectionManager2.setOnValueChange$foundation_release(function152);
                        textFieldSelectionManager2.setState$foundation_release(textFieldState2);
                        textFieldSelectionManager2.setValue$foundation_release(value);
                        ProvidableCompositionLocal<ClipboardManager> localClipboardManager2 = CompositionLocalsKt.getLocalClipboardManager();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume62 = startRestartGroup.consume(localClipboardManager2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        textFieldSelectionManager2.setClipboardManager$foundation_release((ClipboardManager) consume62);
                        ProvidableCompositionLocal<TextToolbar> localTextToolbar2 = CompositionLocalsKt.getLocalTextToolbar();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume72 = startRestartGroup.consume(localTextToolbar2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        textFieldSelectionManager2.setTextToolbar((TextToolbar) consume72);
                        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback2 = CompositionLocalsKt.getLocalHapticFeedback();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume82 = startRestartGroup.consume(localHapticFeedback2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        textFieldSelectionManager2.setHapticFeedBack((HapticFeedback) consume82);
                        textFieldSelectionManager2.setFocusRequester(focusRequester2);
                        textFieldSelectionManager2.setEditable(!z5);
                        final TextInputService textInputService22 = textInputService;
                        final ImeOptions imeOptions62 = imeOptions4;
                        Modifier textFieldFocusModifier2 = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z142, focusRequester2, mutableInteractionSource62, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                                    return;
                                }
                                TextFieldState.this.setHasFocus(it.isFocused());
                                TextInputService textInputService32 = textInputService22;
                                if (textInputService32 != null) {
                                    CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService32, TextFieldState.this, value, imeOptions62, function152, function162, offsetMapping2);
                                }
                                if (it.isFocused()) {
                                    return;
                                }
                                TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager2, null, 1, null);
                            }
                        });
                        if (!TouchMode_androidKt.isInTouchMode()) {
                        }
                        final Modifier drawBehind2 = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
                            public final void invoke2(DrawScope drawBehind22) {
                                Intrinsics.checkNotNullParameter(drawBehind22, "$this$drawBehind");
                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                if (layoutResult == null) {
                                    return;
                                }
                                TextFieldValue textFieldValue = value;
                                OffsetMapping offsetMapping22 = offsetMapping2;
                                TextFieldState textFieldState22 = TextFieldState.this;
                                TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind22.getDrawContext().getCanvas(), textFieldValue, offsetMapping22, layoutResult.getValue(), textFieldState22.getSelectionPaint());
                            }
                        });
                        final TextInputService textInputService32 = textInputService;
                        final Modifier onGloballyPositioned3 = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(LayoutCoordinates it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (TextInputService.this != null) {
                                    textFieldState2.setLayoutCoordinates(it);
                                    if (textFieldState2.getHandleState() == HandleState.Selection) {
                                        if (textFieldState2.getShowFloatingToolbar()) {
                                            textFieldSelectionManager2.showSelectionToolbar$foundation_release();
                                        } else {
                                            textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                        }
                                        textFieldState2.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2, true));
                                        textFieldState2.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2, false));
                                    }
                                    TextLayoutResultProxy layoutResult = textFieldState2.getLayoutResult();
                                    if (layoutResult != null) {
                                        TextFieldState textFieldState22 = textFieldState2;
                                        TextFieldValue textFieldValue = value;
                                        OffsetMapping offsetMapping22 = offsetMapping2;
                                        TextInputSession inputSession = textFieldState22.getInputSession();
                                        if (inputSession != null) {
                                            TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState22.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState22.getHasFocus(), offsetMapping22);
                                        }
                                    }
                                }
                                TextLayoutResultProxy layoutResult2 = textFieldState2.getLayoutResult();
                                if (layoutResult2 == null) {
                                    return;
                                }
                                layoutResult2.setInnerTextFieldCoordinates(it);
                            }
                        });
                        final boolean z162 = visualTransformation2 instanceof PasswordVisualTransformation;
                        final ImeOptions imeOptions72 = imeOptions4;
                        final boolean z172 = z5;
                        Modifier semantics2 = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semantics22) {
                                Intrinsics.checkNotNullParameter(semantics22, "$this$semantics");
                                SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics22, ImeOptions.this.getImeAction());
                                SemanticsPropertiesKt.setEditableText(semantics22, transformedText2.getText());
                                SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics22, value.getSelection());
                                if (!z142) {
                                    SemanticsPropertiesKt.disabled(semantics22);
                                }
                                if (z162) {
                                    SemanticsPropertiesKt.password(semantics22);
                                }
                                final TextFieldState textFieldState22 = textFieldState2;
                                SemanticsPropertiesKt.getTextLayoutResult$default(semantics22, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Boolean invoke(List<TextLayoutResult> it) {
                                        boolean z182;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        if (TextFieldState.this.getLayoutResult() != null) {
                                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                            Intrinsics.checkNotNull(layoutResult);
                                            it.add(layoutResult.getValue());
                                            z182 = true;
                                        } else {
                                            z182 = false;
                                        }
                                        return Boolean.valueOf(z182);
                                    }
                                }, 1, null);
                                final Function1<? super TextFieldValue, Unit> function172 = function152;
                                SemanticsPropertiesKt.setText$default(semantics22, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Boolean invoke(AnnotatedString it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        function172.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                        return true;
                                    }
                                }, 1, null);
                                final OffsetMapping offsetMapping22 = offsetMapping2;
                                final boolean z182 = z142;
                                final TextFieldValue textFieldValue = value;
                                final TextFieldSelectionManager textFieldSelectionManager22 = textFieldSelectionManager2;
                                final Function1<? super TextFieldValue, Unit> function182 = function152;
                                SemanticsPropertiesKt.setSelection$default(semantics22, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                        return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                                    }

                                    public final Boolean invoke(int i26, int i27, boolean z19) {
                                        if (!z19) {
                                            i26 = OffsetMapping.this.transformedToOriginal(i26);
                                        }
                                        if (!z19) {
                                            i27 = OffsetMapping.this.transformedToOriginal(i27);
                                        }
                                        boolean z20 = false;
                                        if (z182 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                                            if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                                if (z19 || i26 == i27) {
                                                    textFieldSelectionManager22.exitSelectionMode$foundation_release();
                                                } else {
                                                    textFieldSelectionManager22.enterSelectionMode$foundation_release();
                                                }
                                                function182.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                                z20 = true;
                                            } else {
                                                textFieldSelectionManager22.exitSelectionMode$foundation_release();
                                            }
                                        }
                                        return Boolean.valueOf(z20);
                                    }
                                }, 1, null);
                                final TextFieldState textFieldState3 = textFieldState2;
                                final FocusRequester focusRequester22 = focusRequester2;
                                final boolean z19 = z172;
                                SemanticsPropertiesKt.onClick$default(semantics22, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester22, !z19);
                                        return true;
                                    }
                                }, 1, null);
                                final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager2;
                                SemanticsPropertiesKt.onLongClick$default(semantics22, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                                        return true;
                                    }
                                }, 1, null);
                                if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z162) {
                                    final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager2;
                                    SemanticsPropertiesKt.copyText$default(semantics22, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                                            return true;
                                        }
                                    }, 1, null);
                                    if (z142 && !z172) {
                                        final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager2;
                                        SemanticsPropertiesKt.cutText$default(semantics22, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                TextFieldSelectionManager.this.cut$foundation_release();
                                                return true;
                                            }
                                        }, 1, null);
                                    }
                                }
                                if (!z142 || z172) {
                                    return;
                                }
                                final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager2;
                                SemanticsPropertiesKt.pasteText$default(semantics22, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        TextFieldSelectionManager.this.paste$foundation_release();
                                        return true;
                                    }
                                }, 1, null);
                            }
                        });
                        final Modifier cursor2 = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState2, value, offsetMapping2, brush2, (z142 || z5) ? false : true);
                        EffectsKt.DisposableEffect(textFieldSelectionManager2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                final TextFieldSelectionManager textFieldSelectionManager22 = TextFieldSelectionManager.this;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                                    }
                                };
                            }
                        }, startRestartGroup, 8);
                        final TextInputService textInputService42 = textInputService;
                        final ImeOptions imeOptions82 = imeOptions4;
                        final Function1<? super ImeAction, Unit> function172 = function13;
                        EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                if (TextInputService.this != null && textFieldState2.getHasFocus()) {
                                    textFieldState2.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState2.getProcessor(), imeOptions82, function152, function172));
                                }
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                    }
                                };
                            }
                        }, startRestartGroup, i17 & 14);
                        Modifier textFieldKeyInput2 = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState2, textFieldSelectionManager2, value, !z5, i252 != 1, offsetMapping2, undoManager);
                        MutableInteractionSource mutableInteractionSource72 = mutableInteractionSource3;
                        ImeOptions imeOptions92 = imeOptions4;
                        Modifier onGloballyPositioned22 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier62, textFieldScrollerPosition2, mutableInteractionSource72, z142).then(pointerHoverIcon$default).then(semantics2).then(modifier4), textFieldState2, textFieldSelectionManager2).then(textFieldKeyInput2), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(LayoutCoordinates it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                if (layoutResult == null) {
                                    return;
                                }
                                layoutResult.setDecorationBoxCoordinates(it);
                            }
                        });
                        if (z142) {
                        }
                        if (!z7) {
                        }
                        final Modifier modifier72 = companion;
                        startRestartGroup.startReplaceableGroup(-1990474327);
                        ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                        MeasurePolicy rememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
                        startRestartGroup.startReplaceableGroup(1376089394);
                        ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                        ProvidableCompositionLocal<Density> localDensity22 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume92 = startRestartGroup.consume(localDensity22);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        Density density22 = (Density) consume92;
                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume102 = startRestartGroup.consume(localLayoutDirection2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        LayoutDirection layoutDirection2 = (LayoutDirection) consume102;
                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration2 = CompositionLocalsKt.getLocalViewConfiguration();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                        Object consume112 = startRestartGroup.consume(localViewConfiguration2);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ViewConfiguration viewConfiguration2 = (ViewConfiguration) consume112;
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf2 = LayoutKt.materializerOf(onGloballyPositioned22);
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                        }
                        startRestartGroup.disableReusing();
                        Composer m1115constructorimpl2 = Updater.m1115constructorimpl(startRestartGroup);
                        Updater.m1122setimpl(m1115constructorimpl2, rememberBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m1122setimpl(m1115constructorimpl2, density22, ComposeUiNode.INSTANCE.getSetDensity());
                        Updater.m1122setimpl(m1115constructorimpl2, layoutDirection2, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                        Updater.m1122setimpl(m1115constructorimpl2, viewConfiguration2, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                        startRestartGroup.enableReusing();
                        materializerOf2.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
                        startRestartGroup.startReplaceableGroup(2058660585);
                        startRestartGroup.startReplaceableGroup(-1253629305);
                        ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        startRestartGroup.startReplaceableGroup(-1618010203);
                        ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
                        final TextStyle textStyle52 = textStyle2;
                        final VisualTransformation visualTransformation42 = visualTransformation2;
                        composer2 = startRestartGroup;
                        VisualTransformation visualTransformation52 = visualTransformation2;
                        final boolean z182 = z5;
                        final Function1<? super TextLayoutResult, Unit> function182 = function12;
                        function352.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

                            public final void invoke(Composer composer3, int i26) {
                                ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                                if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                    Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i252, textStyle52);
                                    TextFieldScrollerPosition textFieldScrollerPosition22 = textFieldScrollerPosition2;
                                    TextFieldValue textFieldValue = value;
                                    VisualTransformation visualTransformation6 = visualTransformation42;
                                    final TextFieldState textFieldState22 = textFieldState2;
                                    Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition22, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final TextLayoutResultProxy invoke() {
                                            return TextFieldState.this.getLayoutResult();
                                        }
                                    }).then(cursor2).then(drawBehind2), textStyle52).then(onGloballyPositioned3).then(modifier72);
                                    final TextFieldSelectionManager textFieldSelectionManager22 = textFieldSelectionManager2;
                                    final TextFieldState textFieldState3 = textFieldState2;
                                    final boolean z19 = z7;
                                    final boolean z20 = z182;
                                    final Function1<? super TextLayoutResult, Unit> function19 = function182;
                                    SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                                        public final void invoke(Composer composer4, int i27) {
                                            ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                                            if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                final TextFieldState textFieldState4 = textFieldState3;
                                                final Function1<? super TextLayoutResult, Unit> function110 = function19;
                                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                        return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                    }

                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                        return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                    }

                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                        return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                                    }

                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    /* renamed from: measure-3p2s80s */
                                                    public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                                        Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                                        Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                        TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                                        TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                                        LayoutDirection layoutDirection22 = receiver.getLayoutDirection();
                                                        TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                        Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection22, layoutResult == null ? null : layoutResult.getValue());
                                                        int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                                        int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                                        TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                                        TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                                        if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                                            TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                                            function110.invoke(component3);
                                                        }
                                                        return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                            public final void invoke2(Placeable.PlacementScope layout) {
                                                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                                invoke2(placementScope);
                                                                return Unit.INSTANCE;
                                                            }
                                                        });
                                                    }

                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                                        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                                        Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                        TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                        return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                                    }
                                                };
                                                composer4.startReplaceableGroup(1376089394);
                                                ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                                ProvidableCompositionLocal<Density> localDensity32 = CompositionLocalsKt.getLocalDensity();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume12 = composer4.consume(localDensity32);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                Density density32 = (Density) consume12;
                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection22 = CompositionLocalsKt.getLocalLayoutDirection();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume13 = composer4.consume(localLayoutDirection22);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                LayoutDirection layoutDirection22 = (LayoutDirection) consume13;
                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration22 = CompositionLocalsKt.getLocalViewConfiguration();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume14 = composer4.consume(localViewConfiguration22);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ViewConfiguration viewConfiguration22 = (ViewConfiguration) consume14;
                                                Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf22 = LayoutKt.materializerOf(companion3);
                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor22);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                composer4.disableReusing();
                                                Composer m1115constructorimpl22 = Updater.m1115constructorimpl(composer4);
                                                Updater.m1122setimpl(m1115constructorimpl22, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m1122setimpl(m1115constructorimpl22, density32, ComposeUiNode.INSTANCE.getSetDensity());
                                                Updater.m1122setimpl(m1115constructorimpl22, layoutDirection22, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                Updater.m1122setimpl(m1115constructorimpl22, viewConfiguration22, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                composer4.enableReusing();
                                                boolean z21 = false;
                                                materializerOf22.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                composer4.startReplaceableGroup(2058660585);
                                                composer4.startReplaceableGroup(1017239479);
                                                ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                composer4.endNode();
                                                composer4.endReplaceableGroup();
                                                TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                                if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                                    LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                    if (layoutCoordinates.isAttached() && z19) {
                                                        z21 = true;
                                                    }
                                                }
                                                CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                                if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                                    CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                                    return;
                                                }
                                                return;
                                            }
                                            composer4.skipToGroupEnd();
                                        }
                                    }), composer3, 48, 0);
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        modifier5 = modifier62;
                        textStyle3 = textStyle2;
                        function14 = function12;
                        mutableInteractionSource4 = mutableInteractionSource72;
                        z8 = z4;
                        keyboardActions3 = keyboardActions2;
                        z9 = z5;
                        visualTransformation3 = visualTransformation52;
                        i19 = i252;
                        z10 = z142;
                        imeOptions5 = imeOptions92;
                        function34 = function352;
                        brush3 = brush2;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                    startRestartGroup.endReplaceableGroup();
                    final TransformedText transformedText22 = (TransformedText) rememberedValue2;
                    AnnotatedString text22 = transformedText22.getText();
                    final OffsetMapping offsetMapping22 = transformedText22.getOffsetMapping();
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    final TextFieldState textFieldState22 = (TextFieldState) rememberedValue3;
                    textFieldState22.m663updateaKPrnQ(text22, textStyle2, z4, density3, resourceLoader2, onValueChange, keyboardActions2, focusManager2, backgroundColor2);
                    final Function1<? super TextFieldValue, Unit> function1522 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                                TextFieldState.this.setHandleState(HandleState.None);
                            }
                            TextFieldState.this.getOnValueChange().invoke(it);
                            currentRecomposeScope2.invalidate();
                        }
                    };
                    final Function1<? super ImeAction, Unit> function1622 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                            m582invokeKlQnJC8(imeAction.getValue());
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke-KlQnJC8, reason: not valid java name */
                        public final void m582invokeKlQnJC8(int i26) {
                            TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
                        }
                    };
                    textFieldState22.getProcessor().reset(value, textFieldState22.getInputSession());
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    UndoManager undoManager222 = (UndoManager) rememberedValue4;
                    UndoManager.snapshotIfNeeded$default(undoManager222, value, 0L, 2, null);
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    final TextFieldSelectionManager textFieldSelectionManager22 = (TextFieldSelectionManager) rememberedValue5;
                    textFieldSelectionManager22.setOffsetMapping$foundation_release(offsetMapping22);
                    textFieldSelectionManager22.setVisualTransformation$foundation_release(visualTransformation2);
                    textFieldSelectionManager22.setOnValueChange$foundation_release(function1522);
                    textFieldSelectionManager22.setState$foundation_release(textFieldState22);
                    textFieldSelectionManager22.setValue$foundation_release(value);
                    ProvidableCompositionLocal<ClipboardManager> localClipboardManager22 = CompositionLocalsKt.getLocalClipboardManager();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume622 = startRestartGroup.consume(localClipboardManager22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    textFieldSelectionManager22.setClipboardManager$foundation_release((ClipboardManager) consume622);
                    ProvidableCompositionLocal<TextToolbar> localTextToolbar22 = CompositionLocalsKt.getLocalTextToolbar();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume722 = startRestartGroup.consume(localTextToolbar22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    textFieldSelectionManager22.setTextToolbar((TextToolbar) consume722);
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback22 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume822 = startRestartGroup.consume(localHapticFeedback22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    textFieldSelectionManager22.setHapticFeedBack((HapticFeedback) consume822);
                    textFieldSelectionManager22.setFocusRequester(focusRequester2);
                    textFieldSelectionManager22.setEditable(!z5);
                    final TextInputService textInputService222 = textInputService;
                    final ImeOptions imeOptions622 = imeOptions4;
                    Modifier textFieldFocusModifier22 = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z142, focusRequester2, mutableInteractionSource62, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                            invoke2(focusState);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(FocusState it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                                return;
                            }
                            TextFieldState.this.setHasFocus(it.isFocused());
                            TextInputService textInputService322 = textInputService222;
                            if (textInputService322 != null) {
                                CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService322, TextFieldState.this, value, imeOptions622, function1522, function1622, offsetMapping22);
                            }
                            if (it.isFocused()) {
                                return;
                            }
                            TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager22, null, 1, null);
                        }
                    });
                    if (!TouchMode_androidKt.isInTouchMode()) {
                    }
                    final Modifier drawBehind22 = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
                        public final void invoke2(DrawScope drawBehind222) {
                            Intrinsics.checkNotNullParameter(drawBehind222, "$this$drawBehind");
                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                            if (layoutResult == null) {
                                return;
                            }
                            TextFieldValue textFieldValue = value;
                            OffsetMapping offsetMapping222 = offsetMapping22;
                            TextFieldState textFieldState222 = TextFieldState.this;
                            TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind222.getDrawContext().getCanvas(), textFieldValue, offsetMapping222, layoutResult.getValue(), textFieldState222.getSelectionPaint());
                        }
                    });
                    final TextInputService textInputService322 = textInputService;
                    final Modifier onGloballyPositioned32 = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                            invoke2(layoutCoordinates);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(LayoutCoordinates it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (TextInputService.this != null) {
                                textFieldState22.setLayoutCoordinates(it);
                                if (textFieldState22.getHandleState() == HandleState.Selection) {
                                    if (textFieldState22.getShowFloatingToolbar()) {
                                        textFieldSelectionManager22.showSelectionToolbar$foundation_release();
                                    } else {
                                        textFieldSelectionManager22.hideSelectionToolbar$foundation_release();
                                    }
                                    textFieldState22.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager22, true));
                                    textFieldState22.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager22, false));
                                }
                                TextLayoutResultProxy layoutResult = textFieldState22.getLayoutResult();
                                if (layoutResult != null) {
                                    TextFieldState textFieldState222 = textFieldState22;
                                    TextFieldValue textFieldValue = value;
                                    OffsetMapping offsetMapping222 = offsetMapping22;
                                    TextInputSession inputSession = textFieldState222.getInputSession();
                                    if (inputSession != null) {
                                        TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState222.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState222.getHasFocus(), offsetMapping222);
                                    }
                                }
                            }
                            TextLayoutResultProxy layoutResult2 = textFieldState22.getLayoutResult();
                            if (layoutResult2 == null) {
                                return;
                            }
                            layoutResult2.setInnerTextFieldCoordinates(it);
                        }
                    });
                    final boolean z1622 = visualTransformation2 instanceof PasswordVisualTransformation;
                    final ImeOptions imeOptions722 = imeOptions4;
                    final boolean z1722 = z5;
                    Modifier semantics22 = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semantics222) {
                            Intrinsics.checkNotNullParameter(semantics222, "$this$semantics");
                            SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics222, ImeOptions.this.getImeAction());
                            SemanticsPropertiesKt.setEditableText(semantics222, transformedText22.getText());
                            SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics222, value.getSelection());
                            if (!z142) {
                                SemanticsPropertiesKt.disabled(semantics222);
                            }
                            if (z1622) {
                                SemanticsPropertiesKt.password(semantics222);
                            }
                            final TextFieldState textFieldState222 = textFieldState22;
                            SemanticsPropertiesKt.getTextLayoutResult$default(semantics222, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(List<TextLayoutResult> it) {
                                    boolean z1822;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (TextFieldState.this.getLayoutResult() != null) {
                                        TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                        Intrinsics.checkNotNull(layoutResult);
                                        it.add(layoutResult.getValue());
                                        z1822 = true;
                                    } else {
                                        z1822 = false;
                                    }
                                    return Boolean.valueOf(z1822);
                                }
                            }, 1, null);
                            final Function1<? super TextFieldValue, Unit> function1722 = function1522;
                            SemanticsPropertiesKt.setText$default(semantics222, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(AnnotatedString it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    function1722.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                    return true;
                                }
                            }, 1, null);
                            final OffsetMapping offsetMapping222 = offsetMapping22;
                            final boolean z1822 = z142;
                            final TextFieldValue textFieldValue = value;
                            final TextFieldSelectionManager textFieldSelectionManager222 = textFieldSelectionManager22;
                            final Function1<? super TextFieldValue, Unit> function1822 = function1522;
                            SemanticsPropertiesKt.setSelection$default(semantics222, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                    return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                                }

                                public final Boolean invoke(int i26, int i27, boolean z19) {
                                    if (!z19) {
                                        i26 = OffsetMapping.this.transformedToOriginal(i26);
                                    }
                                    if (!z19) {
                                        i27 = OffsetMapping.this.transformedToOriginal(i27);
                                    }
                                    boolean z20 = false;
                                    if (z1822 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                                        if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                            if (z19 || i26 == i27) {
                                                textFieldSelectionManager222.exitSelectionMode$foundation_release();
                                            } else {
                                                textFieldSelectionManager222.enterSelectionMode$foundation_release();
                                            }
                                            function1822.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                            z20 = true;
                                        } else {
                                            textFieldSelectionManager222.exitSelectionMode$foundation_release();
                                        }
                                    }
                                    return Boolean.valueOf(z20);
                                }
                            }, 1, null);
                            final TextFieldState textFieldState3 = textFieldState22;
                            final FocusRequester focusRequester22 = focusRequester2;
                            final boolean z19 = z1722;
                            SemanticsPropertiesKt.onClick$default(semantics222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester22, !z19);
                                    return true;
                                }
                            }, 1, null);
                            final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager22;
                            SemanticsPropertiesKt.onLongClick$default(semantics222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                                    return true;
                                }
                            }, 1, null);
                            if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z1622) {
                                final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager22;
                                SemanticsPropertiesKt.copyText$default(semantics222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                                        return true;
                                    }
                                }, 1, null);
                                if (z142 && !z1722) {
                                    final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager22;
                                    SemanticsPropertiesKt.cutText$default(semantics222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            TextFieldSelectionManager.this.cut$foundation_release();
                                            return true;
                                        }
                                    }, 1, null);
                                }
                            }
                            if (!z142 || z1722) {
                                return;
                            }
                            final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager22;
                            SemanticsPropertiesKt.pasteText$default(semantics222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    TextFieldSelectionManager.this.paste$foundation_release();
                                    return true;
                                }
                            }, 1, null);
                        }
                    });
                    final Modifier cursor22 = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState22, value, offsetMapping22, brush2, (z142 || z5) ? false : true);
                    EffectsKt.DisposableEffect(textFieldSelectionManager22, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                            final TextFieldSelectionManager textFieldSelectionManager222 = TextFieldSelectionManager.this;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                                }
                            };
                        }
                    }, startRestartGroup, 8);
                    final TextInputService textInputService422 = textInputService;
                    final ImeOptions imeOptions822 = imeOptions4;
                    final Function1<? super ImeAction, Unit> function1722 = function13;
                    EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                            if (TextInputService.this != null && textFieldState22.getHasFocus()) {
                                textFieldState22.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState22.getProcessor(), imeOptions822, function1522, function1722));
                            }
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    }, startRestartGroup, i17 & 14);
                    Modifier textFieldKeyInput22 = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState22, textFieldSelectionManager22, value, !z5, i252 != 1, offsetMapping22, undoManager);
                    MutableInteractionSource mutableInteractionSource722 = mutableInteractionSource3;
                    ImeOptions imeOptions922 = imeOptions4;
                    Modifier onGloballyPositioned222 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier62, textFieldScrollerPosition2, mutableInteractionSource722, z142).then(pointerHoverIcon$default).then(semantics22).then(modifier4), textFieldState22, textFieldSelectionManager22).then(textFieldKeyInput22), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                            invoke2(layoutCoordinates);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(LayoutCoordinates it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                            if (layoutResult == null) {
                                return;
                            }
                            layoutResult.setDecorationBoxCoordinates(it);
                        }
                    });
                    if (z142) {
                    }
                    if (!z7) {
                    }
                    final Modifier modifier722 = companion;
                    startRestartGroup.startReplaceableGroup(-1990474327);
                    ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                    MeasurePolicy rememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
                    startRestartGroup.startReplaceableGroup(1376089394);
                    ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                    ProvidableCompositionLocal<Density> localDensity222 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume922 = startRestartGroup.consume(localDensity222);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Density density222 = (Density) consume922;
                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection22 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume1022 = startRestartGroup.consume(localLayoutDirection22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    LayoutDirection layoutDirection22 = (LayoutDirection) consume1022;
                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration22 = CompositionLocalsKt.getLocalViewConfiguration();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object consume1122 = startRestartGroup.consume(localViewConfiguration22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ViewConfiguration viewConfiguration22 = (ViewConfiguration) consume1122;
                    Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf22 = LayoutKt.materializerOf(onGloballyPositioned222);
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    }
                    startRestartGroup.startReusableNode();
                    if (!startRestartGroup.getInserting()) {
                    }
                    startRestartGroup.disableReusing();
                    Composer m1115constructorimpl22 = Updater.m1115constructorimpl(startRestartGroup);
                    Updater.m1122setimpl(m1115constructorimpl22, rememberBoxMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m1122setimpl(m1115constructorimpl22, density222, ComposeUiNode.INSTANCE.getSetDensity());
                    Updater.m1122setimpl(m1115constructorimpl22, layoutDirection22, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                    Updater.m1122setimpl(m1115constructorimpl22, viewConfiguration22, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                    startRestartGroup.enableReusing();
                    materializerOf22.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(2058660585);
                    startRestartGroup.startReplaceableGroup(-1253629305);
                    ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                    startRestartGroup.startReplaceableGroup(-1618010203);
                    ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
                    final TextStyle textStyle522 = textStyle2;
                    final VisualTransformation visualTransformation422 = visualTransformation2;
                    composer2 = startRestartGroup;
                    VisualTransformation visualTransformation522 = visualTransformation2;
                    final boolean z1822 = z5;
                    final Function1<? super TextLayoutResult, Unit> function1822 = function12;
                    function352.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

                        public final void invoke(Composer composer3, int i26) {
                            ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                            if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i252, textStyle522);
                                TextFieldScrollerPosition textFieldScrollerPosition22 = textFieldScrollerPosition2;
                                TextFieldValue textFieldValue = value;
                                VisualTransformation visualTransformation6 = visualTransformation422;
                                final TextFieldState textFieldState222 = textFieldState22;
                                Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition22, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final TextLayoutResultProxy invoke() {
                                        return TextFieldState.this.getLayoutResult();
                                    }
                                }).then(cursor22).then(drawBehind22), textStyle522).then(onGloballyPositioned32).then(modifier722);
                                final TextFieldSelectionManager textFieldSelectionManager222 = textFieldSelectionManager22;
                                final TextFieldState textFieldState3 = textFieldState22;
                                final boolean z19 = z7;
                                final boolean z20 = z1822;
                                final Function1<? super TextLayoutResult, Unit> function19 = function1822;
                                SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                                    public final void invoke(Composer composer4, int i27) {
                                        ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                                        if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                            final TextFieldState textFieldState4 = textFieldState3;
                                            final Function1<? super TextLayoutResult, Unit> function110 = function19;
                                            MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                    return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                }

                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                    return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                                }

                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                    return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                                }

                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                /* renamed from: measure-3p2s80s */
                                                public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                                    Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                    TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                                    TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                                    LayoutDirection layoutDirection222 = receiver.getLayoutDirection();
                                                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                    Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection222, layoutResult == null ? null : layoutResult.getValue());
                                                    int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                                    int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                                    TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                                    TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                                    if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                                        TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                                        function110.invoke(component3);
                                                    }
                                                    return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(Placeable.PlacementScope layout) {
                                                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                            invoke2(placementScope);
                                                            return Unit.INSTANCE;
                                                        }
                                                    });
                                                }

                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                                    Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                    TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                    return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                                }
                                            };
                                            composer4.startReplaceableGroup(1376089394);
                                            ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                            Modifier.Companion companion3 = Modifier.INSTANCE;
                                            ProvidableCompositionLocal<Density> localDensity32 = CompositionLocalsKt.getLocalDensity();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume12 = composer4.consume(localDensity32);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            Density density32 = (Density) consume12;
                                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection222 = CompositionLocalsKt.getLocalLayoutDirection();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume13 = composer4.consume(localLayoutDirection222);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            LayoutDirection layoutDirection222 = (LayoutDirection) consume13;
                                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration222 = CompositionLocalsKt.getLocalViewConfiguration();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume14 = composer4.consume(localViewConfiguration222);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ViewConfiguration viewConfiguration222 = (ViewConfiguration) consume14;
                                            Function0<ComposeUiNode> constructor222 = ComposeUiNode.INSTANCE.getConstructor();
                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf222 = LayoutKt.materializerOf(companion3);
                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer4.startReusableNode();
                                            if (composer4.getInserting()) {
                                                composer4.createNode(constructor222);
                                            } else {
                                                composer4.useNode();
                                            }
                                            composer4.disableReusing();
                                            Composer m1115constructorimpl222 = Updater.m1115constructorimpl(composer4);
                                            Updater.m1122setimpl(m1115constructorimpl222, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m1122setimpl(m1115constructorimpl222, density32, ComposeUiNode.INSTANCE.getSetDensity());
                                            Updater.m1122setimpl(m1115constructorimpl222, layoutDirection222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                            Updater.m1122setimpl(m1115constructorimpl222, viewConfiguration222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                            composer4.enableReusing();
                                            boolean z21 = false;
                                            materializerOf222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                            composer4.startReplaceableGroup(2058660585);
                                            composer4.startReplaceableGroup(1017239479);
                                            ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                            composer4.endReplaceableGroup();
                                            composer4.endReplaceableGroup();
                                            composer4.endNode();
                                            composer4.endReplaceableGroup();
                                            TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                            if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                                LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                                Intrinsics.checkNotNull(layoutCoordinates);
                                                if (layoutCoordinates.isAttached() && z19) {
                                                    z21 = true;
                                                }
                                            }
                                            CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                            if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                                CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                                return;
                                            }
                                            return;
                                        }
                                        composer4.skipToGroupEnd();
                                    }
                                }), composer3, 48, 0);
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    modifier5 = modifier62;
                    textStyle3 = textStyle2;
                    function14 = function12;
                    mutableInteractionSource4 = mutableInteractionSource722;
                    z8 = z4;
                    keyboardActions3 = keyboardActions2;
                    z9 = z5;
                    visualTransformation3 = visualTransformation522;
                    i19 = i252;
                    z10 = z142;
                    imeOptions5 = imeOptions922;
                    function34 = function352;
                    brush3 = brush2;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i15 = i4 & 8192;
                if (i15 == 0) {
                }
                i16 = i4 & 16384;
                if (i16 != 0) {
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
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                if ((i4 & 128) != 0) {
                }
                if (i10 != 0) {
                }
                if (i11 != 0) {
                }
                if ((i4 & 1024) != 0) {
                }
                if (i13 != 0) {
                }
                if (i14 != 0) {
                }
                if (i15 != 0) {
                }
                if (i16 != 0) {
                }
                textStyle2 = textStyle4;
                startRestartGroup.endDefaults();
                final RecomposeScope currentRecomposeScope22 = ComposablesKt.getCurrentRecomposeScope(startRestartGroup, 0);
                final FocusRequester focusRequester22 = new FocusRequester();
                startRestartGroup.startReplaceableGroup(-55013850);
                ComposerKt.sourceInformation(startRestartGroup, "187@10439L7");
                if (z6) {
                }
                textInputService = null;
                startRestartGroup.endReplaceableGroup();
                ProvidableCompositionLocal<Density> localDensity32 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume222 = startRestartGroup.consume(localDensity32);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Density density32 = (Density) consume222;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3522 = function33;
                ProvidableCompositionLocal<Font.ResourceLoader> localFontLoader22 = CompositionLocalsKt.getLocalFontLoader();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume322 = startRestartGroup.consume(localFontLoader22);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Font.ResourceLoader resourceLoader22 = (Font.ResourceLoader) consume322;
                ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors22 = TextSelectionColorsKt.getLocalTextSelectionColors();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume422 = startRestartGroup.consume(localTextSelectionColors22);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                long backgroundColor22 = ((TextSelectionColors) consume422).getBackgroundColor();
                ProvidableCompositionLocal<FocusManager> localFocusManager22 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume522 = startRestartGroup.consume(localFocusManager22);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                FocusManager focusManager22 = (FocusManager) consume522;
                final int i2522 = i18;
                Modifier modifier622 = modifier3;
                final Orientation orientation22 = (i18 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
                Object[] objArr22 = {orientation22};
                Saver<TextFieldScrollerPosition, Object> saver22 = TextFieldScrollerPosition.INSTANCE.getSaver();
                final boolean z1422 = z6;
                startRestartGroup.startReplaceableGroup(-3686930);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                changed = startRestartGroup.changed(orientation22);
                MutableInteractionSource mutableInteractionSource622 = mutableInteractionSource2;
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue = (Function0) new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final TextFieldScrollerPosition invoke() {
                        return new TextFieldScrollerPosition(Orientation.this, 0.0f, 2, null);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
                startRestartGroup.endReplaceableGroup();
                final TextFieldScrollerPosition textFieldScrollerPosition22 = (TextFieldScrollerPosition) RememberSaveableKt.m1130rememberSaveable(objArr22, (Saver) saver22, (String) null, (Function0) rememberedValue, startRestartGroup, 72, 4);
                startRestartGroup.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                changed2 = startRestartGroup.changed(value) | startRestartGroup.changed(visualTransformation2);
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed2) {
                }
                TransformedText filter22 = visualTransformation2.filter(value.getAnnotatedString());
                TextRange composition22 = value.getComposition();
                imeOptions4 = imeOptions3;
                if (composition22 == null) {
                }
                startRestartGroup.updateRememberedValue(rememberedValue2);
                startRestartGroup.endReplaceableGroup();
                final TransformedText transformedText222 = (TransformedText) rememberedValue2;
                AnnotatedString text222 = transformedText222.getText();
                final OffsetMapping offsetMapping222 = transformedText222.getOffsetMapping();
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                final TextFieldState textFieldState222 = (TextFieldState) rememberedValue3;
                textFieldState222.m663updateaKPrnQ(text222, textStyle2, z4, density32, resourceLoader22, onValueChange, keyboardActions2, focusManager22, backgroundColor22);
                final Function1<? super TextFieldValue, Unit> function15222 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                            TextFieldState.this.setHandleState(HandleState.None);
                        }
                        TextFieldState.this.getOnValueChange().invoke(it);
                        currentRecomposeScope22.invalidate();
                    }
                };
                final Function1<? super ImeAction, Unit> function16222 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                        m582invokeKlQnJC8(imeAction.getValue());
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke-KlQnJC8, reason: not valid java name */
                    public final void m582invokeKlQnJC8(int i26) {
                        TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
                    }
                };
                textFieldState222.getProcessor().reset(value, textFieldState222.getInputSession());
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                UndoManager undoManager2222 = (UndoManager) rememberedValue4;
                UndoManager.snapshotIfNeeded$default(undoManager2222, value, 0L, 2, null);
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                final TextFieldSelectionManager textFieldSelectionManager222 = (TextFieldSelectionManager) rememberedValue5;
                textFieldSelectionManager222.setOffsetMapping$foundation_release(offsetMapping222);
                textFieldSelectionManager222.setVisualTransformation$foundation_release(visualTransformation2);
                textFieldSelectionManager222.setOnValueChange$foundation_release(function15222);
                textFieldSelectionManager222.setState$foundation_release(textFieldState222);
                textFieldSelectionManager222.setValue$foundation_release(value);
                ProvidableCompositionLocal<ClipboardManager> localClipboardManager222 = CompositionLocalsKt.getLocalClipboardManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume6222 = startRestartGroup.consume(localClipboardManager222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                textFieldSelectionManager222.setClipboardManager$foundation_release((ClipboardManager) consume6222);
                ProvidableCompositionLocal<TextToolbar> localTextToolbar222 = CompositionLocalsKt.getLocalTextToolbar();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume7222 = startRestartGroup.consume(localTextToolbar222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                textFieldSelectionManager222.setTextToolbar((TextToolbar) consume7222);
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback222 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume8222 = startRestartGroup.consume(localHapticFeedback222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                textFieldSelectionManager222.setHapticFeedBack((HapticFeedback) consume8222);
                textFieldSelectionManager222.setFocusRequester(focusRequester22);
                textFieldSelectionManager222.setEditable(!z5);
                final TextInputService textInputService2222 = textInputService;
                final ImeOptions imeOptions6222 = imeOptions4;
                Modifier textFieldFocusModifier222 = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z1422, focusRequester22, mutableInteractionSource622, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                        invoke2(focusState);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(FocusState it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                            return;
                        }
                        TextFieldState.this.setHasFocus(it.isFocused());
                        TextInputService textInputService3222 = textInputService2222;
                        if (textInputService3222 != null) {
                            CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService3222, TextFieldState.this, value, imeOptions6222, function15222, function16222, offsetMapping222);
                        }
                        if (it.isFocused()) {
                            return;
                        }
                        TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager222, null, 1, null);
                    }
                });
                if (!TouchMode_androidKt.isInTouchMode()) {
                }
                final Modifier drawBehind222 = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
                    public final void invoke2(DrawScope drawBehind2222) {
                        Intrinsics.checkNotNullParameter(drawBehind2222, "$this$drawBehind");
                        TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                        if (layoutResult == null) {
                            return;
                        }
                        TextFieldValue textFieldValue = value;
                        OffsetMapping offsetMapping2222 = offsetMapping222;
                        TextFieldState textFieldState2222 = TextFieldState.this;
                        TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind2222.getDrawContext().getCanvas(), textFieldValue, offsetMapping2222, layoutResult.getValue(), textFieldState2222.getSelectionPaint());
                    }
                });
                final TextInputService textInputService3222 = textInputService;
                final Modifier onGloballyPositioned322 = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        invoke2(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LayoutCoordinates it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (TextInputService.this != null) {
                            textFieldState222.setLayoutCoordinates(it);
                            if (textFieldState222.getHandleState() == HandleState.Selection) {
                                if (textFieldState222.getShowFloatingToolbar()) {
                                    textFieldSelectionManager222.showSelectionToolbar$foundation_release();
                                } else {
                                    textFieldSelectionManager222.hideSelectionToolbar$foundation_release();
                                }
                                textFieldState222.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager222, true));
                                textFieldState222.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager222, false));
                            }
                            TextLayoutResultProxy layoutResult = textFieldState222.getLayoutResult();
                            if (layoutResult != null) {
                                TextFieldState textFieldState2222 = textFieldState222;
                                TextFieldValue textFieldValue = value;
                                OffsetMapping offsetMapping2222 = offsetMapping222;
                                TextInputSession inputSession = textFieldState2222.getInputSession();
                                if (inputSession != null) {
                                    TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState2222.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState2222.getHasFocus(), offsetMapping2222);
                                }
                            }
                        }
                        TextLayoutResultProxy layoutResult2 = textFieldState222.getLayoutResult();
                        if (layoutResult2 == null) {
                            return;
                        }
                        layoutResult2.setInnerTextFieldCoordinates(it);
                    }
                });
                final boolean z16222 = visualTransformation2 instanceof PasswordVisualTransformation;
                final ImeOptions imeOptions7222 = imeOptions4;
                final boolean z17222 = z5;
                Modifier semantics222 = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semantics2222) {
                        Intrinsics.checkNotNullParameter(semantics2222, "$this$semantics");
                        SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics2222, ImeOptions.this.getImeAction());
                        SemanticsPropertiesKt.setEditableText(semantics2222, transformedText222.getText());
                        SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics2222, value.getSelection());
                        if (!z1422) {
                            SemanticsPropertiesKt.disabled(semantics2222);
                        }
                        if (z16222) {
                            SemanticsPropertiesKt.password(semantics2222);
                        }
                        final TextFieldState textFieldState2222 = textFieldState222;
                        SemanticsPropertiesKt.getTextLayoutResult$default(semantics2222, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(List<TextLayoutResult> it) {
                                boolean z18222;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (TextFieldState.this.getLayoutResult() != null) {
                                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                    Intrinsics.checkNotNull(layoutResult);
                                    it.add(layoutResult.getValue());
                                    z18222 = true;
                                } else {
                                    z18222 = false;
                                }
                                return Boolean.valueOf(z18222);
                            }
                        }, 1, null);
                        final Function1<? super TextFieldValue, Unit> function17222 = function15222;
                        SemanticsPropertiesKt.setText$default(semantics2222, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(AnnotatedString it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                function17222.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                return true;
                            }
                        }, 1, null);
                        final OffsetMapping offsetMapping2222 = offsetMapping222;
                        final boolean z18222 = z1422;
                        final TextFieldValue textFieldValue = value;
                        final TextFieldSelectionManager textFieldSelectionManager2222 = textFieldSelectionManager222;
                        final Function1<? super TextFieldValue, Unit> function18222 = function15222;
                        SemanticsPropertiesKt.setSelection$default(semantics2222, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                                return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                            }

                            public final Boolean invoke(int i26, int i27, boolean z19) {
                                if (!z19) {
                                    i26 = OffsetMapping.this.transformedToOriginal(i26);
                                }
                                if (!z19) {
                                    i27 = OffsetMapping.this.transformedToOriginal(i27);
                                }
                                boolean z20 = false;
                                if (z18222 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                                    if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                        if (z19 || i26 == i27) {
                                            textFieldSelectionManager2222.exitSelectionMode$foundation_release();
                                        } else {
                                            textFieldSelectionManager2222.enterSelectionMode$foundation_release();
                                        }
                                        function18222.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                        z20 = true;
                                    } else {
                                        textFieldSelectionManager2222.exitSelectionMode$foundation_release();
                                    }
                                }
                                return Boolean.valueOf(z20);
                            }
                        }, 1, null);
                        final TextFieldState textFieldState3 = textFieldState222;
                        final FocusRequester focusRequester222 = focusRequester22;
                        final boolean z19 = z17222;
                        SemanticsPropertiesKt.onClick$default(semantics2222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester222, !z19);
                                return true;
                            }
                        }, 1, null);
                        final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager222;
                        SemanticsPropertiesKt.onLongClick$default(semantics2222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                                return true;
                            }
                        }, 1, null);
                        if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z16222) {
                            final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager222;
                            SemanticsPropertiesKt.copyText$default(semantics2222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                                    return true;
                                }
                            }, 1, null);
                            if (z1422 && !z17222) {
                                final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager222;
                                SemanticsPropertiesKt.cutText$default(semantics2222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        TextFieldSelectionManager.this.cut$foundation_release();
                                        return true;
                                    }
                                }, 1, null);
                            }
                        }
                        if (!z1422 || z17222) {
                            return;
                        }
                        final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager222;
                        SemanticsPropertiesKt.pasteText$default(semantics2222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                TextFieldSelectionManager.this.paste$foundation_release();
                                return true;
                            }
                        }, 1, null);
                    }
                });
                final Modifier cursor222 = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState222, value, offsetMapping222, brush2, (z1422 || z5) ? false : true);
                EffectsKt.DisposableEffect(textFieldSelectionManager222, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                        final TextFieldSelectionManager textFieldSelectionManager2222 = TextFieldSelectionManager.this;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                            }
                        };
                    }
                }, startRestartGroup, 8);
                final TextInputService textInputService4222 = textInputService;
                final ImeOptions imeOptions8222 = imeOptions4;
                final Function1<? super ImeAction, Unit> function17222 = function13;
                EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                        if (TextInputService.this != null && textFieldState222.getHasFocus()) {
                            textFieldState222.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState222.getProcessor(), imeOptions8222, function15222, function17222));
                        }
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                }, startRestartGroup, i17 & 14);
                Modifier textFieldKeyInput222 = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState222, textFieldSelectionManager222, value, !z5, i2522 != 1, offsetMapping222, undoManager);
                MutableInteractionSource mutableInteractionSource7222 = mutableInteractionSource3;
                ImeOptions imeOptions9222 = imeOptions4;
                Modifier onGloballyPositioned2222 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier622, textFieldScrollerPosition22, mutableInteractionSource7222, z1422).then(pointerHoverIcon$default).then(semantics222).then(modifier4), textFieldState222, textFieldSelectionManager222).then(textFieldKeyInput222), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        invoke2(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LayoutCoordinates it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                        if (layoutResult == null) {
                            return;
                        }
                        layoutResult.setDecorationBoxCoordinates(it);
                    }
                });
                if (z1422) {
                }
                if (!z7) {
                }
                final Modifier modifier7222 = companion;
                startRestartGroup.startReplaceableGroup(-1990474327);
                ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                MeasurePolicy rememberBoxMeasurePolicy222 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
                startRestartGroup.startReplaceableGroup(1376089394);
                ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                ProvidableCompositionLocal<Density> localDensity2222 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume9222 = startRestartGroup.consume(localDensity2222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Density density2222 = (Density) consume9222;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection222 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume10222 = startRestartGroup.consume(localLayoutDirection222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LayoutDirection layoutDirection222 = (LayoutDirection) consume10222;
                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration222 = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object consume11222 = startRestartGroup.consume(localViewConfiguration222);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ViewConfiguration viewConfiguration222 = (ViewConfiguration) consume11222;
                Function0<ComposeUiNode> constructor222 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf222 = LayoutKt.materializerOf(onGloballyPositioned2222);
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                }
                startRestartGroup.startReusableNode();
                if (!startRestartGroup.getInserting()) {
                }
                startRestartGroup.disableReusing();
                Composer m1115constructorimpl222 = Updater.m1115constructorimpl(startRestartGroup);
                Updater.m1122setimpl(m1115constructorimpl222, rememberBoxMeasurePolicy222, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m1122setimpl(m1115constructorimpl222, density2222, ComposeUiNode.INSTANCE.getSetDensity());
                Updater.m1122setimpl(m1115constructorimpl222, layoutDirection222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                Updater.m1122setimpl(m1115constructorimpl222, viewConfiguration222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                startRestartGroup.enableReusing();
                materializerOf222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(2058660585);
                startRestartGroup.startReplaceableGroup(-1253629305);
                ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance222 = BoxScopeInstance.INSTANCE;
                startRestartGroup.startReplaceableGroup(-1618010203);
                ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
                final TextStyle textStyle5222 = textStyle2;
                final VisualTransformation visualTransformation4222 = visualTransformation2;
                composer2 = startRestartGroup;
                VisualTransformation visualTransformation5222 = visualTransformation2;
                final boolean z18222 = z5;
                final Function1<? super TextLayoutResult, Unit> function18222 = function12;
                function3522.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

                    public final void invoke(Composer composer3, int i26) {
                        ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                        if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                            Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i2522, textStyle5222);
                            TextFieldScrollerPosition textFieldScrollerPosition222 = textFieldScrollerPosition22;
                            TextFieldValue textFieldValue = value;
                            VisualTransformation visualTransformation6 = visualTransformation4222;
                            final TextFieldState textFieldState2222 = textFieldState222;
                            Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition222, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final TextLayoutResultProxy invoke() {
                                    return TextFieldState.this.getLayoutResult();
                                }
                            }).then(cursor222).then(drawBehind222), textStyle5222).then(onGloballyPositioned322).then(modifier7222);
                            final TextFieldSelectionManager textFieldSelectionManager2222 = textFieldSelectionManager222;
                            final TextFieldState textFieldState3 = textFieldState222;
                            final boolean z19 = z7;
                            final boolean z20 = z18222;
                            final Function1<? super TextLayoutResult, Unit> function19 = function18222;
                            SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                                public final void invoke(Composer composer4, int i27) {
                                    ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                                    if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                        final TextFieldState textFieldState4 = textFieldState3;
                                        final Function1<? super TextLayoutResult, Unit> function110 = function19;
                                        MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                            public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                            }

                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                            public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                            }

                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                            public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                                return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                            }

                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                            /* renamed from: measure-3p2s80s */
                                            public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                                Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                                TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                                LayoutDirection layoutDirection2222 = receiver.getLayoutDirection();
                                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                                Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection2222, layoutResult == null ? null : layoutResult.getValue());
                                                int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                                int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                                TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                                TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                                if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                                    TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                                    function110.invoke(component3);
                                                }
                                                return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(Placeable.PlacementScope layout) {
                                                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                        invoke2(placementScope);
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            }

                                            @Override // androidx.compose.ui.layout.MeasurePolicy
                                            public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                                Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                                Intrinsics.checkNotNullParameter(measurables, "measurables");
                                                TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                            }
                                        };
                                        composer4.startReplaceableGroup(1376089394);
                                        ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                        Modifier.Companion companion3 = Modifier.INSTANCE;
                                        ProvidableCompositionLocal<Density> localDensity322 = CompositionLocalsKt.getLocalDensity();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume12 = composer4.consume(localDensity322);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        Density density322 = (Density) consume12;
                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2222 = CompositionLocalsKt.getLocalLayoutDirection();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume13 = composer4.consume(localLayoutDirection2222);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        LayoutDirection layoutDirection2222 = (LayoutDirection) consume13;
                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration2222 = CompositionLocalsKt.getLocalViewConfiguration();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume14 = composer4.consume(localViewConfiguration2222);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        ViewConfiguration viewConfiguration2222 = (ViewConfiguration) consume14;
                                        Function0<ComposeUiNode> constructor2222 = ComposeUiNode.INSTANCE.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf2222 = LayoutKt.materializerOf(companion3);
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer4.startReusableNode();
                                        if (composer4.getInserting()) {
                                            composer4.createNode(constructor2222);
                                        } else {
                                            composer4.useNode();
                                        }
                                        composer4.disableReusing();
                                        Composer m1115constructorimpl2222 = Updater.m1115constructorimpl(composer4);
                                        Updater.m1122setimpl(m1115constructorimpl2222, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m1122setimpl(m1115constructorimpl2222, density322, ComposeUiNode.INSTANCE.getSetDensity());
                                        Updater.m1122setimpl(m1115constructorimpl2222, layoutDirection2222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                        Updater.m1122setimpl(m1115constructorimpl2222, viewConfiguration2222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                        composer4.enableReusing();
                                        boolean z21 = false;
                                        materializerOf2222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                        composer4.startReplaceableGroup(2058660585);
                                        composer4.startReplaceableGroup(1017239479);
                                        ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                        composer4.endReplaceableGroup();
                                        composer4.endReplaceableGroup();
                                        composer4.endNode();
                                        composer4.endReplaceableGroup();
                                        TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                        if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                            LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                            Intrinsics.checkNotNull(layoutCoordinates);
                                            if (layoutCoordinates.isAttached() && z19) {
                                                z21 = true;
                                            }
                                        }
                                        CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                        if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                            CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                            return;
                                        }
                                        return;
                                    }
                                    composer4.skipToGroupEnd();
                                }
                            }), composer3, 48, 0);
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                modifier5 = modifier622;
                textStyle3 = textStyle2;
                function14 = function12;
                mutableInteractionSource4 = mutableInteractionSource7222;
                z8 = z4;
                keyboardActions3 = keyboardActions2;
                z9 = z5;
                visualTransformation3 = visualTransformation5222;
                i19 = i2522;
                z10 = z1422;
                imeOptions5 = imeOptions9222;
                function34 = function3522;
                brush3 = brush2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i7 = i4 & 16;
            if (i7 != 0) {
            }
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            i9 = i4 & 64;
            if (i9 != 0) {
            }
            if ((i2 & 29360128) == 0) {
            }
            i10 = i4 & 256;
            if (i10 != 0) {
            }
            i11 = i4 & 512;
            if (i11 != 0) {
            }
            if ((i3 & 14) == 0) {
            }
            i13 = i4 & 2048;
            if (i13 != 0) {
            }
            int i232 = i12;
            i14 = i4 & 4096;
            if (i14 != 0) {
            }
            i15 = i4 & 8192;
            if (i15 == 0) {
            }
            i16 = i4 & 16384;
            if (i16 != 0) {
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
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if ((i4 & 128) != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if ((i4 & 1024) != 0) {
            }
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            if (i15 != 0) {
            }
            if (i16 != 0) {
            }
            textStyle2 = textStyle4;
            startRestartGroup.endDefaults();
            final RecomposeScope currentRecomposeScope222 = ComposablesKt.getCurrentRecomposeScope(startRestartGroup, 0);
            final FocusRequester focusRequester222 = new FocusRequester();
            startRestartGroup.startReplaceableGroup(-55013850);
            ComposerKt.sourceInformation(startRestartGroup, "187@10439L7");
            if (z6) {
            }
            textInputService = null;
            startRestartGroup.endReplaceableGroup();
            ProvidableCompositionLocal<Density> localDensity322 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume2222 = startRestartGroup.consume(localDensity322);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Density density322 = (Density) consume2222;
            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function35222 = function33;
            ProvidableCompositionLocal<Font.ResourceLoader> localFontLoader222 = CompositionLocalsKt.getLocalFontLoader();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume3222 = startRestartGroup.consume(localFontLoader222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Font.ResourceLoader resourceLoader222 = (Font.ResourceLoader) consume3222;
            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors222 = TextSelectionColorsKt.getLocalTextSelectionColors();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume4222 = startRestartGroup.consume(localTextSelectionColors222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            long backgroundColor222 = ((TextSelectionColors) consume4222).getBackgroundColor();
            ProvidableCompositionLocal<FocusManager> localFocusManager222 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume5222 = startRestartGroup.consume(localFocusManager222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            FocusManager focusManager222 = (FocusManager) consume5222;
            final int i25222 = i18;
            Modifier modifier6222 = modifier3;
            final Orientation orientation222 = (i18 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
            Object[] objArr222 = {orientation222};
            Saver<TextFieldScrollerPosition, Object> saver222 = TextFieldScrollerPosition.INSTANCE.getSaver();
            final boolean z14222 = z6;
            startRestartGroup.startReplaceableGroup(-3686930);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(orientation222);
            MutableInteractionSource mutableInteractionSource6222 = mutableInteractionSource2;
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue = (Function0) new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextFieldScrollerPosition invoke() {
                    return new TextFieldScrollerPosition(Orientation.this, 0.0f, 2, null);
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            startRestartGroup.endReplaceableGroup();
            final TextFieldScrollerPosition textFieldScrollerPosition222 = (TextFieldScrollerPosition) RememberSaveableKt.m1130rememberSaveable(objArr222, (Saver) saver222, (String) null, (Function0) rememberedValue, startRestartGroup, 72, 4);
            startRestartGroup.startReplaceableGroup(-3686552);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
            changed2 = startRestartGroup.changed(value) | startRestartGroup.changed(visualTransformation2);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed2) {
            }
            TransformedText filter222 = visualTransformation2.filter(value.getAnnotatedString());
            TextRange composition222 = value.getComposition();
            imeOptions4 = imeOptions3;
            if (composition222 == null) {
            }
            startRestartGroup.updateRememberedValue(rememberedValue2);
            startRestartGroup.endReplaceableGroup();
            final TransformedText transformedText2222 = (TransformedText) rememberedValue2;
            AnnotatedString text2222 = transformedText2222.getText();
            final OffsetMapping offsetMapping2222 = transformedText2222.getOffsetMapping();
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            final TextFieldState textFieldState2222 = (TextFieldState) rememberedValue3;
            textFieldState2222.m663updateaKPrnQ(text2222, textStyle2, z4, density322, resourceLoader222, onValueChange, keyboardActions2, focusManager222, backgroundColor222);
            final Function1<? super TextFieldValue, Unit> function152222 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                        TextFieldState.this.setHandleState(HandleState.None);
                    }
                    TextFieldState.this.getOnValueChange().invoke(it);
                    currentRecomposeScope222.invalidate();
                }
            };
            final Function1<? super ImeAction, Unit> function162222 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                    m582invokeKlQnJC8(imeAction.getValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-KlQnJC8, reason: not valid java name */
                public final void m582invokeKlQnJC8(int i26) {
                    TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
                }
            };
            textFieldState2222.getProcessor().reset(value, textFieldState2222.getInputSession());
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            UndoManager undoManager22222 = (UndoManager) rememberedValue4;
            UndoManager.snapshotIfNeeded$default(undoManager22222, value, 0L, 2, null);
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            final TextFieldSelectionManager textFieldSelectionManager2222 = (TextFieldSelectionManager) rememberedValue5;
            textFieldSelectionManager2222.setOffsetMapping$foundation_release(offsetMapping2222);
            textFieldSelectionManager2222.setVisualTransformation$foundation_release(visualTransformation2);
            textFieldSelectionManager2222.setOnValueChange$foundation_release(function152222);
            textFieldSelectionManager2222.setState$foundation_release(textFieldState2222);
            textFieldSelectionManager2222.setValue$foundation_release(value);
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager2222 = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume62222 = startRestartGroup.consume(localClipboardManager2222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            textFieldSelectionManager2222.setClipboardManager$foundation_release((ClipboardManager) consume62222);
            ProvidableCompositionLocal<TextToolbar> localTextToolbar2222 = CompositionLocalsKt.getLocalTextToolbar();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume72222 = startRestartGroup.consume(localTextToolbar2222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            textFieldSelectionManager2222.setTextToolbar((TextToolbar) consume72222);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback2222 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume82222 = startRestartGroup.consume(localHapticFeedback2222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            textFieldSelectionManager2222.setHapticFeedBack((HapticFeedback) consume82222);
            textFieldSelectionManager2222.setFocusRequester(focusRequester222);
            textFieldSelectionManager2222.setEditable(!z5);
            final TextInputService textInputService22222 = textInputService;
            final ImeOptions imeOptions62222 = imeOptions4;
            Modifier textFieldFocusModifier2222 = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z14222, focusRequester222, mutableInteractionSource6222, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                    invoke2(focusState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(FocusState it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                        return;
                    }
                    TextFieldState.this.setHasFocus(it.isFocused());
                    TextInputService textInputService32222 = textInputService22222;
                    if (textInputService32222 != null) {
                        CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService32222, TextFieldState.this, value, imeOptions62222, function152222, function162222, offsetMapping2222);
                    }
                    if (it.isFocused()) {
                        return;
                    }
                    TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager2222, null, 1, null);
                }
            });
            if (!TouchMode_androidKt.isInTouchMode()) {
            }
            final Modifier drawBehind2222 = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
                public final void invoke2(DrawScope drawBehind22222) {
                    Intrinsics.checkNotNullParameter(drawBehind22222, "$this$drawBehind");
                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                    if (layoutResult == null) {
                        return;
                    }
                    TextFieldValue textFieldValue = value;
                    OffsetMapping offsetMapping22222 = offsetMapping2222;
                    TextFieldState textFieldState22222 = TextFieldState.this;
                    TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind22222.getDrawContext().getCanvas(), textFieldValue, offsetMapping22222, layoutResult.getValue(), textFieldState22222.getSelectionPaint());
                }
            });
            final TextInputService textInputService32222 = textInputService;
            final Modifier onGloballyPositioned3222 = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                    invoke2(layoutCoordinates);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LayoutCoordinates it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (TextInputService.this != null) {
                        textFieldState2222.setLayoutCoordinates(it);
                        if (textFieldState2222.getHandleState() == HandleState.Selection) {
                            if (textFieldState2222.getShowFloatingToolbar()) {
                                textFieldSelectionManager2222.showSelectionToolbar$foundation_release();
                            } else {
                                textFieldSelectionManager2222.hideSelectionToolbar$foundation_release();
                            }
                            textFieldState2222.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2222, true));
                            textFieldState2222.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager2222, false));
                        }
                        TextLayoutResultProxy layoutResult = textFieldState2222.getLayoutResult();
                        if (layoutResult != null) {
                            TextFieldState textFieldState22222 = textFieldState2222;
                            TextFieldValue textFieldValue = value;
                            OffsetMapping offsetMapping22222 = offsetMapping2222;
                            TextInputSession inputSession = textFieldState22222.getInputSession();
                            if (inputSession != null) {
                                TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState22222.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState22222.getHasFocus(), offsetMapping22222);
                            }
                        }
                    }
                    TextLayoutResultProxy layoutResult2 = textFieldState2222.getLayoutResult();
                    if (layoutResult2 == null) {
                        return;
                    }
                    layoutResult2.setInnerTextFieldCoordinates(it);
                }
            });
            final boolean z162222 = visualTransformation2 instanceof PasswordVisualTransformation;
            final ImeOptions imeOptions72222 = imeOptions4;
            final boolean z172222 = z5;
            Modifier semantics2222 = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SemanticsPropertyReceiver semantics22222) {
                    Intrinsics.checkNotNullParameter(semantics22222, "$this$semantics");
                    SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics22222, ImeOptions.this.getImeAction());
                    SemanticsPropertiesKt.setEditableText(semantics22222, transformedText2222.getText());
                    SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics22222, value.getSelection());
                    if (!z14222) {
                        SemanticsPropertiesKt.disabled(semantics22222);
                    }
                    if (z162222) {
                        SemanticsPropertiesKt.password(semantics22222);
                    }
                    final TextFieldState textFieldState22222 = textFieldState2222;
                    SemanticsPropertiesKt.getTextLayoutResult$default(semantics22222, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(List<TextLayoutResult> it) {
                            boolean z182222;
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (TextFieldState.this.getLayoutResult() != null) {
                                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                Intrinsics.checkNotNull(layoutResult);
                                it.add(layoutResult.getValue());
                                z182222 = true;
                            } else {
                                z182222 = false;
                            }
                            return Boolean.valueOf(z182222);
                        }
                    }, 1, null);
                    final Function1<? super TextFieldValue, Unit> function172222 = function152222;
                    SemanticsPropertiesKt.setText$default(semantics22222, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(AnnotatedString it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            function172222.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                            return true;
                        }
                    }, 1, null);
                    final OffsetMapping offsetMapping22222 = offsetMapping2222;
                    final boolean z182222 = z14222;
                    final TextFieldValue textFieldValue = value;
                    final TextFieldSelectionManager textFieldSelectionManager22222 = textFieldSelectionManager2222;
                    final Function1<? super TextFieldValue, Unit> function182222 = function152222;
                    SemanticsPropertiesKt.setSelection$default(semantics22222, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                            return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                        }

                        public final Boolean invoke(int i26, int i27, boolean z19) {
                            if (!z19) {
                                i26 = OffsetMapping.this.transformedToOriginal(i26);
                            }
                            if (!z19) {
                                i27 = OffsetMapping.this.transformedToOriginal(i27);
                            }
                            boolean z20 = false;
                            if (z182222 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                                if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                    if (z19 || i26 == i27) {
                                        textFieldSelectionManager22222.exitSelectionMode$foundation_release();
                                    } else {
                                        textFieldSelectionManager22222.enterSelectionMode$foundation_release();
                                    }
                                    function182222.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                    z20 = true;
                                } else {
                                    textFieldSelectionManager22222.exitSelectionMode$foundation_release();
                                }
                            }
                            return Boolean.valueOf(z20);
                        }
                    }, 1, null);
                    final TextFieldState textFieldState3 = textFieldState2222;
                    final FocusRequester focusRequester2222 = focusRequester222;
                    final boolean z19 = z172222;
                    SemanticsPropertiesKt.onClick$default(semantics22222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester2222, !z19);
                            return true;
                        }
                    }, 1, null);
                    final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager2222;
                    SemanticsPropertiesKt.onLongClick$default(semantics22222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                            return true;
                        }
                    }, 1, null);
                    if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z162222) {
                        final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager2222;
                        SemanticsPropertiesKt.copyText$default(semantics22222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                                return true;
                            }
                        }, 1, null);
                        if (z14222 && !z172222) {
                            final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager2222;
                            SemanticsPropertiesKt.cutText$default(semantics22222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    TextFieldSelectionManager.this.cut$foundation_release();
                                    return true;
                                }
                            }, 1, null);
                        }
                    }
                    if (!z14222 || z172222) {
                        return;
                    }
                    final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager2222;
                    SemanticsPropertiesKt.pasteText$default(semantics22222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            TextFieldSelectionManager.this.paste$foundation_release();
                            return true;
                        }
                    }, 1, null);
                }
            });
            final Modifier cursor2222 = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState2222, value, offsetMapping2222, brush2, (z14222 || z5) ? false : true);
            EffectsKt.DisposableEffect(textFieldSelectionManager2222, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                    Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                    final TextFieldSelectionManager textFieldSelectionManager22222 = TextFieldSelectionManager.this;
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                        }
                    };
                }
            }, startRestartGroup, 8);
            final TextInputService textInputService42222 = textInputService;
            final ImeOptions imeOptions82222 = imeOptions4;
            final Function1<? super ImeAction, Unit> function172222 = function13;
            EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                    Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                    if (TextInputService.this != null && textFieldState2222.getHasFocus()) {
                        textFieldState2222.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState2222.getProcessor(), imeOptions82222, function152222, function172222));
                    }
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                        }
                    };
                }
            }, startRestartGroup, i17 & 14);
            Modifier textFieldKeyInput2222 = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState2222, textFieldSelectionManager2222, value, !z5, i25222 != 1, offsetMapping2222, undoManager);
            MutableInteractionSource mutableInteractionSource72222 = mutableInteractionSource3;
            ImeOptions imeOptions92222 = imeOptions4;
            Modifier onGloballyPositioned22222 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier6222, textFieldScrollerPosition222, mutableInteractionSource72222, z14222).then(pointerHoverIcon$default).then(semantics2222).then(modifier4), textFieldState2222, textFieldSelectionManager2222).then(textFieldKeyInput2222), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                    invoke2(layoutCoordinates);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LayoutCoordinates it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                    if (layoutResult == null) {
                        return;
                    }
                    layoutResult.setDecorationBoxCoordinates(it);
                }
            });
            if (z14222) {
            }
            if (!z7) {
            }
            final Modifier modifier72222 = companion;
            startRestartGroup.startReplaceableGroup(-1990474327);
            ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
            MeasurePolicy rememberBoxMeasurePolicy2222 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
            startRestartGroup.startReplaceableGroup(1376089394);
            ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
            ProvidableCompositionLocal<Density> localDensity22222 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume92222 = startRestartGroup.consume(localDensity22222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Density density22222 = (Density) consume92222;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2222 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume102222 = startRestartGroup.consume(localLayoutDirection2222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LayoutDirection layoutDirection2222 = (LayoutDirection) consume102222;
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration2222 = CompositionLocalsKt.getLocalViewConfiguration();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume112222 = startRestartGroup.consume(localViewConfiguration2222);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ViewConfiguration viewConfiguration2222 = (ViewConfiguration) consume112222;
            Function0<ComposeUiNode> constructor2222 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf2222 = LayoutKt.materializerOf(onGloballyPositioned22222);
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
            }
            startRestartGroup.startReusableNode();
            if (!startRestartGroup.getInserting()) {
            }
            startRestartGroup.disableReusing();
            Composer m1115constructorimpl2222 = Updater.m1115constructorimpl(startRestartGroup);
            Updater.m1122setimpl(m1115constructorimpl2222, rememberBoxMeasurePolicy2222, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m1122setimpl(m1115constructorimpl2222, density22222, ComposeUiNode.INSTANCE.getSetDensity());
            Updater.m1122setimpl(m1115constructorimpl2222, layoutDirection2222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
            Updater.m1122setimpl(m1115constructorimpl2222, viewConfiguration2222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
            startRestartGroup.enableReusing();
            materializerOf2222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            startRestartGroup.startReplaceableGroup(-1253629305);
            ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2222 = BoxScopeInstance.INSTANCE;
            startRestartGroup.startReplaceableGroup(-1618010203);
            ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
            final TextStyle textStyle52222 = textStyle2;
            final VisualTransformation visualTransformation42222 = visualTransformation2;
            composer2 = startRestartGroup;
            VisualTransformation visualTransformation52222 = visualTransformation2;
            final boolean z182222 = z5;
            final Function1<? super TextLayoutResult, Unit> function182222 = function12;
            function35222.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

                public final void invoke(Composer composer3, int i26) {
                    ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                    if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                        Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i25222, textStyle52222);
                        TextFieldScrollerPosition textFieldScrollerPosition2222 = textFieldScrollerPosition222;
                        TextFieldValue textFieldValue = value;
                        VisualTransformation visualTransformation6 = visualTransformation42222;
                        final TextFieldState textFieldState22222 = textFieldState2222;
                        Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition2222, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final TextLayoutResultProxy invoke() {
                                return TextFieldState.this.getLayoutResult();
                            }
                        }).then(cursor2222).then(drawBehind2222), textStyle52222).then(onGloballyPositioned3222).then(modifier72222);
                        final TextFieldSelectionManager textFieldSelectionManager22222 = textFieldSelectionManager2222;
                        final TextFieldState textFieldState3 = textFieldState2222;
                        final boolean z19 = z7;
                        final boolean z20 = z182222;
                        final Function1<? super TextLayoutResult, Unit> function19 = function182222;
                        SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                            public final void invoke(Composer composer4, int i27) {
                                ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                                if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                    final TextFieldState textFieldState4 = textFieldState3;
                                    final Function1<? super TextLayoutResult, Unit> function110 = function19;
                                    MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                            return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                        }

                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                            return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                        }

                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                            return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                        }

                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                        /* renamed from: measure-3p2s80s */
                                        public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                            Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                            Intrinsics.checkNotNullParameter(measurables, "measurables");
                                            TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                            TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                            LayoutDirection layoutDirection22222 = receiver.getLayoutDirection();
                                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                            Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection22222, layoutResult == null ? null : layoutResult.getValue());
                                            int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                            int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                            TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                            TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                            if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                                TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                                function110.invoke(component3);
                                            }
                                            return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(Placeable.PlacementScope layout) {
                                                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }

                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                            Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                            Intrinsics.checkNotNullParameter(measurables, "measurables");
                                            TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                            return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                        }
                                    };
                                    composer4.startReplaceableGroup(1376089394);
                                    ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    ProvidableCompositionLocal<Density> localDensity3222 = CompositionLocalsKt.getLocalDensity();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume12 = composer4.consume(localDensity3222);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    Density density3222 = (Density) consume12;
                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection22222 = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume13 = composer4.consume(localLayoutDirection22222);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    LayoutDirection layoutDirection22222 = (LayoutDirection) consume13;
                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration22222 = CompositionLocalsKt.getLocalViewConfiguration();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume14 = composer4.consume(localViewConfiguration22222);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    ViewConfiguration viewConfiguration22222 = (ViewConfiguration) consume14;
                                    Function0<ComposeUiNode> constructor22222 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf22222 = LayoutKt.materializerOf(companion3);
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                        composer4.createNode(constructor22222);
                                    } else {
                                        composer4.useNode();
                                    }
                                    composer4.disableReusing();
                                    Composer m1115constructorimpl22222 = Updater.m1115constructorimpl(composer4);
                                    Updater.m1122setimpl(m1115constructorimpl22222, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m1122setimpl(m1115constructorimpl22222, density3222, ComposeUiNode.INSTANCE.getSetDensity());
                                    Updater.m1122setimpl(m1115constructorimpl22222, layoutDirection22222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                    Updater.m1122setimpl(m1115constructorimpl22222, viewConfiguration22222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                    composer4.enableReusing();
                                    boolean z21 = false;
                                    materializerOf22222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                    composer4.startReplaceableGroup(2058660585);
                                    composer4.startReplaceableGroup(1017239479);
                                    ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                    composer4.endReplaceableGroup();
                                    composer4.endReplaceableGroup();
                                    composer4.endNode();
                                    composer4.endReplaceableGroup();
                                    TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                    if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                        LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                        Intrinsics.checkNotNull(layoutCoordinates);
                                        if (layoutCoordinates.isAttached() && z19) {
                                            z21 = true;
                                        }
                                    }
                                    CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                    if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                        CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                        return;
                                    }
                                    return;
                                }
                                composer4.skipToGroupEnd();
                            }
                        }), composer3, 48, 0);
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            modifier5 = modifier6222;
            textStyle3 = textStyle2;
            function14 = function12;
            mutableInteractionSource4 = mutableInteractionSource72222;
            z8 = z4;
            keyboardActions3 = keyboardActions2;
            z9 = z5;
            visualTransformation3 = visualTransformation52222;
            i19 = i25222;
            z10 = z14222;
            imeOptions5 = imeOptions92222;
            function34 = function35222;
            brush3 = brush2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        if (i7 != 0) {
        }
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        i9 = i4 & 64;
        if (i9 != 0) {
        }
        if ((i2 & 29360128) == 0) {
        }
        i10 = i4 & 256;
        if (i10 != 0) {
        }
        i11 = i4 & 512;
        if (i11 != 0) {
        }
        if ((i3 & 14) == 0) {
        }
        i13 = i4 & 2048;
        if (i13 != 0) {
        }
        int i2322 = i12;
        i14 = i4 & 4096;
        if (i14 != 0) {
        }
        i15 = i4 & 8192;
        if (i15 == 0) {
        }
        i16 = i4 & 16384;
        if (i16 != 0) {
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
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if ((i4 & 128) != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if ((i4 & 1024) != 0) {
        }
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        if (i15 != 0) {
        }
        if (i16 != 0) {
        }
        textStyle2 = textStyle4;
        startRestartGroup.endDefaults();
        final RecomposeScope currentRecomposeScope2222 = ComposablesKt.getCurrentRecomposeScope(startRestartGroup, 0);
        final FocusRequester focusRequester2222 = new FocusRequester();
        startRestartGroup.startReplaceableGroup(-55013850);
        ComposerKt.sourceInformation(startRestartGroup, "187@10439L7");
        if (z6) {
        }
        textInputService = null;
        startRestartGroup.endReplaceableGroup();
        ProvidableCompositionLocal<Density> localDensity3222 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume22222 = startRestartGroup.consume(localDensity3222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        Density density3222 = (Density) consume22222;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function352222 = function33;
        ProvidableCompositionLocal<Font.ResourceLoader> localFontLoader2222 = CompositionLocalsKt.getLocalFontLoader();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume32222 = startRestartGroup.consume(localFontLoader2222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        Font.ResourceLoader resourceLoader2222 = (Font.ResourceLoader) consume32222;
        ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors2222 = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume42222 = startRestartGroup.consume(localTextSelectionColors2222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        long backgroundColor2222 = ((TextSelectionColors) consume42222).getBackgroundColor();
        ProvidableCompositionLocal<FocusManager> localFocusManager2222 = CompositionLocalsKt.getLocalFocusManager();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume52222 = startRestartGroup.consume(localFocusManager2222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        FocusManager focusManager2222 = (FocusManager) consume52222;
        final int i252222 = i18;
        Modifier modifier62222 = modifier3;
        final Orientation orientation2222 = (i18 == 1 || z4 || !imeOptions3.getSingleLine()) ? Orientation.Vertical : Orientation.Horizontal;
        Object[] objArr2222 = {orientation2222};
        Saver<TextFieldScrollerPosition, Object> saver2222 = TextFieldScrollerPosition.INSTANCE.getSaver();
        final boolean z142222 = z6;
        startRestartGroup.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(orientation2222);
        MutableInteractionSource mutableInteractionSource62222 = mutableInteractionSource2;
        rememberedValue = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue = (Function0) new Function0<TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextFieldScrollerPosition invoke() {
                return new TextFieldScrollerPosition(Orientation.this, 0.0f, 2, null);
            }
        };
        startRestartGroup.updateRememberedValue(rememberedValue);
        startRestartGroup.endReplaceableGroup();
        final TextFieldScrollerPosition textFieldScrollerPosition2222 = (TextFieldScrollerPosition) RememberSaveableKt.m1130rememberSaveable(objArr2222, (Saver) saver2222, (String) null, (Function0) rememberedValue, startRestartGroup, 72, 4);
        startRestartGroup.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
        changed2 = startRestartGroup.changed(value) | startRestartGroup.changed(visualTransformation2);
        rememberedValue2 = startRestartGroup.rememberedValue();
        if (changed2) {
        }
        TransformedText filter2222 = visualTransformation2.filter(value.getAnnotatedString());
        TextRange composition2222 = value.getComposition();
        imeOptions4 = imeOptions3;
        if (composition2222 == null) {
        }
        startRestartGroup.updateRememberedValue(rememberedValue2);
        startRestartGroup.endReplaceableGroup();
        final TransformedText transformedText22222 = (TransformedText) rememberedValue2;
        AnnotatedString text22222 = transformedText22222.getText();
        final OffsetMapping offsetMapping22222 = transformedText22222.getOffsetMapping();
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue3 = startRestartGroup.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        final TextFieldState textFieldState22222 = (TextFieldState) rememberedValue3;
        textFieldState22222.m663updateaKPrnQ(text22222, textStyle2, z4, density3222, resourceLoader2222, onValueChange, keyboardActions2, focusManager2222, backgroundColor2222);
        final Function1<? super TextFieldValue, Unit> function1522222 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onValueChangeWrapper$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (!Intrinsics.areEqual(it.getText(), TextFieldState.this.getTextDelegate().getText().getText())) {
                    TextFieldState.this.setHandleState(HandleState.None);
                }
                TextFieldState.this.getOnValueChange().invoke(it);
                currentRecomposeScope2222.invalidate();
            }
        };
        final Function1<? super ImeAction, Unit> function1622222 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onImeActionPerformedWrapper$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImeAction imeAction) {
                m582invokeKlQnJC8(imeAction.getValue());
                return Unit.INSTANCE;
            }

            /* renamed from: invoke-KlQnJC8, reason: not valid java name */
            public final void m582invokeKlQnJC8(int i26) {
                TextFieldState.this.getKeyboardActionRunner().m592runActionKlQnJC8(i26);
            }
        };
        textFieldState22222.getProcessor().reset(value, textFieldState22222.getInputSession());
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue4 = startRestartGroup.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        UndoManager undoManager222222 = (UndoManager) rememberedValue4;
        UndoManager.snapshotIfNeeded$default(undoManager222222, value, 0L, 2, null);
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue5 = startRestartGroup.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        final TextFieldSelectionManager textFieldSelectionManager22222 = (TextFieldSelectionManager) rememberedValue5;
        textFieldSelectionManager22222.setOffsetMapping$foundation_release(offsetMapping22222);
        textFieldSelectionManager22222.setVisualTransformation$foundation_release(visualTransformation2);
        textFieldSelectionManager22222.setOnValueChange$foundation_release(function1522222);
        textFieldSelectionManager22222.setState$foundation_release(textFieldState22222);
        textFieldSelectionManager22222.setValue$foundation_release(value);
        ProvidableCompositionLocal<ClipboardManager> localClipboardManager22222 = CompositionLocalsKt.getLocalClipboardManager();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume622222 = startRestartGroup.consume(localClipboardManager22222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        textFieldSelectionManager22222.setClipboardManager$foundation_release((ClipboardManager) consume622222);
        ProvidableCompositionLocal<TextToolbar> localTextToolbar22222 = CompositionLocalsKt.getLocalTextToolbar();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume722222 = startRestartGroup.consume(localTextToolbar22222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        textFieldSelectionManager22222.setTextToolbar((TextToolbar) consume722222);
        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback22222 = CompositionLocalsKt.getLocalHapticFeedback();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume822222 = startRestartGroup.consume(localHapticFeedback22222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        textFieldSelectionManager22222.setHapticFeedBack((HapticFeedback) consume822222);
        textFieldSelectionManager22222.setFocusRequester(focusRequester2222);
        textFieldSelectionManager22222.setEditable(!z5);
        final TextInputService textInputService222222 = textInputService;
        final ImeOptions imeOptions622222 = imeOptions4;
        Modifier textFieldFocusModifier22222 = TextFieldGestureModifiersKt.textFieldFocusModifier(Modifier.INSTANCE, z142222, focusRequester2222, mutableInteractionSource62222, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                invoke2(focusState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FocusState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (TextFieldState.this.getHasFocus() == it.isFocused()) {
                    return;
                }
                TextFieldState.this.setHasFocus(it.isFocused());
                TextInputService textInputService322222 = textInputService222222;
                if (textInputService322222 != null) {
                    CoreTextFieldKt.notifyTextInputServiceOnFocusChange(textInputService322222, TextFieldState.this, value, imeOptions622222, function1522222, function1622222, offsetMapping22222);
                }
                if (it.isFocused()) {
                    return;
                }
                TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager22222, null, 1, null);
            }
        });
        if (!TouchMode_androidKt.isInTouchMode()) {
        }
        final Modifier drawBehind22222 = DrawModifierKt.drawBehind(Modifier.INSTANCE, new Function1<DrawScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1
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
            public final void invoke2(DrawScope drawBehind222222) {
                Intrinsics.checkNotNullParameter(drawBehind222222, "$this$drawBehind");
                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                if (layoutResult == null) {
                    return;
                }
                TextFieldValue textFieldValue = value;
                OffsetMapping offsetMapping222222 = offsetMapping22222;
                TextFieldState textFieldState222222 = TextFieldState.this;
                TextFieldDelegate.INSTANCE.draw$foundation_release(drawBehind222222.getDrawContext().getCanvas(), textFieldValue, offsetMapping222222, layoutResult.getValue(), textFieldState222222.getSelectionPaint());
            }
        });
        final TextInputService textInputService322222 = textInputService;
        final Modifier onGloballyPositioned32222 = OnGloballyPositionedModifierKt.onGloballyPositioned(Modifier.INSTANCE, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                invoke2(layoutCoordinates);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LayoutCoordinates it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (TextInputService.this != null) {
                    textFieldState22222.setLayoutCoordinates(it);
                    if (textFieldState22222.getHandleState() == HandleState.Selection) {
                        if (textFieldState22222.getShowFloatingToolbar()) {
                            textFieldSelectionManager22222.showSelectionToolbar$foundation_release();
                        } else {
                            textFieldSelectionManager22222.hideSelectionToolbar$foundation_release();
                        }
                        textFieldState22222.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager22222, true));
                        textFieldState22222.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager22222, false));
                    }
                    TextLayoutResultProxy layoutResult = textFieldState22222.getLayoutResult();
                    if (layoutResult != null) {
                        TextFieldState textFieldState222222 = textFieldState22222;
                        TextFieldValue textFieldValue = value;
                        OffsetMapping offsetMapping222222 = offsetMapping22222;
                        TextInputSession inputSession = textFieldState222222.getInputSession();
                        if (inputSession != null) {
                            TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState222222.getTextDelegate(), layoutResult.getValue(), it, inputSession, textFieldState222222.getHasFocus(), offsetMapping222222);
                        }
                    }
                }
                TextLayoutResultProxy layoutResult2 = textFieldState22222.getLayoutResult();
                if (layoutResult2 == null) {
                    return;
                }
                layoutResult2.setInnerTextFieldCoordinates(it);
            }
        });
        final boolean z1622222 = visualTransformation2 instanceof PasswordVisualTransformation;
        final ImeOptions imeOptions722222 = imeOptions4;
        final boolean z1722222 = z5;
        Modifier semantics22222 = SemanticsModifierKt.semantics(Modifier.INSTANCE, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                invoke2(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SemanticsPropertyReceiver semantics222222) {
                Intrinsics.checkNotNullParameter(semantics222222, "$this$semantics");
                SemanticsPropertiesKt.m3078setImeAction4L7nppU(semantics222222, ImeOptions.this.getImeAction());
                SemanticsPropertiesKt.setEditableText(semantics222222, transformedText22222.getText());
                SemanticsPropertiesKt.m3081setTextSelectionRangeFDrldGo(semantics222222, value.getSelection());
                if (!z142222) {
                    SemanticsPropertiesKt.disabled(semantics222222);
                }
                if (z1622222) {
                    SemanticsPropertiesKt.password(semantics222222);
                }
                final TextFieldState textFieldState222222 = textFieldState22222;
                SemanticsPropertiesKt.getTextLayoutResult$default(semantics222222, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(List<TextLayoutResult> it) {
                        boolean z1822222;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (TextFieldState.this.getLayoutResult() != null) {
                            TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                            Intrinsics.checkNotNull(layoutResult);
                            it.add(layoutResult.getValue());
                            z1822222 = true;
                        } else {
                            z1822222 = false;
                        }
                        return Boolean.valueOf(z1822222);
                    }
                }, 1, null);
                final Function1<? super TextFieldValue, Unit> function1722222 = function1522222;
                SemanticsPropertiesKt.setText$default(semantics222222, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(AnnotatedString it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        function1722222.invoke(new TextFieldValue(it.getText(), TextRangeKt.TextRange(it.getText().length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                        return true;
                    }
                }, 1, null);
                final OffsetMapping offsetMapping222222 = offsetMapping22222;
                final boolean z1822222 = z142222;
                final TextFieldValue textFieldValue = value;
                final TextFieldSelectionManager textFieldSelectionManager222222 = textFieldSelectionManager22222;
                final Function1<? super TextFieldValue, Unit> function1822222 = function1522222;
                SemanticsPropertiesKt.setSelection$default(semantics222222, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                        return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
                    }

                    public final Boolean invoke(int i26, int i27, boolean z19) {
                        if (!z19) {
                            i26 = OffsetMapping.this.transformedToOriginal(i26);
                        }
                        if (!z19) {
                            i27 = OffsetMapping.this.transformedToOriginal(i27);
                        }
                        boolean z20 = false;
                        if (z1822222 && (i26 != TextRange.m3160getStartimpl(textFieldValue.getSelection()) || i27 != TextRange.m3155getEndimpl(textFieldValue.getSelection()))) {
                            if (RangesKt.coerceAtMost(i26, i27) >= 0 && RangesKt.coerceAtLeast(i26, i27) <= textFieldValue.getAnnotatedString().length()) {
                                if (z19 || i26 == i27) {
                                    textFieldSelectionManager222222.exitSelectionMode$foundation_release();
                                } else {
                                    textFieldSelectionManager222222.enterSelectionMode$foundation_release();
                                }
                                function1822222.invoke(new TextFieldValue(textFieldValue.getAnnotatedString(), TextRangeKt.TextRange(i26, i27), (TextRange) null, 4, (DefaultConstructorMarker) null));
                                z20 = true;
                            } else {
                                textFieldSelectionManager222222.exitSelectionMode$foundation_release();
                            }
                        }
                        return Boolean.valueOf(z20);
                    }
                }, 1, null);
                final TextFieldState textFieldState3 = textFieldState22222;
                final FocusRequester focusRequester22222 = focusRequester2222;
                final boolean z19 = z1722222;
                SemanticsPropertiesKt.onClick$default(semantics222222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        CoreTextFieldKt.tapToFocus(TextFieldState.this, focusRequester22222, !z19);
                        return true;
                    }
                }, 1, null);
                final TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager22222;
                SemanticsPropertiesKt.onLongClick$default(semantics222222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.5
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        TextFieldSelectionManager.this.enterSelectionMode$foundation_release();
                        return true;
                    }
                }, 1, null);
                if (!TextRange.m3154getCollapsedimpl(value.getSelection()) && !z1622222) {
                    final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager22222;
                    SemanticsPropertiesKt.copyText$default(semantics222222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.6
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                            return true;
                        }
                    }, 1, null);
                    if (z142222 && !z1722222) {
                        final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager22222;
                        SemanticsPropertiesKt.cutText$default(semantics222222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.7
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                TextFieldSelectionManager.this.cut$foundation_release();
                                return true;
                            }
                        }, 1, null);
                    }
                }
                if (!z142222 || z1722222) {
                    return;
                }
                final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager22222;
                SemanticsPropertiesKt.pasteText$default(semantics222222, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1.8
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        TextFieldSelectionManager.this.paste$foundation_release();
                        return true;
                    }
                }, 1, null);
            }
        });
        final Modifier cursor22222 = TextFieldCursorKt.cursor(Modifier.INSTANCE, textFieldState22222, value, offsetMapping22222, brush2, (z142222 || z5) ? false : true);
        EffectsKt.DisposableEffect(textFieldSelectionManager22222, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final TextFieldSelectionManager textFieldSelectionManager222222 = TextFieldSelectionManager.this;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                        TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                    }
                };
            }
        }, startRestartGroup, 8);
        final TextInputService textInputService422222 = textInputService;
        final ImeOptions imeOptions822222 = imeOptions4;
        final Function1<? super ImeAction, Unit> function1722222 = function13;
        EffectsKt.DisposableEffect(imeOptions4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                if (TextInputService.this != null && textFieldState22222.getHasFocus()) {
                    textFieldState22222.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(TextInputService.this, value, textFieldState22222.getProcessor(), imeOptions822222, function1522222, function1722222));
                }
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                    }
                };
            }
        }, startRestartGroup, i17 & 14);
        Modifier textFieldKeyInput22222 = TextFieldKeyInputKt.textFieldKeyInput(Modifier.INSTANCE, textFieldState22222, textFieldSelectionManager22222, value, !z5, i252222 != 1, offsetMapping22222, undoManager);
        MutableInteractionSource mutableInteractionSource722222 = mutableInteractionSource3;
        ImeOptions imeOptions922222 = imeOptions4;
        Modifier onGloballyPositioned222222 = OnGloballyPositionedModifierKt.onGloballyPositioned(previewKeyEventToDeselectOnBack(TextFieldScrollKt.textFieldScrollable(modifier62222, textFieldScrollerPosition2222, mutableInteractionSource722222, z142222).then(pointerHoverIcon$default).then(semantics22222).then(modifier4), textFieldState22222, textFieldSelectionManager22222).then(textFieldKeyInput22222), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                invoke2(layoutCoordinates);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LayoutCoordinates it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                if (layoutResult == null) {
                    return;
                }
                layoutResult.setDecorationBoxCoordinates(it);
            }
        });
        if (z142222) {
        }
        if (!z7) {
        }
        final Modifier modifier722222 = companion;
        startRestartGroup.startReplaceableGroup(-1990474327);
        ComposerKt.sourceInformation(startRestartGroup, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
        MeasurePolicy rememberBoxMeasurePolicy22222 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true, startRestartGroup, 48);
        startRestartGroup.startReplaceableGroup(1376089394);
        ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
        ProvidableCompositionLocal<Density> localDensity222222 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume922222 = startRestartGroup.consume(localDensity222222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        Density density222222 = (Density) consume922222;
        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection22222 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume1022222 = startRestartGroup.consume(localLayoutDirection22222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        LayoutDirection layoutDirection22222 = (LayoutDirection) consume1022222;
        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration22222 = CompositionLocalsKt.getLocalViewConfiguration();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume1122222 = startRestartGroup.consume(localViewConfiguration22222);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        ViewConfiguration viewConfiguration22222 = (ViewConfiguration) consume1122222;
        Function0<ComposeUiNode> constructor22222 = ComposeUiNode.INSTANCE.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf22222 = LayoutKt.materializerOf(onGloballyPositioned222222);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
        }
        startRestartGroup.startReusableNode();
        if (!startRestartGroup.getInserting()) {
        }
        startRestartGroup.disableReusing();
        Composer m1115constructorimpl22222 = Updater.m1115constructorimpl(startRestartGroup);
        Updater.m1122setimpl(m1115constructorimpl22222, rememberBoxMeasurePolicy22222, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m1122setimpl(m1115constructorimpl22222, density222222, ComposeUiNode.INSTANCE.getSetDensity());
        Updater.m1122setimpl(m1115constructorimpl22222, layoutDirection22222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
        Updater.m1122setimpl(m1115constructorimpl22222, viewConfiguration22222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
        startRestartGroup.enableReusing();
        materializerOf22222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        startRestartGroup.startReplaceableGroup(-1253629305);
        ComposerKt.sourceInformation(startRestartGroup, "C72@3384L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance22222 = BoxScopeInstance.INSTANCE;
        startRestartGroup.startReplaceableGroup(-1618010203);
        ComposerKt.sourceInformation(startRestartGroup, "C509@21867L3175:CoreTextField.kt#423gt5");
        final TextStyle textStyle522222 = textStyle2;
        final VisualTransformation visualTransformation422222 = visualTransformation2;
        composer2 = startRestartGroup;
        VisualTransformation visualTransformation522222 = visualTransformation2;
        final boolean z1822222 = z5;
        final Function1<? super TextLayoutResult, Unit> function1822222 = function12;
        function352222.invoke(ComposableLambdaKt.composableLambda(composer2, -819907593, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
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

            public final void invoke(Composer composer3, int i26) {
                ComposerKt.sourceInformation(composer3, "C526@22588L2444:CoreTextField.kt#423gt5");
                if (((i26 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                    Modifier maxLinesHeight = MaxLinesHeightModifierKt.maxLinesHeight(Modifier.INSTANCE, i252222, textStyle522222);
                    TextFieldScrollerPosition textFieldScrollerPosition22222 = textFieldScrollerPosition2222;
                    TextFieldValue textFieldValue = value;
                    VisualTransformation visualTransformation6 = visualTransformation422222;
                    final TextFieldState textFieldState222222 = textFieldState22222;
                    Modifier then = TextFieldSizeKt.textFieldMinSize(TextFieldScrollKt.textFieldScroll(maxLinesHeight, textFieldScrollerPosition22222, textFieldValue, visualTransformation6, new Function0<TextLayoutResultProxy>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$coreTextFieldModifier$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final TextLayoutResultProxy invoke() {
                            return TextFieldState.this.getLayoutResult();
                        }
                    }).then(cursor22222).then(drawBehind22222), textStyle522222).then(onGloballyPositioned32222).then(modifier722222);
                    final TextFieldSelectionManager textFieldSelectionManager222222 = textFieldSelectionManager22222;
                    final TextFieldState textFieldState3 = textFieldState22222;
                    final boolean z19 = z7;
                    final boolean z20 = z1822222;
                    final Function1<? super TextLayoutResult, Unit> function19 = function1822222;
                    SimpleLayoutKt.SimpleLayout(then, ComposableLambdaKt.composableLambda(composer3, -819904786, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1.1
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

                        public final void invoke(Composer composer4, int i27) {
                            ComposerKt.sourceInformation(composer4, "C527@22642L1772,564@24432L327,576@24960L40:CoreTextField.kt#423gt5");
                            if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                final TextFieldState textFieldState4 = textFieldState3;
                                final Function1<? super TextLayoutResult, Unit> function110 = function19;
                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.4.1.1.2
                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                        return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                    }

                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                        return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i28);
                                    }

                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i28) {
                                        return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i28);
                                    }

                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                    /* renamed from: measure-3p2s80s */
                                    public MeasureResult mo55measure3p2s80s(MeasureScope receiver, List<? extends Measurable> measurables, long j) {
                                        Intrinsics.checkNotNullParameter(receiver, "$receiver");
                                        Intrinsics.checkNotNullParameter(measurables, "measurables");
                                        TextFieldDelegate.Companion companion3 = TextFieldDelegate.INSTANCE;
                                        TextDelegate textDelegate = TextFieldState.this.getTextDelegate();
                                        LayoutDirection layoutDirection222222 = receiver.getLayoutDirection();
                                        TextLayoutResultProxy layoutResult = TextFieldState.this.getLayoutResult();
                                        Triple<Integer, Integer, TextLayoutResult> m640layout_EkL_Y$foundation_release = companion3.m640layout_EkL_Y$foundation_release(textDelegate, j, layoutDirection222222, layoutResult == null ? null : layoutResult.getValue());
                                        int intValue = m640layout_EkL_Y$foundation_release.component1().intValue();
                                        int intValue2 = m640layout_EkL_Y$foundation_release.component2().intValue();
                                        TextLayoutResult component3 = m640layout_EkL_Y$foundation_release.component3();
                                        TextLayoutResultProxy layoutResult2 = TextFieldState.this.getLayoutResult();
                                        if (!Intrinsics.areEqual(layoutResult2 != null ? layoutResult2.getValue() : null, component3)) {
                                            TextFieldState.this.setLayoutResult(new TextLayoutResultProxy(component3));
                                            function110.invoke(component3);
                                        }
                                        return receiver.layout(intValue, intValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(MathKt.roundToInt(component3.getLastBaseline())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1$1$2$measure$1
                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(Placeable.PlacementScope layout) {
                                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                invoke2(placementScope);
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }

                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> measurables, int i28) {
                                        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                                        Intrinsics.checkNotNullParameter(measurables, "measurables");
                                        TextFieldState.this.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                        return TextFieldState.this.getTextDelegate().getMaxIntrinsicWidth();
                                    }
                                };
                                composer4.startReplaceableGroup(1376089394);
                                ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                ProvidableCompositionLocal<Density> localDensity32222 = CompositionLocalsKt.getLocalDensity();
                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                Object consume12 = composer4.consume(localDensity32222);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                Density density32222 = (Density) consume12;
                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection222222 = CompositionLocalsKt.getLocalLayoutDirection();
                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                Object consume13 = composer4.consume(localLayoutDirection222222);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                LayoutDirection layoutDirection222222 = (LayoutDirection) consume13;
                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration222222 = CompositionLocalsKt.getLocalViewConfiguration();
                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                Object consume14 = composer4.consume(localViewConfiguration222222);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ViewConfiguration viewConfiguration222222 = (ViewConfiguration) consume14;
                                Function0<ComposeUiNode> constructor222222 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf222222 = LayoutKt.materializerOf(companion3);
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor222222);
                                } else {
                                    composer4.useNode();
                                }
                                composer4.disableReusing();
                                Composer m1115constructorimpl222222 = Updater.m1115constructorimpl(composer4);
                                Updater.m1122setimpl(m1115constructorimpl222222, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m1122setimpl(m1115constructorimpl222222, density32222, ComposeUiNode.INSTANCE.getSetDensity());
                                Updater.m1122setimpl(m1115constructorimpl222222, layoutDirection222222, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                Updater.m1122setimpl(m1115constructorimpl222222, viewConfiguration222222, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                composer4.enableReusing();
                                boolean z21 = false;
                                materializerOf222222.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                composer4.startReplaceableGroup(2058660585);
                                composer4.startReplaceableGroup(1017239479);
                                ComposerKt.sourceInformation(composer4, "C:CoreTextField.kt#423gt5");
                                composer4.endReplaceableGroup();
                                composer4.endReplaceableGroup();
                                composer4.endNode();
                                composer4.endReplaceableGroup();
                                TextFieldSelectionManager textFieldSelectionManager3 = TextFieldSelectionManager.this;
                                if (textFieldState3.getHandleState() == HandleState.Selection && textFieldState3.getLayoutCoordinates() != null) {
                                    LayoutCoordinates layoutCoordinates = textFieldState3.getLayoutCoordinates();
                                    Intrinsics.checkNotNull(layoutCoordinates);
                                    if (layoutCoordinates.isAttached() && z19) {
                                        z21 = true;
                                    }
                                }
                                CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager3, z21, composer4, 8);
                                if (textFieldState3.getHandleState() == HandleState.Cursor && !z20 && z19) {
                                    CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer4, 8);
                                    return;
                                }
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }), composer3, 48, 0);
                    return;
                }
                composer3.skipToGroupEnd();
            }
        }), composer2, Integer.valueOf(((i17 >> 9) & 112) | 6));
        composer2.endReplaceableGroup();
        composer2.endReplaceableGroup();
        composer2.endReplaceableGroup();
        composer2.endNode();
        composer2.endReplaceableGroup();
        composer2.endReplaceableGroup();
        modifier5 = modifier62222;
        textStyle3 = textStyle2;
        function14 = function12;
        mutableInteractionSource4 = mutableInteractionSource722222;
        z8 = z4;
        keyboardActions3 = keyboardActions2;
        z9 = z5;
        visualTransformation3 = visualTransformation522222;
        i19 = i252222;
        z10 = z142222;
        imeOptions5 = imeOptions922222;
        function34 = function352222;
        brush3 = brush2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final Modifier previewKeyEventToDeselectOnBack(Modifier modifier, final TextFieldState textFieldState, final TextFieldSelectionManager textFieldSelectionManager) {
        return KeyInputModifierKt.onPreviewKeyEvent(modifier, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$previewKeyEventToDeselectOnBack$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return m584invokeZmokQxo(keyEvent.m2613unboximpl());
            }

            /* renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m584invokeZmokQxo(android.view.KeyEvent keyEvent) {
                boolean z;
                Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                if (TextFieldState.this.getHandleState() == HandleState.None || !KeyEventHelpers_androidKt.m589cancelsTextSelectionZmokQxo(keyEvent)) {
                    z = false;
                } else {
                    z = true;
                    TextFieldSelectionManager.m727deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tapToFocus(TextFieldState textFieldState, FocusRequester focusRequester, boolean z) {
        TextInputSession inputSession;
        if (!textFieldState.getHasFocus()) {
            focusRequester.requestFocus();
        } else {
            if (!z || (inputSession = textFieldState.getInputSession()) == null) {
                return;
            }
            inputSession.showSoftwareKeyboard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyTextInputServiceOnFocusChange(TextInputService textInputService, TextFieldState textFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, Function1<? super TextFieldValue, Unit> function1, Function1<? super ImeAction, Unit> function12, OffsetMapping offsetMapping) {
        TextLayoutResultProxy layoutResult;
        if (textFieldState.getHasFocus()) {
            TextInputSession onFocus$foundation_release = TextFieldDelegate.INSTANCE.onFocus$foundation_release(textInputService, textFieldValue, textFieldState.getProcessor(), imeOptions, function1, function12);
            LayoutCoordinates layoutCoordinates = textFieldState.getLayoutCoordinates();
            if (layoutCoordinates != null && (layoutResult = textFieldState.getLayoutResult()) != null) {
                TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, textFieldState.getTextDelegate(), layoutResult.getValue(), layoutCoordinates, onFocus$foundation_release, textFieldState.getHasFocus(), offsetMapping);
            }
            textFieldState.setInputSession(onFocus$foundation_release);
            return;
        }
        TextInputSession inputSession = textFieldState.getInputSession();
        if (inputSession != null) {
            TextFieldDelegate.INSTANCE.onBlur$foundation_release(inputSession, textFieldState.getProcessor(), function1);
        }
        textFieldState.setInputSession(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectionToolbarAndHandles(final TextFieldSelectionManager textFieldSelectionManager, final boolean z, Composer composer, final int i) {
        TextLayoutResultProxy layoutResult;
        Composer startRestartGroup = composer.startRestartGroup(-498401361);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectionToolbarAndHandles)825@34235L202:CoreTextField.kt#423gt5");
        if (z) {
            TextFieldState state = textFieldSelectionManager.getState();
            TextLayoutResult textLayoutResult = null;
            if (state != null && (layoutResult = state.getLayoutResult()) != null) {
                textLayoutResult = layoutResult.getValue();
            }
            if (textLayoutResult != null) {
                if (!TextRange.m3154getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().getSelection())) {
                    int originalToTransformed = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m3160getStartimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                    int originalToTransformed2 = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m3155getEndimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                    ResolvedTextDirection bidiRunDirection = textLayoutResult.getBidiRunDirection(originalToTransformed);
                    ResolvedTextDirection bidiRunDirection2 = textLayoutResult.getBidiRunDirection(Math.max(originalToTransformed2 - 1, 0));
                    startRestartGroup.startReplaceableGroup(-498400769);
                    ComposerKt.sourceInformation(startRestartGroup, "818@33912L203");
                    TextFieldState state2 = textFieldSelectionManager.getState();
                    if (state2 != null && state2.getShowSelectionHandleStart()) {
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, startRestartGroup, 518);
                    }
                    startRestartGroup.endReplaceableGroup();
                    TextFieldState state3 = textFieldSelectionManager.getState();
                    if (state3 != null && state3.getShowSelectionHandleEnd()) {
                        TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, startRestartGroup, 518);
                    }
                }
                TextFieldState state4 = textFieldSelectionManager.getState();
                if (state4 != null) {
                    if (textFieldSelectionManager.isTextChanged$foundation_release()) {
                        state4.setShowFloatingToolbar(false);
                    }
                    if (state4.getHasFocus()) {
                        if (state4.getShowFloatingToolbar()) {
                            textFieldSelectionManager.showSelectionToolbar$foundation_release();
                        } else {
                            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                        }
                    }
                }
            }
        } else {
            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$SelectionToolbarAndHandles$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                CoreTextFieldKt.SelectionToolbarAndHandles(TextFieldSelectionManager.this, z, composer2, i | 1);
            }
        });
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionManager manager, Composer composer, final int i) {
        TextLayoutResultProxy layoutResult;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Composer startRestartGroup = composer.startRestartGroup(-1260650262);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextFieldCursorHandle)851@35325L50,*856@35568L7,859@35661L238:CoreTextField.kt#423gt5");
        int originalToTransformed = manager.getOffsetMapping().originalToTransformed(TextRange.m3160getStartimpl(manager.getValue$foundation_release().getSelection()));
        startRestartGroup.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
        boolean changed = startRestartGroup.changed(manager);
        Object rememberedValue = startRestartGroup.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = manager.cursorDragObserver$foundation_release();
            startRestartGroup.updateRememberedValue(rememberedValue);
        }
        startRestartGroup.endReplaceableGroup();
        TextDragObserver textDragObserver = (TextDragObserver) rememberedValue;
        TextFieldState state = manager.getState();
        TextLayoutResult value = (state == null || (layoutResult = state.getLayoutResult()) == null) ? null : layoutResult.getValue();
        if (value != null) {
            Rect cursorRect = value.getCursorRect(RangesKt.coerceIn(originalToTransformed, 0, value.getLayoutInput().getText().length()));
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AndroidCursorHandle_androidKt.m570CursorHandleULxng0E(OffsetKt.Offset(cursorRect.getLeft() + (((Density) consume).mo326toPx0680j_4(TextFieldCursorKt.getDefaultCursorThickness()) / 2), cursorRect.getBottom()), SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, textDragObserver, new CoreTextFieldKt$TextFieldCursorHandle$1$1(textDragObserver, null)), null, startRestartGroup, 384);
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                CoreTextFieldKt.TextFieldCursorHandle(TextFieldSelectionManager.this, composer2, i | 1);
            }
        });
    }
}
