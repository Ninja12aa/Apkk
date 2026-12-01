package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PurchaseScreen.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a£\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000b2K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"PurchaseScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigatePurchaseDetail", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "idOrder", "navigateProduct", "Lkotlin/Function3;", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchaseScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$14(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, Modifier modifier, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        PurchaseScreen(navigationViewModel, bagViewModel, z, modifier, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel PurchaseScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PurchaseScreen(final NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, Modifier modifier, final Function1<? super String, Unit> navigatePurchaseDetail, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2) {
        int i3;
        final BagViewModel bagViewModel2;
        boolean z2;
        int i4;
        Modifier modifier2;
        Composer composer2;
        final boolean z3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        int i5;
        final BagViewModel bagViewModel3;
        boolean z4;
        CreationExtras.Empty empty;
        List<PurchaseDTO> list;
        Composer composer3;
        int i6;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(134779721);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                bagViewModel2 = bagViewModel;
                if (startRestartGroup.changedInstance(bagViewModel2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                bagViewModel2 = bagViewModel;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            bagViewModel2 = bagViewModel;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
                }
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(navigateProduct) ? 131072 : 65536;
            }
            if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 2) != 0) {
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    BagViewModel PurchaseScreen$lambda$1$lambda$0;
                                    PurchaseScreen$lambda$1$lambda$0 = PurchaseScreenKt.PurchaseScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return PurchaseScreen$lambda$1$lambda$0;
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
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        bagViewModel2 = (BagViewModel) viewModel;
                        i3 &= -113;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        i5 = i3;
                        bagViewModel3 = bagViewModel2;
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier;
                        i5 = i3;
                        bagViewModel3 = bagViewModel2;
                    }
                    z4 = z2;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    i5 = i3;
                    z4 = z2;
                    modifier4 = modifier2;
                    bagViewModel3 = bagViewModel2;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(134779721, i5, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseScreen (PurchaseScreen.kt:32)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(bagViewModel3.getState(), null, startRestartGroup, 0, 1);
                final String idUser = UserModel.INSTANCE.getIdUser();
                List<PurchaseDTO> purchaseHistorial = PurchaseScreen$lambda$2(collectAsState).getPurchaseHistorial();
                boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(bagViewModel3) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changed(idUser);
                PurchaseScreenKt$PurchaseScreen$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    list = purchaseHistorial;
                    composer3 = startRestartGroup;
                    rememberedValue2 = new PurchaseScreenKt$PurchaseScreen$2$1(bagViewModel3, navigationViewModel, idUser, collectAsState, null);
                    composer3.updateRememberedValue(rememberedValue2);
                } else {
                    list = purchaseHistorial;
                    composer3 = startRestartGroup;
                }
                EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer3, 0);
                boolean changedInstance = composer3.changedInstance(bagViewModel3) | composer3.changedInstance(navigationViewModel) | composer3.changed(idUser);
                Object rememberedValue3 = composer3.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PurchaseScreen$lambda$5$lambda$4;
                            PurchaseScreen$lambda$5$lambda$4 = PurchaseScreenKt.PurchaseScreen$lambda$5$lambda$4(BagViewModel.this, navigationViewModel, idUser);
                            return PurchaseScreen$lambda$5$lambda$4;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                }
                final BagViewModel bagViewModel4 = bagViewModel3;
                composer2 = composer3;
                bagViewModel2 = bagViewModel3;
                ScreenContainerKt.ScreenContainer(modifier4, z4, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(202929235, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PurchaseScreen$lambda$13;
                        PurchaseScreen$lambda$13 = PurchaseScreenKt.PurchaseScreen$lambda$13(State.this, navigationViewModel, bagViewModel4, navigatePurchaseDetail, navigateProduct, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PurchaseScreen$lambda$13;
                    }
                }, composer3, 54), composer2, ((i5 >> 9) & 14) | 24576 | ((i5 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z4;
                modifier3 = modifier4;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                z3 = z2;
                modifier3 = modifier;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PurchaseScreen$lambda$14;
                        PurchaseScreen$lambda$14 = PurchaseScreenKt.PurchaseScreen$lambda$14(NavigationViewModel.this, bagViewModel2, z3, modifier3, navigatePurchaseDetail, navigateProduct, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PurchaseScreen$lambda$14;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$5$lambda$4(BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str) {
        bagViewModel.getPurchaseHistorial(navigationViewModel, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$13(final State state, final NavigationViewModel navigationViewModel, final BagViewModel bagViewModel, final Function1 function1, final Function3 function3, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(202929235, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseScreen.<anonymous> (PurchaseScreen.kt:47)");
            }
            if (PurchaseScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1849078750);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 100, 0, composer, 390, 8);
            } else {
                composer.startReplaceGroup(-1851127633);
            }
            composer.endReplaceGroup();
            if (!PurchaseScreen$lambda$2(state).getPurchaseHistorial().isEmpty() || PurchaseScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1851127633);
            } else {
                composer.startReplaceGroup(-1848898671);
                ComponentsKt.EmptyScreenMessage(Strings.mensaje_empty_compras, Drawable0_commonMainKt.getIcon_bag(Res.drawable.INSTANCE), ColumnScope.weight$default(ScreenContainer, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), composer, 6);
            }
            composer.endReplaceGroup();
            if (PurchaseScreen$lambda$2(state).getPurchaseHistorial().isEmpty() || PurchaseScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1851127633);
            } else {
                composer.startReplaceGroup(-1848590717);
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(8));
                boolean changed = composer.changed(state) | composer.changedInstance(navigationViewModel) | composer.changedInstance(bagViewModel) | composer.changed(function1) | composer.changed(function3);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PurchaseScreen$lambda$13$lambda$12$lambda$11;
                            PurchaseScreen$lambda$13$lambda$12$lambda$11 = PurchaseScreenKt.PurchaseScreen$lambda$13$lambda$12$lambda$11(State.this, navigationViewModel, bagViewModel, function1, function3, (LazyListScope) obj);
                            return PurchaseScreen$lambda$13$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                LazyDslKt.LazyColumn(m1044padding3ABfNKs, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 510);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$13$lambda$12$lambda$11(final State state, final NavigationViewModel navigationViewModel, final BagViewModel bagViewModel, final Function1 function1, final Function3 function3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, PurchaseScreen$lambda$2(state).getPurchaseHistorial().size(), null, null, ComposableLambdaKt.composableLambdaInstance(2143648068, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10;
                PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10 = PurchaseScreenKt.PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10(NavigationViewModel.this, bagViewModel, function1, function3, state, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, final Function1 function1, final Function3 function3, State state, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143648068, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.PurchaseScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PurchaseScreen.kt:62)");
            }
            PurchaseDTO purchaseDTO = PurchaseScreen$lambda$2(state).getPurchaseHistorial().get(i);
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                        PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = PurchaseScreenKt.PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(Function1.this, (String) obj);
                        return PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function12 = (Function1) rememberedValue;
            boolean changed2 = composer.changed(function3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = PurchaseScreenKt.PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function3.this, (String) obj, (String) obj2, (String) obj3);
                        return PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.PurchaseItem(navigationViewModel, purchaseDTO, bagViewModel, function12, (Function3) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(Function1 function1, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        function1.invoke(idOrder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function3 function3, String url, String llave, String codigo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        function3.invoke(url, llave, codigo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState PurchaseScreen$lambda$2(State<BagState> state) {
        return state.getValue();
    }
}
