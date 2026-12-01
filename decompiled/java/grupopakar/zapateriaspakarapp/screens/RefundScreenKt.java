package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CheckboxKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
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
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.PhoneFormat;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RefundScreen.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\u001aR\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0010\u001a)\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"RefundScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigateWebView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ProductDev", "product", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "onUpdateProduct", "(Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "composeApp_release", "warning", "accept", "email", "contact", "nPurchase", "privacy", "nProductsInt", "", "selectedNProducts", "selectedMotivo", "code", "selectedSize"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RefundScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDev$lambda$71(ProductDTO productDTO, Function1 function1, int i, Composer composer, int i2) {
        ProductDev(productDTO, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$59(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        RefundScreen(navigationViewModel, userViewModel, z, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel RefundScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RefundScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, final boolean z, final Modifier modifier, final Function1<? super String, Unit> navigateWebView, Composer composer, final int i, final int i2) {
        int i3;
        UserViewModel userViewModel2;
        final UserViewModel userViewModel3;
        CreationExtras.Empty empty;
        final UserViewModel userViewModel4;
        int i4;
        Object rememberedValue;
        RefundScreenKt$RefundScreen$2$1 rememberedValue2;
        Object rememberedValue3;
        int i5;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Composer startRestartGroup = composer.startRestartGroup(2131008257);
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
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateWebView) ? 16384 : 8192;
        }
        int i6 = i3;
        if (startRestartGroup.shouldExecute((i6 & 9363) != 9362, i6 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel RefundScreen$lambda$1$lambda$0;
                                RefundScreen$lambda$1$lambda$0 = RefundScreenKt.RefundScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return RefundScreen$lambda$1$lambda$0;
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
                    int i7 = i6 & (-113);
                    userViewModel4 = (UserViewModel) viewModel;
                    i4 = i7;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2131008257, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.RefundScreen (RefundScreen.kt:53)");
                    }
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    String RefundScreen$lambda$3 = RefundScreen$lambda$3(mutableState);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new RefundScreenKt$RefundScreen$2$1(mutableState, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    EffectsKt.LaunchedEffect(RefundScreen$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    UserViewModel userViewModel5 = userViewModel4;
                    ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(793366967, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit RefundScreen$lambda$58;
                            RefundScreen$lambda$58 = RefundScreenKt.RefundScreen$lambda$58(UserViewModel.this, navigationViewModel, navigateWebView, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return RefundScreen$lambda$58;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    userViewModel3 = userViewModel5;
                }
                userViewModel4 = userViewModel2;
                i4 = i6;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState2 = (MutableState) rememberedValue;
                String RefundScreen$lambda$32 = RefundScreen$lambda$3(mutableState2);
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                EffectsKt.LaunchedEffect(RefundScreen$lambda$32, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                UserViewModel userViewModel52 = userViewModel4;
                ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(793366967, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit RefundScreen$lambda$58;
                        RefundScreen$lambda$58 = RefundScreenKt.RefundScreen$lambda$58(UserViewModel.this, navigationViewModel, navigateWebView, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return RefundScreen$lambda$58;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                userViewModel3 = userViewModel52;
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i4 = i6 & (-113);
                    userViewModel4 = userViewModel2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState22 = (MutableState) rememberedValue;
                    String RefundScreen$lambda$322 = RefundScreen$lambda$3(mutableState22);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    EffectsKt.LaunchedEffect(RefundScreen$lambda$322, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    UserViewModel userViewModel522 = userViewModel4;
                    ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(793366967, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit RefundScreen$lambda$58;
                            RefundScreen$lambda$58 = RefundScreenKt.RefundScreen$lambda$58(UserViewModel.this, navigationViewModel, navigateWebView, mutableState22, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return RefundScreen$lambda$58;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    userViewModel3 = userViewModel522;
                }
                userViewModel4 = userViewModel2;
                i4 = i6;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState222 = (MutableState) rememberedValue;
                String RefundScreen$lambda$3222 = RefundScreen$lambda$3(mutableState222);
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                EffectsKt.LaunchedEffect(RefundScreen$lambda$3222, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                UserViewModel userViewModel5222 = userViewModel4;
                ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(793366967, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit RefundScreen$lambda$58;
                        RefundScreen$lambda$58 = RefundScreenKt.RefundScreen$lambda$58(UserViewModel.this, navigationViewModel, navigateWebView, mutableState222, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return RefundScreen$lambda$58;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                userViewModel3 = userViewModel5222;
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            userViewModel3 = userViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RefundScreen$lambda$59;
                    RefundScreen$lambda$59 = RefundScreenKt.RefundScreen$lambda$59(NavigationViewModel.this, userViewModel3, z, modifier, navigateWebView, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RefundScreen$lambda$59;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RefundScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58(final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final Function1 function1, final MutableState mutableState, ColumnScope ScreenContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(793366967, i, -1, "com.grupopakar.zapateriaspakarapp.screens.RefundScreen.<anonymous> (RefundScreen.kt:67)");
            }
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue;
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue2;
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue3;
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue4;
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue5;
            final List<String> nProducts = Strings.INSTANCE.getNProducts();
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue6;
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue7);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue7;
            final List<String> motivos = Strings.INSTANCE.getMotivos();
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState9 = (MutableState) rememberedValue8;
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = SnapshotStateKt.mutableStateListOf();
                composer.updateRememberedValue(rememberedValue9);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) rememberedValue9;
            if (RefundScreen$lambda$58$lambda$9(mutableState2)) {
                composer.startReplaceGroup(-8917398);
                ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), null, 0L, ComposableLambdaKt.rememberComposableLambda(522145072, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit RefundScreen$lambda$58$lambda$54;
                        RefundScreen$lambda$58$lambda$54 = RefundScreenKt.RefundScreen$lambda$58$lambda$54(nProducts, motivos, userViewModel, navigationViewModel, mutableState3, mutableState4, mutableState5, mutableState8, snapshotStateList, mutableState7, mutableState9, function1, mutableState6, mutableState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return RefundScreen$lambda$58$lambda$54;
                    }
                }, composer, 54), composer, 3078, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-3687388);
                float f = 8;
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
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
                Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                TextKt.m2803Text4IGK_g(Strings.lb_dev, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev1, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev2, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev3, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev4, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev5, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                TextKt.m2803Text4IGK_g(Strings.lb_dev6, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
                Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null);
                long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                Object rememberedValue10 = composer.rememberedValue();
                if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RefundScreen$lambda$58$lambda$57$lambda$56$lambda$55;
                            RefundScreen$lambda$58$lambda$57$lambda$56$lambda$55 = RefundScreenKt.RefundScreen$lambda$58$lambda$57$lambda$56$lambda$55(MutableState.this);
                            return RefundScreen$lambda$58$lambda$57$lambda$56$lambda$55;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue10);
                }
                ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_devolver_producto, null, null, false, false, m1048paddingqDBjuR0$default, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 8, 0, (Function0) rememberedValue10, composer, 115015686, 6, 542);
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

    private static final void RefundScreen$lambda$58$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RefundScreen$lambda$58$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final String RefundScreen$lambda$58$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String RefundScreen$lambda$58$lambda$15(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String RefundScreen$lambda$58$lambda$18(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean RefundScreen$lambda$58$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void RefundScreen$lambda$58$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int RefundScreen$lambda$58$lambda$24(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void RefundScreen$lambda$58$lambda$25(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String RefundScreen$lambda$58$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String RefundScreen$lambda$58$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54(final List list, List list2, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final SnapshotStateList snapshotStateList, final MutableState mutableState5, final MutableState mutableState6, final Function1 function1, final MutableState mutableState7, final MutableState mutableState8, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(522145072, i, -1, "com.grupopakar.zapateriaspakarapp.screens.RefundScreen.<anonymous>.<anonymous> (RefundScreen.kt:81)");
            }
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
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
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(Strings.lb_solicitud_dev, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            String RefundScreen$lambda$58$lambda$12 = RefundScreen$lambda$58$lambda$12(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$34$lambda$33;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$34$lambda$33 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$34$lambda$33(MutableState.this, (String) obj);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$34$lambda$33;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, RefundScreen$lambda$58$lambda$12, (Function1) rememberedValue, Strings.lb_correo, ComposableSingletons$RefundScreenKt.INSTANCE.m8274getLambda$1778429291$composeApp_release(), 0, false, false, false, null, true, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 28032, 54, 127969);
            String RefundScreen$lambda$58$lambda$15 = RefundScreen$lambda$58$lambda$15(mutableState2);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            PhoneFormat phoneFormat = new PhoneFormat();
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$36$lambda$35;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$36$lambda$35 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$36$lambda$35(MutableState.this, (String) obj);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, RefundScreen$lambda$58$lambda$15, (Function1) rememberedValue2, Strings.lb_numero_contacto, ComposableSingletons$RefundScreenKt.INSTANCE.getLambda$132736574$composeApp_release(), m6997getNumberPjHm6EE, false, false, false, null, true, fillMaxWidth$default, 10, false, 0, null, phoneFormat, composer, 224640, 438, 58305);
            String RefundScreen$lambda$58$lambda$18 = RefundScreen$lambda$58$lambda$18(mutableState3);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$38$lambda$37;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$38$lambda$37 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$38$lambda$37(MutableState.this, (String) obj);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, RefundScreen$lambda$58$lambda$18, (Function1) rememberedValue3, Strings.lb_numero_pedido, ComposableSingletons$RefundScreenKt.INSTANCE.m8273getLambda$1200062627$composeApp_release(), 0, false, false, false, null, true, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 28032, 54, 127969);
            TextKt.m2803Text4IGK_g(Strings.lb_producto_devolver, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8)), 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            String RefundScreen$lambda$58$lambda$27 = RefundScreen$lambda$58$lambda$27(mutableState4);
            Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(4), 7, null);
            boolean changedInstance = composer.changedInstance(list);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$40$lambda$39;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$40$lambda$39 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$40$lambda$39(list, snapshotStateList, mutableState4, mutableState5, (String) obj);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$40$lambda$39;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComponentsKt.Spinner(list, RefundScreen$lambda$58$lambda$27, Strings.lb_nProducts, m1048paddingqDBjuR0$default, (Function1) rememberedValue4, composer, 3456, 0);
            if (RefundScreen$lambda$58$lambda$24(mutableState5) <= 0) {
                composer.startReplaceGroup(-216604472);
            } else {
                composer.startReplaceGroup(-210247054);
                int RefundScreen$lambda$58$lambda$24 = RefundScreen$lambda$58$lambda$24(mutableState5);
                for (final int i2 = 0; i2 < RefundScreen$lambda$58$lambda$24; i2++) {
                    ProductDTO productDTO = (ProductDTO) snapshotStateList.get(i2);
                    boolean changed = composer.changed(i2);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41;
                                RefundScreen$lambda$58$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41(SnapshotStateList.this, i2, (ProductDTO) obj);
                                return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    ProductDev(productDTO, (Function1) rememberedValue5, composer, 0);
                }
            }
            composer.endReplaceGroup();
            String RefundScreen$lambda$58$lambda$30 = RefundScreen$lambda$58$lambda$30(mutableState6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$45$lambda$44;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$45$lambda$44 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$45$lambda$44(MutableState.this, (String) obj);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.Spinner(list2, RefundScreen$lambda$58$lambda$30, Strings.lb_motivo, fillMaxWidth$default2, (Function1) rememberedValue6, composer, 28032, 0);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean RefundScreen$lambda$58$lambda$21 = RefundScreen$lambda$58$lambda$21(mutableState7);
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$47$lambda$46;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$47$lambda$46 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$47$lambda$46(MutableState.this, ((Boolean) obj).booleanValue());
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$47$lambda$46;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            CheckboxKt.Checkbox(RefundScreen$lambda$58$lambda$21, (Function1) rememberedValue7, null, false, UtilComposeKt.checkboxColors(composer, 0), null, composer, 48, 44);
            long sp = TextUnitKt.getSp(10);
            Util util = Util.INSTANCE;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean changed2 = composer.changed(function1);
            Object rememberedValue8 = composer.rememberedValue();
            if (changed2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48(Function1.this);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            TextKt.m2803Text4IGK_g(Strings.lb_acepta_terminos, util.onClick(companion2, null, (Function0) rememberedValue8, composer, 3078, 1), 0L, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3078, 0, 131060);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance2 = composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue9 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$52$lambda$51;
                        RefundScreen$lambda$58$lambda$54$lambda$53$lambda$52$lambda$51 = RefundScreenKt.RefundScreen$lambda$58$lambda$54$lambda$53$lambda$52$lambda$51(SnapshotStateList.this, userViewModel, navigationViewModel, mutableState, mutableState2, mutableState3, mutableState5, mutableState6, mutableState7, mutableState8);
                        return RefundScreen$lambda$58$lambda$54$lambda$53$lambda$52$lambda$51;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue9 = function0;
            }
            ComponentsKt.m8431ButtonAppQPuc2h0("Enviar", null, null, false, false, fillMaxWidth$default3, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 8, 12, (Function0) rememberedValue9, composer, 920322054, 0, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$34$lambda$33(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$36$lambda$35(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$38$lambda$37(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$40$lambda$39(List list, SnapshotStateList snapshotStateList, MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        RefundScreen$lambda$58$lambda$25(mutableState2, list.indexOf(it) + 1);
        while (snapshotStateList.size() < RefundScreen$lambda$58$lambda$24(mutableState2)) {
            snapshotStateList.add(new ProductDTO("", "", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, false, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (List) null, (List) null, false, 0, (String) null, 1073741820, (DefaultConstructorMarker) null));
        }
        while (snapshotStateList.size() > RefundScreen$lambda$58$lambda$24(mutableState2)) {
            snapshotStateList.remove(CollectionsKt.getLastIndex(snapshotStateList));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41(SnapshotStateList snapshotStateList, int i, ProductDTO updatedProduct) {
        Intrinsics.checkNotNullParameter(updatedProduct, "updatedProduct");
        snapshotStateList.set(i, updatedProduct);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$45$lambda$44(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$47$lambda$46(MutableState mutableState, boolean z) {
        RefundScreen$lambda$58$lambda$22(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48(Function1 function1) {
        function1.invoke(Strings.accion_url_policy_general);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$54$lambda$53$lambda$52$lambda$51(SnapshotStateList snapshotStateList, UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7) {
        if (RefundScreen$lambda$58$lambda$12(mutableState).length() > 0 && RefundScreen$lambda$58$lambda$15(mutableState2).length() > 0 && RefundScreen$lambda$58$lambda$18(mutableState3).length() > 0 && RefundScreen$lambda$58$lambda$24(mutableState4) > 0 && !snapshotStateList.isEmpty() && RefundScreen$lambda$58$lambda$30(mutableState5).length() > 0 && RefundScreen$lambda$58$lambda$21(mutableState6)) {
            userViewModel.sendEmailDev(navigationViewModel, RefundScreen$lambda$58$lambda$12(mutableState), RefundScreen$lambda$58$lambda$18(mutableState3), RefundScreen$lambda$58$lambda$15(mutableState2), RefundScreen$lambda$58$lambda$24(mutableState4), RefundScreen$lambda$58$lambda$30(mutableState5), snapshotStateList);
        } else {
            mutableState7.setValue(Strings.mensaje_valida_campos);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RefundScreen$lambda$58$lambda$57$lambda$56$lambda$55(MutableState mutableState) {
        RefundScreen$lambda$58$lambda$10(mutableState, true);
        return Unit.INSTANCE;
    }

    public static final void ProductDev(final ProductDTO product, final Function1<? super ProductDTO, Unit> onUpdateProduct, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(onUpdateProduct, "onUpdateProduct");
        Composer startRestartGroup = composer.startRestartGroup(-2119968731);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(product) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onUpdateProduct) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2119968731, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductDev (RefundScreen.kt:217)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            List<String> sizes = Strings.INSTANCE.getSizes();
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                String talla = product.getTalla();
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(talla != null ? talla : "", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(4), 7, null);
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String ProductDev$lambda$61 = ProductDev$lambda$61(mutableState);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductDev$lambda$70$lambda$67$lambda$66;
                        ProductDev$lambda$70$lambda$67$lambda$66 = RefundScreenKt.ProductDev$lambda$70$lambda$67$lambda$66(Function1.this, mutableState, mutableState2, (String) obj);
                        return ProductDev$lambda$70$lambda$67$lambda$66;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, ProductDev$lambda$61, (Function1) rememberedValue3, Strings.lb_codigo_producto, null, 0, false, false, false, null, false, PaddingKt.m1048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, Dp.m7297constructorimpl(8), 0.0f, 11, null), 0, false, 0, null, null, startRestartGroup, 3072, 0, 129009);
            String ProductDev$lambda$64 = ProductDev$lambda$64(mutableState2);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z2 = i3 == 32;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductDev$lambda$70$lambda$69$lambda$68;
                        ProductDev$lambda$70$lambda$69$lambda$68 = RefundScreenKt.ProductDev$lambda$70$lambda$69$lambda$68(Function1.this, mutableState2, mutableState, (String) obj);
                        return ProductDev$lambda$70$lambda$69$lambda$68;
                    }
                };
                composer2 = startRestartGroup;
                composer2.updateRememberedValue(rememberedValue4);
            } else {
                composer2 = startRestartGroup;
            }
            ComponentsKt.Spinner(sizes, ProductDev$lambda$64, Strings.lb_selecciona_talla, weight$default, (Function1) rememberedValue4, composer2, 384, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductDev$lambda$71;
                    ProductDev$lambda$71 = RefundScreenKt.ProductDev$lambda$71(ProductDTO.this, onUpdateProduct, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductDev$lambda$71;
                }
            });
        }
    }

    private static final String ProductDev$lambda$61(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ProductDev$lambda$64(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDev$lambda$70$lambda$67$lambda$66(Function1 function1, MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        function1.invoke(new ProductDTO((String) null, (String) null, (String) null, ProductDev$lambda$64(mutableState2), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, false, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (List) null, (List) null, false, 0, ProductDev$lambda$61(mutableState), 536870903, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDev$lambda$70$lambda$69$lambda$68(Function1 function1, MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        function1.invoke(new ProductDTO((String) null, (String) null, (String) null, ProductDev$lambda$64(mutableState), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, false, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (List) null, (List) null, false, 0, ProductDev$lambda$61(mutableState2), 536870903, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }
}
