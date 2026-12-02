package androidx.compose.material;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutIdParentData;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: TextFieldImpl.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aH\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\"0*¢\u0006\u0002\b+H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b,\u0010-\u001añ\u0001\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002052\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\"072\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020&2\u0013\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010*¢\u0006\u0002\b+2\u0013\u0010<\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010*¢\u0006\u0002\b+2\u0013\u0010=\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010*¢\u0006\u0002\b+2\u0013\u0010>\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010*¢\u0006\u0002\b+2\u0006\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0001¢\u0006\u0002\u0010M\u001a\u0012\u0010N\u001a\u00020\u00012\b\u0010O\u001a\u0004\u0018\u00010PH\u0000\u001a\u0012\u0010Q\u001a\u00020\u00012\b\u0010O\u001a\u0004\u0018\u00010PH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0019\u0010\u0002\u001a\u00020\u0003X\u0080\u0004ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\"\u0013\u0010\u000b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0006\"\u0013\u0010\f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\r\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u0019\u0010\u0014\u001a\u00020\u0003X\u0080\u0004ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0015\u0010\u0005\"\u000e\u0010\u0016\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u0019\u0010\u0017\u001a\u00020\u0018X\u0080\u0004ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006R"}, d2 = {"AnimationDuration", "", "HorizontalIconPadding", "Landroidx/compose/ui/unit/Dp;", "getHorizontalIconPadding", "()F", "F", "IconDefaultSizeModifier", "Landroidx/compose/ui/Modifier;", "getIconDefaultSizeModifier", "()Landroidx/compose/ui/Modifier;", "IndicatorFocusedWidth", "IndicatorUnfocusedWidth", "LabelId", "", "LeadingId", "PlaceholderAnimationDelayOrDuration", "PlaceholderAnimationDuration", "PlaceholderId", "TextFieldId", "TextFieldPadding", "getTextFieldPadding", "TrailingId", "ZeroConstraints", "Landroidx/compose/ui/unit/Constraints;", "getZeroConstraints", "()J", "J", "layoutId", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getLayoutId", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "Decoration", "", "contentColor", "Landroidx/compose/ui/graphics/Color;", "typography", "Landroidx/compose/ui/text/TextStyle;", "contentAlpha", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Decoration-euL9pac", "(JLandroidx/compose/ui/text/TextStyle;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TextFieldImpl", "type", "Landroidx/compose/material/TextFieldType;", "enabled", "", "readOnly", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "singleLine", "textStyle", "label", "placeholder", "leading", "trailing", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "maxLines", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "(Landroidx/compose/material/TextFieldType;ZZLandroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/runtime/Composer;III)V", "heightOrZero", "placeable", "Landroidx/compose/ui/layout/Placeable;", "widthOrZero", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldImplKt {
    public static final int AnimationDuration = 150;
    private static final Modifier IconDefaultSizeModifier;
    public static final String LabelId = "Label";
    public static final String LeadingId = "Leading";
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;
    public static final String PlaceholderId = "Hint";
    public static final String TextFieldId = "TextField";
    public static final String TrailingId = "Trailing";
    private static final long ZeroConstraints = ConstraintsKt.Constraints(0, 0, 0, 0);
    private static final float IndicatorUnfocusedWidth = Dp.m3412constructorimpl(1);
    private static final float IndicatorFocusedWidth = Dp.m3412constructorimpl(2);
    private static final float TextFieldPadding = Dp.m3412constructorimpl(16);
    private static final float HorizontalIconPadding = Dp.m3412constructorimpl(12);

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0421, code lost:
    
        if (androidx.compose.ui.graphics.Color.m1470equalsimpl0(r0.getColor(), androidx.compose.ui.graphics.Color.INSTANCE.m1505getUnspecified0d7_KjU()) != false) goto L254;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0324  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextFieldImpl(final TextFieldType type, final boolean z, final boolean z2, final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, final Modifier modifier, final boolean z3, final TextStyle textStyle, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final boolean z4, final VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, int i, final MutableInteractionSource interactionSource, final Shape shape, final TextFieldColors colors, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        final int i7;
        int i8;
        KeyboardOptions keyboardOptions2;
        int i9;
        int i10;
        int i11;
        TextFieldColors textFieldColors;
        int i12;
        int i13;
        KeyboardOptions keyboardOptions3;
        long color;
        boolean booleanValue;
        boolean changed;
        Object rememberedValue;
        InputPhase inputPhase;
        TextStyle subtitle1;
        Function3<InputPhase, Composer, Integer, Color> function3;
        final boolean z5;
        Function3<InputPhase, Composer, Integer, Color> function32;
        long color2;
        final KeyboardOptions keyboardOptions4;
        Composer composer2;
        final int i14;
        ScopeUpdateScope endRestartGroup;
        int i15;
        int i16;
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(visualTransformation, "visualTransformation");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Composer startRestartGroup = composer.startRestartGroup(571807088);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextFieldImpl)P(17,1,12,18,10,9,14,15,6,11,7,16,3,19,5,4,8,2,13)91@3545L25,92@3603L120,111@4307L10,*123@4929L10,124@5023L22,118@4642L5425:TextFieldImpl.kt#jmzs0o");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (startRestartGroup.changed(type) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 112) == 0) {
            i5 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i2 & 896) == 0) {
            i5 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i4 & 8) == 0) {
                i5 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i5 |= startRestartGroup.changed(value) ? 2048 : 1024;
            }
            int i19 = 8192;
            if ((i4 & 16) == 0) {
                i5 |= CpioConstants.C_ISBLK;
            } else if ((57344 & i2) == 0) {
                i5 |= startRestartGroup.changed(onValueChange) ? 16384 : 8192;
            }
            if ((i4 & 32) == 0) {
                i6 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else {
                if ((458752 & i2) == 0) {
                    i6 = startRestartGroup.changed(modifier) ? 131072 : 65536;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((3670016 & i2) == 0) {
                    i5 |= startRestartGroup.changed(z3) ? 1048576 : 524288;
                    if ((i4 & 128) != 0) {
                        i18 = (29360128 & i2) == 0 ? startRestartGroup.changed(textStyle) ? 8388608 : 4194304 : 12582912;
                        if ((i4 & 256) == 0) {
                            i17 = (234881024 & i2) == 0 ? startRestartGroup.changed(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432 : 100663296;
                            if ((i4 & 512) == 0) {
                                i5 |= LZMA2Options.DICT_SIZE_MAX;
                            } else if ((1879048192 & i2) == 0) {
                                i5 |= startRestartGroup.changed(function22) ? 536870912 : 268435456;
                                i7 = i5;
                                if ((i4 & 1024) != 0) {
                                    i8 = i3 | 6;
                                } else if ((i3 & 14) == 0) {
                                    i8 = i3 | (startRestartGroup.changed(function23) ? 4 : 2);
                                } else {
                                    i8 = i3;
                                }
                                if ((i4 & 2048) != 0) {
                                    i8 |= 48;
                                } else if ((i3 & 112) == 0) {
                                    i8 |= startRestartGroup.changed(function24) ? 32 : 16;
                                }
                                int i20 = i8;
                                if ((i4 & 4096) != 0) {
                                    i20 |= 384;
                                } else if ((i3 & 896) == 0) {
                                    i20 |= startRestartGroup.changed(z4) ? 256 : 128;
                                    if ((i4 & 8192) == 0) {
                                        i20 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                                    } else if ((i3 & 7168) == 0) {
                                        i20 |= startRestartGroup.changed(visualTransformation) ? 2048 : 1024;
                                    }
                                    if ((57344 & i3) != 0) {
                                        if ((i4 & 16384) == 0) {
                                            keyboardOptions2 = keyboardOptions;
                                            if (startRestartGroup.changed(keyboardOptions2)) {
                                                i19 = 16384;
                                            }
                                        } else {
                                            keyboardOptions2 = keyboardOptions;
                                        }
                                        i20 |= i19;
                                    } else {
                                        keyboardOptions2 = keyboardOptions;
                                    }
                                    if ((i4 & 32768) == 0) {
                                        i9 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else {
                                        if ((i3 & Opcodes.ASM7) == 0) {
                                            i9 = startRestartGroup.changed(keyboardActions) ? 131072 : 65536;
                                        }
                                        i10 = i4 & 65536;
                                        if (i10 != 0) {
                                            i20 |= 1572864;
                                            i11 = i;
                                        } else {
                                            i11 = i;
                                            if ((i3 & 3670016) == 0) {
                                                i20 |= startRestartGroup.changed(i11) ? 1048576 : 524288;
                                            }
                                        }
                                        if ((i4 & 131072) == 0) {
                                            i16 = (i3 & 29360128) == 0 ? startRestartGroup.changed(interactionSource) ? 8388608 : 4194304 : 12582912;
                                            if ((i4 & 262144) != 0) {
                                                i15 = (i3 & 234881024) == 0 ? startRestartGroup.changed(shape) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432 : 100663296;
                                                if ((i4 & 524288) != 0) {
                                                    i20 |= LZMA2Options.DICT_SIZE_MAX;
                                                    textFieldColors = colors;
                                                } else {
                                                    textFieldColors = colors;
                                                    if ((i3 & 1879048192) == 0) {
                                                        i20 |= startRestartGroup.changed(textFieldColors) ? 536870912 : 268435456;
                                                    }
                                                }
                                                if (((i7 & 1533916891) ^ 306783378) == 0 || ((i20 & 1533916891) ^ 306783378) != 0 || !startRestartGroup.getSkipping()) {
                                                    startRestartGroup.startDefaults();
                                                    if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                                        if ((i4 & 16384) != 0) {
                                                            i20 &= -57345;
                                                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                                        }
                                                        if (i10 != 0) {
                                                            i12 = i20;
                                                            i13 = Integer.MAX_VALUE;
                                                            keyboardOptions3 = keyboardOptions2;
                                                            startRestartGroup.endDefaults();
                                                            startRestartGroup.startReplaceableGroup(571807912);
                                                            ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                                            color = textStyle.getColor();
                                                            if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                                                color = textFieldColors.textColor(z, startRestartGroup, ((i7 >> 3) & 14) | ((i12 >> 24) & 112)).getValue().m1479unboximpl();
                                                            }
                                                            startRestartGroup.endReplaceableGroup();
                                                            final TextStyle merge = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                                            booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                                            AnnotatedString annotatedString = value.getAnnotatedString();
                                                            startRestartGroup.startReplaceableGroup(-3686552);
                                                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                            changed = startRestartGroup.changed(annotatedString) | startRestartGroup.changed(visualTransformation);
                                                            rememberedValue = startRestartGroup.rememberedValue();
                                                            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                                rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                                                startRestartGroup.updateRememberedValue(rememberedValue);
                                                            }
                                                            startRestartGroup.endReplaceableGroup();
                                                            final AnnotatedString text = ((TransformedText) rememberedValue).getText();
                                                            if (!booleanValue) {
                                                                inputPhase = InputPhase.Focused;
                                                            } else {
                                                                inputPhase = text.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
                                                            }
                                                            InputPhase inputPhase2 = inputPhase;
                                                            final int i21 = i12;
                                                            Function3<InputPhase, Composer, Integer, Color> function33 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(3);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function3
                                                                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                                                    return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                                                }

                                                                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                                                public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i22) {
                                                                    Intrinsics.checkNotNullParameter(it, "it");
                                                                    composer3.startReplaceableGroup(-1061048422);
                                                                    ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                                                    TextFieldColors textFieldColors2 = TextFieldColors.this;
                                                                    boolean z6 = z;
                                                                    boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                                                    int i23 = (i7 >> 3) & 14;
                                                                    int i24 = i21;
                                                                    long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i23 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                                                    composer3.endReplaceableGroup();
                                                                    return m1479unboximpl;
                                                                }
                                                            };
                                                            Typography typography = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                                            subtitle1 = typography.getSubtitle1();
                                                            TextStyle caption = typography.getCaption();
                                                            if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                                                function3 = function33;
                                                            } else {
                                                                function3 = function33;
                                                            }
                                                            if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU()) || !Color.m1470equalsimpl0(caption.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                                                z5 = false;
                                                                TextFieldTransitionScope textFieldTransitionScope = TextFieldTransitionScope.INSTANCE;
                                                                startRestartGroup.startReplaceableGroup(571809256);
                                                                ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                                                long color3 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                                                if (z5 || color3 != Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                                                    function32 = function3;
                                                                } else {
                                                                    function32 = function3;
                                                                    color3 = function32.invoke(inputPhase2, startRestartGroup, 0).m1479unboximpl();
                                                                }
                                                                long j = color3;
                                                                startRestartGroup.endReplaceableGroup();
                                                                color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                                                if (z5 && color2 == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                                                    color2 = function32.invoke(inputPhase2, startRestartGroup, 0).m1479unboximpl();
                                                                }
                                                                Function3<InputPhase, Composer, Integer, Color> function34 = function32;
                                                                final int i22 = i12;
                                                                keyboardOptions4 = keyboardOptions3;
                                                                final int i23 = i13;
                                                                composer2 = startRestartGroup;
                                                                textFieldTransitionScope.m1075TransitionDTcfvLk(inputPhase2, j, color2, function34, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                                                    /* compiled from: TextFieldImpl.kt */
                                                                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                                                    /* loaded from: classes.dex */
                                                                    public /* synthetic */ class WhenMappings {
                                                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                                        static {
                                                                            int[] iArr = new int[TextFieldType.values().length];
                                                                            iArr[TextFieldType.Filled.ordinal()] = 1;
                                                                            iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                                            $EnumSwitchMapping$0 = iArr;
                                                                        }
                                                                    }

                                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    {
                                                                        super(7);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function7
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                                                        m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                                                    public final void m1057invokeh1eTWw(final float f, final long j2, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                                                        int i25;
                                                                        ComposableLambda composableLambdaInstance;
                                                                        ComposableLambda composableLambda;
                                                                        long m1479unboximpl;
                                                                        long m1479unboximpl2;
                                                                        ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                                                        if ((i24 & 14) == 0) {
                                                                            i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                                                        } else {
                                                                            i25 = i24;
                                                                        }
                                                                        if ((i24 & 112) == 0) {
                                                                            i25 |= composer3.changed(j2) ? 32 : 16;
                                                                        }
                                                                        if ((i24 & 896) == 0) {
                                                                            i25 |= composer3.changed(j3) ? 256 : 128;
                                                                        }
                                                                        if ((i24 & 7168) == 0) {
                                                                            i25 |= composer3.changed(f2) ? 2048 : 1024;
                                                                        }
                                                                        if ((i24 & 57344) == 0) {
                                                                            i25 |= composer3.changed(f3) ? 16384 : 8192;
                                                                        }
                                                                        final int i26 = i25;
                                                                        if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                                            final Function2<Composer, Integer, Unit> function25 = function2;
                                                                            if (function25 == null) {
                                                                                composableLambdaInstance = null;
                                                                            } else {
                                                                                final boolean z6 = z5;
                                                                                composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                                                    public final void invoke(Composer composer4, int i27) {
                                                                                        TextStyle textStyle2;
                                                                                        TextStyle m3169copyHL5avdY;
                                                                                        ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                                                        if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                                            TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                                            boolean z7 = z6;
                                                                                            long j4 = j2;
                                                                                            if (z7) {
                                                                                                m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                                                textStyle2 = m3169copyHL5avdY;
                                                                                            } else {
                                                                                                textStyle2 = lerp;
                                                                                            }
                                                                                            TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                                            return;
                                                                                        }
                                                                                        composer4.skipToGroupEnd();
                                                                                    }
                                                                                });
                                                                            }
                                                                            if (function22 == null || text.length() != 0) {
                                                                                composableLambda = null;
                                                                            } else {
                                                                                final TextFieldColors textFieldColors2 = colors;
                                                                                final boolean z7 = z;
                                                                                final int i27 = i7;
                                                                                final int i28 = i22;
                                                                                final Function2<Composer, Integer, Unit> function26 = function22;
                                                                                composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                                    {
                                                                                        super(3);
                                                                                    }

                                                                                    @Override // kotlin.jvm.functions.Function3
                                                                                    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                                                        invoke(modifier2, composer4, num.intValue());
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                                                        Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                                                        ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                                                        if ((i29 & 14) == 0) {
                                                                                            i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                                                        }
                                                                                        if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                                            Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                                            TextFieldColors textFieldColors3 = textFieldColors2;
                                                                                            boolean z8 = z7;
                                                                                            int i30 = i27;
                                                                                            int i31 = i28;
                                                                                            Function2<Composer, Integer, Unit> function27 = function26;
                                                                                            composer4.startReplaceableGroup(-1990474327);
                                                                                            ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                                            MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                                            composer4.startReplaceableGroup(1376089394);
                                                                                            ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                            Object consume = composer4.consume(localDensity);
                                                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                            Density density = (Density) consume;
                                                                                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                            Object consume2 = composer4.consume(localLayoutDirection);
                                                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                            LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                            Object consume3 = composer4.consume(localViewConfiguration);
                                                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                            ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                                                                ComposablesKt.invalidApplier();
                                                                                            }
                                                                                            composer4.startReusableNode();
                                                                                            if (composer4.getInserting()) {
                                                                                                composer4.createNode(constructor);
                                                                                            } else {
                                                                                                composer4.useNode();
                                                                                            }
                                                                                            composer4.disableReusing();
                                                                                            Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                                            Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                                            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                                            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                                            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                                            composer4.enableReusing();
                                                                                            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                                            composer4.startReplaceableGroup(2058660585);
                                                                                            composer4.startReplaceableGroup(-1253629305);
                                                                                            ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                                            composer4.startReplaceableGroup(-416783238);
                                                                                            ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                                            TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                                            composer4.endReplaceableGroup();
                                                                                            composer4.endReplaceableGroup();
                                                                                            composer4.endReplaceableGroup();
                                                                                            composer4.endNode();
                                                                                            composer4.endReplaceableGroup();
                                                                                            composer4.endReplaceableGroup();
                                                                                            return;
                                                                                        }
                                                                                        composer4.skipToGroupEnd();
                                                                                    }
                                                                                });
                                                                            }
                                                                            final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                                            Modifier modifier2 = modifier;
                                                                            Object valueOf = Boolean.valueOf(z4);
                                                                            final boolean z8 = z4;
                                                                            composer3.startReplaceableGroup(-3686552);
                                                                            ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                                            boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                                            Object rememberedValue2 = composer3.rememberedValue();
                                                                            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                                                rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                    {
                                                                                        super(1);
                                                                                    }

                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                                        invoke2(semanticsPropertyReceiver);
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                    public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                                                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                                                        if (z8) {
                                                                                            SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                                                        }
                                                                                    }
                                                                                };
                                                                                composer3.updateRememberedValue(rememberedValue2);
                                                                            }
                                                                            composer3.endReplaceableGroup();
                                                                            Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                                            if (colors instanceof TextFieldColorsWithIcons) {
                                                                                composer3.startReplaceableGroup(-1061045592);
                                                                                ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                                                TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                                                boolean z9 = z;
                                                                                boolean z10 = z4;
                                                                                MutableInteractionSource mutableInteractionSource = interactionSource;
                                                                                int i29 = (i7 >> 3) & 14;
                                                                                int i30 = i22;
                                                                                m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                                                composer3.endReplaceableGroup();
                                                                            } else {
                                                                                composer3.startReplaceableGroup(-1061045496);
                                                                                ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                                                TextFieldColors textFieldColors3 = colors;
                                                                                boolean z11 = z;
                                                                                boolean z12 = z4;
                                                                                int i31 = (i7 >> 3) & 14;
                                                                                int i32 = i22;
                                                                                m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                                                composer3.endReplaceableGroup();
                                                                            }
                                                                            long j4 = m1479unboximpl;
                                                                            if (colors instanceof TextFieldColorsWithIcons) {
                                                                                composer3.startReplaceableGroup(-1061045351);
                                                                                ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                                                TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                                                boolean z13 = z;
                                                                                boolean z14 = z4;
                                                                                MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                                                int i33 = (i7 >> 3) & 14;
                                                                                int i34 = i22;
                                                                                m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                                                composer3.endReplaceableGroup();
                                                                            } else {
                                                                                composer3.startReplaceableGroup(-1061045254);
                                                                                ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                                                TextFieldColors textFieldColors4 = colors;
                                                                                boolean z15 = z;
                                                                                boolean z16 = z4;
                                                                                int i35 = (i7 >> 3) & 14;
                                                                                int i36 = i22;
                                                                                m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                                                composer3.endReplaceableGroup();
                                                                            }
                                                                            long j5 = m1479unboximpl2;
                                                                            int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                                            if (i37 == 1) {
                                                                                composer3.startReplaceableGroup(-1061045122);
                                                                                ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                                                TextFieldValue textFieldValue = value;
                                                                                Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                                                boolean z17 = z;
                                                                                boolean z18 = z2;
                                                                                KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                                                KeyboardActions keyboardActions2 = keyboardActions;
                                                                                TextStyle textStyle2 = merge;
                                                                                boolean z19 = z3;
                                                                                int i38 = i23;
                                                                                VisualTransformation visualTransformation2 = visualTransformation;
                                                                                MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                                                Function2<Composer, Integer, Unit> function27 = function23;
                                                                                Function2<Composer, Integer, Unit> function28 = function24;
                                                                                TextFieldColors textFieldColors5 = colors;
                                                                                boolean z20 = z4;
                                                                                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                                                int i39 = (i7 >> 3) & 14;
                                                                                int i40 = i22;
                                                                                long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                                                long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22 >> 24) & 112)).getValue().m1479unboximpl();
                                                                                TextFieldColors textFieldColors6 = colors;
                                                                                boolean z21 = z4;
                                                                                int i41 = i22;
                                                                                long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                                                Shape shape2 = shape;
                                                                                int i42 = i7;
                                                                                int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i22 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                                int i44 = i22;
                                                                                TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                                                composer3.endReplaceableGroup();
                                                                                Unit unit = Unit.INSTANCE;
                                                                                return;
                                                                            }
                                                                            if (i37 == 2) {
                                                                                composer3.startReplaceableGroup(-1061043715);
                                                                                ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                                                TextFieldColors textFieldColors7 = colors;
                                                                                boolean z22 = z;
                                                                                boolean z23 = z4;
                                                                                MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                                                int i45 = (i7 >> 3) & 14;
                                                                                int i46 = i22;
                                                                                long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                                                long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22 >> 24) & 112)).getValue().m1479unboximpl();
                                                                                TextFieldColors textFieldColors8 = colors;
                                                                                boolean z24 = z4;
                                                                                int i47 = i22;
                                                                                long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                                                TextFieldValue textFieldValue2 = value;
                                                                                Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                                                boolean z25 = z;
                                                                                boolean z26 = z2;
                                                                                KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                                                KeyboardActions keyboardActions3 = keyboardActions;
                                                                                TextStyle textStyle3 = merge;
                                                                                boolean z27 = z3;
                                                                                int i48 = i23;
                                                                                VisualTransformation visualTransformation3 = visualTransformation;
                                                                                MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                                                Function2<Composer, Integer, Unit> function29 = function23;
                                                                                Function2<Composer, Integer, Unit> function210 = function24;
                                                                                Shape shape3 = shape;
                                                                                int i49 = i7;
                                                                                int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i22 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                                int i51 = i22;
                                                                                OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                                                composer3.endReplaceableGroup();
                                                                                Unit unit2 = Unit.INSTANCE;
                                                                                return;
                                                                            }
                                                                            composer3.startReplaceableGroup(-1061042329);
                                                                            composer3.endReplaceableGroup();
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            return;
                                                                        }
                                                                        composer3.skipToGroupEnd();
                                                                    }
                                                                }), composer2, 1769472);
                                                                i14 = i13;
                                                            }
                                                            z5 = true;
                                                            TextFieldTransitionScope textFieldTransitionScope2 = TextFieldTransitionScope.INSTANCE;
                                                            startRestartGroup.startReplaceableGroup(571809256);
                                                            ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                                            long color32 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                                            if (z5) {
                                                            }
                                                            function32 = function3;
                                                            long j2 = color32;
                                                            startRestartGroup.endReplaceableGroup();
                                                            color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                                            if (z5) {
                                                                color2 = function32.invoke(inputPhase2, startRestartGroup, 0).m1479unboximpl();
                                                            }
                                                            Function3<InputPhase, Composer, Integer, Color> function342 = function32;
                                                            final int i222 = i12;
                                                            keyboardOptions4 = keyboardOptions3;
                                                            final int i232 = i13;
                                                            composer2 = startRestartGroup;
                                                            textFieldTransitionScope2.m1075TransitionDTcfvLk(inputPhase2, j2, color2, function342, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                                                /* compiled from: TextFieldImpl.kt */
                                                                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                                                /* loaded from: classes.dex */
                                                                public /* synthetic */ class WhenMappings {
                                                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                                    static {
                                                                        int[] iArr = new int[TextFieldType.values().length];
                                                                        iArr[TextFieldType.Filled.ordinal()] = 1;
                                                                        iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                                        $EnumSwitchMapping$0 = iArr;
                                                                    }
                                                                }

                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                {
                                                                    super(7);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function7
                                                                public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                                                    m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                                                public final void m1057invokeh1eTWw(final float f, final long j22, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                                                    int i25;
                                                                    ComposableLambda composableLambdaInstance;
                                                                    ComposableLambda composableLambda;
                                                                    long m1479unboximpl;
                                                                    long m1479unboximpl2;
                                                                    ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                                                    if ((i24 & 14) == 0) {
                                                                        i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                                                    } else {
                                                                        i25 = i24;
                                                                    }
                                                                    if ((i24 & 112) == 0) {
                                                                        i25 |= composer3.changed(j22) ? 32 : 16;
                                                                    }
                                                                    if ((i24 & 896) == 0) {
                                                                        i25 |= composer3.changed(j3) ? 256 : 128;
                                                                    }
                                                                    if ((i24 & 7168) == 0) {
                                                                        i25 |= composer3.changed(f2) ? 2048 : 1024;
                                                                    }
                                                                    if ((i24 & 57344) == 0) {
                                                                        i25 |= composer3.changed(f3) ? 16384 : 8192;
                                                                    }
                                                                    final int i26 = i25;
                                                                    if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                                        final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                                                        if (function25 == null) {
                                                                            composableLambdaInstance = null;
                                                                        } else {
                                                                            final boolean z6 = z5;
                                                                            composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                                                public final void invoke(Composer composer4, int i27) {
                                                                                    TextStyle textStyle2;
                                                                                    TextStyle m3169copyHL5avdY;
                                                                                    ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                                                    if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                                        TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                                        boolean z7 = z6;
                                                                                        long j4 = j22;
                                                                                        if (z7) {
                                                                                            m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                                            textStyle2 = m3169copyHL5avdY;
                                                                                        } else {
                                                                                            textStyle2 = lerp;
                                                                                        }
                                                                                        TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                                        return;
                                                                                    }
                                                                                    composer4.skipToGroupEnd();
                                                                                }
                                                                            });
                                                                        }
                                                                        if (function22 == null || text.length() != 0) {
                                                                            composableLambda = null;
                                                                        } else {
                                                                            final TextFieldColors textFieldColors2 = colors;
                                                                            final boolean z7 = z;
                                                                            final int i27 = i7;
                                                                            final int i28 = i222;
                                                                            final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                                            composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                {
                                                                                    super(3);
                                                                                }

                                                                                @Override // kotlin.jvm.functions.Function3
                                                                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                                                    invoke(modifier2, composer4, num.intValue());
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                                                    Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                                                    ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                                                    if ((i29 & 14) == 0) {
                                                                                        i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                                                    }
                                                                                    if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                                        Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                                        TextFieldColors textFieldColors3 = textFieldColors2;
                                                                                        boolean z8 = z7;
                                                                                        int i30 = i27;
                                                                                        int i31 = i28;
                                                                                        Function2<Composer, Integer, Unit> function27 = function26;
                                                                                        composer4.startReplaceableGroup(-1990474327);
                                                                                        ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                                        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                                        composer4.startReplaceableGroup(1376089394);
                                                                                        ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                        Object consume = composer4.consume(localDensity);
                                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                        Density density = (Density) consume;
                                                                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                        Object consume2 = composer4.consume(localLayoutDirection);
                                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                        LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                        Object consume3 = composer4.consume(localViewConfiguration);
                                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                                        if (!(composer4.getApplier() instanceof Applier)) {
                                                                                            ComposablesKt.invalidApplier();
                                                                                        }
                                                                                        composer4.startReusableNode();
                                                                                        if (composer4.getInserting()) {
                                                                                            composer4.createNode(constructor);
                                                                                        } else {
                                                                                            composer4.useNode();
                                                                                        }
                                                                                        composer4.disableReusing();
                                                                                        Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                                        Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                                        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                                        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                                        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                                        composer4.enableReusing();
                                                                                        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                                        composer4.startReplaceableGroup(2058660585);
                                                                                        composer4.startReplaceableGroup(-1253629305);
                                                                                        ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                                        composer4.startReplaceableGroup(-416783238);
                                                                                        ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                                        TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                                        composer4.endReplaceableGroup();
                                                                                        composer4.endReplaceableGroup();
                                                                                        composer4.endReplaceableGroup();
                                                                                        composer4.endNode();
                                                                                        composer4.endReplaceableGroup();
                                                                                        composer4.endReplaceableGroup();
                                                                                        return;
                                                                                    }
                                                                                    composer4.skipToGroupEnd();
                                                                                }
                                                                            });
                                                                        }
                                                                        final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                                        Modifier modifier2 = modifier;
                                                                        Object valueOf = Boolean.valueOf(z4);
                                                                        final boolean z8 = z4;
                                                                        composer3.startReplaceableGroup(-3686552);
                                                                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                                        boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                                        Object rememberedValue2 = composer3.rememberedValue();
                                                                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                                            rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                {
                                                                                    super(1);
                                                                                }

                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                                    invoke2(semanticsPropertyReceiver);
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                                                    if (z8) {
                                                                                        SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                                                    }
                                                                                }
                                                                            };
                                                                            composer3.updateRememberedValue(rememberedValue2);
                                                                        }
                                                                        composer3.endReplaceableGroup();
                                                                        Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                                        if (colors instanceof TextFieldColorsWithIcons) {
                                                                            composer3.startReplaceableGroup(-1061045592);
                                                                            ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                                            TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                                            boolean z9 = z;
                                                                            boolean z10 = z4;
                                                                            MutableInteractionSource mutableInteractionSource = interactionSource;
                                                                            int i29 = (i7 >> 3) & 14;
                                                                            int i30 = i222;
                                                                            m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                                            composer3.endReplaceableGroup();
                                                                        } else {
                                                                            composer3.startReplaceableGroup(-1061045496);
                                                                            ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                                            TextFieldColors textFieldColors3 = colors;
                                                                            boolean z11 = z;
                                                                            boolean z12 = z4;
                                                                            int i31 = (i7 >> 3) & 14;
                                                                            int i32 = i222;
                                                                            m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                                            composer3.endReplaceableGroup();
                                                                        }
                                                                        long j4 = m1479unboximpl;
                                                                        if (colors instanceof TextFieldColorsWithIcons) {
                                                                            composer3.startReplaceableGroup(-1061045351);
                                                                            ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                                            TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                                            boolean z13 = z;
                                                                            boolean z14 = z4;
                                                                            MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                                            int i33 = (i7 >> 3) & 14;
                                                                            int i34 = i222;
                                                                            m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                                            composer3.endReplaceableGroup();
                                                                        } else {
                                                                            composer3.startReplaceableGroup(-1061045254);
                                                                            ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                                            TextFieldColors textFieldColors4 = colors;
                                                                            boolean z15 = z;
                                                                            boolean z16 = z4;
                                                                            int i35 = (i7 >> 3) & 14;
                                                                            int i36 = i222;
                                                                            m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                                            composer3.endReplaceableGroup();
                                                                        }
                                                                        long j5 = m1479unboximpl2;
                                                                        int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                                        if (i37 == 1) {
                                                                            composer3.startReplaceableGroup(-1061045122);
                                                                            ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                                            TextFieldValue textFieldValue = value;
                                                                            Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                                            boolean z17 = z;
                                                                            boolean z18 = z2;
                                                                            KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                                            KeyboardActions keyboardActions2 = keyboardActions;
                                                                            TextStyle textStyle2 = merge;
                                                                            boolean z19 = z3;
                                                                            int i38 = i232;
                                                                            VisualTransformation visualTransformation2 = visualTransformation;
                                                                            MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                                            Function2<Composer, Integer, Unit> function27 = function23;
                                                                            Function2<Composer, Integer, Unit> function28 = function24;
                                                                            TextFieldColors textFieldColors5 = colors;
                                                                            boolean z20 = z4;
                                                                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                                            int i39 = (i7 >> 3) & 14;
                                                                            int i40 = i222;
                                                                            long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                                            long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222 >> 24) & 112)).getValue().m1479unboximpl();
                                                                            TextFieldColors textFieldColors6 = colors;
                                                                            boolean z21 = z4;
                                                                            int i41 = i222;
                                                                            long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                                            Shape shape2 = shape;
                                                                            int i42 = i7;
                                                                            int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                            int i44 = i222;
                                                                            TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                                            composer3.endReplaceableGroup();
                                                                            Unit unit = Unit.INSTANCE;
                                                                            return;
                                                                        }
                                                                        if (i37 == 2) {
                                                                            composer3.startReplaceableGroup(-1061043715);
                                                                            ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                                            TextFieldColors textFieldColors7 = colors;
                                                                            boolean z22 = z;
                                                                            boolean z23 = z4;
                                                                            MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                                            int i45 = (i7 >> 3) & 14;
                                                                            int i46 = i222;
                                                                            long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                                            long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222 >> 24) & 112)).getValue().m1479unboximpl();
                                                                            TextFieldColors textFieldColors8 = colors;
                                                                            boolean z24 = z4;
                                                                            int i47 = i222;
                                                                            long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                                            TextFieldValue textFieldValue2 = value;
                                                                            Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                                            boolean z25 = z;
                                                                            boolean z26 = z2;
                                                                            KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                                            KeyboardActions keyboardActions3 = keyboardActions;
                                                                            TextStyle textStyle3 = merge;
                                                                            boolean z27 = z3;
                                                                            int i48 = i232;
                                                                            VisualTransformation visualTransformation3 = visualTransformation;
                                                                            MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                                            Function2<Composer, Integer, Unit> function29 = function23;
                                                                            Function2<Composer, Integer, Unit> function210 = function24;
                                                                            Shape shape3 = shape;
                                                                            int i49 = i7;
                                                                            int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                            int i51 = i222;
                                                                            OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                                            composer3.endReplaceableGroup();
                                                                            Unit unit2 = Unit.INSTANCE;
                                                                            return;
                                                                        }
                                                                        composer3.startReplaceableGroup(-1061042329);
                                                                        composer3.endReplaceableGroup();
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        return;
                                                                    }
                                                                    composer3.skipToGroupEnd();
                                                                }
                                                            }), composer2, 1769472);
                                                            i14 = i13;
                                                        }
                                                    } else {
                                                        startRestartGroup.skipToGroupEnd();
                                                        if ((i4 & 16384) != 0) {
                                                            i20 &= -57345;
                                                        }
                                                    }
                                                    i13 = i11;
                                                    keyboardOptions3 = keyboardOptions2;
                                                    i12 = i20;
                                                    startRestartGroup.endDefaults();
                                                    startRestartGroup.startReplaceableGroup(571807912);
                                                    ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                                    color = textStyle.getColor();
                                                    if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                                    }
                                                    startRestartGroup.endReplaceableGroup();
                                                    final TextStyle merge2 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                                    booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                                    AnnotatedString annotatedString2 = value.getAnnotatedString();
                                                    startRestartGroup.startReplaceableGroup(-3686552);
                                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                    changed = startRestartGroup.changed(annotatedString2) | startRestartGroup.changed(visualTransformation);
                                                    rememberedValue = startRestartGroup.rememberedValue();
                                                    if (!changed) {
                                                    }
                                                    rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                                    startRestartGroup.endReplaceableGroup();
                                                    final AnnotatedString text2 = ((TransformedText) rememberedValue).getText();
                                                    if (!booleanValue) {
                                                    }
                                                    InputPhase inputPhase22 = inputPhase;
                                                    final int i212 = i12;
                                                    Function3<InputPhase, Composer, Integer, Color> function332 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                                            return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                                        }

                                                        /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                                        public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                                            Intrinsics.checkNotNullParameter(it, "it");
                                                            composer3.startReplaceableGroup(-1061048422);
                                                            ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                                            TextFieldColors textFieldColors2 = TextFieldColors.this;
                                                            boolean z6 = z;
                                                            boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                                            MutableInteractionSource mutableInteractionSource = interactionSource;
                                                            int i233 = (i7 >> 3) & 14;
                                                            int i24 = i212;
                                                            long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                                            composer3.endReplaceableGroup();
                                                            return m1479unboximpl;
                                                        }
                                                    };
                                                    Typography typography2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                                    subtitle1 = typography2.getSubtitle1();
                                                    TextStyle caption2 = typography2.getCaption();
                                                    if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                                    }
                                                    if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                                    }
                                                    z5 = false;
                                                    TextFieldTransitionScope textFieldTransitionScope22 = TextFieldTransitionScope.INSTANCE;
                                                    startRestartGroup.startReplaceableGroup(571809256);
                                                    ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                                    long color322 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                                    if (z5) {
                                                    }
                                                    function32 = function3;
                                                    long j22 = color322;
                                                    startRestartGroup.endReplaceableGroup();
                                                    color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                                    if (z5) {
                                                    }
                                                    Function3<InputPhase, Composer, Integer, Color> function3422 = function32;
                                                    final int i2222 = i12;
                                                    keyboardOptions4 = keyboardOptions3;
                                                    final int i2322 = i13;
                                                    composer2 = startRestartGroup;
                                                    textFieldTransitionScope22.m1075TransitionDTcfvLk(inputPhase22, j22, color2, function3422, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                                        /* compiled from: TextFieldImpl.kt */
                                                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                                        /* loaded from: classes.dex */
                                                        public /* synthetic */ class WhenMappings {
                                                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                            static {
                                                                int[] iArr = new int[TextFieldType.values().length];
                                                                iArr[TextFieldType.Filled.ordinal()] = 1;
                                                                iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                                $EnumSwitchMapping$0 = iArr;
                                                            }
                                                        }

                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(7);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function7
                                                        public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                                            m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                                        public final void m1057invokeh1eTWw(final float f, final long j222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                                            int i25;
                                                            ComposableLambda composableLambdaInstance;
                                                            ComposableLambda composableLambda;
                                                            long m1479unboximpl;
                                                            long m1479unboximpl2;
                                                            ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                                            if ((i24 & 14) == 0) {
                                                                i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                                            } else {
                                                                i25 = i24;
                                                            }
                                                            if ((i24 & 112) == 0) {
                                                                i25 |= composer3.changed(j222) ? 32 : 16;
                                                            }
                                                            if ((i24 & 896) == 0) {
                                                                i25 |= composer3.changed(j3) ? 256 : 128;
                                                            }
                                                            if ((i24 & 7168) == 0) {
                                                                i25 |= composer3.changed(f2) ? 2048 : 1024;
                                                            }
                                                            if ((i24 & 57344) == 0) {
                                                                i25 |= composer3.changed(f3) ? 16384 : 8192;
                                                            }
                                                            final int i26 = i25;
                                                            if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                                final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                                                if (function25 == null) {
                                                                    composableLambdaInstance = null;
                                                                } else {
                                                                    final boolean z6 = z5;
                                                                    composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                                        public final void invoke(Composer composer4, int i27) {
                                                                            TextStyle textStyle2;
                                                                            TextStyle m3169copyHL5avdY;
                                                                            ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                                            if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                                TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                                boolean z7 = z6;
                                                                                long j4 = j222;
                                                                                if (z7) {
                                                                                    m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                                    textStyle2 = m3169copyHL5avdY;
                                                                                } else {
                                                                                    textStyle2 = lerp;
                                                                                }
                                                                                TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                                return;
                                                                            }
                                                                            composer4.skipToGroupEnd();
                                                                        }
                                                                    });
                                                                }
                                                                if (function22 == null || text2.length() != 0) {
                                                                    composableLambda = null;
                                                                } else {
                                                                    final TextFieldColors textFieldColors2 = colors;
                                                                    final boolean z7 = z;
                                                                    final int i27 = i7;
                                                                    final int i28 = i2222;
                                                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                                    composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        /* JADX WARN: Multi-variable type inference failed */
                                                                        {
                                                                            super(3);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function3
                                                                        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                                            invoke(modifier2, composer4, num.intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                                            Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                                            ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                                            if ((i29 & 14) == 0) {
                                                                                i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                                            }
                                                                            if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                                Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                                TextFieldColors textFieldColors3 = textFieldColors2;
                                                                                boolean z8 = z7;
                                                                                int i30 = i27;
                                                                                int i31 = i28;
                                                                                Function2<Composer, Integer, Unit> function27 = function26;
                                                                                composer4.startReplaceableGroup(-1990474327);
                                                                                ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                                MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                                composer4.startReplaceableGroup(1376089394);
                                                                                ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                Object consume = composer4.consume(localDensity);
                                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                Density density = (Density) consume;
                                                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                Object consume2 = composer4.consume(localLayoutDirection);
                                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                                Object consume3 = composer4.consume(localViewConfiguration);
                                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                                ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                                                    ComposablesKt.invalidApplier();
                                                                                }
                                                                                composer4.startReusableNode();
                                                                                if (composer4.getInserting()) {
                                                                                    composer4.createNode(constructor);
                                                                                } else {
                                                                                    composer4.useNode();
                                                                                }
                                                                                composer4.disableReusing();
                                                                                Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                                Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                                Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                                Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                                Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                                composer4.enableReusing();
                                                                                materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                                composer4.startReplaceableGroup(2058660585);
                                                                                composer4.startReplaceableGroup(-1253629305);
                                                                                ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                                composer4.startReplaceableGroup(-416783238);
                                                                                ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                                TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                                composer4.endReplaceableGroup();
                                                                                composer4.endReplaceableGroup();
                                                                                composer4.endReplaceableGroup();
                                                                                composer4.endNode();
                                                                                composer4.endReplaceableGroup();
                                                                                composer4.endReplaceableGroup();
                                                                                return;
                                                                            }
                                                                            composer4.skipToGroupEnd();
                                                                        }
                                                                    });
                                                                }
                                                                final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                                Modifier modifier2 = modifier;
                                                                Object valueOf = Boolean.valueOf(z4);
                                                                final boolean z8 = z4;
                                                                composer3.startReplaceableGroup(-3686552);
                                                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                                boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                                Object rememberedValue2 = composer3.rememberedValue();
                                                                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                                    rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        {
                                                                            super(1);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                            invoke2(semanticsPropertyReceiver);
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                        public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                                            if (z8) {
                                                                                SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                                            }
                                                                        }
                                                                    };
                                                                    composer3.updateRememberedValue(rememberedValue2);
                                                                }
                                                                composer3.endReplaceableGroup();
                                                                Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                                if (colors instanceof TextFieldColorsWithIcons) {
                                                                    composer3.startReplaceableGroup(-1061045592);
                                                                    ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                                    TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                                    boolean z9 = z;
                                                                    boolean z10 = z4;
                                                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                                                    int i29 = (i7 >> 3) & 14;
                                                                    int i30 = i2222;
                                                                    m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                                    composer3.endReplaceableGroup();
                                                                } else {
                                                                    composer3.startReplaceableGroup(-1061045496);
                                                                    ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                                    TextFieldColors textFieldColors3 = colors;
                                                                    boolean z11 = z;
                                                                    boolean z12 = z4;
                                                                    int i31 = (i7 >> 3) & 14;
                                                                    int i32 = i2222;
                                                                    m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                                    composer3.endReplaceableGroup();
                                                                }
                                                                long j4 = m1479unboximpl;
                                                                if (colors instanceof TextFieldColorsWithIcons) {
                                                                    composer3.startReplaceableGroup(-1061045351);
                                                                    ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                                    TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                                    boolean z13 = z;
                                                                    boolean z14 = z4;
                                                                    MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                                    int i33 = (i7 >> 3) & 14;
                                                                    int i34 = i2222;
                                                                    m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                                    composer3.endReplaceableGroup();
                                                                } else {
                                                                    composer3.startReplaceableGroup(-1061045254);
                                                                    ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                                    TextFieldColors textFieldColors4 = colors;
                                                                    boolean z15 = z;
                                                                    boolean z16 = z4;
                                                                    int i35 = (i7 >> 3) & 14;
                                                                    int i36 = i2222;
                                                                    m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                                    composer3.endReplaceableGroup();
                                                                }
                                                                long j5 = m1479unboximpl2;
                                                                int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                                if (i37 == 1) {
                                                                    composer3.startReplaceableGroup(-1061045122);
                                                                    ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                                    TextFieldValue textFieldValue = value;
                                                                    Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                                    boolean z17 = z;
                                                                    boolean z18 = z2;
                                                                    KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                                    KeyboardActions keyboardActions2 = keyboardActions;
                                                                    TextStyle textStyle2 = merge2;
                                                                    boolean z19 = z3;
                                                                    int i38 = i2322;
                                                                    VisualTransformation visualTransformation2 = visualTransformation;
                                                                    MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                                    Function2<Composer, Integer, Unit> function27 = function23;
                                                                    Function2<Composer, Integer, Unit> function28 = function24;
                                                                    TextFieldColors textFieldColors5 = colors;
                                                                    boolean z20 = z4;
                                                                    MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                                    int i39 = (i7 >> 3) & 14;
                                                                    int i40 = i2222;
                                                                    long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                                    long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222 >> 24) & 112)).getValue().m1479unboximpl();
                                                                    TextFieldColors textFieldColors6 = colors;
                                                                    boolean z21 = z4;
                                                                    int i41 = i2222;
                                                                    long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                                    Shape shape2 = shape;
                                                                    int i42 = i7;
                                                                    int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i2222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                    int i44 = i2222;
                                                                    TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                                    composer3.endReplaceableGroup();
                                                                    Unit unit = Unit.INSTANCE;
                                                                    return;
                                                                }
                                                                if (i37 == 2) {
                                                                    composer3.startReplaceableGroup(-1061043715);
                                                                    ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                                    TextFieldColors textFieldColors7 = colors;
                                                                    boolean z22 = z;
                                                                    boolean z23 = z4;
                                                                    MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                                    int i45 = (i7 >> 3) & 14;
                                                                    int i46 = i2222;
                                                                    long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                                    long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222 >> 24) & 112)).getValue().m1479unboximpl();
                                                                    TextFieldColors textFieldColors8 = colors;
                                                                    boolean z24 = z4;
                                                                    int i47 = i2222;
                                                                    long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                                    TextFieldValue textFieldValue2 = value;
                                                                    Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                                    boolean z25 = z;
                                                                    boolean z26 = z2;
                                                                    KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                                    KeyboardActions keyboardActions3 = keyboardActions;
                                                                    TextStyle textStyle3 = merge2;
                                                                    boolean z27 = z3;
                                                                    int i48 = i2322;
                                                                    VisualTransformation visualTransformation3 = visualTransformation;
                                                                    MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                                    Function2<Composer, Integer, Unit> function29 = function23;
                                                                    Function2<Composer, Integer, Unit> function210 = function24;
                                                                    Shape shape3 = shape;
                                                                    int i49 = i7;
                                                                    int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i2222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                                    int i51 = i2222;
                                                                    OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                                    composer3.endReplaceableGroup();
                                                                    Unit unit2 = Unit.INSTANCE;
                                                                    return;
                                                                }
                                                                composer3.startReplaceableGroup(-1061042329);
                                                                composer3.endReplaceableGroup();
                                                                Unit unit3 = Unit.INSTANCE;
                                                                return;
                                                            }
                                                            composer3.skipToGroupEnd();
                                                        }
                                                    }), composer2, 1769472);
                                                    i14 = i13;
                                                } else {
                                                    startRestartGroup.skipToGroupEnd();
                                                    composer2 = startRestartGroup;
                                                    i14 = i11;
                                                    keyboardOptions4 = keyboardOptions2;
                                                }
                                                endRestartGroup = composer2.endRestartGroup();
                                                if (endRestartGroup == null) {
                                                    return;
                                                }
                                                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$4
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

                                                    public final void invoke(Composer composer3, int i24) {
                                                        TextFieldImplKt.TextFieldImpl(TextFieldType.this, z, z2, value, onValueChange, modifier, z3, textStyle, function2, function22, function23, function24, z4, visualTransformation, keyboardOptions4, keyboardActions, i14, interactionSource, shape, colors, composer3, i2 | 1, i3, i4);
                                                    }
                                                });
                                                return;
                                            }
                                            i20 |= i15;
                                            if ((i4 & 524288) != 0) {
                                            }
                                            if (((i7 & 1533916891) ^ 306783378) == 0) {
                                            }
                                            startRestartGroup.startDefaults();
                                            if ((i2 & 1) != 0) {
                                            }
                                            if ((i4 & 16384) != 0) {
                                            }
                                            if (i10 != 0) {
                                            }
                                            i13 = i11;
                                            keyboardOptions3 = keyboardOptions2;
                                            i12 = i20;
                                            startRestartGroup.endDefaults();
                                            startRestartGroup.startReplaceableGroup(571807912);
                                            ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                            color = textStyle.getColor();
                                            if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                            }
                                            startRestartGroup.endReplaceableGroup();
                                            final TextStyle merge22 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                            booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                            AnnotatedString annotatedString22 = value.getAnnotatedString();
                                            startRestartGroup.startReplaceableGroup(-3686552);
                                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                            changed = startRestartGroup.changed(annotatedString22) | startRestartGroup.changed(visualTransformation);
                                            rememberedValue = startRestartGroup.rememberedValue();
                                            if (!changed) {
                                            }
                                            rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                            startRestartGroup.updateRememberedValue(rememberedValue);
                                            startRestartGroup.endReplaceableGroup();
                                            final AnnotatedString text22 = ((TransformedText) rememberedValue).getText();
                                            if (!booleanValue) {
                                            }
                                            InputPhase inputPhase222 = inputPhase;
                                            final int i2122 = i12;
                                            Function3<InputPhase, Composer, Integer, Color> function3322 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                                    return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                                }

                                                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                                public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                                    Intrinsics.checkNotNullParameter(it, "it");
                                                    composer3.startReplaceableGroup(-1061048422);
                                                    ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                                    TextFieldColors textFieldColors2 = TextFieldColors.this;
                                                    boolean z6 = z;
                                                    boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                                    int i233 = (i7 >> 3) & 14;
                                                    int i24 = i2122;
                                                    long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                                    composer3.endReplaceableGroup();
                                                    return m1479unboximpl;
                                                }
                                            };
                                            Typography typography22 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                            subtitle1 = typography22.getSubtitle1();
                                            TextStyle caption22 = typography22.getCaption();
                                            if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                            }
                                            if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                            }
                                            z5 = false;
                                            TextFieldTransitionScope textFieldTransitionScope222 = TextFieldTransitionScope.INSTANCE;
                                            startRestartGroup.startReplaceableGroup(571809256);
                                            ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                            long color3222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                            if (z5) {
                                            }
                                            function32 = function3;
                                            long j222 = color3222;
                                            startRestartGroup.endReplaceableGroup();
                                            color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                            if (z5) {
                                            }
                                            Function3<InputPhase, Composer, Integer, Color> function34222 = function32;
                                            final int i22222 = i12;
                                            keyboardOptions4 = keyboardOptions3;
                                            final int i23222 = i13;
                                            composer2 = startRestartGroup;
                                            textFieldTransitionScope222.m1075TransitionDTcfvLk(inputPhase222, j222, color2, function34222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                                /* compiled from: TextFieldImpl.kt */
                                                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                                /* loaded from: classes.dex */
                                                public /* synthetic */ class WhenMappings {
                                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                    static {
                                                        int[] iArr = new int[TextFieldType.values().length];
                                                        iArr[TextFieldType.Filled.ordinal()] = 1;
                                                        iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                        $EnumSwitchMapping$0 = iArr;
                                                    }
                                                }

                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(7);
                                                }

                                                @Override // kotlin.jvm.functions.Function7
                                                public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                                    m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                                public final void m1057invokeh1eTWw(final float f, final long j2222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                                    int i25;
                                                    ComposableLambda composableLambdaInstance;
                                                    ComposableLambda composableLambda;
                                                    long m1479unboximpl;
                                                    long m1479unboximpl2;
                                                    ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                                    if ((i24 & 14) == 0) {
                                                        i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                                    } else {
                                                        i25 = i24;
                                                    }
                                                    if ((i24 & 112) == 0) {
                                                        i25 |= composer3.changed(j2222) ? 32 : 16;
                                                    }
                                                    if ((i24 & 896) == 0) {
                                                        i25 |= composer3.changed(j3) ? 256 : 128;
                                                    }
                                                    if ((i24 & 7168) == 0) {
                                                        i25 |= composer3.changed(f2) ? 2048 : 1024;
                                                    }
                                                    if ((i24 & 57344) == 0) {
                                                        i25 |= composer3.changed(f3) ? 16384 : 8192;
                                                    }
                                                    final int i26 = i25;
                                                    if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                        final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                                        if (function25 == null) {
                                                            composableLambdaInstance = null;
                                                        } else {
                                                            final boolean z6 = z5;
                                                            composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                                public final void invoke(Composer composer4, int i27) {
                                                                    TextStyle textStyle2;
                                                                    TextStyle m3169copyHL5avdY;
                                                                    ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                                    if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                        TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                        boolean z7 = z6;
                                                                        long j4 = j2222;
                                                                        if (z7) {
                                                                            m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                            textStyle2 = m3169copyHL5avdY;
                                                                        } else {
                                                                            textStyle2 = lerp;
                                                                        }
                                                                        TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                        return;
                                                                    }
                                                                    composer4.skipToGroupEnd();
                                                                }
                                                            });
                                                        }
                                                        if (function22 == null || text22.length() != 0) {
                                                            composableLambda = null;
                                                        } else {
                                                            final TextFieldColors textFieldColors2 = colors;
                                                            final boolean z7 = z;
                                                            final int i27 = i7;
                                                            final int i28 = i22222;
                                                            final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                            composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                {
                                                                    super(3);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function3
                                                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                                    invoke(modifier2, composer4, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                                    Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                                    ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                                    if ((i29 & 14) == 0) {
                                                                        i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                                    }
                                                                    if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                        Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                        TextFieldColors textFieldColors3 = textFieldColors2;
                                                                        boolean z8 = z7;
                                                                        int i30 = i27;
                                                                        int i31 = i28;
                                                                        Function2<Composer, Integer, Unit> function27 = function26;
                                                                        composer4.startReplaceableGroup(-1990474327);
                                                                        ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                        composer4.startReplaceableGroup(1376089394);
                                                                        ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                        Object consume = composer4.consume(localDensity);
                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                        Density density = (Density) consume;
                                                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                        Object consume2 = composer4.consume(localLayoutDirection);
                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                        LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                        Object consume3 = composer4.consume(localViewConfiguration);
                                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                        if (!(composer4.getApplier() instanceof Applier)) {
                                                                            ComposablesKt.invalidApplier();
                                                                        }
                                                                        composer4.startReusableNode();
                                                                        if (composer4.getInserting()) {
                                                                            composer4.createNode(constructor);
                                                                        } else {
                                                                            composer4.useNode();
                                                                        }
                                                                        composer4.disableReusing();
                                                                        Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                        Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                        composer4.enableReusing();
                                                                        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                        composer4.startReplaceableGroup(2058660585);
                                                                        composer4.startReplaceableGroup(-1253629305);
                                                                        ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                        composer4.startReplaceableGroup(-416783238);
                                                                        ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                        TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                        composer4.endReplaceableGroup();
                                                                        composer4.endReplaceableGroup();
                                                                        composer4.endReplaceableGroup();
                                                                        composer4.endNode();
                                                                        composer4.endReplaceableGroup();
                                                                        composer4.endReplaceableGroup();
                                                                        return;
                                                                    }
                                                                    composer4.skipToGroupEnd();
                                                                }
                                                            });
                                                        }
                                                        final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                        Modifier modifier2 = modifier;
                                                        Object valueOf = Boolean.valueOf(z4);
                                                        final boolean z8 = z4;
                                                        composer3.startReplaceableGroup(-3686552);
                                                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                        boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                        Object rememberedValue2 = composer3.rememberedValue();
                                                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                            rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                    invoke2(semanticsPropertyReceiver);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                                    if (z8) {
                                                                        SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                                    }
                                                                }
                                                            };
                                                            composer3.updateRememberedValue(rememberedValue2);
                                                        }
                                                        composer3.endReplaceableGroup();
                                                        Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                        if (colors instanceof TextFieldColorsWithIcons) {
                                                            composer3.startReplaceableGroup(-1061045592);
                                                            ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                            TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                            boolean z9 = z;
                                                            boolean z10 = z4;
                                                            MutableInteractionSource mutableInteractionSource = interactionSource;
                                                            int i29 = (i7 >> 3) & 14;
                                                            int i30 = i22222;
                                                            m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                            composer3.endReplaceableGroup();
                                                        } else {
                                                            composer3.startReplaceableGroup(-1061045496);
                                                            ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                            TextFieldColors textFieldColors3 = colors;
                                                            boolean z11 = z;
                                                            boolean z12 = z4;
                                                            int i31 = (i7 >> 3) & 14;
                                                            int i32 = i22222;
                                                            m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                            composer3.endReplaceableGroup();
                                                        }
                                                        long j4 = m1479unboximpl;
                                                        if (colors instanceof TextFieldColorsWithIcons) {
                                                            composer3.startReplaceableGroup(-1061045351);
                                                            ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                            TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                            boolean z13 = z;
                                                            boolean z14 = z4;
                                                            MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                            int i33 = (i7 >> 3) & 14;
                                                            int i34 = i22222;
                                                            m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                            composer3.endReplaceableGroup();
                                                        } else {
                                                            composer3.startReplaceableGroup(-1061045254);
                                                            ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                            TextFieldColors textFieldColors4 = colors;
                                                            boolean z15 = z;
                                                            boolean z16 = z4;
                                                            int i35 = (i7 >> 3) & 14;
                                                            int i36 = i22222;
                                                            m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                            composer3.endReplaceableGroup();
                                                        }
                                                        long j5 = m1479unboximpl2;
                                                        int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                        if (i37 == 1) {
                                                            composer3.startReplaceableGroup(-1061045122);
                                                            ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                            TextFieldValue textFieldValue = value;
                                                            Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                            boolean z17 = z;
                                                            boolean z18 = z2;
                                                            KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                            KeyboardActions keyboardActions2 = keyboardActions;
                                                            TextStyle textStyle2 = merge22;
                                                            boolean z19 = z3;
                                                            int i38 = i23222;
                                                            VisualTransformation visualTransformation2 = visualTransformation;
                                                            MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                            Function2<Composer, Integer, Unit> function27 = function23;
                                                            Function2<Composer, Integer, Unit> function28 = function24;
                                                            TextFieldColors textFieldColors5 = colors;
                                                            boolean z20 = z4;
                                                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                            int i39 = (i7 >> 3) & 14;
                                                            int i40 = i22222;
                                                            long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                            long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222 >> 24) & 112)).getValue().m1479unboximpl();
                                                            TextFieldColors textFieldColors6 = colors;
                                                            boolean z21 = z4;
                                                            int i41 = i22222;
                                                            long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                            Shape shape2 = shape;
                                                            int i42 = i7;
                                                            int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i22222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                            int i44 = i22222;
                                                            TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                            composer3.endReplaceableGroup();
                                                            Unit unit = Unit.INSTANCE;
                                                            return;
                                                        }
                                                        if (i37 == 2) {
                                                            composer3.startReplaceableGroup(-1061043715);
                                                            ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                            TextFieldColors textFieldColors7 = colors;
                                                            boolean z22 = z;
                                                            boolean z23 = z4;
                                                            MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                            int i45 = (i7 >> 3) & 14;
                                                            int i46 = i22222;
                                                            long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                            long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222 >> 24) & 112)).getValue().m1479unboximpl();
                                                            TextFieldColors textFieldColors8 = colors;
                                                            boolean z24 = z4;
                                                            int i47 = i22222;
                                                            long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                            TextFieldValue textFieldValue2 = value;
                                                            Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                            boolean z25 = z;
                                                            boolean z26 = z2;
                                                            KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                            KeyboardActions keyboardActions3 = keyboardActions;
                                                            TextStyle textStyle3 = merge22;
                                                            boolean z27 = z3;
                                                            int i48 = i23222;
                                                            VisualTransformation visualTransformation3 = visualTransformation;
                                                            MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                            Function2<Composer, Integer, Unit> function29 = function23;
                                                            Function2<Composer, Integer, Unit> function210 = function24;
                                                            Shape shape3 = shape;
                                                            int i49 = i7;
                                                            int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i22222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                            int i51 = i22222;
                                                            OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                            composer3.endReplaceableGroup();
                                                            Unit unit2 = Unit.INSTANCE;
                                                            return;
                                                        }
                                                        composer3.startReplaceableGroup(-1061042329);
                                                        composer3.endReplaceableGroup();
                                                        Unit unit3 = Unit.INSTANCE;
                                                        return;
                                                    }
                                                    composer3.skipToGroupEnd();
                                                }
                                            }), composer2, 1769472);
                                            i14 = i13;
                                            endRestartGroup = composer2.endRestartGroup();
                                            if (endRestartGroup == null) {
                                            }
                                        }
                                        i20 |= i16;
                                        if ((i4 & 262144) != 0) {
                                        }
                                        i20 |= i15;
                                        if ((i4 & 524288) != 0) {
                                        }
                                        if (((i7 & 1533916891) ^ 306783378) == 0) {
                                        }
                                        startRestartGroup.startDefaults();
                                        if ((i2 & 1) != 0) {
                                        }
                                        if ((i4 & 16384) != 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        i13 = i11;
                                        keyboardOptions3 = keyboardOptions2;
                                        i12 = i20;
                                        startRestartGroup.endDefaults();
                                        startRestartGroup.startReplaceableGroup(571807912);
                                        ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                        color = textStyle.getColor();
                                        if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                        }
                                        startRestartGroup.endReplaceableGroup();
                                        final TextStyle merge222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                        booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                        AnnotatedString annotatedString222 = value.getAnnotatedString();
                                        startRestartGroup.startReplaceableGroup(-3686552);
                                        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                        changed = startRestartGroup.changed(annotatedString222) | startRestartGroup.changed(visualTransformation);
                                        rememberedValue = startRestartGroup.rememberedValue();
                                        if (!changed) {
                                        }
                                        rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                        startRestartGroup.endReplaceableGroup();
                                        final AnnotatedString text222 = ((TransformedText) rememberedValue).getText();
                                        if (!booleanValue) {
                                        }
                                        InputPhase inputPhase2222 = inputPhase;
                                        final int i21222 = i12;
                                        Function3<InputPhase, Composer, Integer, Color> function33222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                                return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                            }

                                            /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                            public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                composer3.startReplaceableGroup(-1061048422);
                                                ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                                TextFieldColors textFieldColors2 = TextFieldColors.this;
                                                boolean z6 = z;
                                                boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                                MutableInteractionSource mutableInteractionSource = interactionSource;
                                                int i233 = (i7 >> 3) & 14;
                                                int i24 = i21222;
                                                long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                                composer3.endReplaceableGroup();
                                                return m1479unboximpl;
                                            }
                                        };
                                        Typography typography222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                        subtitle1 = typography222.getSubtitle1();
                                        TextStyle caption222 = typography222.getCaption();
                                        if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                        }
                                        if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                        }
                                        z5 = false;
                                        TextFieldTransitionScope textFieldTransitionScope2222 = TextFieldTransitionScope.INSTANCE;
                                        startRestartGroup.startReplaceableGroup(571809256);
                                        ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                        long color32222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                        if (z5) {
                                        }
                                        function32 = function3;
                                        long j2222 = color32222;
                                        startRestartGroup.endReplaceableGroup();
                                        color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                        if (z5) {
                                        }
                                        Function3<InputPhase, Composer, Integer, Color> function342222 = function32;
                                        final int i222222 = i12;
                                        keyboardOptions4 = keyboardOptions3;
                                        final int i232222 = i13;
                                        composer2 = startRestartGroup;
                                        textFieldTransitionScope2222.m1075TransitionDTcfvLk(inputPhase2222, j2222, color2, function342222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                            /* compiled from: TextFieldImpl.kt */
                                            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                            /* loaded from: classes.dex */
                                            public /* synthetic */ class WhenMappings {
                                                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                static {
                                                    int[] iArr = new int[TextFieldType.values().length];
                                                    iArr[TextFieldType.Filled.ordinal()] = 1;
                                                    iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                    $EnumSwitchMapping$0 = iArr;
                                                }
                                            }

                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(7);
                                            }

                                            @Override // kotlin.jvm.functions.Function7
                                            public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                                m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                            public final void m1057invokeh1eTWw(final float f, final long j22222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                                int i25;
                                                ComposableLambda composableLambdaInstance;
                                                ComposableLambda composableLambda;
                                                long m1479unboximpl;
                                                long m1479unboximpl2;
                                                ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                                if ((i24 & 14) == 0) {
                                                    i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                                } else {
                                                    i25 = i24;
                                                }
                                                if ((i24 & 112) == 0) {
                                                    i25 |= composer3.changed(j22222) ? 32 : 16;
                                                }
                                                if ((i24 & 896) == 0) {
                                                    i25 |= composer3.changed(j3) ? 256 : 128;
                                                }
                                                if ((i24 & 7168) == 0) {
                                                    i25 |= composer3.changed(f2) ? 2048 : 1024;
                                                }
                                                if ((i24 & 57344) == 0) {
                                                    i25 |= composer3.changed(f3) ? 16384 : 8192;
                                                }
                                                final int i26 = i25;
                                                if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                    final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                                    if (function25 == null) {
                                                        composableLambdaInstance = null;
                                                    } else {
                                                        final boolean z6 = z5;
                                                        composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                            public final void invoke(Composer composer4, int i27) {
                                                                TextStyle textStyle2;
                                                                TextStyle m3169copyHL5avdY;
                                                                ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                                if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                    TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                    boolean z7 = z6;
                                                                    long j4 = j22222;
                                                                    if (z7) {
                                                                        m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                        textStyle2 = m3169copyHL5avdY;
                                                                    } else {
                                                                        textStyle2 = lerp;
                                                                    }
                                                                    TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                    return;
                                                                }
                                                                composer4.skipToGroupEnd();
                                                            }
                                                        });
                                                    }
                                                    if (function22 == null || text222.length() != 0) {
                                                        composableLambda = null;
                                                    } else {
                                                        final TextFieldColors textFieldColors2 = colors;
                                                        final boolean z7 = z;
                                                        final int i27 = i7;
                                                        final int i28 = i222222;
                                                        final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                        composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                            /* JADX INFO: Access modifiers changed from: package-private */
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(3);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function3
                                                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                                invoke(modifier2, composer4, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                                Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                                ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                                if ((i29 & 14) == 0) {
                                                                    i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                                }
                                                                if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                    Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                                                    boolean z8 = z7;
                                                                    int i30 = i27;
                                                                    int i31 = i28;
                                                                    Function2<Composer, Integer, Unit> function27 = function26;
                                                                    composer4.startReplaceableGroup(-1990474327);
                                                                    ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                    MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                    composer4.startReplaceableGroup(1376089394);
                                                                    ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                    Object consume = composer4.consume(localDensity);
                                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                    Density density = (Density) consume;
                                                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                    Object consume2 = composer4.consume(localLayoutDirection);
                                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                    LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                    Object consume3 = composer4.consume(localViewConfiguration);
                                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                    ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                    if (!(composer4.getApplier() instanceof Applier)) {
                                                                        ComposablesKt.invalidApplier();
                                                                    }
                                                                    composer4.startReusableNode();
                                                                    if (composer4.getInserting()) {
                                                                        composer4.createNode(constructor);
                                                                    } else {
                                                                        composer4.useNode();
                                                                    }
                                                                    composer4.disableReusing();
                                                                    Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                    Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                    Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                    Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                    Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                    composer4.enableReusing();
                                                                    materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                    composer4.startReplaceableGroup(2058660585);
                                                                    composer4.startReplaceableGroup(-1253629305);
                                                                    ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                    composer4.startReplaceableGroup(-416783238);
                                                                    ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                    TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                    composer4.endReplaceableGroup();
                                                                    composer4.endReplaceableGroup();
                                                                    composer4.endReplaceableGroup();
                                                                    composer4.endNode();
                                                                    composer4.endReplaceableGroup();
                                                                    composer4.endReplaceableGroup();
                                                                    return;
                                                                }
                                                                composer4.skipToGroupEnd();
                                                            }
                                                        });
                                                    }
                                                    final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                    Modifier modifier2 = modifier;
                                                    Object valueOf = Boolean.valueOf(z4);
                                                    final boolean z8 = z4;
                                                    composer3.startReplaceableGroup(-3686552);
                                                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                    boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                    Object rememberedValue2 = composer3.rememberedValue();
                                                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                        rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                            /* JADX INFO: Access modifiers changed from: package-private */
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                invoke2(semanticsPropertyReceiver);
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                            public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                                if (z8) {
                                                                    SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                                }
                                                            }
                                                        };
                                                        composer3.updateRememberedValue(rememberedValue2);
                                                    }
                                                    composer3.endReplaceableGroup();
                                                    Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                    if (colors instanceof TextFieldColorsWithIcons) {
                                                        composer3.startReplaceableGroup(-1061045592);
                                                        ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                        TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                        boolean z9 = z;
                                                        boolean z10 = z4;
                                                        MutableInteractionSource mutableInteractionSource = interactionSource;
                                                        int i29 = (i7 >> 3) & 14;
                                                        int i30 = i222222;
                                                        m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                        composer3.endReplaceableGroup();
                                                    } else {
                                                        composer3.startReplaceableGroup(-1061045496);
                                                        ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                        TextFieldColors textFieldColors3 = colors;
                                                        boolean z11 = z;
                                                        boolean z12 = z4;
                                                        int i31 = (i7 >> 3) & 14;
                                                        int i32 = i222222;
                                                        m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                        composer3.endReplaceableGroup();
                                                    }
                                                    long j4 = m1479unboximpl;
                                                    if (colors instanceof TextFieldColorsWithIcons) {
                                                        composer3.startReplaceableGroup(-1061045351);
                                                        ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                        TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                        boolean z13 = z;
                                                        boolean z14 = z4;
                                                        MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                        int i33 = (i7 >> 3) & 14;
                                                        int i34 = i222222;
                                                        m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                        composer3.endReplaceableGroup();
                                                    } else {
                                                        composer3.startReplaceableGroup(-1061045254);
                                                        ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                        TextFieldColors textFieldColors4 = colors;
                                                        boolean z15 = z;
                                                        boolean z16 = z4;
                                                        int i35 = (i7 >> 3) & 14;
                                                        int i36 = i222222;
                                                        m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                        composer3.endReplaceableGroup();
                                                    }
                                                    long j5 = m1479unboximpl2;
                                                    int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                    if (i37 == 1) {
                                                        composer3.startReplaceableGroup(-1061045122);
                                                        ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                        TextFieldValue textFieldValue = value;
                                                        Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                        boolean z17 = z;
                                                        boolean z18 = z2;
                                                        KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                        KeyboardActions keyboardActions2 = keyboardActions;
                                                        TextStyle textStyle2 = merge222;
                                                        boolean z19 = z3;
                                                        int i38 = i232222;
                                                        VisualTransformation visualTransformation2 = visualTransformation;
                                                        MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                        Function2<Composer, Integer, Unit> function27 = function23;
                                                        Function2<Composer, Integer, Unit> function28 = function24;
                                                        TextFieldColors textFieldColors5 = colors;
                                                        boolean z20 = z4;
                                                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                        int i39 = (i7 >> 3) & 14;
                                                        int i40 = i222222;
                                                        long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                        long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                        TextFieldColors textFieldColors6 = colors;
                                                        boolean z21 = z4;
                                                        int i41 = i222222;
                                                        long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                        Shape shape2 = shape;
                                                        int i42 = i7;
                                                        int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                        int i44 = i222222;
                                                        TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                        composer3.endReplaceableGroup();
                                                        Unit unit = Unit.INSTANCE;
                                                        return;
                                                    }
                                                    if (i37 == 2) {
                                                        composer3.startReplaceableGroup(-1061043715);
                                                        ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                        TextFieldColors textFieldColors7 = colors;
                                                        boolean z22 = z;
                                                        boolean z23 = z4;
                                                        MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                        int i45 = (i7 >> 3) & 14;
                                                        int i46 = i222222;
                                                        long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                        long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                        TextFieldColors textFieldColors8 = colors;
                                                        boolean z24 = z4;
                                                        int i47 = i222222;
                                                        long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                        TextFieldValue textFieldValue2 = value;
                                                        Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                        boolean z25 = z;
                                                        boolean z26 = z2;
                                                        KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                        KeyboardActions keyboardActions3 = keyboardActions;
                                                        TextStyle textStyle3 = merge222;
                                                        boolean z27 = z3;
                                                        int i48 = i232222;
                                                        VisualTransformation visualTransformation3 = visualTransformation;
                                                        MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                        Function2<Composer, Integer, Unit> function29 = function23;
                                                        Function2<Composer, Integer, Unit> function210 = function24;
                                                        Shape shape3 = shape;
                                                        int i49 = i7;
                                                        int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                        int i51 = i222222;
                                                        OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                        composer3.endReplaceableGroup();
                                                        Unit unit2 = Unit.INSTANCE;
                                                        return;
                                                    }
                                                    composer3.startReplaceableGroup(-1061042329);
                                                    composer3.endReplaceableGroup();
                                                    Unit unit3 = Unit.INSTANCE;
                                                    return;
                                                }
                                                composer3.skipToGroupEnd();
                                            }
                                        }), composer2, 1769472);
                                        i14 = i13;
                                        endRestartGroup = composer2.endRestartGroup();
                                        if (endRestartGroup == null) {
                                        }
                                    }
                                    i20 |= i9;
                                    i10 = i4 & 65536;
                                    if (i10 != 0) {
                                    }
                                    if ((i4 & 131072) == 0) {
                                    }
                                    i20 |= i16;
                                    if ((i4 & 262144) != 0) {
                                    }
                                    i20 |= i15;
                                    if ((i4 & 524288) != 0) {
                                    }
                                    if (((i7 & 1533916891) ^ 306783378) == 0) {
                                    }
                                    startRestartGroup.startDefaults();
                                    if ((i2 & 1) != 0) {
                                    }
                                    if ((i4 & 16384) != 0) {
                                    }
                                    if (i10 != 0) {
                                    }
                                    i13 = i11;
                                    keyboardOptions3 = keyboardOptions2;
                                    i12 = i20;
                                    startRestartGroup.endDefaults();
                                    startRestartGroup.startReplaceableGroup(571807912);
                                    ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                    color = textStyle.getColor();
                                    if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    final TextStyle merge2222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                    booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                    AnnotatedString annotatedString2222 = value.getAnnotatedString();
                                    startRestartGroup.startReplaceableGroup(-3686552);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                    changed = startRestartGroup.changed(annotatedString2222) | startRestartGroup.changed(visualTransformation);
                                    rememberedValue = startRestartGroup.rememberedValue();
                                    if (!changed) {
                                    }
                                    rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                    startRestartGroup.endReplaceableGroup();
                                    final AnnotatedString text2222 = ((TransformedText) rememberedValue).getText();
                                    if (!booleanValue) {
                                    }
                                    InputPhase inputPhase22222 = inputPhase;
                                    final int i212222 = i12;
                                    Function3<InputPhase, Composer, Integer, Color> function332222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                            return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                        }

                                        /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                        public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            composer3.startReplaceableGroup(-1061048422);
                                            ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                            TextFieldColors textFieldColors2 = TextFieldColors.this;
                                            boolean z6 = z;
                                            boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                            MutableInteractionSource mutableInteractionSource = interactionSource;
                                            int i233 = (i7 >> 3) & 14;
                                            int i24 = i212222;
                                            long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                            composer3.endReplaceableGroup();
                                            return m1479unboximpl;
                                        }
                                    };
                                    Typography typography2222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                    subtitle1 = typography2222.getSubtitle1();
                                    TextStyle caption2222 = typography2222.getCaption();
                                    if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                    }
                                    if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                    }
                                    z5 = false;
                                    TextFieldTransitionScope textFieldTransitionScope22222 = TextFieldTransitionScope.INSTANCE;
                                    startRestartGroup.startReplaceableGroup(571809256);
                                    ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                    long color322222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                    if (z5) {
                                    }
                                    function32 = function3;
                                    long j22222 = color322222;
                                    startRestartGroup.endReplaceableGroup();
                                    color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                    if (z5) {
                                    }
                                    Function3<InputPhase, Composer, Integer, Color> function3422222 = function32;
                                    final int i2222222 = i12;
                                    keyboardOptions4 = keyboardOptions3;
                                    final int i2322222 = i13;
                                    composer2 = startRestartGroup;
                                    textFieldTransitionScope22222.m1075TransitionDTcfvLk(inputPhase22222, j22222, color2, function3422222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                        /* compiled from: TextFieldImpl.kt */
                                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                        /* loaded from: classes.dex */
                                        public /* synthetic */ class WhenMappings {
                                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                            static {
                                                int[] iArr = new int[TextFieldType.values().length];
                                                iArr[TextFieldType.Filled.ordinal()] = 1;
                                                iArr[TextFieldType.Outlined.ordinal()] = 2;
                                                $EnumSwitchMapping$0 = iArr;
                                            }
                                        }

                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(7);
                                        }

                                        @Override // kotlin.jvm.functions.Function7
                                        public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                            m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                        public final void m1057invokeh1eTWw(final float f, final long j222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                            int i25;
                                            ComposableLambda composableLambdaInstance;
                                            ComposableLambda composableLambda;
                                            long m1479unboximpl;
                                            long m1479unboximpl2;
                                            ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                            if ((i24 & 14) == 0) {
                                                i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                            } else {
                                                i25 = i24;
                                            }
                                            if ((i24 & 112) == 0) {
                                                i25 |= composer3.changed(j222222) ? 32 : 16;
                                            }
                                            if ((i24 & 896) == 0) {
                                                i25 |= composer3.changed(j3) ? 256 : 128;
                                            }
                                            if ((i24 & 7168) == 0) {
                                                i25 |= composer3.changed(f2) ? 2048 : 1024;
                                            }
                                            if ((i24 & 57344) == 0) {
                                                i25 |= composer3.changed(f3) ? 16384 : 8192;
                                            }
                                            final int i26 = i25;
                                            if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                                final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                                if (function25 == null) {
                                                    composableLambdaInstance = null;
                                                } else {
                                                    final boolean z6 = z5;
                                                    composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                        public final void invoke(Composer composer4, int i27) {
                                                            TextStyle textStyle2;
                                                            TextStyle m3169copyHL5avdY;
                                                            ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                            if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                                TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                                boolean z7 = z6;
                                                                long j4 = j222222;
                                                                if (z7) {
                                                                    m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                    textStyle2 = m3169copyHL5avdY;
                                                                } else {
                                                                    textStyle2 = lerp;
                                                                }
                                                                TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                                return;
                                                            }
                                                            composer4.skipToGroupEnd();
                                                        }
                                                    });
                                                }
                                                if (function22 == null || text2222.length() != 0) {
                                                    composableLambda = null;
                                                } else {
                                                    final TextFieldColors textFieldColors2 = colors;
                                                    final boolean z7 = z;
                                                    final int i27 = i7;
                                                    final int i28 = i2222222;
                                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                    composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                            invoke(modifier2, composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                            Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                            ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                            if ((i29 & 14) == 0) {
                                                                i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                            }
                                                            if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                                Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                                TextFieldColors textFieldColors3 = textFieldColors2;
                                                                boolean z8 = z7;
                                                                int i30 = i27;
                                                                int i31 = i28;
                                                                Function2<Composer, Integer, Unit> function27 = function26;
                                                                composer4.startReplaceableGroup(-1990474327);
                                                                ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                                MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                                composer4.startReplaceableGroup(1376089394);
                                                                ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume = composer4.consume(localDensity);
                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                Density density = (Density) consume;
                                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume2 = composer4.consume(localLayoutDirection);
                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume3 = composer4.consume(localViewConfiguration);
                                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                                ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                                    ComposablesKt.invalidApplier();
                                                                }
                                                                composer4.startReusableNode();
                                                                if (composer4.getInserting()) {
                                                                    composer4.createNode(constructor);
                                                                } else {
                                                                    composer4.useNode();
                                                                }
                                                                composer4.disableReusing();
                                                                Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                                Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                composer4.enableReusing();
                                                                materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                                composer4.startReplaceableGroup(2058660585);
                                                                composer4.startReplaceableGroup(-1253629305);
                                                                ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                                composer4.startReplaceableGroup(-416783238);
                                                                ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                                TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                                composer4.endReplaceableGroup();
                                                                composer4.endReplaceableGroup();
                                                                composer4.endReplaceableGroup();
                                                                composer4.endNode();
                                                                composer4.endReplaceableGroup();
                                                                composer4.endReplaceableGroup();
                                                                return;
                                                            }
                                                            composer4.skipToGroupEnd();
                                                        }
                                                    });
                                                }
                                                final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                                Modifier modifier2 = modifier;
                                                Object valueOf = Boolean.valueOf(z4);
                                                final boolean z8 = z4;
                                                composer3.startReplaceableGroup(-3686552);
                                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                                Object rememberedValue2 = composer3.rememberedValue();
                                                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                    rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                            invoke2(semanticsPropertyReceiver);
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                            if (z8) {
                                                                SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                            }
                                                        }
                                                    };
                                                    composer3.updateRememberedValue(rememberedValue2);
                                                }
                                                composer3.endReplaceableGroup();
                                                Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                                if (colors instanceof TextFieldColorsWithIcons) {
                                                    composer3.startReplaceableGroup(-1061045592);
                                                    ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                    TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                    boolean z9 = z;
                                                    boolean z10 = z4;
                                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                                    int i29 = (i7 >> 3) & 14;
                                                    int i30 = i2222222;
                                                    m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-1061045496);
                                                    ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                    TextFieldColors textFieldColors3 = colors;
                                                    boolean z11 = z;
                                                    boolean z12 = z4;
                                                    int i31 = (i7 >> 3) & 14;
                                                    int i32 = i2222222;
                                                    m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                    composer3.endReplaceableGroup();
                                                }
                                                long j4 = m1479unboximpl;
                                                if (colors instanceof TextFieldColorsWithIcons) {
                                                    composer3.startReplaceableGroup(-1061045351);
                                                    ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                    TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                    boolean z13 = z;
                                                    boolean z14 = z4;
                                                    MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                    int i33 = (i7 >> 3) & 14;
                                                    int i34 = i2222222;
                                                    m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-1061045254);
                                                    ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                    TextFieldColors textFieldColors4 = colors;
                                                    boolean z15 = z;
                                                    boolean z16 = z4;
                                                    int i35 = (i7 >> 3) & 14;
                                                    int i36 = i2222222;
                                                    m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                    composer3.endReplaceableGroup();
                                                }
                                                long j5 = m1479unboximpl2;
                                                int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                                if (i37 == 1) {
                                                    composer3.startReplaceableGroup(-1061045122);
                                                    ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                    TextFieldValue textFieldValue = value;
                                                    Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                    boolean z17 = z;
                                                    boolean z18 = z2;
                                                    KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                    KeyboardActions keyboardActions2 = keyboardActions;
                                                    TextStyle textStyle2 = merge2222;
                                                    boolean z19 = z3;
                                                    int i38 = i2322222;
                                                    VisualTransformation visualTransformation2 = visualTransformation;
                                                    MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                    Function2<Composer, Integer, Unit> function27 = function23;
                                                    Function2<Composer, Integer, Unit> function28 = function24;
                                                    TextFieldColors textFieldColors5 = colors;
                                                    boolean z20 = z4;
                                                    MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                    int i39 = (i7 >> 3) & 14;
                                                    int i40 = i2222222;
                                                    long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                    long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                    TextFieldColors textFieldColors6 = colors;
                                                    boolean z21 = z4;
                                                    int i41 = i2222222;
                                                    long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                    Shape shape2 = shape;
                                                    int i42 = i7;
                                                    int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i2222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                    int i44 = i2222222;
                                                    TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                    composer3.endReplaceableGroup();
                                                    Unit unit = Unit.INSTANCE;
                                                    return;
                                                }
                                                if (i37 == 2) {
                                                    composer3.startReplaceableGroup(-1061043715);
                                                    ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                    TextFieldColors textFieldColors7 = colors;
                                                    boolean z22 = z;
                                                    boolean z23 = z4;
                                                    MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                    int i45 = (i7 >> 3) & 14;
                                                    int i46 = i2222222;
                                                    long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                    long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                    TextFieldColors textFieldColors8 = colors;
                                                    boolean z24 = z4;
                                                    int i47 = i2222222;
                                                    long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                    TextFieldValue textFieldValue2 = value;
                                                    Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                    boolean z25 = z;
                                                    boolean z26 = z2;
                                                    KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                    KeyboardActions keyboardActions3 = keyboardActions;
                                                    TextStyle textStyle3 = merge2222;
                                                    boolean z27 = z3;
                                                    int i48 = i2322222;
                                                    VisualTransformation visualTransformation3 = visualTransformation;
                                                    MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                    Function2<Composer, Integer, Unit> function29 = function23;
                                                    Function2<Composer, Integer, Unit> function210 = function24;
                                                    Shape shape3 = shape;
                                                    int i49 = i7;
                                                    int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i2222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                    int i51 = i2222222;
                                                    OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                    composer3.endReplaceableGroup();
                                                    Unit unit2 = Unit.INSTANCE;
                                                    return;
                                                }
                                                composer3.startReplaceableGroup(-1061042329);
                                                composer3.endReplaceableGroup();
                                                Unit unit3 = Unit.INSTANCE;
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, 1769472);
                                    i14 = i13;
                                    endRestartGroup = composer2.endRestartGroup();
                                    if (endRestartGroup == null) {
                                    }
                                }
                                if ((i4 & 8192) == 0) {
                                }
                                if ((57344 & i3) != 0) {
                                }
                                if ((i4 & 32768) == 0) {
                                }
                                i20 |= i9;
                                i10 = i4 & 65536;
                                if (i10 != 0) {
                                }
                                if ((i4 & 131072) == 0) {
                                }
                                i20 |= i16;
                                if ((i4 & 262144) != 0) {
                                }
                                i20 |= i15;
                                if ((i4 & 524288) != 0) {
                                }
                                if (((i7 & 1533916891) ^ 306783378) == 0) {
                                }
                                startRestartGroup.startDefaults();
                                if ((i2 & 1) != 0) {
                                }
                                if ((i4 & 16384) != 0) {
                                }
                                if (i10 != 0) {
                                }
                                i13 = i11;
                                keyboardOptions3 = keyboardOptions2;
                                i12 = i20;
                                startRestartGroup.endDefaults();
                                startRestartGroup.startReplaceableGroup(571807912);
                                ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                                color = textStyle.getColor();
                                if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                final TextStyle merge22222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                                booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                                AnnotatedString annotatedString22222 = value.getAnnotatedString();
                                startRestartGroup.startReplaceableGroup(-3686552);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                changed = startRestartGroup.changed(annotatedString22222) | startRestartGroup.changed(visualTransformation);
                                rememberedValue = startRestartGroup.rememberedValue();
                                if (!changed) {
                                }
                                rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                                startRestartGroup.updateRememberedValue(rememberedValue);
                                startRestartGroup.endReplaceableGroup();
                                final AnnotatedString text22222 = ((TransformedText) rememberedValue).getText();
                                if (!booleanValue) {
                                }
                                InputPhase inputPhase222222 = inputPhase;
                                final int i2122222 = i12;
                                Function3<InputPhase, Composer, Integer, Color> function3322222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                        return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                    }

                                    /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                    public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        composer3.startReplaceableGroup(-1061048422);
                                        ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                        TextFieldColors textFieldColors2 = TextFieldColors.this;
                                        boolean z6 = z;
                                        boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                        MutableInteractionSource mutableInteractionSource = interactionSource;
                                        int i233 = (i7 >> 3) & 14;
                                        int i24 = i2122222;
                                        long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                        composer3.endReplaceableGroup();
                                        return m1479unboximpl;
                                    }
                                };
                                Typography typography22222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                                subtitle1 = typography22222.getSubtitle1();
                                TextStyle caption22222 = typography22222.getCaption();
                                if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                }
                                if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                                }
                                z5 = false;
                                TextFieldTransitionScope textFieldTransitionScope222222 = TextFieldTransitionScope.INSTANCE;
                                startRestartGroup.startReplaceableGroup(571809256);
                                ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                                long color3222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                                if (z5) {
                                }
                                function32 = function3;
                                long j222222 = color3222222;
                                startRestartGroup.endReplaceableGroup();
                                color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                                if (z5) {
                                }
                                Function3<InputPhase, Composer, Integer, Color> function34222222 = function32;
                                final int i22222222 = i12;
                                keyboardOptions4 = keyboardOptions3;
                                final int i23222222 = i13;
                                composer2 = startRestartGroup;
                                textFieldTransitionScope222222.m1075TransitionDTcfvLk(inputPhase222222, j222222, color2, function34222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                    /* compiled from: TextFieldImpl.kt */
                                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                    /* loaded from: classes.dex */
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[TextFieldType.values().length];
                                            iArr[TextFieldType.Filled.ordinal()] = 1;
                                            iArr[TextFieldType.Outlined.ordinal()] = 2;
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(7);
                                    }

                                    @Override // kotlin.jvm.functions.Function7
                                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                        m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                    public final void m1057invokeh1eTWw(final float f, final long j2222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                        int i25;
                                        ComposableLambda composableLambdaInstance;
                                        ComposableLambda composableLambda;
                                        long m1479unboximpl;
                                        long m1479unboximpl2;
                                        ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                        if ((i24 & 14) == 0) {
                                            i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                        } else {
                                            i25 = i24;
                                        }
                                        if ((i24 & 112) == 0) {
                                            i25 |= composer3.changed(j2222222) ? 32 : 16;
                                        }
                                        if ((i24 & 896) == 0) {
                                            i25 |= composer3.changed(j3) ? 256 : 128;
                                        }
                                        if ((i24 & 7168) == 0) {
                                            i25 |= composer3.changed(f2) ? 2048 : 1024;
                                        }
                                        if ((i24 & 57344) == 0) {
                                            i25 |= composer3.changed(f3) ? 16384 : 8192;
                                        }
                                        final int i26 = i25;
                                        if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                            final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                            if (function25 == null) {
                                                composableLambdaInstance = null;
                                            } else {
                                                final boolean z6 = z5;
                                                composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                    public final void invoke(Composer composer4, int i27) {
                                                        TextStyle textStyle2;
                                                        TextStyle m3169copyHL5avdY;
                                                        ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                        if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                            TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                            boolean z7 = z6;
                                                            long j4 = j2222222;
                                                            if (z7) {
                                                                m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                                textStyle2 = m3169copyHL5avdY;
                                                            } else {
                                                                textStyle2 = lerp;
                                                            }
                                                            TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                            return;
                                                        }
                                                        composer4.skipToGroupEnd();
                                                    }
                                                });
                                            }
                                            if (function22 == null || text22222.length() != 0) {
                                                composableLambda = null;
                                            } else {
                                                final TextFieldColors textFieldColors2 = colors;
                                                final boolean z7 = z;
                                                final int i27 = i7;
                                                final int i28 = i22222222;
                                                final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                                composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(3);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                        invoke(modifier2, composer4, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                        Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                        ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                        if ((i29 & 14) == 0) {
                                                            i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                        }
                                                        if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                            Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                            TextFieldColors textFieldColors3 = textFieldColors2;
                                                            boolean z8 = z7;
                                                            int i30 = i27;
                                                            int i31 = i28;
                                                            Function2<Composer, Integer, Unit> function27 = function26;
                                                            composer4.startReplaceableGroup(-1990474327);
                                                            ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                            MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                            composer4.startReplaceableGroup(1376089394);
                                                            ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                            Object consume = composer4.consume(localDensity);
                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                            Density density = (Density) consume;
                                                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                            Object consume2 = composer4.consume(localLayoutDirection);
                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                            LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                            Object consume3 = composer4.consume(localViewConfiguration);
                                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                                            ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                                ComposablesKt.invalidApplier();
                                                            }
                                                            composer4.startReusableNode();
                                                            if (composer4.getInserting()) {
                                                                composer4.createNode(constructor);
                                                            } else {
                                                                composer4.useNode();
                                                            }
                                                            composer4.disableReusing();
                                                            Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                            Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                            composer4.enableReusing();
                                                            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                            composer4.startReplaceableGroup(2058660585);
                                                            composer4.startReplaceableGroup(-1253629305);
                                                            ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                            composer4.startReplaceableGroup(-416783238);
                                                            ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                            TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                            composer4.endReplaceableGroup();
                                                            composer4.endReplaceableGroup();
                                                            composer4.endReplaceableGroup();
                                                            composer4.endNode();
                                                            composer4.endReplaceableGroup();
                                                            composer4.endReplaceableGroup();
                                                            return;
                                                        }
                                                        composer4.skipToGroupEnd();
                                                    }
                                                });
                                            }
                                            final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                            Modifier modifier2 = modifier;
                                            Object valueOf = Boolean.valueOf(z4);
                                            final boolean z8 = z4;
                                            composer3.startReplaceableGroup(-3686552);
                                            ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                            boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                            Object rememberedValue2 = composer3.rememberedValue();
                                            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                    /* JADX INFO: Access modifiers changed from: package-private */
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                        invoke2(semanticsPropertyReceiver);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                        if (z8) {
                                                            SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                        }
                                                    }
                                                };
                                                composer3.updateRememberedValue(rememberedValue2);
                                            }
                                            composer3.endReplaceableGroup();
                                            Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                            if (colors instanceof TextFieldColorsWithIcons) {
                                                composer3.startReplaceableGroup(-1061045592);
                                                ComposerKt.sourceInformation(composer3, "164@6819L53");
                                                TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                                boolean z9 = z;
                                                boolean z10 = z4;
                                                MutableInteractionSource mutableInteractionSource = interactionSource;
                                                int i29 = (i7 >> 3) & 14;
                                                int i30 = i22222222;
                                                m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-1061045496);
                                                ComposerKt.sourceInformation(composer3, "166@6915L34");
                                                TextFieldColors textFieldColors3 = colors;
                                                boolean z11 = z;
                                                boolean z12 = z4;
                                                int i31 = (i7 >> 3) & 14;
                                                int i32 = i22222222;
                                                m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                                composer3.endReplaceableGroup();
                                            }
                                            long j4 = m1479unboximpl;
                                            if (colors instanceof TextFieldColorsWithIcons) {
                                                composer3.startReplaceableGroup(-1061045351);
                                                ComposerKt.sourceInformation(composer3, "170@7060L54");
                                                TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                                boolean z13 = z;
                                                boolean z14 = z4;
                                                MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                                int i33 = (i7 >> 3) & 14;
                                                int i34 = i22222222;
                                                m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-1061045254);
                                                ComposerKt.sourceInformation(composer3, "172@7157L35");
                                                TextFieldColors textFieldColors4 = colors;
                                                boolean z15 = z;
                                                boolean z16 = z4;
                                                int i35 = (i7 >> 3) & 14;
                                                int i36 = i22222222;
                                                m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                                composer3.endReplaceableGroup();
                                            }
                                            long j5 = m1479unboximpl2;
                                            int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                            if (i37 == 1) {
                                                composer3.startReplaceableGroup(-1061045122);
                                                ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                                TextFieldValue textFieldValue = value;
                                                Function1<TextFieldValue, Unit> function1 = onValueChange;
                                                boolean z17 = z;
                                                boolean z18 = z2;
                                                KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                                KeyboardActions keyboardActions2 = keyboardActions;
                                                TextStyle textStyle2 = merge22222;
                                                boolean z19 = z3;
                                                int i38 = i23222222;
                                                VisualTransformation visualTransformation2 = visualTransformation;
                                                MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                                Function2<Composer, Integer, Unit> function27 = function23;
                                                Function2<Composer, Integer, Unit> function28 = function24;
                                                TextFieldColors textFieldColors5 = colors;
                                                boolean z20 = z4;
                                                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                                int i39 = (i7 >> 3) & 14;
                                                int i40 = i22222222;
                                                long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                                long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                TextFieldColors textFieldColors6 = colors;
                                                boolean z21 = z4;
                                                int i41 = i22222222;
                                                long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                                Shape shape2 = shape;
                                                int i42 = i7;
                                                int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i22222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                int i44 = i22222222;
                                                TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                                composer3.endReplaceableGroup();
                                                Unit unit = Unit.INSTANCE;
                                                return;
                                            }
                                            if (i37 == 2) {
                                                composer3.startReplaceableGroup(-1061043715);
                                                ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                                TextFieldColors textFieldColors7 = colors;
                                                boolean z22 = z;
                                                boolean z23 = z4;
                                                MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                                int i45 = (i7 >> 3) & 14;
                                                int i46 = i22222222;
                                                long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                                long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222 >> 24) & 112)).getValue().m1479unboximpl();
                                                TextFieldColors textFieldColors8 = colors;
                                                boolean z24 = z4;
                                                int i47 = i22222222;
                                                long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                                TextFieldValue textFieldValue2 = value;
                                                Function1<TextFieldValue, Unit> function12 = onValueChange;
                                                boolean z25 = z;
                                                boolean z26 = z2;
                                                KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                                KeyboardActions keyboardActions3 = keyboardActions;
                                                TextStyle textStyle3 = merge22222;
                                                boolean z27 = z3;
                                                int i48 = i23222222;
                                                VisualTransformation visualTransformation3 = visualTransformation;
                                                MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                                Function2<Composer, Integer, Unit> function29 = function23;
                                                Function2<Composer, Integer, Unit> function210 = function24;
                                                Shape shape3 = shape;
                                                int i49 = i7;
                                                int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i22222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                                int i51 = i22222222;
                                                OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                                composer3.endReplaceableGroup();
                                                Unit unit2 = Unit.INSTANCE;
                                                return;
                                            }
                                            composer3.startReplaceableGroup(-1061042329);
                                            composer3.endReplaceableGroup();
                                            Unit unit3 = Unit.INSTANCE;
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, 1769472);
                                i14 = i13;
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                }
                            }
                            i7 = i5;
                            if ((i4 & 1024) != 0) {
                            }
                            if ((i4 & 2048) != 0) {
                            }
                            int i202 = i8;
                            if ((i4 & 4096) != 0) {
                            }
                            if ((i4 & 8192) == 0) {
                            }
                            if ((57344 & i3) != 0) {
                            }
                            if ((i4 & 32768) == 0) {
                            }
                            i202 |= i9;
                            i10 = i4 & 65536;
                            if (i10 != 0) {
                            }
                            if ((i4 & 131072) == 0) {
                            }
                            i202 |= i16;
                            if ((i4 & 262144) != 0) {
                            }
                            i202 |= i15;
                            if ((i4 & 524288) != 0) {
                            }
                            if (((i7 & 1533916891) ^ 306783378) == 0) {
                            }
                            startRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                            }
                            if ((i4 & 16384) != 0) {
                            }
                            if (i10 != 0) {
                            }
                            i13 = i11;
                            keyboardOptions3 = keyboardOptions2;
                            i12 = i202;
                            startRestartGroup.endDefaults();
                            startRestartGroup.startReplaceableGroup(571807912);
                            ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                            color = textStyle.getColor();
                            if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            final TextStyle merge222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                            booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                            AnnotatedString annotatedString222222 = value.getAnnotatedString();
                            startRestartGroup.startReplaceableGroup(-3686552);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                            changed = startRestartGroup.changed(annotatedString222222) | startRestartGroup.changed(visualTransformation);
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!changed) {
                            }
                            rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                            startRestartGroup.updateRememberedValue(rememberedValue);
                            startRestartGroup.endReplaceableGroup();
                            final AnnotatedString text222222 = ((TransformedText) rememberedValue).getText();
                            if (!booleanValue) {
                            }
                            InputPhase inputPhase2222222 = inputPhase;
                            final int i21222222 = i12;
                            Function3<InputPhase, Composer, Integer, Color> function33222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                    return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                                }

                                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                                public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    composer3.startReplaceableGroup(-1061048422);
                                    ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                    TextFieldColors textFieldColors2 = TextFieldColors.this;
                                    boolean z6 = z;
                                    boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                    int i233 = (i7 >> 3) & 14;
                                    int i24 = i21222222;
                                    long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                    composer3.endReplaceableGroup();
                                    return m1479unboximpl;
                                }
                            };
                            Typography typography222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                            subtitle1 = typography222222.getSubtitle1();
                            TextStyle caption222222 = typography222222.getCaption();
                            if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                            }
                            if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                            }
                            z5 = false;
                            TextFieldTransitionScope textFieldTransitionScope2222222 = TextFieldTransitionScope.INSTANCE;
                            startRestartGroup.startReplaceableGroup(571809256);
                            ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                            long color32222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                            if (z5) {
                            }
                            function32 = function3;
                            long j2222222 = color32222222;
                            startRestartGroup.endReplaceableGroup();
                            color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                            if (z5) {
                            }
                            Function3<InputPhase, Composer, Integer, Color> function342222222 = function32;
                            final int i222222222 = i12;
                            keyboardOptions4 = keyboardOptions3;
                            final int i232222222 = i13;
                            composer2 = startRestartGroup;
                            textFieldTransitionScope2222222.m1075TransitionDTcfvLk(inputPhase2222222, j2222222, color2, function342222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                                /* compiled from: TextFieldImpl.kt */
                                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                                /* loaded from: classes.dex */
                                public /* synthetic */ class WhenMappings {
                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                    static {
                                        int[] iArr = new int[TextFieldType.values().length];
                                        iArr[TextFieldType.Filled.ordinal()] = 1;
                                        iArr[TextFieldType.Outlined.ordinal()] = 2;
                                        $EnumSwitchMapping$0 = iArr;
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(7);
                                }

                                @Override // kotlin.jvm.functions.Function7
                                public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                    m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                                public final void m1057invokeh1eTWw(final float f, final long j22222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                    int i25;
                                    ComposableLambda composableLambdaInstance;
                                    ComposableLambda composableLambda;
                                    long m1479unboximpl;
                                    long m1479unboximpl2;
                                    ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                    if ((i24 & 14) == 0) {
                                        i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                    } else {
                                        i25 = i24;
                                    }
                                    if ((i24 & 112) == 0) {
                                        i25 |= composer3.changed(j22222222) ? 32 : 16;
                                    }
                                    if ((i24 & 896) == 0) {
                                        i25 |= composer3.changed(j3) ? 256 : 128;
                                    }
                                    if ((i24 & 7168) == 0) {
                                        i25 |= composer3.changed(f2) ? 2048 : 1024;
                                    }
                                    if ((i24 & 57344) == 0) {
                                        i25 |= composer3.changed(f3) ? 16384 : 8192;
                                    }
                                    final int i26 = i25;
                                    if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                        final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                        if (function25 == null) {
                                            composableLambdaInstance = null;
                                        } else {
                                            final boolean z6 = z5;
                                            composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                                public final void invoke(Composer composer4, int i27) {
                                                    TextStyle textStyle2;
                                                    TextStyle m3169copyHL5avdY;
                                                    ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                    if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                        TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                        boolean z7 = z6;
                                                        long j4 = j22222222;
                                                        if (z7) {
                                                            m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                            textStyle2 = m3169copyHL5avdY;
                                                        } else {
                                                            textStyle2 = lerp;
                                                        }
                                                        TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                        return;
                                                    }
                                                    composer4.skipToGroupEnd();
                                                }
                                            });
                                        }
                                        if (function22 == null || text222222.length() != 0) {
                                            composableLambda = null;
                                        } else {
                                            final TextFieldColors textFieldColors2 = colors;
                                            final boolean z7 = z;
                                            final int i27 = i7;
                                            final int i28 = i222222222;
                                            final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                            composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                    invoke(modifier2, composer4, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                    Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                    ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                    if ((i29 & 14) == 0) {
                                                        i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                    }
                                                    if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                        Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                        TextFieldColors textFieldColors3 = textFieldColors2;
                                                        boolean z8 = z7;
                                                        int i30 = i27;
                                                        int i31 = i28;
                                                        Function2<Composer, Integer, Unit> function27 = function26;
                                                        composer4.startReplaceableGroup(-1990474327);
                                                        ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                        composer4.startReplaceableGroup(1376089394);
                                                        ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume = composer4.consume(localDensity);
                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                        Density density = (Density) consume;
                                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume2 = composer4.consume(localLayoutDirection);
                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                        LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume3 = composer4.consume(localViewConfiguration);
                                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                                        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                        if (!(composer4.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer4.startReusableNode();
                                                        if (composer4.getInserting()) {
                                                            composer4.createNode(constructor);
                                                        } else {
                                                            composer4.useNode();
                                                        }
                                                        composer4.disableReusing();
                                                        Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                        Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                        composer4.enableReusing();
                                                        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                        composer4.startReplaceableGroup(2058660585);
                                                        composer4.startReplaceableGroup(-1253629305);
                                                        ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                        composer4.startReplaceableGroup(-416783238);
                                                        ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                        TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                        composer4.endReplaceableGroup();
                                                        composer4.endReplaceableGroup();
                                                        composer4.endReplaceableGroup();
                                                        composer4.endNode();
                                                        composer4.endReplaceableGroup();
                                                        composer4.endReplaceableGroup();
                                                        return;
                                                    }
                                                    composer4.skipToGroupEnd();
                                                }
                                            });
                                        }
                                        final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                        Modifier modifier2 = modifier;
                                        Object valueOf = Boolean.valueOf(z4);
                                        final boolean z8 = z4;
                                        composer3.startReplaceableGroup(-3686552);
                                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                        boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                        Object rememberedValue2 = composer3.rememberedValue();
                                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                    invoke2(semanticsPropertyReceiver);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                    if (z8) {
                                                        SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                    }
                                                }
                                            };
                                            composer3.updateRememberedValue(rememberedValue2);
                                        }
                                        composer3.endReplaceableGroup();
                                        Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                        if (colors instanceof TextFieldColorsWithIcons) {
                                            composer3.startReplaceableGroup(-1061045592);
                                            ComposerKt.sourceInformation(composer3, "164@6819L53");
                                            TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                            boolean z9 = z;
                                            boolean z10 = z4;
                                            MutableInteractionSource mutableInteractionSource = interactionSource;
                                            int i29 = (i7 >> 3) & 14;
                                            int i30 = i222222222;
                                            m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-1061045496);
                                            ComposerKt.sourceInformation(composer3, "166@6915L34");
                                            TextFieldColors textFieldColors3 = colors;
                                            boolean z11 = z;
                                            boolean z12 = z4;
                                            int i31 = (i7 >> 3) & 14;
                                            int i32 = i222222222;
                                            m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                            composer3.endReplaceableGroup();
                                        }
                                        long j4 = m1479unboximpl;
                                        if (colors instanceof TextFieldColorsWithIcons) {
                                            composer3.startReplaceableGroup(-1061045351);
                                            ComposerKt.sourceInformation(composer3, "170@7060L54");
                                            TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                            boolean z13 = z;
                                            boolean z14 = z4;
                                            MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                            int i33 = (i7 >> 3) & 14;
                                            int i34 = i222222222;
                                            m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-1061045254);
                                            ComposerKt.sourceInformation(composer3, "172@7157L35");
                                            TextFieldColors textFieldColors4 = colors;
                                            boolean z15 = z;
                                            boolean z16 = z4;
                                            int i35 = (i7 >> 3) & 14;
                                            int i36 = i222222222;
                                            m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                            composer3.endReplaceableGroup();
                                        }
                                        long j5 = m1479unboximpl2;
                                        int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                        if (i37 == 1) {
                                            composer3.startReplaceableGroup(-1061045122);
                                            ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                            TextFieldValue textFieldValue = value;
                                            Function1<TextFieldValue, Unit> function1 = onValueChange;
                                            boolean z17 = z;
                                            boolean z18 = z2;
                                            KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                            KeyboardActions keyboardActions2 = keyboardActions;
                                            TextStyle textStyle2 = merge222222;
                                            boolean z19 = z3;
                                            int i38 = i232222222;
                                            VisualTransformation visualTransformation2 = visualTransformation;
                                            MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                            Function2<Composer, Integer, Unit> function27 = function23;
                                            Function2<Composer, Integer, Unit> function28 = function24;
                                            TextFieldColors textFieldColors5 = colors;
                                            boolean z20 = z4;
                                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                            int i39 = (i7 >> 3) & 14;
                                            int i40 = i222222222;
                                            long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                            long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                            TextFieldColors textFieldColors6 = colors;
                                            boolean z21 = z4;
                                            int i41 = i222222222;
                                            long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                            Shape shape2 = shape;
                                            int i42 = i7;
                                            int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                            int i44 = i222222222;
                                            TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                            composer3.endReplaceableGroup();
                                            Unit unit = Unit.INSTANCE;
                                            return;
                                        }
                                        if (i37 == 2) {
                                            composer3.startReplaceableGroup(-1061043715);
                                            ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                            TextFieldColors textFieldColors7 = colors;
                                            boolean z22 = z;
                                            boolean z23 = z4;
                                            MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                            int i45 = (i7 >> 3) & 14;
                                            int i46 = i222222222;
                                            long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                            long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                            TextFieldColors textFieldColors8 = colors;
                                            boolean z24 = z4;
                                            int i47 = i222222222;
                                            long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                            TextFieldValue textFieldValue2 = value;
                                            Function1<TextFieldValue, Unit> function12 = onValueChange;
                                            boolean z25 = z;
                                            boolean z26 = z2;
                                            KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                            KeyboardActions keyboardActions3 = keyboardActions;
                                            TextStyle textStyle3 = merge222222;
                                            boolean z27 = z3;
                                            int i48 = i232222222;
                                            VisualTransformation visualTransformation3 = visualTransformation;
                                            MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                            Function2<Composer, Integer, Unit> function29 = function23;
                                            Function2<Composer, Integer, Unit> function210 = function24;
                                            Shape shape3 = shape;
                                            int i49 = i7;
                                            int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                            int i51 = i222222222;
                                            OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                            composer3.endReplaceableGroup();
                                            Unit unit2 = Unit.INSTANCE;
                                            return;
                                        }
                                        composer3.startReplaceableGroup(-1061042329);
                                        composer3.endReplaceableGroup();
                                        Unit unit3 = Unit.INSTANCE;
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, 1769472);
                            i14 = i13;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                            }
                        }
                        i5 |= i17;
                        if ((i4 & 512) == 0) {
                        }
                        i7 = i5;
                        if ((i4 & 1024) != 0) {
                        }
                        if ((i4 & 2048) != 0) {
                        }
                        int i2022 = i8;
                        if ((i4 & 4096) != 0) {
                        }
                        if ((i4 & 8192) == 0) {
                        }
                        if ((57344 & i3) != 0) {
                        }
                        if ((i4 & 32768) == 0) {
                        }
                        i2022 |= i9;
                        i10 = i4 & 65536;
                        if (i10 != 0) {
                        }
                        if ((i4 & 131072) == 0) {
                        }
                        i2022 |= i16;
                        if ((i4 & 262144) != 0) {
                        }
                        i2022 |= i15;
                        if ((i4 & 524288) != 0) {
                        }
                        if (((i7 & 1533916891) ^ 306783378) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                        }
                        if ((i4 & 16384) != 0) {
                        }
                        if (i10 != 0) {
                        }
                        i13 = i11;
                        keyboardOptions3 = keyboardOptions2;
                        i12 = i2022;
                        startRestartGroup.endDefaults();
                        startRestartGroup.startReplaceableGroup(571807912);
                        ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                        color = textStyle.getColor();
                        if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        final TextStyle merge2222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                        booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                        AnnotatedString annotatedString2222222 = value.getAnnotatedString();
                        startRestartGroup.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                        changed = startRestartGroup.changed(annotatedString2222222) | startRestartGroup.changed(visualTransformation);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (!changed) {
                        }
                        rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                        startRestartGroup.updateRememberedValue(rememberedValue);
                        startRestartGroup.endReplaceableGroup();
                        final AnnotatedString text2222222 = ((TransformedText) rememberedValue).getText();
                        if (!booleanValue) {
                        }
                        InputPhase inputPhase22222222 = inputPhase;
                        final int i212222222 = i12;
                        Function3<InputPhase, Composer, Integer, Color> function332222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                                return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                            }

                            /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                            public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                composer3.startReplaceableGroup(-1061048422);
                                ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                                TextFieldColors textFieldColors2 = TextFieldColors.this;
                                boolean z6 = z;
                                boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                                MutableInteractionSource mutableInteractionSource = interactionSource;
                                int i233 = (i7 >> 3) & 14;
                                int i24 = i212222222;
                                long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                                composer3.endReplaceableGroup();
                                return m1479unboximpl;
                            }
                        };
                        Typography typography2222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                        subtitle1 = typography2222222.getSubtitle1();
                        TextStyle caption2222222 = typography2222222.getCaption();
                        if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                        }
                        if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                        }
                        z5 = false;
                        TextFieldTransitionScope textFieldTransitionScope22222222 = TextFieldTransitionScope.INSTANCE;
                        startRestartGroup.startReplaceableGroup(571809256);
                        ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                        long color322222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                        if (z5) {
                        }
                        function32 = function3;
                        long j22222222 = color322222222;
                        startRestartGroup.endReplaceableGroup();
                        color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                        if (z5) {
                        }
                        Function3<InputPhase, Composer, Integer, Color> function3422222222 = function32;
                        final int i2222222222 = i12;
                        keyboardOptions4 = keyboardOptions3;
                        final int i2322222222 = i13;
                        composer2 = startRestartGroup;
                        textFieldTransitionScope22222222.m1075TransitionDTcfvLk(inputPhase22222222, j22222222, color2, function3422222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                            /* compiled from: TextFieldImpl.kt */
                            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                            /* loaded from: classes.dex */
                            public /* synthetic */ class WhenMappings {
                                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                static {
                                    int[] iArr = new int[TextFieldType.values().length];
                                    iArr[TextFieldType.Filled.ordinal()] = 1;
                                    iArr[TextFieldType.Outlined.ordinal()] = 2;
                                    $EnumSwitchMapping$0 = iArr;
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(7);
                            }

                            @Override // kotlin.jvm.functions.Function7
                            public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                                m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                            public final void m1057invokeh1eTWw(final float f, final long j222222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                                int i25;
                                ComposableLambda composableLambdaInstance;
                                ComposableLambda composableLambda;
                                long m1479unboximpl;
                                long m1479unboximpl2;
                                ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                                if ((i24 & 14) == 0) {
                                    i25 = (composer3.changed(f) ? 4 : 2) | i24;
                                } else {
                                    i25 = i24;
                                }
                                if ((i24 & 112) == 0) {
                                    i25 |= composer3.changed(j222222222) ? 32 : 16;
                                }
                                if ((i24 & 896) == 0) {
                                    i25 |= composer3.changed(j3) ? 256 : 128;
                                }
                                if ((i24 & 7168) == 0) {
                                    i25 |= composer3.changed(f2) ? 2048 : 1024;
                                }
                                if ((i24 & 57344) == 0) {
                                    i25 |= composer3.changed(f3) ? 16384 : 8192;
                                }
                                final int i26 = i25;
                                if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                    final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                    if (function25 == null) {
                                        composableLambdaInstance = null;
                                    } else {
                                        final boolean z6 = z5;
                                        composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                            public final void invoke(Composer composer4, int i27) {
                                                TextStyle textStyle2;
                                                TextStyle m3169copyHL5avdY;
                                                ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                                if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                    TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                    boolean z7 = z6;
                                                    long j4 = j222222222;
                                                    if (z7) {
                                                        m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                        textStyle2 = m3169copyHL5avdY;
                                                    } else {
                                                        textStyle2 = lerp;
                                                    }
                                                    TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                    return;
                                                }
                                                composer4.skipToGroupEnd();
                                            }
                                        });
                                    }
                                    if (function22 == null || text2222222.length() != 0) {
                                        composableLambda = null;
                                    } else {
                                        final TextFieldColors textFieldColors2 = colors;
                                        final boolean z7 = z;
                                        final int i27 = i7;
                                        final int i28 = i2222222222;
                                        final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                        composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                                invoke(modifier2, composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                                Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                                ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                                if ((i29 & 14) == 0) {
                                                    i29 |= composer4.changed(modifier2) ? 4 : 2;
                                                }
                                                if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                    Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                                    boolean z8 = z7;
                                                    int i30 = i27;
                                                    int i31 = i28;
                                                    Function2<Composer, Integer, Unit> function27 = function26;
                                                    composer4.startReplaceableGroup(-1990474327);
                                                    ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                    MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                    composer4.startReplaceableGroup(1376089394);
                                                    ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume = composer4.consume(localDensity);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    Density density = (Density) consume;
                                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume2 = composer4.consume(localLayoutDirection);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume3 = composer4.consume(localViewConfiguration);
                                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                                    ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                    if (!(composer4.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer4.startReusableNode();
                                                    if (composer4.getInserting()) {
                                                        composer4.createNode(constructor);
                                                    } else {
                                                        composer4.useNode();
                                                    }
                                                    composer4.disableReusing();
                                                    Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                    Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                    Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                    Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                    composer4.enableReusing();
                                                    materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                    composer4.startReplaceableGroup(2058660585);
                                                    composer4.startReplaceableGroup(-1253629305);
                                                    ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                    composer4.startReplaceableGroup(-416783238);
                                                    ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                    TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endNode();
                                                    composer4.endReplaceableGroup();
                                                    composer4.endReplaceableGroup();
                                                    return;
                                                }
                                                composer4.skipToGroupEnd();
                                            }
                                        });
                                    }
                                    final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                    Modifier modifier2 = modifier;
                                    Object valueOf = Boolean.valueOf(z4);
                                    final boolean z8 = z4;
                                    composer3.startReplaceableGroup(-3686552);
                                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                    boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                    Object rememberedValue2 = composer3.rememberedValue();
                                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                            /* JADX INFO: Access modifiers changed from: package-private */
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                invoke2(semanticsPropertyReceiver);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(SemanticsPropertyReceiver semantics) {
                                                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                                if (z8) {
                                                    SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                                }
                                            }
                                        };
                                        composer3.updateRememberedValue(rememberedValue2);
                                    }
                                    composer3.endReplaceableGroup();
                                    Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                    if (colors instanceof TextFieldColorsWithIcons) {
                                        composer3.startReplaceableGroup(-1061045592);
                                        ComposerKt.sourceInformation(composer3, "164@6819L53");
                                        TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                        boolean z9 = z;
                                        boolean z10 = z4;
                                        MutableInteractionSource mutableInteractionSource = interactionSource;
                                        int i29 = (i7 >> 3) & 14;
                                        int i30 = i2222222222;
                                        m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                        composer3.endReplaceableGroup();
                                    } else {
                                        composer3.startReplaceableGroup(-1061045496);
                                        ComposerKt.sourceInformation(composer3, "166@6915L34");
                                        TextFieldColors textFieldColors3 = colors;
                                        boolean z11 = z;
                                        boolean z12 = z4;
                                        int i31 = (i7 >> 3) & 14;
                                        int i32 = i2222222222;
                                        m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                        composer3.endReplaceableGroup();
                                    }
                                    long j4 = m1479unboximpl;
                                    if (colors instanceof TextFieldColorsWithIcons) {
                                        composer3.startReplaceableGroup(-1061045351);
                                        ComposerKt.sourceInformation(composer3, "170@7060L54");
                                        TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                        boolean z13 = z;
                                        boolean z14 = z4;
                                        MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                        int i33 = (i7 >> 3) & 14;
                                        int i34 = i2222222222;
                                        m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                        composer3.endReplaceableGroup();
                                    } else {
                                        composer3.startReplaceableGroup(-1061045254);
                                        ComposerKt.sourceInformation(composer3, "172@7157L35");
                                        TextFieldColors textFieldColors4 = colors;
                                        boolean z15 = z;
                                        boolean z16 = z4;
                                        int i35 = (i7 >> 3) & 14;
                                        int i36 = i2222222222;
                                        m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                        composer3.endReplaceableGroup();
                                    }
                                    long j5 = m1479unboximpl2;
                                    int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                    if (i37 == 1) {
                                        composer3.startReplaceableGroup(-1061045122);
                                        ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                        TextFieldValue textFieldValue = value;
                                        Function1<TextFieldValue, Unit> function1 = onValueChange;
                                        boolean z17 = z;
                                        boolean z18 = z2;
                                        KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                        KeyboardActions keyboardActions2 = keyboardActions;
                                        TextStyle textStyle2 = merge2222222;
                                        boolean z19 = z3;
                                        int i38 = i2322222222;
                                        VisualTransformation visualTransformation2 = visualTransformation;
                                        MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                        Function2<Composer, Integer, Unit> function27 = function23;
                                        Function2<Composer, Integer, Unit> function28 = function24;
                                        TextFieldColors textFieldColors5 = colors;
                                        boolean z20 = z4;
                                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                        int i39 = (i7 >> 3) & 14;
                                        int i40 = i2222222222;
                                        long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                        long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                        TextFieldColors textFieldColors6 = colors;
                                        boolean z21 = z4;
                                        int i41 = i2222222222;
                                        long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                        Shape shape2 = shape;
                                        int i42 = i7;
                                        int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i2222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                        int i44 = i2222222222;
                                        TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                        composer3.endReplaceableGroup();
                                        Unit unit = Unit.INSTANCE;
                                        return;
                                    }
                                    if (i37 == 2) {
                                        composer3.startReplaceableGroup(-1061043715);
                                        ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                        TextFieldColors textFieldColors7 = colors;
                                        boolean z22 = z;
                                        boolean z23 = z4;
                                        MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                        int i45 = (i7 >> 3) & 14;
                                        int i46 = i2222222222;
                                        long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                        long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                        TextFieldColors textFieldColors8 = colors;
                                        boolean z24 = z4;
                                        int i47 = i2222222222;
                                        long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                        TextFieldValue textFieldValue2 = value;
                                        Function1<TextFieldValue, Unit> function12 = onValueChange;
                                        boolean z25 = z;
                                        boolean z26 = z2;
                                        KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                        KeyboardActions keyboardActions3 = keyboardActions;
                                        TextStyle textStyle3 = merge2222222;
                                        boolean z27 = z3;
                                        int i48 = i2322222222;
                                        VisualTransformation visualTransformation3 = visualTransformation;
                                        MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                        Function2<Composer, Integer, Unit> function29 = function23;
                                        Function2<Composer, Integer, Unit> function210 = function24;
                                        Shape shape3 = shape;
                                        int i49 = i7;
                                        int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i2222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                        int i51 = i2222222222;
                                        OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                        composer3.endReplaceableGroup();
                                        Unit unit2 = Unit.INSTANCE;
                                        return;
                                    }
                                    composer3.startReplaceableGroup(-1061042329);
                                    composer3.endReplaceableGroup();
                                    Unit unit3 = Unit.INSTANCE;
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, 1769472);
                        i14 = i13;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i5 |= i18;
                    if ((i4 & 256) == 0) {
                    }
                    i5 |= i17;
                    if ((i4 & 512) == 0) {
                    }
                    i7 = i5;
                    if ((i4 & 1024) != 0) {
                    }
                    if ((i4 & 2048) != 0) {
                    }
                    int i20222 = i8;
                    if ((i4 & 4096) != 0) {
                    }
                    if ((i4 & 8192) == 0) {
                    }
                    if ((57344 & i3) != 0) {
                    }
                    if ((i4 & 32768) == 0) {
                    }
                    i20222 |= i9;
                    i10 = i4 & 65536;
                    if (i10 != 0) {
                    }
                    if ((i4 & 131072) == 0) {
                    }
                    i20222 |= i16;
                    if ((i4 & 262144) != 0) {
                    }
                    i20222 |= i15;
                    if ((i4 & 524288) != 0) {
                    }
                    if (((i7 & 1533916891) ^ 306783378) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                    }
                    if ((i4 & 16384) != 0) {
                    }
                    if (i10 != 0) {
                    }
                    i13 = i11;
                    keyboardOptions3 = keyboardOptions2;
                    i12 = i20222;
                    startRestartGroup.endDefaults();
                    startRestartGroup.startReplaceableGroup(571807912);
                    ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                    color = textStyle.getColor();
                    if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    final TextStyle merge22222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                    booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                    AnnotatedString annotatedString22222222 = value.getAnnotatedString();
                    startRestartGroup.startReplaceableGroup(-3686552);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(annotatedString22222222) | startRestartGroup.changed(visualTransformation);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                    startRestartGroup.updateRememberedValue(rememberedValue);
                    startRestartGroup.endReplaceableGroup();
                    final AnnotatedString text22222222 = ((TransformedText) rememberedValue).getText();
                    if (!booleanValue) {
                    }
                    InputPhase inputPhase222222222 = inputPhase;
                    final int i2122222222 = i12;
                    Function3<InputPhase, Composer, Integer, Color> function3322222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                            return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                        }

                        /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                        public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            composer3.startReplaceableGroup(-1061048422);
                            ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                            TextFieldColors textFieldColors2 = TextFieldColors.this;
                            boolean z6 = z;
                            boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                            MutableInteractionSource mutableInteractionSource = interactionSource;
                            int i233 = (i7 >> 3) & 14;
                            int i24 = i2122222222;
                            long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                            composer3.endReplaceableGroup();
                            return m1479unboximpl;
                        }
                    };
                    Typography typography22222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                    subtitle1 = typography22222222.getSubtitle1();
                    TextStyle caption22222222 = typography22222222.getCaption();
                    if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                    }
                    if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                    }
                    z5 = false;
                    TextFieldTransitionScope textFieldTransitionScope222222222 = TextFieldTransitionScope.INSTANCE;
                    startRestartGroup.startReplaceableGroup(571809256);
                    ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                    long color3222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                    if (z5) {
                    }
                    function32 = function3;
                    long j222222222 = color3222222222;
                    startRestartGroup.endReplaceableGroup();
                    color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                    if (z5) {
                    }
                    Function3<InputPhase, Composer, Integer, Color> function34222222222 = function32;
                    final int i22222222222 = i12;
                    keyboardOptions4 = keyboardOptions3;
                    final int i23222222222 = i13;
                    composer2 = startRestartGroup;
                    textFieldTransitionScope222222222.m1075TransitionDTcfvLk(inputPhase222222222, j222222222, color2, function34222222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                        /* compiled from: TextFieldImpl.kt */
                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        /* loaded from: classes.dex */
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[TextFieldType.values().length];
                                iArr[TextFieldType.Filled.ordinal()] = 1;
                                iArr[TextFieldType.Outlined.ordinal()] = 2;
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(7);
                        }

                        @Override // kotlin.jvm.functions.Function7
                        public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                            m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                        public final void m1057invokeh1eTWw(final float f, final long j2222222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                            int i25;
                            ComposableLambda composableLambdaInstance;
                            ComposableLambda composableLambda;
                            long m1479unboximpl;
                            long m1479unboximpl2;
                            ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                            if ((i24 & 14) == 0) {
                                i25 = (composer3.changed(f) ? 4 : 2) | i24;
                            } else {
                                i25 = i24;
                            }
                            if ((i24 & 112) == 0) {
                                i25 |= composer3.changed(j2222222222) ? 32 : 16;
                            }
                            if ((i24 & 896) == 0) {
                                i25 |= composer3.changed(j3) ? 256 : 128;
                            }
                            if ((i24 & 7168) == 0) {
                                i25 |= composer3.changed(f2) ? 2048 : 1024;
                            }
                            if ((i24 & 57344) == 0) {
                                i25 |= composer3.changed(f3) ? 16384 : 8192;
                            }
                            final int i26 = i25;
                            if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                                final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                                if (function25 == null) {
                                    composableLambdaInstance = null;
                                } else {
                                    final boolean z6 = z5;
                                    composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                        public final void invoke(Composer composer4, int i27) {
                                            TextStyle textStyle2;
                                            TextStyle m3169copyHL5avdY;
                                            ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                            if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                                boolean z7 = z6;
                                                long j4 = j2222222222;
                                                if (z7) {
                                                    m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                    textStyle2 = m3169copyHL5avdY;
                                                } else {
                                                    textStyle2 = lerp;
                                                }
                                                TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                                return;
                                            }
                                            composer4.skipToGroupEnd();
                                        }
                                    });
                                }
                                if (function22 == null || text22222222.length() != 0) {
                                    composableLambda = null;
                                } else {
                                    final TextFieldColors textFieldColors2 = colors;
                                    final boolean z7 = z;
                                    final int i27 = i7;
                                    final int i28 = i22222222222;
                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                    composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                            invoke(modifier2, composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                            Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                            ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                            if ((i29 & 14) == 0) {
                                                i29 |= composer4.changed(modifier2) ? 4 : 2;
                                            }
                                            if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                                Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                                TextFieldColors textFieldColors3 = textFieldColors2;
                                                boolean z8 = z7;
                                                int i30 = i27;
                                                int i31 = i28;
                                                Function2<Composer, Integer, Unit> function27 = function26;
                                                composer4.startReplaceableGroup(-1990474327);
                                                ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                                MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                                composer4.startReplaceableGroup(1376089394);
                                                ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume = composer4.consume(localDensity);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                Density density = (Density) consume;
                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume2 = composer4.consume(localLayoutDirection);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume3 = composer4.consume(localViewConfiguration);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                composer4.disableReusing();
                                                Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                                Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                composer4.enableReusing();
                                                materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                                composer4.startReplaceableGroup(2058660585);
                                                composer4.startReplaceableGroup(-1253629305);
                                                ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                composer4.startReplaceableGroup(-416783238);
                                                ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                                TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                composer4.endNode();
                                                composer4.endReplaceableGroup();
                                                composer4.endReplaceableGroup();
                                                return;
                                            }
                                            composer4.skipToGroupEnd();
                                        }
                                    });
                                }
                                final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                                Modifier modifier2 = modifier;
                                Object valueOf = Boolean.valueOf(z4);
                                final boolean z8 = z4;
                                composer3.startReplaceableGroup(-3686552);
                                ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                                boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                                Object rememberedValue2 = composer3.rememberedValue();
                                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            invoke2(semanticsPropertyReceiver);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(SemanticsPropertyReceiver semantics) {
                                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                            if (z8) {
                                                SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                            }
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue2);
                                }
                                composer3.endReplaceableGroup();
                                Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                                if (colors instanceof TextFieldColorsWithIcons) {
                                    composer3.startReplaceableGroup(-1061045592);
                                    ComposerKt.sourceInformation(composer3, "164@6819L53");
                                    TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                    boolean z9 = z;
                                    boolean z10 = z4;
                                    MutableInteractionSource mutableInteractionSource = interactionSource;
                                    int i29 = (i7 >> 3) & 14;
                                    int i30 = i22222222222;
                                    m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                    composer3.endReplaceableGroup();
                                } else {
                                    composer3.startReplaceableGroup(-1061045496);
                                    ComposerKt.sourceInformation(composer3, "166@6915L34");
                                    TextFieldColors textFieldColors3 = colors;
                                    boolean z11 = z;
                                    boolean z12 = z4;
                                    int i31 = (i7 >> 3) & 14;
                                    int i32 = i22222222222;
                                    m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                    composer3.endReplaceableGroup();
                                }
                                long j4 = m1479unboximpl;
                                if (colors instanceof TextFieldColorsWithIcons) {
                                    composer3.startReplaceableGroup(-1061045351);
                                    ComposerKt.sourceInformation(composer3, "170@7060L54");
                                    TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                    boolean z13 = z;
                                    boolean z14 = z4;
                                    MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                    int i33 = (i7 >> 3) & 14;
                                    int i34 = i22222222222;
                                    m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                    composer3.endReplaceableGroup();
                                } else {
                                    composer3.startReplaceableGroup(-1061045254);
                                    ComposerKt.sourceInformation(composer3, "172@7157L35");
                                    TextFieldColors textFieldColors4 = colors;
                                    boolean z15 = z;
                                    boolean z16 = z4;
                                    int i35 = (i7 >> 3) & 14;
                                    int i36 = i22222222222;
                                    m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                    composer3.endReplaceableGroup();
                                }
                                long j5 = m1479unboximpl2;
                                int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                                if (i37 == 1) {
                                    composer3.startReplaceableGroup(-1061045122);
                                    ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                    TextFieldValue textFieldValue = value;
                                    Function1<TextFieldValue, Unit> function1 = onValueChange;
                                    boolean z17 = z;
                                    boolean z18 = z2;
                                    KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                    KeyboardActions keyboardActions2 = keyboardActions;
                                    TextStyle textStyle2 = merge22222222;
                                    boolean z19 = z3;
                                    int i38 = i23222222222;
                                    VisualTransformation visualTransformation2 = visualTransformation;
                                    MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                    Function2<Composer, Integer, Unit> function27 = function23;
                                    Function2<Composer, Integer, Unit> function28 = function24;
                                    TextFieldColors textFieldColors5 = colors;
                                    boolean z20 = z4;
                                    MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                    int i39 = (i7 >> 3) & 14;
                                    int i40 = i22222222222;
                                    long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                    long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                    TextFieldColors textFieldColors6 = colors;
                                    boolean z21 = z4;
                                    int i41 = i22222222222;
                                    long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                    Shape shape2 = shape;
                                    int i42 = i7;
                                    int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i22222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                    int i44 = i22222222222;
                                    TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                    composer3.endReplaceableGroup();
                                    Unit unit = Unit.INSTANCE;
                                    return;
                                }
                                if (i37 == 2) {
                                    composer3.startReplaceableGroup(-1061043715);
                                    ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                    TextFieldColors textFieldColors7 = colors;
                                    boolean z22 = z;
                                    boolean z23 = z4;
                                    MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                    int i45 = (i7 >> 3) & 14;
                                    int i46 = i22222222222;
                                    long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                    long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                    TextFieldColors textFieldColors8 = colors;
                                    boolean z24 = z4;
                                    int i47 = i22222222222;
                                    long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                    TextFieldValue textFieldValue2 = value;
                                    Function1<TextFieldValue, Unit> function12 = onValueChange;
                                    boolean z25 = z;
                                    boolean z26 = z2;
                                    KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                    KeyboardActions keyboardActions3 = keyboardActions;
                                    TextStyle textStyle3 = merge22222222;
                                    boolean z27 = z3;
                                    int i48 = i23222222222;
                                    VisualTransformation visualTransformation3 = visualTransformation;
                                    MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                    Function2<Composer, Integer, Unit> function29 = function23;
                                    Function2<Composer, Integer, Unit> function210 = function24;
                                    Shape shape3 = shape;
                                    int i49 = i7;
                                    int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i22222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                    int i51 = i22222222222;
                                    OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                    composer3.endReplaceableGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                    return;
                                }
                                composer3.startReplaceableGroup(-1061042329);
                                composer3.endReplaceableGroup();
                                Unit unit3 = Unit.INSTANCE;
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, 1769472);
                    i14 = i13;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                if ((i4 & 128) != 0) {
                }
                i5 |= i18;
                if ((i4 & 256) == 0) {
                }
                i5 |= i17;
                if ((i4 & 512) == 0) {
                }
                i7 = i5;
                if ((i4 & 1024) != 0) {
                }
                if ((i4 & 2048) != 0) {
                }
                int i202222 = i8;
                if ((i4 & 4096) != 0) {
                }
                if ((i4 & 8192) == 0) {
                }
                if ((57344 & i3) != 0) {
                }
                if ((i4 & 32768) == 0) {
                }
                i202222 |= i9;
                i10 = i4 & 65536;
                if (i10 != 0) {
                }
                if ((i4 & 131072) == 0) {
                }
                i202222 |= i16;
                if ((i4 & 262144) != 0) {
                }
                i202222 |= i15;
                if ((i4 & 524288) != 0) {
                }
                if (((i7 & 1533916891) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if ((i4 & 16384) != 0) {
                }
                if (i10 != 0) {
                }
                i13 = i11;
                keyboardOptions3 = keyboardOptions2;
                i12 = i202222;
                startRestartGroup.endDefaults();
                startRestartGroup.startReplaceableGroup(571807912);
                ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
                color = textStyle.getColor();
                if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
                }
                startRestartGroup.endReplaceableGroup();
                final TextStyle merge222222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
                booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
                AnnotatedString annotatedString222222222 = value.getAnnotatedString();
                startRestartGroup.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                changed = startRestartGroup.changed(annotatedString222222222) | startRestartGroup.changed(visualTransformation);
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue = visualTransformation.filter(value.getAnnotatedString());
                startRestartGroup.updateRememberedValue(rememberedValue);
                startRestartGroup.endReplaceableGroup();
                final AnnotatedString text222222222 = ((TransformedText) rememberedValue).getText();
                if (!booleanValue) {
                }
                InputPhase inputPhase2222222222 = inputPhase;
                final int i21222222222 = i12;
                Function3<InputPhase, Composer, Integer, Color> function33222222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                        return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                    }

                    /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                    public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        composer3.startReplaceableGroup(-1061048422);
                        ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                        TextFieldColors textFieldColors2 = TextFieldColors.this;
                        boolean z6 = z;
                        boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                        MutableInteractionSource mutableInteractionSource = interactionSource;
                        int i233 = (i7 >> 3) & 14;
                        int i24 = i21222222222;
                        long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                        composer3.endReplaceableGroup();
                        return m1479unboximpl;
                    }
                };
                Typography typography222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
                subtitle1 = typography222222222.getSubtitle1();
                TextStyle caption222222222 = typography222222222.getCaption();
                if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                }
                if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
                }
                z5 = false;
                TextFieldTransitionScope textFieldTransitionScope2222222222 = TextFieldTransitionScope.INSTANCE;
                startRestartGroup.startReplaceableGroup(571809256);
                ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
                long color32222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
                if (z5) {
                }
                function32 = function3;
                long j2222222222 = color32222222222;
                startRestartGroup.endReplaceableGroup();
                color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
                if (z5) {
                }
                Function3<InputPhase, Composer, Integer, Color> function342222222222 = function32;
                final int i222222222222 = i12;
                keyboardOptions4 = keyboardOptions3;
                final int i232222222222 = i13;
                composer2 = startRestartGroup;
                textFieldTransitionScope2222222222.m1075TransitionDTcfvLk(inputPhase2222222222, j2222222222, color2, function342222222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                    /* compiled from: TextFieldImpl.kt */
                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                    /* loaded from: classes.dex */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[TextFieldType.values().length];
                            iArr[TextFieldType.Filled.ordinal()] = 1;
                            iArr[TextFieldType.Outlined.ordinal()] = 2;
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(7);
                    }

                    @Override // kotlin.jvm.functions.Function7
                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                        m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                    public final void m1057invokeh1eTWw(final float f, final long j22222222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                        int i25;
                        ComposableLambda composableLambdaInstance;
                        ComposableLambda composableLambda;
                        long m1479unboximpl;
                        long m1479unboximpl2;
                        ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                        if ((i24 & 14) == 0) {
                            i25 = (composer3.changed(f) ? 4 : 2) | i24;
                        } else {
                            i25 = i24;
                        }
                        if ((i24 & 112) == 0) {
                            i25 |= composer3.changed(j22222222222) ? 32 : 16;
                        }
                        if ((i24 & 896) == 0) {
                            i25 |= composer3.changed(j3) ? 256 : 128;
                        }
                        if ((i24 & 7168) == 0) {
                            i25 |= composer3.changed(f2) ? 2048 : 1024;
                        }
                        if ((i24 & 57344) == 0) {
                            i25 |= composer3.changed(f3) ? 16384 : 8192;
                        }
                        final int i26 = i25;
                        if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                            final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                            if (function25 == null) {
                                composableLambdaInstance = null;
                            } else {
                                final boolean z6 = z5;
                                composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                    public final void invoke(Composer composer4, int i27) {
                                        TextStyle textStyle2;
                                        TextStyle m3169copyHL5avdY;
                                        ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                        if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                            TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                            boolean z7 = z6;
                                            long j4 = j22222222222;
                                            if (z7) {
                                                m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                                textStyle2 = m3169copyHL5avdY;
                                            } else {
                                                textStyle2 = lerp;
                                            }
                                            TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                            return;
                                        }
                                        composer4.skipToGroupEnd();
                                    }
                                });
                            }
                            if (function22 == null || text222222222.length() != 0) {
                                composableLambda = null;
                            } else {
                                final TextFieldColors textFieldColors2 = colors;
                                final boolean z7 = z;
                                final int i27 = i7;
                                final int i28 = i222222222222;
                                final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                                composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                        invoke(modifier2, composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                        Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                        ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                        if ((i29 & 14) == 0) {
                                            i29 |= composer4.changed(modifier2) ? 4 : 2;
                                        }
                                        if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                            Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                            TextFieldColors textFieldColors3 = textFieldColors2;
                                            boolean z8 = z7;
                                            int i30 = i27;
                                            int i31 = i28;
                                            Function2<Composer, Integer, Unit> function27 = function26;
                                            composer4.startReplaceableGroup(-1990474327);
                                            ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                            MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                            composer4.startReplaceableGroup(1376089394);
                                            ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume = composer4.consume(localDensity);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            Density density = (Density) consume;
                                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume2 = composer4.consume(localLayoutDirection);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                            ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume3 = composer4.consume(localViewConfiguration);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer4.startReusableNode();
                                            if (composer4.getInserting()) {
                                                composer4.createNode(constructor);
                                            } else {
                                                composer4.useNode();
                                            }
                                            composer4.disableReusing();
                                            Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                            Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                            composer4.enableReusing();
                                            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                            composer4.startReplaceableGroup(2058660585);
                                            composer4.startReplaceableGroup(-1253629305);
                                            ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            composer4.startReplaceableGroup(-416783238);
                                            ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                            TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                            composer4.endReplaceableGroup();
                                            composer4.endReplaceableGroup();
                                            composer4.endReplaceableGroup();
                                            composer4.endNode();
                                            composer4.endReplaceableGroup();
                                            composer4.endReplaceableGroup();
                                            return;
                                        }
                                        composer4.skipToGroupEnd();
                                    }
                                });
                            }
                            final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                            Modifier modifier2 = modifier;
                            Object valueOf = Boolean.valueOf(z4);
                            final boolean z8 = z4;
                            composer3.startReplaceableGroup(-3686552);
                            ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                            boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                            Object rememberedValue2 = composer3.rememberedValue();
                            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(SemanticsPropertyReceiver semantics) {
                                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                        if (z8) {
                                            SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                        }
                                    }
                                };
                                composer3.updateRememberedValue(rememberedValue2);
                            }
                            composer3.endReplaceableGroup();
                            Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                            if (colors instanceof TextFieldColorsWithIcons) {
                                composer3.startReplaceableGroup(-1061045592);
                                ComposerKt.sourceInformation(composer3, "164@6819L53");
                                TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                                boolean z9 = z;
                                boolean z10 = z4;
                                MutableInteractionSource mutableInteractionSource = interactionSource;
                                int i29 = (i7 >> 3) & 14;
                                int i30 = i222222222222;
                                m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                                composer3.endReplaceableGroup();
                            } else {
                                composer3.startReplaceableGroup(-1061045496);
                                ComposerKt.sourceInformation(composer3, "166@6915L34");
                                TextFieldColors textFieldColors3 = colors;
                                boolean z11 = z;
                                boolean z12 = z4;
                                int i31 = (i7 >> 3) & 14;
                                int i32 = i222222222222;
                                m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                                composer3.endReplaceableGroup();
                            }
                            long j4 = m1479unboximpl;
                            if (colors instanceof TextFieldColorsWithIcons) {
                                composer3.startReplaceableGroup(-1061045351);
                                ComposerKt.sourceInformation(composer3, "170@7060L54");
                                TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                                boolean z13 = z;
                                boolean z14 = z4;
                                MutableInteractionSource mutableInteractionSource2 = interactionSource;
                                int i33 = (i7 >> 3) & 14;
                                int i34 = i222222222222;
                                m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                                composer3.endReplaceableGroup();
                            } else {
                                composer3.startReplaceableGroup(-1061045254);
                                ComposerKt.sourceInformation(composer3, "172@7157L35");
                                TextFieldColors textFieldColors4 = colors;
                                boolean z15 = z;
                                boolean z16 = z4;
                                int i35 = (i7 >> 3) & 14;
                                int i36 = i222222222222;
                                m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                                composer3.endReplaceableGroup();
                            }
                            long j5 = m1479unboximpl2;
                            int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                            if (i37 == 1) {
                                composer3.startReplaceableGroup(-1061045122);
                                ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                                TextFieldValue textFieldValue = value;
                                Function1<TextFieldValue, Unit> function1 = onValueChange;
                                boolean z17 = z;
                                boolean z18 = z2;
                                KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                KeyboardActions keyboardActions2 = keyboardActions;
                                TextStyle textStyle2 = merge222222222;
                                boolean z19 = z3;
                                int i38 = i232222222222;
                                VisualTransformation visualTransformation2 = visualTransformation;
                                MutableInteractionSource mutableInteractionSource3 = interactionSource;
                                Function2<Composer, Integer, Unit> function27 = function23;
                                Function2<Composer, Integer, Unit> function28 = function24;
                                TextFieldColors textFieldColors5 = colors;
                                boolean z20 = z4;
                                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                                int i39 = (i7 >> 3) & 14;
                                int i40 = i222222222222;
                                long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                                long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                TextFieldColors textFieldColors6 = colors;
                                boolean z21 = z4;
                                int i41 = i222222222222;
                                long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                                Shape shape2 = shape;
                                int i42 = i7;
                                int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                int i44 = i222222222222;
                                TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                                composer3.endReplaceableGroup();
                                Unit unit = Unit.INSTANCE;
                                return;
                            }
                            if (i37 == 2) {
                                composer3.startReplaceableGroup(-1061043715);
                                ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                                TextFieldColors textFieldColors7 = colors;
                                boolean z22 = z;
                                boolean z23 = z4;
                                MutableInteractionSource mutableInteractionSource5 = interactionSource;
                                int i45 = (i7 >> 3) & 14;
                                int i46 = i222222222222;
                                long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                                long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                                TextFieldColors textFieldColors8 = colors;
                                boolean z24 = z4;
                                int i47 = i222222222222;
                                long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                                TextFieldValue textFieldValue2 = value;
                                Function1<TextFieldValue, Unit> function12 = onValueChange;
                                boolean z25 = z;
                                boolean z26 = z2;
                                KeyboardOptions keyboardOptions6 = keyboardOptions4;
                                KeyboardActions keyboardActions3 = keyboardActions;
                                TextStyle textStyle3 = merge222222222;
                                boolean z27 = z3;
                                int i48 = i232222222222;
                                VisualTransformation visualTransformation3 = visualTransformation;
                                MutableInteractionSource mutableInteractionSource6 = interactionSource;
                                Function2<Composer, Integer, Unit> function29 = function23;
                                Function2<Composer, Integer, Unit> function210 = function24;
                                Shape shape3 = shape;
                                int i49 = i7;
                                int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                                int i51 = i222222222222;
                                OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                                composer3.endReplaceableGroup();
                                Unit unit2 = Unit.INSTANCE;
                                return;
                            }
                            composer3.startReplaceableGroup(-1061042329);
                            composer3.endReplaceableGroup();
                            Unit unit3 = Unit.INSTANCE;
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, 1769472);
                i14 = i13;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i5 |= i6;
            if ((i4 & 64) != 0) {
            }
            if ((i4 & 128) != 0) {
            }
            i5 |= i18;
            if ((i4 & 256) == 0) {
            }
            i5 |= i17;
            if ((i4 & 512) == 0) {
            }
            i7 = i5;
            if ((i4 & 1024) != 0) {
            }
            if ((i4 & 2048) != 0) {
            }
            int i2022222 = i8;
            if ((i4 & 4096) != 0) {
            }
            if ((i4 & 8192) == 0) {
            }
            if ((57344 & i3) != 0) {
            }
            if ((i4 & 32768) == 0) {
            }
            i2022222 |= i9;
            i10 = i4 & 65536;
            if (i10 != 0) {
            }
            if ((i4 & 131072) == 0) {
            }
            i2022222 |= i16;
            if ((i4 & 262144) != 0) {
            }
            i2022222 |= i15;
            if ((i4 & 524288) != 0) {
            }
            if (((i7 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if ((i4 & 16384) != 0) {
            }
            if (i10 != 0) {
            }
            i13 = i11;
            keyboardOptions3 = keyboardOptions2;
            i12 = i2022222;
            startRestartGroup.endDefaults();
            startRestartGroup.startReplaceableGroup(571807912);
            ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
            color = textStyle.getColor();
            if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
            }
            startRestartGroup.endReplaceableGroup();
            final TextStyle merge2222222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
            booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
            AnnotatedString annotatedString2222222222 = value.getAnnotatedString();
            startRestartGroup.startReplaceableGroup(-3686552);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(annotatedString2222222222) | startRestartGroup.changed(visualTransformation);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue = visualTransformation.filter(value.getAnnotatedString());
            startRestartGroup.updateRememberedValue(rememberedValue);
            startRestartGroup.endReplaceableGroup();
            final AnnotatedString text2222222222 = ((TransformedText) rememberedValue).getText();
            if (!booleanValue) {
            }
            InputPhase inputPhase22222222222 = inputPhase;
            final int i212222222222 = i12;
            Function3<InputPhase, Composer, Integer, Color> function332222222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                    return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
                }

                /* renamed from: invoke-XeAY9LY, reason: not valid java name */
                public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    composer3.startReplaceableGroup(-1061048422);
                    ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                    TextFieldColors textFieldColors2 = TextFieldColors.this;
                    boolean z6 = z;
                    boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                    MutableInteractionSource mutableInteractionSource = interactionSource;
                    int i233 = (i7 >> 3) & 14;
                    int i24 = i212222222222;
                    long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                    composer3.endReplaceableGroup();
                    return m1479unboximpl;
                }
            };
            Typography typography2222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
            subtitle1 = typography2222222222.getSubtitle1();
            TextStyle caption2222222222 = typography2222222222.getCaption();
            if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
            }
            if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
            }
            z5 = false;
            TextFieldTransitionScope textFieldTransitionScope22222222222 = TextFieldTransitionScope.INSTANCE;
            startRestartGroup.startReplaceableGroup(571809256);
            ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
            long color322222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
            if (z5) {
            }
            function32 = function3;
            long j22222222222 = color322222222222;
            startRestartGroup.endReplaceableGroup();
            color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
            if (z5) {
            }
            Function3<InputPhase, Composer, Integer, Color> function3422222222222 = function32;
            final int i2222222222222 = i12;
            keyboardOptions4 = keyboardOptions3;
            final int i2322222222222 = i13;
            composer2 = startRestartGroup;
            textFieldTransitionScope22222222222.m1075TransitionDTcfvLk(inputPhase22222222222, j22222222222, color2, function3422222222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

                /* compiled from: TextFieldImpl.kt */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                /* loaded from: classes.dex */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[TextFieldType.values().length];
                        iArr[TextFieldType.Filled.ordinal()] = 1;
                        iArr[TextFieldType.Outlined.ordinal()] = 2;
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(7);
                }

                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                    m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
                public final void m1057invokeh1eTWw(final float f, final long j222222222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                    int i25;
                    ComposableLambda composableLambdaInstance;
                    ComposableLambda composableLambda;
                    long m1479unboximpl;
                    long m1479unboximpl2;
                    ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                    if ((i24 & 14) == 0) {
                        i25 = (composer3.changed(f) ? 4 : 2) | i24;
                    } else {
                        i25 = i24;
                    }
                    if ((i24 & 112) == 0) {
                        i25 |= composer3.changed(j222222222222) ? 32 : 16;
                    }
                    if ((i24 & 896) == 0) {
                        i25 |= composer3.changed(j3) ? 256 : 128;
                    }
                    if ((i24 & 7168) == 0) {
                        i25 |= composer3.changed(f2) ? 2048 : 1024;
                    }
                    if ((i24 & 57344) == 0) {
                        i25 |= composer3.changed(f3) ? 16384 : 8192;
                    }
                    final int i26 = i25;
                    if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                        final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                        if (function25 == null) {
                            composableLambdaInstance = null;
                        } else {
                            final boolean z6 = z5;
                            composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                                public final void invoke(Composer composer4, int i27) {
                                    TextStyle textStyle2;
                                    TextStyle m3169copyHL5avdY;
                                    ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                    if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                        TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                        boolean z7 = z6;
                                        long j4 = j222222222222;
                                        if (z7) {
                                            m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                            textStyle2 = m3169copyHL5avdY;
                                        } else {
                                            textStyle2 = lerp;
                                        }
                                        TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                        return;
                                    }
                                    composer4.skipToGroupEnd();
                                }
                            });
                        }
                        if (function22 == null || text2222222222.length() != 0) {
                            composableLambda = null;
                        } else {
                            final TextFieldColors textFieldColors2 = colors;
                            final boolean z7 = z;
                            final int i27 = i7;
                            final int i28 = i2222222222222;
                            final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                            composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                    invoke(modifier2, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                    Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                    ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                    if ((i29 & 14) == 0) {
                                        i29 |= composer4.changed(modifier2) ? 4 : 2;
                                    }
                                    if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                        Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                        TextFieldColors textFieldColors3 = textFieldColors2;
                                        boolean z8 = z7;
                                        int i30 = i27;
                                        int i31 = i28;
                                        Function2<Composer, Integer, Unit> function27 = function26;
                                        composer4.startReplaceableGroup(-1990474327);
                                        ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                        composer4.startReplaceableGroup(1376089394);
                                        ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume = composer4.consume(localDensity);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        Density density = (Density) consume;
                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume2 = composer4.consume(localLayoutDirection);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                        ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                        Object consume3 = composer4.consume(localViewConfiguration);
                                        ComposerKt.sourceInformationMarkerEnd(composer4);
                                        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer4.startReusableNode();
                                        if (composer4.getInserting()) {
                                            composer4.createNode(constructor);
                                        } else {
                                            composer4.useNode();
                                        }
                                        composer4.disableReusing();
                                        Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                        Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                        composer4.enableReusing();
                                        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                        composer4.startReplaceableGroup(2058660585);
                                        composer4.startReplaceableGroup(-1253629305);
                                        ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        composer4.startReplaceableGroup(-416783238);
                                        ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                        TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                        composer4.endReplaceableGroup();
                                        composer4.endReplaceableGroup();
                                        composer4.endReplaceableGroup();
                                        composer4.endNode();
                                        composer4.endReplaceableGroup();
                                        composer4.endReplaceableGroup();
                                        return;
                                    }
                                    composer4.skipToGroupEnd();
                                }
                            });
                        }
                        final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                        Modifier modifier2 = modifier;
                        Object valueOf = Boolean.valueOf(z4);
                        final boolean z8 = z4;
                        composer3.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                        boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                        Object rememberedValue2 = composer3.rememberedValue();
                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                    if (z8) {
                                        SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                    }
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue2);
                        }
                        composer3.endReplaceableGroup();
                        Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                        if (colors instanceof TextFieldColorsWithIcons) {
                            composer3.startReplaceableGroup(-1061045592);
                            ComposerKt.sourceInformation(composer3, "164@6819L53");
                            TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                            boolean z9 = z;
                            boolean z10 = z4;
                            MutableInteractionSource mutableInteractionSource = interactionSource;
                            int i29 = (i7 >> 3) & 14;
                            int i30 = i2222222222222;
                            m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                            composer3.endReplaceableGroup();
                        } else {
                            composer3.startReplaceableGroup(-1061045496);
                            ComposerKt.sourceInformation(composer3, "166@6915L34");
                            TextFieldColors textFieldColors3 = colors;
                            boolean z11 = z;
                            boolean z12 = z4;
                            int i31 = (i7 >> 3) & 14;
                            int i32 = i2222222222222;
                            m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                            composer3.endReplaceableGroup();
                        }
                        long j4 = m1479unboximpl;
                        if (colors instanceof TextFieldColorsWithIcons) {
                            composer3.startReplaceableGroup(-1061045351);
                            ComposerKt.sourceInformation(composer3, "170@7060L54");
                            TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                            boolean z13 = z;
                            boolean z14 = z4;
                            MutableInteractionSource mutableInteractionSource2 = interactionSource;
                            int i33 = (i7 >> 3) & 14;
                            int i34 = i2222222222222;
                            m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                            composer3.endReplaceableGroup();
                        } else {
                            composer3.startReplaceableGroup(-1061045254);
                            ComposerKt.sourceInformation(composer3, "172@7157L35");
                            TextFieldColors textFieldColors4 = colors;
                            boolean z15 = z;
                            boolean z16 = z4;
                            int i35 = (i7 >> 3) & 14;
                            int i36 = i2222222222222;
                            m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                            composer3.endReplaceableGroup();
                        }
                        long j5 = m1479unboximpl2;
                        int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                        if (i37 == 1) {
                            composer3.startReplaceableGroup(-1061045122);
                            ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                            TextFieldValue textFieldValue = value;
                            Function1<TextFieldValue, Unit> function1 = onValueChange;
                            boolean z17 = z;
                            boolean z18 = z2;
                            KeyboardOptions keyboardOptions5 = keyboardOptions4;
                            KeyboardActions keyboardActions2 = keyboardActions;
                            TextStyle textStyle2 = merge2222222222;
                            boolean z19 = z3;
                            int i38 = i2322222222222;
                            VisualTransformation visualTransformation2 = visualTransformation;
                            MutableInteractionSource mutableInteractionSource3 = interactionSource;
                            Function2<Composer, Integer, Unit> function27 = function23;
                            Function2<Composer, Integer, Unit> function28 = function24;
                            TextFieldColors textFieldColors5 = colors;
                            boolean z20 = z4;
                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                            int i39 = (i7 >> 3) & 14;
                            int i40 = i2222222222222;
                            long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                            long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                            TextFieldColors textFieldColors6 = colors;
                            boolean z21 = z4;
                            int i41 = i2222222222222;
                            long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                            Shape shape2 = shape;
                            int i42 = i7;
                            int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i2222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                            int i44 = i2222222222222;
                            TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                            composer3.endReplaceableGroup();
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                        if (i37 == 2) {
                            composer3.startReplaceableGroup(-1061043715);
                            ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                            TextFieldColors textFieldColors7 = colors;
                            boolean z22 = z;
                            boolean z23 = z4;
                            MutableInteractionSource mutableInteractionSource5 = interactionSource;
                            int i45 = (i7 >> 3) & 14;
                            int i46 = i2222222222222;
                            long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                            long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i2222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                            TextFieldColors textFieldColors8 = colors;
                            boolean z24 = z4;
                            int i47 = i2222222222222;
                            long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                            TextFieldValue textFieldValue2 = value;
                            Function1<TextFieldValue, Unit> function12 = onValueChange;
                            boolean z25 = z;
                            boolean z26 = z2;
                            KeyboardOptions keyboardOptions6 = keyboardOptions4;
                            KeyboardActions keyboardActions3 = keyboardActions;
                            TextStyle textStyle3 = merge2222222222;
                            boolean z27 = z3;
                            int i48 = i2322222222222;
                            VisualTransformation visualTransformation3 = visualTransformation;
                            MutableInteractionSource mutableInteractionSource6 = interactionSource;
                            Function2<Composer, Integer, Unit> function29 = function23;
                            Function2<Composer, Integer, Unit> function210 = function24;
                            Shape shape3 = shape;
                            int i49 = i7;
                            int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i2222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                            int i51 = i2222222222222;
                            OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                            composer3.endReplaceableGroup();
                            Unit unit2 = Unit.INSTANCE;
                            return;
                        }
                        composer3.startReplaceableGroup(-1061042329);
                        composer3.endReplaceableGroup();
                        Unit unit3 = Unit.INSTANCE;
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }), composer2, 1769472);
            i14 = i13;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i4 & 8) == 0) {
        }
        int i192 = 8192;
        if ((i4 & 16) == 0) {
        }
        if ((i4 & 32) == 0) {
        }
        i5 |= i6;
        if ((i4 & 64) != 0) {
        }
        if ((i4 & 128) != 0) {
        }
        i5 |= i18;
        if ((i4 & 256) == 0) {
        }
        i5 |= i17;
        if ((i4 & 512) == 0) {
        }
        i7 = i5;
        if ((i4 & 1024) != 0) {
        }
        if ((i4 & 2048) != 0) {
        }
        int i20222222 = i8;
        if ((i4 & 4096) != 0) {
        }
        if ((i4 & 8192) == 0) {
        }
        if ((57344 & i3) != 0) {
        }
        if ((i4 & 32768) == 0) {
        }
        i20222222 |= i9;
        i10 = i4 & 65536;
        if (i10 != 0) {
        }
        if ((i4 & 131072) == 0) {
        }
        i20222222 |= i16;
        if ((i4 & 262144) != 0) {
        }
        i20222222 |= i15;
        if ((i4 & 524288) != 0) {
        }
        if (((i7 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if ((i4 & 16384) != 0) {
        }
        if (i10 != 0) {
        }
        i13 = i11;
        keyboardOptions3 = keyboardOptions2;
        i12 = i20222222;
        startRestartGroup.endDefaults();
        startRestartGroup.startReplaceableGroup(571807912);
        ComposerKt.sourceInformation(startRestartGroup, "*87@3403L18");
        color = textStyle.getColor();
        if (color == Color.INSTANCE.m1505getUnspecified0d7_KjU()) {
        }
        startRestartGroup.endReplaceableGroup();
        final TextStyle merge22222222222 = textStyle.merge(new TextStyle(color, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262142, null));
        booleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, startRestartGroup, (i12 >> 21) & 14).getValue().booleanValue();
        AnnotatedString annotatedString22222222222 = value.getAnnotatedString();
        startRestartGroup.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(annotatedString22222222222) | startRestartGroup.changed(visualTransformation);
        rememberedValue = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue = visualTransformation.filter(value.getAnnotatedString());
        startRestartGroup.updateRememberedValue(rememberedValue);
        startRestartGroup.endReplaceableGroup();
        final AnnotatedString text22222222222 = ((TransformedText) rememberedValue).getText();
        if (!booleanValue) {
        }
        InputPhase inputPhase222222222222 = inputPhase;
        final int i2122222222222 = i12;
        Function3<InputPhase, Composer, Integer, Color> function3322222222222 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$labelColor$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Color invoke(InputPhase inputPhase3, Composer composer3, Integer num) {
                return Color.m1459boximpl(m1058invokeXeAY9LY(inputPhase3, composer3, num.intValue()));
            }

            /* renamed from: invoke-XeAY9LY, reason: not valid java name */
            public final long m1058invokeXeAY9LY(InputPhase it, Composer composer3, int i223) {
                Intrinsics.checkNotNullParameter(it, "it");
                composer3.startReplaceableGroup(-1061048422);
                ComposerKt.sourceInformation(composer3, "C102@3985L273:TextFieldImpl.kt#jmzs0o");
                TextFieldColors textFieldColors2 = TextFieldColors.this;
                boolean z6 = z;
                boolean z7 = it == InputPhase.UnfocusedEmpty ? false : z4;
                MutableInteractionSource mutableInteractionSource = interactionSource;
                int i233 = (i7 >> 3) & 14;
                int i24 = i2122222222222;
                long m1479unboximpl = textFieldColors2.labelColor(z6, z7, mutableInteractionSource, composer3, i233 | ((i24 >> 15) & 896) | ((i24 >> 18) & 7168)).getValue().m1479unboximpl();
                composer3.endReplaceableGroup();
                return m1479unboximpl;
            }
        };
        Typography typography22222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6);
        subtitle1 = typography22222222222.getSubtitle1();
        TextStyle caption22222222222 = typography22222222222.getCaption();
        if (Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
        }
        if (!Color.m1470equalsimpl0(subtitle1.getColor(), Color.INSTANCE.m1505getUnspecified0d7_KjU())) {
        }
        z5 = false;
        TextFieldTransitionScope textFieldTransitionScope222222222222 = TextFieldTransitionScope.INSTANCE;
        startRestartGroup.startReplaceableGroup(571809256);
        ComposerKt.sourceInformation(startRestartGroup, "*120@4738L10,121@4830L22");
        long color3222222222222 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getCaption().getColor();
        if (z5) {
        }
        function32 = function3;
        long j222222222222 = color3222222222222;
        startRestartGroup.endReplaceableGroup();
        color2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, 6).getSubtitle1().getColor();
        if (z5) {
        }
        Function3<InputPhase, Composer, Integer, Color> function34222222222222 = function32;
        final int i22222222222222 = i12;
        keyboardOptions4 = keyboardOptions3;
        final int i23222222222222 = i13;
        composer2 = startRestartGroup;
        textFieldTransitionScope222222222222.m1075TransitionDTcfvLk(inputPhase222222222222, j222222222222, color2, function34222222222222, function2 != null, ComposableLambdaKt.composableLambda(composer2, -819891562, true, new Function7<Float, Color, Color, Dp, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3

            /* compiled from: TextFieldImpl.kt */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            /* loaded from: classes.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[TextFieldType.values().length];
                    iArr[TextFieldType.Filled.ordinal()] = 1;
                    iArr[TextFieldType.Outlined.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(7);
            }

            @Override // kotlin.jvm.functions.Function7
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Color color4, Color color5, Dp dp, Float f2, Composer composer3, Integer num) {
                m1057invokeh1eTWw(f.floatValue(), color4.m1479unboximpl(), color5.m1479unboximpl(), dp.m3426unboximpl(), f2.floatValue(), composer3, num.intValue());
                return Unit.INSTANCE;
            }

            /* renamed from: invoke-h1eT-Ww, reason: not valid java name */
            public final void m1057invokeh1eTWw(final float f, final long j2222222222222, final long j3, float f2, final float f3, Composer composer3, int i24) {
                int i25;
                ComposableLambda composableLambdaInstance;
                ComposableLambda composableLambda;
                long m1479unboximpl;
                long m1479unboximpl2;
                ComposerKt.sourceInformation(composer3, "CP(2,3:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.unit.Dp)160@6600L30,161@6682L43:TextFieldImpl.kt#jmzs0o");
                if ((i24 & 14) == 0) {
                    i25 = (composer3.changed(f) ? 4 : 2) | i24;
                } else {
                    i25 = i24;
                }
                if ((i24 & 112) == 0) {
                    i25 |= composer3.changed(j2222222222222) ? 32 : 16;
                }
                if ((i24 & 896) == 0) {
                    i25 |= composer3.changed(j3) ? 256 : 128;
                }
                if ((i24 & 7168) == 0) {
                    i25 |= composer3.changed(f2) ? 2048 : 1024;
                }
                if ((i24 & 57344) == 0) {
                    i25 |= composer3.changed(f3) ? 16384 : 8192;
                }
                final int i26 = i25;
                if (((i26 & 374491) ^ 74898) != 0 || !composer3.getSkipping()) {
                    final Function2<? super Composer, ? super Integer, Unit> function25 = function2;
                    if (function25 == null) {
                        composableLambdaInstance = null;
                    } else {
                        final boolean z6 = z5;
                        composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-985537120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedLabel$1$1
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

                            public final void invoke(Composer composer4, int i27) {
                                TextStyle textStyle2;
                                TextStyle m3169copyHL5avdY;
                                ComposerKt.sourceInformation(composer4, "C*134@5426L10,135@5482L10,140@5693L55:TextFieldImpl.kt#jmzs0o");
                                if (((i27 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                    TextStyle lerp = TextStyleKt.lerp(MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getCaption(), f);
                                    boolean z7 = z6;
                                    long j4 = j2222222222222;
                                    if (z7) {
                                        m3169copyHL5avdY = lerp.m3169copyHL5avdY((r44 & 1) != 0 ? lerp.getColor() : j4, (r44 & 2) != 0 ? lerp.getFontSize() : 0L, (r44 & 4) != 0 ? lerp.fontWeight : null, (r44 & 8) != 0 ? lerp.getFontStyle() : null, (r44 & 16) != 0 ? lerp.getFontSynthesis() : null, (r44 & 32) != 0 ? lerp.fontFamily : null, (r44 & 64) != 0 ? lerp.fontFeatureSettings : null, (r44 & 128) != 0 ? lerp.getLetterSpacing() : 0L, (r44 & 256) != 0 ? lerp.getBaselineShift() : null, (r44 & 512) != 0 ? lerp.textGeometricTransform : null, (r44 & 1024) != 0 ? lerp.localeList : null, (r44 & 2048) != 0 ? lerp.getBackground() : 0L, (r44 & 4096) != 0 ? lerp.textDecoration : null, (r44 & 8192) != 0 ? lerp.shadow : null, (r44 & 16384) != 0 ? lerp.getTextAlign() : null, (r44 & 32768) != 0 ? lerp.getTextDirection() : null, (r44 & 65536) != 0 ? lerp.getLineHeight() : 0L, (r44 & 131072) != 0 ? lerp.textIndent : null);
                                        textStyle2 = m3169copyHL5avdY;
                                    } else {
                                        textStyle2 = lerp;
                                    }
                                    TextFieldImplKt.m1056DecorationeuL9pac(j3, textStyle2, null, function25, composer4, ((i26 >> 6) & 14) | 384, 0);
                                    return;
                                }
                                composer4.skipToGroupEnd();
                            }
                        });
                    }
                    if (function22 == null || text22222222222.length() != 0) {
                        composableLambda = null;
                    } else {
                        final TextFieldColors textFieldColors2 = colors;
                        final boolean z7 = z;
                        final int i27 = i7;
                        final int i28 = i22222222222222;
                        final Function2<? super Composer, ? super Integer, Unit> function26 = function22;
                        composableLambda = ComposableLambdaKt.composableLambda(composer3, -819891782, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$decoratedPlaceholder$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier2, Composer composer4, Integer num) {
                                invoke(modifier2, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Modifier modifier2, Composer composer4, int i29) {
                                Intrinsics.checkNotNullParameter(modifier2, "modifier");
                                ComposerKt.sourceInformation(composer4, "C147@5974L341:TextFieldImpl.kt#jmzs0o");
                                if ((i29 & 14) == 0) {
                                    i29 |= composer4.changed(modifier2) ? 4 : 2;
                                }
                                if (((i29 & 91) ^ 18) != 0 || !composer4.getSkipping()) {
                                    Modifier alpha = AlphaKt.alpha(modifier2, f3);
                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                    boolean z8 = z7;
                                    int i30 = i27;
                                    int i31 = i28;
                                    Function2<Composer, Integer, Unit> function27 = function26;
                                    composer4.startReplaceableGroup(-1990474327);
                                    ComposerKt.sourceInformation(composer4, "C(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
                                    MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer4, 0);
                                    composer4.startReplaceableGroup(1376089394);
                                    ComposerKt.sourceInformation(composer4, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume = composer4.consume(localDensity);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    Density density = (Density) consume;
                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume2 = composer4.consume(localLayoutDirection);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 103361330, "C:CompositionLocal.kt#9igjgp");
                                    Object consume3 = composer4.consume(localViewConfiguration);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(alpha);
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                        composer4.createNode(constructor);
                                    } else {
                                        composer4.useNode();
                                    }
                                    composer4.disableReusing();
                                    Composer m1115constructorimpl = Updater.m1115constructorimpl(composer4);
                                    Updater.m1122setimpl(m1115constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                    Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                    Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                    composer4.enableReusing();
                                    materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer4)), composer4, 0);
                                    composer4.startReplaceableGroup(2058660585);
                                    composer4.startReplaceableGroup(-1253629305);
                                    ComposerKt.sourceInformation(composer4, "C72@3384L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    composer4.startReplaceableGroup(-416783238);
                                    ComposerKt.sourceInformation(composer4, "C149@6108L25,150@6196L10,148@6046L247:TextFieldImpl.kt#jmzs0o");
                                    TextFieldImplKt.m1056DecorationeuL9pac(textFieldColors3.placeholderColor(z8, composer4, ((i30 >> 3) & 14) | ((i31 >> 24) & 112)).getValue().m1479unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, function27, composer4, (i30 >> 18) & 7168, 4);
                                    composer4.endReplaceableGroup();
                                    composer4.endReplaceableGroup();
                                    composer4.endReplaceableGroup();
                                    composer4.endNode();
                                    composer4.endReplaceableGroup();
                                    composer4.endReplaceableGroup();
                                    return;
                                }
                                composer4.skipToGroupEnd();
                            }
                        });
                    }
                    final String m1016getString4foXLRw = Strings_androidKt.m1016getString4foXLRw(Strings.INSTANCE.m1013getDefaultErrorMessageUdPEhr4(), composer3, 6);
                    Modifier modifier2 = modifier;
                    Object valueOf = Boolean.valueOf(z4);
                    final boolean z8 = z4;
                    composer3.startReplaceableGroup(-3686552);
                    ComposerKt.sourceInformation(composer3, "C(remember)P(1,2):Composables.kt#9igjgp");
                    boolean changed2 = composer3.changed(valueOf) | composer3.changed(m1016getString4foXLRw);
                    Object rememberedValue2 = composer3.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$TextFieldImpl$3$textFieldModifier$1$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semantics) {
                                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                if (z8) {
                                    SemanticsPropertiesKt.error(semantics, m1016getString4foXLRw);
                                }
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue2);
                    }
                    composer3.endReplaceableGroup();
                    Modifier semantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) rememberedValue2, 1, null);
                    if (colors instanceof TextFieldColorsWithIcons) {
                        composer3.startReplaceableGroup(-1061045592);
                        ComposerKt.sourceInformation(composer3, "164@6819L53");
                        TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                        boolean z9 = z;
                        boolean z10 = z4;
                        MutableInteractionSource mutableInteractionSource = interactionSource;
                        int i29 = (i7 >> 3) & 14;
                        int i30 = i22222222222222;
                        m1479unboximpl = textFieldColorsWithIcons.leadingIconColor(z9, z10, mutableInteractionSource, composer3, ((i30 >> 15) & 896) | i29 | ((i30 >> 3) & 112)).getValue().m1479unboximpl();
                        composer3.endReplaceableGroup();
                    } else {
                        composer3.startReplaceableGroup(-1061045496);
                        ComposerKt.sourceInformation(composer3, "166@6915L34");
                        TextFieldColors textFieldColors3 = colors;
                        boolean z11 = z;
                        boolean z12 = z4;
                        int i31 = (i7 >> 3) & 14;
                        int i32 = i22222222222222;
                        m1479unboximpl = textFieldColors3.leadingIconColor(z11, z12, composer3, i31 | ((i32 >> 3) & 112) | ((i32 >> 21) & 896)).getValue().m1479unboximpl();
                        composer3.endReplaceableGroup();
                    }
                    long j4 = m1479unboximpl;
                    if (colors instanceof TextFieldColorsWithIcons) {
                        composer3.startReplaceableGroup(-1061045351);
                        ComposerKt.sourceInformation(composer3, "170@7060L54");
                        TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                        boolean z13 = z;
                        boolean z14 = z4;
                        MutableInteractionSource mutableInteractionSource2 = interactionSource;
                        int i33 = (i7 >> 3) & 14;
                        int i34 = i22222222222222;
                        m1479unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z13, z14, mutableInteractionSource2, composer3, ((i34 >> 15) & 896) | i33 | ((i34 >> 3) & 112)).getValue().m1479unboximpl();
                        composer3.endReplaceableGroup();
                    } else {
                        composer3.startReplaceableGroup(-1061045254);
                        ComposerKt.sourceInformation(composer3, "172@7157L35");
                        TextFieldColors textFieldColors4 = colors;
                        boolean z15 = z;
                        boolean z16 = z4;
                        int i35 = (i7 >> 3) & 14;
                        int i36 = i22222222222222;
                        m1479unboximpl2 = textFieldColors4.trailingIconColor(z15, z16, composer3, i35 | ((i36 >> 3) & 112) | ((i36 >> 21) & 896)).getValue().m1479unboximpl();
                        composer3.endReplaceableGroup();
                    }
                    long j5 = m1479unboximpl2;
                    int i37 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i37 == 1) {
                        composer3.startReplaceableGroup(-1061045122);
                        ComposerKt.sourceInformation(composer3, "199@8366L51,200@8470L24,201@8543L20,177@7286L1336");
                        TextFieldValue textFieldValue = value;
                        Function1<TextFieldValue, Unit> function1 = onValueChange;
                        boolean z17 = z;
                        boolean z18 = z2;
                        KeyboardOptions keyboardOptions5 = keyboardOptions4;
                        KeyboardActions keyboardActions2 = keyboardActions;
                        TextStyle textStyle2 = merge22222222222;
                        boolean z19 = z3;
                        int i38 = i23222222222222;
                        VisualTransformation visualTransformation2 = visualTransformation;
                        MutableInteractionSource mutableInteractionSource3 = interactionSource;
                        Function2<Composer, Integer, Unit> function27 = function23;
                        Function2<Composer, Integer, Unit> function28 = function24;
                        TextFieldColors textFieldColors5 = colors;
                        boolean z20 = z4;
                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                        int i39 = (i7 >> 3) & 14;
                        int i40 = i22222222222222;
                        long m1479unboximpl3 = textFieldColors5.indicatorColor(z17, z20, mutableInteractionSource4, composer3, ((i40 >> 18) & 7168) | i39 | ((i40 >> 3) & 112) | ((i40 >> 15) & 896)).getValue().m1479unboximpl();
                        long m1479unboximpl4 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                        TextFieldColors textFieldColors6 = colors;
                        boolean z21 = z4;
                        int i41 = i22222222222222;
                        long m1479unboximpl5 = textFieldColors6.cursorColor(z21, composer3, ((i41 >> 24) & 112) | ((i41 >> 6) & 14)).getValue().m1479unboximpl();
                        Shape shape2 = shape;
                        int i42 = i7;
                        int i43 = ((i42 << 6) & 57344) | ((i42 >> 6) & 112) | ((i42 >> 6) & 896) | ((i42 << 6) & 7168) | ((i22222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                        int i44 = i22222222222222;
                        TextFieldKt.m1062TextFieldLayoutuBqXD2s(semantics$default, textFieldValue, function1, z17, z18, keyboardOptions5, keyboardActions2, textStyle2, z19, i38, visualTransformation2, mutableInteractionSource3, composableLambda, composableLambdaInstance, function27, function28, j4, j5, f, f2, m1479unboximpl3, m1479unboximpl4, m1479unboximpl5, shape2, composer3, i43 | ((i44 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i44 << 9) & 1879048192), ((i44 >> 9) & 14) | ((i44 >> 18) & 112) | ((i44 << 12) & 57344) | ((i44 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i44 >> 15) & 7168, 0);
                        composer3.endReplaceableGroup();
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    if (i37 == 2) {
                        composer3.startReplaceableGroup(-1061043715);
                        ComposerKt.sourceInformation(composer3, "228@9781L51,230@9920L24,231@9993L20,206@8693L1344");
                        TextFieldColors textFieldColors7 = colors;
                        boolean z22 = z;
                        boolean z23 = z4;
                        MutableInteractionSource mutableInteractionSource5 = interactionSource;
                        int i45 = (i7 >> 3) & 14;
                        int i46 = i22222222222222;
                        long m1479unboximpl6 = textFieldColors7.indicatorColor(z22, z23, mutableInteractionSource5, composer3, ((i46 >> 18) & 7168) | i45 | ((i46 >> 3) & 112) | ((i46 >> 15) & 896)).getValue().m1479unboximpl();
                        long m1479unboximpl7 = colors.backgroundColor(z, composer3, ((i7 >> 3) & 14) | ((i22222222222222 >> 24) & 112)).getValue().m1479unboximpl();
                        TextFieldColors textFieldColors8 = colors;
                        boolean z24 = z4;
                        int i47 = i22222222222222;
                        long m1479unboximpl8 = textFieldColors8.cursorColor(z24, composer3, ((i47 >> 24) & 112) | ((i47 >> 6) & 14)).getValue().m1479unboximpl();
                        TextFieldValue textFieldValue2 = value;
                        Function1<TextFieldValue, Unit> function12 = onValueChange;
                        boolean z25 = z;
                        boolean z26 = z2;
                        KeyboardOptions keyboardOptions6 = keyboardOptions4;
                        KeyboardActions keyboardActions3 = keyboardActions;
                        TextStyle textStyle3 = merge22222222222;
                        boolean z27 = z3;
                        int i48 = i23222222222222;
                        VisualTransformation visualTransformation3 = visualTransformation;
                        MutableInteractionSource mutableInteractionSource6 = interactionSource;
                        Function2<Composer, Integer, Unit> function29 = function23;
                        Function2<Composer, Integer, Unit> function210 = function24;
                        Shape shape3 = shape;
                        int i49 = i7;
                        int i50 = ((i49 << 6) & 57344) | ((i49 >> 6) & 112) | ((i49 >> 6) & 896) | ((i49 << 6) & 7168) | ((i22222222222222 << 3) & Opcodes.ASM7) | (KeyboardActions.$stable << 18);
                        int i51 = i22222222222222;
                        OutlinedTextFieldKt.m951OutlinedTextFieldLayoutuBqXD2s(semantics$default, textFieldValue2, function12, z25, z26, keyboardOptions6, keyboardActions3, textStyle3, z27, i48, visualTransformation3, mutableInteractionSource6, composableLambda, composableLambdaInstance, function29, function210, j4, j5, f, f2, m1479unboximpl6, m1479unboximpl8, m1479unboximpl7, shape3, composer3, i50 | ((i51 << 3) & 3670016) | ((i7 << 6) & 234881024) | ((i51 << 9) & 1879048192), ((i51 >> 9) & 14) | ((i51 >> 18) & 112) | ((i51 << 12) & 57344) | ((i51 << 12) & Opcodes.ASM7) | ((i26 << 24) & 234881024) | ((i26 << 18) & 1879048192), (i51 >> 15) & 7168, 0);
                        composer3.endReplaceableGroup();
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    composer3.startReplaceableGroup(-1061042329);
                    composer3.endReplaceableGroup();
                    Unit unit3 = Unit.INSTANCE;
                    return;
                }
                composer3.skipToGroupEnd();
            }
        }), composer2, 1769472);
        i14 = i13;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0053  */
    /* renamed from: Decoration-euL9pac, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1056DecorationeuL9pac(final long j, TextStyle textStyle, Float f, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        TextStyle textStyle2;
        int i4;
        final Float f2;
        final int i5;
        TextStyle textStyle3;
        final TextStyle textStyle4;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-2009952923);
        ComposerKt.sourceInformation(startRestartGroup, "C(Decoration)P(2:c#ui.graphics.Color,3,1):TextFieldImpl.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            textStyle2 = textStyle;
            i3 |= startRestartGroup.changed(textStyle2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                f2 = f;
                i3 |= startRestartGroup.changed(f2) ? 256 : 128;
                if ((i2 & 8) != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    i3 |= startRestartGroup.changed(content) ? 2048 : 1024;
                }
                i5 = i3;
                if (((i5 & 5851) ^ 1170) == 0 || !startRestartGroup.getSkipping()) {
                    textStyle3 = i6 != 0 ? null : textStyle2;
                    Float f3 = i4 != 0 ? null : f2;
                    final Float f4 = f3;
                    ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(startRestartGroup, -819900927, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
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

                        public final void invoke(Composer composer2, int i7) {
                            ComposerKt.sourceInformation(composer2, "C249@10393L476:TextFieldImpl.kt#jmzs0o");
                            if (((i7 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m1459boximpl(j))};
                                final Float f5 = f4;
                                final Function2<Composer, Integer, Unit> function2 = content;
                                final int i8 = i5;
                                final long j2 = j;
                                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer2, -819900843, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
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

                                    public final void invoke(Composer composer3, int i9) {
                                        ComposerKt.sourceInformation(composer3, "C:TextFieldImpl.kt#jmzs0o");
                                        if (((i9 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                            if (f5 != null) {
                                                composer3.startReplaceableGroup(-452621457);
                                                ComposerKt.sourceInformation(composer3, "251@10517L142");
                                                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(f5)}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                                composer3.endReplaceableGroup();
                                                return;
                                            }
                                            composer3.startReplaceableGroup(-452621277);
                                            ComposerKt.sourceInformation(composer3, "256@10697L148");
                                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1471getAlphaimpl(j2)))}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                            composer3.endReplaceableGroup();
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, 56);
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    if (textStyle3 != null) {
                        startRestartGroup.startReplaceableGroup(-2009952190);
                        ComposerKt.sourceInformation(startRestartGroup, "263@10904L46");
                        TextKt.ProvideTextStyle(textStyle3, composableLambda, startRestartGroup, ((i5 >> 3) & 14) | 48);
                    } else {
                        startRestartGroup.startReplaceableGroup(-2009952138);
                        ComposerKt.sourceInformation(startRestartGroup, "263@10956L18");
                        composableLambda.invoke(startRestartGroup, 6);
                    }
                    startRestartGroup.endReplaceableGroup();
                    textStyle4 = textStyle3;
                    f2 = f3;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    textStyle4 = textStyle2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                }
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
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

                    public final void invoke(Composer composer2, int i7) {
                        TextFieldImplKt.m1056DecorationeuL9pac(j, textStyle4, f2, content, composer2, i | 1, i2);
                    }
                });
                return;
            }
            f2 = f;
            if ((i2 & 8) != 0) {
            }
            i5 = i3;
            if (((i5 & 5851) ^ 1170) == 0) {
            }
            if (i6 != 0) {
            }
            if (i4 != 0) {
            }
            final Float f42 = f3;
            ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(startRestartGroup, -819900927, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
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

                public final void invoke(Composer composer2, int i7) {
                    ComposerKt.sourceInformation(composer2, "C249@10393L476:TextFieldImpl.kt#jmzs0o");
                    if (((i7 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m1459boximpl(j))};
                        final Float f5 = f42;
                        final Function2<? super Composer, ? super Integer, Unit> function2 = content;
                        final int i8 = i5;
                        final long j2 = j;
                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer2, -819900843, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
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

                            public final void invoke(Composer composer3, int i9) {
                                ComposerKt.sourceInformation(composer3, "C:TextFieldImpl.kt#jmzs0o");
                                if (((i9 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                    if (f5 != null) {
                                        composer3.startReplaceableGroup(-452621457);
                                        ComposerKt.sourceInformation(composer3, "251@10517L142");
                                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(f5)}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                        composer3.endReplaceableGroup();
                                        return;
                                    }
                                    composer3.startReplaceableGroup(-452621277);
                                    ComposerKt.sourceInformation(composer3, "256@10697L148");
                                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1471getAlphaimpl(j2)))}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                    composer3.endReplaceableGroup();
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, 56);
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            if (textStyle3 != null) {
            }
            startRestartGroup.endReplaceableGroup();
            textStyle4 = textStyle3;
            f2 = f3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        textStyle2 = textStyle;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f2 = f;
        if ((i2 & 8) != 0) {
        }
        i5 = i3;
        if (((i5 & 5851) ^ 1170) == 0) {
        }
        if (i6 != 0) {
        }
        if (i4 != 0) {
        }
        final Float f422 = f3;
        ComposableLambda composableLambda22 = ComposableLambdaKt.composableLambda(startRestartGroup, -819900927, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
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

            public final void invoke(Composer composer2, int i7) {
                ComposerKt.sourceInformation(composer2, "C249@10393L476:TextFieldImpl.kt#jmzs0o");
                if (((i7 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                    ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m1459boximpl(j))};
                    final Float f5 = f422;
                    final Function2<? super Composer, ? super Integer, Unit> function2 = content;
                    final int i8 = i5;
                    final long j2 = j;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer2, -819900843, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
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

                        public final void invoke(Composer composer3, int i9) {
                            ComposerKt.sourceInformation(composer3, "C:TextFieldImpl.kt#jmzs0o");
                            if (((i9 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                if (f5 != null) {
                                    composer3.startReplaceableGroup(-452621457);
                                    ComposerKt.sourceInformation(composer3, "251@10517L142");
                                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(f5)}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                    composer3.endReplaceableGroup();
                                    return;
                                }
                                composer3.startReplaceableGroup(-452621277);
                                ComposerKt.sourceInformation(composer3, "256@10697L148");
                                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1471getAlphaimpl(j2)))}, function2, composer3, ((i8 >> 6) & 112) | 8);
                                composer3.endReplaceableGroup();
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, 56);
                    return;
                }
                composer2.skipToGroupEnd();
            }
        });
        if (textStyle3 != null) {
        }
        startRestartGroup.endReplaceableGroup();
        textStyle4 = textStyle3;
        f2 = f3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final int widthOrZero(Placeable placeable) {
        if (placeable == null) {
            return 0;
        }
        return placeable.getWidth();
    }

    public static final int heightOrZero(Placeable placeable) {
        if (placeable == null) {
            return 0;
        }
        return placeable.getHeight();
    }

    public static final Object getLayoutId(IntrinsicMeasurable intrinsicMeasurable) {
        Intrinsics.checkNotNullParameter(intrinsicMeasurable, "<this>");
        Object parentData = intrinsicMeasurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData == null) {
            return null;
        }
        return layoutIdParentData.getLayoutId();
    }

    static {
        float f = 48;
        IconDefaultSizeModifier = SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, Dp.m3412constructorimpl(f), Dp.m3412constructorimpl(f));
    }

    public static final long getZeroConstraints() {
        return ZeroConstraints;
    }

    public static final float getTextFieldPadding() {
        return TextFieldPadding;
    }

    public static final float getHorizontalIconPadding() {
        return HorizontalIconPadding;
    }

    public static final Modifier getIconDefaultSizeModifier() {
        return IconDefaultSizeModifier;
    }
}
