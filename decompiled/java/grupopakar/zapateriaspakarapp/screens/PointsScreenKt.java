package com.grupopakar.zapateriaspakarapp.screens;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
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
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.LoyaltyClientDTO;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserValidateMember;
import com.grupopakar.zapateriaspakarapp.enums.RangeLoyalty;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.FullScreenImageViewerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.PointsUIState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageDecodersKt;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PointsScreen.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001al\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"PointsScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigatePointDetail", "Lkotlin/Function1;", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "Lkotlin/ParameterName;", "name", "item", "navigateOffers", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", HintConstants.AUTOFILL_HINT_PHONE, "", "phoneOffline", "isMemberOffline"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PointsScreenKt {

    /* compiled from: PointsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RangeLoyalty.values().length];
            try {
                iArr[RangeLoyalty.QUERIDO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RangeLoyalty.FAVORITO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RangeLoyalty.EXCLUSIVO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$47(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        PointsScreen(navigationViewModel, userViewModel, z, modifier, dataStoreManager, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel PointsScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x035e, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x040b  */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PointsScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, final DataStoreManager dataUser, final Function1<? super PointsHistoryDTO, Unit> navigatePointDetail, final Function0<Unit> navigateOffers, Composer composer, final int i, final int i2) {
        int i3;
        final UserViewModel userViewModel2;
        boolean z2;
        Modifier modifier2;
        Composer composer2;
        final boolean z3;
        final Modifier modifier3;
        boolean z4;
        UserViewModel userViewModel3;
        Modifier modifier4;
        UserViewModel userViewModel4;
        int i4;
        CreationExtras.Empty empty;
        ?? r9;
        int i5;
        PointsUIState pointsUIState;
        PointsUIState main;
        boolean changedInstance;
        Object rememberedValue;
        State state;
        final LazyListState lazyListState;
        CoroutineScope coroutineScope;
        int i6;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(navigatePointDetail, "navigatePointDetail");
        Intrinsics.checkNotNullParameter(navigateOffers, "navigateOffers");
        Composer startRestartGroup = composer.startRestartGroup(-669156209);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            userViewModel2 = userViewModel;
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
            i3 |= startRestartGroup.changedInstance(dataUser) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigatePointDetail) ? 131072 : 65536;
        }
        int i9 = i3;
        if (startRestartGroup.shouldExecute((i9 & 74899) != 74898, i9 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel PointsScreen$lambda$1$lambda$0;
                                PointsScreen$lambda$1$lambda$0 = PointsScreenKt.PointsScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return PointsScreen$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    Function1 function1 = (Function1) rememberedValue2;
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
                    z4 = false;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    userViewModel3 = (UserViewModel) viewModel;
                    i9 &= -113;
                } else {
                    z4 = false;
                    userViewModel3 = userViewModel2;
                }
                boolean z5 = i7 != 0 ? true : z;
                if (i8 != 0) {
                    userViewModel4 = userViewModel3;
                    z2 = z5;
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                    userViewModel4 = userViewModel3;
                    z2 = z5;
                }
                i4 = i9;
                r9 = z4;
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i9 &= -113;
                }
                userViewModel4 = userViewModel2;
                modifier4 = modifier2;
                i4 = i9;
                r9 = 0;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-669156209, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen (PointsScreen.kt:83)");
            }
            State collectAsState = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, startRestartGroup, r9, 1);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final CoroutineScope coroutineScope2 = (CoroutineScope) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(r9, r9, startRestartGroup, r9, 3);
            int i10 = i4;
            final State collectAsState2 = SnapshotStateKt.collectAsState(dataUser.getPhoneFlow(), null, null, startRestartGroup, 48, 2);
            State collectAsState3 = SnapshotStateKt.collectAsState(dataUser.isMemberFlow(), Boolean.valueOf((boolean) r9), null, startRestartGroup, 48, 2);
            boolean z6 = (PointsScreen$lambda$6(collectAsState2) == null || !PointsScreen$lambda$7(collectAsState3)) ? r9 : true;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            System.out.println((Object) (" ***********************telefono " + PointsScreen$lambda$6(collectAsState2) + ServerSentEventKt.SPACE));
            System.out.println((Object) (" ***********************es miembro " + PointsScreen$lambda$7(collectAsState3) + ServerSentEventKt.SPACE));
            Unit unit = Unit.INSTANCE;
            int i11 = i10 & 896;
            boolean changedInstance2 = startRestartGroup.changedInstance(userViewModel4) | startRestartGroup.changedInstance(navigationViewModel) | (i11 == 256);
            PointsScreenKt$PointsScreen$2$1 rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new PointsScreenKt$PointsScreen$2$1(userViewModel4, navigationViewModel, z2, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 6);
            UserValidateMember validateMember = PointsScreen$lambda$2(collectAsState).getValidateMember();
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(userViewModel4);
            PointsScreenKt$PointsScreen$3$1 rememberedValue7 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new PointsScreenKt$PointsScreen$3$1(userViewModel4, collectAsState, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            EffectsKt.LaunchedEffect(validateMember, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 0);
            Boolean valueOf = Boolean.valueOf(z2);
            boolean changedInstance3 = (i11 == 256) | startRestartGroup.changedInstance(userViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
            PointsScreenKt$PointsScreen$4$1 rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new PointsScreenKt$PointsScreen$4$1(z2, userViewModel4, navigationViewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, (i10 >> 6) & 14);
            boolean changed2 = startRestartGroup.changed(rememberLazyListState) | startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(userViewModel4);
            PointsScreenKt$PointsScreen$5$1 rememberedValue9 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new PointsScreenKt$PointsScreen$5$1(rememberLazyListState, userViewModel4, collectAsState, null);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            EffectsKt.LaunchedEffect(rememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue9, startRestartGroup, 0);
            Unit unit2 = Unit.INSTANCE;
            boolean changed3 = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(dataUser);
            PointsScreenKt$PointsScreen$6$1 rememberedValue10 = startRestartGroup.rememberedValue();
            if (changed3) {
                i5 = i10;
            } else {
                i5 = i10;
            }
            rememberedValue10 = new PointsScreenKt$PointsScreen$6$1(collectAsState, dataUser, null);
            startRestartGroup.updateRememberedValue(rememberedValue10);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue10, startRestartGroup, 6);
            String PointsScreen$lambda$6 = PointsScreen$lambda$6(collectAsState2);
            boolean z7 = (PointsScreen$lambda$6 == null || PointsScreen$lambda$6.length() == 0 || !PointsScreen$lambda$7(collectAsState3)) ? false : true;
            if (!z2 && !z6) {
                pointsUIState = PointsUIState.NoData.INSTANCE;
            } else if (!z2 && z7) {
                pointsUIState = PointsUIState.OfflineOk.INSTANCE;
            } else if (!z2) {
                pointsUIState = PointsUIState.NoInternet.INSTANCE;
            } else if (PointsScreen$lambda$2(collectAsState).getLoyaltyStatus() instanceof LoyaltyStatus.Loading) {
                pointsUIState = PointsUIState.Loading.INSTANCE;
            } else if (PointsScreen$lambda$2(collectAsState).getLoyaltyStatus() instanceof LoyaltyStatus.NotRegistered) {
                pointsUIState = PointsUIState.Register.INSTANCE;
            } else if (PointsScreen$lambda$2(collectAsState).getLoyaltyStatus() instanceof LoyaltyStatus.Success) {
                LoyaltyStatus loyaltyStatus = PointsScreen$lambda$2(collectAsState).getLoyaltyStatus();
                Intrinsics.checkNotNull(loyaltyStatus, "null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus.Success");
                main = new PointsUIState.Main(((LoyaltyStatus.Success) loyaltyStatus).getData());
                changedInstance = startRestartGroup.changedInstance(coroutineScope2) | startRestartGroup.changedInstance(userViewModel4) | startRestartGroup.changedInstance(navigationViewModel) | (i11 != 256) | startRestartGroup.changed(rememberLazyListState);
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final UserViewModel userViewModel5 = userViewModel4;
                    state = collectAsState;
                    lazyListState = rememberLazyListState;
                    final boolean z8 = z2;
                    coroutineScope = coroutineScope2;
                    Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PointsScreen$lambda$15$lambda$14;
                            PointsScreen$lambda$15$lambda$14 = PointsScreenKt.PointsScreen$lambda$15$lambda$14(CoroutineScope.this, userViewModel5, navigationViewModel, z8, lazyListState);
                            return PointsScreen$lambda$15$lambda$14;
                        }
                    };
                    startRestartGroup.updateRememberedValue(function0);
                    rememberedValue = function0;
                } else {
                    state = collectAsState;
                    lazyListState = rememberLazyListState;
                    coroutineScope = coroutineScope2;
                }
                Function0 function02 = (Function0) rememberedValue;
                final PointsUIState pointsUIState2 = main;
                final LazyListState lazyListState2 = lazyListState;
                final UserViewModel userViewModel6 = userViewModel4;
                final State state2 = state;
                boolean z9 = z2;
                final Modifier modifier5 = modifier4;
                final UserViewModel userViewModel7 = userViewModel4;
                final CoroutineScope coroutineScope3 = coroutineScope;
                composer2 = startRestartGroup;
                ScreenContainerKt.ScreenContainer(modifier4, true, false, function02, ComposableLambdaKt.rememberComposableLambda(1893843993, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PointsScreen$lambda$41;
                        PointsScreen$lambda$41 = PointsScreenKt.PointsScreen$lambda$41(PointsUIState.this, lazyListState2, userViewModel6, navigationViewModel, state2, navigatePointDetail, modifier5, coroutineScope3, dataUser, mutableState, collectAsState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PointsScreen$lambda$41;
                    }
                }, composer2, 54), composer2, ((i5 >> 9) & 14) | 24624, 4);
                if (PointsScreen$lambda$2(state).getShowBases()) {
                    composer2.startReplaceGroup(-1893231693);
                } else {
                    composer2.startReplaceGroup(-1871516627);
                    boolean changedInstance4 = composer2.changedInstance(userViewModel7);
                    Object rememberedValue11 = composer2.rememberedValue();
                    if (changedInstance4 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PointsScreen$lambda$43$lambda$42;
                                PointsScreen$lambda$43$lambda$42 = PointsScreenKt.PointsScreen$lambda$43$lambda$42(UserViewModel.this);
                                return PointsScreen$lambda$43$lambda$42;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue11);
                    }
                    final State state3 = state;
                    AndroidDialog_androidKt.Dialog((Function0) rememberedValue11, null, ComposableLambdaKt.rememberComposableLambda(1807624221, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit PointsScreen$lambda$46;
                            PointsScreen$lambda$46 = PointsScreenKt.PointsScreen$lambda$46(UserViewModel.this, state3, (Composer) obj, ((Integer) obj2).intValue());
                            return PointsScreen$lambda$46;
                        }
                    }, composer2, 54), composer2, 384, 2);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                userViewModel2 = userViewModel7;
                modifier3 = modifier4;
                z3 = z9;
            } else {
                pointsUIState = PointsUIState.Error.INSTANCE;
            }
            main = pointsUIState;
            changedInstance = startRestartGroup.changedInstance(coroutineScope2) | startRestartGroup.changedInstance(userViewModel4) | startRestartGroup.changedInstance(navigationViewModel) | (i11 != 256) | startRestartGroup.changed(rememberLazyListState);
            rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance) {
            }
            final UserViewModel userViewModel52 = userViewModel4;
            state = collectAsState;
            lazyListState = rememberLazyListState;
            final boolean z82 = z2;
            coroutineScope = coroutineScope2;
            Function0 function03 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PointsScreen$lambda$15$lambda$14;
                    PointsScreen$lambda$15$lambda$14 = PointsScreenKt.PointsScreen$lambda$15$lambda$14(CoroutineScope.this, userViewModel52, navigationViewModel, z82, lazyListState);
                    return PointsScreen$lambda$15$lambda$14;
                }
            };
            startRestartGroup.updateRememberedValue(function03);
            rememberedValue = function03;
            Function0 function022 = (Function0) rememberedValue;
            final PointsUIState pointsUIState22 = main;
            final LazyListState lazyListState22 = lazyListState;
            final UserViewModel userViewModel62 = userViewModel4;
            final State state22 = state;
            boolean z92 = z2;
            final Modifier modifier52 = modifier4;
            final UserViewModel userViewModel72 = userViewModel4;
            final CoroutineScope coroutineScope32 = coroutineScope;
            composer2 = startRestartGroup;
            ScreenContainerKt.ScreenContainer(modifier4, true, false, function022, ComposableLambdaKt.rememberComposableLambda(1893843993, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PointsScreen$lambda$41;
                    PointsScreen$lambda$41 = PointsScreenKt.PointsScreen$lambda$41(PointsUIState.this, lazyListState22, userViewModel62, navigationViewModel, state22, navigatePointDetail, modifier52, coroutineScope32, dataUser, mutableState, collectAsState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PointsScreen$lambda$41;
                }
            }, composer2, 54), composer2, ((i5 >> 9) & 14) | 24624, 4);
            if (PointsScreen$lambda$2(state).getShowBases()) {
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
            }
            userViewModel2 = userViewModel72;
            modifier3 = modifier4;
            z3 = z92;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            z3 = z;
            modifier3 = modifier;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PointsScreen$lambda$47;
                    PointsScreen$lambda$47 = PointsScreenKt.PointsScreen$lambda$47(NavigationViewModel.this, userViewModel2, z3, modifier3, dataUser, navigatePointDetail, navigateOffers, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PointsScreen$lambda$47;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PointsScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$15$lambda$14(CoroutineScope coroutineScope, UserViewModel userViewModel, NavigationViewModel navigationViewModel, boolean z, LazyListState lazyListState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PointsScreenKt$PointsScreen$7$1$1(userViewModel, navigationViewModel, z, coroutineScope, lazyListState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41(PointsUIState pointsUIState, LazyListState lazyListState, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final State state, final Function1 function1, Modifier modifier, final CoroutineScope coroutineScope, final DataStoreManager dataStoreManager, final MutableState mutableState, final State state2, ColumnScope ScreenContainer, Composer composer, int i) {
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
                ComposerKt.traceEventStart(1893843993, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous> (PointsScreen.kt:190)");
            }
            if (pointsUIState instanceof PointsUIState.NoData) {
                composer.startReplaceGroup(816070136);
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
                TextKt.m2803Text4IGK_g(Strings.no_data_error, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.Loading) {
                composer.startReplaceGroup(816346067);
                ComponentsKt.ProgressBar(ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null), null, 60, composer, 384, 2);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.Register) {
                composer.startReplaceGroup(816524255);
                ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableSingletons$PointsScreenKt.INSTANCE.m8265getLambda$76691099$composeApp_release(), composer, 3072, 7);
                ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-132691620, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PointsScreen$lambda$41$lambda$22;
                        PointsScreen$lambda$41$lambda$22 = PointsScreenKt.PointsScreen$lambda$41$lambda$22(UserViewModel.this, navigationViewModel, coroutineScope, dataStoreManager, mutableState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PointsScreen$lambda$41$lambda$22;
                    }
                }, composer, 54), composer, 3072, 7);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.Main) {
                composer.startReplaceGroup(818499885);
                final LoyaltyClientDTO data = ((PointsUIState.Main) pointsUIState).getData();
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean changedInstance = composer.changedInstance(data) | composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(state) | composer.changed(function1);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PointsScreen$lambda$41$lambda$35$lambda$34;
                            PointsScreen$lambda$41$lambda$35$lambda$34 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34(LoyaltyClientDTO.this, userViewModel, navigationViewModel, state, function1, (LazyListScope) obj);
                            return PointsScreen$lambda$41$lambda$35$lambda$34;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                LazyDslKt.LazyColumn(weight$default, lazyListState, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 508);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.OfflineOk) {
                composer.startReplaceGroup(827792724);
                ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-418370013, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PointsScreen$lambda$41$lambda$37;
                        PointsScreen$lambda$41$lambda$37 = PointsScreenKt.PointsScreen$lambda$41$lambda$37(State.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PointsScreen$lambda$41$lambda$37;
                    }
                }, composer, 54), composer, 3072, 7);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.NoInternet) {
                composer.startReplaceGroup(828710138);
                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m553backgroundbw27NRU$default);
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
                Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier wrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, wrapContentSize$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer);
                Updater.m3799setimpl(m3792constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_wifi(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(80)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), composer, 3504, 0);
                TextKt.m2803Text4IGK_g(Strings.lb_no_internet, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 438, 0, 131064);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (pointsUIState instanceof PointsUIState.Error) {
                composer.startReplaceGroup(829448558);
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor4);
                } else {
                    composer.useNode();
                }
                Composer m3792constructorimpl4 = Updater.m3792constructorimpl(composer);
                Updater.m3799setimpl(m3792constructorimpl4, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl4.getInserting() || !Intrinsics.areEqual(m3792constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    m3792constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    m3792constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3799setimpl(m3792constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                TextKt.m2803Text4IGK_g(Strings.error_intente_nuevamente, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(829711655);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v23 ??, still in use, count: 1, list:
          (r1v23 ?? I:java.lang.Object) from 0x01a1: INVOKE (r29v0 ?? I:androidx.compose.runtime.Composer), (r1v23 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:640)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit PointsScreen$lambda$41$lambda$22(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v23 ??, still in use, count: 1, list:
          (r1v23 ?? I:java.lang.Object) from 0x01a1: INVOKE (r29v0 ?? I:androidx.compose.runtime.Composer), (r1v23 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:640)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$22$lambda$21$lambda$18$lambda$17(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$22$lambda$21$lambda$20$lambda$19(UserViewModel userViewModel, NavigationViewModel navigationViewModel, CoroutineScope coroutineScope, MutableState mutableState, DataStoreManager dataStoreManager) {
        userViewModel.activeScheme(navigationViewModel, UserModel.INSTANCE.getIdUser(), PointsScreen$lambda$4(mutableState));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PointsScreenKt$PointsScreen$8$2$1$2$1$1(dataStoreManager, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34(final LoyaltyClientDTO loyaltyClientDTO, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, State state, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1117256115, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30;
                PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30(LoyaltyClientDTO.this, userViewModel, navigationViewModel, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30;
            }
        }), 3, null);
        final List<PointsHistoryDTO> historyPoints = PointsScreen$lambda$2(state).getHistoryPoints();
        if (historyPoints == null) {
            historyPoints = CollectionsKt.emptyList();
        }
        if (!historyPoints.isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$PointsScreenKt.INSTANCE.getLambda$134019432$composeApp_release(), 3, null);
            LazyListScope.items$default(LazyColumn, historyPoints.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-504179279, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33;
                    PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33(historyPoints, function1, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33;
                }
            }), 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30(final LoyaltyClientDTO loyaltyClientDTO, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1117256115, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PointsScreen.kt:254)");
            }
            ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1011003175, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$25;
                    PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$25 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$25(LoyaltyClientDTO.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$25;
                }
            }, composer, 54), composer, 3072, 7);
            ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1046331248, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29;
                    PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29(LoyaltyClientDTO.this, userViewModel, navigationViewModel, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29;
                }
            }, composer, 54), composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$25(LoyaltyClientDTO loyaltyClientDTO, BoxScope CardContainer, Composer composer, int i) {
        DrawableResource _01_nivel_querido;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1011003175, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PointsScreen.kt:255)");
            }
            float f = 8;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f));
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
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getESTRELLA(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(50)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            String valueOf = String.valueOf(loyaltyClientDTO.getPuntos());
            if (valueOf == null) {
                valueOf = "0";
            }
            TextKt.m2803Text4IGK_g(valueOf, (Modifier) null, ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), TextUnitKt.getSp(56), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
            SpacerKt.Spacer(PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), composer, 6);
            TextKt.m2803Text4IGK_g(Strings.lb_puntos, (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2803Text4IGK_g(Strings.lb_puntos_valen + loyaltyClientDTO.getEquivalencia(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 0, 130512);
            float f2 = 4;
            TextKt.m2803Text4IGK_g(Strings.lb_cliente, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 130512);
            TextKt.m2803Text4IGK_g(loyaltyClientDTO.getNombres() + ServerSentEventKt.SPACE + loyaltyClientDTO.getApellidos(), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 0, 130512);
            TextKt.m2803Text4IGK_g(Strings.lb_numero_asociado, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 130512);
            TextKt.m2803Text4IGK_g(loyaltyClientDTO.getTelefono(), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
            TextKt.m2803Text4IGK_g(Strings.lb_acumulado_compra, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 130512);
            TextKt.m2803Text4IGK_g(Util.toPrecio$default(Util.INSTANCE, loyaltyClientDTO.getAcumuladoCompra(), null, 1, null), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
            TextKt.m2803Text4IGK_g(Strings.lb_tipo_cliente, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f2), 7, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7184getLefte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 130512);
            int i2 = WhenMappings.$EnumSwitchMapping$0[RangeLoyalty.INSTANCE.getScheme(loyaltyClientDTO.getEsquemaNombre()).ordinal()];
            if (i2 == 1) {
                _01_nivel_querido = Drawable0_commonMainKt.get_01_NIVEL_QUERIDO(Res.drawable.INSTANCE);
            } else if (i2 == 2) {
                _01_nivel_querido = Drawable0_commonMainKt.get_02_NIVEL_FAVORITO(Res.drawable.INSTANCE);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                _01_nivel_querido = Drawable0_commonMainKt.get_03_NIVEL_EXCLUSIVO(Res.drawable.INSTANCE);
            }
            ImageKt.Image(ImageResourcesKt.painterResource(_01_nivel_querido, composer, 0), (String) null, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            TextKt.m2803Text4IGK_g(RangeLoyalty.INSTANCE.compareScheme(loyaltyClientDTO.getEsquemaNombre(), loyaltyClientDTO.getAcumuladoCompra()), (Modifier) null, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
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
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29(LoyaltyClientDTO loyaltyClientDTO, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1046331248, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PointsScreen.kt:380)");
            }
            float f = 8;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            TextKt.m2803Text4IGK_g(Strings.lb_muestra_qr, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 196662, 0, 130524);
            ImageKt.m610Image5hnEew(ImageDecodersKt.decodeToImageBitmap(SharedConfiguration_androidKt.generateBarcode$default(loyaltyClientDTO.getTelefono(), 0, 0, 6, null)), null, null, null, null, 0.0f, null, 0, composer, 48, 252);
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(25)), 0.0f, 1, null), composer, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean changedInstance = composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                        PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(UserViewModel.this, navigationViewModel);
                        return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            TextKt.m2803Text4IGK_g(Strings.accion_consulta_bases, ClickableKt.m587clickableXHw0xAI$default(companion, false, null, null, (Function0) rememberedValue, 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 6, 1572864, 65532);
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
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(UserViewModel userViewModel, NavigationViewModel navigationViewModel) {
        userViewModel.getBases(navigationViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33(List list, final Function1 function1, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-504179279, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PointsScreen.kt:425)");
            }
            final PointsHistoryDTO pointsHistoryDTO = (PointsHistoryDTO) list.get(i);
            boolean changed = composer.changed(function1) | composer.changed(pointsHistoryDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                        PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31 = PointsScreenKt.PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1.this, pointsHistoryDTO);
                        return PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ItemsKt.PointsTransactionItem(pointsHistoryDTO, (Function0) rememberedValue, composer, 0);
            SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(1)), 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1 function1, PointsHistoryDTO pointsHistoryDTO) {
        function1.invoke(pointsHistoryDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$41$lambda$37(State state, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-418370013, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous>.<anonymous> (PointsScreen.kt:435)");
            }
            float f = 8;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            TextKt.m2803Text4IGK_g(Strings.lb_muestra_qr, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 196662, 0, 130524);
            String PointsScreen$lambda$6 = PointsScreen$lambda$6(state);
            Intrinsics.checkNotNull(PointsScreen$lambda$6);
            ImageKt.m610Image5hnEew(ImageDecodersKt.decodeToImageBitmap(SharedConfiguration_androidKt.generateBarcode$default(PointsScreen$lambda$6, 0, 0, 6, null)), null, null, null, null, 0.0f, null, 0, composer, 48, 252);
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(25)), 0.0f, 1, null), composer, 6);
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
    public static final Unit PointsScreen$lambda$43$lambda$42(UserViewModel userViewModel) {
        userViewModel.cerrarBases();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$46(final UserViewModel userViewModel, State state, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1807624221, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsScreen.<anonymous> (PointsScreen.kt:485)");
            }
            String basesPromo = PointsScreen$lambda$2(state).getBasesPromo();
            boolean changedInstance = composer.changedInstance(userViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PointsScreen$lambda$46$lambda$45$lambda$44;
                        PointsScreen$lambda$46$lambda$45$lambda$44 = PointsScreenKt.PointsScreen$lambda$46$lambda$45$lambda$44(UserViewModel.this);
                        return PointsScreen$lambda$46$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            FullScreenImageViewerKt.FullScreenImageViewer(basesPromo, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsScreen$lambda$46$lambda$45$lambda$44(UserViewModel userViewModel) {
        userViewModel.cerrarBases();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserState PointsScreen$lambda$2(State<UserState> state) {
        return state.getValue();
    }

    private static final String PointsScreen$lambda$6(State<String> state) {
        return state.getValue();
    }

    private static final boolean PointsScreen$lambda$7(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
