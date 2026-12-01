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
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddressSelectScreen.kt */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a¡\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u001126\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u0014H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"AddressSelectScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "idOrder", "", "navigateAddress", "Lkotlin/Function0;", "navigateStores", "navigatePaymentMethod", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "typeSend", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "selectedDireccionId", "", "idUser", "cp"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressSelectScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$44(NavigationViewModel navigationViewModel, UserViewModel userViewModel, BagViewModel bagViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, String str, Function0 function0, Function0 function02, Function2 function2, int i, int i2, Composer composer, int i3) {
        AddressSelectScreen(navigationViewModel, userViewModel, bagViewModel, z, modifier, dataStoreManager, str, function0, function02, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel AddressSelectScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel AddressSelectScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    public static final void AddressSelectScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, BagViewModel bagViewModel, boolean z, final Modifier modifier, final DataStoreManager dataStoreManager, String str, final Function0<Unit> navigateAddress, final Function0<Unit> navigateStores, final Function2<? super String, ? super String, Unit> navigatePaymentMethod, Composer composer, final int i, final int i2) {
        int i3;
        final UserViewModel userViewModel2;
        BagViewModel bagViewModel2;
        boolean z2;
        String str2;
        Composer composer2;
        final BagViewModel bagViewModel3;
        final boolean z3;
        final String str3;
        String str4;
        Composer composer3;
        String str5;
        int i4;
        UserViewModel userViewModel3;
        int i5;
        Composer composer4;
        BagViewModel bagViewModel4;
        int i6;
        BagViewModel bagViewModel5;
        boolean z4;
        final UserViewModel userViewModel4;
        String str6;
        Composer composer5;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        int i7;
        Unit unit;
        MutableState mutableState;
        int i8;
        final MutableState mutableState2;
        int i9;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateAddress, "navigateAddress");
        Intrinsics.checkNotNullParameter(navigateStores, "navigateStores");
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        Composer startRestartGroup = composer.startRestartGroup(1725014967);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i9 = 32;
                    i3 |= i9;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i9 = 16;
            i3 |= i9;
        } else {
            userViewModel2 = userViewModel;
        }
        if ((i & 384) == 0) {
            bagViewModel2 = bagViewModel;
            i3 |= ((i2 & 4) == 0 && startRestartGroup.changedInstance(bagViewModel2)) ? 256 : 128;
        } else {
            bagViewModel2 = bagViewModel;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
            }
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(dataStoreManager) ? 131072 : 65536;
        }
        int i11 = i2 & 64;
        if (i11 != 0) {
            i3 |= 1572864;
            str2 = str;
        } else {
            str2 = str;
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changed(str2) ? 1048576 : 524288;
            }
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateAddress) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateStores) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigatePaymentMethod) ? 536870912 : 268435456;
        }
        int i12 = i3;
        if (startRestartGroup.shouldExecute((i12 & 306783379) != 306783378, i12 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel AddressSelectScreen$lambda$1$lambda$0;
                                AddressSelectScreen$lambda$1$lambda$0 = AddressSelectScreenKt.AddressSelectScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return AddressSelectScreen$lambda$1$lambda$0;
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
                        empty2 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty2 = CreationExtras.Empty.INSTANCE;
                    }
                    str5 = "";
                    str4 = "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67";
                    composer3 = startRestartGroup;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty2, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    i4 = i12 & (-113);
                    userViewModel3 = (UserViewModel) viewModel;
                } else {
                    str4 = "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67";
                    composer3 = startRestartGroup;
                    str5 = "";
                    i4 = i12;
                    userViewModel3 = userViewModel2;
                }
                if ((i2 & 4) != 0) {
                    Object rememberedValue2 = composer3.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                BagViewModel AddressSelectScreen$lambda$3$lambda$2;
                                AddressSelectScreen$lambda$3$lambda$2 = AddressSelectScreenKt.AddressSelectScreen$lambda$3$lambda$2((CreationExtras) obj);
                                return AddressSelectScreen$lambda$3$lambda$2;
                            }
                        };
                        composer5 = composer3;
                        composer5.updateRememberedValue(rememberedValue2);
                    } else {
                        composer5 = composer3;
                    }
                    Function1 function12 = (Function1) rememberedValue2;
                    ComposerKt.sourceInformationMarkerStart(composer5, 419377738, str4);
                    ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer5, 6);
                    if (current2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function12);
                    ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                    if (current2 instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    composer4 = composer5;
                    ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty, composer5, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    bagViewModel4 = (BagViewModel) viewModel2;
                    i5 = i4 & (-897);
                } else {
                    i5 = i4;
                    composer4 = composer3;
                    bagViewModel4 = bagViewModel;
                }
                boolean z5 = i10 != 0 ? true : z;
                i6 = i5;
                bagViewModel5 = bagViewModel4;
                if (i11 != 0) {
                    z4 = z5;
                    userViewModel4 = userViewModel3;
                    str6 = str5;
                } else {
                    z4 = z5;
                    userViewModel4 = userViewModel3;
                    str6 = str;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i12 &= -113;
                }
                int i13 = i12;
                if ((i2 & 4) != 0) {
                    i13 &= -897;
                }
                i6 = i13;
                str5 = "";
                str6 = str2;
                z4 = z2;
                bagViewModel5 = bagViewModel2;
                composer4 = startRestartGroup;
                userViewModel4 = userViewModel2;
            }
            composer4.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1725014967, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreen (AddressSelectScreen.kt:58)");
            }
            Composer composer6 = composer4;
            final State collectAsState = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, composer6, 0, 1);
            Object rememberedValue3 = composer6.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i7 = 2;
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer6.updateRememberedValue(rememberedValue3);
            } else {
                i7 = 2;
            }
            final MutableState mutableState3 = (MutableState) rememberedValue3;
            Object rememberedValue4 = composer6.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UserModel.INSTANCE.getIdUser(), null, i7, null);
                composer6.updateRememberedValue(rememberedValue4);
            }
            MutableState mutableState4 = (MutableState) rememberedValue4;
            Object rememberedValue5 = composer6.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str5, null, i7, null);
                composer6.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue5;
            Unit unit2 = Unit.INSTANCE;
            boolean changedInstance = composer6.changedInstance(dataStoreManager) | composer6.changedInstance(userViewModel4) | composer6.changedInstance(navigationViewModel);
            AddressSelectScreenKt$AddressSelectScreen$3$1 rememberedValue6 = composer6.rememberedValue();
            if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                unit = unit2;
                mutableState = mutableState4;
                composer2 = composer6;
                i8 = i6;
                rememberedValue6 = new AddressSelectScreenKt$AddressSelectScreen$3$1(dataStoreManager, userViewModel4, navigationViewModel, mutableState5, mutableState3, mutableState, null);
                composer2.updateRememberedValue(rememberedValue6);
            } else {
                unit = unit2;
                mutableState = mutableState4;
                composer2 = composer6;
                i8 = i6;
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer2, 6);
            boolean changedInstance2 = composer2.changedInstance(userViewModel4) | composer2.changedInstance(navigationViewModel);
            Object rememberedValue7 = composer2.rememberedValue();
            if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressSelectScreen$lambda$15$lambda$14;
                        AddressSelectScreen$lambda$15$lambda$14 = AddressSelectScreenKt.AddressSelectScreen$lambda$15$lambda$14(UserViewModel.this, navigationViewModel, mutableState2);
                        return AddressSelectScreen$lambda$15$lambda$14;
                    }
                };
                composer2.updateRememberedValue(rememberedValue7);
            } else {
                mutableState2 = mutableState;
            }
            final String str7 = str6;
            final UserViewModel userViewModel5 = userViewModel4;
            final MutableState mutableState6 = mutableState2;
            UserViewModel userViewModel6 = userViewModel4;
            final BagViewModel bagViewModel6 = bagViewModel5;
            ScreenContainerKt.ScreenContainer(modifier, z4, false, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(-634371007, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AddressSelectScreen$lambda$43;
                    AddressSelectScreen$lambda$43 = AddressSelectScreenKt.AddressSelectScreen$lambda$43(State.this, navigateAddress, str7, navigationViewModel, userViewModel5, dataStoreManager, navigateStores, mutableState3, mutableState6, mutableState5, bagViewModel6, navigatePaymentMethod, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddressSelectScreen$lambda$43;
                }
            }, composer2, 54), composer2, ((i8 >> 12) & 14) | 24576 | ((i8 >> 6) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            bagViewModel3 = bagViewModel5;
            z3 = z4;
            str3 = str6;
            userViewModel2 = userViewModel6;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            bagViewModel3 = bagViewModel;
            z3 = z;
            str3 = str;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddressSelectScreen$lambda$44;
                    AddressSelectScreen$lambda$44 = AddressSelectScreenKt.AddressSelectScreen$lambda$44(NavigationViewModel.this, userViewModel2, bagViewModel3, z3, modifier, dataStoreManager, str3, navigateAddress, navigateStores, navigatePaymentMethod, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AddressSelectScreen$lambda$44;
                }
            });
        }
    }

    private static final Integer AddressSelectScreen$lambda$6(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressSelectScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddressSelectScreen$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$15$lambda$14(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState) {
        userViewModel.getAddresses(navigationViewModel, AddressSelectScreen$lambda$9(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43(final State state, final Function0 function0, final String str, final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final Function0 function02, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final BagViewModel bagViewModel, final Function2 function2, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        float f;
        Object obj;
        float f2;
        int i3;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-634371007, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreen.<anonymous> (AddressSelectScreen.kt:78)");
            }
            float f3 = 8;
            Modifier weight$default = ColumnScope.weight$default(ScreenContainer, PaddingKt.m1045paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f3), Dp.m7297constructorimpl(0)), 1.0f, false, 2, null);
            boolean changed = composer.changed(state) | composer.changed(function0) | composer.changed(str) | composer.changedInstance(navigationViewModel) | composer.changedInstance(userViewModel) | composer.changedInstance(dataStoreManager) | composer.changed(function02);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                f = f3;
                obj = null;
                f2 = 0.0f;
                i3 = 1;
                Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37;
                        AddressSelectScreen$lambda$43$lambda$38$lambda$37 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37(State.this, mutableState, function0, str, navigationViewModel, userViewModel, dataStoreManager, function02, mutableState2, mutableState3, (LazyListScope) obj2);
                        return AddressSelectScreen$lambda$43$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            } else {
                f = f3;
                obj = null;
                f2 = 0.0f;
                i3 = 1;
            }
            LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 510);
            float f4 = 16;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, i3, obj), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f4), Dp.m7297constructorimpl(f4), 0.0f, 0.0f, 12, null)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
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
            int i4 = i3;
            String str2 = str.length() > 0 ? Strings.accion_aceptar : "Guardar selección";
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, i4, obj), Dp.m7297constructorimpl(f));
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance = composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(str) | composer.changed(function2) | composer.changedInstance(dataStoreManager);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function0 function03 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40;
                        AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40(BagViewModel.this, navigationViewModel, str, dataStoreManager, mutableState, function2);
                        return AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40;
                    }
                };
                composer.updateRememberedValue(function03);
                rememberedValue2 = function03;
            }
            ComponentsKt.m8431ButtonAppQPuc2h0(str2, null, null, false, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue2, composer, 115015680, 0, 542);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37(State state, final MutableState mutableState, final Function0 function0, final String str, final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final Function0 function02, final MutableState mutableState2, final MutableState mutableState3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AddressSelectScreenKt.INSTANCE.m8258getLambda$926073962$composeApp_release(), 3, null);
        if (AddressSelectScreen$lambda$4(state).getProgressBar()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AddressSelectScreenKt.INSTANCE.m8257getLambda$2096886415$composeApp_release(), 3, null);
        }
        if (AddressSelectScreen$lambda$4(state).getUserAddresses() != null && !AddressSelectScreen$lambda$4(state).getProgressBar()) {
            final List<UserAddressDTO> userAddresses = AddressSelectScreen$lambda$4(state).getUserAddresses();
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AddressSelectScreenKt.INSTANCE.m8256getLambda$2094349208$composeApp_release(), 3, null);
            Intrinsics.checkNotNull(userAddresses);
            LazyListScope.items$default(LazyColumn, userAddresses.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-1858782031, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20;
                    AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20(userAddresses, mutableState, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20;
                }
            }), 6, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2069953869, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36;
                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36(Function0.this, str, navigationViewModel, userViewModel, dataStoreManager, function02, mutableState2, mutableState3, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20(List list, final MutableState mutableState, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1858782031, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddressSelectScreen.kt:95)");
            }
            UserAddressDTO userAddressDTO = (UserAddressDTO) list.get(i);
            boolean areEqual = Intrinsics.areEqual(((UserAddressDTO) list.get(i)).getIdDireccion(), AddressSelectScreen$lambda$6(mutableState));
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$17$lambda$16;
                        AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$17$lambda$16 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$17$lambda$16(MutableState.this, ((Integer) obj).intValue());
                        return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$19$lambda$18;
                        AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$19$lambda$18 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$19$lambda$18((UserAddressDTO) obj);
                        return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.AddressItem(false, userAddressDTO, areEqual, function1, (Function1) rememberedValue2, composer, 27654, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$17$lambda$16(MutableState mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$20$lambda$19$lambda$18(UserAddressDTO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36(final Function0 function0, String str, final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final Function0 function02, final MutableState mutableState, final MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2069953869, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddressSelectScreen.kt:106)");
            }
            ImageVector edit = EditKt.getEdit(Icons.INSTANCE.getDefault());
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$22$lambda$21;
                        AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$22$lambda$21 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$22$lambda$21(Function0.this);
                        return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.TxClick(edit, Strings.lb_add_edit_direcciones, (Modifier) null, (Function0<Unit>) rememberedValue, composer, 48, 4);
            if (str.length() == 0) {
                composer.startReplaceGroup(-1144462730);
                TextKt.m2803Text4IGK_g(Strings.lb_otros_puntos, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
                if (AddressSelectScreen$lambda$9(mutableState).length() > 0) {
                    composer.startReplaceGroup(-1144328035);
                    ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
                    long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                    long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
                    String AddressSelectScreen$lambda$11 = AddressSelectScreen$lambda$11(mutableState2);
                    if (AddressSelectScreen$lambda$11.length() == 0) {
                        AddressSelectScreen$lambda$11 = "";
                    }
                    String str2 = AddressSelectScreen$lambda$11;
                    long m8375getBluePrimary0d7_KjU2 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                    long m8375getBluePrimary0d7_KjU3 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                    boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changedInstance(userViewModel) | composer.changedInstance(dataStoreManager);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28;
                                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28(NavigationViewModel.this, userViewModel, dataStoreManager, mutableState, mutableState2);
                                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComponentsKt.m8438TxsClickF3jc4pk(locationOn, m8375getBluePrimary0d7_KjU, Strings.lb_encuentra_tienda, m8380getGray30d7_KjU, str2, m8375getBluePrimary0d7_KjU2, Strings.lb_edit_cp, m8375getBluePrimary0d7_KjU3, (Function0) rememberedValue2, composer, 14355888, 0);
                    composer.endReplaceGroup();
                    i2 = -1149465355;
                } else {
                    i2 = -1149465355;
                    composer.startReplaceGroup(-1149465355);
                    composer.endReplaceGroup();
                }
                if (PurchaseModel.INSTANCE.getAddressStore().length() <= 0 || PurchaseModel.INSTANCE.getIdStore().length() <= 0) {
                    composer.startReplaceGroup(i2);
                } else {
                    composer.startReplaceGroup(-1142864308);
                    UserAddressDTO userAddressDTO = new UserAddressDTO((Integer) 101010, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, PurchaseModel.INSTANCE.getAddressStore(), (String) null, (String) null, false, (String) null, (String) null, (String) null, false, false, false, true, false, (String) null, (String) null, 3899134, (DefaultConstructorMarker) null);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$31$lambda$30;
                                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$31$lambda$30 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$31$lambda$30(((Integer) obj).intValue());
                                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$31$lambda$30;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function1 = (Function1) rememberedValue3;
                    Object rememberedValue4 = composer.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$33$lambda$32;
                                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$33$lambda$32 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$33$lambda$32((UserAddressDTO) obj);
                                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$33$lambda$32;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ItemsKt.AddressItem(true, userAddressDTO, false, function1, (Function1) rememberedValue4, composer, 28038, 0);
                }
                composer.endReplaceGroup();
                ImageVector locationOn2 = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
                boolean changed2 = composer.changed(function02);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34;
                            AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(Function0.this);
                            return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComponentsKt.m8438TxsClickF3jc4pk(locationOn2, 0L, Strings.lb_tiendas_cercanas, 0L, null, 0L, Strings.lb_ver_tiendas, 0L, (Function0) rememberedValue5, composer, 1573248, 186);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1149465355);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$22$lambda$21(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final MutableState mutableState, final MutableState mutableState2) {
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_editar_cp, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$24;
                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$24 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$24(UserViewModel.this, navigationViewModel, dataStoreManager, mutableState, mutableState2);
                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$24;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(745316809, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27;
                AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$24(UserViewModel userViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState mutableState, MutableState mutableState2) {
        userViewModel.saveCP(navigationViewModel, dataStoreManager, AddressSelectScreen$lambda$9(mutableState), AddressSelectScreen$lambda$11(mutableState2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27(final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(745316809, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddressSelectScreen.kt:128)");
            }
            String AddressSelectScreen$lambda$11 = AddressSelectScreen$lambda$11(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                        AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(MutableState.this, (String) obj);
                        return AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressSelectScreen$lambda$11, (Function1) rememberedValue, Strings.lb_ingresa_cp, null, m6997getNumberPjHm6EE, false, false, false, null, false, fillMaxWidth$default, 5, false, 0, null, null, composer, 200064, 432, 124881);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$31$lambda$30(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$33$lambda$32(UserAddressDTO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40(BagViewModel bagViewModel, NavigationViewModel navigationViewModel, final String str, DataStoreManager dataStoreManager, MutableState mutableState, final Function2 function2) {
        bagViewModel.updateAddress(navigationViewModel, str, AddressSelectScreen$lambda$6(mutableState), new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 = AddressSelectScreenKt.AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(Function2.this, str);
                return AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
            }
        }, dataStoreManager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressSelectScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(Function2 function2, String str) {
        function2.invoke(str, Strings.lb_domicilio);
        return Unit.INSTANCE;
    }

    private static final UserState AddressSelectScreen$lambda$4(State<UserState> state) {
        return state.getValue();
    }
}
