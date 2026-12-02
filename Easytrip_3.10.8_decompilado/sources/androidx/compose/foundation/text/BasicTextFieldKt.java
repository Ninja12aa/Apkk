package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: BasicTextField.kt */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010\"\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020#2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010$¨\u0006%"}, d2 = {"BasicTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BasicTextFieldKt {
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01b7, code lost:
    
        if (r0.changed(r50) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function1, MutableInteractionSource mutableInteractionSource, Brush brush, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2, final int i3, final int i4) {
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
        boolean z4;
        boolean z5;
        KeyboardActions keyboardActions2;
        MutableInteractionSource mutableInteractionSource2;
        boolean z6;
        int i18;
        Modifier modifier2;
        SolidColor solidColor;
        boolean z7;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        Brush brush2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        Modifier modifier3;
        int i19;
        Function1<? super TextLayoutResult, Unit> function12;
        VisualTransformation visualTransformation2;
        int i20;
        Object rememberedValue;
        boolean z8;
        int i21;
        KeyboardOptions keyboardOptions3;
        boolean changed;
        Object rememberedValue2;
        final boolean z9;
        final Modifier modifier4;
        TextStyle textStyle3;
        VisualTransformation visualTransformation3;
        Function1<? super TextLayoutResult, Unit> function13;
        MutableInteractionSource mutableInteractionSource3;
        KeyboardOptions keyboardOptions4;
        final boolean z10;
        final boolean z11;
        int i22;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(1483891357);
        ComposerKt.sourceInformation(startRestartGroup, "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)133@7729L39,138@7996L57,143@8194L137,141@8123L744:BasicTextField.kt#423gt5");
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
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & Opcodes.ASM7) == 0) {
                    i5 |= startRestartGroup.changed(textStyle) ? 131072 : 65536;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i5 |= startRestartGroup.changed(keyboardOptions) ? 1048576 : 524288;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i5 |= startRestartGroup.changed(keyboardActions) ? 8388608 : 4194304;
                }
                i11 = i4 & 256;
                if (i11 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(z3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(i) ? 536870912 : 268435456;
                }
                i13 = i4 & 1024;
                if (i13 != 0) {
                    i14 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    i14 = i3 | (startRestartGroup.changed(visualTransformation) ? 4 : 2);
                } else {
                    i14 = i3;
                }
                i15 = i4 & 2048;
                if (i15 != 0) {
                    i14 |= 48;
                } else if ((i3 & 112) == 0) {
                    i14 |= startRestartGroup.changed(function1) ? 32 : 16;
                }
                int i25 = i14;
                i16 = i4 & 4096;
                if (i16 != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) == 0) {
                    i25 |= startRestartGroup.changed(mutableInteractionSource) ? 256 : 128;
                    if ((i3 & 7168) == 0) {
                        if ((i4 & 8192) != 0) {
                        }
                        i24 = 1024;
                        i25 |= i24;
                    }
                    i17 = i4 & 16384;
                    if (i17 == 0) {
                        i25 |= CpioConstants.C_ISBLK;
                    } else if ((i3 & 57344) == 0) {
                        i25 |= startRestartGroup.changed(function3) ? 16384 : 8192;
                    }
                    if (((i5 & 1533916891) ^ 306783378) == 0 || ((i25 & 46811) ^ 9362) != 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i23 == 0 ? Modifier.INSTANCE : modifier;
                            z4 = i6 == 0 ? true : z;
                            z5 = i7 == 0 ? false : z2;
                            TextStyle textStyle4 = i8 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                            KeyboardOptions keyboardOptions5 = i9 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                            keyboardActions2 = i10 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                            boolean z12 = i11 == 0 ? false : z3;
                            int i26 = i12 == 0 ? Integer.MAX_VALUE : i;
                            VisualTransformation none = i13 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                            BasicTextFieldKt$BasicTextField$1 basicTextFieldKt$BasicTextField$1 = i15 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$1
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
                            if (i16 == 0) {
                                startRestartGroup.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                Object rememberedValue3 = startRestartGroup.rememberedValue();
                                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    startRestartGroup.updateRememberedValue(rememberedValue3);
                                }
                                startRestartGroup.endReplaceableGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) rememberedValue3;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i4 & 8192) == 0) {
                                z6 = z12;
                                i18 = i26;
                                modifier2 = companion;
                                solidColor = new SolidColor(Color.INSTANCE.m1495getBlack0d7_KjU(), null);
                                i25 &= -7169;
                            } else {
                                z6 = z12;
                                i18 = i26;
                                modifier2 = companion;
                                solidColor = brush;
                            }
                            if (i17 == 0) {
                                z7 = z6;
                                function32 = ComposableSingletons$BasicTextFieldKt.INSTANCE.m578getLambda1$foundation_release();
                            } else {
                                z7 = z6;
                                function32 = function3;
                            }
                            brush2 = solidColor;
                            textStyle2 = textStyle4;
                            keyboardOptions2 = keyboardOptions5;
                            modifier3 = modifier2;
                            i19 = i25;
                            function12 = basicTextFieldKt$BasicTextField$1;
                            visualTransformation2 = none;
                            i20 = i18;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i4 & 8192) != 0) {
                                i25 &= -7169;
                            }
                            modifier3 = modifier;
                            z4 = z;
                            z5 = z2;
                            textStyle2 = textStyle;
                            keyboardOptions2 = keyboardOptions;
                            keyboardActions2 = keyboardActions;
                            z7 = z3;
                            i20 = i;
                            visualTransformation2 = visualTransformation;
                            mutableInteractionSource2 = mutableInteractionSource;
                            brush2 = brush;
                            function32 = function3;
                            i19 = i25;
                            function12 = function1;
                        }
                        startRestartGroup.endDefaults();
                        int i27 = i20;
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            z8 = z5;
                            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(value, 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        } else {
                            z8 = z5;
                        }
                        startRestartGroup.endReplaceableGroup();
                        final MutableState mutableState = (MutableState) rememberedValue;
                        TextFieldValue m3269copy3r_uNRQ$default = TextFieldValue.m3269copy3r_uNRQ$default(m571BasicTextField$lambda2(mutableState), value, 0L, (TextRange) null, 6, (Object) null);
                        ImeOptions imeOptions$foundation_release = keyboardOptions2.toImeOptions$foundation_release(z7);
                        boolean z13 = !z7;
                        if (z7) {
                            i21 = i27;
                            keyboardOptions3 = keyboardOptions2;
                        } else {
                            keyboardOptions3 = keyboardOptions2;
                            i21 = 1;
                        }
                        startRestartGroup.startReplaceableGroup(-3686095);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                        boolean z14 = z7;
                        changed = startRestartGroup.changed(mutableState) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                        boolean z15 = z4;
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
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
                        int i28 = i19 << 12;
                        int i29 = (i5 & 896) | ((i5 >> 6) & 7168) | (i28 & 57344) | (i28 & Opcodes.ASM7) | (3670016 & i28) | (i28 & 29360128);
                        int i30 = (i5 >> 18) & 112;
                        int i31 = i5 >> 3;
                        CoreTextFieldKt.CoreTextField(m3269copy3r_uNRQ$default, (Function1) rememberedValue2, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource2, brush2, z13, i21, imeOptions$foundation_release, keyboardActions2, z15, z8, function32, startRestartGroup, i29, (i31 & 7168) | i30 | (i31 & 896) | (i19 & 57344), 0);
                        z9 = z8;
                        modifier4 = modifier3;
                        textStyle3 = textStyle2;
                        visualTransformation3 = visualTransformation2;
                        function13 = function12;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        keyboardOptions4 = keyboardOptions3;
                        z10 = z14;
                        z11 = z15;
                        i22 = i27;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        modifier4 = modifier;
                        z11 = z;
                        z9 = z2;
                        textStyle3 = textStyle;
                        keyboardOptions4 = keyboardOptions;
                        keyboardActions2 = keyboardActions;
                        z10 = z3;
                        i22 = i;
                        visualTransformation3 = visualTransformation;
                        function13 = function1;
                        mutableInteractionSource3 = mutableInteractionSource;
                        brush2 = brush;
                        function32 = function3;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        return;
                    }
                    final TextStyle textStyle5 = textStyle3;
                    final KeyboardOptions keyboardOptions6 = keyboardOptions4;
                    final KeyboardActions keyboardActions3 = keyboardActions2;
                    final int i32 = i22;
                    final VisualTransformation visualTransformation4 = visualTransformation3;
                    final Function1<? super TextLayoutResult, Unit> function14 = function13;
                    final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                    final Brush brush3 = brush2;
                    final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33 = function32;
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4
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

                        public final void invoke(Composer composer2, int i33) {
                            BasicTextFieldKt.BasicTextField(value, onValueChange, modifier4, z11, z9, textStyle5, keyboardOptions6, keyboardActions3, z10, i32, visualTransformation4, function14, mutableInteractionSource4, brush3, function33, composer2, i2 | 1, i3, i4);
                        }
                    });
                    return;
                }
                if ((i3 & 7168) == 0) {
                }
                i17 = i4 & 16384;
                if (i17 == 0) {
                }
                if (((i5 & 1533916891) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i23 == 0) {
                }
                if (i6 == 0) {
                }
                if (i7 == 0) {
                }
                if (i8 == 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                if (i12 == 0) {
                }
                if (i13 == 0) {
                }
                if (i15 == 0) {
                }
                if (i16 == 0) {
                }
                if ((i4 & 8192) == 0) {
                }
                if (i17 == 0) {
                }
                brush2 = solidColor;
                textStyle2 = textStyle4;
                keyboardOptions2 = keyboardOptions5;
                modifier3 = modifier2;
                i19 = i25;
                function12 = basicTextFieldKt$BasicTextField$1;
                visualTransformation2 = none;
                i20 = i18;
                startRestartGroup.endDefaults();
                int i272 = i20;
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                final MutableState<TextFieldValue> mutableState2 = (MutableState) rememberedValue;
                TextFieldValue m3269copy3r_uNRQ$default2 = TextFieldValue.m3269copy3r_uNRQ$default(m571BasicTextField$lambda2(mutableState2), value, 0L, (TextRange) null, 6, (Object) null);
                ImeOptions imeOptions$foundation_release2 = keyboardOptions2.toImeOptions$foundation_release(z7);
                boolean z132 = !z7;
                if (z7) {
                }
                startRestartGroup.startReplaceableGroup(-3686095);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                boolean z142 = z7;
                changed = startRestartGroup.changed(mutableState2) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                boolean z152 = z4;
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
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
                int i282 = i19 << 12;
                int i292 = (i5 & 896) | ((i5 >> 6) & 7168) | (i282 & 57344) | (i282 & Opcodes.ASM7) | (3670016 & i282) | (i282 & 29360128);
                int i302 = (i5 >> 18) & 112;
                int i312 = i5 >> 3;
                CoreTextFieldKt.CoreTextField(m3269copy3r_uNRQ$default2, (Function1) rememberedValue2, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource2, brush2, z132, i21, imeOptions$foundation_release2, keyboardActions2, z152, z8, function32, startRestartGroup, i292, (i312 & 7168) | i302 | (i312 & 896) | (i19 & 57344), 0);
                z9 = z8;
                modifier4 = modifier3;
                textStyle3 = textStyle2;
                visualTransformation3 = visualTransformation2;
                function13 = function12;
                mutableInteractionSource3 = mutableInteractionSource2;
                keyboardOptions4 = keyboardOptions3;
                z10 = z142;
                z11 = z152;
                i22 = i272;
                endRestartGroup = startRestartGroup.endRestartGroup();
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
            i10 = i4 & 128;
            if (i10 != 0) {
            }
            i11 = i4 & 256;
            if (i11 != 0) {
            }
            i12 = i4 & 512;
            if (i12 != 0) {
            }
            i13 = i4 & 1024;
            if (i13 != 0) {
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
            }
            int i252 = i14;
            i16 = i4 & 4096;
            if (i16 != 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            i17 = i4 & 16384;
            if (i17 == 0) {
            }
            if (((i5 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i23 == 0) {
            }
            if (i6 == 0) {
            }
            if (i7 == 0) {
            }
            if (i8 == 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i11 == 0) {
            }
            if (i12 == 0) {
            }
            if (i13 == 0) {
            }
            if (i15 == 0) {
            }
            if (i16 == 0) {
            }
            if ((i4 & 8192) == 0) {
            }
            if (i17 == 0) {
            }
            brush2 = solidColor;
            textStyle2 = textStyle4;
            keyboardOptions2 = keyboardOptions5;
            modifier3 = modifier2;
            i19 = i252;
            function12 = basicTextFieldKt$BasicTextField$1;
            visualTransformation2 = none;
            i20 = i18;
            startRestartGroup.endDefaults();
            int i2722 = i20;
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue != Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            final MutableState<TextFieldValue> mutableState22 = (MutableState) rememberedValue;
            TextFieldValue m3269copy3r_uNRQ$default22 = TextFieldValue.m3269copy3r_uNRQ$default(m571BasicTextField$lambda2(mutableState22), value, 0L, (TextRange) null, 6, (Object) null);
            ImeOptions imeOptions$foundation_release22 = keyboardOptions2.toImeOptions$foundation_release(z7);
            boolean z1322 = !z7;
            if (z7) {
            }
            startRestartGroup.startReplaceableGroup(-3686095);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
            boolean z1422 = z7;
            changed = startRestartGroup.changed(mutableState22) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
            boolean z1522 = z4;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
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
            int i2822 = i19 << 12;
            int i2922 = (i5 & 896) | ((i5 >> 6) & 7168) | (i2822 & 57344) | (i2822 & Opcodes.ASM7) | (3670016 & i2822) | (i2822 & 29360128);
            int i3022 = (i5 >> 18) & 112;
            int i3122 = i5 >> 3;
            CoreTextFieldKt.CoreTextField(m3269copy3r_uNRQ$default22, (Function1) rememberedValue2, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource2, brush2, z1322, i21, imeOptions$foundation_release22, keyboardActions2, z1522, z8, function32, startRestartGroup, i2922, (i3122 & 7168) | i3022 | (i3122 & 896) | (i19 & 57344), 0);
            z9 = z8;
            modifier4 = modifier3;
            textStyle3 = textStyle2;
            visualTransformation3 = visualTransformation2;
            function13 = function12;
            mutableInteractionSource3 = mutableInteractionSource2;
            keyboardOptions4 = keyboardOptions3;
            z10 = z1422;
            z11 = z1522;
            i22 = i2722;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i6 = i4 & 8;
        int i242 = 2048;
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
        i10 = i4 & 128;
        if (i10 != 0) {
        }
        i11 = i4 & 256;
        if (i11 != 0) {
        }
        i12 = i4 & 512;
        if (i12 != 0) {
        }
        i13 = i4 & 1024;
        if (i13 != 0) {
        }
        i15 = i4 & 2048;
        if (i15 != 0) {
        }
        int i2522 = i14;
        i16 = i4 & 4096;
        if (i16 != 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        i17 = i4 & 16384;
        if (i17 == 0) {
        }
        if (((i5 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i23 == 0) {
        }
        if (i6 == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i11 == 0) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        if (i15 == 0) {
        }
        if (i16 == 0) {
        }
        if ((i4 & 8192) == 0) {
        }
        if (i17 == 0) {
        }
        brush2 = solidColor;
        textStyle2 = textStyle4;
        keyboardOptions2 = keyboardOptions5;
        modifier3 = modifier2;
        i19 = i2522;
        function12 = basicTextFieldKt$BasicTextField$1;
        visualTransformation2 = none;
        i20 = i18;
        startRestartGroup.endDefaults();
        int i27222 = i20;
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        final MutableState<TextFieldValue> mutableState222 = (MutableState) rememberedValue;
        TextFieldValue m3269copy3r_uNRQ$default222 = TextFieldValue.m3269copy3r_uNRQ$default(m571BasicTextField$lambda2(mutableState222), value, 0L, (TextRange) null, 6, (Object) null);
        ImeOptions imeOptions$foundation_release222 = keyboardOptions2.toImeOptions$foundation_release(z7);
        boolean z13222 = !z7;
        if (z7) {
        }
        startRestartGroup.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean z14222 = z7;
        changed = startRestartGroup.changed(mutableState222) | startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
        boolean z15222 = z4;
        rememberedValue2 = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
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
                mutableState222.setValue(it);
                if (Intrinsics.areEqual(value, it.getText())) {
                    return;
                }
                onValueChange.invoke(it.getText());
            }
        };
        startRestartGroup.updateRememberedValue(rememberedValue2);
        startRestartGroup.endReplaceableGroup();
        int i28222 = i19 << 12;
        int i29222 = (i5 & 896) | ((i5 >> 6) & 7168) | (i28222 & 57344) | (i28222 & Opcodes.ASM7) | (3670016 & i28222) | (i28222 & 29360128);
        int i30222 = (i5 >> 18) & 112;
        int i31222 = i5 >> 3;
        CoreTextFieldKt.CoreTextField(m3269copy3r_uNRQ$default222, (Function1) rememberedValue2, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource2, brush2, z13222, i21, imeOptions$foundation_release222, keyboardActions2, z15222, z8, function32, startRestartGroup, i29222, (i31222 & 7168) | i30222 | (i31222 & 896) | (i19 & 57344), 0);
        z9 = z8;
        modifier4 = modifier3;
        textStyle3 = textStyle2;
        visualTransformation3 = visualTransformation2;
        function13 = function12;
        mutableInteractionSource3 = mutableInteractionSource2;
        keyboardOptions4 = keyboardOptions3;
        z10 = z14222;
        z11 = z15222;
        i22 = i27222;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: BasicTextField$lambda-2, reason: not valid java name */
    private static final TextFieldValue m571BasicTextField$lambda2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x01b7, code lost:
    
        if (r10.changed(r48) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BasicTextField(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function1, MutableInteractionSource mutableInteractionSource, Brush brush, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2, final int i3, final int i4) {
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
        boolean z4;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        int i18;
        Modifier modifier2;
        SolidColor solidColor;
        int i19;
        MutableInteractionSource mutableInteractionSource4;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        Modifier modifier3;
        Brush brush2;
        VisualTransformation visualTransformation2;
        Function1<? super TextLayoutResult, Unit> function12;
        KeyboardActions keyboardActions2;
        boolean z5;
        boolean z6;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        boolean z7;
        boolean changed;
        Object rememberedValue;
        Composer composer2;
        final Modifier modifier4;
        final boolean z8;
        final boolean z9;
        final TextStyle textStyle3;
        final boolean z10;
        final KeyboardActions keyboardActions3;
        final int i20;
        final KeyboardOptions keyboardOptions3;
        final VisualTransformation visualTransformation3;
        final Function1<? super TextLayoutResult, Unit> function13;
        final MutableInteractionSource mutableInteractionSource5;
        final Brush brush3;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(1483898366);
        ComposerKt.sourceInformation(startRestartGroup, "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)256@14754L39,263@15056L90,261@14994L688:BasicTextField.kt#423gt5");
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
        int i21 = i4 & 4;
        if (i21 != 0) {
            i5 |= 384;
        } else if ((i2 & 896) == 0) {
            i5 |= startRestartGroup.changed(modifier) ? 256 : 128;
            i6 = i4 & 8;
            int i22 = 2048;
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
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & Opcodes.ASM7) == 0) {
                    i5 |= startRestartGroup.changed(textStyle) ? 131072 : 65536;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i5 |= startRestartGroup.changed(keyboardOptions) ? 1048576 : 524288;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i5 |= startRestartGroup.changed(keyboardActions) ? 8388608 : 4194304;
                }
                i11 = i4 & 256;
                if (i11 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(z3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(i) ? 536870912 : 268435456;
                }
                i13 = i4 & 1024;
                if (i13 != 0) {
                    i14 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    i14 = i3 | (startRestartGroup.changed(visualTransformation) ? 4 : 2);
                } else {
                    i14 = i3;
                }
                i15 = i4 & 2048;
                if (i15 != 0) {
                    i14 |= 48;
                } else if ((i3 & 112) == 0) {
                    i14 |= startRestartGroup.changed(function1) ? 32 : 16;
                }
                int i23 = i14;
                i16 = i4 & 4096;
                if (i16 != 0) {
                    i23 |= 384;
                } else if ((i3 & 896) == 0) {
                    i23 |= startRestartGroup.changed(mutableInteractionSource) ? 256 : 128;
                    if ((i3 & 7168) == 0) {
                        if ((i4 & 8192) != 0) {
                        }
                        i22 = 1024;
                        i23 |= i22;
                    }
                    i17 = i4 & 16384;
                    if (i17 == 0) {
                        i23 |= CpioConstants.C_ISBLK;
                    } else if ((i3 & 57344) == 0) {
                        i23 |= startRestartGroup.changed(function3) ? 16384 : 8192;
                    }
                    if (((i5 & 1533916891) ^ 306783378) == 0 || ((i23 & 46811) ^ 9362) != 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i21 == 0 ? Modifier.INSTANCE : modifier;
                            boolean z11 = i6 == 0 ? true : z;
                            boolean z12 = i7 == 0 ? false : z2;
                            TextStyle textStyle4 = i8 == 0 ? TextStyle.INSTANCE.getDefault() : textStyle;
                            KeyboardOptions keyboardOptions4 = i9 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                            KeyboardActions keyboardActions4 = i10 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                            boolean z13 = i11 == 0 ? false : z3;
                            int i24 = i12 == 0 ? Integer.MAX_VALUE : i;
                            VisualTransformation none = i13 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                            BasicTextFieldKt$BasicTextField$5 basicTextFieldKt$BasicTextField$5 = i15 == 0 ? new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$5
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
                            if (i16 == 0) {
                                startRestartGroup.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                Object rememberedValue2 = startRestartGroup.rememberedValue();
                                z4 = z13;
                                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                                    startRestartGroup.updateRememberedValue(rememberedValue2);
                                }
                                startRestartGroup.endReplaceableGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) rememberedValue2;
                            } else {
                                z4 = z13;
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((i4 & 8192) == 0) {
                                mutableInteractionSource3 = mutableInteractionSource2;
                                i18 = i24;
                                modifier2 = companion;
                                solidColor = new SolidColor(Color.INSTANCE.m1495getBlack0d7_KjU(), null);
                                i23 &= -7169;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                                i18 = i24;
                                modifier2 = companion;
                                solidColor = brush;
                            }
                            if (i17 == 0) {
                                i19 = i18;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                modifier3 = modifier2;
                                brush2 = solidColor;
                                function32 = ComposableSingletons$BasicTextFieldKt.INSTANCE.m579getLambda2$foundation_release();
                            } else {
                                i19 = i18;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                function32 = function3;
                                modifier3 = modifier2;
                                brush2 = solidColor;
                            }
                            visualTransformation2 = none;
                            function12 = basicTextFieldKt$BasicTextField$5;
                            keyboardActions2 = keyboardActions4;
                            z5 = z11;
                            z6 = z12;
                            textStyle2 = textStyle4;
                            keyboardOptions2 = keyboardOptions4;
                            z7 = z4;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i4 & 8192) != 0) {
                                i23 &= -7169;
                            }
                            modifier3 = modifier;
                            z5 = z;
                            z6 = z2;
                            textStyle2 = textStyle;
                            keyboardOptions2 = keyboardOptions;
                            keyboardActions2 = keyboardActions;
                            z7 = z3;
                            i19 = i;
                            visualTransformation2 = visualTransformation;
                            function12 = function1;
                            mutableInteractionSource4 = mutableInteractionSource;
                            brush2 = brush;
                            function32 = function3;
                        }
                        startRestartGroup.endDefaults();
                        ImeOptions imeOptions$foundation_release = keyboardOptions2.toImeOptions$foundation_release(z7);
                        boolean z14 = !z7;
                        int i25 = !z7 ? 1 : i19;
                        startRestartGroup.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                        changed = startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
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
                                    if (Intrinsics.areEqual(TextFieldValue.this, it)) {
                                        return;
                                    }
                                    onValueChange.invoke(it);
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        startRestartGroup.endReplaceableGroup();
                        Function1 function14 = (Function1) rememberedValue;
                        int i26 = i23 << 12;
                        int i27 = (i5 & 910) | ((i5 >> 6) & 7168) | (i26 & 57344) | (i26 & Opcodes.ASM7) | (i26 & 3670016) | (i26 & 29360128);
                        int i28 = (i5 >> 18) & 112;
                        int i29 = i5 >> 3;
                        composer2 = startRestartGroup;
                        CoreTextFieldKt.CoreTextField(value, function14, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource4, brush2, z14, i25, imeOptions$foundation_release, keyboardActions2, z5, z6, function32, composer2, i27, (i29 & 7168) | i28 | (i29 & 896) | (i23 & 57344), 0);
                        modifier4 = modifier3;
                        z8 = z5;
                        z9 = z6;
                        textStyle3 = textStyle2;
                        z10 = z7;
                        keyboardActions3 = keyboardActions2;
                        i20 = i19;
                        keyboardOptions3 = keyboardOptions2;
                        visualTransformation3 = visualTransformation2;
                        function13 = function12;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        brush3 = brush2;
                        function33 = function32;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        modifier4 = modifier;
                        z8 = z;
                        z9 = z2;
                        textStyle3 = textStyle;
                        keyboardOptions3 = keyboardOptions;
                        keyboardActions3 = keyboardActions;
                        z10 = z3;
                        visualTransformation3 = visualTransformation;
                        function13 = function1;
                        mutableInteractionSource5 = mutableInteractionSource;
                        brush3 = brush;
                        function33 = function3;
                        composer2 = startRestartGroup;
                        i20 = i;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                        return;
                    }
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8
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

                        public final void invoke(Composer composer3, int i30) {
                            BasicTextFieldKt.BasicTextField(TextFieldValue.this, onValueChange, modifier4, z8, z9, textStyle3, keyboardOptions3, keyboardActions3, z10, i20, visualTransformation3, function13, mutableInteractionSource5, brush3, function33, composer3, i2 | 1, i3, i4);
                        }
                    });
                    return;
                }
                if ((i3 & 7168) == 0) {
                }
                i17 = i4 & 16384;
                if (i17 == 0) {
                }
                if (((i5 & 1533916891) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i21 == 0) {
                }
                if (i6 == 0) {
                }
                if (i7 == 0) {
                }
                if (i8 == 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                if (i12 == 0) {
                }
                if (i13 == 0) {
                }
                if (i15 == 0) {
                }
                if (i16 == 0) {
                }
                if ((i4 & 8192) == 0) {
                }
                if (i17 == 0) {
                }
                visualTransformation2 = none;
                function12 = basicTextFieldKt$BasicTextField$5;
                keyboardActions2 = keyboardActions4;
                z5 = z11;
                z6 = z12;
                textStyle2 = textStyle4;
                keyboardOptions2 = keyboardOptions4;
                z7 = z4;
                startRestartGroup.endDefaults();
                ImeOptions imeOptions$foundation_release2 = keyboardOptions2.toImeOptions$foundation_release(z7);
                boolean z142 = !z7;
                if (!z7) {
                }
                startRestartGroup.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                changed = startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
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
                        if (Intrinsics.areEqual(TextFieldValue.this, it)) {
                            return;
                        }
                        onValueChange.invoke(it);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
                startRestartGroup.endReplaceableGroup();
                Function1 function142 = (Function1) rememberedValue;
                int i262 = i23 << 12;
                int i272 = (i5 & 910) | ((i5 >> 6) & 7168) | (i262 & 57344) | (i262 & Opcodes.ASM7) | (i262 & 3670016) | (i262 & 29360128);
                int i282 = (i5 >> 18) & 112;
                int i292 = i5 >> 3;
                composer2 = startRestartGroup;
                CoreTextFieldKt.CoreTextField(value, function142, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource4, brush2, z142, i25, imeOptions$foundation_release2, keyboardActions2, z5, z6, function32, composer2, i272, (i292 & 7168) | i282 | (i292 & 896) | (i23 & 57344), 0);
                modifier4 = modifier3;
                z8 = z5;
                z9 = z6;
                textStyle3 = textStyle2;
                z10 = z7;
                keyboardActions3 = keyboardActions2;
                i20 = i19;
                keyboardOptions3 = keyboardOptions2;
                visualTransformation3 = visualTransformation2;
                function13 = function12;
                mutableInteractionSource5 = mutableInteractionSource4;
                brush3 = brush2;
                function33 = function32;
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
            i10 = i4 & 128;
            if (i10 != 0) {
            }
            i11 = i4 & 256;
            if (i11 != 0) {
            }
            i12 = i4 & 512;
            if (i12 != 0) {
            }
            i13 = i4 & 1024;
            if (i13 != 0) {
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
            }
            int i232 = i14;
            i16 = i4 & 4096;
            if (i16 != 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            i17 = i4 & 16384;
            if (i17 == 0) {
            }
            if (((i5 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i21 == 0) {
            }
            if (i6 == 0) {
            }
            if (i7 == 0) {
            }
            if (i8 == 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i11 == 0) {
            }
            if (i12 == 0) {
            }
            if (i13 == 0) {
            }
            if (i15 == 0) {
            }
            if (i16 == 0) {
            }
            if ((i4 & 8192) == 0) {
            }
            if (i17 == 0) {
            }
            visualTransformation2 = none;
            function12 = basicTextFieldKt$BasicTextField$5;
            keyboardActions2 = keyboardActions4;
            z5 = z11;
            z6 = z12;
            textStyle2 = textStyle4;
            keyboardOptions2 = keyboardOptions4;
            z7 = z4;
            startRestartGroup.endDefaults();
            ImeOptions imeOptions$foundation_release22 = keyboardOptions2.toImeOptions$foundation_release(z7);
            boolean z1422 = !z7;
            if (!z7) {
            }
            startRestartGroup.startReplaceableGroup(-3686552);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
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
                    if (Intrinsics.areEqual(TextFieldValue.this, it)) {
                        return;
                    }
                    onValueChange.invoke(it);
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            startRestartGroup.endReplaceableGroup();
            Function1 function1422 = (Function1) rememberedValue;
            int i2622 = i232 << 12;
            int i2722 = (i5 & 910) | ((i5 >> 6) & 7168) | (i2622 & 57344) | (i2622 & Opcodes.ASM7) | (i2622 & 3670016) | (i2622 & 29360128);
            int i2822 = (i5 >> 18) & 112;
            int i2922 = i5 >> 3;
            composer2 = startRestartGroup;
            CoreTextFieldKt.CoreTextField(value, function1422, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource4, brush2, z1422, i25, imeOptions$foundation_release22, keyboardActions2, z5, z6, function32, composer2, i2722, (i2922 & 7168) | i2822 | (i2922 & 896) | (i232 & 57344), 0);
            modifier4 = modifier3;
            z8 = z5;
            z9 = z6;
            textStyle3 = textStyle2;
            z10 = z7;
            keyboardActions3 = keyboardActions2;
            i20 = i19;
            keyboardOptions3 = keyboardOptions2;
            visualTransformation3 = visualTransformation2;
            function13 = function12;
            mutableInteractionSource5 = mutableInteractionSource4;
            brush3 = brush2;
            function33 = function32;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i6 = i4 & 8;
        int i222 = 2048;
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
        i10 = i4 & 128;
        if (i10 != 0) {
        }
        i11 = i4 & 256;
        if (i11 != 0) {
        }
        i12 = i4 & 512;
        if (i12 != 0) {
        }
        i13 = i4 & 1024;
        if (i13 != 0) {
        }
        i15 = i4 & 2048;
        if (i15 != 0) {
        }
        int i2322 = i14;
        i16 = i4 & 4096;
        if (i16 != 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        i17 = i4 & 16384;
        if (i17 == 0) {
        }
        if (((i5 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i21 == 0) {
        }
        if (i6 == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i11 == 0) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        if (i15 == 0) {
        }
        if (i16 == 0) {
        }
        if ((i4 & 8192) == 0) {
        }
        if (i17 == 0) {
        }
        visualTransformation2 = none;
        function12 = basicTextFieldKt$BasicTextField$5;
        keyboardActions2 = keyboardActions4;
        z5 = z11;
        z6 = z12;
        textStyle2 = textStyle4;
        keyboardOptions2 = keyboardOptions4;
        z7 = z4;
        startRestartGroup.endDefaults();
        ImeOptions imeOptions$foundation_release222 = keyboardOptions2.toImeOptions$foundation_release(z7);
        boolean z14222 = !z7;
        if (!z7) {
        }
        startRestartGroup.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(value) | startRestartGroup.changed(onValueChange);
        rememberedValue = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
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
                if (Intrinsics.areEqual(TextFieldValue.this, it)) {
                    return;
                }
                onValueChange.invoke(it);
            }
        };
        startRestartGroup.updateRememberedValue(rememberedValue);
        startRestartGroup.endReplaceableGroup();
        Function1 function14222 = (Function1) rememberedValue;
        int i26222 = i2322 << 12;
        int i27222 = (i5 & 910) | ((i5 >> 6) & 7168) | (i26222 & 57344) | (i26222 & Opcodes.ASM7) | (i26222 & 3670016) | (i26222 & 29360128);
        int i28222 = (i5 >> 18) & 112;
        int i29222 = i5 >> 3;
        composer2 = startRestartGroup;
        CoreTextFieldKt.CoreTextField(value, function14222, modifier3, textStyle2, visualTransformation2, function12, mutableInteractionSource4, brush2, z14222, i25, imeOptions$foundation_release222, keyboardActions2, z5, z6, function32, composer2, i27222, (i29222 & 7168) | i28222 | (i29222 & 896) | (i2322 & 57344), 0);
        modifier4 = modifier3;
        z8 = z5;
        z9 = z6;
        textStyle3 = textStyle2;
        z10 = z7;
        keyboardActions3 = keyboardActions2;
        i20 = i19;
        keyboardOptions3 = keyboardOptions2;
        visualTransformation3 = visualTransformation2;
        function13 = function12;
        mutableInteractionSource5 = mutableInteractionSource4;
        brush3 = brush2;
        function33 = function32;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }
}
