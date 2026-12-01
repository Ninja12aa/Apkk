package com.grupopakar.zapateriaspakarapp;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.DrawerState;
import androidx.compose.material3.DrawerValue;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.NavigationDrawerKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogAppKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt;
import com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.NavigationEventHandler;
import com.grupopakar.zapateriaspakarapp.utils.Search;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import io.ktor.sse.ServerSentEventKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: App.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"App", "", "conexion", "", "preferencesDataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "(ZLandroidx/datastore/core/DataStore;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "stateNav", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "userName", "", "initialSaved", "colorFav", "idUser", "qtyBag", "", "totalBag", "", "totalBagPurchase", "idOrderPurchase", "idOrderPurchaseNow", "linkMercadoPago", "linkPayPal", "linkAplazo", "linkKueski", "typeSend", "typeSendNow", "idStore", "addressStore"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AppKt {

    /* compiled from: App.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Screen.values().length];
            try {
                iArr[Screen.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Screen.PURCHASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Screen.CONFIGURATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Screen.BAG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Screen.PURCHASE_DETAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Screen.REFUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Screen.INVOICING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Screen.ADDRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Screen.ADDRESS_ADD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Screen.ADDRESS_SELECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Screen.ACCOUNT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Screen.POINTS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Screen.WEB_VIEW.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Screen.PRODUCT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Screen.NOTIFICATIONS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Screen.STORES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Screen.POINTS_DETAIL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Screen.HELP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$61(boolean z, DataStore dataStore, int i, int i2, Composer composer, int i3) {
        App(z, dataStore, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void App(boolean z, final DataStore<Preferences> preferencesDataStore, Composer composer, final int i, final int i2) {
        final boolean z2;
        int i3;
        CreationExtras.Empty empty;
        Intrinsics.checkNotNullParameter(preferencesDataStore, "preferencesDataStore");
        Composer startRestartGroup = composer.startRestartGroup(-2018784674);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (startRestartGroup.changed(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(preferencesDataStore) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            boolean z3 = i4 != 0 ? true : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2018784674, i3, -1, "com.grupopakar.zapateriaspakarapp.App (App.kt:76)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        NavigationViewModel App$lambda$1$lambda$0;
                        App$lambda$1$lambda$0 = AppKt.App$lambda$1$lambda$0((CreationExtras) obj);
                        return App$lambda$1$lambda$0;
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
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NavigationViewModel.class);
            InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
            initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(NavigationViewModel.class), function1);
            ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
            if (current instanceof HasDefaultViewModelProviderFactory) {
                empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
            } else {
                empty = CreationExtras.Empty.INSTANCE;
            }
            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavigationViewModel navigationViewModel = (NavigationViewModel) viewModel;
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], startRestartGroup, 0);
            final DataStoreManager dataStoreManager = new DataStoreManager(preferencesDataStore);
            final Screen rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(rememberNavController, startRestartGroup, 48);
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
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            final State collectAsState = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new SnackbarHostState();
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final SnackbarHostState snackbarHostState = (SnackbarHostState) rememberedValue3;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState = (MutableState) rememberedValue4;
            final SheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, startRestartGroup, 6, 2);
            final float top = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getTop();
            boolean changedInstance = startRestartGroup.changedInstance(dataStoreManager);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (Function2) new AppKt$App$1$1(dataStoreManager, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, (Function2) rememberedValue5, 3, null);
            State collectAsState2 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getNOMBRE_USUARIO(), ""), "", null, startRestartGroup, 48, 2);
            final State collectAsState3 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getINICIAL(), ""), "", null, startRestartGroup, 48, 2);
            final State collectAsState4 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getCOLOR_FAV(), ""), "", null, startRestartGroup, 48, 2);
            final State collectAsState5 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_USUARIO(), ""), "", null, startRestartGroup, 48, 2);
            final DrawerState rememberDrawerState = NavigationDrawerKt.rememberDrawerState(DrawerValue.Closed, null, startRestartGroup, 6, 2);
            final List listOf = CollectionsKt.listOf((Object[]) new Screen[]{Screen.START, Screen.NEWS, Screen.SEARCH, Screen.FAVORITES, Screen.OFFERS, Screen.POINTS, Screen.NOTIFICATIONS, Screen.HELP, Screen.CONFIGURATIONS});
            final List listOf2 = CollectionsKt.listOf((Object[]) new Screen[]{Screen.LOGIN, Screen.SEARCH, Screen.PRODUCT_SHOTS, Screen.PAYMENT_METHOD, Screen.PAYMENT_WEB_VIEW, Screen.WEB_VIEW, Screen.UPDATE_SCREEN});
            PurchaseModel.INSTANCE.setPurchase(App$lambda$10(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getQTY_BAG(), 0), 0, null, startRestartGroup, 48, 2)), App$lambda$11(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTOTAL_BAG(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, startRestartGroup, 48, 2)), App$lambda$12(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTOTAL_BAG_PURCHASE(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, startRestartGroup, 48, 2)), App$lambda$13(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$14(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE_NOW(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$15(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getLINK_MERCADO_PAGO(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$16(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getLINK_PAYPAL(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$17(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getLINK_APLAZO(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$18(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getLINK_KUESKI(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$19(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTYPE_SEND(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$20(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTYPE_SEND_NOW(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$21(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_STORE(), ""), "", null, startRestartGroup, 48, 2)), App$lambda$22(SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getADDRESS_STORE(), ""), "", null, startRestartGroup, 48, 2)));
            Unit unit = Unit.INSTANCE;
            boolean changedInstance2 = startRestartGroup.changedInstance(navigationViewModel) | startRestartGroup.changedInstance(context);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = (Function2) new AppKt$App$2$1(navigationViewModel, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 6);
            Unit unit2 = Unit.INSTANCE;
            boolean changedInstance3 = startRestartGroup.changedInstance(navigationViewModel);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = (Function2) new AppKt$App$3$1(navigationViewModel, mutableState, snackbarHostState, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 6);
            NavigationEventHandler navigationEventHandler = NavigationEventHandler.INSTANCE;
            boolean changedInstance4 = startRestartGroup.changedInstance(rememberNavController);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = (Function2) new AppKt$App$4$1(rememberNavController, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            EffectsKt.LaunchedEffect(navigationEventHandler, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 0);
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) App$lambda$6(collectAsState2), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
            final String str2 = str == null ? "" : str;
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue9;
            final boolean z4 = z3;
            NavigationDrawerKt.m2395ModalNavigationDrawerFHprtrg(ComposableLambdaKt.rememberComposableLambda(-310135177, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$29;
                    App$lambda$29 = AppKt.App$lambda$29(NavHostController.this, rememberDrawerState, str2, top, collectAsState4, collectAsState5, collectAsState3, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$29;
                }
            }, startRestartGroup, 54), null, rememberDrawerState, CollectionsKt.contains(listOf, rememberCurrentScreen), 0L, ComposableLambdaKt.rememberComposableLambda(1388370684, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$60;
                    App$lambda$60 = AppKt.App$lambda$60(listOf2, rememberCurrentScreen, rememberNavController, listOf, coroutineScope, rememberDrawerState, mutableState2, snackbarHostState, mutableState, navigationViewModel, dataStoreManager, z4, top, rememberModalBottomSheetState, collectAsState, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$60;
                }
            }, startRestartGroup, 54), startRestartGroup, 196614, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$61;
                    App$lambda$61 = AppKt.App$lambda$61(z2, preferencesDataStore, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$61;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationViewModel App$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new NavigationViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$29(NavHostController navHostController, DrawerState drawerState, String str, float f, State state, State state2, State state3, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-310135177, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous> (App.kt:181)");
            }
            Util util = Util.INSTANCE;
            String App$lambda$8 = App$lambda$8(state);
            if (App$lambda$8.length() == 0) {
                App$lambda$8 = "#FFFFFF";
            }
            long m8591hexToColorvNxB06k = util.m8591hexToColorvNxB06k(App$lambda$8);
            String App$lambda$9 = App$lambda$9(state2);
            String App$lambda$7 = App$lambda$7(state3);
            if (App$lambda$7.length() == 0) {
                App$lambda$7 = String.valueOf(StringsKt.firstOrNull(str));
            }
            NavigationMenuKt.m8531DrawerContentWKfPSdo(navHostController, drawerState, str, App$lambda$7, m8591hexToColorvNxB06k, App$lambda$9, f, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60(final List list, final Screen screen, final NavHostController navHostController, final List list2, final CoroutineScope coroutineScope, final DrawerState drawerState, final MutableState mutableState, final SnackbarHostState snackbarHostState, final MutableState mutableState2, final NavigationViewModel navigationViewModel, final DataStoreManager dataStoreManager, final boolean z, final float f, final SheetState sheetState, final State state, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1388370684, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous> (App.kt:192)");
            }
            ScaffoldKt.m2518ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-702444352, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$60$lambda$45;
                    App$lambda$60$lambda$45 = AppKt.App$lambda$60$lambda$45(list, screen, navHostController, list2, coroutineScope, drawerState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$60$lambda$45;
                }
            }, composer, 54), null, ComposableLambdaKt.rememberComposableLambda(744136514, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$60$lambda$47;
                    App$lambda$60$lambda$47 = AppKt.App$lambda$60$lambda$47(SnackbarHostState.this, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$60$lambda$47;
                }
            }, composer, 54), null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1696524107, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit App$lambda$60$lambda$59;
                    App$lambda$60$lambda$59 = AppKt.App$lambda$60$lambda$59(NavigationViewModel.this, navHostController, dataStoreManager, z, f, sheetState, coroutineScope, state, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return App$lambda$60$lambda$59;
                }
            }, composer, 54), composer, 805309488, 501);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45(List list, final Screen screen, final NavHostController navHostController, final List list2, final CoroutineScope coroutineScope, final DrawerState drawerState, final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-702444352, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous> (App.kt:194)");
            }
            if (CollectionsKt.contains(list, screen)) {
                composer.startReplaceGroup(-1448746910);
            } else {
                composer.startReplaceGroup(-1438719588);
                AppBarKt.m1882TopAppBarGHTll3U(ComposableLambdaKt.rememberComposableLambda(-1441730473, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit App$lambda$60$lambda$45$lambda$39;
                        App$lambda$60$lambda$45$lambda$39 = AppKt.App$lambda$60$lambda$45$lambda$39(Screen.this, navHostController, (Composer) obj, ((Integer) obj2).intValue());
                        return App$lambda$60$lambda$45$lambda$39;
                    }
                }, composer, 54), null, ComposableLambdaKt.rememberComposableLambda(1985309461, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit App$lambda$60$lambda$45$lambda$44;
                        App$lambda$60$lambda$45$lambda$44 = AppKt.App$lambda$60$lambda$45$lambda$44(list2, screen, coroutineScope, drawerState, navHostController, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return App$lambda$60$lambda$45$lambda$44;
                    }
                }, composer, 54), null, 0.0f, null, TopAppBarDefaults.INSTANCE.m2973mediumTopAppBarColorszjMxDiM(ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), 0L, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer, (TopAppBarDefaults.$stable << 15) | 28038, 2), null, composer, 390, 186);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    public static final Unit App$lambda$60$lambda$45$lambda$39(final Screen screen, final NavHostController navHostController, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        Composer composer2;
        boolean z;
        int i4;
        ?? r10;
        Composer composer3;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1441730473, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous>.<anonymous> (App.kt:197)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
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
            switch (screen == null ? -1 : WhenMappings.$EnumSwitchMapping$0[screen.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str2 = "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo";
                    str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    i2 = -1;
                    composer.startReplaceGroup(275790292);
                    i3 = 8;
                    TextKt.m2803Text4IGK_g(screen.getTitle(), RowScope.weight$default(rowScopeInstance, rowScopeInstance.align(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), Alignment.INSTANCE.getCenterVertically()), 1.0f, false, 2, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 384, 1572864, 65016);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    composer2 = composer;
                    z = false;
                    i4 = 5;
                    r10 = z;
                    break;
                case 14:
                case 15:
                case 16:
                case 17:
                    str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str2 = "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo";
                    str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    i2 = -1;
                    composer.startReplaceGroup(276434379);
                    ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getLogo_toolbar(Res.drawable.INSTANCE), composer, 0), (String) null, PaddingKt.m1044padding3ABfNKs(RowScope.weight$default(rowScopeInstance, rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), 1.0f, false, 2, null), Dp.m7297constructorimpl(8)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, MenuKt.InTransitionDuration);
                    composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    i3 = 8;
                    z = false;
                    composer2 = composer;
                    i4 = 5;
                    r10 = z;
                    break;
                case 18:
                    composer.startReplaceGroup(276930534);
                    Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
                    Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(60)), Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m552backgroundbw27NRU);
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
                    Updater.m3799setimpl(m3792constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str2 = "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo";
                    IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_support(Res.drawable.INSTANCE), composer, 0), (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(4)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    i2 = -1;
                    TextKt.m2803Text4IGK_g(Strings.lb_asistente, (Modifier) null, 0L, TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3078, 0, 131062);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    composer2 = composer;
                    r10 = 0;
                    i4 = 5;
                    i3 = 8;
                    break;
                default:
                    str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str2 = "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo";
                    str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    i3 = 8;
                    i2 = -1;
                    composer2 = composer;
                    composer2.startReplaceGroup(278279778);
                    r10 = 0;
                    i4 = 5;
                    List listOf = CollectionsKt.listOf((Object[]) new String[]{Strings.lb_buscar_pakar, Strings.lb_zap_nuevos, Strings.lb_busca_claves, Strings.lb_rec_casa, Strings.lb_paga_app, Strings.lb_rec_suc});
                    Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean changedInstance = composer2.changedInstance(navHostController);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33;
                                App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33 = AppKt.App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33(NavHostController.this);
                                return App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComponentsKt.SearchbarAutoScroll(listOf, weight$default2, 0L, (Function0) rememberedValue, composer, 6, 4);
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    break;
            }
            if (screen == Screen.HELP || screen == Screen.ADDRESS_SELECT || screen == Screen.ADDRESS || screen == Screen.ADDRESS_ADD || screen == Screen.STORES) {
                composer2.startReplaceGroup(265326831);
            } else {
                composer2.startReplaceGroup(279630231);
                int qtyBag = PurchaseModel.INSTANCE.getQtyBag();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, str2);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r10);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, r10);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer.useNode();
                }
                Composer m3792constructorimpl4 = Updater.m3792constructorimpl(composer);
                Updater.m3799setimpl(m3792constructorimpl4, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl4.getInserting() || !Intrinsics.areEqual(m3792constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    m3792constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    m3792constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3799setimpl(m3792constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                if (qtyBag > 0) {
                    composer2.startReplaceGroup(-2116878019);
                    TextKt.m2803Text4IGK_g(String.valueOf(qtyBag), PaddingKt.m1044padding3ABfNKs(ClipKt.clip(BackgroundKt.m552backgroundbw27NRU(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), ColorsApp.INSTANCE.m8384getRed0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), Dp.m7297constructorimpl(i4)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), TextUnitKt.getSp(i3), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(i3), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 6, 130032);
                    composer.endReplaceGroup();
                    composer3 = composer;
                } else {
                    composer3 = composer;
                    composer3.startReplaceGroup(-2131328080);
                    composer.endReplaceGroup();
                }
                boolean changedInstance2 = composer3.changedInstance(navHostController) | composer3.changed(screen == null ? i2 : screen.ordinal());
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35;
                            App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35 = AppKt.App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35(NavHostController.this, screen);
                            return App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                IconButtonKt.IconButton((Function0) rememberedValue2, null, false, null, null, ComposableSingletons$AppKt.INSTANCE.getLambda$427350261$composeApp_release(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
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
    public static final Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Search.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33$lambda$32;
                App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33$lambda$32 = AppKt.App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33$lambda$32((NavOptionsBuilder) obj);
                return App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33$lambda$32;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$34$lambda$33$lambda$32(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.setLaunchSingleTop(true);
        navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35(NavHostController navHostController, Screen screen) {
        UtilComposeKt.safeNavigate$default(navHostController, Screen.BAG, screen, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45$lambda$44(List list, Screen screen, final CoroutineScope coroutineScope, final DrawerState drawerState, final NavHostController navHostController, final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1985309461, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous>.<anonymous> (App.kt:290)");
            }
            if (!CollectionsKt.contains(list, screen)) {
                composer.startReplaceGroup(-1639637921);
                boolean changedInstance = composer.changedInstance(navHostController);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit App$lambda$60$lambda$45$lambda$44$lambda$43$lambda$42;
                            App$lambda$60$lambda$45$lambda$44$lambda$43$lambda$42 = AppKt.App$lambda$60$lambda$45$lambda$44$lambda$43$lambda$42(MutableState.this, navHostController);
                            return App$lambda$60$lambda$45$lambda$44$lambda$43$lambda$42;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, null, ComposableSingletons$AppKt.INSTANCE.getLambda$1109980596$composeApp_release(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1640394569);
                boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changed(drawerState);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit App$lambda$60$lambda$45$lambda$44$lambda$41$lambda$40;
                            App$lambda$60$lambda$45$lambda$44$lambda$41$lambda$40 = AppKt.App$lambda$60$lambda$45$lambda$44$lambda$41$lambda$40(CoroutineScope.this, drawerState);
                            return App$lambda$60$lambda$45$lambda$44$lambda$41$lambda$40;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                IconButtonKt.IconButton((Function0) rememberedValue2, null, false, null, null, ComposableSingletons$AppKt.INSTANCE.getLambda$1278606877$composeApp_release(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45$lambda$44$lambda$41$lambda$40(CoroutineScope coroutineScope, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppKt$App$6$1$2$1$1$1(drawerState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$45$lambda$44$lambda$43$lambda$42(MutableState mutableState, NavHostController navHostController) {
        Function0 function0 = (Function0) mutableState.getValue();
        if (function0 != null) {
            function0.invoke();
        } else if (navHostController.getPreviousBackStackEntry() != null) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$47(SnackbarHostState snackbarHostState, final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(744136514, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous> (App.kt:332)");
            }
            SnackbarHostKt.SnackbarHost(snackbarHostState, null, ComposableLambdaKt.rememberComposableLambda(-1041952817, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit App$lambda$60$lambda$47$lambda$46;
                    App$lambda$60$lambda$47$lambda$46 = AppKt.App$lambda$60$lambda$47$lambda$46(MutableState.this, (SnackbarData) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return App$lambda$60$lambda$47$lambda$46;
                }
            }, composer, 54), composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$47$lambda$46(MutableState mutableState, SnackbarData data, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(data) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1041952817, i2, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous>.<anonymous> (App.kt:333)");
            }
            SnackbarMessage snackbarMessage = (SnackbarMessage) mutableState.getValue();
            SnackbarType type = snackbarMessage != null ? snackbarMessage.getType() : null;
            SnackbarKt.m2639SnackbarsDKtq54(data, null, false, null, type != null ? type.getBackground() : ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, 0L, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), composer, (i2 & 14) | 100859904, 206);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59(final NavigationViewModel navigationViewModel, NavHostController navHostController, DataStoreManager dataStoreManager, boolean z, float f, final SheetState sheetState, final CoroutineScope coroutineScope, final State state, final MutableState mutableState, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(paddingValues) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1696524107, i2, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous> (App.kt:343)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.m553backgroundbw27NRU$default(PaddingKt.padding(Modifier.INSTANCE, paddingValues), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), 0.0f, 1, null);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit App$lambda$60$lambda$59$lambda$49$lambda$48;
                        App$lambda$60$lambda$59$lambda$49$lambda$48 = AppKt.App$lambda$60$lambda$59$lambda$49$lambda$48(MutableState.this, (Function0) obj);
                        return App$lambda$60$lambda$59$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            NavigationMenuKt.m8533NavigationHostPfoAEA0(navigationViewModel, navHostController, fillMaxSize$default, dataStoreManager, z, f, (Function1) rememberedValue, composer, 1572864, 0);
            if (!App$lambda$2(state).getShowBottomDialog() || App$lambda$2(state).getContentBottomDialog() == null) {
                composer.startReplaceGroup(-2043945673);
            } else {
                composer.startReplaceGroup(-2024934613);
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changed(sheetState) | composer.changedInstance(navigationViewModel);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit App$lambda$60$lambda$59$lambda$51$lambda$50;
                            App$lambda$60$lambda$59$lambda$51$lambda$50 = AppKt.App$lambda$60$lambda$59$lambda$51$lambda$50(CoroutineScope.this, sheetState, navigationViewModel);
                            return App$lambda$60$lambda$59$lambda$51$lambda$50;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                BottonDialogAppKt.BottonDialogApp(sheetState, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(861859920, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit App$lambda$60$lambda$59$lambda$52;
                        App$lambda$60$lambda$59$lambda$52 = AppKt.App$lambda$60$lambda$59$lambda$52(State.this, (Composer) obj, ((Integer) obj2).intValue());
                        return App$lambda$60$lambda$59$lambda$52;
                    }
                }, composer, 54), composer, 384, 0);
                Unit unit = Unit.INSTANCE;
                boolean changed = composer.changed(sheetState);
                AppKt$App$6$3$4$1 rememberedValue3 = composer.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new AppKt$App$6$3$4$1(sheetState, null);
                    composer.updateRememberedValue(rememberedValue3);
                }
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 6);
            }
            composer.endReplaceGroup();
            boolean showDialog = App$lambda$2(state).getShowDialog();
            boolean showProgressBarDialog = App$lambda$2(state).getShowProgressBarDialog();
            String title = App$lambda$2(state).getTitle();
            boolean dismissOnBackPress = App$lambda$2(state).getDismissOnBackPress();
            boolean dismissOnClickOutside = App$lambda$2(state).getDismissOnClickOutside();
            boolean changed2 = composer.changed(state);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit App$lambda$60$lambda$59$lambda$55$lambda$54;
                        App$lambda$60$lambda$59$lambda$55$lambda$54 = AppKt.App$lambda$60$lambda$59$lambda$55$lambda$54(State.this);
                        return App$lambda$60$lambda$59$lambda$55$lambda$54;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            boolean changed3 = composer.changed(state);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit App$lambda$60$lambda$59$lambda$57$lambda$56;
                        App$lambda$60$lambda$59$lambda$57$lambda$56 = AppKt.App$lambda$60$lambda$59$lambda$57$lambda$56(State.this);
                        return App$lambda$60$lambda$59$lambda$57$lambda$56;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            DialogAppKt.DialogApp(navigationViewModel, showDialog, showProgressBarDialog, function0, (Function0) rememberedValue5, dismissOnBackPress, dismissOnClickOutside, title, ComposableLambdaKt.rememberComposableLambda(-635286523, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.AppKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit App$lambda$60$lambda$59$lambda$58;
                    App$lambda$60$lambda$59$lambda$58 = AppKt.App$lambda$60$lambda$59$lambda$58(State.this, (Composer) obj, ((Integer) obj2).intValue());
                    return App$lambda$60$lambda$59$lambda$58;
                }
            }, composer, 54), composer, 100663296, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$49$lambda$48(MutableState mutableState, Function0 function0) {
        mutableState.setValue(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$51$lambda$50(CoroutineScope coroutineScope, SheetState sheetState, NavigationViewModel navigationViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppKt$App$6$3$2$1$1(sheetState, navigationViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$52(State state, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(861859920, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous>.<anonymous> (App.kt:362)");
            }
            Function2<Composer, Integer, Unit> contentBottomDialog = App$lambda$2(state).getContentBottomDialog();
            if (contentBottomDialog == null) {
                composer.startReplaceGroup(354433065);
            } else {
                composer.startReplaceGroup(-681303336);
                contentBottomDialog.invoke(composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$55$lambda$54(State state) {
        App$lambda$2(state).getOnDismiss().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$57$lambda$56(State state) {
        App$lambda$2(state).getOnAccept().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$60$lambda$59$lambda$58(State state, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-635286523, i, -1, "com.grupopakar.zapateriaspakarapp.App.<anonymous>.<anonymous>.<anonymous> (App.kt:380)");
            }
            Function2<Composer, Integer, Unit> content = App$lambda$2(state).getContent();
            if (content == null) {
                composer.startReplaceGroup(2100102740);
            } else {
                composer.startReplaceGroup(-624991411);
                content.invoke(composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final AppUiState App$lambda$2(State<AppUiState> state) {
        return state.getValue();
    }

    private static final String App$lambda$6(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$7(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$8(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$9(State<String> state) {
        return state.getValue();
    }

    private static final int App$lambda$10(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final double App$lambda$11(State<Double> state) {
        return state.getValue().doubleValue();
    }

    private static final double App$lambda$12(State<Double> state) {
        return state.getValue().doubleValue();
    }

    private static final String App$lambda$13(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$14(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$15(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$16(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$17(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$18(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$19(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$20(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$21(State<String> state) {
        return state.getValue();
    }

    private static final String App$lambda$22(State<String> state) {
        return state.getValue();
    }
}
