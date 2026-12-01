package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavHostController;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionState;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* compiled from: CategoriesScreen.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u001a¤\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001a\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00010\r2K\u0010\u000f\u001aG\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u0012\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u008a\u008e\u0002"}, d2 = {"CategoriesScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "collectionViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", "setOnBackClick", "Lkotlin/Function1;", "Lkotlin/Function0;", "navigateListProducts", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "idCollection", "", "view", "route", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionViewModel;ZLandroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionState;", "currentItems", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CategoriesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$24(NavigationViewModel navigationViewModel, CollectionViewModel collectionViewModel, boolean z, NavHostController navHostController, Modifier modifier, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        CategoriesScreen(navigationViewModel, collectionViewModel, z, navHostController, modifier, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectionViewModel CategoriesScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new CollectionViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CategoriesScreen(final NavigationViewModel navigationViewModel, CollectionViewModel collectionViewModel, boolean z, final NavHostController navController, Modifier modifier, final Function1<? super Function0<Unit>, Unit> setOnBackClick, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, Composer composer, final int i, final int i2) {
        CollectionViewModel collectionViewModel2;
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        CollectionViewModel collectionViewModel3;
        boolean z3;
        ScopeUpdateScope endRestartGroup;
        int i5;
        Modifier modifier4;
        int i6;
        CollectionViewModel collectionViewModel4;
        CreationExtras.Empty empty;
        State collectAsState;
        Object rememberedValue;
        Object rememberedValue2;
        boolean changed;
        CategoriesScreenKt$CategoriesScreen$2$1 rememberedValue3;
        boolean changed2;
        CategoriesScreenKt$CategoriesScreen$3$1 rememberedValue4;
        final State state;
        int i7;
        CollectionViewModel collectionViewModel5;
        Composer composer3;
        boolean z4;
        Object rememberedValue5;
        boolean changedInstance;
        Object rememberedValue6;
        int i8;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(setOnBackClick, "setOnBackClick");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Composer startRestartGroup = composer.startRestartGroup(799365600);
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                collectionViewModel2 = collectionViewModel;
                if (startRestartGroup.changedInstance(collectionViewModel2)) {
                    i8 = 32;
                    i3 = i8 | i;
                }
            } else {
                collectionViewModel2 = collectionViewModel;
            }
            i8 = 16;
            i3 = i8 | i;
        } else {
            collectionViewModel2 = collectionViewModel;
            i3 = i;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(navController) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
                }
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(setOnBackClick) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(navigateListProducts) ? 1048576 : 524288;
            }
            if (!startRestartGroup.shouldExecute((599185 & i3) == 599184, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 2) != 0) {
                        Object rememberedValue7 = startRestartGroup.rememberedValue();
                        if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    CollectionViewModel CategoriesScreen$lambda$1$lambda$0;
                                    CategoriesScreen$lambda$1$lambda$0 = CategoriesScreenKt.CategoriesScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return CategoriesScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue7);
                        }
                        Function1 function1 = (Function1) rememberedValue7;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CollectionViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(CollectionViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        i5 = 0;
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        collectionViewModel2 = (CollectionViewModel) viewModel;
                        i3 &= -113;
                    } else {
                        i5 = 0;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        z3 = z2;
                        collectionViewModel4 = collectionViewModel2;
                        i6 = i3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(799365600, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.CategoriesScreen (CategoriesScreen.kt:32)");
                        }
                        collectAsState = SnapshotStateKt.collectAsState(collectionViewModel4.getState(), null, startRestartGroup, i5, 1);
                        Object[] objArr = new Object[i5];
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    MutableState CategoriesScreen$lambda$4$lambda$3;
                                    CategoriesScreen$lambda$4$lambda$3 = CategoriesScreenKt.CategoriesScreen$lambda$4$lambda$3();
                                    return CategoriesScreen$lambda$4$lambda$3;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        final MutableState mutableState = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr, (Saver) null, (String) null, (Function0) rememberedValue, startRestartGroup, 0, 6);
                        Object[] objArr2 = new Object[i5];
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    List CategoriesScreen$lambda$8$lambda$7;
                                    CategoriesScreen$lambda$8$lambda$7 = CategoriesScreenKt.CategoriesScreen$lambda$8$lambda$7();
                                    return CategoriesScreen$lambda$8$lambda$7;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        final List list = (List) RememberSaveableKt.m3907rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) rememberedValue2, startRestartGroup, 0, 6);
                        List<ItemMenuDTO> categoriesMenu = CategoriesScreen$lambda$2(collectAsState).getCategoriesMenu();
                        changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changed(mutableState) | startRestartGroup.changedInstance(collectionViewModel4);
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new CategoriesScreenKt$CategoriesScreen$2$1(collectionViewModel4, collectAsState, mutableState, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        EffectsKt.LaunchedEffect(categoriesMenu, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                        Unit unit = Unit.INSTANCE;
                        int i10 = i6 & 458752;
                        changed2 = (i10 != 131072) | startRestartGroup.changed(mutableState) | startRestartGroup.changedInstance(list) | startRestartGroup.changedInstance(navController);
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (!changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            state = collectAsState;
                            i7 = i6;
                            collectionViewModel5 = collectionViewModel4;
                            composer3 = startRestartGroup;
                            rememberedValue4 = new CategoriesScreenKt$CategoriesScreen$3$1(setOnBackClick, list, navController, mutableState, null);
                            composer3.updateRememberedValue(rememberedValue4);
                        } else {
                            state = collectAsState;
                            i7 = i6;
                            collectionViewModel5 = collectionViewModel4;
                            composer3 = startRestartGroup;
                        }
                        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer3, 6);
                        Unit unit2 = Unit.INSTANCE;
                        z4 = i10 != 131072;
                        rememberedValue5 = composer3.rememberedValue();
                        if (!z4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    DisposableEffectResult CategoriesScreen$lambda$13$lambda$12;
                                    CategoriesScreen$lambda$13$lambda$12 = CategoriesScreenKt.CategoriesScreen$lambda$13$lambda$12(Function1.this, (DisposableEffectScope) obj);
                                    return CategoriesScreen$lambda$13$lambda$12;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue5);
                        }
                        EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue5, composer3, 6);
                        final CollectionViewModel collectionViewModel6 = collectionViewModel5;
                        changedInstance = composer3.changedInstance(collectionViewModel6);
                        rememberedValue6 = composer3.rememberedValue();
                        if (!changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit CategoriesScreen$lambda$15$lambda$14;
                                    CategoriesScreen$lambda$15$lambda$14 = CategoriesScreenKt.CategoriesScreen$lambda$15$lambda$14(CollectionViewModel.this);
                                    return CategoriesScreen$lambda$15$lambda$14;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue6);
                        }
                        composer2 = composer3;
                        ScreenContainerKt.ScreenContainer(modifier4, z3, false, (Function0) rememberedValue6, ComposableLambdaKt.rememberComposableLambda(-2087989994, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit CategoriesScreen$lambda$23;
                                CategoriesScreen$lambda$23 = CategoriesScreenKt.CategoriesScreen$lambda$23(MutableState.this, list, navigateListProducts, state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return CategoriesScreen$lambda$23;
                            }
                        }, composer3, 54), composer2, ((i7 >> 12) & 14) | 24576 | ((i7 >> 3) & 112), 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        collectionViewModel3 = collectionViewModel6;
                        modifier3 = modifier4;
                    } else {
                        modifier4 = modifier;
                        i6 = i3;
                        z3 = z2;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    i6 = i3;
                    z3 = z2;
                    modifier4 = modifier2;
                    i5 = 0;
                }
                collectionViewModel4 = collectionViewModel2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                collectAsState = SnapshotStateKt.collectAsState(collectionViewModel4.getState(), null, startRestartGroup, i5, 1);
                Object[] objArr3 = new Object[i5];
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) rememberedValue, startRestartGroup, 0, 6);
                Object[] objArr22 = new Object[i5];
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                final List list2 = (List) RememberSaveableKt.m3907rememberSaveable(objArr22, (Saver) null, (String) null, (Function0) rememberedValue2, startRestartGroup, 0, 6);
                List<ItemMenuDTO> categoriesMenu2 = CategoriesScreen$lambda$2(collectAsState).getCategoriesMenu();
                changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changed(mutableState2) | startRestartGroup.changedInstance(collectionViewModel4);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue3 = new CategoriesScreenKt$CategoriesScreen$2$1(collectionViewModel4, collectAsState, mutableState2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
                EffectsKt.LaunchedEffect(categoriesMenu2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                Unit unit3 = Unit.INSTANCE;
                int i102 = i6 & 458752;
                changed2 = (i102 != 131072) | startRestartGroup.changed(mutableState2) | startRestartGroup.changedInstance(list2) | startRestartGroup.changedInstance(navController);
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed2) {
                }
                state = collectAsState;
                i7 = i6;
                collectionViewModel5 = collectionViewModel4;
                composer3 = startRestartGroup;
                rememberedValue4 = new CategoriesScreenKt$CategoriesScreen$3$1(setOnBackClick, list2, navController, mutableState2, null);
                composer3.updateRememberedValue(rememberedValue4);
                EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer3, 6);
                Unit unit22 = Unit.INSTANCE;
                if (i102 != 131072) {
                }
                rememberedValue5 = composer3.rememberedValue();
                if (!z4) {
                }
                rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DisposableEffectResult CategoriesScreen$lambda$13$lambda$12;
                        CategoriesScreen$lambda$13$lambda$12 = CategoriesScreenKt.CategoriesScreen$lambda$13$lambda$12(Function1.this, (DisposableEffectScope) obj);
                        return CategoriesScreen$lambda$13$lambda$12;
                    }
                };
                composer3.updateRememberedValue(rememberedValue5);
                EffectsKt.DisposableEffect(unit22, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue5, composer3, 6);
                final CollectionViewModel collectionViewModel62 = collectionViewModel5;
                changedInstance = composer3.changedInstance(collectionViewModel62);
                rememberedValue6 = composer3.rememberedValue();
                if (!changedInstance) {
                }
                rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CategoriesScreen$lambda$15$lambda$14;
                        CategoriesScreen$lambda$15$lambda$14 = CategoriesScreenKt.CategoriesScreen$lambda$15$lambda$14(CollectionViewModel.this);
                        return CategoriesScreen$lambda$15$lambda$14;
                    }
                };
                composer3.updateRememberedValue(rememberedValue6);
                composer2 = composer3;
                ScreenContainerKt.ScreenContainer(modifier4, z3, false, (Function0) rememberedValue6, ComposableLambdaKt.rememberComposableLambda(-2087989994, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CategoriesScreen$lambda$23;
                        CategoriesScreen$lambda$23 = CategoriesScreenKt.CategoriesScreen$lambda$23(MutableState.this, list2, navigateListProducts, state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CategoriesScreen$lambda$23;
                    }
                }, composer3, 54), composer2, ((i7 >> 12) & 14) | 24576 | ((i7 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                collectionViewModel3 = collectionViewModel62;
                modifier3 = modifier4;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier;
                collectionViewModel3 = collectionViewModel2;
                z3 = z2;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final CollectionViewModel collectionViewModel7 = collectionViewModel3;
                final boolean z5 = z3;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CategoriesScreen$lambda$24;
                        CategoriesScreen$lambda$24 = CategoriesScreenKt.CategoriesScreen$lambda$24(NavigationViewModel.this, collectionViewModel7, z5, navController, modifier3, setOnBackClick, navigateListProducts, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CategoriesScreen$lambda$24;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599185 & i3) == 599184, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CategoriesScreen$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ItemMenuDTO> CategoriesScreen$lambda$5(MutableState<List<ItemMenuDTO>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List CategoriesScreen$lambda$8$lambda$7() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$15$lambda$14(CollectionViewModel collectionViewModel) {
        collectionViewModel.getCategoriesMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$23(final MutableState mutableState, final List list, final Function3 function3, State state, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2087989994, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.CategoriesScreen.<anonymous> (CategoriesScreen.kt:69)");
            }
            if (!CategoriesScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(698770220);
            } else {
                composer.startReplaceGroup(701470165);
                ShimmerKt.ShimmerProductHorizontal(null, ShimmerKt.ShimmerAnimation(composer, 0), 90, 0, composer, 384, 9);
            }
            composer.endReplaceGroup();
            if (CategoriesScreen$lambda$5(mutableState) == null || CategoriesScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(698770220);
            } else {
                composer.startReplaceGroup(701647299);
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                boolean changed = composer.changed(mutableState) | composer.changedInstance(list) | composer.changed(function3);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CategoriesScreen$lambda$23$lambda$22$lambda$21;
                            CategoriesScreen$lambda$23$lambda$22$lambda$21 = CategoriesScreenKt.CategoriesScreen$lambda$23$lambda$22$lambda$21(MutableState.this, list, function3, (LazyListScope) obj);
                            return CategoriesScreen$lambda$23$lambda$22$lambda$21;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 510);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$23$lambda$22$lambda$21(final MutableState mutableState, final List list, final Function3 function3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<ItemMenuDTO> CategoriesScreen$lambda$5 = CategoriesScreen$lambda$5(mutableState);
        Intrinsics.checkNotNull(CategoriesScreen$lambda$5);
        LazyListScope.items$default(LazyColumn, CategoriesScreen$lambda$5.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-1344155098, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20;
                CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20 = CategoriesScreenKt.CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20(list, mutableState, function3, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20(final List list, final MutableState mutableState, final Function3 function3, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1344155098, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.CategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CategoriesScreen.kt:76)");
            }
            List<ItemMenuDTO> CategoriesScreen$lambda$5 = CategoriesScreen$lambda$5(mutableState);
            Intrinsics.checkNotNull(CategoriesScreen$lambda$5);
            final ItemMenuDTO itemMenuDTO = CategoriesScreen$lambda$5.get(i);
            boolean changedInstance = composer.changedInstance(list) | composer.changed(mutableState) | composer.changedInstance(itemMenuDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16;
                        CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16 = CategoriesScreenKt.CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(list, itemMenuDTO, mutableState, (ItemMenuDTO) obj);
                        return CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            boolean changed = composer.changed(function3) | composer.changedInstance(itemMenuDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                        CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18 = CategoriesScreenKt.CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(Function3.this, itemMenuDTO);
                        return CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.MenuItem(itemMenuDTO, function1, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(List list, ItemMenuDTO itemMenuDTO, MutableState mutableState, ItemMenuDTO it) {
        List<ItemMenuDTO> child;
        ItemMenuDTO copy;
        Intrinsics.checkNotNullParameter(it, "it");
        List<ItemMenuDTO> CategoriesScreen$lambda$5 = CategoriesScreen$lambda$5(mutableState);
        Intrinsics.checkNotNull(CategoriesScreen$lambda$5);
        list.add(CategoriesScreen$lambda$5);
        if (itemMenuDTO.getIdColeccion() > 0) {
            copy = itemMenuDTO.copy((r18 & 1) != 0 ? itemMenuDTO.idMenu : 0, (r18 & 2) != 0 ? itemMenuDTO.nombre : itemMenuDTO.getNombre(), (r18 & 4) != 0 ? itemMenuDTO.idColeccion : itemMenuDTO.getIdColeccion(), (r18 & 8) != 0 ? itemMenuDTO.metadato : null, (r18 & 16) != 0 ? itemMenuDTO.padre : 0, (r18 & 32) != 0 ? itemMenuDTO.orden : 0, (r18 & 64) != 0 ? itemMenuDTO.child : CollectionsKt.emptyList(), (r18 & 128) != 0 ? itemMenuDTO.isParentPassed : true);
            child = CollectionsKt.plus((Collection) CollectionsKt.listOf(copy), (Iterable) itemMenuDTO.getChild());
        } else {
            child = itemMenuDTO.getChild();
        }
        mutableState.setValue(child);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoriesScreen$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(Function3 function3, ItemMenuDTO itemMenuDTO) {
        function3.invoke(Integer.valueOf(itemMenuDTO.getIdColeccion()), "FILTROS", itemMenuDTO.getNombre());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectionState CategoriesScreen$lambda$2(State<CollectionState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult CategoriesScreen$lambda$13$lambda$12(final Function1 function1, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$CategoriesScreen$lambda$13$lambda$12$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Function1.this.invoke(null);
            }
        };
    }
}
