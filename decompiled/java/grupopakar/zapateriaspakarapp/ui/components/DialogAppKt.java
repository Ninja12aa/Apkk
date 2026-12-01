package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.ClipKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: DialogApp.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001at\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002"}, d2 = {"DialogApp", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "showDialog", "", "showProgressBar", "onDismiss", "Lkotlin/Function0;", "onAccept", "dismissOnBackPress", "dismissOnClickOutside", LinkHeader.Parameters.Title, "", "content", "Landroidx/compose/runtime/Composable;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "dialogMessage", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/SnackbarMessage;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DialogAppKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogApp$lambda$13(NavigationViewModel navigationViewModel, boolean z, boolean z2, Function0 function0, Function0 function02, boolean z3, boolean z4, String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        DialogApp(navigationViewModel, z, z2, function0, function02, z3, z4, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DialogApp(final NavigationViewModel navigationViewModel, final boolean z, boolean z2, final Function0<Unit> onDismiss, final Function0<Unit> onAccept, boolean z3, boolean z4, String str, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final String str2;
        ScopeUpdateScope endRestartGroup;
        String str3;
        boolean z8;
        boolean z9;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1575836571);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onDismiss) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onAccept) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changed(z3) ? 131072 : 65536;
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i3 |= startRestartGroup.changed(z4) ? 1048576 : 524288;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i3 |= startRestartGroup.changed(str) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i3 |= startRestartGroup.changedInstance(content) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    z5 = z2;
                    z6 = z3;
                    z7 = z4;
                    str2 = str;
                } else {
                    boolean z10 = i7 != 0 ? false : z2;
                    boolean z11 = i4 != 0 ? true : z3;
                    boolean z12 = i5 != 0 ? true : z4;
                    String str4 = i6 != 0 ? Strings.titulo_confirmacion : str;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1575836571, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.DialogApp (DialogApp.kt:37)");
                    }
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    SharedFlow<SnackbarMessage> snackbarMessageDialog = navigationViewModel.getSnackbarMessageDialog();
                    boolean changedInstance = startRestartGroup.changedInstance(navigationViewModel);
                    DialogAppKt$DialogApp$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new DialogAppKt$DialogApp$1$1(navigationViewModel, mutableState, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    EffectsKt.LaunchedEffect(snackbarMessageDialog, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                    if (z) {
                        startRestartGroup.startReplaceGroup(-1753923165);
                        DialogProperties dialogProperties = new DialogProperties(z11, z12, false);
                        final String str5 = str4;
                        str3 = str4;
                        z8 = z11;
                        final boolean z13 = z10;
                        z9 = z12;
                        AndroidDialog_androidKt.Dialog(onDismiss, dialogProperties, ComposableLambdaKt.rememberComposableLambda(2020791319, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit DialogApp$lambda$12;
                                DialogApp$lambda$12 = DialogAppKt.DialogApp$lambda$12(str5, content, mutableState, z13, onDismiss, onAccept, (Composer) obj, ((Integer) obj2).intValue());
                                return DialogApp$lambda$12;
                            }
                        }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 14) | 384, 0);
                    } else {
                        str3 = str4;
                        z8 = z11;
                        z9 = z12;
                        startRestartGroup.startReplaceGroup(-1755798851);
                    }
                    startRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str2 = str3;
                    z6 = z8;
                    z5 = z10;
                    z7 = z9;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DialogApp$lambda$13;
                            DialogApp$lambda$13 = DialogAppKt.DialogApp$lambda$13(NavigationViewModel.this, z, z5, onDismiss, onAccept, z6, z7, str2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DialogApp$lambda$13;
                        }
                    });
                    return;
                }
                return;
            }
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final SnackbarMessage DialogApp$lambda$1(MutableState<SnackbarMessage> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogApp$lambda$12(final String str, final Function2 function2, final MutableState mutableState, final boolean z, final Function0 function0, final Function0 function02, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020791319, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.DialogApp.<anonymous> (DialogApp.kt:57)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(WindowInsetsPadding_androidKt.imePadding(PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(16))), Alignment.INSTANCE.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(1771486317, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DialogApp$lambda$12$lambda$11;
                    DialogApp$lambda$12$lambda$11 = DialogAppKt.DialogApp$lambda$12$lambda$11(str, function2, mutableState, z, function0, function02, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DialogApp$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogApp$lambda$12$lambda$11(String str, Function2 function2, MutableState mutableState, final boolean z, final Function0 function0, final Function0 function02, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        String str2;
        String str3;
        Composer composer2;
        long m8378getGray10d7_KjU;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1771486317, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.DialogApp.<anonymous>.<anonymous> (DialogApp.kt:64)");
            }
            float m7297constructorimpl = Dp.m7297constructorimpl(BoxWithConstraints.mo950getMaxHeightD9Ej5fM() * 0.9f);
            ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer, 0, 1);
            float f = 8;
            float f2 = 16;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1079heightInVpY3zN4$default(SizeKt.m1098widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(560), 1, null), 0.0f, m7297constructorimpl, 1, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f))), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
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
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(str, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(12), 7, null), 0L, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 131028);
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), rememberScrollState, false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (DialogApp$lambda$1(mutableState) != null) {
                composer.startReplaceGroup(1017769635);
                SnackbarMessage DialogApp$lambda$1 = DialogApp$lambda$1(mutableState);
                Intrinsics.checkNotNull(DialogApp$lambda$1);
                String text = DialogApp$lambda$1.getText();
                SnackbarMessage DialogApp$lambda$12 = DialogApp$lambda$1(mutableState);
                Intrinsics.checkNotNull(DialogApp$lambda$12);
                str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                TextKt.m2803Text4IGK_g(text, PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null), DialogApp$lambda$12.getType().getBackground(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 130552);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                composer2 = composer;
                composer2.startReplaceGroup(1014422751);
                composer.endReplaceGroup();
            }
            Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f2), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(end, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (z) {
                composer2.startReplaceGroup(-604023663);
                ComponentsKt.ProgressBar(SizeKt.wrapContentHeight$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, false, 3, null), null, 30, composer, 384, 2);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-603728419);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                composer.endReplaceGroup();
            }
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            long m8384getRed0d7_KjU = ColorsApp.INSTANCE.m8384getRed0d7_KjU();
            boolean changed = composer2.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                        DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5 = DialogAppKt.DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(Function0.this);
                        return DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                    }
                };
                composer2.updateRememberedValue(rememberedValue);
            }
            Composer composer3 = composer2;
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_cancelar, null, null, false, false, null, m8385getWhite0d7_KjU, m8384getRed0d7_KjU, 24, 8, (Function0) rememberedValue, composer, 920125446, 0, 62);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), composer3, 6);
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            if (!z) {
                m8378getGray10d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            } else {
                m8378getGray10d7_KjU = ColorsApp.INSTANCE.m8378getGray10d7_KjU();
            }
            long j = m8378getGray10d7_KjU;
            boolean changed2 = composer3.changed(z) | composer3.changed(function02);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                        DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = DialogAppKt.DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(z, function02);
                        return DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer3.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_aceptar, null, null, false, false, null, m8385getWhite0d7_KjU2, j, 24, 8, (Function0) rememberedValue2, composer, 907542534, 0, 62);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogApp$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(boolean z, Function0 function0) {
        if (!z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
