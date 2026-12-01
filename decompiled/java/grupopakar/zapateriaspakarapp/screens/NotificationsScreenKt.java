package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.NotificationsKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.ClienteNotificacionesDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NotificationState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NotificationViewModel;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NotificationsScreen.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u001aj\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"NotificacionesScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "notificationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NotificationViewModel;", "navigatePurchaseDetail", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "idOrder", "navigateScreen", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/viewmodel/NotificationViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NotificationState;", "user", "count", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$20(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, NotificationViewModel notificationViewModel, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        NotificacionesScreen(navigationViewModel, z, modifier, notificationViewModel, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationViewModel NotificacionesScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new NotificationViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NotificacionesScreen(final NavigationViewModel navigationViewModel, boolean z, Modifier modifier, NotificationViewModel notificationViewModel, final Function1<? super String, Unit> navigatePurchaseDetail, final Function1<? super String, Unit> navigateScreen, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        NotificationViewModel notificationViewModel2;
        int i5;
        final boolean z3;
        final Modifier modifier3;
        final NotificationViewModel notificationViewModel3;
        ScopeUpdateScope endRestartGroup;
        boolean z4;
        Modifier modifier4;
        CreationExtras.Empty empty;
        int i6;
        NotificationViewModel notificationViewModel4;
        Object rememberedValue;
        CoroutineScope coroutineScope;
        Object rememberedValue2;
        int i7;
        Object rememberedValue3;
        LazyListState rememberLazyListState;
        List<ClienteNotificacionesDTO> notificaciones;
        boolean changed;
        NotificationsScreenKt$NotificacionesScreen$2$1 rememberedValue4;
        List<ClienteNotificacionesDTO> list;
        LazyListState lazyListState;
        CoroutineScope coroutineScope2;
        final LazyListState lazyListState2;
        boolean changedInstance;
        Object rememberedValue5;
        int i8;
        LazyListState lazyListState3;
        int i9;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateScreen, "navigateScreen");
        Composer startRestartGroup = composer.startRestartGroup(-1153844160);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        notificationViewModel2 = notificationViewModel;
                        if (startRestartGroup.changedInstance(notificationViewModel2)) {
                            i9 = 2048;
                            i3 |= i9;
                        }
                    } else {
                        notificationViewModel2 = notificationViewModel;
                    }
                    i9 = 1024;
                    i3 |= i9;
                } else {
                    notificationViewModel2 = notificationViewModel;
                }
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateScreen) ? 131072 : 65536;
                }
                i5 = i3;
                if (startRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i5 &= -7169;
                        }
                        z4 = z2;
                        modifier4 = modifier2;
                    } else {
                        z4 = i10 != 0 ? true : z2;
                        modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                        if ((i2 & 8) != 0) {
                            Object rememberedValue6 = startRestartGroup.rememberedValue();
                            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        NotificationViewModel NotificacionesScreen$lambda$1$lambda$0;
                                        NotificacionesScreen$lambda$1$lambda$0 = NotificationsScreenKt.NotificacionesScreen$lambda$1$lambda$0((CreationExtras) obj);
                                        return NotificacionesScreen$lambda$1$lambda$0;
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
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NotificationViewModel.class);
                            InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                            initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(NotificationViewModel.class), function1);
                            ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                            if (current instanceof HasDefaultViewModelProviderFactory) {
                                empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                            } else {
                                empty = CreationExtras.Empty.INSTANCE;
                            }
                            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            i6 = i5 & (-7169);
                            notificationViewModel4 = (NotificationViewModel) viewModel;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1153844160, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.NotificacionesScreen (NotificationsScreen.kt:40)");
                            }
                            final State collectAsState = SnapshotStateKt.collectAsState(notificationViewModel4.getState(), null, startRestartGroup, 0, 1);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            coroutineScope = (CoroutineScope) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                String idUser = UserModel.INSTANCE.getIdUser();
                                if (idUser.length() == 0) {
                                    idUser = UserModel.INSTANCE.getToken();
                                }
                                i7 = 2;
                                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            } else {
                                i7 = 2;
                            }
                            final MutableState mutableState = (MutableState) rememberedValue2;
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(1, null, i7, null);
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            final MutableState mutableState2 = (MutableState) rememberedValue3;
                            rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                            notificaciones = NotificacionesScreen$lambda$2(collectAsState).getNotificaciones();
                            changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(notificationViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
                            rememberedValue4 = startRestartGroup.rememberedValue();
                            if (!changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                list = notificaciones;
                                lazyListState = rememberLazyListState;
                                coroutineScope2 = coroutineScope;
                                rememberedValue4 = new NotificationsScreenKt$NotificacionesScreen$2$1(notificationViewModel4, navigationViewModel, collectAsState, mutableState, null);
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            } else {
                                list = notificaciones;
                                lazyListState = rememberLazyListState;
                                coroutineScope2 = coroutineScope;
                            }
                            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                            final CoroutineScope coroutineScope3 = coroutineScope2;
                            lazyListState2 = lazyListState;
                            changedInstance = startRestartGroup.changedInstance(notificationViewModel4) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changedInstance(coroutineScope3) | startRestartGroup.changed(lazyListState2);
                            rememberedValue5 = startRestartGroup.rememberedValue();
                            if (!changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                final NotificationViewModel notificationViewModel5 = notificationViewModel4;
                                i8 = i6;
                                lazyListState3 = lazyListState2;
                                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit NotificacionesScreen$lambda$11$lambda$10;
                                        NotificacionesScreen$lambda$11$lambda$10 = NotificationsScreenKt.NotificacionesScreen$lambda$11$lambda$10(NotificationViewModel.this, navigationViewModel, coroutineScope3, mutableState2, mutableState, lazyListState2);
                                        return NotificacionesScreen$lambda$11$lambda$10;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(function0);
                                rememberedValue5 = function0;
                            } else {
                                lazyListState3 = lazyListState2;
                                i8 = i6;
                            }
                            Function0 function02 = (Function0) rememberedValue5;
                            final LazyListState lazyListState4 = lazyListState3;
                            final NotificationViewModel notificationViewModel6 = notificationViewModel4;
                            int i11 = i8;
                            ScreenContainerKt.ScreenContainer(modifier4, z4, false, function02, ComposableLambdaKt.rememberComposableLambda(260617290, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit NotificacionesScreen$lambda$19;
                                    NotificacionesScreen$lambda$19 = NotificationsScreenKt.NotificacionesScreen$lambda$19(LazyListState.this, collectAsState, navigateScreen, coroutineScope3, navigatePurchaseDetail, notificationViewModel6, navigationViewModel, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return NotificacionesScreen$lambda$19;
                                }
                            }, startRestartGroup, 54), startRestartGroup, ((i11 >> 6) & 14) | 24576 | (i11 & 112), 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            notificationViewModel3 = notificationViewModel4;
                            z3 = z4;
                            modifier3 = modifier4;
                        }
                    }
                    i6 = i5;
                    notificationViewModel4 = notificationViewModel2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    final State collectAsState2 = SnapshotStateKt.collectAsState(notificationViewModel4.getState(), null, startRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    coroutineScope = (CoroutineScope) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState3 = (MutableState) rememberedValue2;
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState22 = (MutableState) rememberedValue3;
                    rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                    notificaciones = NotificacionesScreen$lambda$2(collectAsState2).getNotificaciones();
                    changed = startRestartGroup.changed(collectAsState2) | startRestartGroup.changedInstance(notificationViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changed) {
                    }
                    list = notificaciones;
                    lazyListState = rememberLazyListState;
                    coroutineScope2 = coroutineScope;
                    rememberedValue4 = new NotificationsScreenKt$NotificacionesScreen$2$1(notificationViewModel4, navigationViewModel, collectAsState2, mutableState3, null);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                    EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                    final CoroutineScope coroutineScope32 = coroutineScope2;
                    lazyListState2 = lazyListState;
                    changedInstance = startRestartGroup.changedInstance(notificationViewModel4) | startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changedInstance(coroutineScope32) | startRestartGroup.changed(lazyListState2);
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (changedInstance) {
                    }
                    final NotificationViewModel notificationViewModel52 = notificationViewModel4;
                    i8 = i6;
                    lazyListState3 = lazyListState2;
                    Function0 function03 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit NotificacionesScreen$lambda$11$lambda$10;
                            NotificacionesScreen$lambda$11$lambda$10 = NotificationsScreenKt.NotificacionesScreen$lambda$11$lambda$10(NotificationViewModel.this, navigationViewModel, coroutineScope32, mutableState22, mutableState3, lazyListState2);
                            return NotificacionesScreen$lambda$11$lambda$10;
                        }
                    };
                    startRestartGroup.updateRememberedValue(function03);
                    rememberedValue5 = function03;
                    Function0 function022 = (Function0) rememberedValue5;
                    final LazyListState lazyListState42 = lazyListState3;
                    final NotificationViewModel notificationViewModel62 = notificationViewModel4;
                    int i112 = i8;
                    ScreenContainerKt.ScreenContainer(modifier4, z4, false, function022, ComposableLambdaKt.rememberComposableLambda(260617290, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit NotificacionesScreen$lambda$19;
                            NotificacionesScreen$lambda$19 = NotificationsScreenKt.NotificacionesScreen$lambda$19(LazyListState.this, collectAsState2, navigateScreen, coroutineScope32, navigatePurchaseDetail, notificationViewModel62, navigationViewModel, mutableState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return NotificacionesScreen$lambda$19;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i112 >> 6) & 14) | 24576 | (i112 & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    notificationViewModel3 = notificationViewModel4;
                    z3 = z4;
                    modifier3 = modifier4;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    z3 = z2;
                    modifier3 = modifier2;
                    notificationViewModel3 = notificationViewModel2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit NotificacionesScreen$lambda$20;
                            NotificacionesScreen$lambda$20 = NotificationsScreenKt.NotificacionesScreen$lambda$20(NavigationViewModel.this, z3, modifier3, notificationViewModel3, navigatePurchaseDetail, navigateScreen, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return NotificacionesScreen$lambda$20;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            i5 = i3;
            if (startRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        i5 = i3;
        if (startRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NotificacionesScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void NotificacionesScreen$lambda$8(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$11$lambda$10(NotificationViewModel notificationViewModel, NavigationViewModel navigationViewModel, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, LazyListState lazyListState) {
        NotificacionesScreen$lambda$8(mutableState, 1);
        notificationViewModel.getNotificacionesByClient(navigationViewModel, NotificacionesScreen$lambda$5(mutableState2), true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NotificationsScreenKt$NotificacionesScreen$3$1$1(lazyListState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$19(final LazyListState lazyListState, final State state, final Function1 function1, final CoroutineScope coroutineScope, final Function1 function12, final NotificationViewModel notificationViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, ColumnScope ScreenContainer, Composer composer, int i) {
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
                ComposerKt.traceEventStart(260617290, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.NotificacionesScreen.<anonymous> (NotificationsScreen.kt:62)");
            }
            if (!NotificacionesScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1253905832);
            } else {
                composer.startReplaceGroup(-1251151017);
                ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 0, 0, composer, 6, 12);
            }
            composer.endReplaceGroup();
            List<ClienteNotificacionesDTO> notificaciones = NotificacionesScreen$lambda$2(state).getNotificaciones();
            if (notificaciones != null && !notificaciones.isEmpty() && !NotificacionesScreen$lambda$2(state).getProgressBar()) {
                composer.startReplaceGroup(-1250931661);
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean changed = composer.changed(state) | composer.changed(function1) | composer.changedInstance(coroutineScope) | composer.changed(function12);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15;
                            NotificacionesScreen$lambda$19$lambda$16$lambda$15 = NotificationsScreenKt.NotificacionesScreen$lambda$19$lambda$16$lambda$15(State.this, function1, coroutineScope, function12, (LazyListScope) obj);
                            return NotificacionesScreen$lambda$19$lambda$16$lambda$15;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                LazyDslKt.LazyColumn(weight$default, lazyListState, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 508);
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8));
                long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                boolean changedInstance = composer.changedInstance(notificationViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(coroutineScope) | composer.changed(lazyListState) | composer.changed(state);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit NotificacionesScreen$lambda$19$lambda$18$lambda$17;
                            NotificacionesScreen$lambda$19$lambda$18$lambda$17 = NotificationsScreenKt.NotificacionesScreen$lambda$19$lambda$18$lambda$17(NotificationViewModel.this, navigationViewModel, coroutineScope, mutableState, lazyListState, state);
                            return NotificacionesScreen$lambda$19$lambda$18$lambda$17;
                        }
                    };
                    composer.updateRememberedValue(function0);
                    rememberedValue2 = function0;
                }
                ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_cargar_noti, null, null, false, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue2, composer, 115015686, 0, 542);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1249316933);
                ComponentsKt.EmptyScreenMessage(Strings.mensaje_sin_notificaciones, NotificationsKt.getNotifications(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 6);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15(final State state, final Function1 function1, final CoroutineScope coroutineScope, final Function1 function12, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<ClienteNotificacionesDTO> notificaciones = NotificacionesScreen$lambda$2(state).getNotificaciones();
        Intrinsics.checkNotNull(notificaciones);
        LazyListScope.items$default(LazyColumn, notificaciones.size(), null, null, ComposableLambdaKt.composableLambdaInstance(1714797882, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14;
                NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14 = NotificationsScreenKt.NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14(Function1.this, coroutineScope, function12, state, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14(final Function1 function1, final CoroutineScope coroutineScope, final Function1 function12, State state, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1714797882, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.NotificacionesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationsScreen.kt:69)");
            }
            List<ClienteNotificacionesDTO> notificaciones = NotificacionesScreen$lambda$2(state).getNotificaciones();
            Intrinsics.checkNotNull(notificaciones);
            final ClienteNotificacionesDTO clienteNotificacionesDTO = notificaciones.get(i);
            String str = "🔔 " + clienteNotificacionesDTO.getTitulo();
            String notificacion = clienteNotificacionesDTO.getNotificacion();
            String fechaProgramada = clienteNotificacionesDTO.getFechaProgramada();
            if (fechaProgramada == null) {
                fechaProgramada = Strings.lb_fecha_no_disponible;
            }
            String str2 = fechaProgramada;
            long m8377getGray00d7_KjU = clienteNotificacionesDTO.getLeido() ? ColorsApp.INSTANCE.m8377getGray00d7_KjU() : ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changed = composer.changed(clienteNotificacionesDTO) | composer.changed(function1) | composer.changedInstance(coroutineScope) | composer.changed(function12);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                        NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12 = NotificationsScreenKt.NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(ClienteNotificacionesDTO.this, function1, coroutineScope, function12);
                        return NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ItemsKt.m8461NotificationItemww6aTOc(str, notificacion, str2, m8377getGray00d7_KjU, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$19$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(ClienteNotificacionesDTO clienteNotificacionesDTO, Function1 function1, CoroutineScope coroutineScope, Function1 function12) {
        String metadata;
        String pantalla = clienteNotificacionesDTO.getPantalla();
        if (pantalla != null && pantalla.length() != 0) {
            function1.invoke(clienteNotificacionesDTO.getPantalla());
        } else if (StringsKt.equals$default(clienteNotificacionesDTO.getTopico(), Strings.lb_pedido, false, 2, null) && (metadata = clienteNotificacionesDTO.getMetadata()) != null && metadata.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NotificationsScreenKt$NotificacionesScreen$4$1$1$1$1$1$1(function12, clienteNotificacionesDTO, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificacionesScreen$lambda$19$lambda$18$lambda$17(NotificationViewModel notificationViewModel, NavigationViewModel navigationViewModel, CoroutineScope coroutineScope, MutableState mutableState, LazyListState lazyListState, State state) {
        notificationViewModel.getNotificacionesByClient(navigationViewModel, NotificacionesScreen$lambda$5(mutableState), false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NotificationsScreenKt$NotificacionesScreen$4$2$1$1(lazyListState, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationState NotificacionesScreen$lambda$2(State<NotificationState> state) {
        return state.getValue();
    }
}
