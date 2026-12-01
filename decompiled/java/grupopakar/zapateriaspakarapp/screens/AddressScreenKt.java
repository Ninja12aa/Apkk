package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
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

/* compiled from: AddressScreen.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aV\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2#\u0010\n\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"AddressScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigateAddressAdd", "Lkotlin/Function1;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "Lkotlin/ParameterName;", "name", "address", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$17(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        AddressScreen(navigationViewModel, userViewModel, z, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel AddressScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    public static final void AddressScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, final Modifier modifier, final Function1<? super UserAddressDTO, Unit> navigateAddressAdd, Composer composer, final int i, final int i2) {
        int i3;
        UserViewModel userViewModel2;
        boolean z2;
        final UserViewModel userViewModel3;
        UserViewModel userViewModel4;
        final UserViewModel userViewModel5;
        CreationExtras.Empty empty;
        int i4;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navigateAddressAdd, "navigateAddressAdd");
        Composer startRestartGroup = composer.startRestartGroup(-1463210295);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            userViewModel2 = userViewModel;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            }
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateAddressAdd) ? 16384 : 8192;
        }
        int i6 = i3;
        if (startRestartGroup.shouldExecute((i6 & 9363) != 9362, i6 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel AddressScreen$lambda$1$lambda$0;
                                AddressScreen$lambda$1$lambda$0 = AddressScreenKt.AddressScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return AddressScreen$lambda$1$lambda$0;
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
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    userViewModel4 = (UserViewModel) viewModel;
                    i6 &= -113;
                } else {
                    userViewModel4 = userViewModel2;
                }
                if (i5 != 0) {
                    userViewModel5 = userViewModel4;
                    z2 = true;
                } else {
                    userViewModel5 = userViewModel4;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
                userViewModel5 = userViewModel2;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463210295, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressScreen (AddressScreen.kt:43)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(userViewModel5.getState(), null, startRestartGroup, 0, 1);
            Unit unit = Unit.INSTANCE;
            boolean changedInstance = startRestartGroup.changedInstance(userViewModel5) | startRestartGroup.changedInstance(navigationViewModel);
            AddressScreenKt$AddressScreen$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new AddressScreenKt$AddressScreen$2$1(userViewModel5, navigationViewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            boolean changedInstance2 = startRestartGroup.changedInstance(userViewModel5) | startRestartGroup.changedInstance(navigationViewModel);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressScreen$lambda$5$lambda$4;
                        AddressScreen$lambda$5$lambda$4 = AddressScreenKt.AddressScreen$lambda$5$lambda$4(UserViewModel.this, navigationViewModel);
                        return AddressScreen$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ScreenContainerKt.ScreenContainer(modifier, z2, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(1553698815, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AddressScreen$lambda$16;
                    AddressScreen$lambda$16 = AddressScreenKt.AddressScreen$lambda$16(Function1.this, collectAsState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddressScreen$lambda$16;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i6 >> 9) & 14) | 24576 | ((i6 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            userViewModel3 = userViewModel5;
        } else {
            startRestartGroup.skipToGroupEnd();
            userViewModel3 = userViewModel2;
        }
        final boolean z3 = z2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddressScreen$lambda$17;
                    AddressScreen$lambda$17 = AddressScreenKt.AddressScreen$lambda$17(NavigationViewModel.this, userViewModel3, z3, modifier, navigateAddressAdd, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AddressScreen$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$5$lambda$4(UserViewModel userViewModel, NavigationViewModel navigationViewModel) {
        userViewModel.getAddresses(navigationViewModel, UserModel.INSTANCE.getIdUser());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$16(final Function1 function1, State state, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553698815, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressScreen.<anonymous> (AddressScreen.kt:54)");
            }
            if (AddressScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-621116853);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 100, 5, composer, 3462, 0);
            } else {
                composer.startReplaceGroup(-623534109);
            }
            composer.endReplaceGroup();
            if (AddressScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-623534109);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-620916221);
                List<UserAddressDTO> userAddresses = AddressScreen$lambda$2(state).getUserAddresses();
                if (userAddresses == null || userAddresses.isEmpty()) {
                    composer.startReplaceGroup(-620073982);
                    ComponentsKt.EmptyScreenMessage(Strings.lb_aqui_veras_direcciones, LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 6);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-620891142);
                    final List<UserAddressDTO> userAddresses2 = AddressScreen$lambda$2(state).getUserAddresses();
                    Intrinsics.checkNotNull(userAddresses2);
                    Modifier weight$default = ColumnScope.weight$default(ScreenContainer, PaddingKt.m1045paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8), Dp.m7297constructorimpl(0)), 1.0f, false, 2, null);
                    boolean changedInstance = composer.changedInstance(userAddresses2) | composer.changed(function1);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit AddressScreen$lambda$16$lambda$12$lambda$11;
                                AddressScreen$lambda$16$lambda$12$lambda$11 = AddressScreenKt.AddressScreen$lambda$16$lambda$12$lambda$11(userAddresses2, function1, (LazyListScope) obj);
                                return AddressScreen$lambda$16$lambda$12$lambda$11;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 510);
                    composer.endReplaceGroup();
                }
                float f = 16;
                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 0.0f, 0.0f, 12, null)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m553backgroundbw27NRU$default);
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
                Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8));
                long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                ImageVector add = AddKt.getAdd(Icons.INSTANCE.getDefault());
                boolean changed = composer.changed(function1);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AddressScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                            AddressScreen$lambda$16$lambda$15$lambda$14$lambda$13 = AddressScreenKt.AddressScreen$lambda$16$lambda$15$lambda$14$lambda$13(Function1.this);
                            return AddressScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_add_nuevo_domicilio, add, null, true, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue2, composer, 115018758, 0, 532);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit AddressScreen$lambda$16$lambda$12$lambda$11(final List list, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AddressScreenKt.INSTANCE.getLambda$831457789$composeApp_release(), 3, null);
        LazyListScope.items$default(LazyColumn, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-159936684, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10;
                AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10 = AddressScreenKt.AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10(list, function1, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10(List list, final Function1 function1, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-159936684, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddressScreen.kt:66)");
            }
            UserAddressDTO userAddressDTO = (UserAddressDTO) list.get(i);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                        AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = AddressScreenKt.AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(((Integer) obj).intValue());
                        return AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function12 = (Function1) rememberedValue;
            boolean changed = composer.changed(function1);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = AddressScreenKt.AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function1.this, (UserAddressDTO) obj);
                        return AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.AddressItem(true, userAddressDTO, false, function12, (Function1) rememberedValue2, composer, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$16$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function1 function1, UserAddressDTO address) {
        Intrinsics.checkNotNullParameter(address, "address");
        function1.invoke(address);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreen$lambda$16$lambda$15$lambda$14$lambda$13(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    private static final UserState AddressScreen$lambda$2(State<UserState> state) {
        return state.getValue();
    }
}
