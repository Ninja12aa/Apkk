package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.easytrip.user.core.Constants;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: Button.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u008d\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u008d\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001c"}, d2 = {"Button", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "elevation", "Landroidx/compose/material/ButtonElevation;", "shape", "Landroidx/compose/ui/graphics/Shape;", "border", "Landroidx/compose/foundation/BorderStroke;", "colors", "Landroidx/compose/material/ButtonColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/ButtonElevation;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material/ButtonColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "OutlinedButton", "TextButton", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ButtonKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Button(final Function0<Unit> onClick, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        final int i3;
        int i4;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        ButtonElevation buttonElevation2;
        Shape shape2;
        int i6;
        BorderStroke borderStroke2;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource3;
        ButtonElevation buttonElevation3;
        CornerBasedShape cornerBasedShape;
        ButtonColors buttonColors2;
        final PaddingValues contentPadding;
        Modifier modifier2;
        MutableInteractionSource mutableInteractionSource4;
        Shape shape3;
        BorderStroke borderStroke3;
        ButtonColors buttonColors3;
        boolean z2;
        ButtonElevation buttonElevation4;
        Dp value;
        float m3426unboximpl;
        Composer composer2;
        final BorderStroke borderStroke4;
        final Modifier modifier3;
        final MutableInteractionSource mutableInteractionSource5;
        final Shape shape4;
        final boolean z3;
        final PaddingValues paddingValues2;
        final ButtonColors buttonColors4;
        final ButtonElevation buttonElevation5;
        ScopeUpdateScope endRestartGroup;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-423488082);
        ComposerKt.sourceInformation(startRestartGroup, "C(Button)P(8,7,5,6,4,9!2,3)95@4573L39,96@4663L11,97@4709L6,99@4799L14,103@4962L21,107@5072L24,115@5418L16,104@4988L1152:Button.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                i3 |= startRestartGroup.changed(z) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i3 |= startRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    if ((57344 & i) != 0) {
                        if ((i2 & 16) == 0) {
                            buttonElevation2 = buttonElevation;
                            if (startRestartGroup.changed(buttonElevation2)) {
                                i11 = 16384;
                                i3 |= i11;
                            }
                        } else {
                            buttonElevation2 = buttonElevation;
                        }
                        i11 = 8192;
                        i3 |= i11;
                    } else {
                        buttonElevation2 = buttonElevation;
                    }
                    if ((i & Opcodes.ASM7) != 0) {
                        if ((i2 & 32) == 0) {
                            shape2 = shape;
                            if (startRestartGroup.changed(shape2)) {
                                i10 = 131072;
                                i3 |= i10;
                            }
                        } else {
                            shape2 = shape;
                        }
                        i10 = 65536;
                        i3 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                        borderStroke2 = borderStroke;
                    } else {
                        borderStroke2 = borderStroke;
                        if ((i & 3670016) == 0) {
                            i3 |= startRestartGroup.changed(borderStroke2) ? 1048576 : 524288;
                        }
                    }
                    if ((i & 29360128) == 0) {
                        if ((i2 & 128) == 0 && startRestartGroup.changed(buttonColors)) {
                            i9 = 8388608;
                            i3 |= i9;
                        }
                        i9 = 4194304;
                        i3 |= i9;
                    }
                    i7 = i2 & 256;
                    if (i7 == 0) {
                        i3 |= 100663296;
                    } else if ((i & 234881024) == 0) {
                        i3 |= startRestartGroup.changed(paddingValues) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    if ((i2 & 512) != 0) {
                        if ((i & 1879048192) == 0) {
                            i8 = startRestartGroup.changed(content) ? 536870912 : 268435456;
                        }
                        if (((1533916891 & i3) ^ 306783378) == 0 || !startRestartGroup.getSkipping()) {
                            startRestartGroup.startDefaults();
                            if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier;
                                boolean z4 = i4 != 0 ? true : z;
                                if (i5 != 0) {
                                    startRestartGroup.startReplaceableGroup(-3687241);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                    Object rememberedValue = startRestartGroup.rememberedValue();
                                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = InteractionSourceKt.MutableInteractionSource();
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    mutableInteractionSource3 = (MutableInteractionSource) rememberedValue;
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource;
                                }
                                if ((i2 & 16) != 0) {
                                    buttonElevation3 = ButtonDefaults.INSTANCE.m780elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
                                    i3 &= -57345;
                                } else {
                                    buttonElevation3 = buttonElevation2;
                                }
                                if ((i2 & 32) != 0) {
                                    cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall();
                                    i3 &= -458753;
                                } else {
                                    cornerBasedShape = shape2;
                                }
                                if (i6 != 0) {
                                    borderStroke2 = null;
                                }
                                if ((i2 & 128) != 0) {
                                    buttonColors2 = ButtonDefaults.INSTANCE.m779buttonColorsro_MJ88(0L, 0L, 0L, 0L, startRestartGroup, CpioConstants.C_ISBLK, 15);
                                    i3 &= -29360129;
                                } else {
                                    buttonColors2 = buttonColors;
                                }
                                contentPadding = i7 != 0 ? ButtonDefaults.INSTANCE.getContentPadding() : paddingValues;
                                modifier2 = companion;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                shape3 = cornerBasedShape;
                                borderStroke3 = borderStroke2;
                                buttonColors3 = buttonColors2;
                                ButtonElevation buttonElevation6 = buttonElevation3;
                                z2 = z4;
                                buttonElevation4 = buttonElevation6;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                if ((i2 & 16) != 0) {
                                    i3 &= -57345;
                                }
                                if ((i2 & 32) != 0) {
                                    i3 &= -458753;
                                }
                                if ((i2 & 128) != 0) {
                                    i3 &= -29360129;
                                }
                                modifier2 = modifier;
                                z2 = z;
                                mutableInteractionSource4 = mutableInteractionSource;
                                buttonColors3 = buttonColors;
                                contentPadding = paddingValues;
                                buttonElevation4 = buttonElevation2;
                                borderStroke3 = borderStroke2;
                                shape3 = shape2;
                            }
                            startRestartGroup.endDefaults();
                            int i13 = i3 >> 6;
                            int i14 = (i13 & 14) | ((i3 >> 18) & 112);
                            final State<Color> contentColor = buttonColors3.contentColor(z2, startRestartGroup, i14);
                            long m1479unboximpl = buttonColors3.backgroundColor(z2, startRestartGroup, i14).getValue().m1479unboximpl();
                            long m1468copywmQWz5c$default = Color.m1468copywmQWz5c$default(m789Button$lambda1(contentColor), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                            startRestartGroup.startReplaceableGroup(-423487290);
                            ComposerKt.sourceInformation(startRestartGroup, "110@5214L37");
                            State<Dp> elevation = buttonElevation4 == null ? null : buttonElevation4.elevation(z2, mutableInteractionSource4, startRestartGroup, i13 & UcsErrorCode.KEYSTORE_ERROR);
                            startRestartGroup.endReplaceableGroup();
                            value = elevation != null ? elevation.getValue() : null;
                            if (value != null) {
                                m3426unboximpl = value.m3426unboximpl();
                            } else {
                                m3426unboximpl = Dp.m3412constructorimpl(0);
                            }
                            PaddingValues paddingValues3 = contentPadding;
                            ButtonElevation buttonElevation7 = buttonElevation4;
                            ButtonColors buttonColors5 = buttonColors3;
                            boolean z5 = z2;
                            composer2 = startRestartGroup;
                            borderStroke4 = borderStroke3;
                            SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape3, m1479unboximpl, m1468copywmQWz5c$default, borderStroke4, m3426unboximpl, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, 0.0f, 0L, startRestartGroup, 0, 7), z5, null, Role.m3060boximpl(Role.INSTANCE.m3067getButtono7Vup1c()), ComposableLambdaKt.composableLambda(startRestartGroup, -819891249, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2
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

                                public final void invoke(Composer composer3, int i15) {
                                    long m789Button$lambda1;
                                    ComposerKt.sourceInformation(composer3, "C117@5451L683:Button.kt#jmzs0o");
                                    if (((i15 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                        ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                                        m789Button$lambda1 = ButtonKt.m789Button$lambda1(contentColor);
                                        ProvidedValue[] providedValueArr = {localContentAlpha.provides(Float.valueOf(Color.m1471getAlphaimpl(m789Button$lambda1)))};
                                        final PaddingValues paddingValues4 = contentPadding;
                                        final Function3<RowScope, Composer, Integer, Unit> function3 = content;
                                        final int i16 = i3;
                                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer3, -819891427, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2.1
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

                                            public final void invoke(Composer composer4, int i17) {
                                                ComposerKt.sourceInformation(composer4, "C119@5593L10,118@5537L587:Button.kt#jmzs0o");
                                                if (((i17 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer4, 6).getButton();
                                                    final PaddingValues paddingValues5 = PaddingValues.this;
                                                    final Function3<RowScope, Composer, Integer, Unit> function32 = function3;
                                                    final int i18 = i16;
                                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.composableLambda(composer4, -819891337, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                            invoke(composer5, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer composer5, int i19) {
                                                            ComposerKt.sourceInformation(composer5, "C121@5643L467:Button.kt#jmzs0o");
                                                            if (((i19 & 11) ^ 2) != 0 || !composer5.getSkipping()) {
                                                                Modifier padding = PaddingKt.padding(SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, ButtonDefaults.INSTANCE.m785getMinWidthD9Ej5fM(), ButtonDefaults.INSTANCE.m784getMinHeightD9Ej5fM()), PaddingValues.this);
                                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                                Function3<RowScope, Composer, Integer, Unit> function33 = function32;
                                                                int i20 = ((i18 >> 18) & 7168) | Constants.CODE_UNAUTHORIZATION_432;
                                                                composer5.startReplaceableGroup(-1989997165);
                                                                ComposerKt.sourceInformation(composer5, "C(Row)P(2,1,3)77@3834L58,78@3897L130:Row.kt#2w3rfo");
                                                                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer5, 54);
                                                                composer5.startReplaceableGroup(1376089394);
                                                                ComposerKt.sourceInformation(composer5, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume = composer5.consume(localDensity);
                                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                                Density density = (Density) consume;
                                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume2 = composer5.consume(localLayoutDirection);
                                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                                LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                                Object consume3 = composer5.consume(localViewConfiguration);
                                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                                ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(padding);
                                                                if (!(composer5.getApplier() instanceof Applier)) {
                                                                    ComposablesKt.invalidApplier();
                                                                }
                                                                composer5.startReusableNode();
                                                                if (composer5.getInserting()) {
                                                                    composer5.createNode(constructor);
                                                                } else {
                                                                    composer5.useNode();
                                                                }
                                                                composer5.disableReusing();
                                                                Composer m1115constructorimpl = Updater.m1115constructorimpl(composer5);
                                                                Updater.m1122setimpl(m1115constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                                Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                                Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                                composer5.enableReusing();
                                                                materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer5)), composer5, 0);
                                                                composer5.startReplaceableGroup(2058660585);
                                                                composer5.startReplaceableGroup(-326682362);
                                                                ComposerKt.sourceInformation(composer5, "C79@3942L9:Row.kt#2w3rfo");
                                                                function33.invoke(RowScopeInstance.INSTANCE, composer5, Integer.valueOf(((i20 >> 6) & 112) | 6));
                                                                composer5.endReplaceableGroup();
                                                                composer5.endReplaceableGroup();
                                                                composer5.endNode();
                                                                composer5.endReplaceableGroup();
                                                                composer5.endReplaceableGroup();
                                                                return;
                                                            }
                                                            composer5.skipToGroupEnd();
                                                        }
                                                    }), composer4, 48);
                                                    return;
                                                }
                                                composer4.skipToGroupEnd();
                                            }
                                        }), composer3, 56);
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, (i3 & 126) | ((i3 >> 9) & 896) | ((i3 >> 3) & Opcodes.ASM7) | ((i3 << 12) & 29360128) | ((i3 << 21) & 1879048192), 384, 1024);
                            modifier3 = modifier2;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            shape4 = shape3;
                            z3 = z5;
                            paddingValues2 = paddingValues3;
                            buttonColors4 = buttonColors5;
                            buttonElevation5 = buttonElevation7;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier;
                            z3 = z;
                            buttonColors4 = buttonColors;
                            paddingValues2 = paddingValues;
                            mutableInteractionSource5 = mutableInteractionSource2;
                            composer2 = startRestartGroup;
                            buttonElevation5 = buttonElevation2;
                            borderStroke4 = borderStroke2;
                            shape4 = shape2;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                            return;
                        }
                        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$3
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

                            public final void invoke(Composer composer3, int i15) {
                                ButtonKt.Button(onClick, modifier3, z3, mutableInteractionSource5, buttonElevation5, shape4, borderStroke4, buttonColors4, paddingValues2, content, composer3, i | 1, i2);
                            }
                        });
                        return;
                    }
                    i8 = LZMA2Options.DICT_SIZE_MAX;
                    i3 |= i8;
                    if (((1533916891 & i3) ^ 306783378) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if ((i2 & 16) != 0) {
                    }
                    if ((i2 & 32) != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if ((i2 & 128) != 0) {
                    }
                    if (i7 != 0) {
                    }
                    modifier2 = companion;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    shape3 = cornerBasedShape;
                    borderStroke3 = borderStroke2;
                    buttonColors3 = buttonColors2;
                    ButtonElevation buttonElevation62 = buttonElevation3;
                    z2 = z4;
                    buttonElevation4 = buttonElevation62;
                    startRestartGroup.endDefaults();
                    int i132 = i3 >> 6;
                    int i142 = (i132 & 14) | ((i3 >> 18) & 112);
                    final State<Color> contentColor2 = buttonColors3.contentColor(z2, startRestartGroup, i142);
                    long m1479unboximpl2 = buttonColors3.backgroundColor(z2, startRestartGroup, i142).getValue().m1479unboximpl();
                    long m1468copywmQWz5c$default2 = Color.m1468copywmQWz5c$default(m789Button$lambda1(contentColor2), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    startRestartGroup.startReplaceableGroup(-423487290);
                    ComposerKt.sourceInformation(startRestartGroup, "110@5214L37");
                    if (buttonElevation4 == null) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    if (elevation != null) {
                    }
                    if (value != null) {
                    }
                    PaddingValues paddingValues32 = contentPadding;
                    ButtonElevation buttonElevation72 = buttonElevation4;
                    ButtonColors buttonColors52 = buttonColors3;
                    boolean z52 = z2;
                    composer2 = startRestartGroup;
                    borderStroke4 = borderStroke3;
                    SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape3, m1479unboximpl2, m1468copywmQWz5c$default2, borderStroke4, m3426unboximpl, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, 0.0f, 0L, startRestartGroup, 0, 7), z52, null, Role.m3060boximpl(Role.INSTANCE.m3067getButtono7Vup1c()), ComposableLambdaKt.composableLambda(startRestartGroup, -819891249, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2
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

                        public final void invoke(Composer composer3, int i15) {
                            long m789Button$lambda1;
                            ComposerKt.sourceInformation(composer3, "C117@5451L683:Button.kt#jmzs0o");
                            if (((i15 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                                m789Button$lambda1 = ButtonKt.m789Button$lambda1(contentColor2);
                                ProvidedValue[] providedValueArr = {localContentAlpha.provides(Float.valueOf(Color.m1471getAlphaimpl(m789Button$lambda1)))};
                                final PaddingValues paddingValues4 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3 = content;
                                final int i16 = i3;
                                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer3, -819891427, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2.1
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

                                    public final void invoke(Composer composer4, int i17) {
                                        ComposerKt.sourceInformation(composer4, "C119@5593L10,118@5537L587:Button.kt#jmzs0o");
                                        if (((i17 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer4, 6).getButton();
                                            final PaddingValues paddingValues5 = PaddingValues.this;
                                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32 = function3;
                                            final int i18 = i16;
                                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.composableLambda(composer4, -819891337, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                    invoke(composer5, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer5, int i19) {
                                                    ComposerKt.sourceInformation(composer5, "C121@5643L467:Button.kt#jmzs0o");
                                                    if (((i19 & 11) ^ 2) != 0 || !composer5.getSkipping()) {
                                                        Modifier padding = PaddingKt.padding(SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, ButtonDefaults.INSTANCE.m785getMinWidthD9Ej5fM(), ButtonDefaults.INSTANCE.m784getMinHeightD9Ej5fM()), PaddingValues.this);
                                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Function3<RowScope, Composer, Integer, Unit> function33 = function32;
                                                        int i20 = ((i18 >> 18) & 7168) | Constants.CODE_UNAUTHORIZATION_432;
                                                        composer5.startReplaceableGroup(-1989997165);
                                                        ComposerKt.sourceInformation(composer5, "C(Row)P(2,1,3)77@3834L58,78@3897L130:Row.kt#2w3rfo");
                                                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer5, 54);
                                                        composer5.startReplaceableGroup(1376089394);
                                                        ComposerKt.sourceInformation(composer5, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                        ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume = composer5.consume(localDensity);
                                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                                        Density density = (Density) consume;
                                                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                        ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume2 = composer5.consume(localLayoutDirection);
                                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                                        LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                        ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                        Object consume3 = composer5.consume(localViewConfiguration);
                                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                                        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(padding);
                                                        if (!(composer5.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer5.startReusableNode();
                                                        if (composer5.getInserting()) {
                                                            composer5.createNode(constructor);
                                                        } else {
                                                            composer5.useNode();
                                                        }
                                                        composer5.disableReusing();
                                                        Composer m1115constructorimpl = Updater.m1115constructorimpl(composer5);
                                                        Updater.m1122setimpl(m1115constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                        composer5.enableReusing();
                                                        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer5)), composer5, 0);
                                                        composer5.startReplaceableGroup(2058660585);
                                                        composer5.startReplaceableGroup(-326682362);
                                                        ComposerKt.sourceInformation(composer5, "C79@3942L9:Row.kt#2w3rfo");
                                                        function33.invoke(RowScopeInstance.INSTANCE, composer5, Integer.valueOf(((i20 >> 6) & 112) | 6));
                                                        composer5.endReplaceableGroup();
                                                        composer5.endReplaceableGroup();
                                                        composer5.endNode();
                                                        composer5.endReplaceableGroup();
                                                        composer5.endReplaceableGroup();
                                                        return;
                                                    }
                                                    composer5.skipToGroupEnd();
                                                }
                                            }), composer4, 48);
                                            return;
                                        }
                                        composer4.skipToGroupEnd();
                                    }
                                }), composer3, 56);
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, (i3 & 126) | ((i3 >> 9) & 896) | ((i3 >> 3) & Opcodes.ASM7) | ((i3 << 12) & 29360128) | ((i3 << 21) & 1879048192), 384, 1024);
                    modifier3 = modifier2;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    shape4 = shape3;
                    z3 = z52;
                    paddingValues2 = paddingValues32;
                    buttonColors4 = buttonColors52;
                    buttonElevation5 = buttonElevation72;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                if ((57344 & i) != 0) {
                }
                if ((i & Opcodes.ASM7) != 0) {
                }
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                if ((i & 29360128) == 0) {
                }
                i7 = i2 & 256;
                if (i7 == 0) {
                }
                if ((i2 & 512) != 0) {
                }
                i3 |= i8;
                if (((1533916891 & i3) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i12 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if ((i2 & 16) != 0) {
                }
                if ((i2 & 32) != 0) {
                }
                if (i6 != 0) {
                }
                if ((i2 & 128) != 0) {
                }
                if (i7 != 0) {
                }
                modifier2 = companion;
                mutableInteractionSource4 = mutableInteractionSource3;
                shape3 = cornerBasedShape;
                borderStroke3 = borderStroke2;
                buttonColors3 = buttonColors2;
                ButtonElevation buttonElevation622 = buttonElevation3;
                z2 = z4;
                buttonElevation4 = buttonElevation622;
                startRestartGroup.endDefaults();
                int i1322 = i3 >> 6;
                int i1422 = (i1322 & 14) | ((i3 >> 18) & 112);
                final State<Color> contentColor22 = buttonColors3.contentColor(z2, startRestartGroup, i1422);
                long m1479unboximpl22 = buttonColors3.backgroundColor(z2, startRestartGroup, i1422).getValue().m1479unboximpl();
                long m1468copywmQWz5c$default22 = Color.m1468copywmQWz5c$default(m789Button$lambda1(contentColor22), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                startRestartGroup.startReplaceableGroup(-423487290);
                ComposerKt.sourceInformation(startRestartGroup, "110@5214L37");
                if (buttonElevation4 == null) {
                }
                startRestartGroup.endReplaceableGroup();
                if (elevation != null) {
                }
                if (value != null) {
                }
                PaddingValues paddingValues322 = contentPadding;
                ButtonElevation buttonElevation722 = buttonElevation4;
                ButtonColors buttonColors522 = buttonColors3;
                boolean z522 = z2;
                composer2 = startRestartGroup;
                borderStroke4 = borderStroke3;
                SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape3, m1479unboximpl22, m1468copywmQWz5c$default22, borderStroke4, m3426unboximpl, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, 0.0f, 0L, startRestartGroup, 0, 7), z522, null, Role.m3060boximpl(Role.INSTANCE.m3067getButtono7Vup1c()), ComposableLambdaKt.composableLambda(startRestartGroup, -819891249, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2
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

                    public final void invoke(Composer composer3, int i15) {
                        long m789Button$lambda1;
                        ComposerKt.sourceInformation(composer3, "C117@5451L683:Button.kt#jmzs0o");
                        if (((i15 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                            ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                            m789Button$lambda1 = ButtonKt.m789Button$lambda1(contentColor22);
                            ProvidedValue[] providedValueArr = {localContentAlpha.provides(Float.valueOf(Color.m1471getAlphaimpl(m789Button$lambda1)))};
                            final PaddingValues paddingValues4 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3 = content;
                            final int i16 = i3;
                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer3, -819891427, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2.1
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

                                public final void invoke(Composer composer4, int i17) {
                                    ComposerKt.sourceInformation(composer4, "C119@5593L10,118@5537L587:Button.kt#jmzs0o");
                                    if (((i17 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer4, 6).getButton();
                                        final PaddingValues paddingValues5 = PaddingValues.this;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32 = function3;
                                        final int i18 = i16;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.composableLambda(composer4, -819891337, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                invoke(composer5, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer5, int i19) {
                                                ComposerKt.sourceInformation(composer5, "C121@5643L467:Button.kt#jmzs0o");
                                                if (((i19 & 11) ^ 2) != 0 || !composer5.getSkipping()) {
                                                    Modifier padding = PaddingKt.padding(SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, ButtonDefaults.INSTANCE.m785getMinWidthD9Ej5fM(), ButtonDefaults.INSTANCE.m784getMinHeightD9Ej5fM()), PaddingValues.this);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function33 = function32;
                                                    int i20 = ((i18 >> 18) & 7168) | Constants.CODE_UNAUTHORIZATION_432;
                                                    composer5.startReplaceableGroup(-1989997165);
                                                    ComposerKt.sourceInformation(composer5, "C(Row)P(2,1,3)77@3834L58,78@3897L130:Row.kt#2w3rfo");
                                                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer5, 54);
                                                    composer5.startReplaceableGroup(1376089394);
                                                    ComposerKt.sourceInformation(composer5, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                    ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume = composer5.consume(localDensity);
                                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                                    Density density = (Density) consume;
                                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                    ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume2 = composer5.consume(localLayoutDirection);
                                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                                    LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                    ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                    ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                    Object consume3 = composer5.consume(localViewConfiguration);
                                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                                    ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(padding);
                                                    if (!(composer5.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer5.startReusableNode();
                                                    if (composer5.getInserting()) {
                                                        composer5.createNode(constructor);
                                                    } else {
                                                        composer5.useNode();
                                                    }
                                                    composer5.disableReusing();
                                                    Composer m1115constructorimpl = Updater.m1115constructorimpl(composer5);
                                                    Updater.m1122setimpl(m1115constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                    Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                    Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                    composer5.enableReusing();
                                                    materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer5)), composer5, 0);
                                                    composer5.startReplaceableGroup(2058660585);
                                                    composer5.startReplaceableGroup(-326682362);
                                                    ComposerKt.sourceInformation(composer5, "C79@3942L9:Row.kt#2w3rfo");
                                                    function33.invoke(RowScopeInstance.INSTANCE, composer5, Integer.valueOf(((i20 >> 6) & 112) | 6));
                                                    composer5.endReplaceableGroup();
                                                    composer5.endReplaceableGroup();
                                                    composer5.endNode();
                                                    composer5.endReplaceableGroup();
                                                    composer5.endReplaceableGroup();
                                                    return;
                                                }
                                                composer5.skipToGroupEnd();
                                            }
                                        }), composer4, 48);
                                        return;
                                    }
                                    composer4.skipToGroupEnd();
                                }
                            }), composer3, 56);
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, (i3 & 126) | ((i3 >> 9) & 896) | ((i3 >> 3) & Opcodes.ASM7) | ((i3 << 12) & 29360128) | ((i3 << 21) & 1879048192), 384, 1024);
                modifier3 = modifier2;
                mutableInteractionSource5 = mutableInteractionSource4;
                shape4 = shape3;
                z3 = z522;
                paddingValues2 = paddingValues322;
                buttonColors4 = buttonColors522;
                buttonElevation5 = buttonElevation722;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            if ((57344 & i) != 0) {
            }
            if ((i & Opcodes.ASM7) != 0) {
            }
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            if ((i & 29360128) == 0) {
            }
            i7 = i2 & 256;
            if (i7 == 0) {
            }
            if ((i2 & 512) != 0) {
            }
            i3 |= i8;
            if (((1533916891 & i3) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i12 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            if (i6 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            if (i7 != 0) {
            }
            modifier2 = companion;
            mutableInteractionSource4 = mutableInteractionSource3;
            shape3 = cornerBasedShape;
            borderStroke3 = borderStroke2;
            buttonColors3 = buttonColors2;
            ButtonElevation buttonElevation6222 = buttonElevation3;
            z2 = z4;
            buttonElevation4 = buttonElevation6222;
            startRestartGroup.endDefaults();
            int i13222 = i3 >> 6;
            int i14222 = (i13222 & 14) | ((i3 >> 18) & 112);
            final State<Color> contentColor222 = buttonColors3.contentColor(z2, startRestartGroup, i14222);
            long m1479unboximpl222 = buttonColors3.backgroundColor(z2, startRestartGroup, i14222).getValue().m1479unboximpl();
            long m1468copywmQWz5c$default222 = Color.m1468copywmQWz5c$default(m789Button$lambda1(contentColor222), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            startRestartGroup.startReplaceableGroup(-423487290);
            ComposerKt.sourceInformation(startRestartGroup, "110@5214L37");
            if (buttonElevation4 == null) {
            }
            startRestartGroup.endReplaceableGroup();
            if (elevation != null) {
            }
            if (value != null) {
            }
            PaddingValues paddingValues3222 = contentPadding;
            ButtonElevation buttonElevation7222 = buttonElevation4;
            ButtonColors buttonColors5222 = buttonColors3;
            boolean z5222 = z2;
            composer2 = startRestartGroup;
            borderStroke4 = borderStroke3;
            SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape3, m1479unboximpl222, m1468copywmQWz5c$default222, borderStroke4, m3426unboximpl, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, 0.0f, 0L, startRestartGroup, 0, 7), z5222, null, Role.m3060boximpl(Role.INSTANCE.m3067getButtono7Vup1c()), ComposableLambdaKt.composableLambda(startRestartGroup, -819891249, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2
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

                public final void invoke(Composer composer3, int i15) {
                    long m789Button$lambda1;
                    ComposerKt.sourceInformation(composer3, "C117@5451L683:Button.kt#jmzs0o");
                    if (((i15 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                        ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                        m789Button$lambda1 = ButtonKt.m789Button$lambda1(contentColor222);
                        ProvidedValue[] providedValueArr = {localContentAlpha.provides(Float.valueOf(Color.m1471getAlphaimpl(m789Button$lambda1)))};
                        final PaddingValues paddingValues4 = contentPadding;
                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3 = content;
                        final int i16 = i3;
                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer3, -819891427, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2.1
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

                            public final void invoke(Composer composer4, int i17) {
                                ComposerKt.sourceInformation(composer4, "C119@5593L10,118@5537L587:Button.kt#jmzs0o");
                                if (((i17 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer4, 6).getButton();
                                    final PaddingValues paddingValues5 = PaddingValues.this;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32 = function3;
                                    final int i18 = i16;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.composableLambda(composer4, -819891337, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                            invoke(composer5, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer5, int i19) {
                                            ComposerKt.sourceInformation(composer5, "C121@5643L467:Button.kt#jmzs0o");
                                            if (((i19 & 11) ^ 2) != 0 || !composer5.getSkipping()) {
                                                Modifier padding = PaddingKt.padding(SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, ButtonDefaults.INSTANCE.m785getMinWidthD9Ej5fM(), ButtonDefaults.INSTANCE.m784getMinHeightD9Ej5fM()), PaddingValues.this);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function33 = function32;
                                                int i20 = ((i18 >> 18) & 7168) | Constants.CODE_UNAUTHORIZATION_432;
                                                composer5.startReplaceableGroup(-1989997165);
                                                ComposerKt.sourceInformation(composer5, "C(Row)P(2,1,3)77@3834L58,78@3897L130:Row.kt#2w3rfo");
                                                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer5, 54);
                                                composer5.startReplaceableGroup(1376089394);
                                                ComposerKt.sourceInformation(composer5, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume = composer5.consume(localDensity);
                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                Density density = (Density) consume;
                                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume2 = composer5.consume(localLayoutDirection);
                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                                ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                                ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                                Object consume3 = composer5.consume(localViewConfiguration);
                                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                                ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(padding);
                                                if (!(composer5.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer5.startReusableNode();
                                                if (composer5.getInserting()) {
                                                    composer5.createNode(constructor);
                                                } else {
                                                    composer5.useNode();
                                                }
                                                composer5.disableReusing();
                                                Composer m1115constructorimpl = Updater.m1115constructorimpl(composer5);
                                                Updater.m1122setimpl(m1115constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                                Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                                Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                                composer5.enableReusing();
                                                materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer5)), composer5, 0);
                                                composer5.startReplaceableGroup(2058660585);
                                                composer5.startReplaceableGroup(-326682362);
                                                ComposerKt.sourceInformation(composer5, "C79@3942L9:Row.kt#2w3rfo");
                                                function33.invoke(RowScopeInstance.INSTANCE, composer5, Integer.valueOf(((i20 >> 6) & 112) | 6));
                                                composer5.endReplaceableGroup();
                                                composer5.endReplaceableGroup();
                                                composer5.endNode();
                                                composer5.endReplaceableGroup();
                                                composer5.endReplaceableGroup();
                                                return;
                                            }
                                            composer5.skipToGroupEnd();
                                        }
                                    }), composer4, 48);
                                    return;
                                }
                                composer4.skipToGroupEnd();
                            }
                        }), composer3, 56);
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }), composer2, (i3 & 126) | ((i3 >> 9) & 896) | ((i3 >> 3) & Opcodes.ASM7) | ((i3 << 12) & 29360128) | ((i3 << 21) & 1879048192), 384, 1024);
            modifier3 = modifier2;
            mutableInteractionSource5 = mutableInteractionSource4;
            shape4 = shape3;
            z3 = z5222;
            paddingValues2 = paddingValues3222;
            buttonColors4 = buttonColors5222;
            buttonElevation5 = buttonElevation7222;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        if ((57344 & i) != 0) {
        }
        if ((i & Opcodes.ASM7) != 0) {
        }
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        if ((i & 29360128) == 0) {
        }
        i7 = i2 & 256;
        if (i7 == 0) {
        }
        if ((i2 & 512) != 0) {
        }
        i3 |= i8;
        if (((1533916891 & i3) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i12 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        if (i6 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        if (i7 != 0) {
        }
        modifier2 = companion;
        mutableInteractionSource4 = mutableInteractionSource3;
        shape3 = cornerBasedShape;
        borderStroke3 = borderStroke2;
        buttonColors3 = buttonColors2;
        ButtonElevation buttonElevation62222 = buttonElevation3;
        z2 = z4;
        buttonElevation4 = buttonElevation62222;
        startRestartGroup.endDefaults();
        int i132222 = i3 >> 6;
        int i142222 = (i132222 & 14) | ((i3 >> 18) & 112);
        final State<Color> contentColor2222 = buttonColors3.contentColor(z2, startRestartGroup, i142222);
        long m1479unboximpl2222 = buttonColors3.backgroundColor(z2, startRestartGroup, i142222).getValue().m1479unboximpl();
        long m1468copywmQWz5c$default2222 = Color.m1468copywmQWz5c$default(m789Button$lambda1(contentColor2222), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
        startRestartGroup.startReplaceableGroup(-423487290);
        ComposerKt.sourceInformation(startRestartGroup, "110@5214L37");
        if (buttonElevation4 == null) {
        }
        startRestartGroup.endReplaceableGroup();
        if (elevation != null) {
        }
        if (value != null) {
        }
        PaddingValues paddingValues32222 = contentPadding;
        ButtonElevation buttonElevation72222 = buttonElevation4;
        ButtonColors buttonColors52222 = buttonColors3;
        boolean z52222 = z2;
        composer2 = startRestartGroup;
        borderStroke4 = borderStroke3;
        SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape3, m1479unboximpl2222, m1468copywmQWz5c$default2222, borderStroke4, m3426unboximpl, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, 0.0f, 0L, startRestartGroup, 0, 7), z52222, null, Role.m3060boximpl(Role.INSTANCE.m3067getButtono7Vup1c()), ComposableLambdaKt.composableLambda(startRestartGroup, -819891249, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2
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

            public final void invoke(Composer composer3, int i15) {
                long m789Button$lambda1;
                ComposerKt.sourceInformation(composer3, "C117@5451L683:Button.kt#jmzs0o");
                if (((i15 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                    ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                    m789Button$lambda1 = ButtonKt.m789Button$lambda1(contentColor2222);
                    ProvidedValue[] providedValueArr = {localContentAlpha.provides(Float.valueOf(Color.m1471getAlphaimpl(m789Button$lambda1)))};
                    final PaddingValues paddingValues4 = contentPadding;
                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3 = content;
                    final int i16 = i3;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.composableLambda(composer3, -819891427, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$Button$2.1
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

                        public final void invoke(Composer composer4, int i17) {
                            ComposerKt.sourceInformation(composer4, "C119@5593L10,118@5537L587:Button.kt#jmzs0o");
                            if (((i17 & 11) ^ 2) != 0 || !composer4.getSkipping()) {
                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composer4, 6).getButton();
                                final PaddingValues paddingValues5 = PaddingValues.this;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32 = function3;
                                final int i18 = i16;
                                TextKt.ProvideTextStyle(button, ComposableLambdaKt.composableLambda(composer4, -819891337, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                        invoke(composer5, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer5, int i19) {
                                        ComposerKt.sourceInformation(composer5, "C121@5643L467:Button.kt#jmzs0o");
                                        if (((i19 & 11) ^ 2) != 0 || !composer5.getSkipping()) {
                                            Modifier padding = PaddingKt.padding(SizeKt.m439defaultMinSizeVpY3zN4(Modifier.INSTANCE, ButtonDefaults.INSTANCE.m785getMinWidthD9Ej5fM(), ButtonDefaults.INSTANCE.m784getMinHeightD9Ej5fM()), PaddingValues.this);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function33 = function32;
                                            int i20 = ((i18 >> 18) & 7168) | Constants.CODE_UNAUTHORIZATION_432;
                                            composer5.startReplaceableGroup(-1989997165);
                                            ComposerKt.sourceInformation(composer5, "C(Row)P(2,1,3)77@3834L58,78@3897L130:Row.kt#2w3rfo");
                                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer5, 54);
                                            composer5.startReplaceableGroup(1376089394);
                                            ComposerKt.sourceInformation(composer5, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
                                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                            ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume = composer5.consume(localDensity);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            Density density = (Density) consume;
                                            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                            ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume2 = composer5.consume(localLayoutDirection);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            LayoutDirection layoutDirection = (LayoutDirection) consume2;
                                            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                                            ComposerKt.sourceInformationMarkerStart(composer5, 103361330, "C:CompositionLocal.kt#9igjgp");
                                            Object consume3 = composer5.consume(localViewConfiguration);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(padding);
                                            if (!(composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer5.startReusableNode();
                                            if (composer5.getInserting()) {
                                                composer5.createNode(constructor);
                                            } else {
                                                composer5.useNode();
                                            }
                                            composer5.disableReusing();
                                            Composer m1115constructorimpl = Updater.m1115constructorimpl(composer5);
                                            Updater.m1122setimpl(m1115constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
                                            Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
                                            Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
                                            composer5.enableReusing();
                                            materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(composer5)), composer5, 0);
                                            composer5.startReplaceableGroup(2058660585);
                                            composer5.startReplaceableGroup(-326682362);
                                            ComposerKt.sourceInformation(composer5, "C79@3942L9:Row.kt#2w3rfo");
                                            function33.invoke(RowScopeInstance.INSTANCE, composer5, Integer.valueOf(((i20 >> 6) & 112) | 6));
                                            composer5.endReplaceableGroup();
                                            composer5.endReplaceableGroup();
                                            composer5.endNode();
                                            composer5.endReplaceableGroup();
                                            composer5.endReplaceableGroup();
                                            return;
                                        }
                                        composer5.skipToGroupEnd();
                                    }
                                }), composer4, 48);
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }), composer3, 56);
                    return;
                }
                composer3.skipToGroupEnd();
            }
        }), composer2, (i3 & 126) | ((i3 >> 9) & 896) | ((i3 >> 3) & Opcodes.ASM7) | ((i3 << 12) & 29360128) | ((i3 << 21) & 1879048192), 384, 1024);
        modifier3 = modifier2;
        mutableInteractionSource5 = mutableInteractionSource4;
        shape4 = shape3;
        z3 = z52222;
        paddingValues2 = paddingValues32222;
        buttonColors4 = buttonColors52222;
        buttonElevation5 = buttonElevation72222;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedButton(final Function0<Unit> onClick, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        int i6;
        ButtonElevation buttonElevation2;
        Shape shape2;
        int i7;
        int i8;
        PaddingValues paddingValues2;
        int i9;
        Modifier modifier2;
        boolean z3;
        MutableInteractionSource mutableInteractionSource3;
        ButtonElevation buttonElevation3;
        int i10;
        Shape shape3;
        BorderStroke borderStroke2;
        int i11;
        ButtonColors buttonColors2;
        Shape shape4;
        ButtonColors buttonColors3;
        PaddingValues paddingValues3;
        Composer composer2;
        final Shape shape5;
        final ButtonColors buttonColors4;
        final BorderStroke borderStroke3;
        final PaddingValues paddingValues4;
        final Modifier modifier3;
        final boolean z4;
        final MutableInteractionSource mutableInteractionSource4;
        final ButtonElevation buttonElevation4;
        ScopeUpdateScope endRestartGroup;
        int i12;
        int i13;
        int i14;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1407783317);
        ComposerKt.sourceInformation(startRestartGroup, "C(OutlinedButton)P(8,7,5,6,4,9!2,3)170@8036L39,172@8150L6,173@8207L14,174@8265L22,177@8405L270:Button.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i15 = i2 & 2;
        if (i15 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i3 |= startRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((57344 & i) == 0) {
                        buttonElevation2 = buttonElevation;
                        i3 |= startRestartGroup.changed(buttonElevation2) ? 16384 : 8192;
                        if ((458752 & i) == 0) {
                            if ((i2 & 32) == 0) {
                                shape2 = shape;
                                if (startRestartGroup.changed(shape2)) {
                                    i14 = 131072;
                                    i3 |= i14;
                                }
                            } else {
                                shape2 = shape;
                            }
                            i14 = 65536;
                            i3 |= i14;
                        } else {
                            shape2 = shape;
                        }
                        if ((3670016 & i) == 0) {
                            if ((i2 & 64) == 0 && startRestartGroup.changed(borderStroke)) {
                                i13 = 1048576;
                                i3 |= i13;
                            }
                            i13 = 524288;
                            i3 |= i13;
                        }
                        if ((i & 29360128) == 0) {
                            if ((i2 & 128) == 0 && startRestartGroup.changed(buttonColors)) {
                                i12 = 8388608;
                                i3 |= i12;
                            }
                            i12 = 4194304;
                            i3 |= i12;
                        }
                        i7 = i2 & 256;
                        if (i7 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 234881024) == 0) {
                            i8 = i7;
                            paddingValues2 = paddingValues;
                            i3 |= startRestartGroup.changed(paddingValues2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                            if ((i2 & 512) != 0) {
                                if ((1879048192 & i) == 0) {
                                    i9 = startRestartGroup.changed(content) ? 536870912 : 268435456;
                                }
                                if (((1533916891 & i3) ^ 306783378) == 0 || !startRestartGroup.getSkipping()) {
                                    startRestartGroup.startDefaults();
                                    if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                        modifier2 = i15 != 0 ? Modifier.INSTANCE : modifier;
                                        z3 = i4 != 0 ? true : z2;
                                        if (i5 != 0) {
                                            startRestartGroup.startReplaceableGroup(-3687241);
                                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                            Object rememberedValue = startRestartGroup.rememberedValue();
                                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                startRestartGroup.updateRememberedValue(rememberedValue);
                                            }
                                            startRestartGroup.endReplaceableGroup();
                                            mutableInteractionSource3 = (MutableInteractionSource) rememberedValue;
                                        } else {
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                        }
                                        buttonElevation3 = i6 != 0 ? null : buttonElevation2;
                                        if ((i2 & 32) != 0) {
                                            i10 = i3 & (-458753);
                                            shape3 = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall();
                                        } else {
                                            i10 = i3;
                                            shape3 = shape2;
                                        }
                                        if ((i2 & 64) != 0) {
                                            i11 = i10 & (-3670017);
                                            borderStroke2 = ButtonDefaults.INSTANCE.getOutlinedBorder(startRestartGroup, 6);
                                        } else {
                                            borderStroke2 = borderStroke;
                                            i11 = i10;
                                        }
                                        if ((i2 & 128) != 0) {
                                            buttonColors2 = ButtonDefaults.INSTANCE.m787outlinedButtonColorsRGew2ao(0L, 0L, 0L, startRestartGroup, KfsConstant.KFS_RSA_KEY_LEN_3072, 7);
                                            i11 &= -29360129;
                                        } else {
                                            buttonColors2 = buttonColors;
                                        }
                                        if (i8 != 0) {
                                            shape4 = shape3;
                                            buttonColors3 = buttonColors2;
                                            i3 = i11;
                                            paddingValues3 = ButtonDefaults.INSTANCE.getContentPadding();
                                        } else {
                                            shape4 = shape3;
                                            buttonColors3 = buttonColors2;
                                            i3 = i11;
                                            paddingValues3 = paddingValues;
                                        }
                                    } else {
                                        startRestartGroup.skipToGroupEnd();
                                        if ((i2 & 32) != 0) {
                                            i3 &= -458753;
                                        }
                                        if ((i2 & 64) != 0) {
                                            i3 &= -3670017;
                                        }
                                        if ((i2 & 128) != 0) {
                                            i3 &= -29360129;
                                        }
                                        modifier2 = modifier;
                                        borderStroke2 = borderStroke;
                                        buttonColors3 = buttonColors;
                                        z3 = z2;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        buttonElevation3 = buttonElevation2;
                                        shape4 = shape2;
                                        paddingValues3 = paddingValues2;
                                    }
                                    startRestartGroup.endDefaults();
                                    composer2 = startRestartGroup;
                                    Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                                    shape5 = shape4;
                                    buttonColors4 = buttonColors3;
                                    borderStroke3 = borderStroke2;
                                    paddingValues4 = paddingValues3;
                                    modifier3 = modifier2;
                                    z4 = z3;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    buttonElevation4 = buttonElevation3;
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    modifier3 = modifier;
                                    borderStroke3 = borderStroke;
                                    z4 = z2;
                                    mutableInteractionSource4 = mutableInteractionSource2;
                                    buttonElevation4 = buttonElevation2;
                                    shape5 = shape2;
                                    paddingValues4 = paddingValues2;
                                    composer2 = startRestartGroup;
                                    buttonColors4 = buttonColors;
                                }
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                    return;
                                }
                                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$OutlinedButton$2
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

                                    public final void invoke(Composer composer3, int i16) {
                                        ButtonKt.OutlinedButton(onClick, modifier3, z4, mutableInteractionSource4, buttonElevation4, shape5, borderStroke3, buttonColors4, paddingValues4, content, composer3, i | 1, i2);
                                    }
                                });
                                return;
                            }
                            i9 = LZMA2Options.DICT_SIZE_MAX;
                            i3 |= i9;
                            if (((1533916891 & i3) ^ 306783378) == 0) {
                            }
                            startRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                            }
                            if (i15 != 0) {
                            }
                            if (i4 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if ((i2 & 32) != 0) {
                            }
                            if ((i2 & 64) != 0) {
                            }
                            if ((i2 & 128) != 0) {
                            }
                            if (i8 != 0) {
                            }
                            startRestartGroup.endDefaults();
                            composer2 = startRestartGroup;
                            Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                            shape5 = shape4;
                            buttonColors4 = buttonColors3;
                            borderStroke3 = borderStroke2;
                            paddingValues4 = paddingValues3;
                            modifier3 = modifier2;
                            z4 = z3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            buttonElevation4 = buttonElevation3;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                            }
                        }
                        i8 = i7;
                        paddingValues2 = paddingValues;
                        if ((i2 & 512) != 0) {
                        }
                        i3 |= i9;
                        if (((1533916891 & i3) ^ 306783378) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i15 != 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if ((i2 & 32) != 0) {
                        }
                        if ((i2 & 64) != 0) {
                        }
                        if ((i2 & 128) != 0) {
                        }
                        if (i8 != 0) {
                        }
                        startRestartGroup.endDefaults();
                        composer2 = startRestartGroup;
                        Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                        shape5 = shape4;
                        buttonColors4 = buttonColors3;
                        borderStroke3 = borderStroke2;
                        paddingValues4 = paddingValues3;
                        modifier3 = modifier2;
                        z4 = z3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        buttonElevation4 = buttonElevation3;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    buttonElevation2 = buttonElevation;
                    if ((458752 & i) == 0) {
                    }
                    if ((3670016 & i) == 0) {
                    }
                    if ((i & 29360128) == 0) {
                    }
                    i7 = i2 & 256;
                    if (i7 != 0) {
                    }
                    i8 = i7;
                    paddingValues2 = paddingValues;
                    if ((i2 & 512) != 0) {
                    }
                    i3 |= i9;
                    if (((1533916891 & i3) ^ 306783378) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i15 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if ((i2 & 32) != 0) {
                    }
                    if ((i2 & 64) != 0) {
                    }
                    if ((i2 & 128) != 0) {
                    }
                    if (i8 != 0) {
                    }
                    startRestartGroup.endDefaults();
                    composer2 = startRestartGroup;
                    Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                    shape5 = shape4;
                    buttonColors4 = buttonColors3;
                    borderStroke3 = borderStroke2;
                    paddingValues4 = paddingValues3;
                    modifier3 = modifier2;
                    z4 = z3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    buttonElevation4 = buttonElevation3;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                buttonElevation2 = buttonElevation;
                if ((458752 & i) == 0) {
                }
                if ((3670016 & i) == 0) {
                }
                if ((i & 29360128) == 0) {
                }
                i7 = i2 & 256;
                if (i7 != 0) {
                }
                i8 = i7;
                paddingValues2 = paddingValues;
                if ((i2 & 512) != 0) {
                }
                i3 |= i9;
                if (((1533916891 & i3) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i15 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if ((i2 & 32) != 0) {
                }
                if ((i2 & 64) != 0) {
                }
                if ((i2 & 128) != 0) {
                }
                if (i8 != 0) {
                }
                startRestartGroup.endDefaults();
                composer2 = startRestartGroup;
                Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                shape5 = shape4;
                buttonColors4 = buttonColors3;
                borderStroke3 = borderStroke2;
                paddingValues4 = paddingValues3;
                modifier3 = modifier2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                buttonElevation4 = buttonElevation3;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            buttonElevation2 = buttonElevation;
            if ((458752 & i) == 0) {
            }
            if ((3670016 & i) == 0) {
            }
            if ((i & 29360128) == 0) {
            }
            i7 = i2 & 256;
            if (i7 != 0) {
            }
            i8 = i7;
            paddingValues2 = paddingValues;
            if ((i2 & 512) != 0) {
            }
            i3 |= i9;
            if (((1533916891 & i3) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i15 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            if ((i2 & 64) != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            if (i8 != 0) {
            }
            startRestartGroup.endDefaults();
            composer2 = startRestartGroup;
            Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
            shape5 = shape4;
            buttonColors4 = buttonColors3;
            borderStroke3 = borderStroke2;
            paddingValues4 = paddingValues3;
            modifier3 = modifier2;
            z4 = z3;
            mutableInteractionSource4 = mutableInteractionSource3;
            buttonElevation4 = buttonElevation3;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        buttonElevation2 = buttonElevation;
        if ((458752 & i) == 0) {
        }
        if ((3670016 & i) == 0) {
        }
        if ((i & 29360128) == 0) {
        }
        i7 = i2 & 256;
        if (i7 != 0) {
        }
        i8 = i7;
        paddingValues2 = paddingValues;
        if ((i2 & 512) != 0) {
        }
        i3 |= i9;
        if (((1533916891 & i3) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i15 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        if ((i2 & 64) != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        if (i8 != 0) {
        }
        startRestartGroup.endDefaults();
        composer2 = startRestartGroup;
        Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape4, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
        shape5 = shape4;
        buttonColors4 = buttonColors3;
        borderStroke3 = borderStroke2;
        paddingValues4 = paddingValues3;
        modifier3 = modifier2;
        z4 = z3;
        mutableInteractionSource4 = mutableInteractionSource3;
        buttonElevation4 = buttonElevation3;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextButton(final Function0<Unit> onClick, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        int i6;
        ButtonElevation buttonElevation2;
        int i7;
        int i8;
        int i9;
        final PaddingValues paddingValues2;
        int i10;
        Modifier modifier2;
        boolean z3;
        MutableInteractionSource mutableInteractionSource3;
        ButtonElevation buttonElevation3;
        int i11;
        Shape shape2;
        BorderStroke borderStroke2;
        ButtonColors buttonColors2;
        Shape shape3;
        ButtonColors buttonColors3;
        PaddingValues paddingValues3;
        Composer composer2;
        final Shape shape4;
        final ButtonColors buttonColors4;
        final Modifier modifier3;
        final boolean z4;
        final MutableInteractionSource mutableInteractionSource4;
        final ButtonElevation buttonElevation4;
        final BorderStroke borderStroke3;
        ScopeUpdateScope endRestartGroup;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1048282677);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextButton)P(8,7,5,6,4,9!2,3)223@10581L39,225@10695L6,227@10785L18,230@10931L270:Button.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i3 |= startRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((57344 & i) == 0) {
                        buttonElevation2 = buttonElevation;
                        i3 |= startRestartGroup.changed(buttonElevation2) ? 16384 : 8192;
                        if ((458752 & i) == 0) {
                            if ((i2 & 32) == 0 && startRestartGroup.changed(shape)) {
                                i13 = 131072;
                                i3 |= i13;
                            }
                            i13 = 65536;
                            i3 |= i13;
                        }
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 3670016) == 0) {
                            i3 |= startRestartGroup.changed(borderStroke) ? 1048576 : 524288;
                        }
                        if ((i & 29360128) == 0) {
                            if ((i2 & 128) == 0 && startRestartGroup.changed(buttonColors)) {
                                i12 = 8388608;
                                i3 |= i12;
                            }
                            i12 = 4194304;
                            i3 |= i12;
                        }
                        i8 = i2 & 256;
                        if (i8 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 234881024) == 0) {
                            i9 = i8;
                            paddingValues2 = paddingValues;
                            i3 |= startRestartGroup.changed(paddingValues2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                            if ((i2 & 512) != 0) {
                                if ((1879048192 & i) == 0) {
                                    i10 = startRestartGroup.changed(content) ? 536870912 : 268435456;
                                }
                                if (((1533916891 & i3) ^ 306783378) == 0 || !startRestartGroup.getSkipping()) {
                                    startRestartGroup.startDefaults();
                                    if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                        modifier2 = i14 != 0 ? Modifier.INSTANCE : modifier;
                                        z3 = i4 != 0 ? true : z2;
                                        if (i5 != 0) {
                                            startRestartGroup.startReplaceableGroup(-3687241);
                                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                            Object rememberedValue = startRestartGroup.rememberedValue();
                                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                                                startRestartGroup.updateRememberedValue(rememberedValue);
                                            }
                                            startRestartGroup.endReplaceableGroup();
                                            mutableInteractionSource3 = (MutableInteractionSource) rememberedValue;
                                        } else {
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                        }
                                        buttonElevation3 = i6 != 0 ? null : buttonElevation2;
                                        if ((i2 & 32) != 0) {
                                            i11 = i3 & (-458753);
                                            shape2 = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall();
                                        } else {
                                            i11 = i3;
                                            shape2 = shape;
                                        }
                                        borderStroke2 = i7 != 0 ? null : borderStroke;
                                        if ((i2 & 128) != 0) {
                                            buttonColors2 = ButtonDefaults.INSTANCE.m788textButtonColorsRGew2ao(0L, 0L, 0L, startRestartGroup, KfsConstant.KFS_RSA_KEY_LEN_3072, 7);
                                            i11 &= -29360129;
                                        } else {
                                            buttonColors2 = buttonColors;
                                        }
                                        if (i9 != 0) {
                                            shape3 = shape2;
                                            buttonColors3 = buttonColors2;
                                            i3 = i11;
                                            paddingValues3 = ButtonDefaults.INSTANCE.getTextButtonContentPadding();
                                        } else {
                                            shape3 = shape2;
                                            buttonColors3 = buttonColors2;
                                            i3 = i11;
                                            paddingValues3 = paddingValues;
                                        }
                                    } else {
                                        startRestartGroup.skipToGroupEnd();
                                        if ((i2 & 32) != 0) {
                                            i3 &= -458753;
                                        }
                                        if ((i2 & 128) != 0) {
                                            i3 &= -29360129;
                                        }
                                        modifier2 = modifier;
                                        shape3 = shape;
                                        borderStroke2 = borderStroke;
                                        buttonColors3 = buttonColors;
                                        z3 = z2;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        buttonElevation3 = buttonElevation2;
                                        paddingValues3 = paddingValues2;
                                    }
                                    startRestartGroup.endDefaults();
                                    composer2 = startRestartGroup;
                                    Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                                    shape4 = shape3;
                                    buttonColors4 = buttonColors3;
                                    paddingValues2 = paddingValues3;
                                    modifier3 = modifier2;
                                    z4 = z3;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    buttonElevation4 = buttonElevation3;
                                    borderStroke3 = borderStroke2;
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    modifier3 = modifier;
                                    borderStroke3 = borderStroke;
                                    z4 = z2;
                                    mutableInteractionSource4 = mutableInteractionSource2;
                                    buttonElevation4 = buttonElevation2;
                                    composer2 = startRestartGroup;
                                    shape4 = shape;
                                    buttonColors4 = buttonColors;
                                }
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                    return;
                                }
                                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt$TextButton$2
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

                                    public final void invoke(Composer composer3, int i15) {
                                        ButtonKt.TextButton(onClick, modifier3, z4, mutableInteractionSource4, buttonElevation4, shape4, borderStroke3, buttonColors4, paddingValues2, content, composer3, i | 1, i2);
                                    }
                                });
                                return;
                            }
                            i10 = LZMA2Options.DICT_SIZE_MAX;
                            i3 |= i10;
                            if (((1533916891 & i3) ^ 306783378) == 0) {
                            }
                            startRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                            }
                            if (i14 != 0) {
                            }
                            if (i4 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if ((i2 & 32) != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if ((i2 & 128) != 0) {
                            }
                            if (i9 != 0) {
                            }
                            startRestartGroup.endDefaults();
                            composer2 = startRestartGroup;
                            Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                            shape4 = shape3;
                            buttonColors4 = buttonColors3;
                            paddingValues2 = paddingValues3;
                            modifier3 = modifier2;
                            z4 = z3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            buttonElevation4 = buttonElevation3;
                            borderStroke3 = borderStroke2;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                            }
                        }
                        i9 = i8;
                        paddingValues2 = paddingValues;
                        if ((i2 & 512) != 0) {
                        }
                        i3 |= i10;
                        if (((1533916891 & i3) ^ 306783378) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if ((i2 & 32) != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i2 & 128) != 0) {
                        }
                        if (i9 != 0) {
                        }
                        startRestartGroup.endDefaults();
                        composer2 = startRestartGroup;
                        Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                        shape4 = shape3;
                        buttonColors4 = buttonColors3;
                        paddingValues2 = paddingValues3;
                        modifier3 = modifier2;
                        z4 = z3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        buttonElevation4 = buttonElevation3;
                        borderStroke3 = borderStroke2;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    buttonElevation2 = buttonElevation;
                    if ((458752 & i) == 0) {
                    }
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    if ((i & 29360128) == 0) {
                    }
                    i8 = i2 & 256;
                    if (i8 != 0) {
                    }
                    i9 = i8;
                    paddingValues2 = paddingValues;
                    if ((i2 & 512) != 0) {
                    }
                    i3 |= i10;
                    if (((1533916891 & i3) ^ 306783378) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if ((i2 & 32) != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if ((i2 & 128) != 0) {
                    }
                    if (i9 != 0) {
                    }
                    startRestartGroup.endDefaults();
                    composer2 = startRestartGroup;
                    Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                    shape4 = shape3;
                    buttonColors4 = buttonColors3;
                    paddingValues2 = paddingValues3;
                    modifier3 = modifier2;
                    z4 = z3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    buttonElevation4 = buttonElevation3;
                    borderStroke3 = borderStroke2;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                buttonElevation2 = buttonElevation;
                if ((458752 & i) == 0) {
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                if ((i & 29360128) == 0) {
                }
                i8 = i2 & 256;
                if (i8 != 0) {
                }
                i9 = i8;
                paddingValues2 = paddingValues;
                if ((i2 & 512) != 0) {
                }
                i3 |= i10;
                if (((1533916891 & i3) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i14 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if ((i2 & 32) != 0) {
                }
                if (i7 != 0) {
                }
                if ((i2 & 128) != 0) {
                }
                if (i9 != 0) {
                }
                startRestartGroup.endDefaults();
                composer2 = startRestartGroup;
                Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
                shape4 = shape3;
                buttonColors4 = buttonColors3;
                paddingValues2 = paddingValues3;
                modifier3 = modifier2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                buttonElevation4 = buttonElevation3;
                borderStroke3 = borderStroke2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            buttonElevation2 = buttonElevation;
            if ((458752 & i) == 0) {
            }
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            if ((i & 29360128) == 0) {
            }
            i8 = i2 & 256;
            if (i8 != 0) {
            }
            i9 = i8;
            paddingValues2 = paddingValues;
            if ((i2 & 512) != 0) {
            }
            i3 |= i10;
            if (((1533916891 & i3) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i14 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            if (i7 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            if (i9 != 0) {
            }
            startRestartGroup.endDefaults();
            composer2 = startRestartGroup;
            Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
            shape4 = shape3;
            buttonColors4 = buttonColors3;
            paddingValues2 = paddingValues3;
            modifier3 = modifier2;
            z4 = z3;
            mutableInteractionSource4 = mutableInteractionSource3;
            buttonElevation4 = buttonElevation3;
            borderStroke3 = borderStroke2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        buttonElevation2 = buttonElevation;
        if ((458752 & i) == 0) {
        }
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        if ((i & 29360128) == 0) {
        }
        i8 = i2 & 256;
        if (i8 != 0) {
        }
        i9 = i8;
        paddingValues2 = paddingValues;
        if ((i2 & 512) != 0) {
        }
        i3 |= i10;
        if (((1533916891 & i3) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i14 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        if (i9 != 0) {
        }
        startRestartGroup.endDefaults();
        composer2 = startRestartGroup;
        Button(onClick, modifier2, z3, mutableInteractionSource3, buttonElevation3, shape3, borderStroke2, buttonColors3, paddingValues3, content, startRestartGroup, i3 & 2147483646, 0);
        shape4 = shape3;
        buttonColors4 = buttonColors3;
        paddingValues2 = paddingValues3;
        modifier3 = modifier2;
        z4 = z3;
        mutableInteractionSource4 = mutableInteractionSource3;
        buttonElevation4 = buttonElevation3;
        borderStroke3 = borderStroke2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Button$lambda-1, reason: not valid java name */
    public static final long m789Button$lambda1(State<Color> state) {
        return state.getValue().m1479unboximpl();
    }
}
