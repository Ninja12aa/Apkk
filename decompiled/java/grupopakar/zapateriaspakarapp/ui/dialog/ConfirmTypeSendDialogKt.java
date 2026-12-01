package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ConfirmTypeSendDialog.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002"}, d2 = {"ConfirmTypeSendDialog", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "onDismiss", "Lkotlin/Function0;", "onAccept", "Lkotlin/Function1;", "", "showOptionSendHome", "", "checkedSession", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/Composer;II)V", "composeApp_release", "sendType"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConfirmTypeSendDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$16(NavigationViewModel navigationViewModel, Function0 function0, Function1 function1, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        ConfirmTypeSendDialog(navigationViewModel, function0, function1, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ConfirmTypeSendDialog(final NavigationViewModel navigationViewModel, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onAccept, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        final boolean z5;
        final boolean z6;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Composer startRestartGroup = composer.startRestartGroup(-1689007598);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onAccept) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z3 = z;
            i3 |= startRestartGroup.changed(z3) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z4 = z2;
                i3 |= startRestartGroup.changed(z4) ? 16384 : 8192;
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    z5 = z3;
                    z6 = z4;
                } else {
                    final boolean z7 = i5 != 0 ? true : z3;
                    final boolean z8 = i4 != 0 ? false : z4;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1689007598, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialog (ConfirmTypeSendDialog.kt:26)");
                    }
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    Unit unit = Unit.INSTANCE;
                    ConfirmTypeSendDialogKt$ConfirmTypeSendDialog$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new ConfirmTypeSendDialogKt$ConfirmTypeSendDialog$1$1(mutableState, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                    boolean changedInstance = startRestartGroup.changedInstance(navigationViewModel) | ((i3 & 896) == 256);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ConfirmTypeSendDialog$lambda$6$lambda$5;
                                ConfirmTypeSendDialog$lambda$6$lambda$5 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$6$lambda$5(NavigationViewModel.this, mutableState, onAccept);
                                return ConfirmTypeSendDialog$lambda$6$lambda$5;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    Function0 function0 = (Function0) rememberedValue3;
                    boolean changedInstance2 = ((i3 & 112) == 32) | startRestartGroup.changedInstance(navigationViewModel);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ConfirmTypeSendDialog$lambda$8$lambda$7;
                                ConfirmTypeSendDialog$lambda$8$lambda$7 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$8$lambda$7(Function0.this, navigationViewModel);
                                return ConfirmTypeSendDialog$lambda$8$lambda$7;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    boolean z9 = z8;
                    NavigationViewModel.showDialog$default(navigationViewModel, Strings.lb_confirma_tipo_envio, false, false, false, function0, (Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1842796038, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ConfirmTypeSendDialog$lambda$15;
                            ConfirmTypeSendDialog$lambda$15 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$15(z7, z8, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            return ConfirmTypeSendDialog$lambda$15;
                        }
                    }, startRestartGroup, 54), 14, null);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z7;
                    z6 = z9;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ConfirmTypeSendDialog$lambda$16;
                            ConfirmTypeSendDialog$lambda$16 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$16(NavigationViewModel.this, onDismiss, onAccept, z5, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ConfirmTypeSendDialog$lambda$16;
                        }
                    });
                    return;
                }
                return;
            }
            z4 = z2;
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z3 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z4 = z2;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final String ConfirmTypeSendDialog$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$6$lambda$5(NavigationViewModel navigationViewModel, MutableState mutableState, Function1 function1) {
        navigationViewModel.hideDialog();
        String ConfirmTypeSendDialog$lambda$1 = ConfirmTypeSendDialog$lambda$1(mutableState);
        if (ConfirmTypeSendDialog$lambda$1 != null) {
            function1.invoke(ConfirmTypeSendDialog$lambda$1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$8$lambda$7(Function0 function0, NavigationViewModel navigationViewModel) {
        function0.invoke();
        navigationViewModel.hideDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$15(boolean z, boolean z2, final MutableState mutableState, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        Composer composer2;
        int i2;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1842796038, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialog.<anonymous> (ConfirmTypeSendDialog.kt:45)");
            }
            if (!z) {
                str = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                str3 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                str4 = "C101@5232L9:Row.kt#2w3rfo";
                composer2 = composer;
                i2 = -466306360;
                composer2.startReplaceGroup(-466306360);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-464745820);
                Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(2));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m925spacedBy0680j_4, centerVertically, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
                Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                boolean areEqual = Intrinsics.areEqual(ConfirmTypeSendDialog$lambda$1(mutableState), Strings.lb_domicilio);
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ConfirmTypeSendDialog$lambda$15$lambda$11$lambda$10$lambda$9;
                            ConfirmTypeSendDialog$lambda$15$lambda$11$lambda$10$lambda$9 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$15$lambda$11$lambda$10$lambda$9(MutableState.this);
                            return ConfirmTypeSendDialog$lambda$15$lambda$11$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                str = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                RadioButtonKt.RadioButton(areEqual, (Function0) rememberedValue, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
                str3 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                str4 = "C101@5232L9:Row.kt#2w3rfo";
                TextKt.m2803Text4IGK_g(Strings.lb_envio_domicilio, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                composer2 = composer;
                i2 = -466306360;
            }
            if (z2) {
                composer2.startReplaceGroup(-464301683);
                Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(2));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m925spacedBy0680j_42, centerVertically2, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str2);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str3);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m3792constructorimpl2 = Updater.m3792constructorimpl(composer);
                Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -407735110, str4);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                boolean areEqual2 = Intrinsics.areEqual(ConfirmTypeSendDialog$lambda$1(mutableState), Strings.lb_tienda);
                Object rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ConfirmTypeSendDialog$lambda$15$lambda$14$lambda$13$lambda$12;
                            ConfirmTypeSendDialog$lambda$15$lambda$14$lambda$13$lambda$12 = ConfirmTypeSendDialogKt.ConfirmTypeSendDialog$lambda$15$lambda$14$lambda$13$lambda$12(MutableState.this);
                            return ConfirmTypeSendDialog$lambda$15$lambda$14$lambda$13$lambda$12;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                RadioButtonKt.RadioButton(areEqual2, (Function0) rememberedValue2, null, false, UtilComposeKt.radioButtonColors(composer2, 0), null, composer, 48, 44);
                TextKt.m2803Text4IGK_g(Strings.lb_envio_tienda, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(i2);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$15$lambda$11$lambda$10$lambda$9(MutableState mutableState) {
        mutableState.setValue(Strings.lb_domicilio);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmTypeSendDialog$lambda$15$lambda$14$lambda$13$lambda$12(MutableState mutableState) {
        mutableState.setValue(Strings.lb_tienda);
        return Unit.INSTANCE;
    }
}
