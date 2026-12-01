package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.StoresState;
import com.grupopakar.zapateriaspakarapp.viewmodel.StoresViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* compiled from: StoresScreen.kt */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001aÜ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122K\u0010\u0013\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0007¢\u0006\u0002\u0010\u001f¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u008a\u008e\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"StoresScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "storesViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/StoresViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "showAddBag", "bagDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "navigatePaymentMethod", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "idOrder", "idStoreNow", "typeSend", "navigateLogin", "Lkotlin/Function0;", "navigateAddressSelect", "returnProduct", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/StoresViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;ZLcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/StoresState;", "stateBag", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", SearchIntents.EXTRA_QUERY, "sortedStores", "", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "allStores", "lat", "", "lon", "idUser", "cp"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoresScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$65(NavigationViewModel navigationViewModel, StoresViewModel storesViewModel, UserViewModel userViewModel, BagViewModel bagViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, boolean z2, BagDTO bagDTO, Function3 function3, Function0 function0, Function0 function02, Function0 function03, int i, int i2, int i3, Composer composer, int i4) {
        StoresScreen(navigationViewModel, storesViewModel, userViewModel, bagViewModel, z, modifier, dataStoreManager, z2, bagDTO, function3, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoresViewModel StoresScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new StoresViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel StoresScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel StoresScreen$lambda$5$lambda$4(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StoresScreen(final NavigationViewModel navigationViewModel, StoresViewModel storesViewModel, UserViewModel userViewModel, BagViewModel bagViewModel, boolean z, Modifier modifier, final DataStoreManager dataStoreManager, boolean z2, BagDTO bagDTO, final Function3<? super String, ? super String, ? super String, Unit> navigatePaymentMethod, final Function0<Unit> navigateLogin, final Function0<Unit> navigateAddressSelect, final Function0<Unit> returnProduct, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Composer composer2;
        final StoresViewModel storesViewModel2;
        final UserViewModel userViewModel2;
        final BagViewModel bagViewModel2;
        final boolean z3;
        final Modifier modifier2;
        final boolean z4;
        BagDTO bagDTO2;
        ScopeUpdateScope endRestartGroup;
        StoresViewModel storesViewModel3;
        StoresViewModel storesViewModel4;
        UserViewModel userViewModel3;
        BagViewModel bagViewModel3;
        final StoresViewModel storesViewModel5;
        boolean z5;
        UserViewModel userViewModel4;
        BagViewModel bagViewModel4;
        boolean z6;
        Modifier modifier3;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        CreationExtras.Empty empty3;
        SnapshotMutationPolicy snapshotMutationPolicy;
        MutableState mutableState;
        int i10;
        Context context;
        MutableState mutableState2;
        String str;
        List<StoreDTO> list;
        MutableState mutableState3;
        MutableState mutableState4;
        State state;
        int i11;
        Composer composer3;
        StoresScreenKt$StoresScreen$5$1 rememberedValue;
        MutableState mutableState5;
        MutableState mutableState6;
        boolean changedInstance;
        Object rememberedValue2;
        int i12;
        int i13;
        int i14;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        Intrinsics.checkNotNullParameter(navigateLogin, "navigateLogin");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        Intrinsics.checkNotNullParameter(returnProduct, "returnProduct");
        Composer startRestartGroup = composer.startRestartGroup(445528728);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0 && startRestartGroup.changedInstance(storesViewModel)) {
                i14 = 32;
                i4 |= i14;
            }
            i14 = 16;
            i4 |= i14;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(userViewModel)) {
                i13 = 256;
                i4 |= i13;
            }
            i13 = 128;
            i4 |= i13;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i12 = 2048;
                i4 |= i12;
            }
            i12 = 1024;
            i4 |= i12;
        }
        int i15 = i3 & 16;
        if (i15 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changed(z) ? 16384 : 8192;
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i4 |= startRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i4 |= startRestartGroup.changedInstance(dataStoreManager) ? 1048576 : 524288;
            }
            i6 = i3 & 128;
            if (i6 == 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i4 |= startRestartGroup.changed(z2) ? 8388608 : 4194304;
            }
            i7 = i3 & 256;
            if (i7 == 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                i4 |= startRestartGroup.changedInstance(bagDTO) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i & 805306368) == 0) {
                i4 |= startRestartGroup.changedInstance(navigatePaymentMethod) ? 536870912 : 268435456;
            }
            if ((i2 & 6) != 0) {
                i8 = i2 | (startRestartGroup.changedInstance(navigateLogin) ? 4 : 2);
            } else {
                i8 = i2;
            }
            if ((i2 & 48) == 0) {
                i8 |= startRestartGroup.changedInstance(navigateAddressSelect) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i8 |= startRestartGroup.changedInstance(returnProduct) ? 256 : 128;
            }
            i9 = i8;
            if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 147) != 146, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    storesViewModel5 = storesViewModel;
                    userViewModel4 = userViewModel;
                    bagViewModel4 = bagViewModel;
                    z6 = z;
                    modifier3 = modifier;
                    z5 = z2;
                    bagDTO2 = bagDTO;
                } else {
                    if ((i3 & 2) != 0) {
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    StoresViewModel StoresScreen$lambda$1$lambda$0;
                                    StoresScreen$lambda$1$lambda$0 = StoresScreenKt.StoresScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return StoresScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        Function1 function1 = (Function1) rememberedValue3;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StoresViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(StoresViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty3 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty3 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty3, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        storesViewModel3 = (StoresViewModel) viewModel;
                        i4 &= -113;
                    } else {
                        storesViewModel3 = storesViewModel;
                    }
                    if ((i3 & 4) != 0) {
                        Object rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    UserViewModel StoresScreen$lambda$3$lambda$2;
                                    StoresScreen$lambda$3$lambda$2 = StoresScreenKt.StoresScreen$lambda$3$lambda$2((CreationExtras) obj);
                                    return StoresScreen$lambda$3$lambda$2;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        Function1 function12 = (Function1) rememberedValue4;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current2 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                        storesViewModel4 = storesViewModel3;
                        initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function12);
                        ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                        if (current2 instanceof HasDefaultViewModelProviderFactory) {
                            empty2 = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                        } else {
                            empty2 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty2, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        userViewModel3 = (UserViewModel) viewModel2;
                        i4 &= -897;
                    } else {
                        storesViewModel4 = storesViewModel3;
                        userViewModel3 = userViewModel;
                    }
                    if ((i3 & 8) != 0) {
                        Object rememberedValue5 = startRestartGroup.rememberedValue();
                        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    BagViewModel StoresScreen$lambda$5$lambda$4;
                                    StoresScreen$lambda$5$lambda$4 = StoresScreenKt.StoresScreen$lambda$5$lambda$4((CreationExtras) obj);
                                    return StoresScreen$lambda$5$lambda$4;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                        }
                        Function1 function13 = (Function1) rememberedValue5;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current3 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current3 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder3 = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder3.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function13);
                        ViewModelProvider.Factory build3 = initializerViewModelFactoryBuilder3.build();
                        if (current3 instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current3).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel3 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass3, current3, (String) null, build3, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        bagViewModel3 = (BagViewModel) viewModel3;
                        i4 &= -7169;
                    } else {
                        bagViewModel3 = bagViewModel;
                    }
                    boolean z7 = i15 != 0 ? true : z;
                    Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier;
                    boolean z8 = i6 != 0 ? false : z2;
                    storesViewModel5 = storesViewModel4;
                    if (i7 != 0) {
                        z5 = z8;
                        userViewModel4 = userViewModel3;
                        bagViewModel4 = bagViewModel3;
                        z6 = z7;
                        modifier3 = companion;
                        bagDTO2 = null;
                    } else {
                        bagDTO2 = bagDTO;
                        z5 = z8;
                        userViewModel4 = userViewModel3;
                        bagViewModel4 = bagViewModel3;
                        z6 = z7;
                        modifier3 = companion;
                    }
                }
                int i16 = i4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(445528728, i16, i9, "com.grupopakar.zapateriaspakarapp.screens.StoresScreen (StoresScreen.kt:62)");
                }
                State collectAsState = SnapshotStateKt.collectAsState(storesViewModel5.getState(), null, startRestartGroup, 0, 1);
                SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Object rememberedValue7 = startRestartGroup.rememberedValue();
                if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue7);
                }
                MutableState mutableState7 = (MutableState) rememberedValue7;
                Object rememberedValue8 = startRestartGroup.rememberedValue();
                if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue8);
                }
                final FocusRequester focusRequester = (FocusRequester) rememberedValue8;
                ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSoftwareKeyboardController);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) consume;
                Object rememberedValue9 = startRestartGroup.rememberedValue();
                if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    snapshotMutationPolicy = null;
                    rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue9);
                } else {
                    snapshotMutationPolicy = null;
                }
                MutableState mutableState8 = (MutableState) rememberedValue9;
                Object rememberedValue10 = startRestartGroup.rememberedValue();
                if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    startRestartGroup.updateRememberedValue(rememberedValue10);
                }
                MutableState mutableState9 = (MutableState) rememberedValue10;
                Object rememberedValue11 = startRestartGroup.rememberedValue();
                if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState8;
                    i10 = 2;
                    rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Double.valueOf(19.4326d), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue11);
                } else {
                    mutableState = mutableState8;
                    i10 = 2;
                }
                MutableState mutableState10 = (MutableState) rememberedValue11;
                Object rememberedValue12 = startRestartGroup.rememberedValue();
                if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Double.valueOf(-99.1332d), null, i10, null);
                    startRestartGroup.updateRememberedValue(mutableStateOf$default);
                    rememberedValue12 = mutableStateOf$default;
                }
                MutableState mutableState11 = (MutableState) rememberedValue12;
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Context context2 = (Context) consume2;
                ProvidableCompositionLocal<UriHandler> localUriHandler = CompositionLocalsKt.getLocalUriHandler();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = startRestartGroup.consume(localUriHandler);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final UriHandler uriHandler = (UriHandler) consume3;
                Object rememberedValue13 = startRestartGroup.rememberedValue();
                if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UserModel.INSTANCE.getIdUser(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue13);
                }
                final MutableState mutableState12 = (MutableState) rememberedValue13;
                List<StoreDTO> stores = StoresScreen$lambda$6(collectAsState).getStores();
                String cp = UserModel.INSTANCE.getCp();
                boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(storesViewModel5) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changedInstance(context2);
                StoresScreenKt$StoresScreen$4$1 rememberedValue14 = startRestartGroup.rememberedValue();
                if (changed) {
                    context = context2;
                } else {
                    context = context2;
                    if (rememberedValue14 != Composer.INSTANCE.getEmpty()) {
                        str = cp;
                        list = stores;
                        mutableState4 = mutableState7;
                        state = collectAsState;
                        i11 = i16;
                        composer3 = startRestartGroup;
                        MutableState mutableState13 = mutableState;
                        mutableState2 = mutableState9;
                        mutableState3 = mutableState13;
                        EffectsKt.LaunchedEffect(list, str, (Function2) rememberedValue14, composer3, 0);
                        String StoresScreen$lambda$9 = StoresScreen$lambda$9(mutableState4);
                        rememberedValue = composer3.rememberedValue();
                        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            mutableState5 = mutableState3;
                            mutableState6 = mutableState4;
                            rememberedValue = new StoresScreenKt$StoresScreen$5$1(mutableState6, mutableState2, mutableState5, null);
                            composer3.updateRememberedValue(rememberedValue);
                        } else {
                            mutableState5 = mutableState3;
                            mutableState6 = mutableState4;
                        }
                        EffectsKt.LaunchedEffect(StoresScreen$lambda$9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer3, 0);
                        changedInstance = composer3.changedInstance(storesViewModel5) | composer3.changedInstance(navigationViewModel);
                        rememberedValue2 = composer3.rememberedValue();
                        if (!changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit StoresScreen$lambda$29$lambda$28;
                                    StoresScreen$lambda$29$lambda$28 = StoresScreenKt.StoresScreen$lambda$29$lambda$28(StoresViewModel.this, navigationViewModel);
                                    return StoresScreen$lambda$29$lambda$28;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue2);
                        }
                        final UserViewModel userViewModel5 = userViewModel4;
                        final MutableState mutableState14 = mutableState5;
                        final MutableState mutableState15 = mutableState6;
                        final BagDTO bagDTO3 = bagDTO2;
                        Composer composer4 = composer3;
                        final boolean z9 = z5;
                        final StoresViewModel storesViewModel6 = storesViewModel5;
                        final BagViewModel bagViewModel5 = bagViewModel4;
                        final State state2 = state;
                        Function3 function3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit StoresScreen$lambda$64;
                                StoresScreen$lambda$64 = StoresScreenKt.StoresScreen$lambda$64(DataStoreManager.this, navigateLogin, navigateAddressSelect, focusRequester, navigationViewModel, userViewModel5, softwareKeyboardController, bagDTO3, z9, bagViewModel5, navigatePaymentMethod, coroutineScope, uriHandler, storesViewModel6, returnProduct, mutableState15, mutableState12, state2, mutableState14, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return StoresScreen$lambda$64;
                            }
                        };
                        composer2 = composer4;
                        ScreenContainerKt.ScreenContainer(modifier3, z6, false, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(-1764675038, true, function3, composer2, 54), composer2, ((i11 >> 15) & 14) | 24576 | ((i11 >> 9) & 112), 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        userViewModel2 = userViewModel4;
                        bagViewModel2 = bagViewModel4;
                        z3 = z6;
                        modifier2 = modifier3;
                        z4 = z5;
                        storesViewModel2 = storesViewModel6;
                    }
                }
                MutableState mutableState16 = mutableState;
                Context context3 = context;
                mutableState2 = mutableState9;
                str = cp;
                list = stores;
                mutableState3 = mutableState16;
                mutableState4 = mutableState7;
                state = collectAsState;
                i11 = i16;
                rememberedValue14 = new StoresScreenKt$StoresScreen$4$1(storesViewModel5, navigationViewModel, context3, collectAsState, mutableState2, mutableState10, mutableState11, mutableState3, null);
                composer3 = startRestartGroup;
                composer3.updateRememberedValue(rememberedValue14);
                EffectsKt.LaunchedEffect(list, str, (Function2) rememberedValue14, composer3, 0);
                String StoresScreen$lambda$92 = StoresScreen$lambda$9(mutableState4);
                rememberedValue = composer3.rememberedValue();
                if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                EffectsKt.LaunchedEffect(StoresScreen$lambda$92, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer3, 0);
                changedInstance = composer3.changedInstance(storesViewModel5) | composer3.changedInstance(navigationViewModel);
                rememberedValue2 = composer3.rememberedValue();
                if (!changedInstance) {
                }
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoresScreen$lambda$29$lambda$28;
                        StoresScreen$lambda$29$lambda$28 = StoresScreenKt.StoresScreen$lambda$29$lambda$28(StoresViewModel.this, navigationViewModel);
                        return StoresScreen$lambda$29$lambda$28;
                    }
                };
                composer3.updateRememberedValue(rememberedValue2);
                final UserViewModel userViewModel52 = userViewModel4;
                final MutableState mutableState142 = mutableState5;
                final MutableState mutableState152 = mutableState6;
                final BagDTO bagDTO32 = bagDTO2;
                Composer composer42 = composer3;
                final boolean z92 = z5;
                final StoresViewModel storesViewModel62 = storesViewModel5;
                final BagViewModel bagViewModel52 = bagViewModel4;
                final State state22 = state;
                Function3 function32 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit StoresScreen$lambda$64;
                        StoresScreen$lambda$64 = StoresScreenKt.StoresScreen$lambda$64(DataStoreManager.this, navigateLogin, navigateAddressSelect, focusRequester, navigationViewModel, userViewModel52, softwareKeyboardController, bagDTO32, z92, bagViewModel52, navigatePaymentMethod, coroutineScope, uriHandler, storesViewModel62, returnProduct, mutableState152, mutableState12, state22, mutableState142, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return StoresScreen$lambda$64;
                    }
                };
                composer2 = composer42;
                ScreenContainerKt.ScreenContainer(modifier3, z6, false, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(-1764675038, true, function32, composer2, 54), composer2, ((i11 >> 15) & 14) | 24576 | ((i11 >> 9) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                userViewModel2 = userViewModel4;
                bagViewModel2 = bagViewModel4;
                z3 = z6;
                modifier2 = modifier3;
                z4 = z5;
                storesViewModel2 = storesViewModel62;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                storesViewModel2 = storesViewModel;
                userViewModel2 = userViewModel;
                bagViewModel2 = bagViewModel;
                z3 = z;
                modifier2 = modifier;
                z4 = z2;
                bagDTO2 = bagDTO;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final BagDTO bagDTO4 = bagDTO2;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StoresScreen$lambda$65;
                        StoresScreen$lambda$65 = StoresScreenKt.StoresScreen$lambda$65(NavigationViewModel.this, storesViewModel2, userViewModel2, bagViewModel2, z3, modifier2, dataStoreManager, z4, bagDTO4, navigatePaymentMethod, navigateLogin, navigateAddressSelect, returnProduct, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return StoresScreen$lambda$65;
                    }
                });
                return;
            }
            return;
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i6 = i3 & 128;
        if (i6 == 0) {
        }
        i7 = i3 & 256;
        if (i7 == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        i9 = i8;
        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 147) != 146, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String StoresScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final List<StoreDTO> StoresScreen$lambda$13(MutableState<List<StoreDTO>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<StoreDTO> StoresScreen$lambda$16(MutableState<List<StoreDTO>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double StoresScreen$lambda$19(MutableState<Double> mutableState) {
        return mutableState.getValue().doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StoresScreen$lambda$20(MutableState<Double> mutableState, double d) {
        mutableState.setValue(Double.valueOf(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double StoresScreen$lambda$22(MutableState<Double> mutableState) {
        return mutableState.getValue().doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StoresScreen$lambda$23(MutableState<Double> mutableState, double d) {
        mutableState.setValue(Double.valueOf(d));
    }

    private static final String StoresScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$29$lambda$28(StoresViewModel storesViewModel, NavigationViewModel navigationViewModel) {
        storesViewModel.getStores(navigationViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64(final DataStoreManager dataStoreManager, final Function0 function0, final Function0 function02, FocusRequester focusRequester, final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final SoftwareKeyboardController softwareKeyboardController, final BagDTO bagDTO, final boolean z, final BagViewModel bagViewModel, final Function3 function3, final CoroutineScope coroutineScope, final UriHandler uriHandler, final StoresViewModel storesViewModel, final Function0 function03, final MutableState mutableState, final MutableState mutableState2, State state, final MutableState mutableState3, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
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
                ComposerKt.traceEventStart(-1764675038, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.StoresScreen.<anonymous> (StoresScreen.kt:114)");
            }
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoresScreen$lambda$64$lambda$31$lambda$30;
                        StoresScreen$lambda$64$lambda$31$lambda$30 = StoresScreenKt.StoresScreen$lambda$64$lambda$31$lambda$30(Function0.this);
                        return StoresScreen$lambda$64$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function04 = (Function0) rememberedValue;
            boolean changed2 = composer.changed(function02);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoresScreen$lambda$64$lambda$33$lambda$32;
                        StoresScreen$lambda$64$lambda$33$lambda$32 = StoresScreenKt.StoresScreen$lambda$64$lambda$33$lambda$32(Function0.this);
                        return StoresScreen$lambda$64$lambda$33$lambda$32;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.LocationBar(dataStoreManager, function04, (Function0) rememberedValue2, composer, 0);
            String StoresScreen$lambda$9 = StoresScreen$lambda$9(mutableState);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit StoresScreen$lambda$64$lambda$35$lambda$34;
                        StoresScreen$lambda$64$lambda$35$lambda$34 = StoresScreenKt.StoresScreen$lambda$64$lambda$35$lambda$34(MutableState.this, (String) obj);
                        return StoresScreen$lambda$64$lambda$35$lambda$34;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            SearchBarKt.SearchBarStores(StoresScreen$lambda$9, (Function1) rememberedValue3, focusRequester, composer, 432);
            if (StoresScreen$lambda$25(mutableState2).length() <= 0) {
                i3 = 6;
                i4 = 0;
                i5 = -1039454880;
                composer2 = composer;
                composer2.startReplaceGroup(-1039454880);
            } else {
                composer.startReplaceGroup(-1033885513);
                Object rememberedValue4 = composer.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composer.updateRememberedValue(rememberedValue4);
                }
                final MutableState mutableState4 = (MutableState) rememberedValue4;
                Unit unit = Unit.INSTANCE;
                StoresScreenKt$StoresScreen$7$4$1 rememberedValue5 = composer.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new StoresScreenKt$StoresScreen$7$4$1(mutableState4, null);
                    composer.updateRememberedValue(rememberedValue5);
                }
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 6);
                ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
                long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
                String StoresScreen$lambda$64$lambda$37 = StoresScreen$lambda$64$lambda$37(mutableState4);
                String str = StoresScreen$lambda$64$lambda$37.length() != 0 ? StoresScreen$lambda$64$lambda$37 : "";
                long m8375getBluePrimary0d7_KjU2 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                long m8375getBluePrimary0d7_KjU3 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changedInstance(userViewModel) | composer.changedInstance(dataStoreManager);
                Object rememberedValue6 = composer.rememberedValue();
                if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    Function0 function05 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit StoresScreen$lambda$64$lambda$46$lambda$45;
                            StoresScreen$lambda$64$lambda$46$lambda$45 = StoresScreenKt.StoresScreen$lambda$64$lambda$46$lambda$45(NavigationViewModel.this, userViewModel, dataStoreManager, mutableState2, mutableState4);
                            return StoresScreen$lambda$64$lambda$46$lambda$45;
                        }
                    };
                    composer.updateRememberedValue(function05);
                    rememberedValue6 = function05;
                }
                i3 = 6;
                i4 = 0;
                i5 = -1039454880;
                composer2 = composer;
                ComponentsKt.m8438TxsClickF3jc4pk(locationOn, m8375getBluePrimary0d7_KjU, Strings.lb_encuentra_tienda, m8380getGray30d7_KjU, str, m8375getBluePrimary0d7_KjU2, Strings.lb_edit_cp, m8375getBluePrimary0d7_KjU3, (Function0) rememberedValue6, composer, 14355888, 0);
            }
            composer.endReplaceGroup();
            if (!StoresScreen$lambda$6(state).getProgressBar()) {
                composer2.startReplaceGroup(i5);
            } else {
                composer2.startReplaceGroup(-1032674157);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer2, i4), 100, 0, composer, 390, 8);
            }
            composer.endReplaceGroup();
            if (StoresScreen$lambda$13(mutableState3).isEmpty() || StoresScreen$lambda$6(state).getProgressBar()) {
                composer2.startReplaceGroup(i5);
            } else {
                composer2.startReplaceGroup(-1032389577);
                if (StoresScreen$lambda$13(mutableState3).isEmpty()) {
                    composer2.startReplaceGroup(-1032464256);
                    ComponentsKt.EmptyScreenMessage(Strings.mensaje_no_coincidencias, LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, i3);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1032193843);
                    Composer composer3 = composer2;
                    Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean changed3 = composer3.changed(softwareKeyboardController) | composer3.changedInstance(navigationViewModel) | composer3.changedInstance(bagDTO) | composer3.changed(z) | composer3.changedInstance(bagViewModel) | composer3.changedInstance(dataStoreManager) | composer3.changed(function3) | composer3.changedInstance(coroutineScope) | composer3.changedInstance(uriHandler) | composer3.changedInstance(storesViewModel) | composer3.changed(function03);
                    Object rememberedValue7 = composer.rememberedValue();
                    if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit StoresScreen$lambda$64$lambda$63$lambda$62;
                                StoresScreen$lambda$64$lambda$63$lambda$62 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62(MutableState.this, softwareKeyboardController, navigationViewModel, bagDTO, z, bagViewModel, dataStoreManager, function3, coroutineScope, uriHandler, storesViewModel, function03, (LazyListScope) obj);
                                return StoresScreen$lambda$64$lambda$63$lambda$62;
                            }
                        };
                        composer3.updateRememberedValue(function1);
                        rememberedValue7 = function1;
                    }
                    LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue7, composer, 0, 510);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$31$lambda$30(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$33$lambda$32(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$35$lambda$34(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    private static final String StoresScreen$lambda$64$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$46$lambda$45(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final MutableState mutableState, final MutableState mutableState2) {
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_editar_cp, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$41;
                StoresScreen$lambda$64$lambda$46$lambda$45$lambda$41 = StoresScreenKt.StoresScreen$lambda$64$lambda$46$lambda$45$lambda$41(UserViewModel.this, navigationViewModel, dataStoreManager, mutableState, mutableState2);
                return StoresScreen$lambda$64$lambda$46$lambda$45$lambda$41;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(1707879043, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44;
                StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44 = StoresScreenKt.StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                return StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$41(UserViewModel userViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState mutableState, MutableState mutableState2) {
        userViewModel.saveCP(navigationViewModel, dataStoreManager, StoresScreen$lambda$25(mutableState), StoresScreen$lambda$64$lambda$37(mutableState2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44(final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1707879043, i, -1, "com.grupopakar.zapateriaspakarapp.screens.StoresScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoresScreen.kt:152)");
            }
            String StoresScreen$lambda$64$lambda$37 = StoresScreen$lambda$64$lambda$37(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42;
                        StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42 = StoresScreenKt.StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42(MutableState.this, (String) obj);
                        return StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, StoresScreen$lambda$64$lambda$37, (Function1) rememberedValue, Strings.lb_ingresa_cp, null, m6997getNumberPjHm6EE, false, false, false, null, false, fillMaxWidth$default, 5, false, 0, null, null, composer, 200064, 432, 124881);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62(final MutableState mutableState, final SoftwareKeyboardController softwareKeyboardController, final NavigationViewModel navigationViewModel, final BagDTO bagDTO, final boolean z, final BagViewModel bagViewModel, final DataStoreManager dataStoreManager, final Function3 function3, final CoroutineScope coroutineScope, final UriHandler uriHandler, final StoresViewModel storesViewModel, final Function0 function0, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, StoresScreen$lambda$13(mutableState).size(), null, null, ComposableLambdaKt.composableLambdaInstance(229628407, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61;
                StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61(SoftwareKeyboardController.this, navigationViewModel, bagDTO, z, bagViewModel, dataStoreManager, function3, coroutineScope, uriHandler, storesViewModel, function0, mutableState, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61(final SoftwareKeyboardController softwareKeyboardController, final NavigationViewModel navigationViewModel, final BagDTO bagDTO, final boolean z, final BagViewModel bagViewModel, final DataStoreManager dataStoreManager, final Function3 function3, final CoroutineScope coroutineScope, final UriHandler uriHandler, final StoresViewModel storesViewModel, final Function0 function0, MutableState mutableState, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        StoreDTO storeDTO;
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
                ComposerKt.traceEventStart(229628407, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.StoresScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoresScreen.kt:175)");
            }
            final StoreDTO storeDTO2 = StoresScreen$lambda$13(mutableState).get(i);
            boolean changed = composer.changed(softwareKeyboardController) | composer.changedInstance(navigationViewModel) | composer.changedInstance(bagDTO) | composer.changedInstance(storeDTO2) | composer.changed(z) | composer.changedInstance(bagViewModel) | composer.changedInstance(dataStoreManager) | composer.changed(function3) | composer.changedInstance(coroutineScope) | composer.changedInstance(uriHandler) | composer.changedInstance(storesViewModel) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                storeDTO = storeDTO2;
                Object obj = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57(SoftwareKeyboardController.this, navigationViewModel, bagDTO, storeDTO2, z, bagViewModel, dataStoreManager, function3, coroutineScope, uriHandler, storesViewModel, function0);
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57;
                    }
                };
                composer.updateRememberedValue(obj);
                rememberedValue = obj;
            } else {
                storeDTO = storeDTO2;
            }
            Function0 function02 = (Function0) rememberedValue;
            boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changedInstance(uriHandler);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59(NavigationViewModel.this, uriHandler, ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.StoreItem(storeDTO, function02, (Function2) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57(SoftwareKeyboardController softwareKeyboardController, final NavigationViewModel navigationViewModel, final BagDTO bagDTO, final StoreDTO storeDTO, final boolean z, final BagViewModel bagViewModel, final DataStoreManager dataStoreManager, final Function3 function3, final CoroutineScope coroutineScope, final UriHandler uriHandler, final StoresViewModel storesViewModel, final Function0 function0) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(-733962733, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56;
                StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56(BagDTO.this, storeDTO, z, bagViewModel, navigationViewModel, dataStoreManager, function3, coroutineScope, uriHandler, storesViewModel, function0, (Composer) obj, ((Integer) obj2).intValue());
                return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48(BagDTO bagDTO, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, final Function3 function3, String idStore) {
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        if (bagDTO != null) {
            bagViewModel.payNowStore(navigationViewModel, dataStoreManager, bagDTO, idStore, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48$lambda$47;
                    StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48$lambda$47 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48$lambda$47(Function3.this, (String) obj, (String) obj2);
                    return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48$lambda$47;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48$lambda$47(Function3 function3, String idOrder, String idStoreNow) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(idStoreNow, "idStoreNow");
        function3.invoke(idOrder, idStoreNow, Strings.lb_tienda);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56(final BagDTO bagDTO, StoreDTO storeDTO, boolean z, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final DataStoreManager dataStoreManager, final Function3 function3, final CoroutineScope coroutineScope, final UriHandler uriHandler, final StoresViewModel storesViewModel, final Function0 function0, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-733962733, i, -1, "com.grupopakar.zapateriaspakarapp.screens.StoresScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoresScreen.kt:180)");
            }
            boolean z2 = bagDTO != null && bagDTO.getIdCliente().length() > 0;
            boolean changedInstance = composer.changedInstance(bagDTO) | composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(dataStoreManager) | composer.changed(function3);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48(BagDTO.this, bagViewModel, navigationViewModel, dataStoreManager, function3, (String) obj);
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            Function1 function12 = (Function1) rememberedValue;
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(navigationViewModel) | composer.changedInstance(uriHandler);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$51$lambda$50;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$51$lambda$50 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$51$lambda$50(CoroutineScope.this, uriHandler, navigationViewModel, ((Double) obj).doubleValue(), ((Double) obj2).doubleValue());
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$51$lambda$50;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function2 function2 = (Function2) rememberedValue2;
            boolean changedInstance3 = composer.changedInstance(storesViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(dataStoreManager);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$53$lambda$52;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$53$lambda$52 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$53$lambda$52(StoresViewModel.this, navigationViewModel, dataStoreManager, (String) obj, (String) obj2);
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$53$lambda$52;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function2 function22 = (Function2) rememberedValue3;
            boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(navigationViewModel) | composer.changedInstance(dataStoreManager) | composer.changed(function0);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54;
                        StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54 = StoresScreenKt.StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54(CoroutineScope.this, navigationViewModel, dataStoreManager, function0, (String) obj, (String) obj2);
                        return StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            StoreDetailDialogKt.StoreDetailDialog(storeDTO, z, z2, function12, function2, function22, (Function2) rememberedValue4, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54(CoroutineScope coroutineScope, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, Function0 function0, String idStore, String address) {
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        Intrinsics.checkNotNullParameter(address, "address");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1(navigationViewModel, dataStoreManager, idStore, address, function0, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$51$lambda$50(CoroutineScope coroutineScope, UriHandler uriHandler, NavigationViewModel navigationViewModel, double d, double d2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$2$1$1(navigationViewModel, null), 3, null);
        uriHandler.openUri("https://www.google.com/maps?q=" + d + "," + d2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$58$lambda$57$lambda$56$lambda$53$lambda$52(StoresViewModel storesViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, String idStore, String address) {
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        Intrinsics.checkNotNullParameter(address, "address");
        storesViewModel.saveStorePrefered(navigationViewModel, dataStoreManager, idStore, address);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoresScreen$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59(NavigationViewModel navigationViewModel, UriHandler uriHandler, double d, double d2) {
        navigationViewModel.hideBottomSheet();
        uriHandler.openUri("https://www.google.com/maps?q=" + d + "," + d2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoresState StoresScreen$lambda$6(State<StoresState> state) {
        return state.getValue();
    }
}
