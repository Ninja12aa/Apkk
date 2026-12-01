package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CallKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseGeneralDTO;
import com.grupopakar.zapateriaspakarapp.enums.StatusMiro;
import com.grupopakar.zapateriaspakarapp.enums.StatusPurchase;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.TimeLineStatusMiroKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.PurchaseState;
import com.grupopakar.zapateriaspakarapp.viewmodel.PurchaseViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PurchaseDetailScreen.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aj\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"PurchaseDetailScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "purchaseViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/PurchaseViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "idOrder", "", "inProcessPurchase", "navigateWebView", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/PurchaseViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/PurchaseState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchaseDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$30(NavigationViewModel navigationViewModel, PurchaseViewModel purchaseViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, String str, boolean z2, Function1 function1, int i, int i2, Composer composer, int i3) {
        PurchaseDetailScreen(navigationViewModel, purchaseViewModel, z, modifier, dataStoreManager, str, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PurchaseViewModel PurchaseDetailScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new PurchaseViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ea, code lost:
    
        if ((r36 & 2) != 0) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PurchaseDetailScreen(final NavigationViewModel navigationViewModel, PurchaseViewModel purchaseViewModel, final boolean z, final Modifier modifier, final DataStoreManager dataStoreManager, final String idOrder, final boolean z2, final Function1<? super String, Unit> navigateWebView, Composer composer, final int i, final int i2) {
        int i3;
        final PurchaseViewModel purchaseViewModel2;
        Composer composer2;
        CreationExtras.Empty empty;
        Unit unit;
        int i4;
        int i5;
        int i6;
        boolean z3;
        int i7;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Composer startRestartGroup = composer.startRestartGroup(915917530);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                purchaseViewModel2 = purchaseViewModel;
                if (startRestartGroup.changedInstance(purchaseViewModel2)) {
                    i7 = 32;
                    i3 |= i7;
                }
            } else {
                purchaseViewModel2 = purchaseViewModel;
            }
            i7 = 16;
            i3 |= i7;
        } else {
            purchaseViewModel2 = purchaseViewModel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(dataStoreManager) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(idOrder) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateWebView) ? 8388608 : 4194304;
        }
        if (startRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                PurchaseViewModel PurchaseDetailScreen$lambda$1$lambda$0;
                                PurchaseDetailScreen$lambda$1$lambda$0 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return PurchaseDetailScreen$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PurchaseViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(PurchaseViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    purchaseViewModel2 = (PurchaseViewModel) viewModel;
                    i3 &= -113;
                }
                int i8 = i3;
                final PurchaseViewModel purchaseViewModel3 = purchaseViewModel2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(915917530, i8, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen (PurchaseDetailScreen.kt:54)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(purchaseViewModel3.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localClipboardManager);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final ClipboardManager clipboardManager = (ClipboardManager) consume;
                Unit unit2 = Unit.INSTANCE;
                int i9 = i8 & 458752;
                boolean changedInstance = startRestartGroup.changedInstance(purchaseViewModel3) | startRestartGroup.changedInstance(navigationViewModel) | (i9 == 131072) | ((3670016 & i8) == 1048576) | startRestartGroup.changedInstance(dataStoreManager);
                PurchaseDetailScreenKt$PurchaseDetailScreen$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    unit = unit2;
                    i4 = i9;
                    i5 = i8;
                    i6 = 6;
                    z3 = false;
                    rememberedValue2 = new PurchaseDetailScreenKt$PurchaseDetailScreen$2$1(purchaseViewModel3, navigationViewModel, idOrder, z2, dataStoreManager, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                } else {
                    i4 = i9;
                    unit = unit2;
                    i5 = i8;
                    z3 = false;
                    i6 = 6;
                }
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, i6);
                boolean changedInstance2 = startRestartGroup.changedInstance(purchaseViewModel3) | startRestartGroup.changedInstance(navigationViewModel) | (i4 == 131072 ? true : z3);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PurchaseDetailScreen$lambda$5$lambda$4;
                            PurchaseDetailScreen$lambda$5$lambda$4 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$5$lambda$4(PurchaseViewModel.this, navigationViewModel, idOrder);
                            return PurchaseDetailScreen$lambda$5$lambda$4;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                composer2 = startRestartGroup;
                ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-2021117296, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PurchaseDetailScreen$lambda$29;
                        PurchaseDetailScreen$lambda$29 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29(Modifier.this, purchaseViewModel3, navigationViewModel, navigateWebView, clipboardManager, collectAsState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PurchaseDetailScreen$lambda$29;
                    }
                }, startRestartGroup, 54), composer2, ((i5 >> 9) & 14) | 24576 | ((i5 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                purchaseViewModel2 = purchaseViewModel3;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PurchaseDetailScreen$lambda$30;
                    PurchaseDetailScreen$lambda$30 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$30(NavigationViewModel.this, purchaseViewModel2, z, modifier, dataStoreManager, idOrder, z2, navigateWebView, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PurchaseDetailScreen$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$5$lambda$4(PurchaseViewModel purchaseViewModel, NavigationViewModel navigationViewModel, String str) {
        purchaseViewModel.recoveryPurchaseData(navigationViewModel, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29(Modifier modifier, final PurchaseViewModel purchaseViewModel, final NavigationViewModel navigationViewModel, final Function1 function1, final ClipboardManager clipboardManager, State state, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Object obj;
        final PurchaseGeneralDTO purchaseGeneralDTO;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2021117296, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen.<anonymous> (PurchaseDetailScreen.kt:68)");
            }
            if (PurchaseDetailScreen$lambda$2(state).getPurchaseGeneral() == null) {
                composer.startReplaceGroup(38073362);
            } else {
                composer.startReplaceGroup(41457105);
                final PurchaseGeneralDTO purchaseGeneral = PurchaseDetailScreen$lambda$2(state).getPurchaseGeneral();
                Intrinsics.checkNotNull(purchaseGeneral);
                float f = 16;
                TextKt.m2803Text4IGK_g(purchaseGeneral.getEstatus() != null ? Strings.lb_detalle_pago : Strings.lb_detalle_pedido, SizeKt.fillMaxWidth$default(PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 0.0f, 8, null), 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131024);
                float f2 = 8;
                ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), null, 0L, ComposableLambdaKt.rememberComposableLambda(-1696328823, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Unit PurchaseDetailScreen$lambda$29$lambda$13;
                        PurchaseDetailScreen$lambda$29$lambda$13 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$13(PurchaseGeneralDTO.this, (BoxScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        return PurchaseDetailScreen$lambda$29$lambda$13;
                    }
                }, composer, 54), composer, 3078, 6);
                if (purchaseGeneral.getIdPedido().length() <= 0) {
                    i2 = 2;
                    composer.startReplaceGroup(38073362);
                } else {
                    composer.startReplaceGroup(44153423);
                    i2 = 2;
                    ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), 0.0f, 2, null), null, 0L, ComposableLambdaKt.rememberComposableLambda(-480550578, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit PurchaseDetailScreen$lambda$29$lambda$15;
                            PurchaseDetailScreen$lambda$29$lambda$15 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$15(PurchaseGeneralDTO.this, (BoxScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return PurchaseDetailScreen$lambda$29$lambda$15;
                        }
                    }, composer, 54), composer, 3078, 6);
                }
                composer.endReplaceGroup();
                TextKt.m2803Text4IGK_g(Strings.lb_detalle_envio, SizeKt.fillMaxWidth$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, i2, null), 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 131024);
                ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), null, 0L, ComposableLambdaKt.rememberComposableLambda(1953956850, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Unit PurchaseDetailScreen$lambda$29$lambda$17;
                        PurchaseDetailScreen$lambda$29$lambda$17 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$17(PurchaseGeneralDTO.this, (BoxScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        return PurchaseDetailScreen$lambda$29$lambda$17;
                    }
                }, composer, 54), composer, 3078, 6);
                Iterator<E> it = StatusMiro.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((StatusMiro) obj).getCodigo() == purchaseGeneral.getEstatusPedido()) {
                        break;
                    }
                }
                StatusMiro statusMiro = (StatusMiro) obj;
                if (statusMiro == null) {
                    statusMiro = StatusMiro.SIN_ESTATUS;
                }
                StatusMiro statusMiro2 = statusMiro;
                if (statusMiro2 == StatusMiro.SIN_ESTATUS) {
                    composer.startReplaceGroup(38073362);
                } else {
                    composer.startReplaceGroup(46595882);
                    TextKt.m2803Text4IGK_g(Strings.lb_estatus_envio, SizeKt.fillMaxWidth$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, i2, null), 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 131024);
                    TimeLineStatusMiroKt.OrderTracking(statusMiro2, SizeKt.m1077height3ABfNKs(modifier, Dp.m7297constructorimpl(200)), composer, 0, 0);
                }
                composer.endReplaceGroup();
                if (purchaseGeneral.getGuia() == null) {
                    composer.startReplaceGroup(38073362);
                } else {
                    composer.startReplaceGroup(47086333);
                    TextKt.m2803Text4IGK_g(Strings.lb_detalle_ratreo, SizeKt.fillMaxWidth$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, i2, null), 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 131024);
                    DrawableResource icon_local_shipping = Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE);
                    String str = "Rastrear pedido -  " + purchaseGeneral.getGuia();
                    Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2));
                    boolean changedInstance = composer.changedInstance(purchaseViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(purchaseGeneral) | composer.changed(function1) | composer.changedInstance(clipboardManager);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        purchaseGeneralDTO = purchaseGeneral;
                        i3 = 54;
                        composer2 = composer;
                        Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PurchaseDetailScreen$lambda$29$lambda$21$lambda$20;
                                PurchaseDetailScreen$lambda$29$lambda$21$lambda$20 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$21$lambda$20(PurchaseViewModel.this, navigationViewModel, purchaseGeneralDTO, clipboardManager, function1);
                                return PurchaseDetailScreen$lambda$29$lambda$21$lambda$20;
                            }
                        };
                        composer2.updateRememberedValue(function0);
                        rememberedValue = function0;
                    } else {
                        purchaseGeneralDTO = purchaseGeneral;
                        composer2 = composer;
                        i3 = 54;
                    }
                    ComponentsKt.TxClick(icon_local_shipping, str, m1044padding3ABfNKs, (Function0<Unit>) rememberedValue, composer, 384, 0);
                    ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), 0.0f, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 2, null), null, 0L, ComposableLambdaKt.rememberComposableLambda(1742861974, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit PurchaseDetailScreen$lambda$29$lambda$28;
                            PurchaseDetailScreen$lambda$29$lambda$28 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$28(PurchaseViewModel.this, navigationViewModel, purchaseGeneralDTO, (BoxScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return PurchaseDetailScreen$lambda$29$lambda$28;
                        }
                    }, composer2, i3), composer, 3078, 6);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$13(PurchaseGeneralDTO purchaseGeneralDTO, BoxScope CardContainer, Composer composer, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1696328823, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen.<anonymous>.<anonymous> (PurchaseDetailScreen.kt:79)");
            }
            float f = 8;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f));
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
            TextKt.m2803Text4IGK_g(String.valueOf(purchaseGeneralDTO.getFechaVenta()), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7185getRighte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            builder.append(Strings.lb_id_orden);
            int pushStyle = builder.pushStyle(new SpanStyle(ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null));
            try {
                builder.append(purchaseGeneralDTO.getIdOrden());
                Unit unit = Unit.INSTANCE;
                builder.pop(pushStyle);
                TextKt.m2804TextIbK3jfQ(builder.toAnnotatedString(), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 3504, 0, 262128);
                builder = new AnnotatedString.Builder(0, 1, null);
                builder.append(Strings.lb_forma_pago);
                pushStyle = builder.pushStyle(new SpanStyle(ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null));
                try {
                    builder.append(StringsKt.replace$default(purchaseGeneralDTO.getNombreFormaPago(), "Santander ", "", false, 4, (Object) null));
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(pushStyle);
                    TextKt.m2804TextIbK3jfQ(builder.toAnnotatedString(), Modifier.INSTANCE, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 3504, 0, 262128);
                    TextKt.m2803Text4IGK_g(purchaseGeneralDTO.getTotal(), (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                    if (purchaseGeneralDTO.getReferencia() == null) {
                        composer.startReplaceGroup(1309552367);
                    } else {
                        composer.startReplaceGroup(1314868123);
                        String referencia = purchaseGeneralDTO.getReferencia();
                        Intrinsics.checkNotNull(referencia);
                        String str = referencia;
                        if (str.length() == 0) {
                            str = purchaseGeneralDTO.getIdOrden();
                        }
                        TextKt.m2803Text4IGK_g("Referencia del pago:  " + ((Object) str), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(4), 7, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 131056);
                    }
                    composer.endReplaceGroup();
                    Iterator<E> it = StatusPurchase.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (StringsKt.equals(((StatusPurchase) obj).getExpected(), purchaseGeneralDTO.getEstatus(), true)) {
                            break;
                        }
                    }
                    StatusPurchase statusPurchase = (StatusPurchase) obj;
                    if (statusPurchase == null) {
                        statusPurchase = StatusPurchase.INDEFINIDO;
                    }
                    ComponentsKt.m8436FrameTxiJQMabo(statusPurchase.getValue(), statusPurchase.getColor(), composer, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$15(PurchaseGeneralDTO purchaseGeneralDTO, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-480550578, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen.<anonymous>.<anonymous> (PurchaseDetailScreen.kt:138)");
            }
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8));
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
            TextKt.m2803Text4IGK_g(Strings.lb_codigo_miro, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 0, 130544);
            TextKt.m2803Text4IGK_g(purchaseGeneralDTO.getIdPedido(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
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
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$17(PurchaseGeneralDTO purchaseGeneralDTO, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1953956850, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen.<anonymous>.<anonymous> (PurchaseDetailScreen.kt:165)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE), Strings.titulo_enviar, purchaseGeneralDTO.getAlias() + ", " + purchaseGeneralDTO.getDireccion(), (Function0<Unit>) null, composer, 3126, 32);
            if (purchaseGeneralDTO.getTelefono().length() <= 0) {
                composer.startReplaceGroup(298957670);
            } else {
                composer.startReplaceGroup(306534876);
                ItemsKt.m8462OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), CallKt.getCall(Icons.INSTANCE.getDefault()), Strings.titulo_cont_direccion, purchaseGeneralDTO.getTelefono(), (Function0<Unit>) null, composer, 3126, 32);
            }
            composer.endReplaceGroup();
            if (purchaseGeneralDTO.getIdPedido().length() != 0) {
                composer.startReplaceGroup(298957670);
            } else {
                composer.startReplaceGroup(306818960);
                ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE), Strings.titulo_paqueteria, Strings.lb_estafeta, (Function0<Unit>) null, composer, 27702, 32);
            }
            composer.endReplaceGroup();
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE), Strings.titulo_tipo_envio, purchaseGeneralDTO.getTipoEnvio(), (Function0<Unit>) null, composer, 3126, 32);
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
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$21$lambda$20(PurchaseViewModel purchaseViewModel, NavigationViewModel navigationViewModel, PurchaseGeneralDTO purchaseGeneralDTO, ClipboardManager clipboardManager, final Function1 function1) {
        String guia = purchaseGeneralDTO.getGuia();
        Intrinsics.checkNotNull(guia);
        purchaseViewModel.navigateEstafetaURL(navigationViewModel, guia, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit PurchaseDetailScreen$lambda$29$lambda$21$lambda$20$lambda$19;
                PurchaseDetailScreen$lambda$29$lambda$21$lambda$20$lambda$19 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$21$lambda$20$lambda$19(Function1.this, (String) obj);
                return PurchaseDetailScreen$lambda$29$lambda$21$lambda$20$lambda$19;
            }
        }, clipboardManager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$21$lambda$20$lambda$19(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$28(final PurchaseViewModel purchaseViewModel, final NavigationViewModel navigationViewModel, final PurchaseGeneralDTO purchaseGeneralDTO, BoxScope CardContainer, Composer composer, int i) {
        Composer composer2;
        Object obj;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1742861974, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreen.<anonymous>.<anonymous> (PurchaseDetailScreen.kt:213)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            float f = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_califica_compra, SizeKt.fillMaxWidth$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 130512);
            TextKt.m2803Text4IGK_g(Strings.lb_califica_compra_pregunta, SizeKt.fillMaxWidth$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 2, null), 0.0f, 1, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 0, 130544);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = null;
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(purchaseGeneralDTO.getValoracion()), null, 2, null);
                composer2 = composer;
                composer2.updateRememberedValue(rememberedValue);
            } else {
                composer2 = composer;
                obj = null;
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            int intValue = ((Number) mutableState.getValue()).intValue();
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                        PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(MutableState.this, ((Integer) obj2).intValue());
                        return PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.RatingStars(intValue, (Function1) rememberedValue2, composer2, 48);
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), Dp.m7297constructorimpl(f));
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance = composer2.changedInstance(purchaseViewModel) | composer2.changedInstance(navigationViewModel) | composer2.changedInstance(purchaseGeneralDTO);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                        PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 = PurchaseDetailScreenKt.PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(PurchaseViewModel.this, navigationViewModel, purchaseGeneralDTO, mutableState);
                        return PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_valora_compra, null, null, false, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue3, composer, 115015686, 0, 542);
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
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(MutableState mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseDetailScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(PurchaseViewModel purchaseViewModel, NavigationViewModel navigationViewModel, PurchaseGeneralDTO purchaseGeneralDTO, MutableState mutableState) {
        purchaseViewModel.addAppreciation(navigationViewModel, purchaseGeneralDTO.getIdOrden(), ((Number) mutableState.getValue()).intValue());
        return Unit.INSTANCE;
    }

    private static final PurchaseState PurchaseDetailScreen$lambda$2(State<PurchaseState> state) {
        return state.getValue();
    }
}
