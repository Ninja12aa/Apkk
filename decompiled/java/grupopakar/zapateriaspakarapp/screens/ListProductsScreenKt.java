package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.InfoKt;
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
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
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

/* compiled from: ListProductsScreen.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u009a\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2K\u0010\u000f\u001aG\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\rX\u008a\u0084\u0002²\u0006\u0012\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"ListProductsScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "listProducViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "idColeccion", "", "view", "", "ruta", "navigateProduct", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/compose/ui/Modifier;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "user", "products", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "qty"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ListProductsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$27(NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, int i, String str, String str2, Function3 function3, int i2, int i3, Composer composer, int i4) {
        ListProductsScreen(navigationViewModel, listProductViewModel, z, modifier, i, str, str2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel ListProductsScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ListProductsScreen(final NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, final int i, String str, final String ruta, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i2, final int i3) {
        int i4;
        final ListProductViewModel listProductViewModel2;
        boolean z2;
        Modifier modifier2;
        String str2;
        final boolean z3;
        final Modifier modifier3;
        final String str3;
        int i5;
        ListProductViewModel listProductViewModel3;
        ListProductViewModel listProductViewModel4;
        boolean z4;
        Modifier modifier4;
        int i6;
        String str4;
        CreationExtras.Empty empty;
        State collectAsState;
        Object rememberedValue;
        int i7;
        Object rememberedValue2;
        MutableState mutableState;
        Object rememberedValue3;
        int i8;
        MutableState mutableState2;
        Integer valueOf;
        int i9;
        Object rememberedValue4;
        MutableState mutableState3;
        Integer num;
        boolean z5;
        MutableState mutableState4;
        State state;
        boolean z6;
        State state2;
        boolean changed;
        int i10;
        MutableState mutableState5;
        MutableState mutableState6;
        Object obj;
        boolean changed2;
        Object rememberedValue5;
        final State state3;
        int i11;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(ruta, "ruta");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(-968954040);
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                listProductViewModel2 = listProductViewModel;
                if (startRestartGroup.changedInstance(listProductViewModel2)) {
                    i11 = 32;
                    i4 |= i11;
                }
            } else {
                listProductViewModel2 = listProductViewModel;
            }
            i11 = 16;
            i4 |= i11;
        } else {
            listProductViewModel2 = listProductViewModel;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
            z2 = z;
        } else {
            z2 = z;
            if ((i2 & 384) == 0) {
                i4 |= startRestartGroup.changed(z2) ? 256 : 128;
            }
        }
        int i13 = i3 & 8;
        if (i13 != 0) {
            i4 |= 3072;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i2 & 3072) == 0) {
                i4 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changed(i) ? 16384 : 8192;
        }
        int i14 = i3 & 32;
        if (i14 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str2 = str;
        } else {
            str2 = str;
            if ((196608 & i2) == 0) {
                i4 |= startRestartGroup.changed(str2) ? 131072 : 65536;
            }
        }
        if ((1572864 & i2) == 0) {
            i4 |= startRestartGroup.changed(ruta) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(navigateProduct) ? 8388608 : 4194304;
        }
        int i15 = i4;
        if (startRestartGroup.shouldExecute((i15 & 4793491) != 4793490, i15 & 1)) {
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i15 &= -113;
                }
                listProductViewModel4 = listProductViewModel2;
                modifier4 = modifier2;
                z4 = z2;
                i6 = i15;
                i5 = 16384;
            } else {
                if ((i3 & 2) != 0) {
                    Object rememberedValue6 = startRestartGroup.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ListProductViewModel ListProductsScreen$lambda$1$lambda$0;
                                ListProductsScreen$lambda$1$lambda$0 = ListProductsScreenKt.ListProductsScreen$lambda$1$lambda$0((CreationExtras) obj2);
                                return ListProductsScreen$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue6);
                    }
                    Function1 function1 = (Function1) rememberedValue6;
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
                    i5 = 16384;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    listProductViewModel3 = (ListProductViewModel) viewModel;
                    i15 &= -113;
                } else {
                    i5 = 16384;
                    listProductViewModel3 = listProductViewModel2;
                }
                boolean z7 = i12 != 0 ? true : z;
                Modifier.Companion companion = i13 != 0 ? Modifier.INSTANCE : modifier;
                if (i14 == 0) {
                    listProductViewModel4 = listProductViewModel3;
                    z4 = z7;
                    modifier4 = companion;
                    i6 = i15;
                    str4 = str;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-968954040, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.ListProductsScreen (ListProductsScreen.kt:41)");
                    }
                    collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                        String idUser = UserModel.INSTANCE.getIdUser();
                        if (idUser.length() == 0) {
                            idUser = UserModel.INSTANCE.getToken();
                        }
                        i7 = 2;
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    } else {
                        i7 = 2;
                    }
                    final MutableState mutableState7 = (MutableState) rememberedValue;
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i7, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    mutableState = (MutableState) rememberedValue2;
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                        i8 = 0;
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, i7, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    } else {
                        i8 = 0;
                    }
                    mutableState2 = (MutableState) rememberedValue3;
                    final LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(i8, i8, startRestartGroup, i8, 3);
                    valueOf = Integer.valueOf(i);
                    int i16 = i6 & 57344;
                    int i17 = (i16 != i5 ? 1 : i8) | (startRestartGroup.changed(collectAsState) ? 1 : 0) | (startRestartGroup.changedInstance(listProductViewModel4) ? 1 : 0);
                    int i18 = i6 & 3670016;
                    i9 = i17 | (i18 != 1048576 ? 1 : i8);
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (i9 == 0 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState2;
                        num = valueOf;
                        z5 = false;
                        mutableState4 = mutableState;
                        state = collectAsState;
                        z6 = true;
                        rememberedValue4 = (Function2) new ListProductsScreenKt$ListProductsScreen$2$1(i, listProductViewModel4, ruta, collectAsState, mutableState7, null);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    } else {
                        num = valueOf;
                        mutableState3 = mutableState2;
                        mutableState4 = mutableState;
                        state = collectAsState;
                        z6 = true;
                        z5 = false;
                    }
                    EffectsKt.LaunchedEffect(num, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, (i6 >> 12) & 14);
                    List<ProductDTO> products = ListProductsScreen$lambda$2(state).getProducts();
                    List<ProductDTO> productsPreferences = ListProductsScreen$lambda$2(state).getProductsPreferences();
                    List<ProductDTO> productsTop = ListProductsScreen$lambda$2(state).getProductsTop();
                    state2 = state;
                    changed = startRestartGroup.changed(state2);
                    Object rememberedValue7 = startRestartGroup.rememberedValue();
                    if (!changed || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        i10 = i6;
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        obj = (Function2) new ListProductsScreenKt$ListProductsScreen$3$1(state2, mutableState6, mutableState5, null);
                        startRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = rememberedValue7;
                        i10 = i6;
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                    }
                    final MutableState mutableState8 = mutableState5;
                    final MutableState mutableState9 = mutableState6;
                    EffectsKt.LaunchedEffect(products, productsPreferences, productsTop, (Function2) obj, startRestartGroup, 0);
                    changed2 = startRestartGroup.changed(state2) | (i16 != 16384 ? z6 : z5) | startRestartGroup.changedInstance(listProductViewModel4) | (i18 != 1048576 ? z6 : z5);
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (!changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        state3 = state2;
                        final ListProductViewModel listProductViewModel5 = listProductViewModel4;
                        Object obj2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ListProductsScreen$lambda$15$lambda$14;
                                ListProductsScreen$lambda$15$lambda$14 = ListProductsScreenKt.ListProductsScreen$lambda$15$lambda$14(i, listProductViewModel5, ruta, state3, mutableState9, mutableState7);
                                return ListProductsScreen$lambda$15$lambda$14;
                            }
                        };
                        startRestartGroup.updateRememberedValue(obj2);
                        rememberedValue5 = obj2;
                    } else {
                        state3 = state2;
                    }
                    Function0 function0 = (Function0) rememberedValue5;
                    final String str5 = str4;
                    final ListProductViewModel listProductViewModel6 = listProductViewModel4;
                    int i19 = i10;
                    ListProductViewModel listProductViewModel7 = listProductViewModel4;
                    ScreenContainerKt.ScreenContainer(modifier4, z4, false, function0, ComposableLambdaKt.rememberComposableLambda(-354495918, z6, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            Unit ListProductsScreen$lambda$26;
                            ListProductsScreen$lambda$26 = ListProductsScreenKt.ListProductsScreen$lambda$26(ruta, str5, navigationViewModel, listProductViewModel6, navigateProduct, rememberLazyListState, mutableState8, state3, mutableState9, mutableState7, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            return ListProductsScreen$lambda$26;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i19 >> 9) & 14) | 24576 | ((i19 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    modifier3 = modifier4;
                    str3 = str4;
                    listProductViewModel2 = listProductViewModel7;
                } else {
                    str2 = "FILTROS";
                    listProductViewModel4 = listProductViewModel3;
                    z4 = z7;
                    modifier4 = companion;
                    i6 = i15;
                }
            }
            str4 = str2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue != Composer.INSTANCE.getEmpty()) {
            }
            final MutableState mutableState72 = (MutableState) rememberedValue;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            }
            mutableState = (MutableState) rememberedValue2;
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
            }
            mutableState2 = (MutableState) rememberedValue3;
            final LazyListState rememberLazyListState2 = LazyListStateKt.rememberLazyListState(i8, i8, startRestartGroup, i8, 3);
            valueOf = Integer.valueOf(i);
            int i162 = i6 & 57344;
            int i172 = (i162 != i5 ? 1 : i8) | (startRestartGroup.changed(collectAsState) ? 1 : 0) | (startRestartGroup.changedInstance(listProductViewModel4) ? 1 : 0);
            int i182 = i6 & 3670016;
            i9 = i172 | (i182 != 1048576 ? 1 : i8);
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (i9 == 0) {
            }
            mutableState3 = mutableState2;
            num = valueOf;
            z5 = false;
            mutableState4 = mutableState;
            state = collectAsState;
            z6 = true;
            rememberedValue4 = (Function2) new ListProductsScreenKt$ListProductsScreen$2$1(i, listProductViewModel4, ruta, collectAsState, mutableState72, null);
            startRestartGroup.updateRememberedValue(rememberedValue4);
            EffectsKt.LaunchedEffect(num, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, (i6 >> 12) & 14);
            List<ProductDTO> products2 = ListProductsScreen$lambda$2(state).getProducts();
            List<ProductDTO> productsPreferences2 = ListProductsScreen$lambda$2(state).getProductsPreferences();
            List<ProductDTO> productsTop2 = ListProductsScreen$lambda$2(state).getProductsTop();
            state2 = state;
            changed = startRestartGroup.changed(state2);
            Object rememberedValue72 = startRestartGroup.rememberedValue();
            if (changed) {
            }
            i10 = i6;
            mutableState5 = mutableState3;
            mutableState6 = mutableState4;
            obj = (Function2) new ListProductsScreenKt$ListProductsScreen$3$1(state2, mutableState6, mutableState5, null);
            startRestartGroup.updateRememberedValue(obj);
            final MutableState mutableState82 = mutableState5;
            final MutableState mutableState92 = mutableState6;
            EffectsKt.LaunchedEffect(products2, productsPreferences2, productsTop2, (Function2) obj, startRestartGroup, 0);
            changed2 = startRestartGroup.changed(state2) | (i162 != 16384 ? z6 : z5) | startRestartGroup.changedInstance(listProductViewModel4) | (i182 != 1048576 ? z6 : z5);
            rememberedValue5 = startRestartGroup.rememberedValue();
            if (changed2) {
            }
            state3 = state2;
            final ListProductViewModel listProductViewModel52 = listProductViewModel4;
            Object obj22 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ListProductsScreen$lambda$15$lambda$14;
                    ListProductsScreen$lambda$15$lambda$14 = ListProductsScreenKt.ListProductsScreen$lambda$15$lambda$14(i, listProductViewModel52, ruta, state3, mutableState92, mutableState72);
                    return ListProductsScreen$lambda$15$lambda$14;
                }
            };
            startRestartGroup.updateRememberedValue(obj22);
            rememberedValue5 = obj22;
            Function0 function02 = (Function0) rememberedValue5;
            final String str52 = str4;
            final ListProductViewModel listProductViewModel62 = listProductViewModel4;
            int i192 = i10;
            ListProductViewModel listProductViewModel72 = listProductViewModel4;
            ScreenContainerKt.ScreenContainer(modifier4, z4, false, function02, ComposableLambdaKt.rememberComposableLambda(-354495918, z6, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    Unit ListProductsScreen$lambda$26;
                    ListProductsScreen$lambda$26 = ListProductsScreenKt.ListProductsScreen$lambda$26(ruta, str52, navigationViewModel, listProductViewModel62, navigateProduct, rememberLazyListState2, mutableState82, state3, mutableState92, mutableState72, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    return ListProductsScreen$lambda$26;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i192 >> 9) & 14) | 24576 | ((i192 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
            }
            z3 = z4;
            modifier3 = modifier4;
            str3 = str4;
            listProductViewModel2 = listProductViewModel72;
        } else {
            startRestartGroup.skipToGroupEnd();
            z3 = z;
            modifier3 = modifier;
            str3 = str;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit ListProductsScreen$lambda$27;
                    ListProductsScreen$lambda$27 = ListProductsScreenKt.ListProductsScreen$lambda$27(NavigationViewModel.this, listProductViewModel2, z3, modifier3, i, str3, ruta, navigateProduct, i2, i3, (Composer) obj3, ((Integer) obj4).intValue());
                    return ListProductsScreen$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ListProductsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ProductDTO> ListProductsScreen$lambda$7(MutableState<List<ProductDTO>> mutableState) {
        return mutableState.getValue();
    }

    private static final int ListProductsScreen$lambda$10(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ListProductsScreen$lambda$11(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$15$lambda$14(int i, ListProductViewModel listProductViewModel, String str, State state, MutableState mutableState, MutableState mutableState2) {
        if (i > 0) {
            if (ListProductsScreen$lambda$2(state).getProducts() == null) {
                mutableState.setValue(null);
            }
            listProductViewModel.getProducts(ListProductsScreen$lambda$5(mutableState2), i);
        } else if (Intrinsics.areEqual(str, Strings.titulo_inspirado_ti) || Intrinsics.areEqual(str, Strings.lb_mis_pref)) {
            if (ListProductsScreen$lambda$2(state).getProductsPreferences() == null) {
                mutableState.setValue(null);
            }
            listProductViewModel.getProductsPreferences(ListProductsScreen$lambda$5(mutableState2), 100);
        } else {
            if (ListProductsScreen$lambda$2(state).getProductsTop() == null) {
                mutableState.setValue(null);
            }
            listProductViewModel.getProductsTop(ListProductsScreen$lambda$5(mutableState2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$26(String str, String str2, final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final Function3 function3, LazyListState lazyListState, MutableState mutableState, State state, MutableState mutableState2, final MutableState mutableState3, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        int i3;
        Object obj;
        Composer composer2;
        Composer composer3;
        Object obj2;
        int i4;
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
                ComposerKt.traceEventStart(-354495918, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.ListProductsScreen.<anonymous> (ListProductsScreen.kt:98)");
            }
            ComponentsKt.RouteBar(str, ListProductsScreen$lambda$10(mutableState), composer, 0);
            if (!ListProductsScreen$lambda$2(state).getProgressBar() || !Intrinsics.areEqual(str2, "FILTROS")) {
                composer.startReplaceGroup(532607632);
            } else {
                composer.startReplaceGroup(536785037);
                ShimmerKt.ShimmerGrid(ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
            }
            composer.endReplaceGroup();
            if (!ListProductsScreen$lambda$2(state).getProgressBar() || !Intrinsics.areEqual(str2, "SIMPLE")) {
                i3 = 532607632;
                obj = "FILTROS";
                composer2 = composer;
                composer2.startReplaceGroup(532607632);
            } else {
                composer.startReplaceGroup(536910959);
                i3 = 532607632;
                obj = "FILTROS";
                composer2 = composer;
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 0, 0, composer, 6, 12);
            }
            composer.endReplaceGroup();
            if (ListProductsScreen$lambda$2(state).getEmptyMessage() == null) {
                composer3 = composer2;
                obj2 = obj;
                i4 = i3;
                composer3.startReplaceGroup(i4);
            } else {
                composer2.startReplaceGroup(537048010);
                String emptyMessage = ListProductsScreen$lambda$2(state).getEmptyMessage();
                Intrinsics.checkNotNull(emptyMessage);
                obj2 = obj;
                i4 = i3;
                composer3 = composer;
                ComponentsKt.EmptyScreenMessage(emptyMessage, InfoKt.getInfo(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0);
            }
            composer.endReplaceGroup();
            if (ListProductsScreen$lambda$7(mutableState2) == null || ListProductsScreen$lambda$2(state).getProgressBar()) {
                composer3.startReplaceGroup(i4);
            } else {
                composer3.startReplaceGroup(537291081);
                if (Intrinsics.areEqual(str2, obj2)) {
                    composer3.startReplaceGroup(537307666);
                    List<ProductDTO> ListProductsScreen$lambda$7 = ListProductsScreen$lambda$7(mutableState2);
                    Intrinsics.checkNotNull(ListProductsScreen$lambda$7);
                    Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean changedInstance = composer3.changedInstance(listProductViewModel) | composer3.changedInstance(navigationViewModel);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit ListProductsScreen$lambda$26$lambda$17$lambda$16;
                                ListProductsScreen$lambda$26$lambda$17$lambda$16 = ListProductsScreenKt.ListProductsScreen$lambda$26$lambda$17$lambda$16(ListProductViewModel.this, navigationViewModel, mutableState3, (ProductDTO) obj3);
                                return ListProductsScreen$lambda$26$lambda$17$lambda$16;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    boolean changed = composer3.changed(function3);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                Unit ListProductsScreen$lambda$26$lambda$19$lambda$18;
                                ListProductsScreen$lambda$26$lambda$19$lambda$18 = ListProductsScreenKt.ListProductsScreen$lambda$26$lambda$19$lambda$18(Function3.this, (String) obj3, (String) obj4, (String) obj5);
                                return ListProductsScreen$lambda$26$lambda$19$lambda$18;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue2);
                    }
                    ListProductsKt.ProductsGrid(navigationViewModel, ListProductsScreen$lambda$7, weight$default, function1, (Function3) rememberedValue2, composer, 0, 0);
                    composer.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(538294055);
                    List<ProductDTO> ListProductsScreen$lambda$72 = ListProductsScreen$lambda$7(mutableState2);
                    Intrinsics.checkNotNull(ListProductsScreen$lambda$72);
                    Modifier weight$default2 = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean changedInstance2 = composer3.changedInstance(listProductViewModel) | composer3.changedInstance(navigationViewModel);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit ListProductsScreen$lambda$26$lambda$21$lambda$20;
                                ListProductsScreen$lambda$26$lambda$21$lambda$20 = ListProductsScreenKt.ListProductsScreen$lambda$26$lambda$21$lambda$20(ListProductViewModel.this, navigationViewModel, mutableState3, (ProductDTO) obj3);
                                return ListProductsScreen$lambda$26$lambda$21$lambda$20;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function12 = (Function1) rememberedValue3;
                    Object rememberedValue4 = composer.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit ListProductsScreen$lambda$26$lambda$23$lambda$22;
                                ListProductsScreen$lambda$26$lambda$23$lambda$22 = ListProductsScreenKt.ListProductsScreen$lambda$26$lambda$23$lambda$22((ProductDTO) obj3);
                                return ListProductsScreen$lambda$26$lambda$23$lambda$22;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function13 = (Function1) rememberedValue4;
                    boolean changed2 = composer3.changed(function3);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                Unit ListProductsScreen$lambda$26$lambda$25$lambda$24;
                                ListProductsScreen$lambda$26$lambda$25$lambda$24 = ListProductsScreenKt.ListProductsScreen$lambda$26$lambda$25$lambda$24(Function3.this, (String) obj3, (String) obj4, (String) obj5);
                                return ListProductsScreen$lambda$26$lambda$25$lambda$24;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue5);
                    }
                    ListProductsKt.ProductsSimple(lazyListState, ListProductsScreen$lambda$72, weight$default2, function12, function13, false, (Function3) rememberedValue5, composer, 24576, 32);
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
    public static final Unit ListProductsScreen$lambda$26$lambda$17$lambda$16(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        if (producto.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, producto.getLlave(), ListProductsScreen$lambda$5(mutableState));
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(ListProductsScreen$lambda$5(mutableState), producto.getLlave(), producto.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$26$lambda$19$lambda$18(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$26$lambda$21$lambda$20(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        if (producto.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, producto.getLlave(), ListProductsScreen$lambda$5(mutableState));
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(ListProductsScreen$lambda$5(mutableState), producto.getLlave(), producto.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$26$lambda$23$lambda$22(ProductDTO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListProductsScreen$lambda$26$lambda$25$lambda$24(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState ListProductsScreen$lambda$2(State<LisProductState> state) {
        return state.getValue();
    }
}
