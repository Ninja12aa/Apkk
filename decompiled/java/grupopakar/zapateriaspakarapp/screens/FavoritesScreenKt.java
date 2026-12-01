package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavHostController;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FavoritesScreen.kt */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0096\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r28\u0010\u000e\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u000f2K\u0010\u0015\u001aG\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u00162<\u0010\u001b\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170\u001c¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!H\u0007¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"FavoritesScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateStores", "Lkotlin/Function2;", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "Lkotlin/ParameterName;", "name", "bag", "showAddBag", "navigateProduct", "Lkotlin/Function3;", "", "shot", "key", "code", "navigateShots", "", "shots", "", "page", "navigateBag", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "user"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FavoritesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$24(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, Function2 function2, Function3 function3, Function2 function22, Function0 function0, int i, int i2, Composer composer, int i3) {
        FavoritesScreen(navigationViewModel, userViewModel, z, navHostController, modifier, dataStoreManager, function2, function3, function22, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel FavoritesScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FavoritesScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, final NavHostController navController, Modifier modifier, final DataStoreManager dataStoreManager, final Function2<? super BagDTO, ? super Boolean, Unit> navigateStores, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, final Function2<? super List<String>, ? super Integer, Unit> navigateShots, final Function0<Unit> navigateBag, Composer composer, final int i, final int i2) {
        int i3;
        UserViewModel userViewModel2;
        boolean z2;
        int i4;
        Composer composer2;
        final UserViewModel userViewModel3;
        final boolean z3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier3;
        CreationExtras.Empty empty;
        Object rememberedValue;
        boolean changedInstance;
        FavoritesScreenKt$FavoritesScreen$2$1 rememberedValue2;
        boolean changedInstance2;
        Object rememberedValue3;
        int i5;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateStores, "navigateStores");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Intrinsics.checkNotNullParameter(navigateShots, "navigateShots");
        Intrinsics.checkNotNullParameter(navigateBag, "navigateBag");
        Composer startRestartGroup = composer.startRestartGroup(179598716);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i5 = 32;
                    i3 |= i5;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i5 = 16;
            i3 |= i5;
        } else {
            userViewModel2 = userViewModel;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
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
            } else if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changed(modifier) ? 16384 : 8192;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i3 |= startRestartGroup.changedInstance(dataStoreManager) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateStores) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateProduct) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateShots) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateBag) ? 536870912 : 268435456;
                }
                if (startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                        if ((i2 & 2) != 0) {
                            Object rememberedValue4 = startRestartGroup.rememberedValue();
                            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        UserViewModel FavoritesScreen$lambda$1$lambda$0;
                                        FavoritesScreen$lambda$1$lambda$0 = FavoritesScreenKt.FavoritesScreen$lambda$1$lambda$0((CreationExtras) obj);
                                        return FavoritesScreen$lambda$1$lambda$0;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            }
                            Function1 function1 = (Function1) rememberedValue4;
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
                            i3 &= -113;
                            userViewModel2 = (UserViewModel) viewModel;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            int i7 = i3;
                            final UserViewModel userViewModel4 = userViewModel2;
                            boolean z4 = z2;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(179598716, i7, -1, "com.grupopakar.zapateriaspakarapp.screens.FavoritesScreen (FavoritesScreen.kt:44)");
                            }
                            final State collectAsState = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, startRestartGroup, 0, 1);
                            final LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                String idUser = UserModel.INSTANCE.getIdUser();
                                if (idUser.length() == 0) {
                                    idUser = UserModel.INSTANCE.getToken();
                                }
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            final MutableState mutableState = (MutableState) rememberedValue;
                            String FavoritesScreen$lambda$5 = FavoritesScreen$lambda$5(mutableState);
                            changedInstance = startRestartGroup.changedInstance(userViewModel4);
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (!changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new FavoritesScreenKt$FavoritesScreen$2$1(userViewModel4, mutableState, null);
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            EffectsKt.LaunchedEffect(FavoritesScreen$lambda$5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                            changedInstance2 = startRestartGroup.changedInstance(userViewModel4);
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (!changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit FavoritesScreen$lambda$8$lambda$7;
                                        FavoritesScreen$lambda$8$lambda$7 = FavoritesScreenKt.FavoritesScreen$lambda$8$lambda$7(UserViewModel.this, mutableState);
                                        return FavoritesScreen$lambda$8$lambda$7;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            Function0 function0 = (Function0) rememberedValue3;
                            final Modifier modifier4 = modifier3;
                            composer2 = startRestartGroup;
                            ScreenContainerKt.ScreenContainer(modifier3, z4, false, function0, ComposableLambdaKt.rememberComposableLambda(2115180038, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit FavoritesScreen$lambda$23;
                                    FavoritesScreen$lambda$23 = FavoritesScreenKt.FavoritesScreen$lambda$23(Modifier.this, collectAsState, rememberLazyListState, userViewModel4, navigationViewModel, navController, dataStoreManager, navigateStores, navigateShots, navigateBag, navigateProduct, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return FavoritesScreen$lambda$23;
                                }
                            }, composer2, 54), composer2, ((i7 >> 12) & 14) | 24576 | ((i7 >> 3) & 112), 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            userViewModel3 = userViewModel4;
                            z3 = z4;
                            modifier2 = modifier3;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                    }
                    modifier3 = modifier;
                    int i72 = i3;
                    final UserViewModel userViewModel42 = userViewModel2;
                    boolean z42 = z2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    final State collectAsState2 = SnapshotStateKt.collectAsState(userViewModel42.getState(), null, startRestartGroup, 0, 1);
                    final LazyListState rememberLazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState2 = (MutableState) rememberedValue;
                    String FavoritesScreen$lambda$52 = FavoritesScreen$lambda$5(mutableState2);
                    changedInstance = startRestartGroup.changedInstance(userViewModel42);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changedInstance) {
                    }
                    rememberedValue2 = new FavoritesScreenKt$FavoritesScreen$2$1(userViewModel42, mutableState2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                    EffectsKt.LaunchedEffect(FavoritesScreen$lambda$52, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                    changedInstance2 = startRestartGroup.changedInstance(userViewModel42);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (!changedInstance2) {
                    }
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FavoritesScreen$lambda$8$lambda$7;
                            FavoritesScreen$lambda$8$lambda$7 = FavoritesScreenKt.FavoritesScreen$lambda$8$lambda$7(UserViewModel.this, mutableState2);
                            return FavoritesScreen$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                    Function0 function02 = (Function0) rememberedValue3;
                    final Modifier modifier42 = modifier3;
                    composer2 = startRestartGroup;
                    ScreenContainerKt.ScreenContainer(modifier3, z42, false, function02, ComposableLambdaKt.rememberComposableLambda(2115180038, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit FavoritesScreen$lambda$23;
                            FavoritesScreen$lambda$23 = FavoritesScreenKt.FavoritesScreen$lambda$23(Modifier.this, collectAsState2, rememberLazyListState2, userViewModel42, navigationViewModel, navController, dataStoreManager, navigateStores, navigateShots, navigateBag, navigateProduct, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return FavoritesScreen$lambda$23;
                        }
                    }, composer2, 54), composer2, ((i72 >> 12) & 14) | 24576 | ((i72 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    userViewModel3 = userViewModel42;
                    z3 = z42;
                    modifier2 = modifier3;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    userViewModel3 = userViewModel2;
                    z3 = z2;
                    modifier2 = modifier;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit FavoritesScreen$lambda$24;
                            FavoritesScreen$lambda$24 = FavoritesScreenKt.FavoritesScreen$lambda$24(NavigationViewModel.this, userViewModel3, z3, navController, modifier2, dataStoreManager, navigateStores, navigateProduct, navigateShots, navigateBag, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return FavoritesScreen$lambda$24;
                        }
                    });
                    return;
                }
                return;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FavoritesScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$8$lambda$7(UserViewModel userViewModel, MutableState mutableState) {
        userViewModel.getFavorites(FavoritesScreen$lambda$5(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c2  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit FavoritesScreen$lambda$23(Modifier modifier, State state, LazyListState lazyListState, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final NavHostController navHostController, final DataStoreManager dataStoreManager, final Function2 function2, final Function2 function22, final Function0 function0, final Function3 function3, final MutableState mutableState, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        int i3;
        ?? r13;
        Composer composer2;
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
                ComposerKt.traceEventStart(2115180038, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.FavoritesScreen.<anonymous> (FavoritesScreen.kt:58)");
            }
            if (!FavoritesScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(1860737212);
            } else {
                composer.startReplaceGroup(1863346203);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 0, 0, composer, 6, 12);
            }
            composer.endReplaceGroup();
            List<ProductDTO> favorites = FavoritesScreen$lambda$2(state).getFavorites();
            if (favorites == null || !favorites.isEmpty() || FavoritesScreen$lambda$2(state).getProgressBar()) {
                i3 = 1860737212;
                r13 = 0;
                composer2 = composer;
                composer2.startReplaceGroup(1860737212);
            } else {
                composer.startReplaceGroup(1863512580);
                i3 = 1860737212;
                r13 = 0;
                composer2 = composer;
                ComponentsKt.EmptyScreenMessage(Strings.mensaje_empty_favoritos, FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, modifier, 1.0f, false, 2, null), composer2, 6);
            }
            composer.endReplaceGroup();
            String errorScreen = FavoritesScreen$lambda$2(state).getErrorScreen();
            if (errorScreen == null || errorScreen.length() <= 0 || FavoritesScreen$lambda$2(state).getProgressBar()) {
                composer2.startReplaceGroup(i3);
            } else {
                composer2.startReplaceGroup(1863705617);
                String errorScreen2 = FavoritesScreen$lambda$2(state).getErrorScreen();
                Intrinsics.checkNotNull(errorScreen2);
                ComponentsKt.EmptyScreenMessage(errorScreen2, WarningKt.getWarning(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, modifier, 1.0f, false, 2, null), composer2, (int) r13);
            }
            composer.endReplaceGroup();
            if (FavoritesScreen$lambda$2(state).getFavorites() != null) {
                List<ProductDTO> favorites2 = FavoritesScreen$lambda$2(state).getFavorites();
                Intrinsics.checkNotNull(favorites2);
                if (!favorites2.isEmpty() && !FavoritesScreen$lambda$2(state).getProgressBar()) {
                    composer2.startReplaceGroup(1863972682);
                    Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r13);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, r13);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, weight$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer2.createNode(constructor);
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
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    List<ProductDTO> favorites3 = FavoritesScreen$lambda$2(state).getFavorites();
                    Intrinsics.checkNotNull(favorites3);
                    boolean changedInstance = composer2.changedInstance(userViewModel) | composer2.changedInstance(navigationViewModel);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit FavoritesScreen$lambda$23$lambda$22$lambda$10$lambda$9;
                                FavoritesScreen$lambda$23$lambda$22$lambda$10$lambda$9 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$10$lambda$9(UserViewModel.this, navigationViewModel, mutableState, (ProductDTO) obj);
                                return FavoritesScreen$lambda$23$lambda$22$lambda$10$lambda$9;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    boolean changedInstance2 = composer2.changedInstance(navigationViewModel) | composer2.changedInstance(navHostController) | composer2.changedInstance(dataStoreManager) | composer2.changed(function2) | composer2.changed(function22) | composer2.changed(function0);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18;
                                FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18(NavigationViewModel.this, navHostController, dataStoreManager, function2, function22, function0, mutableState, (ProductDTO) obj);
                                return FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    Function1 function12 = (Function1) rememberedValue2;
                    boolean changed = composer2.changed(function3);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit FavoritesScreen$lambda$23$lambda$22$lambda$21$lambda$20;
                                FavoritesScreen$lambda$23$lambda$22$lambda$21$lambda$20 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$21$lambda$20(Function3.this, (String) obj, (String) obj2, (String) obj3);
                                return FavoritesScreen$lambda$23$lambda$22$lambda$21$lambda$20;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ListProductsKt.ProductsSimple(lazyListState, favorites3, null, function1, function12, true, (Function3) rememberedValue3, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            composer2.startReplaceGroup(i3);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$10$lambda$9(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        if (producto.getEsFavorito()) {
            userViewModel.delFavorite(navigationViewModel, producto.getLlave(), FavoritesScreen$lambda$5(mutableState));
        } else {
            userViewModel.addFavorite(navigationViewModel, new FavoriteDTO(FavoritesScreen$lambda$5(mutableState), producto.getLlave(), producto.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18(final NavigationViewModel navigationViewModel, final NavHostController navHostController, final DataStoreManager dataStoreManager, final Function2 function2, final Function2 function22, final Function0 function0, final MutableState mutableState, final ProductDTO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(758272899, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17;
                FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17(NavigationViewModel.this, navHostController, item, dataStoreManager, function2, function22, function0, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17(final NavigationViewModel navigationViewModel, NavHostController navHostController, ProductDTO productDTO, DataStoreManager dataStoreManager, final Function2 function2, final Function2 function22, final Function0 function0, MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(758272899, i, -1, "com.grupopakar.zapateriaspakarapp.screens.FavoritesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FavoritesScreen.kt:89)");
            }
            String url = productDTO.getUrl();
            String llave = productDTO.getLlave();
            String codigo = productDTO.getCodigo();
            String FavoritesScreen$lambda$5 = FavoritesScreen$lambda$5(mutableState);
            boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(function2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$12$lambda$11;
                        FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$12$lambda$11 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$12$lambda$11(NavigationViewModel.this, function2, (BagDTO) obj, ((Boolean) obj2).booleanValue());
                        return FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function23 = (Function2) rememberedValue;
            boolean changedInstance2 = composer.changedInstance(navigationViewModel) | composer.changed(function22);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13;
                        FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13(NavigationViewModel.this, function22, (List) obj, ((Integer) obj2).intValue());
                        return FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function2 function24 = (Function2) rememberedValue2;
            boolean changedInstance3 = composer.changedInstance(navigationViewModel) | composer.changed(function0);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                        FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 = FavoritesScreenKt.FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavigationViewModel.this, function0);
                        return FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ProductDialogKt.ProductDialog(navigationViewModel, null, null, null, navHostController, url, llave, codigo, dataStoreManager, FavoritesScreen$lambda$5, function23, function24, (Function0) rememberedValue3, composer, 0, 0, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$12$lambda$11(NavigationViewModel navigationViewModel, Function2 function2, BagDTO bagDTO, boolean z) {
        navigationViewModel.hideBottomSheet();
        function2.invoke(bagDTO, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13(NavigationViewModel navigationViewModel, Function2 function2, List shots, int i) {
        Intrinsics.checkNotNullParameter(shots, "shots");
        navigationViewModel.hideBottomSheet();
        function2.invoke(shots, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavigationViewModel navigationViewModel, Function0 function0) {
        navigationViewModel.hideBottomSheet();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FavoritesScreen$lambda$23$lambda$22$lambda$21$lambda$20(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    private static final UserState FavoritesScreen$lambda$2(State<UserState> state) {
        return state.getValue();
    }
}
