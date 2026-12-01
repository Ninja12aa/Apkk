package com.grupopakar.zapateriaspakarapp.ui.components;

import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FavoriteBorderKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material3.DrawerState;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationDrawerKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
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
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgument;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.ComposeNavigator;
import androidx.navigation.compose.ComposeNavigatorDestinationBuilder;
import androidx.navigation.compose.NavHostKt;
import androidx.navigation.serialization.RouteDeserializerKt;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.AddressScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.BagScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.FavoritesScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.ListProductsScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.NewsScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.NotificationsScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.OffersScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PurchaseDetailScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.PurchaseScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.RefundScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt;
import com.grupopakar.zapateriaspakarapp.screens.WebViewGeneralScreenKt;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.utils.Account;
import com.grupopakar.zapateriaspakarapp.utils.Address;
import com.grupopakar.zapateriaspakarapp.utils.AddressAdd;
import com.grupopakar.zapateriaspakarapp.utils.AddressSelect;
import com.grupopakar.zapateriaspakarapp.utils.Bag;
import com.grupopakar.zapateriaspakarapp.utils.Categories;
import com.grupopakar.zapateriaspakarapp.utils.Configuration;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Favorites;
import com.grupopakar.zapateriaspakarapp.utils.Help;
import com.grupopakar.zapateriaspakarapp.utils.Home;
import com.grupopakar.zapateriaspakarapp.utils.Invoicing;
import com.grupopakar.zapateriaspakarapp.utils.ListProducts;
import com.grupopakar.zapateriaspakarapp.utils.Login;
import com.grupopakar.zapateriaspakarapp.utils.News;
import com.grupopakar.zapateriaspakarapp.utils.Notifications;
import com.grupopakar.zapateriaspakarapp.utils.Offers;
import com.grupopakar.zapateriaspakarapp.utils.PaymentMethod;
import com.grupopakar.zapateriaspakarapp.utils.PaymentWebView;
import com.grupopakar.zapateriaspakarapp.utils.Points;
import com.grupopakar.zapateriaspakarapp.utils.PointsDetail;
import com.grupopakar.zapateriaspakarapp.utils.Product;
import com.grupopakar.zapateriaspakarapp.utils.ProductsShots;
import com.grupopakar.zapateriaspakarapp.utils.Purchase;
import com.grupopakar.zapateriaspakarapp.utils.PurchaseDetail;
import com.grupopakar.zapateriaspakarapp.utils.Refund;
import com.grupopakar.zapateriaspakarapp.utils.Search;
import com.grupopakar.zapateriaspakarapp.utils.Stores;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Update;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.utils.WebView;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: NavigationMenu.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001a\u0010\u000e\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aG\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"NavigationHost", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "conexion", "", "alturaSB", "Landroidx/compose/ui/unit/Dp;", "setOnBackClick", "Lkotlin/Function1;", "Lkotlin/Function0;", "NavigationHost-PfoAEA0", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Landroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;ZFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DrawerContent", "drawerState", "Landroidx/compose/material3/DrawerState;", "primerNombre", "", "inicial", "colorSaved", "Landroidx/compose/ui/graphics/Color;", "idUser", "DrawerContent-WKfPSdo", "(Landroidx/navigation/NavHostController;Landroidx/compose/material3/DrawerState;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "HeaderMenu", "onClick", "color", "HeaderMenu-QlLuJjg", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;JFLandroidx/compose/runtime/Composer;I)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NavigationMenuKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$226(NavHostController navHostController, DrawerState drawerState, String str, String str2, long j, String str3, float f, int i, Composer composer, int i2) {
        m8531DrawerContentWKfPSdo(navHostController, drawerState, str, str2, j, str3, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderMenu_QlLuJjg$lambda$231(Function0 function0, String str, String str2, long j, float f, int i, Composer composer, int i2) {
        m8532HeaderMenuQlLuJjg(function0, str, str2, j, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$197(NavigationViewModel navigationViewModel, NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, boolean z, float f, Function1 function1, int i, int i2, Composer composer, int i3) {
        m8533NavigationHostPfoAEA0(navigationViewModel, navHostController, modifier, dataStoreManager, z, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: NavigationHost-PfoAEA0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8533NavigationHostPfoAEA0(final NavigationViewModel navigationViewModel, final NavHostController navController, Modifier modifier, final DataStoreManager dataUser, boolean z, final float f, final Function1<? super Function0<Unit>, Unit> setOnBackClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(setOnBackClick, "setOnBackClick");
        Composer startRestartGroup = composer.startRestartGroup(-133894151);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navController) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(dataUser) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changed(f) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i3 |= startRestartGroup.changedInstance(setOnBackClick) ? 1048576 : 524288;
                }
                if (!startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    z3 = z2;
                } else {
                    Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    boolean z4 = i4 != 0 ? true : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-133894151, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost (NavigationMenu.kt:135)");
                    }
                    int i6 = (i3 >> 3) & 14;
                    final Screen rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, i6 | 48);
                    Home home = Home.INSTANCE;
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                EnterTransition NavigationHost_PfoAEA0$lambda$1$lambda$0;
                                NavigationHost_PfoAEA0$lambda$1$lambda$0 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$1$lambda$0((AnimatedContentTransitionScope) obj);
                                return NavigationHost_PfoAEA0$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                ExitTransition NavigationHost_PfoAEA0$lambda$3$lambda$2;
                                NavigationHost_PfoAEA0$lambda$3$lambda$2 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$3$lambda$2((AnimatedContentTransitionScope) obj);
                                return NavigationHost_PfoAEA0$lambda$3$lambda$2;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    Function1 function12 = (Function1) rememberedValue2;
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                EnterTransition NavigationHost_PfoAEA0$lambda$5$lambda$4;
                                NavigationHost_PfoAEA0$lambda$5$lambda$4 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$5$lambda$4((AnimatedContentTransitionScope) obj);
                                return NavigationHost_PfoAEA0$lambda$5$lambda$4;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function13 = (Function1) rememberedValue3;
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                ExitTransition NavigationHost_PfoAEA0$lambda$7$lambda$6;
                                NavigationHost_PfoAEA0$lambda$7$lambda$6 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$7$lambda$6((AnimatedContentTransitionScope) obj);
                                return NavigationHost_PfoAEA0$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function14 = (Function1) rememberedValue4;
                    boolean changedInstance = startRestartGroup.changedInstance(navigationViewModel) | ((57344 & i3) == 16384) | ((i3 & 896) == 256) | startRestartGroup.changedInstance(dataUser) | startRestartGroup.changedInstance(navController) | startRestartGroup.changed(rememberCurrentScreen != null ? rememberCurrentScreen.ordinal() : -1) | ((458752 & i3) == 131072) | ((i3 & 3670016) == 1048576);
                    Object rememberedValue5 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        final boolean z5 = z4;
                        final Modifier modifier5 = modifier4;
                        Function1 function15 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195;
                                NavigationHost_PfoAEA0$lambda$196$lambda$195 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195(NavigationViewModel.this, z5, modifier5, dataUser, navController, rememberCurrentScreen, f, setOnBackClick, (NavGraphBuilder) obj);
                                return NavigationHost_PfoAEA0$lambda$196$lambda$195;
                            }
                        };
                        startRestartGroup.updateRememberedValue(function15);
                        rememberedValue5 = function15;
                    }
                    composer2 = startRestartGroup;
                    NavHostKt.NavHost(navController, home, (Modifier) null, (Alignment) null, (KClass<?>) null, (Map<KType, NavType<?>>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function1, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function12, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function13, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function14, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, (Function1<? super NavGraphBuilder, Unit>) rememberedValue5, composer2, 920125488 | i6, 0, 1084);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    z3 = z4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit NavigationHost_PfoAEA0$lambda$197;
                            NavigationHost_PfoAEA0$lambda$197 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$197(NavigationViewModel.this, navController, modifier3, dataUser, z3, f, setOnBackClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return NavigationHost_PfoAEA0$lambda$197;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((196608 & i) == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition NavigationHost_PfoAEA0$lambda$1$lambda$0(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return Util.slideFadeIn$default(Util.INSTANCE, 0, false, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition NavigationHost_PfoAEA0$lambda$3$lambda$2(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return Util.slideFadeOut$default(Util.INSTANCE, 0, false, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition NavigationHost_PfoAEA0$lambda$5$lambda$4(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return Util.slideFadeIn$default(Util.INSTANCE, 0, true, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition NavigationHost_PfoAEA0$lambda$7$lambda$6(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return Util.slideFadeOut$default(Util.INSTANCE, 0, true, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195(final NavigationViewModel navigationViewModel, final boolean z, final Modifier modifier, final DataStoreManager dataStoreManager, final NavHostController navHostController, final Screen screen, final float f, final Function1 function1, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1242921274, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda60
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, screen, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30;
            }
        });
        Map emptyMap = MapsKt.emptyMap();
        List emptyList = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Home.class), emptyMap, composableLambdaInstance);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            composeNavigatorDestinationBuilder.deepLink((NavDeepLink) it.next());
        }
        composeNavigatorDestinationBuilder.setEnterTransition(null);
        composeNavigatorDestinationBuilder.setExitTransition(null);
        composeNavigatorDestinationBuilder.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder.setPopExitTransition(null);
        composeNavigatorDestinationBuilder.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-470101199, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33;
            }
        });
        Map emptyMap2 = MapsKt.emptyMap();
        List emptyList2 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder2 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(News.class), emptyMap2, composableLambdaInstance2);
        Iterator it2 = emptyList2.iterator();
        while (it2.hasNext()) {
            composeNavigatorDestinationBuilder2.deepLink((NavDeepLink) it2.next());
        }
        composeNavigatorDestinationBuilder2.setEnterTransition(null);
        composeNavigatorDestinationBuilder2.setExitTransition(null);
        composeNavigatorDestinationBuilder2.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder2.setPopExitTransition(null);
        composeNavigatorDestinationBuilder2.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(-1306896142, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda83
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36(f, navigationViewModel, z, navHostController, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36;
            }
        });
        Map emptyMap3 = MapsKt.emptyMap();
        List emptyList3 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder3 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Search.class), emptyMap3, composableLambdaInstance3);
        Iterator it3 = emptyList3.iterator();
        while (it3.hasNext()) {
            composeNavigatorDestinationBuilder3.deepLink((NavDeepLink) it3.next());
        }
        composeNavigatorDestinationBuilder3.setEnterTransition(null);
        composeNavigatorDestinationBuilder3.setExitTransition(null);
        composeNavigatorDestinationBuilder3.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder3.setPopExitTransition(null);
        composeNavigatorDestinationBuilder3.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder3);
        ComposableLambda composableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(-2143691085, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45(NavigationViewModel.this, z, navHostController, modifier, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45;
            }
        });
        Map emptyMap4 = MapsKt.emptyMap();
        List emptyList4 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder4 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Favorites.class), emptyMap4, composableLambdaInstance4);
        Iterator it4 = emptyList4.iterator();
        while (it4.hasNext()) {
            composeNavigatorDestinationBuilder4.deepLink((NavDeepLink) it4.next());
        }
        composeNavigatorDestinationBuilder4.setEnterTransition(null);
        composeNavigatorDestinationBuilder4.setExitTransition(null);
        composeNavigatorDestinationBuilder4.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder4.setPopExitTransition(null);
        composeNavigatorDestinationBuilder4.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder4);
        ComposableLambda composableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(1314481268, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48;
            }
        });
        Map emptyMap5 = MapsKt.emptyMap();
        List emptyList5 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder5 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Offers.class), emptyMap5, composableLambdaInstance5);
        Iterator it5 = emptyList5.iterator();
        while (it5.hasNext()) {
            composeNavigatorDestinationBuilder5.deepLink((NavDeepLink) it5.next());
        }
        composeNavigatorDestinationBuilder5.setEnterTransition(null);
        composeNavigatorDestinationBuilder5.setExitTransition(null);
        composeNavigatorDestinationBuilder5.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder5.setPopExitTransition(null);
        composeNavigatorDestinationBuilder5.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder5);
        ComposableLambda composableLambdaInstance6 = ComposableLambdaKt.composableLambdaInstance(477686325, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51(NavigationViewModel.this, z, navHostController, modifier, function1, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51;
            }
        });
        Map emptyMap6 = MapsKt.emptyMap();
        List emptyList6 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder6 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Categories.class), emptyMap6, composableLambdaInstance6);
        Iterator it6 = emptyList6.iterator();
        while (it6.hasNext()) {
            composeNavigatorDestinationBuilder6.deepLink((NavDeepLink) it6.next());
        }
        composeNavigatorDestinationBuilder6.setEnterTransition(null);
        composeNavigatorDestinationBuilder6.setExitTransition(null);
        composeNavigatorDestinationBuilder6.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder6.setPopExitTransition(null);
        composeNavigatorDestinationBuilder6.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder6);
        ComposableLambda composableLambdaInstance7 = ComposableLambdaKt.composableLambdaInstance(-359108618, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56;
            }
        });
        Map emptyMap7 = MapsKt.emptyMap();
        List emptyList7 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder7 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Points.class), emptyMap7, composableLambdaInstance7);
        Iterator it7 = emptyList7.iterator();
        while (it7.hasNext()) {
            composeNavigatorDestinationBuilder7.deepLink((NavDeepLink) it7.next());
        }
        composeNavigatorDestinationBuilder7.setEnterTransition(null);
        composeNavigatorDestinationBuilder7.setExitTransition(null);
        composeNavigatorDestinationBuilder7.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder7.setPopExitTransition(null);
        composeNavigatorDestinationBuilder7.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder7);
        ComposableLambda composableLambdaInstance8 = ComposableLambdaKt.composableLambdaInstance(-1195903561, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda88
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$57;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$57 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$57(NavigationViewModel.this, z, modifier, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$57;
            }
        });
        Map emptyMap8 = MapsKt.emptyMap();
        List emptyList8 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder8 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(PointsDetail.class), emptyMap8, composableLambdaInstance8);
        Iterator it8 = emptyList8.iterator();
        while (it8.hasNext()) {
            composeNavigatorDestinationBuilder8.deepLink((NavDeepLink) it8.next());
        }
        composeNavigatorDestinationBuilder8.setEnterTransition(null);
        composeNavigatorDestinationBuilder8.setExitTransition(null);
        composeNavigatorDestinationBuilder8.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder8.setPopExitTransition(null);
        composeNavigatorDestinationBuilder8.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder8);
        ComposableLambda composableLambdaInstance9 = ComposableLambdaKt.composableLambdaInstance(-2032698504, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda90
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63(NavigationViewModel.this, z, modifier, navHostController, screen, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63;
            }
        });
        Map emptyMap9 = MapsKt.emptyMap();
        List emptyList9 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder9 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Notifications.class), emptyMap9, composableLambdaInstance9);
        Iterator it9 = emptyList9.iterator();
        while (it9.hasNext()) {
            composeNavigatorDestinationBuilder9.deepLink((NavDeepLink) it9.next());
        }
        composeNavigatorDestinationBuilder9.setEnterTransition(null);
        composeNavigatorDestinationBuilder9.setExitTransition(null);
        composeNavigatorDestinationBuilder9.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder9.setPopExitTransition(null);
        composeNavigatorDestinationBuilder9.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder9);
        ComposableLambda composableLambdaInstance10 = ComposableLambdaKt.composableLambdaInstance(1425473849, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda91
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$64;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$64 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$64(NavigationViewModel.this, z, modifier, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$64;
            }
        });
        Map emptyMap10 = MapsKt.emptyMap();
        List emptyList10 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder10 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Help.class), emptyMap10, composableLambdaInstance10);
        Iterator it10 = emptyList10.iterator();
        while (it10.hasNext()) {
            composeNavigatorDestinationBuilder10.deepLink((NavDeepLink) it10.next());
        }
        composeNavigatorDestinationBuilder10.setEnterTransition(null);
        composeNavigatorDestinationBuilder10.setExitTransition(null);
        composeNavigatorDestinationBuilder10.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder10.setPopExitTransition(null);
        composeNavigatorDestinationBuilder10.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder10);
        ComposableLambda composableLambdaInstance11 = ComposableLambdaKt.composableLambdaInstance(1047014663, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda61
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67;
            }
        });
        Map emptyMap11 = MapsKt.emptyMap();
        List emptyList11 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder11 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Configuration.class), emptyMap11, composableLambdaInstance11);
        Iterator it11 = emptyList11.iterator();
        while (it11.hasNext()) {
            composeNavigatorDestinationBuilder11.deepLink((NavDeepLink) it11.next());
        }
        composeNavigatorDestinationBuilder11.setEnterTransition(null);
        composeNavigatorDestinationBuilder11.setExitTransition(null);
        composeNavigatorDestinationBuilder11.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder11.setPopExitTransition(null);
        composeNavigatorDestinationBuilder11.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder11);
        ComposableLambda composableLambdaInstance12 = ComposableLambdaKt.composableLambdaInstance(210219720, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda62
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74(NavigationViewModel.this, z, navHostController, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74;
            }
        });
        Map emptyMap12 = MapsKt.emptyMap();
        List emptyList12 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder12 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Login.class), emptyMap12, composableLambdaInstance12);
        Iterator it12 = emptyList12.iterator();
        while (it12.hasNext()) {
            composeNavigatorDestinationBuilder12.deepLink((NavDeepLink) it12.next());
        }
        composeNavigatorDestinationBuilder12.setEnterTransition(null);
        composeNavigatorDestinationBuilder12.setExitTransition(null);
        composeNavigatorDestinationBuilder12.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder12.setPopExitTransition(null);
        composeNavigatorDestinationBuilder12.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder12);
        ComposableLambda composableLambdaInstance13 = ComposableLambdaKt.composableLambdaInstance(-626575223, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda63
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93;
            }
        });
        Map emptyMap13 = MapsKt.emptyMap();
        List emptyList13 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder13 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Account.class), emptyMap13, composableLambdaInstance13);
        Iterator it13 = emptyList13.iterator();
        while (it13.hasNext()) {
            composeNavigatorDestinationBuilder13.deepLink((NavDeepLink) it13.next());
        }
        composeNavigatorDestinationBuilder13.setEnterTransition(null);
        composeNavigatorDestinationBuilder13.setExitTransition(null);
        composeNavigatorDestinationBuilder13.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder13.setPopExitTransition(null);
        composeNavigatorDestinationBuilder13.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder13);
        ComposableLambda composableLambdaInstance14 = ComposableLambdaKt.composableLambdaInstance(-1463370166, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda64
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96;
            }
        });
        Map emptyMap14 = MapsKt.emptyMap();
        List emptyList14 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder14 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(ListProducts.class), emptyMap14, composableLambdaInstance14);
        Iterator it14 = emptyList14.iterator();
        while (it14.hasNext()) {
            composeNavigatorDestinationBuilder14.deepLink((NavDeepLink) it14.next());
        }
        composeNavigatorDestinationBuilder14.setEnterTransition(null);
        composeNavigatorDestinationBuilder14.setExitTransition(null);
        composeNavigatorDestinationBuilder14.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder14.setPopExitTransition(null);
        composeNavigatorDestinationBuilder14.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder14);
        ComposableLambda composableLambdaInstance15 = ComposableLambdaKt.composableLambdaInstance(1994802187, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda65
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99;
            }
        });
        Map emptyMap15 = MapsKt.emptyMap();
        List emptyList15 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder15 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Address.class), emptyMap15, composableLambdaInstance15);
        Iterator it15 = emptyList15.iterator();
        while (it15.hasNext()) {
            composeNavigatorDestinationBuilder15.deepLink((NavDeepLink) it15.next());
        }
        composeNavigatorDestinationBuilder15.setEnterTransition(null);
        composeNavigatorDestinationBuilder15.setExitTransition(null);
        composeNavigatorDestinationBuilder15.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder15.setPopExitTransition(null);
        composeNavigatorDestinationBuilder15.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder15);
        ComposableLambda composableLambdaInstance16 = ComposableLambdaKt.composableLambdaInstance(1158007244, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda66
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$100;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$100 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$100(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$100;
            }
        });
        Map emptyMap16 = MapsKt.emptyMap();
        List emptyList16 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder16 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(AddressAdd.class), emptyMap16, composableLambdaInstance16);
        Iterator it16 = emptyList16.iterator();
        while (it16.hasNext()) {
            composeNavigatorDestinationBuilder16.deepLink((NavDeepLink) it16.next());
        }
        composeNavigatorDestinationBuilder16.setEnterTransition(null);
        composeNavigatorDestinationBuilder16.setExitTransition(null);
        composeNavigatorDestinationBuilder16.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder16.setPopExitTransition(null);
        composeNavigatorDestinationBuilder16.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder16);
        ComposableLambda composableLambdaInstance17 = ComposableLambdaKt.composableLambdaInstance(321212301, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda68
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$101;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$101 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$101(NavigationViewModel.this, f, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$101;
            }
        });
        Map emptyMap17 = MapsKt.emptyMap();
        List emptyList17 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder17 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(ProductsShots.class), emptyMap17, composableLambdaInstance17);
        Iterator it17 = emptyList17.iterator();
        while (it17.hasNext()) {
            composeNavigatorDestinationBuilder17.deepLink((NavDeepLink) it17.next());
        }
        composeNavigatorDestinationBuilder17.setEnterTransition(null);
        composeNavigatorDestinationBuilder17.setExitTransition(null);
        composeNavigatorDestinationBuilder17.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder17.setPopExitTransition(null);
        composeNavigatorDestinationBuilder17.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder17);
        ComposableLambda composableLambdaInstance18 = ComposableLambdaKt.composableLambdaInstance(-515582642, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda69
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104;
            }
        });
        Map emptyMap18 = MapsKt.emptyMap();
        List emptyList18 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder18 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Refund.class), emptyMap18, composableLambdaInstance18);
        Iterator it18 = emptyList18.iterator();
        while (it18.hasNext()) {
            composeNavigatorDestinationBuilder18.deepLink((NavDeepLink) it18.next());
        }
        composeNavigatorDestinationBuilder18.setEnterTransition(null);
        composeNavigatorDestinationBuilder18.setExitTransition(null);
        composeNavigatorDestinationBuilder18.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder18.setPopExitTransition(null);
        composeNavigatorDestinationBuilder18.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder18);
        ComposableLambda composableLambdaInstance19 = ComposableLambdaKt.composableLambdaInstance(-1352377585, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda70
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$105;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$105 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$105(NavigationViewModel.this, z, modifier, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$105;
            }
        });
        Map emptyMap19 = MapsKt.emptyMap();
        List emptyList19 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder19 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Invoicing.class), emptyMap19, composableLambdaInstance19);
        Iterator it19 = emptyList19.iterator();
        while (it19.hasNext()) {
            composeNavigatorDestinationBuilder19.deepLink((NavDeepLink) it19.next());
        }
        composeNavigatorDestinationBuilder19.setEnterTransition(null);
        composeNavigatorDestinationBuilder19.setExitTransition(null);
        composeNavigatorDestinationBuilder19.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder19.setPopExitTransition(null);
        composeNavigatorDestinationBuilder19.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder19);
        ComposableLambda composableLambdaInstance20 = ComposableLambdaKt.composableLambdaInstance(2105794768, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$106;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$106 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$106(NavigationViewModel.this, z, navHostController, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$106;
            }
        });
        Map emptyMap20 = MapsKt.emptyMap();
        List emptyList20 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder20 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(WebView.class), emptyMap20, composableLambdaInstance20);
        Iterator it20 = emptyList20.iterator();
        while (it20.hasNext()) {
            composeNavigatorDestinationBuilder20.deepLink((NavDeepLink) it20.next());
        }
        composeNavigatorDestinationBuilder20.setEnterTransition(null);
        composeNavigatorDestinationBuilder20.setExitTransition(null);
        composeNavigatorDestinationBuilder20.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder20.setPopExitTransition(null);
        composeNavigatorDestinationBuilder20.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder20);
        ComposableLambda composableLambdaInstance21 = ComposableLambdaKt.composableLambdaInstance(876175206, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111(NavigationViewModel.this, z, modifier, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111;
            }
        });
        Map emptyMap21 = MapsKt.emptyMap();
        List emptyList21 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder21 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Purchase.class), emptyMap21, composableLambdaInstance21);
        Iterator it21 = emptyList21.iterator();
        while (it21.hasNext()) {
            composeNavigatorDestinationBuilder21.deepLink((NavDeepLink) it21.next());
        }
        composeNavigatorDestinationBuilder21.setEnterTransition(null);
        composeNavigatorDestinationBuilder21.setExitTransition(null);
        composeNavigatorDestinationBuilder21.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder21.setPopExitTransition(null);
        composeNavigatorDestinationBuilder21.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder21);
        ComposableLambda composableLambdaInstance22 = ComposableLambdaKt.composableLambdaInstance(39380263, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114;
            }
        });
        Map emptyMap22 = MapsKt.emptyMap();
        List emptyList22 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder22 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(PurchaseDetail.class), emptyMap22, composableLambdaInstance22);
        Iterator it22 = emptyList22.iterator();
        while (it22.hasNext()) {
            composeNavigatorDestinationBuilder22.deepLink((NavDeepLink) it22.next());
        }
        composeNavigatorDestinationBuilder22.setEnterTransition(null);
        composeNavigatorDestinationBuilder22.setExitTransition(null);
        composeNavigatorDestinationBuilder22.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder22.setPopExitTransition(null);
        composeNavigatorDestinationBuilder22.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder22);
        ComposableLambda composableLambdaInstance23 = ComposableLambdaKt.composableLambdaInstance(-797414680, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135(NavigationViewModel.this, z, navHostController, modifier, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135;
            }
        });
        Map emptyMap23 = MapsKt.emptyMap();
        List emptyList23 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder23 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Product.class), emptyMap23, composableLambdaInstance23);
        Iterator it23 = emptyList23.iterator();
        while (it23.hasNext()) {
            composeNavigatorDestinationBuilder23.deepLink((NavDeepLink) it23.next());
        }
        composeNavigatorDestinationBuilder23.setEnterTransition(null);
        composeNavigatorDestinationBuilder23.setExitTransition(null);
        composeNavigatorDestinationBuilder23.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder23.setPopExitTransition(null);
        composeNavigatorDestinationBuilder23.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder23);
        ComposableLambda composableLambdaInstance24 = ComposableLambdaKt.composableLambdaInstance(-1634209623, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149(NavigationViewModel.this, z, navHostController, modifier, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149;
            }
        });
        Map emptyMap24 = MapsKt.emptyMap();
        List emptyList24 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder24 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Bag.class), emptyMap24, composableLambdaInstance24);
        Iterator it24 = emptyList24.iterator();
        while (it24.hasNext()) {
            composeNavigatorDestinationBuilder24.deepLink((NavDeepLink) it24.next());
        }
        composeNavigatorDestinationBuilder24.setEnterTransition(null);
        composeNavigatorDestinationBuilder24.setExitTransition(null);
        composeNavigatorDestinationBuilder24.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder24.setPopExitTransition(null);
        composeNavigatorDestinationBuilder24.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder24);
        ComposableLambda composableLambdaInstance25 = ComposableLambdaKt.composableLambdaInstance(1823962730, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda77
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157;
            }
        });
        Map emptyMap25 = MapsKt.emptyMap();
        List emptyList25 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder25 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(AddressSelect.class), emptyMap25, composableLambdaInstance25);
        Iterator it25 = emptyList25.iterator();
        while (it25.hasNext()) {
            composeNavigatorDestinationBuilder25.deepLink((NavDeepLink) it25.next());
        }
        composeNavigatorDestinationBuilder25.setEnterTransition(null);
        composeNavigatorDestinationBuilder25.setExitTransition(null);
        composeNavigatorDestinationBuilder25.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder25.setPopExitTransition(null);
        composeNavigatorDestinationBuilder25.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder25);
        ComposableLambda composableLambdaInstance26 = ComposableLambdaKt.composableLambdaInstance(987167787, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda79
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168(NavigationViewModel.this, z, modifier, dataStoreManager, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168;
            }
        });
        Map emptyMap26 = MapsKt.emptyMap();
        List emptyList26 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder26 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Stores.class), emptyMap26, composableLambdaInstance26);
        Iterator it26 = emptyList26.iterator();
        while (it26.hasNext()) {
            composeNavigatorDestinationBuilder26.deepLink((NavDeepLink) it26.next());
        }
        composeNavigatorDestinationBuilder26.setEnterTransition(null);
        composeNavigatorDestinationBuilder26.setExitTransition(null);
        composeNavigatorDestinationBuilder26.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder26.setPopExitTransition(null);
        composeNavigatorDestinationBuilder26.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder26);
        ComposableLambda composableLambdaInstance27 = ComposableLambdaKt.composableLambdaInstance(150372844, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180(f, navigationViewModel, z, navHostController, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180;
            }
        });
        Map emptyMap27 = MapsKt.emptyMap();
        List emptyList27 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder27 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(PaymentMethod.class), emptyMap27, composableLambdaInstance27);
        Iterator it27 = emptyList27.iterator();
        while (it27.hasNext()) {
            composeNavigatorDestinationBuilder27.deepLink((NavDeepLink) it27.next());
        }
        composeNavigatorDestinationBuilder27.setEnterTransition(null);
        composeNavigatorDestinationBuilder27.setExitTransition(null);
        composeNavigatorDestinationBuilder27.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder27.setPopExitTransition(null);
        composeNavigatorDestinationBuilder27.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder27);
        ComposableLambda composableLambdaInstance28 = ComposableLambdaKt.composableLambdaInstance(-686422099, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189(f, navigationViewModel, z, navHostController, dataStoreManager, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189;
            }
        });
        Map emptyMap28 = MapsKt.emptyMap();
        List emptyList28 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder28 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(PaymentWebView.class), emptyMap28, composableLambdaInstance28);
        Iterator it28 = emptyList28.iterator();
        while (it28.hasNext()) {
            composeNavigatorDestinationBuilder28.deepLink((NavDeepLink) it28.next());
        }
        composeNavigatorDestinationBuilder28.setEnterTransition(null);
        composeNavigatorDestinationBuilder28.setExitTransition(null);
        composeNavigatorDestinationBuilder28.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder28.setPopExitTransition(null);
        composeNavigatorDestinationBuilder28.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder28);
        ComposableLambda composableLambdaInstance29 = ComposableLambdaKt.composableLambdaInstance(-1523217042, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda82
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194(DataStoreManager.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194;
            }
        });
        Map emptyMap29 = MapsKt.emptyMap();
        List emptyList29 = CollectionsKt.emptyList();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder29 = new ComposeNavigatorDestinationBuilder((ComposeNavigator) NavHost.getProvider().getNavigator(ComposeNavigator.class), Reflection.getOrCreateKotlinClass(Update.class), emptyMap29, composableLambdaInstance29);
        Iterator it29 = emptyList29.iterator();
        while (it29.hasNext()) {
            composeNavigatorDestinationBuilder29.deepLink((NavDeepLink) it29.next());
        }
        composeNavigatorDestinationBuilder29.setEnterTransition(null);
        composeNavigatorDestinationBuilder29.setExitTransition(null);
        composeNavigatorDestinationBuilder29.setPopEnterTransition(null);
        composeNavigatorDestinationBuilder29.setPopExitTransition(null);
        composeNavigatorDestinationBuilder29.setSizeTransform(null);
        NavHost.destination(composeNavigatorDestinationBuilder29);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, final Screen screen, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1242921274, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:146)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda95
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda96
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$13$lambda$12;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$13$lambda$12 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$13$lambda$12(NavHostController.this, (Integer) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$13$lambda$12;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function3 function3 = (Function3) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController) | composer.changed(screen != null ? screen.ordinal() : -1);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda97
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$15$lambda$14;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$15$lambda$14 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$15$lambda$14(NavHostController.this, screen, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$15$lambda$14;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function1 function12 = (Function1) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda98
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$17$lambda$16;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$17$lambda$16 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$17$lambda$16(NavHostController.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$17$lambda$16;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function3 function32 = (Function3) rememberedValue4;
        boolean changedInstance5 = composer.changedInstance(navHostController);
        Object rememberedValue5 = composer.rememberedValue();
        if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda99
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$19$lambda$18;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$19$lambda$18 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$19$lambda$18(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$19$lambda$18;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function3 function33 = (Function3) rememberedValue5;
        boolean changedInstance6 = composer.changedInstance(navHostController);
        Object rememberedValue6 = composer.rememberedValue();
        if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda101
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$21$lambda$20;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$21$lambda$20 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$21$lambda$20(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$21$lambda$20;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function0 function0 = (Function0) rememberedValue6;
        boolean changedInstance7 = composer.changedInstance(navHostController);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda102
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$23$lambda$22;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$23$lambda$22 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$23$lambda$22(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$23$lambda$22;
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        Function0 function02 = (Function0) rememberedValue7;
        boolean changedInstance8 = composer.changedInstance(navHostController);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda103
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        Function0 function03 = (Function0) rememberedValue8;
        boolean changedInstance9 = composer.changedInstance(navHostController);
        Object rememberedValue9 = composer.rememberedValue();
        if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda104
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$29$lambda$28;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$29$lambda$28 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$29$lambda$28(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$29$lambda$28;
                }
            };
            composer.updateRememberedValue(rememberedValue9);
        }
        HomeScreenKt.HomeScreen(navigationViewModel, null, null, null, z, modifier, dataStoreManager, function1, function3, function12, function32, function33, function0, function02, function03, (Function1) rememberedValue9, composer, 0, 0, 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, true), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda94
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9$lambda$8;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9$lambda$8 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9$lambda$8((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9$lambda$8;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$11$lambda$10$lambda$9$lambda$8(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$13$lambda$12(NavHostController navHostController, Integer num, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        NavController.navigate$default(navHostController, new ListProducts(num, view, route), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$15$lambda$14(NavHostController navHostController, Screen screen, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Screen fromTitle = Screen.INSTANCE.fromTitle(title);
        if (fromTitle != null) {
            UtilComposeKt.safeNavigate$default(navHostController, fromTitle, screen, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$19$lambda$18(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$17$lambda$16(NavHostController navHostController, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        NavController.navigate$default(navHostController, new ListProducts(Integer.valueOf(i), view, route), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$21$lambda$20(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Login.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$23$lambda$22(NavHostController navHostController) {
        NavController.navigate$default(navHostController, new AddressSelect((String) null, 1, (DefaultConstructorMarker) null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Update.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(0, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda132
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$30$lambda$29$lambda$28(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-470101199, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:190)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda126
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33$lambda$32$lambda$31;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33$lambda$32$lambda$31 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33$lambda$32$lambda$31(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33$lambda$32$lambda$31;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        NewsScreenKt.NewsScreen(navigationViewModel, null, z, modifier, (Function3) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$33$lambda$32$lambda$31(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36(float f, NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1306896142, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:200)");
        }
        Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, f, 0.0f, 0.0f, 13, null);
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda119
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36$lambda$35$lambda$34;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36$lambda$35$lambda$34 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36$lambda$35$lambda$34(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36$lambda$35$lambda$34;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        SearchScreenKt.SearchScreen(m1048paddingqDBjuR0$default, navigationViewModel, null, z, navHostController, dataStoreManager, (Function3) rememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$36$lambda$35$lambda$34(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45(NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2143691085, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:212)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$38$lambda$37;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$38$lambda$37 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$38$lambda$37(NavHostController.this, (BagDTO) obj, ((Boolean) obj2).booleanValue());
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$38$lambda$37;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function2 function2 = (Function2) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$40$lambda$39;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$40$lambda$39 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$40$lambda$39(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$40$lambda$39;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function3 function3 = (Function3) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda78
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$42$lambda$41;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$42$lambda$41 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$42$lambda$41(NavHostController.this, (List) obj, ((Integer) obj2).intValue());
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$42$lambda$41;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function2 function22 = (Function2) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda89
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$44$lambda$43;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$44$lambda$43 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$44$lambda$43(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$44$lambda$43;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        FavoritesScreenKt.FavoritesScreen(navigationViewModel, null, z, navHostController, modifier, dataStoreManager, function2, function3, function22, (Function0) rememberedValue4, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$38$lambda$37(NavHostController navHostController, BagDTO bagDTO, boolean z) {
        Stores copy;
        copy = r0.copy((r37 & 1) != 0 ? r0.idCliente : null, (r37 & 2) != 0 ? r0.idLinea : null, (r37 & 4) != 0 ? r0.idOrden : null, (r37 & 8) != 0 ? r0.barcode : null, (r37 & 16) != 0 ? r0.llave : null, (r37 & 32) != 0 ? r0.talla : null, (r37 & 64) != 0 ? r0.titulo : null, (r37 & 128) != 0 ? r0.imagenURL : null, (r37 & 256) != 0 ? r0.categoria : null, (r37 & 512) != 0 ? r0.cantidad : 0, (r37 & 1024) != 0 ? r0.precio : null, (r37 & 2048) != 0 ? r0.prefioOferta : null, (r37 & 4096) != 0 ? r0.operador : null, (r37 & 8192) != 0 ? r0.descuentoCF : 0, (r37 & 16384) != 0 ? r0.disponible : 0, (r37 & 32768) != 0 ? r0.tiendaDestino : null, (r37 & 65536) != 0 ? r0.fechaPromesa : null, (r37 & 131072) != 0 ? r0.messageSuccess : null, (r37 & 262144) != 0 ? Stores.INSTANCE.fromDTO(bagDTO).showAddBag : z);
        NavController.navigate$default(navHostController, copy, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$40$lambda$39(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$44$lambda$43(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Bag.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$45$lambda$42$lambda$41(NavHostController navHostController, List shots, int i) {
        Intrinsics.checkNotNullParameter(shots, "shots");
        NavController.navigate$default(navHostController, new ProductsShots(shots, i), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1314481268, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:233)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48$lambda$47$lambda$46;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48$lambda$47$lambda$46 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48$lambda$47$lambda$46(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48$lambda$47$lambda$46;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        OffersScreenKt.OffersScreen(navigationViewModel, null, z, modifier, (Function3) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$48$lambda$47$lambda$46(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51(NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, Modifier modifier, Function1 function1, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(477686325, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:243)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51$lambda$50$lambda$49;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51$lambda$50$lambda$49 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51$lambda$50$lambda$49(NavHostController.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51$lambda$50$lambda$49;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        CategoriesScreenKt.CategoriesScreen(navigationViewModel, null, z, navHostController, modifier, function1, (Function3) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$51$lambda$50$lambda$49(NavHostController navHostController, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        NavController.navigate$default(navHostController, new ListProducts(Integer.valueOf(i), view, route), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-359108618, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:255)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda108
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$53$lambda$52;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$53$lambda$52 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$53$lambda$52(NavHostController.this, (PointsHistoryDTO) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$53$lambda$52;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda109
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$55$lambda$54;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$55$lambda$54 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$55$lambda$54(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$55$lambda$54;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        PointsScreenKt.PointsScreen(navigationViewModel, null, z, modifier, dataStoreManager, function1, (Function0) rememberedValue2, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$53$lambda$52(NavHostController navHostController, PointsHistoryDTO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        NavController.navigate$default(navHostController, PointsDetail.INSTANCE.fromDTO(item), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$56$lambda$55$lambda$54(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Offers.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, final Screen screen, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2032698504, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:279)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda137
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController) | composer.changed(screen != null ? screen.ordinal() : -1);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda138
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$62$lambda$61;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$62$lambda$61 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$62$lambda$61(NavHostController.this, screen, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$62$lambda$61;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        NotificationsScreenKt.NotificacionesScreen(navigationViewModel, z, modifier, null, function1, (Function1) rememberedValue2, composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, false), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda120
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59$lambda$58;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59$lambda$58 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59$lambda$58((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59$lambda$58;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$60$lambda$59$lambda$58(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$63$lambda$62$lambda$61(NavHostController navHostController, Screen screen, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Screen fromTitle = Screen.INSTANCE.fromTitle(title);
        if (fromTitle == null) {
            fromTitle = Screen.NOTIFICATIONS;
        }
        UtilComposeKt.safeNavigate$default(navHostController, fromTitle, screen, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$64(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1425473849, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:295)");
        }
        HelpScreenKt.HelpScreen(navigationViewModel, null, z, modifier, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1047014663, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:302)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67$lambda$66$lambda$65;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67$lambda$66$lambda$65 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67$lambda$66$lambda$65(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67$lambda$66$lambda$65;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ConfigurationScreenKt.ConfigurationScreen(navigationViewModel, z, modifier, (Function1) rememberedValue, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$67$lambda$66$lambda$65(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74(NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(210219720, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:312)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$73$lambda$72;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$73$lambda$72 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$73$lambda$72(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$73$lambda$72;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        LoginScreenKt.LoginScreen(navigationViewModel, null, null, z, navHostController, dataStoreManager, function0, (Function1) rememberedValue2, composer, 0, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$73$lambda$72(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Home.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda106
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69$lambda$68;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69$lambda$68 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69$lambda$68((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69$lambda$68;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$74$lambda$71$lambda$70$lambda$69$lambda$68(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-626575223, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:329)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$80$lambda$79;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$80$lambda$79 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$80$lambda$79(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$80$lambda$79;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function02 = (Function0) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$82$lambda$81;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$82$lambda$81 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$82$lambda$81(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$82$lambda$81;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function03 = (Function0) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$84$lambda$83;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$84$lambda$83 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$84$lambda$83(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$84$lambda$83;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function0 function04 = (Function0) rememberedValue4;
        boolean changedInstance5 = composer.changedInstance(navHostController);
        Object rememberedValue5 = composer.rememberedValue();
        if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$86$lambda$85;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$86$lambda$85 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$86$lambda$85(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$86$lambda$85;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function0 function05 = (Function0) rememberedValue5;
        boolean changedInstance6 = composer.changedInstance(navHostController);
        Object rememberedValue6 = composer.rememberedValue();
        if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$88$lambda$87;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$88$lambda$87 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$88$lambda$87(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$88$lambda$87;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function0 function06 = (Function0) rememberedValue6;
        boolean changedInstance7 = composer.changedInstance(navHostController);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$90$lambda$89;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$90$lambda$89 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$90$lambda$89(NavHostController.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$90$lambda$89;
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        Function3 function3 = (Function3) rememberedValue7;
        boolean changedInstance8 = composer.changedInstance(navHostController);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$92$lambda$91;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$92$lambda$91 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$92$lambda$91(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$92$lambda$91;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        AccountScreenKt.AccountScreen(navigationViewModel, null, null, z, modifier, dataStoreManager, function0, function02, function03, function04, function05, function06, function3, (Function3) rememberedValue8, composer, 0, 0, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Home.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda107
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda131
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76$lambda$75;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76$lambda$75 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76$lambda$75((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76$lambda$75;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$78$lambda$77$lambda$76$lambda$75(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$82$lambda$81(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Favorites.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$86$lambda$85(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Refund.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$88$lambda$87(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Invoicing.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$84$lambda$83(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Address.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$80$lambda$79(NavHostController navHostController) {
        NavController.navigate$default(navHostController, News.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$92$lambda$91(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$93$lambda$90$lambda$89(NavHostController navHostController, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        NavController.navigate$default(navHostController, new ListProducts(Integer.valueOf(i), view, route), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96$lambda$95$lambda$94(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1994802187, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:378)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda58
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99$lambda$98$lambda$97;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99$lambda$98$lambda$97 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99$lambda$98$lambda$97(NavHostController.this, (UserAddressDTO) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99$lambda$98$lambda$97;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        AddressScreenKt.AddressScreen(navigationViewModel, null, z, modifier, (Function1) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$99$lambda$98$lambda$97(NavHostController navHostController, UserAddressDTO userAddressDTO) {
        NavController.navigate$default(navHostController, AddressAdd.INSTANCE.fromDTO(userAddressDTO), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-515582642, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:407)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda139
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104$lambda$103$lambda$102;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104$lambda$103$lambda$102 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104$lambda$103$lambda$102(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104$lambda$103$lambda$102;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        RefundScreenKt.RefundScreen(navigationViewModel, null, z, modifier, (Function1) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$104$lambda$103$lambda$102(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$105(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1352377585, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:417)");
        }
        InvoicingScreenKt.InvoicingScreen(navigationViewModel, null, z, modifier, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(876175206, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:434)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda92
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$108$lambda$107;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$108$lambda$107 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$108$lambda$107(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$108$lambda$107;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda93
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$110$lambda$109;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$110$lambda$109 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$110$lambda$109(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$110$lambda$109;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        PurchaseScreenKt.PurchaseScreen(navigationViewModel, null, z, modifier, function1, (Function3) rememberedValue2, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$108$lambda$107(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        NavController.navigate$default(navHostController, new PurchaseDetail(idOrder, false), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$111$lambda$110$lambda$109(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114$lambda$113$lambda$112(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$118$lambda$117(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Login.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$128$lambda$127(NavHostController navHostController, BagDTO bagDTO, boolean z) {
        Stores copy;
        copy = r0.copy((r37 & 1) != 0 ? r0.idCliente : null, (r37 & 2) != 0 ? r0.idLinea : null, (r37 & 4) != 0 ? r0.idOrden : null, (r37 & 8) != 0 ? r0.barcode : null, (r37 & 16) != 0 ? r0.llave : null, (r37 & 32) != 0 ? r0.talla : null, (r37 & 64) != 0 ? r0.titulo : null, (r37 & 128) != 0 ? r0.imagenURL : null, (r37 & 256) != 0 ? r0.categoria : null, (r37 & 512) != 0 ? r0.cantidad : 0, (r37 & 1024) != 0 ? r0.precio : null, (r37 & 2048) != 0 ? r0.prefioOferta : null, (r37 & 4096) != 0 ? r0.operador : null, (r37 & 8192) != 0 ? r0.descuentoCF : 0, (r37 & 16384) != 0 ? r0.disponible : 0, (r37 & 32768) != 0 ? r0.tiendaDestino : null, (r37 & 65536) != 0 ? r0.fechaPromesa : null, (r37 & 131072) != 0 ? r0.messageSuccess : null, (r37 & 262144) != 0 ? Stores.INSTANCE.fromDTO(bagDTO).showAddBag : z);
        NavController.navigate$default(navHostController, copy, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$120$lambda$119(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        NavController.navigate$default(navHostController, new AddressSelect(idOrder), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$116$lambda$115(NavHostController navHostController, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavController.navigate$default(navHostController, new WebView(url), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$126$lambda$125(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Bag.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, true), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda134
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda140
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122$lambda$121;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122$lambda$121 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122$lambda$121((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122$lambda$121;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123$lambda$122$lambda$121(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$132$lambda$131(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$130$lambda$129(NavHostController navHostController, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        NavController.navigate$default(navHostController, new ListProducts(Integer.valueOf(i), view, route), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$134$lambda$133(NavHostController navHostController, List shots, int i) {
        Intrinsics.checkNotNullParameter(shots, "shots");
        NavController.navigate$default(navHostController, new ProductsShots(shots, i), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149(NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1634209623, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:504)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda113
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$137$lambda$136;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$137$lambda$136 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$137$lambda$136(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$137$lambda$136;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda114
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function3 function3 = (Function3) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda115
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$142$lambda$141;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$142$lambda$141 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$142$lambda$141(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$142$lambda$141;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function3 function32 = (Function3) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda116
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$144$lambda$143;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$144$lambda$143 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$144$lambda$143(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$144$lambda$143;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function0 function0 = (Function0) rememberedValue4;
        boolean changedInstance5 = composer.changedInstance(navHostController);
        Object rememberedValue5 = composer.rememberedValue();
        if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda117
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        BagScreenKt.BagScreen(navigationViewModel, null, z, navHostController, modifier, dataStoreManager, function1, function3, function32, function0, (Function1) rememberedValue5, composer, 0, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$137$lambda$136(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        NavController.navigate$default(navHostController, new AddressSelect(idOrder), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$142$lambda$141(NavHostController navHostController, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        NavController.navigate$default(navHostController, new Product(shot, key, code), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$144$lambda$143(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Login.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, true), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda118
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146$lambda$145;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146$lambda$145 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146$lambda$145((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146$lambda$145;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$148$lambda$147$lambda$146$lambda$145(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139(NavHostController navHostController, String idOrder, String idStore, String typeSend) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        Intrinsics.checkNotNullParameter(typeSend, "typeSend");
        navHostController.navigate((NavHostController) new PaymentMethod(idOrder, idStore, typeSend), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda127
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139$lambda$138;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139$lambda$138 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139$lambda$138((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139$lambda$138;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$149$lambda$140$lambda$139$lambda$138(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$153$lambda$152(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Stores.INSTANCE.fromDTO(null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$151$lambda$150(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Address.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155(NavHostController navHostController, String idOrder, String typeSend) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(typeSend, "typeSend");
        navHostController.navigate((NavHostController) new PaymentMethod(idOrder, (String) null, typeSend, 2, (DefaultConstructorMarker) null), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda136
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155$lambda$154;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155$lambda$154 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155$lambda$154((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155$lambda$154;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155$lambda$154(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.setLaunchSingleTop(true);
        navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160(NavHostController navHostController, String idOrder, String idStoreNow, String typeSend) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(idStoreNow, "idStoreNow");
        Intrinsics.checkNotNullParameter(typeSend, "typeSend");
        navHostController.navigate((NavHostController) new PaymentMethod(idOrder, idStoreNow, typeSend), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Stores.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda135
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159$lambda$158;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159$lambda$158 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159$lambda$158((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159$lambda$158;
            }
        });
        navigate.setLaunchSingleTop(true);
        navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160$lambda$159$lambda$158(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$163$lambda$162(NavHostController navHostController) {
        NavController.navigate$default(navHostController, Login.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$165$lambda$164(NavHostController navHostController) {
        NavController.navigate$default(navHostController, new AddressSelect((String) null, 1, (DefaultConstructorMarker) null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$167$lambda$166(NavHostController navHostController) {
        SavedStateHandle savedStateHandle;
        NavBackStackEntry previousBackStackEntry = navHostController.getPreviousBackStackEntry();
        if (previousBackStackEntry != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.set("return", true);
        }
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172(NavHostController navHostController, String url, String idOrder, final boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PaymentWebView(url, idOrder), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda122
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171(z, (NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171(boolean z, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        if (z) {
            navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$169;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$169 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$169((PopUpToBuilder) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$169;
                }
            });
        } else {
            navigate.popUpTo(Reflection.getOrCreateKotlinClass(PaymentWebView.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$170;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$170 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$170((PopUpToBuilder) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$170;
                }
            });
        }
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$169(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172$lambda$171$lambda$170(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, true), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda133
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175$lambda$174;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175$lambda$174 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175$lambda$174((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175$lambda$174;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176$lambda$175$lambda$174(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$179$lambda$178(NavHostController navHostController, UserAddressDTO userAddressDTO) {
        NavController.navigate$default(navHostController, AddressAdd.INSTANCE.fromDTO(userAddressDTO), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Bag.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183(NavHostController navHostController, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        navHostController.navigate((NavHostController) new PurchaseDetail(idOrder, true), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda105
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Reflection.getOrCreateKotlinClass(Home.class), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182$lambda$181;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182$lambda$181 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182$lambda$181((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182$lambda$181;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183$lambda$182$lambda$181(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194(DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1523217042, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:639)");
        }
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        UpdateForcedScreenKt.UpdateForcedScreen(null, dataStoreManager, (Function0) rememberedValue, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192(NavHostController navHostController) {
        navHostController.navigate((NavHostController) Home.INSTANCE, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191((NavOptionsBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(0, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda144
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190;
                NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190((PopUpToBuilder) obj);
                return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190;
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* renamed from: DrawerContent-WKfPSdo, reason: not valid java name */
    public static final void m8531DrawerContentWKfPSdo(final NavHostController navController, final DrawerState drawerState, final String primerNombre, final String inicial, final long j, final String idUser, final float f, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(drawerState, "drawerState");
        Intrinsics.checkNotNullParameter(primerNombre, "primerNombre");
        Intrinsics.checkNotNullParameter(inicial, "inicial");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Composer startRestartGroup = composer.startRestartGroup(-476470053);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(drawerState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(primerNombre) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(inicial) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(idUser) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changed(f) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-476470053, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.DrawerContent (NavigationMenu.kt:661)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Screen rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, (i2 & 14) | 48);
            composer2 = startRestartGroup;
            NavigationDrawerKt.m2394ModalDrawerSheetafqeVBk(null, null, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, 0.0f, WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 13, null), ComposableLambdaKt.rememberComposableLambda(-1257977217, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda100
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DrawerContent_WKfPSdo$lambda$225;
                    DrawerContent_WKfPSdo$lambda$225 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225(CoroutineScope.this, drawerState, idUser, navController, rememberCurrentScreen, primerNombre, inicial, j, f, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DrawerContent_WKfPSdo$lambda$225;
                }
            }, composer2, 54), composer2, 1573248, 27);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda111
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DrawerContent_WKfPSdo$lambda$226;
                    DrawerContent_WKfPSdo$lambda$226 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$226(NavHostController.this, drawerState, primerNombre, inicial, j, idUser, f, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DrawerContent_WKfPSdo$lambda$226;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$199$lambda$198(CoroutineScope coroutineScope, String str, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$1$1$1(drawerState, null), 3, null);
        if (str.length() > 0) {
            UtilComposeKt.safeNavigate$default(navHostController, Screen.ACCOUNT, screen, false, 4, null);
        } else {
            UtilComposeKt.safeNavigate$default(navHostController, Screen.LOGIN, screen, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$201$lambda$200(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$1$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate$default(navHostController, Screen.START, screen, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$203$lambda$202(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$2$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.NEWS, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$205$lambda$204(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$3$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.SEARCH, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$207$lambda$206(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$4$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.FAVORITES, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$209$lambda$208(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$5$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.OFFERS, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$211$lambda$210(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$6$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.CATEGORIES, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$213$lambda$212(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$7$1$1(drawerState, null), 3, null);
        if (UserModel.INSTANCE.getIdUser().length() > 0) {
            UtilComposeKt.safeNavigate$default(navHostController, Screen.PURCHASE, screen, false, 4, null);
        } else {
            UtilComposeKt.safeNavigate$default(navHostController, Screen.LOGIN, screen, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$215$lambda$214(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$8$1$1(drawerState, null), 3, null);
        if (UserModel.INSTANCE.getIdUser().length() > 0) {
            UtilComposeKt.safeNavigate(navHostController, Screen.POINTS, screen, true);
        } else {
            UtilComposeKt.safeNavigate$default(navHostController, Screen.LOGIN, screen, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$217$lambda$216(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$9$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate$default(navHostController, Screen.STORES, screen, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$219$lambda$218(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$10$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.NOTIFICATIONS, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$221$lambda$220(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$11$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.HELP, screen, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$223$lambda$222(CoroutineScope coroutineScope, NavHostController navHostController, Screen screen, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NavigationMenuKt$DrawerContent$1$2$12$1$1(drawerState, null), 3, null);
        UtilComposeKt.safeNavigate(navHostController, Screen.CONFIGURATIONS, screen, true);
        return Unit.INSTANCE;
    }

    /* renamed from: HeaderMenu-QlLuJjg, reason: not valid java name */
    public static final void m8532HeaderMenuQlLuJjg(final Function0<Unit> onClick, final String primerNombre, final String inicial, final long j, final float f, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(primerNombre, "primerNombre");
        Intrinsics.checkNotNullParameter(inicial, "inicial");
        Composer startRestartGroup = composer.startRestartGroup(1894309171);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(primerNombre) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(inicial) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(f) ? 16384 : 8192;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1894309171, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.HeaderMenu (NavigationMenu.kt:818)");
            }
            composer2 = startRestartGroup;
            SurfaceKt.m2656Surfaceo_FOJdg(onClick, null, false, null, ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-1342768194, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda110
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeaderMenu_QlLuJjg$lambda$230;
                    HeaderMenu_QlLuJjg$lambda$230 = NavigationMenuKt.HeaderMenu_QlLuJjg$lambda$230(f, j, primerNombre, inicial, (Composer) obj, ((Integer) obj2).intValue());
                    return HeaderMenu_QlLuJjg$lambda$230;
                }
            }, startRestartGroup, 54), composer2, (i3 & 14) | 24576, 6, PointerIconCompat.TYPE_CELL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda112
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeaderMenu_QlLuJjg$lambda$231;
                    HeaderMenu_QlLuJjg$lambda$231 = NavigationMenuKt.HeaderMenu_QlLuJjg$lambda$231(Function0.this, primerNombre, inicial, j, f, i, (Composer) obj, ((Integer) obj2).intValue());
                    return HeaderMenu_QlLuJjg$lambda$231;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderMenu_QlLuJjg$lambda$230(float f, long j, String str, String str2, Composer composer, int i) {
        String str3;
        String str4;
        float f2;
        float f3;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1342768194, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.HeaderMenu.<anonymous> (NavigationMenu.kt:820)");
            }
            float f4 = 60;
            float f5 = 8;
            Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(PaddingKt.m1047paddingqDBjuR0(SizeKt.m1079heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f4), 0.0f, 2, null), Dp.m7297constructorimpl(f5), f, Dp.m7297constructorimpl(f5), Dp.m7297constructorimpl(f5)), null, false, 3, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, wrapContentHeight$default);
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
            float f6 = 4;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m552backgroundbw27NRU(ShadowKt.m3985shadows4CzXII$default(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f4)), Dp.m7297constructorimpl(0), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, null), j, RoundedCornerShapeKt.getCircleShape()), Dp.m7297constructorimpl(f6));
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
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
            Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String str5 = str;
            if (str5.length() == 0) {
                composer.startReplaceGroup(-1664112322);
                str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                IconKt.m2260Iconww6aTOc(PersonKt.getPerson(Icons.INSTANCE.getDefault()), (String) null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer, 3504, 0);
                composer.endReplaceGroup();
                str4 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                f2 = f6;
                f3 = f5;
            } else {
                str3 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                composer.startReplaceGroup(-1663825665);
                str4 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                f2 = f6;
                f3 = f5;
                TextKt.m2803Text4IGK_g(str2, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(36), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 384, 1572864, 65528);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f3)), composer, 6);
            Modifier wrapContentHeight$default2 = SizeKt.wrapContentHeight$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(20), 1, null), null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str3);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, wrapContentHeight$default2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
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
            TextKt.m2803Text4IGK_g(str5.length() == 0 ? Strings.lb_ingresa_cuenta : Strings.lb_hola + str + "!", (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 384, 0, 65530);
            TextKt.m2803Text4IGK_g(str5.length() == 0 ? Strings.lb_experiencia_pakar : Strings.lb_ver_perfil, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(f2), 0.0f, 0.0f, 13, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 432, 1572864, 65528);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$57(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1195903561, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:269)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        PointsDetailScreenKt.PointsDetailScreen(navigationViewModel, z, modifier, ((PointsDetail) RouteDeserializerKt.decodeArguments(PointsDetail.INSTANCE.serializer(), arguments, linkedHashMap)).toDTO(), composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1463370166, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:364)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        ListProducts listProducts = (ListProducts) RouteDeserializerKt.decodeArguments(ListProducts.INSTANCE.serializer(), arguments, linkedHashMap);
        Integer idColeccion = listProducts.getIdColeccion();
        int intValue = idColeccion != null ? idColeccion.intValue() : 0;
        String view = listProducts.getView();
        String route = listProducts.getRoute();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96$lambda$95$lambda$94;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96$lambda$95$lambda$94 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96$lambda$95$lambda$94(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$96$lambda$95$lambda$94;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ListProductsScreenKt.ListProductsScreen(navigationViewModel, null, z, modifier, intValue, view, route, (Function3) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$100(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1158007244, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:388)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        AddressAdd addressAdd = (AddressAdd) RouteDeserializerKt.decodeArguments(AddressAdd.INSTANCE.serializer(), arguments, linkedHashMap);
        AddressAddScreenKt.AddressAddScreen(navigationViewModel, null, z, modifier, addressAdd.getIdDireccion() != null ? addressAdd.toDTO() : null, navHostController, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$101(NavigationViewModel navigationViewModel, float f, NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(321212301, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:397)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        ProductsShots productsShots = (ProductsShots) RouteDeserializerKt.decodeArguments(ProductsShots.INSTANCE.serializer(), arguments, linkedHashMap);
        ProductShotsScreenKt.ProductShotsScreen(navigationViewModel, PaddingKt.m1048paddingqDBjuR0$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), null, 2, null), 0.0f, f, 0.0f, 0.0f, 13, null), navHostController, productsShots.getShots(), productsShots.getPage(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$106(NavigationViewModel navigationViewModel, boolean z, NavHostController navHostController, float f, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2105794768, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:424)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        WebViewGeneralScreenKt.WebViewGeneralScreen(navigationViewModel, z, navHostController, PaddingKt.m1048paddingqDBjuR0$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, f, 0.0f, 0.0f, 13, null), ((WebView) RouteDeserializerKt.decodeArguments(WebView.INSTANCE.serializer(), arguments, linkedHashMap)).getUrl(), composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(39380263, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:447)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        PurchaseDetail purchaseDetail = (PurchaseDetail) RouteDeserializerKt.decodeArguments(PurchaseDetail.INSTANCE.serializer(), arguments, linkedHashMap);
        String idOrder = purchaseDetail.getIdOrder();
        boolean inProcessPurchase = purchaseDetail.getInProcessPurchase();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114$lambda$113$lambda$112;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114$lambda$113$lambda$112 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114$lambda$113$lambda$112(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$114$lambda$113$lambda$112;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        PurchaseDetailScreenKt.PurchaseDetailScreen(navigationViewModel, null, z, modifier, dataStoreManager, idOrder, inProcessPurchase, (Function1) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135(NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, Modifier modifier, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-797414680, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:461)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        Product product = (Product) RouteDeserializerKt.decodeArguments(Product.INSTANCE.serializer(), arguments, linkedHashMap);
        String shot = product.getShot();
        String key = product.getKey();
        String code = product.getCode();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda141
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$116$lambda$115;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$116$lambda$115 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$116$lambda$115(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$116$lambda$115;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda142
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$118$lambda$117;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$118$lambda$117 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$118$lambda$117(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$118$lambda$117;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function0 = (Function0) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda143
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$120$lambda$119;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$120$lambda$119 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$120$lambda$119(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$120$lambda$119;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function1 function12 = (Function1) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$124$lambda$123;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function1 function13 = (Function1) rememberedValue4;
        boolean changedInstance5 = composer.changedInstance(navHostController);
        Object rememberedValue5 = composer.rememberedValue();
        if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$126$lambda$125;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$126$lambda$125 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$126$lambda$125(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$126$lambda$125;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function0 function02 = (Function0) rememberedValue5;
        boolean changedInstance6 = composer.changedInstance(navHostController);
        Object rememberedValue6 = composer.rememberedValue();
        if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$128$lambda$127;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$128$lambda$127 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$128$lambda$127(NavHostController.this, (BagDTO) obj, ((Boolean) obj2).booleanValue());
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$128$lambda$127;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function2 function2 = (Function2) rememberedValue6;
        boolean changedInstance7 = composer.changedInstance(navHostController);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$130$lambda$129;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$130$lambda$129 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$130$lambda$129(NavHostController.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$130$lambda$129;
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        Function3 function3 = (Function3) rememberedValue7;
        boolean changedInstance8 = composer.changedInstance(navHostController);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$132$lambda$131;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$132$lambda$131 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$132$lambda$131(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$132$lambda$131;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        Function3 function32 = (Function3) rememberedValue8;
        boolean changedInstance9 = composer.changedInstance(navHostController);
        Object rememberedValue9 = composer.rememberedValue();
        if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$134$lambda$133;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$134$lambda$133 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$134$lambda$133(NavHostController.this, (List) obj, ((Integer) obj2).intValue());
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$135$lambda$134$lambda$133;
                }
            };
            composer.updateRememberedValue(rememberedValue9);
        }
        ProductScreenKt.ProductScreen(navigationViewModel, null, null, null, z, navHostController, modifier, shot, key, code, dataStoreManager, function1, function0, function12, function13, function02, function2, function3, function32, (Function2) rememberedValue9, composer, 0, 0, 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1823962730, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:533)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        String idOrder = ((AddressSelect) RouteDeserializerKt.decodeArguments(AddressSelect.INSTANCE.serializer(), arguments, linkedHashMap)).getIdOrder();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda128
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$151$lambda$150;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$151$lambda$150 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$151$lambda$150(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$151$lambda$150;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda129
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$153$lambda$152;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$153$lambda$152 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$153$lambda$152(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$153$lambda$152;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function02 = (Function0) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda130
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155(NavHostController.this, (String) obj, (String) obj2);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$157$lambda$156$lambda$155;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        AddressSelectScreenKt.AddressSelectScreen(navigationViewModel, null, null, z, modifier, dataStoreManager, idOrder, function0, function02, (Function2) rememberedValue3, composer, 0, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(987167787, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:555)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        Stores stores = (Stores) RouteDeserializerKt.decodeArguments(Stores.INSTANCE.serializer(), arguments, linkedHashMap);
        BagDTO dto = stores.toDTO();
        boolean showAddBag = stores.getShowAddBag();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda121
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160(NavHostController.this, (String) obj, (String) obj2, (String) obj3);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$161$lambda$160;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function3 function3 = (Function3) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda123
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$163$lambda$162;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$163$lambda$162 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$163$lambda$162(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$163$lambda$162;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function0 = (Function0) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda124
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$165$lambda$164;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$165$lambda$164 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$165$lambda$164(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$165$lambda$164;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function02 = (Function0) rememberedValue3;
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda125
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$167$lambda$166;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$167$lambda$166 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$167$lambda$166(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$168$lambda$167$lambda$166;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        StoresScreenKt.StoresScreen(navigationViewModel, null, null, null, z, modifier, dataStoreManager, showAddBag, dto, function3, function0, function02, (Function0) rememberedValue4, composer, 0, 0, 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180(float f, NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(150372844, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:583)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        PaymentMethod paymentMethod = (PaymentMethod) RouteDeserializerKt.decodeArguments(PaymentMethod.INSTANCE.serializer(), arguments, linkedHashMap);
        Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, f, 0.0f, 0.0f, 13, null);
        String idStore = paymentMethod.getIdStore();
        String idOrder = paymentMethod.getIdOrder();
        String typeSend = paymentMethod.getTypeSend();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172(NavHostController.this, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$173$lambda$172;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function3 function3 = (Function3) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$177$lambda$176;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function1 function1 = (Function1) rememberedValue2;
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$179$lambda$178;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$179$lambda$178 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$179$lambda$178(NavHostController.this, (UserAddressDTO) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$180$lambda$179$lambda$178;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        PaymentMethodScreenKt.PaymentMethodScreen(m1048paddingqDBjuR0$default, navigationViewModel, null, null, z, navHostController, dataStoreManager, idStore, idOrder, typeSend, function3, function1, (Function1) rememberedValue3, composer, 0, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189(float f, NavigationViewModel navigationViewModel, boolean z, final NavHostController navHostController, DataStoreManager dataStoreManager, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-686422099, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationMenu.kt:615)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Map<String, NavArgument> arguments2 = backStackEntry.getDestination().getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(arguments2.size()));
        Iterator<T> it = arguments2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        PaymentWebView paymentWebView = (PaymentWebView) RouteDeserializerKt.decodeArguments(PaymentWebView.INSTANCE.serializer(), arguments, linkedHashMap);
        Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, f, 0.0f, 0.0f, 13, null);
        String url = paymentWebView.getUrl();
        String idOrder = paymentWebView.getIdOrder();
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183(NavHostController.this, (String) obj);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$184$lambda$183;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187;
                    NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187 = NavigationMenuKt.NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187(NavHostController.this);
                    return NavigationHost_PfoAEA0$lambda$196$lambda$195$lambda$189$lambda$188$lambda$187;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        PaymentWebViewScreenKt.PaymentWebViewScreen(navigationViewModel, null, z, navHostController, m1048paddingqDBjuR0$default, url, dataStoreManager, idOrder, function1, (Function0) rememberedValue2, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerContent_WKfPSdo$lambda$225(final CoroutineScope coroutineScope, final DrawerState drawerState, final String str, final NavHostController navHostController, final Screen screen, String str2, String str3, long j, float f, ColumnScope ModalDrawerSheet, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ModalDrawerSheet, "$this$ModalDrawerSheet");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ModalDrawerSheet) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1257977217, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.DrawerContent.<anonymous> (NavigationMenu.kt:666)");
            }
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changed(str) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$199$lambda$198;
                        DrawerContent_WKfPSdo$lambda$225$lambda$199$lambda$198 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$199$lambda$198(CoroutineScope.this, str, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$199$lambda$198;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            boolean z = true;
            m8532HeaderMenuQlLuJjg((Function0) rememberedValue, str2, str3, j, f, composer, 0);
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(BackgroundKt.m553backgroundbw27NRU$default(ColumnScope.weight$default(ModalDrawerSheet, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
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
            String title = Screen.START.getTitle();
            ImageVector home = HomeKt.getHome(Icons.INSTANCE.getDefault());
            boolean z2 = screen == Screen.START;
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$201$lambda$200;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$201$lambda$200 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$201$lambda$200(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$201$lambda$200;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.MenuItem(title, home, z2, (Function0) rememberedValue2, composer, 6, 0);
            String title2 = Screen.NEWS.getTitle();
            DrawableResource icon_new = Drawable0_commonMainKt.getIcon_new(Res.drawable.INSTANCE);
            boolean z3 = screen == Screen.NEWS;
            boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$203$lambda$202;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$203$lambda$202 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$203$lambda$202(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$203$lambda$202;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ItemsKt.MenuItem(title2, icon_new, z3, (Function0) rememberedValue3, composer, 6);
            String title3 = Screen.SEARCH.getTitle();
            ImageVector search = SearchKt.getSearch(Icons.INSTANCE.getDefault());
            boolean z4 = screen == Screen.SEARCH;
            boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$205$lambda$204;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$205$lambda$204 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$205$lambda$204(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$205$lambda$204;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ItemsKt.MenuItem(title3, search, z4, (Function0) rememberedValue4, composer, 6, 0);
            String title4 = Screen.FAVORITES.getTitle();
            ImageVector favoriteBorder = FavoriteBorderKt.getFavoriteBorder(Icons.INSTANCE.getDefault());
            boolean z5 = screen == Screen.FAVORITES;
            boolean changedInstance5 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$207$lambda$206;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$207$lambda$206 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$207$lambda$206(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$207$lambda$206;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ItemsKt.MenuItem(title4, favoriteBorder, z5, (Function0) rememberedValue5, composer, 6, 0);
            String title5 = Screen.OFFERS.getTitle();
            DrawableResource icon_offer = Drawable0_commonMainKt.getIcon_offer(Res.drawable.INSTANCE);
            boolean z6 = screen == Screen.OFFERS;
            boolean changedInstance6 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$209$lambda$208;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$209$lambda$208 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$209$lambda$208(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$209$lambda$208;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ItemsKt.MenuItem(title5, icon_offer, z6, (Function0) rememberedValue6, composer, 6);
            String title6 = Screen.CATEGORIES.getTitle();
            DrawableResource icon_categories = Drawable0_commonMainKt.getIcon_categories(Res.drawable.INSTANCE);
            boolean z7 = screen == Screen.CATEGORIES;
            boolean changedInstance7 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$211$lambda$210;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$211$lambda$210 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$211$lambda$210(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$211$lambda$210;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ItemsKt.MenuItem(title6, icon_categories, z7, (Function0) rememberedValue7, composer, 6);
            String title7 = Screen.PURCHASE.getTitle();
            DrawableResource icon_bag = Drawable0_commonMainKt.getIcon_bag(Res.drawable.INSTANCE);
            boolean z8 = screen == Screen.PURCHASE;
            boolean changedInstance8 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$213$lambda$212;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$213$lambda$212 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$213$lambda$212(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$213$lambda$212;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ItemsKt.MenuItem(title7, icon_bag, z8, (Function0) rememberedValue8, composer, 6);
            String title8 = Screen.POINTS.getTitle();
            DrawableResource icono_para_menu = Drawable0_commonMainKt.getICONO_PARA_MENU(Res.drawable.INSTANCE);
            boolean z9 = screen == Screen.POINTS;
            boolean changedInstance9 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue9 = composer.rememberedValue();
            if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$215$lambda$214;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$215$lambda$214 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$215$lambda$214(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$215$lambda$214;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ItemsKt.MenuItem(title8, icono_para_menu, z9, (Function0) rememberedValue9, composer, 6);
            String title9 = Screen.STORES.getTitle();
            ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
            boolean z10 = screen == Screen.STORES;
            boolean changedInstance10 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue10 = composer.rememberedValue();
            if (changedInstance10 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$217$lambda$216;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$217$lambda$216 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$217$lambda$216(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$217$lambda$216;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ItemsKt.MenuItem(title9, locationOn, z10, (Function0) rememberedValue10, composer, 6, 0);
            String title10 = Screen.NOTIFICATIONS.getTitle();
            ImageVector notifications = NotificationsKt.getNotifications(Icons.INSTANCE.getDefault());
            boolean z11 = screen == Screen.NOTIFICATIONS;
            boolean changedInstance11 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue11 = composer.rememberedValue();
            if (changedInstance11 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$219$lambda$218;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$219$lambda$218 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$219$lambda$218(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$219$lambda$218;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ItemsKt.MenuItem(title10, notifications, z11, (Function0) rememberedValue11, composer, 6, 0);
            String title11 = Screen.HELP.getTitle();
            DrawableResource icon_support = Drawable0_commonMainKt.getIcon_support(Res.drawable.INSTANCE);
            boolean z12 = screen == Screen.HELP;
            boolean changedInstance12 = composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController) | composer.changed(screen == null ? -1 : screen.ordinal());
            Object rememberedValue12 = composer.rememberedValue();
            if (changedInstance12 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$221$lambda$220;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$221$lambda$220 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$221$lambda$220(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$221$lambda$220;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ItemsKt.MenuItem(title11, icon_support, z12, (Function0) rememberedValue12, composer, 6);
            String title12 = Screen.CONFIGURATIONS.getTitle();
            ImageVector settings = SettingsKt.getSettings(Icons.INSTANCE.getDefault());
            if (screen != Screen.CONFIGURATIONS) {
                z = false;
            }
            boolean changed = composer.changed(screen == null ? -1 : screen.ordinal()) | composer.changedInstance(coroutineScope) | composer.changed(drawerState) | composer.changedInstance(navHostController);
            Object rememberedValue13 = composer.rememberedValue();
            if (changed || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.NavigationMenuKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$223$lambda$222;
                        DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$223$lambda$222 = NavigationMenuKt.DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$223$lambda$222(CoroutineScope.this, navHostController, screen, drawerState);
                        return DrawerContent_WKfPSdo$lambda$225$lambda$224$lambda$223$lambda$222;
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ItemsKt.MenuItem(title12, settings, z, (Function0) rememberedValue13, composer, 6, 0);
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
}
