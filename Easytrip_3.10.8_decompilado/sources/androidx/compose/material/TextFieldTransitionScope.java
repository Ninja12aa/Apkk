package androidx.compose.material;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TextFieldImpl.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JÊ\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0002\b\f2\u0006\u0010\r\u001a\u00020\u000e2z\u0010\u000f\u001av\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0002\b\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/material/TextFieldTransitionScope;", "", "()V", "Transition", "", "inputState", "Landroidx/compose/material/InputPhase;", "focusedTextStyleColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextStyleColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "showLabel", "", "content", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "Landroidx/compose/ui/unit/Dp;", "indicatorWidth", "placeholderOpacity", "Transition-DTcfvLk", "(Landroidx/compose/material/InputPhase;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function7;Landroidx/compose/runtime/Composer;I)V", "material_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldTransitionScope {
    public static final TextFieldTransitionScope INSTANCE = new TextFieldTransitionScope();

    /* compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InputPhase.values().length];
            iArr[InputPhase.Focused.ordinal()] = 1;
            iArr[InputPhase.UnfocusedEmpty.ordinal()] = 2;
            iArr[InputPhase.UnfocusedNotEmpty.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TextFieldTransitionScope() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x028c, code lost:
    
        if (r31 != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x025c, code lost:
    
        if (r31 != false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027f  */
    /* renamed from: Transition-DTcfvLk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1075TransitionDTcfvLk(final InputPhase inputState, final long j, final long j2, final Function3<? super InputPhase, ? super Composer, ? super Integer, Color> contentColor, final boolean z, final Function7<? super Float, ? super Color, ? super Color, ? super Dp, ? super Float, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        float f3;
        int i5;
        float f4;
        int i6;
        float f5;
        int i7;
        boolean changed;
        Object rememberedValue;
        boolean changed2;
        Object rememberedValue2;
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        Intrinsics.checkNotNullParameter(contentColor, "contentColor");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1836666808);
        ComposerKt.sourceInformation(startRestartGroup, "C(Transition)P(3,2:c#ui.graphics.Color,5:c#ui.graphics.Color,1,4)288@11890L59,290@11991L325,301@12359L384,312@12790L1101,340@13939L299,350@14284L186,356@14480L168:TextFieldImpl.kt#jmzs0o");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(inputState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= startRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= startRestartGroup.changed(contentColor) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= startRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((i & Opcodes.ASM7) == 0) {
            i2 |= startRestartGroup.changed(content) ? 131072 : 65536;
        }
        if (((374491 & i2) ^ 74898) == 0 && startRestartGroup.getSkipping()) {
            startRestartGroup.skipToGroupEnd();
        } else {
            Transition updateTransition = TransitionKt.updateTransition(inputState, "TextFieldInputState", startRestartGroup, (i2 & 14) | 48, 0);
            TextFieldTransitionScope$Transition$labelProgress$2 textFieldTransitionScope$Transition$labelProgress$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelProgress$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> animateFloat, Composer composer2, int i8) {
                    Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
                    composer2.startReplaceableGroup(337280605);
                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    composer2.endReplaceableGroup();
                    return tween$default;
                }
            };
            startRestartGroup.startReplaceableGroup(1399891485);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateFloat)P(2)925@36712L78:Transition.kt#pdpnli");
            TwoWayConverter<Float, AnimationVector1D> vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
            startRestartGroup.startReplaceableGroup(1847725064);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
            InputPhase inputPhase = (InputPhase) updateTransition.getCurrentState();
            startRestartGroup.startReplaceableGroup(337280661);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            int i8 = WhenMappings.$EnumSwitchMapping$0[inputPhase.ordinal()];
            float f6 = 0.0f;
            if (i8 != 1) {
                if (i8 == 2) {
                    f = 0.0f;
                    startRestartGroup.endReplaceableGroup();
                    Float valueOf = Float.valueOf(f);
                    InputPhase inputPhase2 = (InputPhase) updateTransition.getTargetState();
                    startRestartGroup.startReplaceableGroup(337280661);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    i3 = WhenMappings.$EnumSwitchMapping$0[inputPhase2.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            f2 = 0.0f;
                            startRestartGroup.endReplaceableGroup();
                            State createTransitionAnimation = TransitionKt.createTransitionAnimation(updateTransition, valueOf, Float.valueOf(f2), textFieldTransitionScope$Transition$labelProgress$2.invoke((TextFieldTransitionScope$Transition$labelProgress$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter, "LabelProgress", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.endReplaceableGroup();
                            TextFieldTransitionScope$Transition$indicatorWidth$2 textFieldTransitionScope$Transition$indicatorWidth$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Dp>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$indicatorWidth$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                    return invoke(segment, composer2, num.intValue());
                                }

                                public final FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> animateDp, Composer composer2, int i9) {
                                    Intrinsics.checkNotNullParameter(animateDp, "$this$animateDp");
                                    composer2.startReplaceableGroup(337280971);
                                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                    composer2.endReplaceableGroup();
                                    return tween$default;
                                }
                            };
                            startRestartGroup.startReplaceableGroup(-307431328);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateDp)P(2)956@38426L75:Transition.kt#pdpnli");
                            TwoWayConverter<Dp, AnimationVector1D> vectorConverter2 = VectorConvertersKt.getVectorConverter(Dp.INSTANCE);
                            startRestartGroup.startReplaceableGroup(1847725064);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                            InputPhase inputPhase3 = (InputPhase) updateTransition.getCurrentState();
                            startRestartGroup.startReplaceableGroup(337281027);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            i4 = WhenMappings.$EnumSwitchMapping$0[inputPhase3.ordinal()];
                            if (i4 == 1) {
                                f3 = TextFieldImplKt.IndicatorFocusedWidth;
                            } else if (i4 == 2) {
                                f3 = TextFieldImplKt.IndicatorUnfocusedWidth;
                            } else {
                                if (i4 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                f3 = TextFieldImplKt.IndicatorUnfocusedWidth;
                            }
                            startRestartGroup.endReplaceableGroup();
                            Dp m3410boximpl = Dp.m3410boximpl(f3);
                            InputPhase inputPhase4 = (InputPhase) updateTransition.getTargetState();
                            startRestartGroup.startReplaceableGroup(337281027);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            i5 = WhenMappings.$EnumSwitchMapping$0[inputPhase4.ordinal()];
                            if (i5 == 1) {
                                f4 = TextFieldImplKt.IndicatorFocusedWidth;
                            } else if (i5 == 2) {
                                f4 = TextFieldImplKt.IndicatorUnfocusedWidth;
                            } else {
                                if (i5 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                f4 = TextFieldImplKt.IndicatorUnfocusedWidth;
                            }
                            startRestartGroup.endReplaceableGroup();
                            State createTransitionAnimation2 = TransitionKt.createTransitionAnimation(updateTransition, m3410boximpl, Dp.m3410boximpl(f4), textFieldTransitionScope$Transition$indicatorWidth$2.invoke((TextFieldTransitionScope$Transition$indicatorWidth$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter2, "IndicatorWidth", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.endReplaceableGroup();
                            TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$placeholderOpacity$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                    return invoke(segment, composer2, num.intValue());
                                }

                                public final FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> animateFloat, Composer composer2, int i9) {
                                    TweenSpec tween;
                                    Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
                                    composer2.startReplaceableGroup(337281409);
                                    if (animateFloat.isTransitioningTo(InputPhase.Focused, InputPhase.UnfocusedEmpty)) {
                                        tween = AnimationSpecKt.tween$default(67, 0, EasingKt.getLinearEasing(), 2, null);
                                    } else if (animateFloat.isTransitioningTo(InputPhase.UnfocusedEmpty, InputPhase.Focused) || animateFloat.isTransitioningTo(InputPhase.UnfocusedNotEmpty, InputPhase.UnfocusedEmpty)) {
                                        tween = AnimationSpecKt.tween(83, 67, EasingKt.getLinearEasing());
                                    } else {
                                        tween = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
                                    }
                                    composer2.endReplaceableGroup();
                                    return tween;
                                }
                            };
                            startRestartGroup.startReplaceableGroup(1399891485);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateFloat)P(2)925@36712L78:Transition.kt#pdpnli");
                            TwoWayConverter<Float, AnimationVector1D> vectorConverter3 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
                            startRestartGroup.startReplaceableGroup(1847725064);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                            InputPhase inputPhase5 = (InputPhase) updateTransition.getCurrentState();
                            startRestartGroup.startReplaceableGroup(337282213);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            i6 = WhenMappings.$EnumSwitchMapping$0[inputPhase5.ordinal()];
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                f5 = 0.0f;
                                startRestartGroup.endReplaceableGroup();
                                Float valueOf2 = Float.valueOf(f5);
                                InputPhase inputPhase6 = (InputPhase) updateTransition.getTargetState();
                                startRestartGroup.startReplaceableGroup(337282213);
                                ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                i7 = WhenMappings.$EnumSwitchMapping$0[inputPhase6.ordinal()];
                                if (i7 != 1) {
                                    if (i7 != 2) {
                                        if (i7 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    State createTransitionAnimation3 = TransitionKt.createTransitionAnimation(updateTransition, valueOf2, Float.valueOf(f6), textFieldTransitionScope$Transition$placeholderOpacity$2.invoke((TextFieldTransitionScope$Transition$placeholderOpacity$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter3, "PlaceholderOpacity", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                                    startRestartGroup.endReplaceableGroup();
                                    startRestartGroup.endReplaceableGroup();
                                    TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                            return invoke(segment, composer2, num.intValue());
                                        }

                                        public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i9) {
                                            Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                            composer2.startReplaceableGroup(337282516);
                                            TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                            composer2.endReplaceableGroup();
                                            return tween$default;
                                        }
                                    };
                                    startRestartGroup.startReplaceableGroup(-1462136984);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                                    InputPhase inputPhase7 = (InputPhase) updateTransition.getTargetState();
                                    startRestartGroup.startReplaceableGroup(337282615);
                                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                    long j3 = WhenMappings.$EnumSwitchMapping$0[inputPhase7.ordinal()] == 1 ? j : j2;
                                    startRestartGroup.endReplaceableGroup();
                                    ColorSpace m1473getColorSpaceimpl = Color.m1473getColorSpaceimpl(j3);
                                    startRestartGroup.startReplaceableGroup(-3686930);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                    changed = startRestartGroup.changed(m1473getColorSpaceimpl);
                                    rememberedValue = startRestartGroup.rememberedValue();
                                    if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl);
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    TwoWayConverter twoWayConverter = (TwoWayConverter) rememberedValue;
                                    startRestartGroup.startReplaceableGroup(1847725064);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                                    InputPhase inputPhase8 = (InputPhase) updateTransition.getCurrentState();
                                    startRestartGroup.startReplaceableGroup(337282615);
                                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                    long j4 = WhenMappings.$EnumSwitchMapping$0[inputPhase8.ordinal()] == 1 ? j : j2;
                                    startRestartGroup.endReplaceableGroup();
                                    Color m1459boximpl = Color.m1459boximpl(j4);
                                    InputPhase inputPhase9 = (InputPhase) updateTransition.getTargetState();
                                    startRestartGroup.startReplaceableGroup(337282615);
                                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                    long j5 = WhenMappings.$EnumSwitchMapping$0[inputPhase9.ordinal()] == 1 ? j : j2;
                                    startRestartGroup.endReplaceableGroup();
                                    State createTransitionAnimation4 = TransitionKt.createTransitionAnimation(updateTransition, m1459boximpl, Color.m1459boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$2.invoke((TextFieldTransitionScope$Transition$labelTextStyleColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), twoWayConverter, "LabelTextStyleColor", startRestartGroup, 229376);
                                    startRestartGroup.endReplaceableGroup();
                                    startRestartGroup.endReplaceableGroup();
                                    TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                            return invoke(segment, composer2, num.intValue());
                                        }

                                        public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i9) {
                                            Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                            composer2.startReplaceableGroup(337282861);
                                            TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                            composer2.endReplaceableGroup();
                                            return tween$default;
                                        }
                                    };
                                    int i9 = (i2 & 7168) | 384;
                                    startRestartGroup.startReplaceableGroup(-1462136984);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                                    ColorSpace m1473getColorSpaceimpl2 = Color.m1473getColorSpaceimpl(contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf((i9 >> 6) & 112)).m1479unboximpl());
                                    startRestartGroup.startReplaceableGroup(-3686930);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                    changed2 = startRestartGroup.changed(m1473getColorSpaceimpl2);
                                    rememberedValue2 = startRestartGroup.rememberedValue();
                                    if (!changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl2);
                                        startRestartGroup.updateRememberedValue(rememberedValue2);
                                    }
                                    startRestartGroup.endReplaceableGroup();
                                    startRestartGroup.startReplaceableGroup(1847725064);
                                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                                    int i10 = ((((i9 << 3) & 57344) | 3136) >> 9) & 112;
                                    State createTransitionAnimation5 = TransitionKt.createTransitionAnimation(updateTransition, contentColor.invoke(updateTransition.getCurrentState(), startRestartGroup, Integer.valueOf(i10)), contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf(i10)), textFieldTransitionScope$Transition$labelContentColor$2.invoke((TextFieldTransitionScope$Transition$labelContentColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), (TwoWayConverter) rememberedValue2, "LabelContentColor", startRestartGroup, 229376);
                                    startRestartGroup.endReplaceableGroup();
                                    startRestartGroup.endReplaceableGroup();
                                    content.invoke(Float.valueOf(m1070Transition_DTcfvLk$lambda1(createTransitionAnimation)), Color.m1459boximpl(m1073Transition_DTcfvLk$lambda7(createTransitionAnimation4)), Color.m1459boximpl(m1074Transition_DTcfvLk$lambda8(createTransitionAnimation5)), Dp.m3410boximpl(m1071Transition_DTcfvLk$lambda3(createTransitionAnimation2)), Float.valueOf(m1072Transition_DTcfvLk$lambda5(createTransitionAnimation3)), startRestartGroup, Integer.valueOf(i2 & Opcodes.ASM7));
                                }
                                f6 = 1.0f;
                                startRestartGroup.endReplaceableGroup();
                                State createTransitionAnimation32 = TransitionKt.createTransitionAnimation(updateTransition, valueOf2, Float.valueOf(f6), textFieldTransitionScope$Transition$placeholderOpacity$2.invoke((TextFieldTransitionScope$Transition$placeholderOpacity$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter3, "PlaceholderOpacity", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                                startRestartGroup.endReplaceableGroup();
                                startRestartGroup.endReplaceableGroup();
                                TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$22 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                        return invoke(segment, composer2, num.intValue());
                                    }

                                    public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i92) {
                                        Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                        composer2.startReplaceableGroup(337282516);
                                        TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                        composer2.endReplaceableGroup();
                                        return tween$default;
                                    }
                                };
                                startRestartGroup.startReplaceableGroup(-1462136984);
                                ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                                InputPhase inputPhase72 = (InputPhase) updateTransition.getTargetState();
                                startRestartGroup.startReplaceableGroup(337282615);
                                ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                if (WhenMappings.$EnumSwitchMapping$0[inputPhase72.ordinal()] == 1) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                ColorSpace m1473getColorSpaceimpl3 = Color.m1473getColorSpaceimpl(j3);
                                startRestartGroup.startReplaceableGroup(-3686930);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                changed = startRestartGroup.changed(m1473getColorSpaceimpl3);
                                rememberedValue = startRestartGroup.rememberedValue();
                                if (!changed) {
                                }
                                rememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl3);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                                startRestartGroup.endReplaceableGroup();
                                TwoWayConverter twoWayConverter2 = (TwoWayConverter) rememberedValue;
                                startRestartGroup.startReplaceableGroup(1847725064);
                                ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                                InputPhase inputPhase82 = (InputPhase) updateTransition.getCurrentState();
                                startRestartGroup.startReplaceableGroup(337282615);
                                ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                if (WhenMappings.$EnumSwitchMapping$0[inputPhase82.ordinal()] == 1) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                Color m1459boximpl2 = Color.m1459boximpl(j4);
                                InputPhase inputPhase92 = (InputPhase) updateTransition.getTargetState();
                                startRestartGroup.startReplaceableGroup(337282615);
                                ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                                if (WhenMappings.$EnumSwitchMapping$0[inputPhase92.ordinal()] == 1) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                State createTransitionAnimation42 = TransitionKt.createTransitionAnimation(updateTransition, m1459boximpl2, Color.m1459boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$22.invoke((TextFieldTransitionScope$Transition$labelTextStyleColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), twoWayConverter2, "LabelTextStyleColor", startRestartGroup, 229376);
                                startRestartGroup.endReplaceableGroup();
                                startRestartGroup.endReplaceableGroup();
                                TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$22 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                        return invoke(segment, composer2, num.intValue());
                                    }

                                    public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i92) {
                                        Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                        composer2.startReplaceableGroup(337282861);
                                        TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                        composer2.endReplaceableGroup();
                                        return tween$default;
                                    }
                                };
                                int i92 = (i2 & 7168) | 384;
                                startRestartGroup.startReplaceableGroup(-1462136984);
                                ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                                ColorSpace m1473getColorSpaceimpl22 = Color.m1473getColorSpaceimpl(contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf((i92 >> 6) & 112)).m1479unboximpl());
                                startRestartGroup.startReplaceableGroup(-3686930);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                changed2 = startRestartGroup.changed(m1473getColorSpaceimpl22);
                                rememberedValue2 = startRestartGroup.rememberedValue();
                                if (!changed2) {
                                }
                                rememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl22);
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                                startRestartGroup.endReplaceableGroup();
                                startRestartGroup.startReplaceableGroup(1847725064);
                                ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                                int i102 = ((((i92 << 3) & 57344) | 3136) >> 9) & 112;
                                State createTransitionAnimation52 = TransitionKt.createTransitionAnimation(updateTransition, contentColor.invoke(updateTransition.getCurrentState(), startRestartGroup, Integer.valueOf(i102)), contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf(i102)), textFieldTransitionScope$Transition$labelContentColor$22.invoke((TextFieldTransitionScope$Transition$labelContentColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), (TwoWayConverter) rememberedValue2, "LabelContentColor", startRestartGroup, 229376);
                                startRestartGroup.endReplaceableGroup();
                                startRestartGroup.endReplaceableGroup();
                                content.invoke(Float.valueOf(m1070Transition_DTcfvLk$lambda1(createTransitionAnimation)), Color.m1459boximpl(m1073Transition_DTcfvLk$lambda7(createTransitionAnimation42)), Color.m1459boximpl(m1074Transition_DTcfvLk$lambda8(createTransitionAnimation52)), Dp.m3410boximpl(m1071Transition_DTcfvLk$lambda3(createTransitionAnimation2)), Float.valueOf(m1072Transition_DTcfvLk$lambda5(createTransitionAnimation32)), startRestartGroup, Integer.valueOf(i2 & Opcodes.ASM7));
                            }
                            f5 = 1.0f;
                            startRestartGroup.endReplaceableGroup();
                            Float valueOf22 = Float.valueOf(f5);
                            InputPhase inputPhase62 = (InputPhase) updateTransition.getTargetState();
                            startRestartGroup.startReplaceableGroup(337282213);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            i7 = WhenMappings.$EnumSwitchMapping$0[inputPhase62.ordinal()];
                            if (i7 != 1) {
                            }
                            f6 = 1.0f;
                            startRestartGroup.endReplaceableGroup();
                            State createTransitionAnimation322 = TransitionKt.createTransitionAnimation(updateTransition, valueOf22, Float.valueOf(f6), textFieldTransitionScope$Transition$placeholderOpacity$2.invoke((TextFieldTransitionScope$Transition$placeholderOpacity$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter3, "PlaceholderOpacity", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.endReplaceableGroup();
                            TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                    return invoke(segment, composer2, num.intValue());
                                }

                                public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i922) {
                                    Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                    composer2.startReplaceableGroup(337282516);
                                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                    composer2.endReplaceableGroup();
                                    return tween$default;
                                }
                            };
                            startRestartGroup.startReplaceableGroup(-1462136984);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                            InputPhase inputPhase722 = (InputPhase) updateTransition.getTargetState();
                            startRestartGroup.startReplaceableGroup(337282615);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            if (WhenMappings.$EnumSwitchMapping$0[inputPhase722.ordinal()] == 1) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            ColorSpace m1473getColorSpaceimpl32 = Color.m1473getColorSpaceimpl(j3);
                            startRestartGroup.startReplaceableGroup(-3686930);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            changed = startRestartGroup.changed(m1473getColorSpaceimpl32);
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!changed) {
                            }
                            rememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl32);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                            startRestartGroup.endReplaceableGroup();
                            TwoWayConverter twoWayConverter22 = (TwoWayConverter) rememberedValue;
                            startRestartGroup.startReplaceableGroup(1847725064);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                            InputPhase inputPhase822 = (InputPhase) updateTransition.getCurrentState();
                            startRestartGroup.startReplaceableGroup(337282615);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            if (WhenMappings.$EnumSwitchMapping$0[inputPhase822.ordinal()] == 1) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            Color m1459boximpl22 = Color.m1459boximpl(j4);
                            InputPhase inputPhase922 = (InputPhase) updateTransition.getTargetState();
                            startRestartGroup.startReplaceableGroup(337282615);
                            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                            if (WhenMappings.$EnumSwitchMapping$0[inputPhase922.ordinal()] == 1) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            State createTransitionAnimation422 = TransitionKt.createTransitionAnimation(updateTransition, m1459boximpl22, Color.m1459boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$222.invoke((TextFieldTransitionScope$Transition$labelTextStyleColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), twoWayConverter22, "LabelTextStyleColor", startRestartGroup, 229376);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.endReplaceableGroup();
                            TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                                    return invoke(segment, composer2, num.intValue());
                                }

                                public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i922) {
                                    Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                                    composer2.startReplaceableGroup(337282861);
                                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                                    composer2.endReplaceableGroup();
                                    return tween$default;
                                }
                            };
                            int i922 = (i2 & 7168) | 384;
                            startRestartGroup.startReplaceableGroup(-1462136984);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                            ColorSpace m1473getColorSpaceimpl222 = Color.m1473getColorSpaceimpl(contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf((i922 >> 6) & 112)).m1479unboximpl());
                            startRestartGroup.startReplaceableGroup(-3686930);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            changed2 = startRestartGroup.changed(m1473getColorSpaceimpl222);
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (!changed2) {
                            }
                            rememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl222);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.startReplaceableGroup(1847725064);
                            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                            int i1022 = ((((i922 << 3) & 57344) | 3136) >> 9) & 112;
                            State createTransitionAnimation522 = TransitionKt.createTransitionAnimation(updateTransition, contentColor.invoke(updateTransition.getCurrentState(), startRestartGroup, Integer.valueOf(i1022)), contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf(i1022)), textFieldTransitionScope$Transition$labelContentColor$222.invoke((TextFieldTransitionScope$Transition$labelContentColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), (TwoWayConverter) rememberedValue2, "LabelContentColor", startRestartGroup, 229376);
                            startRestartGroup.endReplaceableGroup();
                            startRestartGroup.endReplaceableGroup();
                            content.invoke(Float.valueOf(m1070Transition_DTcfvLk$lambda1(createTransitionAnimation)), Color.m1459boximpl(m1073Transition_DTcfvLk$lambda7(createTransitionAnimation422)), Color.m1459boximpl(m1074Transition_DTcfvLk$lambda8(createTransitionAnimation522)), Dp.m3410boximpl(m1071Transition_DTcfvLk$lambda3(createTransitionAnimation2)), Float.valueOf(m1072Transition_DTcfvLk$lambda5(createTransitionAnimation322)), startRestartGroup, Integer.valueOf(i2 & Opcodes.ASM7));
                        } else if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    f2 = 1.0f;
                    startRestartGroup.endReplaceableGroup();
                    State createTransitionAnimation6 = TransitionKt.createTransitionAnimation(updateTransition, valueOf, Float.valueOf(f2), textFieldTransitionScope$Transition$labelProgress$2.invoke((TextFieldTransitionScope$Transition$labelProgress$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter, "LabelProgress", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    TextFieldTransitionScope$Transition$indicatorWidth$2 textFieldTransitionScope$Transition$indicatorWidth$22 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Dp>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$indicatorWidth$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                            return invoke(segment, composer2, num.intValue());
                        }

                        public final FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> animateDp, Composer composer2, int i93) {
                            Intrinsics.checkNotNullParameter(animateDp, "$this$animateDp");
                            composer2.startReplaceableGroup(337280971);
                            TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                            composer2.endReplaceableGroup();
                            return tween$default;
                        }
                    };
                    startRestartGroup.startReplaceableGroup(-307431328);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateDp)P(2)956@38426L75:Transition.kt#pdpnli");
                    TwoWayConverter<Dp, AnimationVector1D> vectorConverter22 = VectorConvertersKt.getVectorConverter(Dp.INSTANCE);
                    startRestartGroup.startReplaceableGroup(1847725064);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                    InputPhase inputPhase32 = (InputPhase) updateTransition.getCurrentState();
                    startRestartGroup.startReplaceableGroup(337281027);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    i4 = WhenMappings.$EnumSwitchMapping$0[inputPhase32.ordinal()];
                    if (i4 == 1) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    Dp m3410boximpl2 = Dp.m3410boximpl(f3);
                    InputPhase inputPhase42 = (InputPhase) updateTransition.getTargetState();
                    startRestartGroup.startReplaceableGroup(337281027);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    i5 = WhenMappings.$EnumSwitchMapping$0[inputPhase42.ordinal()];
                    if (i5 == 1) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    State createTransitionAnimation22 = TransitionKt.createTransitionAnimation(updateTransition, m3410boximpl2, Dp.m3410boximpl(f4), textFieldTransitionScope$Transition$indicatorWidth$22.invoke((TextFieldTransitionScope$Transition$indicatorWidth$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter22, "IndicatorWidth", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$22 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$placeholderOpacity$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                            return invoke(segment, composer2, num.intValue());
                        }

                        public final FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> animateFloat, Composer composer2, int i93) {
                            TweenSpec tween;
                            Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
                            composer2.startReplaceableGroup(337281409);
                            if (animateFloat.isTransitioningTo(InputPhase.Focused, InputPhase.UnfocusedEmpty)) {
                                tween = AnimationSpecKt.tween$default(67, 0, EasingKt.getLinearEasing(), 2, null);
                            } else if (animateFloat.isTransitioningTo(InputPhase.UnfocusedEmpty, InputPhase.Focused) || animateFloat.isTransitioningTo(InputPhase.UnfocusedNotEmpty, InputPhase.UnfocusedEmpty)) {
                                tween = AnimationSpecKt.tween(83, 67, EasingKt.getLinearEasing());
                            } else {
                                tween = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
                            }
                            composer2.endReplaceableGroup();
                            return tween;
                        }
                    };
                    startRestartGroup.startReplaceableGroup(1399891485);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateFloat)P(2)925@36712L78:Transition.kt#pdpnli");
                    TwoWayConverter<Float, AnimationVector1D> vectorConverter32 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
                    startRestartGroup.startReplaceableGroup(1847725064);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                    InputPhase inputPhase52 = (InputPhase) updateTransition.getCurrentState();
                    startRestartGroup.startReplaceableGroup(337282213);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    i6 = WhenMappings.$EnumSwitchMapping$0[inputPhase52.ordinal()];
                    if (i6 != 1) {
                    }
                    f5 = 1.0f;
                    startRestartGroup.endReplaceableGroup();
                    Float valueOf222 = Float.valueOf(f5);
                    InputPhase inputPhase622 = (InputPhase) updateTransition.getTargetState();
                    startRestartGroup.startReplaceableGroup(337282213);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    i7 = WhenMappings.$EnumSwitchMapping$0[inputPhase622.ordinal()];
                    if (i7 != 1) {
                    }
                    f6 = 1.0f;
                    startRestartGroup.endReplaceableGroup();
                    State createTransitionAnimation3222 = TransitionKt.createTransitionAnimation(updateTransition, valueOf222, Float.valueOf(f6), textFieldTransitionScope$Transition$placeholderOpacity$22.invoke((TextFieldTransitionScope$Transition$placeholderOpacity$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter32, "PlaceholderOpacity", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$2222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                            return invoke(segment, composer2, num.intValue());
                        }

                        public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i9222) {
                            Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                            composer2.startReplaceableGroup(337282516);
                            TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                            composer2.endReplaceableGroup();
                            return tween$default;
                        }
                    };
                    startRestartGroup.startReplaceableGroup(-1462136984);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                    InputPhase inputPhase7222 = (InputPhase) updateTransition.getTargetState();
                    startRestartGroup.startReplaceableGroup(337282615);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    if (WhenMappings.$EnumSwitchMapping$0[inputPhase7222.ordinal()] == 1) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    ColorSpace m1473getColorSpaceimpl322 = Color.m1473getColorSpaceimpl(j3);
                    startRestartGroup.startReplaceableGroup(-3686930);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(m1473getColorSpaceimpl322);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl322);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                    startRestartGroup.endReplaceableGroup();
                    TwoWayConverter twoWayConverter222 = (TwoWayConverter) rememberedValue;
                    startRestartGroup.startReplaceableGroup(1847725064);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                    InputPhase inputPhase8222 = (InputPhase) updateTransition.getCurrentState();
                    startRestartGroup.startReplaceableGroup(337282615);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    if (WhenMappings.$EnumSwitchMapping$0[inputPhase8222.ordinal()] == 1) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    Color m1459boximpl222 = Color.m1459boximpl(j4);
                    InputPhase inputPhase9222 = (InputPhase) updateTransition.getTargetState();
                    startRestartGroup.startReplaceableGroup(337282615);
                    ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
                    if (WhenMappings.$EnumSwitchMapping$0[inputPhase9222.ordinal()] == 1) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    State createTransitionAnimation4222 = TransitionKt.createTransitionAnimation(updateTransition, m1459boximpl222, Color.m1459boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$2222.invoke((TextFieldTransitionScope$Transition$labelTextStyleColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), twoWayConverter222, "LabelTextStyleColor", startRestartGroup, 229376);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$2222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                            return invoke(segment, composer2, num.intValue());
                        }

                        public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i9222) {
                            Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                            composer2.startReplaceableGroup(337282861);
                            TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                            composer2.endReplaceableGroup();
                            return tween$default;
                        }
                    };
                    int i9222 = (i2 & 7168) | 384;
                    startRestartGroup.startReplaceableGroup(-1462136984);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
                    ColorSpace m1473getColorSpaceimpl2222 = Color.m1473getColorSpaceimpl(contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf((i9222 >> 6) & 112)).m1479unboximpl());
                    startRestartGroup.startReplaceableGroup(-3686930);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    changed2 = startRestartGroup.changed(m1473getColorSpaceimpl2222);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changed2) {
                    }
                    rememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl2222);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.startReplaceableGroup(1847725064);
                    ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
                    int i10222 = ((((i9222 << 3) & 57344) | 3136) >> 9) & 112;
                    State createTransitionAnimation5222 = TransitionKt.createTransitionAnimation(updateTransition, contentColor.invoke(updateTransition.getCurrentState(), startRestartGroup, Integer.valueOf(i10222)), contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf(i10222)), textFieldTransitionScope$Transition$labelContentColor$2222.invoke((TextFieldTransitionScope$Transition$labelContentColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), (TwoWayConverter) rememberedValue2, "LabelContentColor", startRestartGroup, 229376);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    content.invoke(Float.valueOf(m1070Transition_DTcfvLk$lambda1(createTransitionAnimation6)), Color.m1459boximpl(m1073Transition_DTcfvLk$lambda7(createTransitionAnimation4222)), Color.m1459boximpl(m1074Transition_DTcfvLk$lambda8(createTransitionAnimation5222)), Dp.m3410boximpl(m1071Transition_DTcfvLk$lambda3(createTransitionAnimation22)), Float.valueOf(m1072Transition_DTcfvLk$lambda5(createTransitionAnimation3222)), startRestartGroup, Integer.valueOf(i2 & Opcodes.ASM7));
                } else if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            f = 1.0f;
            startRestartGroup.endReplaceableGroup();
            Float valueOf3 = Float.valueOf(f);
            InputPhase inputPhase22 = (InputPhase) updateTransition.getTargetState();
            startRestartGroup.startReplaceableGroup(337280661);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            i3 = WhenMappings.$EnumSwitchMapping$0[inputPhase22.ordinal()];
            if (i3 != 1) {
            }
            f2 = 1.0f;
            startRestartGroup.endReplaceableGroup();
            State createTransitionAnimation62 = TransitionKt.createTransitionAnimation(updateTransition, valueOf3, Float.valueOf(f2), textFieldTransitionScope$Transition$labelProgress$2.invoke((TextFieldTransitionScope$Transition$labelProgress$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter, "LabelProgress", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            TextFieldTransitionScope$Transition$indicatorWidth$2 textFieldTransitionScope$Transition$indicatorWidth$222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Dp>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$indicatorWidth$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final FiniteAnimationSpec<Dp> invoke(Transition.Segment<InputPhase> animateDp, Composer composer2, int i93) {
                    Intrinsics.checkNotNullParameter(animateDp, "$this$animateDp");
                    composer2.startReplaceableGroup(337280971);
                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    composer2.endReplaceableGroup();
                    return tween$default;
                }
            };
            startRestartGroup.startReplaceableGroup(-307431328);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateDp)P(2)956@38426L75:Transition.kt#pdpnli");
            TwoWayConverter<Dp, AnimationVector1D> vectorConverter222 = VectorConvertersKt.getVectorConverter(Dp.INSTANCE);
            startRestartGroup.startReplaceableGroup(1847725064);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
            InputPhase inputPhase322 = (InputPhase) updateTransition.getCurrentState();
            startRestartGroup.startReplaceableGroup(337281027);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            i4 = WhenMappings.$EnumSwitchMapping$0[inputPhase322.ordinal()];
            if (i4 == 1) {
            }
            startRestartGroup.endReplaceableGroup();
            Dp m3410boximpl22 = Dp.m3410boximpl(f3);
            InputPhase inputPhase422 = (InputPhase) updateTransition.getTargetState();
            startRestartGroup.startReplaceableGroup(337281027);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            i5 = WhenMappings.$EnumSwitchMapping$0[inputPhase422.ordinal()];
            if (i5 == 1) {
            }
            startRestartGroup.endReplaceableGroup();
            State createTransitionAnimation222 = TransitionKt.createTransitionAnimation(updateTransition, m3410boximpl22, Dp.m3410boximpl(f4), textFieldTransitionScope$Transition$indicatorWidth$222.invoke((TextFieldTransitionScope$Transition$indicatorWidth$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter222, "IndicatorWidth", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$placeholderOpacity$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> animateFloat, Composer composer2, int i93) {
                    TweenSpec tween;
                    Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
                    composer2.startReplaceableGroup(337281409);
                    if (animateFloat.isTransitioningTo(InputPhase.Focused, InputPhase.UnfocusedEmpty)) {
                        tween = AnimationSpecKt.tween$default(67, 0, EasingKt.getLinearEasing(), 2, null);
                    } else if (animateFloat.isTransitioningTo(InputPhase.UnfocusedEmpty, InputPhase.Focused) || animateFloat.isTransitioningTo(InputPhase.UnfocusedNotEmpty, InputPhase.UnfocusedEmpty)) {
                        tween = AnimationSpecKt.tween(83, 67, EasingKt.getLinearEasing());
                    } else {
                        tween = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
                    }
                    composer2.endReplaceableGroup();
                    return tween;
                }
            };
            startRestartGroup.startReplaceableGroup(1399891485);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateFloat)P(2)925@36712L78:Transition.kt#pdpnli");
            TwoWayConverter<Float, AnimationVector1D> vectorConverter322 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
            startRestartGroup.startReplaceableGroup(1847725064);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
            InputPhase inputPhase522 = (InputPhase) updateTransition.getCurrentState();
            startRestartGroup.startReplaceableGroup(337282213);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            i6 = WhenMappings.$EnumSwitchMapping$0[inputPhase522.ordinal()];
            if (i6 != 1) {
            }
            f5 = 1.0f;
            startRestartGroup.endReplaceableGroup();
            Float valueOf2222 = Float.valueOf(f5);
            InputPhase inputPhase6222 = (InputPhase) updateTransition.getTargetState();
            startRestartGroup.startReplaceableGroup(337282213);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            i7 = WhenMappings.$EnumSwitchMapping$0[inputPhase6222.ordinal()];
            if (i7 != 1) {
            }
            f6 = 1.0f;
            startRestartGroup.endReplaceableGroup();
            State createTransitionAnimation32222 = TransitionKt.createTransitionAnimation(updateTransition, valueOf2222, Float.valueOf(f6), textFieldTransitionScope$Transition$placeholderOpacity$222.invoke((TextFieldTransitionScope$Transition$placeholderOpacity$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), vectorConverter322, "PlaceholderOpacity", startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$22222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i92222) {
                    Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                    composer2.startReplaceableGroup(337282516);
                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    composer2.endReplaceableGroup();
                    return tween$default;
                }
            };
            startRestartGroup.startReplaceableGroup(-1462136984);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
            InputPhase inputPhase72222 = (InputPhase) updateTransition.getTargetState();
            startRestartGroup.startReplaceableGroup(337282615);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            if (WhenMappings.$EnumSwitchMapping$0[inputPhase72222.ordinal()] == 1) {
            }
            startRestartGroup.endReplaceableGroup();
            ColorSpace m1473getColorSpaceimpl3222 = Color.m1473getColorSpaceimpl(j3);
            startRestartGroup.startReplaceableGroup(-3686930);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(m1473getColorSpaceimpl3222);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl3222);
            startRestartGroup.updateRememberedValue(rememberedValue);
            startRestartGroup.endReplaceableGroup();
            TwoWayConverter twoWayConverter2222 = (TwoWayConverter) rememberedValue;
            startRestartGroup.startReplaceableGroup(1847725064);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
            InputPhase inputPhase82222 = (InputPhase) updateTransition.getCurrentState();
            startRestartGroup.startReplaceableGroup(337282615);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            if (WhenMappings.$EnumSwitchMapping$0[inputPhase82222.ordinal()] == 1) {
            }
            startRestartGroup.endReplaceableGroup();
            Color m1459boximpl2222 = Color.m1459boximpl(j4);
            InputPhase inputPhase92222 = (InputPhase) updateTransition.getTargetState();
            startRestartGroup.startReplaceableGroup(337282615);
            ComposerKt.sourceInformation(startRestartGroup, "C:TextFieldImpl.kt#jmzs0o");
            if (WhenMappings.$EnumSwitchMapping$0[inputPhase92222.ordinal()] == 1) {
            }
            startRestartGroup.endReplaceableGroup();
            State createTransitionAnimation42222 = TransitionKt.createTransitionAnimation(updateTransition, m1459boximpl2222, Color.m1459boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$22222.invoke((TextFieldTransitionScope$Transition$labelTextStyleColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), twoWayConverter2222, "LabelTextStyleColor", startRestartGroup, 229376);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$22222 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$labelContentColor$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> segment, Composer composer2, Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final FiniteAnimationSpec<Color> invoke(Transition.Segment<InputPhase> animateColor, Composer composer2, int i92222) {
                    Intrinsics.checkNotNullParameter(animateColor, "$this$animateColor");
                    composer2.startReplaceableGroup(337282861);
                    TweenSpec tween$default = AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    composer2.endReplaceableGroup();
                    return tween$default;
                }
            };
            int i92222 = (i2 & 7168) | 384;
            startRestartGroup.startReplaceableGroup(-1462136984);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateColor)P(2)68@3224L31,69@3291L70,73@3374L70:Transition.kt#xbi5r1");
            ColorSpace m1473getColorSpaceimpl22222 = Color.m1473getColorSpaceimpl(contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf((i92222 >> 6) & 112)).m1479unboximpl());
            startRestartGroup.startReplaceableGroup(-3686930);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            changed2 = startRestartGroup.changed(m1473getColorSpaceimpl22222);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed2) {
            }
            rememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.INSTANCE).invoke(m1473getColorSpaceimpl22222);
            startRestartGroup.updateRememberedValue(rememberedValue2);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.startReplaceableGroup(1847725064);
            ComposerKt.sourceInformation(startRestartGroup, "C(animateValue)P(3,2)843@33302L32,844@33357L31,845@33413L23,847@33449L89:Transition.kt#pdpnli");
            int i102222 = ((((i92222 << 3) & 57344) | 3136) >> 9) & 112;
            State createTransitionAnimation52222 = TransitionKt.createTransitionAnimation(updateTransition, contentColor.invoke(updateTransition.getCurrentState(), startRestartGroup, Integer.valueOf(i102222)), contentColor.invoke(updateTransition.getTargetState(), startRestartGroup, Integer.valueOf(i102222)), textFieldTransitionScope$Transition$labelContentColor$22222.invoke((TextFieldTransitionScope$Transition$labelContentColor$2) updateTransition.getSegment(), (Transition.Segment) startRestartGroup, (Composer) 0), (TwoWayConverter) rememberedValue2, "LabelContentColor", startRestartGroup, 229376);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            content.invoke(Float.valueOf(m1070Transition_DTcfvLk$lambda1(createTransitionAnimation62)), Color.m1459boximpl(m1073Transition_DTcfvLk$lambda7(createTransitionAnimation42222)), Color.m1459boximpl(m1074Transition_DTcfvLk$lambda8(createTransitionAnimation52222)), Dp.m3410boximpl(m1071Transition_DTcfvLk$lambda3(createTransitionAnimation222)), Float.valueOf(m1072Transition_DTcfvLk$lambda5(createTransitionAnimation32222)), startRestartGroup, Integer.valueOf(i2 & Opcodes.ASM7));
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldTransitionScope$Transition$1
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

            public final void invoke(Composer composer2, int i11) {
                TextFieldTransitionScope.this.m1075TransitionDTcfvLk(inputState, j, j2, contentColor, z, content, composer2, i | 1);
            }
        });
    }

    /* renamed from: Transition_DTcfvLk$lambda-1, reason: not valid java name */
    private static final float m1070Transition_DTcfvLk$lambda1(State<Float> state) {
        return state.getValue().floatValue();
    }

    /* renamed from: Transition_DTcfvLk$lambda-3, reason: not valid java name */
    private static final float m1071Transition_DTcfvLk$lambda3(State<Dp> state) {
        return state.getValue().m3426unboximpl();
    }

    /* renamed from: Transition_DTcfvLk$lambda-5, reason: not valid java name */
    private static final float m1072Transition_DTcfvLk$lambda5(State<Float> state) {
        return state.getValue().floatValue();
    }

    /* renamed from: Transition_DTcfvLk$lambda-7, reason: not valid java name */
    private static final long m1073Transition_DTcfvLk$lambda7(State<Color> state) {
        return state.getValue().m1479unboximpl();
    }

    /* renamed from: Transition_DTcfvLk$lambda-8, reason: not valid java name */
    private static final long m1074Transition_DTcfvLk$lambda8(State<Color> state) {
        return state.getValue().m1479unboximpl();
    }
}
