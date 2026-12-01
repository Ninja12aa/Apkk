package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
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
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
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
import androidx.navigation.NavHostController;
import com.google.android.gms.actions.SearchIntents;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SearchScreen.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008e\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"SearchScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateProduct", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "shot", "key", "code", "(Landroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/navigation/NavHostController;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "user", SearchIntents.EXTRA_QUERY, "isSearchBarFocused"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SearchScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$43(Modifier modifier, NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, NavHostController navHostController, DataStoreManager dataStoreManager, Function3 function3, int i, int i2, Composer composer, int i3) {
        SearchScreen(modifier, navigationViewModel, listProductViewModel, z, navHostController, dataStoreManager, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel SearchScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SearchScreen(final Modifier modifier, final NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, final NavHostController navController, final DataStoreManager dataStoreManager, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2) {
        int i3;
        final ListProductViewModel listProductViewModel2;
        boolean z2;
        Composer composer2;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        ListProductViewModel listProductViewModel3;
        int i4;
        ListProductViewModel listProductViewModel4;
        boolean z4;
        CreationExtras.Empty empty;
        State collectAsState;
        Object rememberedValue;
        int i5;
        Object rememberedValue2;
        Object rememberedValue3;
        int i6;
        LazyListState rememberLazyListState;
        Object rememberedValue4;
        CoroutineScope coroutineScope;
        Object rememberedValue5;
        FocusRequester focusRequester;
        SoftwareKeyboardController softwareKeyboardController;
        boolean changed;
        SearchScreenKt$SearchScreen$2$1 rememberedValue6;
        FocusRequester focusRequester2;
        LazyListState lazyListState;
        State state;
        CoroutineScope coroutineScope2;
        Continuation continuation;
        int i7;
        boolean changed2;
        FocusRequester focusRequester3;
        SearchScreenKt$SearchScreen$3$1 searchScreenKt$SearchScreen$3$1;
        boolean changed3;
        SearchScreenKt$SearchScreen$4$1 rememberedValue7;
        boolean changedInstance;
        Object rememberedValue8;
        final ListProductViewModel listProductViewModel5;
        SoftwareKeyboardController softwareKeyboardController2;
        boolean z5;
        Composer composer3;
        int i8;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(1128680480);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navigationViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                listProductViewModel2 = listProductViewModel;
                if (startRestartGroup.changedInstance(listProductViewModel2)) {
                    i8 = 256;
                    i3 |= i8;
                }
            } else {
                listProductViewModel2 = listProductViewModel;
            }
            i8 = 128;
            i3 |= i8;
        } else {
            listProductViewModel2 = listProductViewModel;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(navController) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(dataStoreManager) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(navigateProduct) ? 1048576 : 524288;
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 4) != 0) {
                        Object rememberedValue9 = startRestartGroup.rememberedValue();
                        if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ListProductViewModel SearchScreen$lambda$1$lambda$0;
                                    SearchScreen$lambda$1$lambda$0 = SearchScreenKt.SearchScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return SearchScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue9);
                        }
                        Function1 function1 = (Function1) rememberedValue9;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        listProductViewModel3 = (ListProductViewModel) viewModel;
                        i3 &= -897;
                    } else {
                        listProductViewModel3 = listProductViewModel2;
                    }
                    i4 = i3;
                    listProductViewModel4 = listProductViewModel3;
                    if (i9 != 0) {
                        z4 = true;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1128680480, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.SearchScreen (SearchScreen.kt:58)");
                        }
                        collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            String idUser = UserModel.INSTANCE.getIdUser();
                            if (idUser.length() == 0) {
                                idUser = UserModel.INSTANCE.getToken();
                            }
                            i5 = 2;
                            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        } else {
                            i5 = 2;
                        }
                        final MutableState mutableState = (MutableState) rememberedValue;
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, i5, null);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        final MutableState mutableState2 = (MutableState) rememberedValue2;
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                            i6 = 0;
                            rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        } else {
                            i6 = 0;
                        }
                        final MutableState mutableState3 = (MutableState) rememberedValue3;
                        rememberLazyListState = LazyListStateKt.rememberLazyListState(i6, i6, startRestartGroup, i6, 3);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        coroutineScope = (CoroutineScope) rememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new FocusRequester();
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                        }
                        focusRequester = (FocusRequester) rememberedValue5;
                        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localFocusManager);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final FocusManager focusManager = (FocusManager) consume;
                        ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume2 = startRestartGroup.consume(localSoftwareKeyboardController);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        softwareKeyboardController = (SoftwareKeyboardController) consume2;
                        changed = startRestartGroup.changed(rememberLazyListState) | startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
                        rememberedValue6 = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            focusRequester2 = focusRequester;
                            lazyListState = rememberLazyListState;
                            state = collectAsState;
                            coroutineScope2 = coroutineScope;
                            continuation = null;
                            i7 = i4;
                            rememberedValue6 = new SearchScreenKt$SearchScreen$2$1(rememberLazyListState, listProductViewModel4, navigationViewModel, collectAsState, mutableState, null);
                            startRestartGroup.updateRememberedValue(rememberedValue6);
                        } else {
                            coroutineScope2 = coroutineScope;
                            focusRequester2 = focusRequester;
                            lazyListState = rememberLazyListState;
                            state = collectAsState;
                            i7 = i4;
                            continuation = null;
                        }
                        final LazyListState lazyListState2 = lazyListState;
                        EffectsKt.LaunchedEffect(lazyListState2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 0);
                        Unit unit = Unit.INSTANCE;
                        final State state2 = state;
                        changed2 = startRestartGroup.changed(state2) | startRestartGroup.changed(softwareKeyboardController);
                        Object rememberedValue10 = startRestartGroup.rememberedValue();
                        if (!changed2 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            focusRequester3 = focusRequester2;
                            searchScreenKt$SearchScreen$3$1 = new SearchScreenKt$SearchScreen$3$1(focusRequester3, softwareKeyboardController, state2, continuation);
                            startRestartGroup.updateRememberedValue(searchScreenKt$SearchScreen$3$1);
                        } else {
                            searchScreenKt$SearchScreen$3$1 = rememberedValue10;
                            focusRequester3 = focusRequester2;
                        }
                        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) searchScreenKt$SearchScreen$3$1, startRestartGroup, 6);
                        Integer valueOf = Integer.valueOf(SearchScreen$lambda$2(state2).getCountSearch());
                        changed3 = startRestartGroup.changed(state2) | startRestartGroup.changed(lazyListState2);
                        rememberedValue7 = startRestartGroup.rememberedValue();
                        if (!changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = new SearchScreenKt$SearchScreen$4$1(lazyListState2, state2, continuation);
                            startRestartGroup.updateRememberedValue(rememberedValue7);
                        }
                        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 0);
                        changedInstance = startRestartGroup.changedInstance(coroutineScope2) | startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(dataStoreManager) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changed(state2) | startRestartGroup.changed(lazyListState2);
                        rememberedValue8 = startRestartGroup.rememberedValue();
                        if (!changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            listProductViewModel5 = listProductViewModel4;
                            softwareKeyboardController2 = softwareKeyboardController;
                            z5 = true;
                            final CoroutineScope coroutineScope3 = coroutineScope2;
                            composer3 = startRestartGroup;
                            rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit SearchScreen$lambda$17$lambda$16;
                                    SearchScreen$lambda$17$lambda$16 = SearchScreenKt.SearchScreen$lambda$17$lambda$16(CoroutineScope.this, listProductViewModel5, navigationViewModel, mutableState3, dataStoreManager, mutableState, state2, lazyListState2);
                                    return SearchScreen$lambda$17$lambda$16;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue8);
                        } else {
                            listProductViewModel5 = listProductViewModel4;
                            softwareKeyboardController2 = softwareKeyboardController;
                            composer3 = startRestartGroup;
                            z5 = true;
                        }
                        final ListProductViewModel listProductViewModel6 = listProductViewModel5;
                        final SoftwareKeyboardController softwareKeyboardController3 = softwareKeyboardController2;
                        final CoroutineScope coroutineScope4 = coroutineScope2;
                        final FocusRequester focusRequester4 = focusRequester3;
                        composer2 = composer3;
                        ScreenContainerKt.ScreenContainer(modifier, z4, false, (Function0) rememberedValue8, ComposableLambdaKt.rememberComposableLambda(-1758675114, z5, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit SearchScreen$lambda$42;
                                SearchScreen$lambda$42 = SearchScreenKt.SearchScreen$lambda$42(State.this, listProductViewModel6, navigationViewModel, softwareKeyboardController3, focusManager, coroutineScope4, dataStoreManager, lazyListState2, navigateProduct, navController, focusRequester4, mutableState2, mutableState, mutableState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return SearchScreen$lambda$42;
                            }
                        }, composer3, 54), composer3, (i7 & 14) | 24576 | ((i7 >> 6) & 112), 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        listProductViewModel2 = listProductViewModel5;
                        z3 = z4;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    i4 = i3;
                    listProductViewModel4 = listProductViewModel2;
                }
                z4 = z2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState4 = (MutableState) rememberedValue;
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState22 = (MutableState) rememberedValue2;
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState32 = (MutableState) rememberedValue3;
                rememberLazyListState = LazyListStateKt.rememberLazyListState(i6, i6, startRestartGroup, i6, 3);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                coroutineScope = (CoroutineScope) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                }
                focusRequester = (FocusRequester) rememberedValue5;
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = startRestartGroup.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final FocusManager focusManager2 = (FocusManager) consume3;
                ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController2 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume22 = startRestartGroup.consume(localSoftwareKeyboardController2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                softwareKeyboardController = (SoftwareKeyboardController) consume22;
                changed = startRestartGroup.changed(rememberLazyListState) | startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
                rememberedValue6 = startRestartGroup.rememberedValue();
                if (changed) {
                }
                focusRequester2 = focusRequester;
                lazyListState = rememberLazyListState;
                state = collectAsState;
                coroutineScope2 = coroutineScope;
                continuation = null;
                i7 = i4;
                rememberedValue6 = new SearchScreenKt$SearchScreen$2$1(rememberLazyListState, listProductViewModel4, navigationViewModel, collectAsState, mutableState4, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
                final LazyListState lazyListState22 = lazyListState;
                EffectsKt.LaunchedEffect(lazyListState22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 0);
                Unit unit2 = Unit.INSTANCE;
                final State state22 = state;
                changed2 = startRestartGroup.changed(state22) | startRestartGroup.changed(softwareKeyboardController);
                Object rememberedValue102 = startRestartGroup.rememberedValue();
                if (changed2) {
                }
                focusRequester3 = focusRequester2;
                searchScreenKt$SearchScreen$3$1 = new SearchScreenKt$SearchScreen$3$1(focusRequester3, softwareKeyboardController, state22, continuation);
                startRestartGroup.updateRememberedValue(searchScreenKt$SearchScreen$3$1);
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) searchScreenKt$SearchScreen$3$1, startRestartGroup, 6);
                Integer valueOf2 = Integer.valueOf(SearchScreen$lambda$2(state22).getCountSearch());
                changed3 = startRestartGroup.changed(state22) | startRestartGroup.changed(lazyListState22);
                rememberedValue7 = startRestartGroup.rememberedValue();
                if (!changed3) {
                }
                rememberedValue7 = new SearchScreenKt$SearchScreen$4$1(lazyListState22, state22, continuation);
                startRestartGroup.updateRememberedValue(rememberedValue7);
                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 0);
                changedInstance = startRestartGroup.changedInstance(coroutineScope2) | startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(dataStoreManager) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changed(state22) | startRestartGroup.changed(lazyListState22);
                rememberedValue8 = startRestartGroup.rememberedValue();
                if (changedInstance) {
                }
                listProductViewModel5 = listProductViewModel4;
                softwareKeyboardController2 = softwareKeyboardController;
                z5 = true;
                final CoroutineScope coroutineScope32 = coroutineScope2;
                composer3 = startRestartGroup;
                rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchScreen$lambda$17$lambda$16;
                        SearchScreen$lambda$17$lambda$16 = SearchScreenKt.SearchScreen$lambda$17$lambda$16(CoroutineScope.this, listProductViewModel5, navigationViewModel, mutableState32, dataStoreManager, mutableState4, state22, lazyListState22);
                        return SearchScreen$lambda$17$lambda$16;
                    }
                };
                composer3.updateRememberedValue(rememberedValue8);
                final ListProductViewModel listProductViewModel62 = listProductViewModel5;
                final SoftwareKeyboardController softwareKeyboardController32 = softwareKeyboardController2;
                final CoroutineScope coroutineScope42 = coroutineScope2;
                final FocusRequester focusRequester42 = focusRequester3;
                composer2 = composer3;
                ScreenContainerKt.ScreenContainer(modifier, z4, false, (Function0) rememberedValue8, ComposableLambdaKt.rememberComposableLambda(-1758675114, z5, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit SearchScreen$lambda$42;
                        SearchScreen$lambda$42 = SearchScreenKt.SearchScreen$lambda$42(State.this, listProductViewModel62, navigationViewModel, softwareKeyboardController32, focusManager2, coroutineScope42, dataStoreManager, lazyListState22, navigateProduct, navController, focusRequester42, mutableState22, mutableState4, mutableState32, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return SearchScreen$lambda$42;
                    }
                }, composer3, 54), composer3, (i7 & 14) | 24576 | ((i7 >> 6) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                listProductViewModel2 = listProductViewModel5;
                z3 = z4;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                z3 = z2;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SearchScreen$lambda$43;
                        SearchScreen$lambda$43 = SearchScreenKt.SearchScreen$lambda$43(Modifier.this, navigationViewModel, listProductViewModel2, z3, navController, dataStoreManager, navigateProduct, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return SearchScreen$lambda$43;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SearchScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SearchScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SearchScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SearchScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$17$lambda$16(CoroutineScope coroutineScope, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, DataStoreManager dataStoreManager, MutableState mutableState2, State state, LazyListState lazyListState) {
        if (SearchScreen$lambda$10(mutableState)) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SearchScreenKt$SearchScreen$5$1$1(listProductViewModel, dataStoreManager, null), 3, null);
        } else {
            listProductViewModel.getProductsSearch(navigationViewModel, SearchScreen$lambda$5(mutableState2), SearchScreen$lambda$2(state).getLastSearchQuery(), Util.INSTANCE.formatQuerySearch(SearchScreen$lambda$2(state).getLastSearchQuery()), true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SearchScreenKt$SearchScreen$5$1$2(lazyListState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42(final State state, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final SoftwareKeyboardController softwareKeyboardController, final FocusManager focusManager, final CoroutineScope coroutineScope, final DataStoreManager dataStoreManager, LazyListState lazyListState, final Function3 function3, final NavHostController navHostController, FocusRequester focusRequester, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Composer composer2;
        String str;
        float f;
        int i3;
        Object obj;
        int i4;
        DataStoreManager dataStoreManager2;
        int i5;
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
                ComposerKt.traceEventStart(-1758675114, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.SearchScreen.<anonymous> (SearchScreen.kt:107)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            boolean changedInstance = composer.changedInstance(navHostController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchScreen$lambda$42$lambda$26$lambda$19$lambda$18;
                        SearchScreen$lambda$42$lambda$26$lambda$19$lambda$18 = SearchScreenKt.SearchScreen$lambda$42$lambda$26$lambda$19$lambda$18(NavHostController.this);
                        return SearchScreen$lambda$42$lambda$26$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8432ButtonBack3IgeMak(null, m8373getBlackPrimary0d7_KjU, (Function0) rememberedValue, composer, 48, 1);
            String SearchScreen$lambda$7 = SearchScreen$lambda$7(mutableState);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit SearchScreen$lambda$42$lambda$26$lambda$21$lambda$20;
                        SearchScreen$lambda$42$lambda$26$lambda$21$lambda$20 = SearchScreenKt.SearchScreen$lambda$42$lambda$26$lambda$21$lambda$20(MutableState.this, (String) obj2);
                        return SearchScreen$lambda$42$lambda$26$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            boolean changedInstance2 = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(coroutineScope) | composer.changedInstance(dataStoreManager) | composer.changed(softwareKeyboardController) | composer.changedInstance(focusManager);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchScreen$lambda$42$lambda$26$lambda$23$lambda$22;
                        SearchScreen$lambda$42$lambda$26$lambda$23$lambda$22 = SearchScreenKt.SearchScreen$lambda$42$lambda$26$lambda$23$lambda$22(ListProductViewModel.this, navigationViewModel, coroutineScope, softwareKeyboardController, focusManager, mutableState, mutableState2, dataStoreManager, mutableState3);
                        return SearchScreen$lambda$42$lambda$26$lambda$23$lambda$22;
                    }
                };
                composer2.updateRememberedValue(function0);
                rememberedValue3 = function0;
            } else {
                composer2 = composer;
                str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
            }
            Function0 function02 = (Function0) rememberedValue3;
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit SearchScreen$lambda$42$lambda$26$lambda$25$lambda$24;
                        SearchScreen$lambda$42$lambda$26$lambda$25$lambda$24 = SearchScreenKt.SearchScreen$lambda$42$lambda$26$lambda$25$lambda$24(MutableState.this, ((Boolean) obj2).booleanValue());
                        return SearchScreen$lambda$42$lambda$26$lambda$25$lambda$24;
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            SearchBarKt.SearchBar(SearchScreen$lambda$7, function1, function02, focusRequester, (Function1) rememberedValue4, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 27696);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (SearchScreen$lambda$10(mutableState3)) {
                f = 0.0f;
                i3 = 1;
                obj = null;
                composer2.startReplaceGroup(1610998828);
            } else {
                composer2.startReplaceGroup(1617040697);
                f = 0.0f;
                i3 = 1;
                obj = null;
                float f2 = 8;
                Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f2), 0.0f, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1048paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                if (SearchScreen$lambda$2(state).getProductsSearch() == null) {
                    composer2.startReplaceGroup(1785462571);
                } else {
                    composer2.startReplaceGroup(1791639569);
                    TextKt.m2803Text4IGK_g(Strings.lb_resultados_de + SearchScreen$lambda$2(state).getLastSearchQuery(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                }
                composer.endReplaceGroup();
                if (SearchScreen$lambda$2(state).getProductsSearch() != null) {
                    List<ProductDTO> productsSearch = SearchScreen$lambda$2(state).getProductsSearch();
                    Intrinsics.checkNotNull(productsSearch);
                    i5 = productsSearch.size();
                } else {
                    i5 = 0;
                }
                TextKt.m2803Text4IGK_g(Strings.lb_coincidencias + i5, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 130544);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            if (SearchScreen$lambda$10(mutableState3)) {
                composer2.startReplaceGroup(2130397144);
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i3, obj), 1.0f, false, 2, null);
                Composer composer3 = composer2;
                boolean changed = composer2.changed(state) | composer2.changedInstance(listProductViewModel) | composer2.changedInstance(navigationViewModel) | composer2.changed(softwareKeyboardController) | composer2.changedInstance(focusManager) | composer3.changedInstance(coroutineScope) | composer3.changedInstance(dataStoreManager);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    composer2 = composer3;
                    dataStoreManager2 = dataStoreManager;
                    Function1 function12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit SearchScreen$lambda$42$lambda$34$lambda$33;
                            SearchScreen$lambda$42$lambda$34$lambda$33 = SearchScreenKt.SearchScreen$lambda$42$lambda$34$lambda$33(State.this, listProductViewModel, navigationViewModel, softwareKeyboardController, focusManager, coroutineScope, dataStoreManager, mutableState2, mutableState, mutableState3, (LazyListScope) obj2);
                            return SearchScreen$lambda$42$lambda$34$lambda$33;
                        }
                    };
                    composer2.updateRememberedValue(function12);
                    rememberedValue5 = function12;
                } else {
                    dataStoreManager2 = dataStoreManager;
                    composer2 = composer3;
                }
                LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue5, composer, 0, 510);
                boolean changedInstance3 = composer2.changedInstance(listProductViewModel) | composer2.changedInstance(dataStoreManager2);
                SearchScreenKt$SearchScreen$6$4$1 rememberedValue6 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new SearchScreenKt$SearchScreen$6$4$1(listProductViewModel, dataStoreManager2, null);
                    composer2.updateRememberedValue(rememberedValue6);
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, (Function2) rememberedValue6, 3, null);
                composer.endReplaceGroup();
                i4 = 1610998828;
            } else {
                i4 = 1610998828;
                composer2.startReplaceGroup(1610998828);
                composer.endReplaceGroup();
            }
            if (SearchScreen$lambda$2(state).getEmptyMessage() == null || SearchScreen$lambda$10(mutableState3)) {
                composer2.startReplaceGroup(i4);
            } else {
                composer2.startReplaceGroup(1618946980);
                String emptyMessage = SearchScreen$lambda$2(state).getEmptyMessage();
                Intrinsics.checkNotNull(emptyMessage);
                ComponentsKt.EmptyScreenMessage(emptyMessage, SearchKt.getSearch(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
            }
            composer.endReplaceGroup();
            if (!SearchScreen$lambda$2(state).getProgressBar()) {
                composer2.startReplaceGroup(i4);
            } else {
                composer2.startReplaceGroup(1619111435);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer2, 0), 0, 0, composer, 6, 12);
            }
            composer.endReplaceGroup();
            if (SearchScreen$lambda$2(state).getProductsSearch() == null || SearchScreen$lambda$2(state).getProgressBar() || SearchScreen$lambda$10(mutableState3) || SearchScreen$lambda$2(state).getEmptyMessage() != null) {
                composer2.startReplaceGroup(i4);
            } else {
                composer2.startReplaceGroup(1619349329);
                List<ProductDTO> productsSearch2 = SearchScreen$lambda$2(state).getProductsSearch();
                Intrinsics.checkNotNull(productsSearch2);
                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
                boolean changedInstance4 = composer2.changedInstance(listProductViewModel) | composer2.changedInstance(navigationViewModel);
                Object rememberedValue7 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit SearchScreen$lambda$42$lambda$37$lambda$36;
                            SearchScreen$lambda$42$lambda$37$lambda$36 = SearchScreenKt.SearchScreen$lambda$42$lambda$37$lambda$36(ListProductViewModel.this, navigationViewModel, mutableState2, (ProductDTO) obj2);
                            return SearchScreen$lambda$42$lambda$37$lambda$36;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue7);
                }
                Function1 function13 = (Function1) rememberedValue7;
                Object rememberedValue8 = composer.rememberedValue();
                if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit SearchScreen$lambda$42$lambda$39$lambda$38;
                            SearchScreen$lambda$42$lambda$39$lambda$38 = SearchScreenKt.SearchScreen$lambda$42$lambda$39$lambda$38((ProductDTO) obj2);
                            return SearchScreen$lambda$42$lambda$39$lambda$38;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue8);
                }
                Function1 function14 = (Function1) rememberedValue8;
                boolean changed2 = composer2.changed(function3);
                Object rememberedValue9 = composer.rememberedValue();
                if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit SearchScreen$lambda$42$lambda$41$lambda$40;
                            SearchScreen$lambda$42$lambda$41$lambda$40 = SearchScreenKt.SearchScreen$lambda$42$lambda$41$lambda$40(Function3.this, (String) obj2, (String) obj3, (String) obj4);
                            return SearchScreen$lambda$42$lambda$41$lambda$40;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue9);
                }
                ListProductsKt.ProductsSimple(lazyListState, productsSearch2, m553backgroundbw27NRU$default, function13, function14, false, (Function3) rememberedValue9, composer, 24576, 32);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$26$lambda$19$lambda$18(NavHostController navHostController) {
        if (navHostController.getPreviousBackStackEntry() != null) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$26$lambda$21$lambda$20(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$26$lambda$23$lambda$22(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, CoroutineScope coroutineScope, SoftwareKeyboardController softwareKeyboardController, FocusManager focusManager, MutableState mutableState, MutableState mutableState2, DataStoreManager dataStoreManager, MutableState mutableState3) {
        if (SearchScreen$lambda$7(mutableState).length() > 0) {
            listProductViewModel.getProductsSearch(navigationViewModel, SearchScreen$lambda$5(mutableState2), SearchScreen$lambda$7(mutableState), Util.INSTANCE.formatQuerySearch(SearchScreen$lambda$7(mutableState)), true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SearchScreenKt$SearchScreen$6$1$3$1$1(listProductViewModel, dataStoreManager, mutableState, null), 3, null);
            if (softwareKeyboardController != null) {
                softwareKeyboardController.hide();
            }
            FocusManager.clearFocus$default(focusManager, false, 1, null);
            SearchScreen$lambda$11(mutableState3, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$26$lambda$25$lambda$24(MutableState mutableState, boolean z) {
        SearchScreen$lambda$11(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$34$lambda$33(final State state, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final SoftwareKeyboardController softwareKeyboardController, final FocusManager focusManager, final CoroutineScope coroutineScope, final DataStoreManager dataStoreManager, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, SearchScreen$lambda$2(state).getHistorySearch().size(), null, null, ComposableLambdaKt.composableLambdaInstance(-1014840218, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32;
                SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32 = SearchScreenKt.SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32(ListProductViewModel.this, navigationViewModel, softwareKeyboardController, focusManager, coroutineScope, dataStoreManager, state, mutableState, mutableState2, mutableState3, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32(final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final SoftwareKeyboardController softwareKeyboardController, final FocusManager focusManager, final CoroutineScope coroutineScope, final DataStoreManager dataStoreManager, State state, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1014840218, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:159)");
            }
            final String str = SearchScreen$lambda$2(state).getHistorySearch().get(i);
            boolean changedInstance = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(str) | composer.changed(softwareKeyboardController) | composer.changedInstance(focusManager);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$29$lambda$28;
                        SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$29$lambda$28 = SearchScreenKt.SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$29$lambda$28(ListProductViewModel.this, navigationViewModel, str, softwareKeyboardController, focusManager, mutableState, mutableState2, mutableState3);
                        return SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$29$lambda$28;
                    }
                };
                composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            Function0 function0 = (Function0) rememberedValue;
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(listProductViewModel) | composer.changedInstance(dataStoreManager) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                        SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30 = SearchScreenKt.SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(CoroutineScope.this, listProductViewModel, dataStoreManager, str);
                        return SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.SearchHistoryItem(function0, str, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$29$lambda$28(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, String str, SoftwareKeyboardController softwareKeyboardController, FocusManager focusManager, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        listProductViewModel.getProductsSearch(navigationViewModel, SearchScreen$lambda$5(mutableState), str, Util.INSTANCE.formatQuerySearch(str), true);
        mutableState2.setValue("");
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        SearchScreen$lambda$11(mutableState3, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(CoroutineScope coroutineScope, ListProductViewModel listProductViewModel, DataStoreManager dataStoreManager, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SearchScreenKt$SearchScreen$6$3$1$1$2$1$1(listProductViewModel, dataStoreManager, str, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$37$lambda$36(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        if (producto.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, producto.getLlave(), SearchScreen$lambda$5(mutableState));
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(SearchScreen$lambda$5(mutableState), producto.getLlave(), producto.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$39$lambda$38(ProductDTO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$42$lambda$41$lambda$40(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState SearchScreen$lambda$2(State<LisProductState> state) {
        return state.getValue();
    }
}
