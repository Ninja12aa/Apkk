package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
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

/* compiled from: OffersScreen.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u0080\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2K\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"OffersScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigateProduct", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "user"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OffersScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersScreen$lambda$14(NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        OffersScreen(navigationViewModel, listProductViewModel, z, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel OffersScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x01d0, code lost:
    
        if (r1 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OffersScreen(final NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2) {
        int i3;
        ListProductViewModel listProductViewModel2;
        boolean z2;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        final ListProductViewModel listProductViewModel3;
        final boolean z3;
        int i4;
        Modifier modifier4;
        int i5;
        final ListProductViewModel listProductViewModel4;
        boolean z4;
        CreationExtras.Empty empty;
        Object obj;
        int i6;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(-253174043);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                listProductViewModel2 = listProductViewModel;
                if (startRestartGroup.changedInstance(listProductViewModel2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                listProductViewModel2 = listProductViewModel;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            listProductViewModel2 = listProductViewModel;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            }
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateProduct) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ListProductViewModel OffersScreen$lambda$1$lambda$0;
                                OffersScreen$lambda$1$lambda$0 = OffersScreenKt.OffersScreen$lambda$1$lambda$0((CreationExtras) obj2);
                                return OffersScreen$lambda$1$lambda$0;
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
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    i4 = 1;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    listProductViewModel2 = (ListProductViewModel) viewModel;
                    i3 &= -113;
                } else {
                    i4 = 1;
                }
                boolean z5 = i7 != 0 ? i4 == true ? 1 : 0 : z;
                if (i8 != 0) {
                    listProductViewModel4 = listProductViewModel2;
                    z4 = z5;
                    modifier4 = Modifier.INSTANCE;
                    i5 = i3;
                } else {
                    modifier4 = modifier;
                    i5 = i3;
                    listProductViewModel4 = listProductViewModel2;
                    z4 = z5;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                i5 = i3;
                modifier4 = modifier2;
                z4 = z2;
                i4 = 1;
                listProductViewModel4 = listProductViewModel2;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-253174043, i5, -1, "com.grupopakar.zapateriaspakarapp.screens.OffersScreen (OffersScreen.kt:30)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, i4);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                String idUser = UserModel.INSTANCE.getIdUser();
                if (idUser.length() == 0) {
                    idUser = UserModel.INSTANCE.getToken();
                }
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            List<ProductDTO> productsOffer = OffersScreen$lambda$2(collectAsState).getProductsOffer();
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4);
            OffersScreenKt$OffersScreen$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new OffersScreenKt$OffersScreen$2$1(listProductViewModel4, collectAsState, mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            EffectsKt.LaunchedEffect(productsOffer, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
            boolean changedInstance = startRestartGroup.changedInstance(listProductViewModel4);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (!changedInstance) {
                obj = rememberedValue4;
            }
            Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit OffersScreen$lambda$8$lambda$7;
                    OffersScreen$lambda$8$lambda$7 = OffersScreenKt.OffersScreen$lambda$8$lambda$7(ListProductViewModel.this, mutableState);
                    return OffersScreen$lambda$8$lambda$7;
                }
            };
            startRestartGroup.updateRememberedValue(function0);
            obj = function0;
            boolean z6 = i4;
            final ListProductViewModel listProductViewModel5 = listProductViewModel4;
            composer2 = startRestartGroup;
            ListProductViewModel listProductViewModel6 = listProductViewModel4;
            ScreenContainerKt.ScreenContainer(modifier4, z4, false, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1299132561, z6, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit OffersScreen$lambda$13;
                    OffersScreen$lambda$13 = OffersScreenKt.OffersScreen$lambda$13(NavigationViewModel.this, listProductViewModel5, navigateProduct, collectAsState, mutableState, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return OffersScreen$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i5 >> 9) & 14) | 24576 | ((i5 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            listProductViewModel3 = listProductViewModel6;
            z3 = z4;
            modifier3 = modifier4;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier;
            listProductViewModel3 = listProductViewModel2;
            z3 = z;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit OffersScreen$lambda$14;
                    OffersScreen$lambda$14 = OffersScreenKt.OffersScreen$lambda$14(NavigationViewModel.this, listProductViewModel3, z3, modifier3, navigateProduct, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    return OffersScreen$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OffersScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersScreen$lambda$8$lambda$7(ListProductViewModel listProductViewModel, MutableState mutableState) {
        listProductViewModel.getProductsOffer(OffersScreen$lambda$5(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersScreen$lambda$13(final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final Function3 function3, State state, final MutableState mutableState, ColumnScope ScreenContainer, Composer composer, int i) {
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
                ComposerKt.traceEventStart(-1299132561, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.OffersScreen.<anonymous> (OffersScreen.kt:44)");
            }
            if (!OffersScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-509728109);
            } else {
                composer.startReplaceGroup(-507787664);
                ShimmerKt.ShimmerGrid(ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
            }
            composer.endReplaceGroup();
            if (OffersScreen$lambda$2(state).getEmptyMessage() == null) {
                composer.startReplaceGroup(-509728109);
            } else {
                composer.startReplaceGroup(-507679443);
                String emptyMessage = OffersScreen$lambda$2(state).getEmptyMessage();
                Intrinsics.checkNotNull(emptyMessage);
                ComponentsKt.EmptyScreenMessage(emptyMessage, InfoKt.getInfo(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            }
            composer.endReplaceGroup();
            if (OffersScreen$lambda$2(state).getProductsOffer() == null || OffersScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-509728109);
            } else {
                composer.startReplaceGroup(-507456832);
                List<ProductDTO> productsOffer = OffersScreen$lambda$2(state).getProductsOffer();
                Intrinsics.checkNotNull(productsOffer);
                ComponentsKt.RouteBar(Strings.lb_ofertas, productsOffer.size(), composer, 6);
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean changedInstance = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit OffersScreen$lambda$13$lambda$10$lambda$9;
                            OffersScreen$lambda$13$lambda$10$lambda$9 = OffersScreenKt.OffersScreen$lambda$13$lambda$10$lambda$9(ListProductViewModel.this, navigationViewModel, mutableState, (ProductDTO) obj);
                            return OffersScreen$lambda$13$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                boolean changed = composer.changed(function3);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit OffersScreen$lambda$13$lambda$12$lambda$11;
                            OffersScreen$lambda$13$lambda$12$lambda$11 = OffersScreenKt.OffersScreen$lambda$13$lambda$12$lambda$11(Function3.this, (String) obj, (String) obj2, (String) obj3);
                            return OffersScreen$lambda$13$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ListProductsKt.ProductsGrid(navigationViewModel, productsOffer, weight$default, function1, (Function3) rememberedValue2, composer, 0, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersScreen$lambda$13$lambda$10$lambda$9(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        if (producto.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, producto.getLlave(), OffersScreen$lambda$5(mutableState));
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(OffersScreen$lambda$5(mutableState), producto.getLlave(), producto.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersScreen$lambda$13$lambda$12$lambda$11(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState OffersScreen$lambda$2(State<LisProductState> state) {
        return state.getValue();
    }
}
