package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ProductItemKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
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
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: BagScreen.kt */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a±\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000f2K\u0010\u0014\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u00152K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u001f¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"BagScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateAddressSelect", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "idOrder", "navigatePaymentMethod", "Lkotlin/Function3;", "idStore", "typeSend", "navigateProduct", "shot", "key", "code", "navigateLogin", "Lkotlin/Function0;", "navigatePurchaseDetail", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;ZLandroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "pagar", "user"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BagScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$33(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, Function1 function1, Function3 function3, Function3 function32, Function0 function0, Function1 function12, int i, int i2, int i3, Composer composer, int i4) {
        BagScreen(navigationViewModel, bagViewModel, z, navHostController, modifier, dataStoreManager, function1, function3, function32, function0, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel BagScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0148  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BagScreen(final NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, final NavHostController navController, Modifier modifier, final DataStoreManager dataStoreManager, final Function1<? super String, Unit> navigateAddressSelect, final Function3<? super String, ? super String, ? super String, Unit> navigatePaymentMethod, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, final Function0<Unit> navigateLogin, final Function1<? super String, Unit> navigatePurchaseDetail, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Composer composer2;
        final BagViewModel bagViewModel2;
        final boolean z2;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        BagViewModel bagViewModel3;
        Modifier modifier3;
        int i7;
        BagViewModel bagViewModel4;
        boolean z3;
        CreationExtras.Empty empty;
        boolean z4;
        List<BagDTO> list;
        MutableState mutableState;
        State state;
        Boolean bool;
        int i8;
        final BagViewModel bagViewModel5;
        ?? r10;
        Composer composer3;
        final MutableState mutableState2;
        int i9;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Intrinsics.checkNotNullParameter(navigateLogin, "navigateLogin");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Composer startRestartGroup = composer.startRestartGroup(-1199897042);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i9 = 32;
                i4 |= i9;
            }
            i9 = 16;
            i4 |= i9;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= startRestartGroup.changed(z) ? 256 : 128;
            if ((i & 3072) == 0) {
                i4 |= startRestartGroup.changedInstance(navController) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= startRestartGroup.changed(modifier) ? 16384 : 8192;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= startRestartGroup.changedInstance(dataStoreManager) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateAddressSelect) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigatePaymentMethod) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateProduct) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateLogin) ? 536870912 : 268435456;
                }
                if ((i2 & 6) == 0) {
                    i6 = i2 | (startRestartGroup.changedInstance(navigatePurchaseDetail) ? 4 : 2);
                } else {
                    i6 = i2;
                }
                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i6 & 3) != 2, i4 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        bagViewModel4 = bagViewModel;
                        z3 = z;
                        modifier3 = modifier;
                        i7 = i4;
                    } else {
                        if ((i3 & 2) != 0) {
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        BagViewModel BagScreen$lambda$1$lambda$0;
                                        BagScreen$lambda$1$lambda$0 = BagScreenKt.BagScreen$lambda$1$lambda$0((CreationExtras) obj);
                                        return BagScreen$lambda$1$lambda$0;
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
                            bagViewModel3 = (BagViewModel) viewModel;
                            i4 &= -113;
                        } else {
                            bagViewModel3 = bagViewModel;
                        }
                        boolean z5 = i10 != 0 ? true : z;
                        modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier;
                        i7 = i4;
                        bagViewModel4 = bagViewModel3;
                        z3 = z5;
                    }
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1199897042, i7, i6, "com.grupopakar.zapateriaspakarapp.screens.BagScreen (BagScreen.kt:48)");
                    }
                    State collectAsState = SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        z4 = false;
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    } else {
                        z4 = false;
                    }
                    final MutableState mutableState3 = (MutableState) rememberedValue3;
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        String idUser = UserModel.INSTANCE.getIdUser();
                        if (idUser.length() == 0) {
                            idUser = UserModel.INSTANCE.getToken();
                        }
                        rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    MutableState mutableState4 = (MutableState) rememberedValue4;
                    final Screen rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i7 >> 9) & 14) | 48);
                    List<BagDTO> bagProducts = BagScreen$lambda$2(collectAsState).getBagProducts();
                    Boolean valueOf = Boolean.valueOf(BagScreen$lambda$4(mutableState3));
                    boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(dataStoreManager) | ((i7 & 3670016) == 1048576 ? true : z4) | ((29360128 & i7) == 8388608 ? true : z4) | startRestartGroup.changedInstance(bagViewModel4);
                    BagScreenKt$BagScreen$2$1 rememberedValue5 = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        list = bagProducts;
                        mutableState = mutableState4;
                        state = collectAsState;
                        bool = valueOf;
                        i8 = i7;
                        bagViewModel5 = bagViewModel4;
                        r10 = z4;
                        rememberedValue5 = new BagScreenKt$BagScreen$2$1(dataStoreManager, navigateAddressSelect, navigatePaymentMethod, bagViewModel4, state, mutableState3, mutableState, null);
                        composer3 = startRestartGroup;
                        composer3.updateRememberedValue(rememberedValue5);
                    } else {
                        bool = valueOf;
                        list = bagProducts;
                        mutableState = mutableState4;
                        state = collectAsState;
                        i8 = i7;
                        bagViewModel5 = bagViewModel4;
                        r10 = z4;
                        composer3 = startRestartGroup;
                    }
                    EffectsKt.LaunchedEffect(list, bool, (Function2) rememberedValue5, composer3, r10);
                    boolean changedInstance = composer3.changedInstance(bagViewModel5);
                    Object rememberedValue6 = composer3.rememberedValue();
                    if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState;
                        rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit BagScreen$lambda$11$lambda$10;
                                BagScreen$lambda$11$lambda$10 = BagScreenKt.BagScreen$lambda$11$lambda$10(BagViewModel.this, mutableState2);
                                return BagScreen$lambda$11$lambda$10;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue6);
                    } else {
                        mutableState2 = mutableState;
                    }
                    final BagViewModel bagViewModel6 = bagViewModel5;
                    BagViewModel bagViewModel7 = bagViewModel5;
                    composer2 = composer3;
                    final State state2 = state;
                    ScreenContainerKt.ScreenContainer(modifier3, z3, false, (Function0) rememberedValue6, ComposableLambdaKt.rememberComposableLambda(-629063196, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit BagScreen$lambda$32;
                            BagScreen$lambda$32 = BagScreenKt.BagScreen$lambda$32(DataStoreManager.this, navigateLogin, navigateProduct, bagViewModel6, navigationViewModel, coroutineScope, rememberCurrentScreen, state2, navigatePurchaseDetail, mutableState2, mutableState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return BagScreen$lambda$32;
                        }
                    }, composer2, 54), composer2, ((i8 >> 12) & 14) | 24576 | ((i8 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z2 = z3;
                    modifier2 = modifier3;
                    bagViewModel2 = bagViewModel7;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    bagViewModel2 = bagViewModel;
                    z2 = z;
                    modifier2 = modifier;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit BagScreen$lambda$33;
                            BagScreen$lambda$33 = BagScreenKt.BagScreen$lambda$33(NavigationViewModel.this, bagViewModel2, z2, navController, modifier2, dataStoreManager, navigateAddressSelect, navigatePaymentMethod, navigateProduct, navigateLogin, navigatePurchaseDetail, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return BagScreen$lambda$33;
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
            if ((i2 & 6) == 0) {
            }
            if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i6 & 3) != 2, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        if ((i & 3072) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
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
        if ((i2 & 6) == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i6 & 3) != 2, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BagScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BagScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BagScreen$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$11$lambda$10(BagViewModel bagViewModel, MutableState mutableState) {
        bagViewModel.showBag(BagScreen$lambda$8(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32(final DataStoreManager dataStoreManager, final Function0 function0, final Function3 function3, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final CoroutineScope coroutineScope, Screen screen, State state, Function1 function1, final MutableState mutableState, final MutableState mutableState2, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        Composer composer2;
        Continuation continuation;
        Composer composer3;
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
                ComposerKt.traceEventStart(-629063196, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.BagScreen.<anonymous> (BagScreen.kt:94)");
            }
            if (!Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_tienda)) {
                composer.startReplaceGroup(-1484362242);
            } else {
                composer.startReplaceGroup(-1479295230);
                boolean changed = composer.changed(function0);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BagScreen$lambda$32$lambda$13$lambda$12;
                            BagScreen$lambda$32$lambda$13$lambda$12 = BagScreenKt.BagScreen$lambda$32$lambda$13$lambda$12(Function0.this);
                            return BagScreen$lambda$32$lambda$13$lambda$12;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function0 function02 = (Function0) rememberedValue;
                Object rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComponentsKt.LocationBar(dataStoreManager, function02, (Function0) rememberedValue2, composer, 384);
            }
            composer.endReplaceGroup();
            if (!BagScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1484362242);
            } else {
                composer.startReplaceGroup(-1479018896);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 130, 0, composer, 390, 8);
            }
            composer.endReplaceGroup();
            List<BagDTO> bagProducts = BagScreen$lambda$2(state).getBagProducts();
            if ((bagProducts != null && !bagProducts.isEmpty()) || BagScreen$lambda$2(state).getProgressBar()) {
                i3 = -1484362242;
                i4 = -1;
                composer2 = composer;
                composer2.startReplaceGroup(-1484362242);
            } else {
                composer.startReplaceGroup(-1478840894);
                i3 = -1484362242;
                i4 = -1;
                composer2 = composer;
                ComponentsKt.EmptyScreenMessage(Strings.lb_bolsa_vacia, Drawable0_commonMainKt.getIcon_bag(Res.drawable.INSTANCE), ColumnScope.weight$default(ScreenContainer, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), composer2, 6);
            }
            composer.endReplaceGroup();
            List<BagDTO> bagProducts2 = BagScreen$lambda$2(state).getBagProducts();
            if (bagProducts2 == null || bagProducts2.isEmpty() || BagScreen$lambda$2(state).getProgressBar()) {
                composer2.startReplaceGroup(i3);
            } else {
                composer2.startReplaceGroup(-1478496515);
                final List<BagDTO> bagProducts3 = BagScreen$lambda$2(state).getBagProducts();
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean changedInstance = composer2.changedInstance(bagProducts3) | composer2.changed(function3) | composer2.changedInstance(bagViewModel) | composer2.changedInstance(navigationViewModel);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    Function1 function12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit BagScreen$lambda$32$lambda$25$lambda$24;
                            BagScreen$lambda$32$lambda$25$lambda$24 = BagScreenKt.BagScreen$lambda$32$lambda$25$lambda$24(bagProducts3, function3, bagViewModel, navigationViewModel, mutableState, (LazyListScope) obj);
                            return BagScreen$lambda$32$lambda$25$lambda$24;
                        }
                    };
                    composer2.updateRememberedValue(function12);
                    rememberedValue3 = function12;
                }
                Composer composer4 = composer2;
                LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue3, composer, 0, 510);
                double totalBag = PurchaseModel.INSTANCE.getTotalBag();
                boolean changedInstance2 = composer4.changedInstance(coroutineScope) | composer4.changedInstance(bagViewModel) | composer4.changedInstance(navigationViewModel) | composer4.changedInstance(dataStoreManager);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    continuation = null;
                    composer3 = composer4;
                    Function0 function03 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BagScreen$lambda$32$lambda$27$lambda$26;
                            BagScreen$lambda$32$lambda$27$lambda$26 = BagScreenKt.BagScreen$lambda$32$lambda$27$lambda$26(CoroutineScope.this, bagViewModel, navigationViewModel, dataStoreManager, mutableState);
                            return BagScreen$lambda$32$lambda$27$lambda$26;
                        }
                    };
                    composer3.updateRememberedValue(function03);
                    rememberedValue4 = function03;
                } else {
                    continuation = null;
                    composer3 = composer4;
                }
                Function0 function04 = (Function0) rememberedValue4;
                boolean changed2 = composer3.changed(function0) | composer3.changedInstance(bagViewModel);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BagScreen$lambda$32$lambda$29$lambda$28;
                            BagScreen$lambda$32$lambda$29$lambda$28 = BagScreenKt.BagScreen$lambda$32$lambda$29$lambda$28(Function0.this, bagViewModel, mutableState, mutableState2);
                            return BagScreen$lambda$32$lambda$29$lambda$28;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue5);
                }
                Composer composer5 = composer3;
                ComponentsKt.TotalCard(totalBag, function04, (Function0) rememberedValue5, Modifier.INSTANCE, composer, 3072);
                boolean changed3 = composer5.changed(screen == null ? i4 : screen.ordinal()) | composer5.changedInstance(bagViewModel);
                BagScreenKt$BagScreen$4$6$1 rememberedValue6 = composer.rememberedValue();
                if (changed3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new BagScreenKt$BagScreen$4$6$1(screen, bagViewModel, continuation);
                    composer5.updateRememberedValue(rememberedValue6);
                }
                EffectsKt.LaunchedEffect(screen, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer5, 0);
                String validateStatusOrder = BagScreen$lambda$2(state).getValidateStatusOrder();
                boolean changed4 = composer5.changed(state) | composer5.changedInstance(dataStoreManager) | composer5.changed(function1) | composer5.changedInstance(bagViewModel);
                BagScreenKt$BagScreen$4$7$1 rememberedValue7 = composer.rememberedValue();
                if (changed4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new BagScreenKt$BagScreen$4$7$1(dataStoreManager, function1, bagViewModel, state, null);
                    composer5.updateRememberedValue(rememberedValue7);
                }
                EffectsKt.LaunchedEffect(validateStatusOrder, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, composer5, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$13$lambda$12(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$25$lambda$24(final List list, final Function3 function3, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        Intrinsics.checkNotNull(list);
        LazyListScope.items$default(LazyColumn, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(965439666, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23;
                BagScreen$lambda$32$lambda$25$lambda$24$lambda$23 = BagScreenKt.BagScreen$lambda$32$lambda$25$lambda$24$lambda$23(list, function3, bagViewModel, navigationViewModel, mutableState, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return BagScreen$lambda$32$lambda$25$lambda$24$lambda$23;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23(List list, final Function3 function3, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(965439666, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.BagScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BagScreen.kt:117)");
            }
            final BagDTO bagDTO = (BagDTO) list.get(i);
            boolean changed = composer.changed(function3);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$17$lambda$16;
                        BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$17$lambda$16 = BagScreenKt.BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$17$lambda$16(Function3.this, (String) obj, (String) obj2, (String) obj3);
                        return BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function3 function32 = (Function3) rememberedValue;
            boolean changedInstance = composer.changedInstance(bagDTO) | composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19;
                        BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19 = BagScreenKt.BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19(BagDTO.this, bagViewModel, navigationViewModel, mutableState, ((Integer) obj).intValue());
                        return BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            boolean changedInstance2 = composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
                        BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21 = BagScreenKt.BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(BagViewModel.this, navigationViewModel, mutableState, (String) obj, ((Integer) obj2).intValue());
                        return BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ProductItemKt.BolsaItem(bagDTO, function32, function1, (Function2) rememberedValue3, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$17$lambda$16(Function3 function3, String url, String llave, String codigo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        function3.invoke(url, llave, codigo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19(BagDTO bagDTO, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, int i) {
        String str;
        if (i > bagDTO.getCantidad()) {
            str = Strings.accion_add;
        } else {
            str = Strings.accion_del;
        }
        bagDTO.setCantidad(i);
        bagDTO.setOperador(str);
        Unit unit = Unit.INSTANCE;
        bagViewModel.updateItem(navigationViewModel, bagDTO, BagScreen$lambda$8(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(BagViewModel bagViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, String barcode, int i) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        if (i > 0) {
            bagViewModel.deleteProductBagStore(navigationViewModel, barcode, i, BagScreen$lambda$8(mutableState));
        } else {
            bagViewModel.deleteProductBag(navigationViewModel, barcode, BagScreen$lambda$8(mutableState));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$27$lambda$26(CoroutineScope coroutineScope, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BagScreenKt$BagScreen$4$4$1$1(bagViewModel, navigationViewModel, dataStoreManager, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BagScreen$lambda$32$lambda$29$lambda$28(Function0 function0, BagViewModel bagViewModel, MutableState mutableState, MutableState mutableState2) {
        if (UserModel.INSTANCE.getIdUser().length() == 0) {
            function0.invoke();
        } else if (PurchaseModel.INSTANCE.getTypeSend().length() > 0) {
            bagViewModel.showBag(BagScreen$lambda$8(mutableState));
            BagScreen$lambda$5(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState BagScreen$lambda$2(State<BagState> state) {
        return state.getValue();
    }
}
