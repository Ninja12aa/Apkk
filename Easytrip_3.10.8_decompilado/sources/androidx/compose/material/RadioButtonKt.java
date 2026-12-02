package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* compiled from: RadioButton.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0013\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\"\u0013\u0010\t\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"RadioAnimationDuration", "", "RadioButtonDotSize", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", "RadioButtonRippleRadius", "RadioButtonSize", "RadioRadius", "RadioStrokeWidth", "RadioButton", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/RadioButtonColors;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/RadioButtonColors;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RadioButtonKt {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize;
    private static final float RadioButtonPadding;
    private static final float RadioButtonRippleRadius = Dp.m3412constructorimpl(24);
    private static final float RadioButtonSize;
    private static final float RadioRadius;
    private static final float RadioStrokeWidth;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0066  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RadioButton(final boolean z, final Function0<Unit> function0, Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, RadioButtonColors radioButtonColors, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        RadioButtonColors radioButtonColors2;
        MutableInteractionSource mutableInteractionSource3;
        int i6;
        Modifier modifier3;
        boolean z4;
        MutableInteractionSource mutableInteractionSource4;
        float m3412constructorimpl;
        Composer composer2;
        final State<Dp> state;
        RadioButtonColors radioButtonColors3;
        ?? r12;
        boolean z5;
        Modifier modifier4;
        final State<Color> state2;
        Modifier.Companion companion;
        boolean changed;
        Object rememberedValue;
        final MutableInteractionSource mutableInteractionSource5;
        final boolean z6;
        final RadioButtonColors radioButtonColors4;
        ScopeUpdateScope endRestartGroup;
        int i7;
        Composer startRestartGroup = composer.startRestartGroup(1941631786);
        ComposerKt.sourceInformation(startRestartGroup, "C(RadioButton)P(5,4,3,1,2)78@3687L39,79@3780L8,81@3813L164,85@4006L29,109@4847L385,102@4551L681:RadioButton.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= startRestartGroup.changed(function0) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i & 7168) == 0) {
                z3 = z2;
                i3 |= startRestartGroup.changed(z3) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((57344 & i) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i3 |= startRestartGroup.changed(mutableInteractionSource2) ? 16384 : 8192;
                    if ((458752 & i) != 0) {
                        if ((i2 & 32) == 0) {
                            radioButtonColors2 = radioButtonColors;
                            if (startRestartGroup.changed(radioButtonColors2)) {
                                i7 = 131072;
                                i3 |= i7;
                            }
                        } else {
                            radioButtonColors2 = radioButtonColors;
                        }
                        i7 = 65536;
                        i3 |= i7;
                    } else {
                        radioButtonColors2 = radioButtonColors;
                    }
                    if (((374491 & i3) ^ 74898) == 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion2 = i8 == 0 ? Modifier.INSTANCE : modifier2;
                            boolean z7 = i4 == 0 ? true : z3;
                            if (i5 == 0) {
                                startRestartGroup.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                Object rememberedValue2 = startRestartGroup.rememberedValue();
                                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                                    startRestartGroup.updateRememberedValue(rememberedValue2);
                                }
                                startRestartGroup.endReplaceableGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) rememberedValue2;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if ((i2 & 32) == 0) {
                                i6 = i3 & (-458753);
                                modifier3 = companion2;
                                z4 = z7;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                radioButtonColors2 = RadioButtonDefaults.INSTANCE.m991colorsRGew2ao(0L, 0L, 0L, startRestartGroup, KfsConstant.KFS_RSA_KEY_LEN_3072, 7);
                            } else {
                                i6 = i3;
                                modifier3 = companion2;
                                z4 = z7;
                                mutableInteractionSource4 = mutableInteractionSource3;
                            }
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            i6 = i3;
                            modifier3 = modifier2;
                            z4 = z3;
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        startRestartGroup.endDefaults();
                        if (!z) {
                            m3412constructorimpl = Dp.m3412constructorimpl(RadioButtonDotSize / 2);
                        } else {
                            m3412constructorimpl = Dp.m3412constructorimpl(0);
                        }
                        State<Dp> m142animateDpAsStateKz89ssw = AnimateAsStateKt.m142animateDpAsStateKz89ssw(m3412constructorimpl, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, startRestartGroup, 48, 4);
                        int i9 = i6 >> 9;
                        State<Color> radioColor = radioButtonColors2.radioColor(z4, z, startRestartGroup, (i9 & 896) | (i9 & 14) | ((i6 << 3) & 112));
                        startRestartGroup.startReplaceableGroup(1941632354);
                        ComposerKt.sourceInformation(startRestartGroup, "94@4361L123");
                        if (function0 == null) {
                            radioButtonColors3 = radioButtonColors2;
                            z5 = z4;
                            modifier4 = modifier3;
                            composer2 = startRestartGroup;
                            r12 = 0;
                            state2 = radioColor;
                            state = m142animateDpAsStateKz89ssw;
                            companion = SelectableKt.m533selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource4, RippleKt.m1096rememberRipple9IZ8Weo(false, RadioButtonRippleRadius, 0L, startRestartGroup, 54, 4), z5, Role.m3060boximpl(Role.INSTANCE.m3070getRadioButtono7Vup1c()), function0);
                        } else {
                            composer2 = startRestartGroup;
                            state = m142animateDpAsStateKz89ssw;
                            radioButtonColors3 = radioButtonColors2;
                            r12 = 0;
                            z5 = z4;
                            modifier4 = modifier3;
                            state2 = radioColor;
                            companion = Modifier.INSTANCE;
                        }
                        composer2.endReplaceableGroup();
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        if (function0 != null) {
                            companion3 = TouchTargetKt.minimumTouchTargetSize(companion3);
                        }
                        Modifier modifier5 = modifier4;
                        Modifier m447requiredSize3ABfNKs = SizeKt.m447requiredSize3ABfNKs(PaddingKt.m413padding3ABfNKs(SizeKt.wrapContentSize$default(modifier5.then(companion3).then(companion), Alignment.INSTANCE.getCenter(), r12, 2, null), RadioButtonPadding), RadioButtonSize);
                        composer2.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                        changed = composer2.changed(state2) | composer2.changed(state);
                        rememberedValue = composer2.rememberedValue();
                        if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2$1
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
                                public final void invoke2(DrawScope Canvas) {
                                    float f;
                                    float f2;
                                    Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                                    f = RadioButtonKt.RadioStrokeWidth;
                                    float f3 = Canvas.mo326toPx0680j_4(f);
                                    long m1479unboximpl = state2.getValue().m1479unboximpl();
                                    f2 = RadioButtonKt.RadioRadius;
                                    float f4 = f3 / 2;
                                    DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, m1479unboximpl, Canvas.mo326toPx0680j_4(f2) - f4, 0L, 0.0f, new Stroke(f3, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                                    if (Dp.m3411compareTo0680j_4(state.getValue().m3426unboximpl(), Dp.m3412constructorimpl(0)) > 0) {
                                        DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, state2.getValue().m1479unboximpl(), Canvas.mo326toPx0680j_4(state.getValue().m3426unboximpl()) - f4, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
                                    }
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue);
                        }
                        composer2.endReplaceableGroup();
                        CanvasKt.Canvas(m447requiredSize3ABfNKs, (Function1) rememberedValue, composer2, r12);
                        modifier2 = modifier5;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        z6 = z5;
                        radioButtonColors4 = radioButtonColors3;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        z6 = z3;
                        mutableInteractionSource5 = mutableInteractionSource2;
                        radioButtonColors4 = radioButtonColors2;
                        composer2 = startRestartGroup;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                        return;
                    }
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$3
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            RadioButtonKt.RadioButton(z, function0, modifier2, z6, mutableInteractionSource5, radioButtonColors4, composer3, i | 1, i2);
                        }
                    });
                    return;
                }
                mutableInteractionSource2 = mutableInteractionSource;
                if ((458752 & i) != 0) {
                }
                if (((374491 & i3) ^ 74898) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i8 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                if ((i2 & 32) == 0) {
                }
                startRestartGroup.endDefaults();
                if (!z) {
                }
                State<Dp> m142animateDpAsStateKz89ssw2 = AnimateAsStateKt.m142animateDpAsStateKz89ssw(m3412constructorimpl, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, startRestartGroup, 48, 4);
                int i92 = i6 >> 9;
                State<Color> radioColor2 = radioButtonColors2.radioColor(z4, z, startRestartGroup, (i92 & 896) | (i92 & 14) | ((i6 << 3) & 112));
                startRestartGroup.startReplaceableGroup(1941632354);
                ComposerKt.sourceInformation(startRestartGroup, "94@4361L123");
                if (function0 == null) {
                }
                composer2.endReplaceableGroup();
                Modifier.Companion companion32 = Modifier.INSTANCE;
                if (function0 != null) {
                }
                Modifier modifier52 = modifier4;
                Modifier m447requiredSize3ABfNKs2 = SizeKt.m447requiredSize3ABfNKs(PaddingKt.m413padding3ABfNKs(SizeKt.wrapContentSize$default(modifier52.then(companion32).then(companion), Alignment.INSTANCE.getCenter(), r12, 2, null), RadioButtonPadding), RadioButtonSize);
                composer2.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                changed = composer2.changed(state2) | composer2.changed(state);
                rememberedValue = composer2.rememberedValue();
                if (!changed) {
                }
                rememberedValue = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2$1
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
                    public final void invoke2(DrawScope Canvas) {
                        float f;
                        float f2;
                        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                        f = RadioButtonKt.RadioStrokeWidth;
                        float f3 = Canvas.mo326toPx0680j_4(f);
                        long m1479unboximpl = state2.getValue().m1479unboximpl();
                        f2 = RadioButtonKt.RadioRadius;
                        float f4 = f3 / 2;
                        DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, m1479unboximpl, Canvas.mo326toPx0680j_4(f2) - f4, 0L, 0.0f, new Stroke(f3, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if (Dp.m3411compareTo0680j_4(state.getValue().m3426unboximpl(), Dp.m3412constructorimpl(0)) > 0) {
                            DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, state2.getValue().m1479unboximpl(), Canvas.mo326toPx0680j_4(state.getValue().m3426unboximpl()) - f4, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
                        }
                    }
                };
                composer2.updateRememberedValue(rememberedValue);
                composer2.endReplaceableGroup();
                CanvasKt.Canvas(m447requiredSize3ABfNKs2, (Function1) rememberedValue, composer2, r12);
                modifier2 = modifier52;
                mutableInteractionSource5 = mutableInteractionSource4;
                z6 = z5;
                radioButtonColors4 = radioButtonColors3;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            z3 = z2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            if ((458752 & i) != 0) {
            }
            if (((374491 & i3) ^ 74898) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i8 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            if ((i2 & 32) == 0) {
            }
            startRestartGroup.endDefaults();
            if (!z) {
            }
            State<Dp> m142animateDpAsStateKz89ssw22 = AnimateAsStateKt.m142animateDpAsStateKz89ssw(m3412constructorimpl, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, startRestartGroup, 48, 4);
            int i922 = i6 >> 9;
            State<Color> radioColor22 = radioButtonColors2.radioColor(z4, z, startRestartGroup, (i922 & 896) | (i922 & 14) | ((i6 << 3) & 112));
            startRestartGroup.startReplaceableGroup(1941632354);
            ComposerKt.sourceInformation(startRestartGroup, "94@4361L123");
            if (function0 == null) {
            }
            composer2.endReplaceableGroup();
            Modifier.Companion companion322 = Modifier.INSTANCE;
            if (function0 != null) {
            }
            Modifier modifier522 = modifier4;
            Modifier m447requiredSize3ABfNKs22 = SizeKt.m447requiredSize3ABfNKs(PaddingKt.m413padding3ABfNKs(SizeKt.wrapContentSize$default(modifier522.then(companion322).then(companion), Alignment.INSTANCE.getCenter(), r12, 2, null), RadioButtonPadding), RadioButtonSize);
            composer2.startReplaceableGroup(-3686552);
            ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
            changed = composer2.changed(state2) | composer2.changed(state);
            rememberedValue = composer2.rememberedValue();
            if (!changed) {
            }
            rememberedValue = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2$1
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
                public final void invoke2(DrawScope Canvas) {
                    float f;
                    float f2;
                    Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                    f = RadioButtonKt.RadioStrokeWidth;
                    float f3 = Canvas.mo326toPx0680j_4(f);
                    long m1479unboximpl = state2.getValue().m1479unboximpl();
                    f2 = RadioButtonKt.RadioRadius;
                    float f4 = f3 / 2;
                    DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, m1479unboximpl, Canvas.mo326toPx0680j_4(f2) - f4, 0L, 0.0f, new Stroke(f3, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                    if (Dp.m3411compareTo0680j_4(state.getValue().m3426unboximpl(), Dp.m3412constructorimpl(0)) > 0) {
                        DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, state2.getValue().m1479unboximpl(), Canvas.mo326toPx0680j_4(state.getValue().m3426unboximpl()) - f4, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
                    }
                }
            };
            composer2.updateRememberedValue(rememberedValue);
            composer2.endReplaceableGroup();
            CanvasKt.Canvas(m447requiredSize3ABfNKs22, (Function1) rememberedValue, composer2, r12);
            modifier2 = modifier522;
            mutableInteractionSource5 = mutableInteractionSource4;
            z6 = z5;
            radioButtonColors4 = radioButtonColors3;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z3 = z2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        if ((458752 & i) != 0) {
        }
        if (((374491 & i3) ^ 74898) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i8 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        if ((i2 & 32) == 0) {
        }
        startRestartGroup.endDefaults();
        if (!z) {
        }
        State<Dp> m142animateDpAsStateKz89ssw222 = AnimateAsStateKt.m142animateDpAsStateKz89ssw(m3412constructorimpl, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, startRestartGroup, 48, 4);
        int i9222 = i6 >> 9;
        State<Color> radioColor222 = radioButtonColors2.radioColor(z4, z, startRestartGroup, (i9222 & 896) | (i9222 & 14) | ((i6 << 3) & 112));
        startRestartGroup.startReplaceableGroup(1941632354);
        ComposerKt.sourceInformation(startRestartGroup, "94@4361L123");
        if (function0 == null) {
        }
        composer2.endReplaceableGroup();
        Modifier.Companion companion3222 = Modifier.INSTANCE;
        if (function0 != null) {
        }
        Modifier modifier5222 = modifier4;
        Modifier m447requiredSize3ABfNKs222 = SizeKt.m447requiredSize3ABfNKs(PaddingKt.m413padding3ABfNKs(SizeKt.wrapContentSize$default(modifier5222.then(companion3222).then(companion), Alignment.INSTANCE.getCenter(), r12, 2, null), RadioButtonPadding), RadioButtonSize);
        composer2.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
        changed = composer2.changed(state2) | composer2.changed(state);
        rememberedValue = composer2.rememberedValue();
        if (!changed) {
        }
        rememberedValue = (Function1) new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.RadioButtonKt$RadioButton$2$1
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
            public final void invoke2(DrawScope Canvas) {
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                f = RadioButtonKt.RadioStrokeWidth;
                float f3 = Canvas.mo326toPx0680j_4(f);
                long m1479unboximpl = state2.getValue().m1479unboximpl();
                f2 = RadioButtonKt.RadioRadius;
                float f4 = f3 / 2;
                DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, m1479unboximpl, Canvas.mo326toPx0680j_4(f2) - f4, 0L, 0.0f, new Stroke(f3, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                if (Dp.m3411compareTo0680j_4(state.getValue().m3426unboximpl(), Dp.m3412constructorimpl(0)) > 0) {
                    DrawScope.DefaultImpls.m1892drawCircleVaOC9Bg$default(Canvas, state2.getValue().m1479unboximpl(), Canvas.mo326toPx0680j_4(state.getValue().m3426unboximpl()) - f4, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
                }
            }
        };
        composer2.updateRememberedValue(rememberedValue);
        composer2.endReplaceableGroup();
        CanvasKt.Canvas(m447requiredSize3ABfNKs222, (Function1) rememberedValue, composer2, r12);
        modifier2 = modifier5222;
        mutableInteractionSource5 = mutableInteractionSource4;
        z6 = z5;
        radioButtonColors4 = radioButtonColors3;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    static {
        float f = 2;
        RadioButtonPadding = Dp.m3412constructorimpl(f);
        float m3412constructorimpl = Dp.m3412constructorimpl(20);
        RadioButtonSize = m3412constructorimpl;
        RadioRadius = Dp.m3412constructorimpl(m3412constructorimpl / f);
        RadioButtonDotSize = Dp.m3412constructorimpl(12);
        RadioStrokeWidth = Dp.m3412constructorimpl(f);
    }
}
