package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.enums.ColorsEnum;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.CardListKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.ui.dialog.ConfirmTypeSendDialogKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.Collection;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0084\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u00172!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001c28\u0010!\u001a4\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00010\"2K\u0010&\u001aG\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010'2K\u0010,\u001aG\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00010'2<\u00100\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001101¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00010\"H\u0007¢\u0006\u0002\u00104\u001a¦\u0001\u00105\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b28\u0010!\u001a4\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00010\"2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010>\u001a\u00020\u000b¨\u0006?²\u0006\n\u0010@\u001a\u00020AX\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020CX\u008a\u0084\u0002²\u0006\n\u0010D\u001a\u00020EX\u008a\u0084\u0002²\u0006\n\u0010F\u001a\u00020GX\u008a\u0084\u0002²\u0006\n\u0010H\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010I\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020KX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u0004\u0018\u000107X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002"}, d2 = {"ProductScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "productViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", "imagen", "", "llave", "codigo", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateWebView", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "navigateLogin", "Lkotlin/Function0;", "navigateAddressSelect", "idOrder", "navigatePurchaseDetail", "navigateBag", "navigateStores", "Lkotlin/Function2;", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "bag", "showAddBag", "navigateListProducts", "Lkotlin/Function3;", "", "idCollection", "view", "route", "navigateProduct", "shot", "key", "code", "navigateShots", "", "shots", "page", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "addBag", "tallaSeleccionada", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "producto", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "cantidad", "idUser", "typeSend", "payNow", "isDialog", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductState;", "stateBag", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "stateNav", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "total", "", "checkedSession", "user", "stateProducts", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "showDialogTypeSend", "showOption", "purchaseNow"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$109(NavigationViewModel navigationViewModel, ProductViewModel productViewModel, BagViewModel bagViewModel, ListProductViewModel listProductViewModel, boolean z, NavHostController navHostController, Modifier modifier, String str, String str2, String str3, DataStoreManager dataStoreManager, Function1 function1, Function0 function0, Function1 function12, Function1 function13, Function0 function02, Function2 function2, Function3 function3, Function3 function32, Function2 function22, int i, int i2, int i3, Composer composer, int i4) {
        ProductScreen(navigationViewModel, productViewModel, bagViewModel, listProductViewModel, z, navHostController, modifier, str, str2, str3, dataStoreManager, function1, function0, function12, function13, function02, function2, function3, function32, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductViewModel ProductScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ProductViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel ProductScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel ProductScreen$lambda$5$lambda$4(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ac  */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductScreen(final NavigationViewModel navigationViewModel, ProductViewModel productViewModel, BagViewModel bagViewModel, ListProductViewModel listProductViewModel, boolean z, final NavHostController navController, final Modifier modifier, final String imagen, final String llave, final String codigo, final DataStoreManager dataStoreManager, final Function1<? super String, Unit> navigateWebView, final Function0<Unit> navigateLogin, final Function1<? super String, Unit> navigateAddressSelect, final Function1<? super String, Unit> navigatePurchaseDetail, final Function0<Unit> navigateBag, final Function2<? super BagDTO, ? super Boolean, Unit> navigateStores, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, final Function2<? super List<String>, ? super Integer, Unit> navigateShots, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Composer composer2;
        final ProductViewModel productViewModel2;
        final BagViewModel bagViewModel2;
        final ListProductViewModel listProductViewModel2;
        final boolean z2;
        ScopeUpdateScope endRestartGroup;
        ProductViewModel productViewModel3;
        ProductViewModel productViewModel4;
        BagViewModel bagViewModel3;
        ListProductViewModel listProductViewModel3;
        ProductViewModel productViewModel5;
        boolean z3;
        BagViewModel bagViewModel4;
        int i7;
        ListProductViewModel listProductViewModel4;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        CreationExtras.Empty empty3;
        State state;
        int i8;
        ?? r0;
        int i9;
        String str;
        boolean z4;
        Screen screen;
        MutableState mutableState;
        MutableState mutableState2;
        int i10;
        State state2;
        ListProductViewModel listProductViewModel5;
        NavigationViewModel navigationViewModel2;
        State state3;
        int i11;
        int i12;
        int i13;
        Composer composer3;
        BagViewModel bagViewModel5;
        BagViewModel bagViewModel6;
        State state4;
        ProductViewModel productViewModel6;
        DataStoreManager dataStoreManager2;
        Continuation continuation;
        SavedStateHandle savedStateHandle;
        int i14;
        int i15;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(imagen, "imagen");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Intrinsics.checkNotNullParameter(navigateLogin, "navigateLogin");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateBag, "navigateBag");
        Intrinsics.checkNotNullParameter(navigateStores, "navigateStores");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Intrinsics.checkNotNullParameter(navigateShots, "navigateShots");
        Composer startRestartGroup = composer.startRestartGroup(387781972);
        if ((i & 6) == 0) {
            i4 = i | (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && startRestartGroup.changedInstance(productViewModel)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i15 = 256;
                i4 |= i15;
            }
            i15 = 128;
            i4 |= i15;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changedInstance(listProductViewModel)) {
                i14 = 2048;
                i4 |= i14;
            }
            i14 = 1024;
            i4 |= i14;
        }
        int i16 = i4;
        int i17 = i3 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i & 24576) == 0) {
            i16 |= startRestartGroup.changed(z) ? 16384 : 8192;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i16 |= startRestartGroup.changedInstance(navController) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i16 |= startRestartGroup.changed(modifier) ? 1048576 : 524288;
            }
            if ((i & 12582912) == 0) {
                i16 |= startRestartGroup.changed(imagen) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i16 |= startRestartGroup.changed(llave) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i & 805306368) == 0) {
                i16 |= startRestartGroup.changed(codigo) ? 536870912 : 268435456;
            }
            if ((i2 & 6) != 0) {
                i5 = i2 | (startRestartGroup.changedInstance(dataStoreManager) ? 4 : 2);
            } else {
                i5 = i2;
            }
            if ((i2 & 48) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateWebView) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateLogin) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateAddressSelect) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i5 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateBag) ? 131072 : 65536;
            }
            if ((1572864 & i2) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateStores) ? 1048576 : 524288;
            }
            if ((12582912 & i2) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateListProducts) ? 8388608 : 4194304;
            }
            if ((i2 & 100663296) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateProduct) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i2 & 805306368) == 0) {
                i5 |= startRestartGroup.changedInstance(navigateShots) ? 536870912 : 268435456;
            }
            i6 = i5;
            if (!startRestartGroup.shouldExecute((i16 & 306783379) == 306783378 || (306783379 & i6) != 306783378, i16 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i3 & 2) != 0) {
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ProductViewModel ProductScreen$lambda$1$lambda$0;
                                    ProductScreen$lambda$1$lambda$0 = ProductScreenKt.ProductScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return ProductScreen$lambda$1$lambda$0;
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
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(ProductViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty3 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty3 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty3, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        productViewModel3 = (ProductViewModel) viewModel;
                        i16 &= -113;
                    } else {
                        productViewModel3 = productViewModel;
                    }
                    if ((i3 & 4) != 0) {
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    BagViewModel ProductScreen$lambda$3$lambda$2;
                                    ProductScreen$lambda$3$lambda$2 = ProductScreenKt.ProductScreen$lambda$3$lambda$2((CreationExtras) obj);
                                    return ProductScreen$lambda$3$lambda$2;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        Function1 function12 = (Function1) rememberedValue2;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current2 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                        productViewModel4 = productViewModel3;
                        initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function12);
                        ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                        if (current2 instanceof HasDefaultViewModelProviderFactory) {
                            empty2 = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                        } else {
                            empty2 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty2, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        bagViewModel3 = (BagViewModel) viewModel2;
                        i16 &= -897;
                    } else {
                        productViewModel4 = productViewModel3;
                        bagViewModel3 = bagViewModel;
                    }
                    if ((i3 & 8) != 0) {
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ListProductViewModel ProductScreen$lambda$5$lambda$4;
                                    ProductScreen$lambda$5$lambda$4 = ProductScreenKt.ProductScreen$lambda$5$lambda$4((CreationExtras) obj);
                                    return ProductScreen$lambda$5$lambda$4;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        Function1 function13 = (Function1) rememberedValue3;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current3 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current3 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder3 = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder3.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function13);
                        ViewModelProvider.Factory build3 = initializerViewModelFactoryBuilder3.build();
                        if (current3 instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current3).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel3 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass3, current3, (String) null, build3, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        listProductViewModel3 = (ListProductViewModel) viewModel3;
                        i16 &= -7169;
                    } else {
                        listProductViewModel3 = listProductViewModel;
                    }
                    productViewModel5 = productViewModel4;
                    if (i17 != 0) {
                        bagViewModel4 = bagViewModel3;
                        i7 = i16;
                        listProductViewModel4 = listProductViewModel3;
                        z3 = true;
                    } else {
                        z3 = z;
                        bagViewModel4 = bagViewModel3;
                        i7 = i16;
                        listProductViewModel4 = listProductViewModel3;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 2) != 0) {
                        i16 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        i16 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        i16 &= -7169;
                    }
                    productViewModel5 = productViewModel;
                    bagViewModel4 = bagViewModel;
                    listProductViewModel4 = listProductViewModel;
                    z3 = z;
                    i7 = i16;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(387781972, i7, i6, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen (ProductScreen.kt:109)");
                }
                State collectAsState = SnapshotStateKt.collectAsState(productViewModel5.getState(), null, startRestartGroup, 0, 1);
                State collectAsState2 = SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
                State collectAsState3 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
                State collectAsState4 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTOTAL_BAG(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, startRestartGroup, 48, 2);
                final State collectAsState5 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getCHECKED_SESION(), false), false, null, startRestartGroup, 48, 2);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    String idUser = UserModel.INSTANCE.getIdUser();
                    if (idUser.length() == 0) {
                        idUser = UserModel.INSTANCE.getToken();
                    }
                    state = collectAsState3;
                    i8 = 2;
                    rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(idUser, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                } else {
                    state = collectAsState3;
                    i8 = 2;
                }
                final MutableState mutableState3 = (MutableState) rememberedValue4;
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    r0 = 0;
                    rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(1, null, i8, null);
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                } else {
                    r0 = 0;
                }
                MutableState mutableState4 = (MutableState) rememberedValue5;
                ListProductViewModel listProductViewModel6 = listProductViewModel4;
                final State collectAsState6 = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), r0, startRestartGroup, 0, 1);
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    i9 = 2;
                    rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(r0, r0, 2, r0);
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                } else {
                    i9 = 2;
                }
                final MutableState mutableState5 = (MutableState) rememberedValue6;
                Object rememberedValue7 = startRestartGroup.rememberedValue();
                if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, r0, i9, r0);
                    startRestartGroup.updateRememberedValue(rememberedValue7);
                }
                final MutableState mutableState6 = (MutableState) rememberedValue7;
                Object rememberedValue8 = startRestartGroup.rememberedValue();
                if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", r0, i9, r0);
                    startRestartGroup.updateRememberedValue(rememberedValue8);
                }
                MutableState mutableState7 = (MutableState) rememberedValue8;
                Object rememberedValue9 = startRestartGroup.rememberedValue();
                if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i9, null);
                    startRestartGroup.updateRememberedValue(rememberedValue9);
                }
                final MutableState mutableState8 = (MutableState) rememberedValue9;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                Object rememberedValue10 = startRestartGroup.rememberedValue();
                if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                    startRestartGroup.updateRememberedValue(rememberedValue10);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localClipboardManager);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final ClipboardManager clipboardManager = (ClipboardManager) consume2;
                Object rememberedValue11 = startRestartGroup.rememberedValue();
                if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue11);
                }
                final MutableState mutableState9 = (MutableState) rememberedValue11;
                Screen rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i7 >> 15) & 14) | 48);
                String ProductScreen$lambda$13 = ProductScreen$lambda$13(mutableState3);
                int i18 = i7 & 234881024;
                boolean changedInstance = startRestartGroup.changedInstance(productViewModel5) | startRestartGroup.changedInstance(navigationViewModel) | (i18 == 67108864);
                int i19 = i7 & 1879048192;
                boolean z5 = (i19 == 536870912) | changedInstance;
                ProductScreenKt$ProductScreen$4$1 rememberedValue12 = startRestartGroup.rememberedValue();
                if (z5 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    str = ProductScreen$lambda$13;
                    z4 = true;
                    screen = rememberCurrentScreen;
                    mutableState = mutableState4;
                    mutableState2 = mutableState7;
                    i10 = i7;
                    state2 = collectAsState;
                    listProductViewModel5 = listProductViewModel6;
                    navigationViewModel2 = navigationViewModel;
                    state3 = collectAsState4;
                    i11 = i18;
                    i12 = i19;
                    i13 = i6;
                    rememberedValue12 = new ProductScreenKt$ProductScreen$4$1(productViewModel5, navigationViewModel, llave, codigo, mutableState3, null);
                    composer3 = startRestartGroup;
                    composer3.updateRememberedValue(rememberedValue12);
                } else {
                    navigationViewModel2 = navigationViewModel;
                    state2 = collectAsState;
                    state3 = collectAsState4;
                    i11 = i18;
                    screen = rememberCurrentScreen;
                    mutableState2 = mutableState7;
                    i10 = i7;
                    i12 = i19;
                    mutableState = mutableState4;
                    listProductViewModel5 = listProductViewModel6;
                    str = ProductScreen$lambda$13;
                    i13 = i6;
                    z4 = true;
                    composer3 = startRestartGroup;
                }
                EffectsKt.LaunchedEffect(llave, str, (Function2) rememberedValue12, composer3, (i10 >> 24) & 14);
                ProductDTO productGeneral = ProductScreen$lambda$6(state2).getProductGeneral();
                List<SizeDTO> productSizes = ProductScreen$lambda$6(state2).getProductSizes();
                State state5 = state2;
                boolean changed = composer3.changed(state5) | composer3.changedInstance(listProductViewModel5) | composer3.changedInstance(productViewModel5);
                ProductScreenKt$ProductScreen$5$1 rememberedValue13 = composer3.rememberedValue();
                if (changed || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    bagViewModel5 = bagViewModel4;
                    rememberedValue13 = new ProductScreenKt$ProductScreen$5$1(listProductViewModel5, productViewModel5, state5, mutableState3, mutableState5, null);
                    composer3.updateRememberedValue(rememberedValue13);
                } else {
                    bagViewModel5 = bagViewModel4;
                }
                EffectsKt.LaunchedEffect(productGeneral, productSizes, (Function2) rememberedValue13, composer3, 0);
                SizeDTO ProductScreen$lambda$19 = ProductScreen$lambda$19(mutableState5);
                ProductScreenKt$ProductScreen$6$1 rememberedValue14 = composer3.rememberedValue();
                if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue14 = new ProductScreenKt$ProductScreen$6$1(mutableState, null);
                    composer3.updateRememberedValue(rememberedValue14);
                }
                EffectsKt.LaunchedEffect(ProductScreen$lambda$19, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue14, composer3, 0);
                boolean changedInstance2 = composer3.changedInstance(productViewModel5) | composer3.changedInstance(navigationViewModel2) | (i11 == 67108864 ? z4 : false) | (i12 == 536870912 ? z4 : false);
                Object rememberedValue15 = composer3.rememberedValue();
                if (changedInstance2 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    final ProductViewModel productViewModel7 = productViewModel5;
                    bagViewModel6 = bagViewModel5;
                    state4 = state5;
                    Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductScreen$lambda$37$lambda$36;
                            ProductScreen$lambda$37$lambda$36 = ProductScreenKt.ProductScreen$lambda$37$lambda$36(ProductViewModel.this, navigationViewModel, llave, codigo, mutableState3);
                            return ProductScreen$lambda$37$lambda$36;
                        }
                    };
                    composer3.updateRememberedValue(function0);
                    rememberedValue15 = function0;
                } else {
                    bagViewModel6 = bagViewModel5;
                    state4 = state5;
                }
                Function0 function02 = (Function0) rememberedValue15;
                final State state6 = state4;
                final ProductViewModel productViewModel8 = productViewModel5;
                Composer composer4 = composer3;
                final ListProductViewModel listProductViewModel7 = listProductViewModel5;
                ProductViewModel productViewModel9 = productViewModel5;
                final MutableState mutableState10 = mutableState;
                int i20 = i11;
                ListProductViewModel listProductViewModel8 = listProductViewModel5;
                final BagViewModel bagViewModel7 = bagViewModel6;
                final MutableState mutableState11 = mutableState2;
                composer2 = composer4;
                ScreenContainerKt.ScreenContainer(modifier, z3, false, function02, ComposableLambdaKt.rememberComposableLambda(293180382, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit ProductScreen$lambda$103;
                        ProductScreen$lambda$103 = ProductScreenKt.ProductScreen$lambda$103(State.this, imagen, coroutineScope, productViewModel8, navigationViewModel, listProductViewModel7, context, navigateShots, clipboardManager, navigateWebView, collectAsState6, navigateListProducts, navigateProduct, dataStoreManager, navigateLogin, bagViewModel7, navigateStores, navigateAddressSelect, mutableState3, mutableState5, mutableState8, mutableState10, mutableState6, mutableState9, mutableState11, collectAsState5, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return ProductScreen$lambda$103;
                    }
                }, composer2, 54), composer2, ((i10 >> 18) & 14) | 24576 | ((i10 >> 9) & 112), 4);
                BagDTO succesBagAdd = ProductScreen$lambda$7(collectAsState2).getSuccesBagAdd();
                BagDTO succesBagAddStore = ProductScreen$lambda$7(collectAsState2).getSuccesBagAddStore();
                State state7 = state3;
                boolean changed2 = composer2.changed(collectAsState2) | composer2.changedInstance(dataStoreManager) | composer2.changedInstance(productViewModel9) | composer2.changedInstance(navigationViewModel) | (i20 == 67108864) | ((i13 & 458752) == 131072) | composer2.changed(state7);
                ProductScreenKt$ProductScreen$9$1 rememberedValue16 = composer2.rememberedValue();
                if (changed2 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    productViewModel6 = productViewModel9;
                    dataStoreManager2 = dataStoreManager;
                    rememberedValue16 = new ProductScreenKt$ProductScreen$9$1(dataStoreManager, productViewModel9, navigationViewModel, llave, collectAsState2, mutableState10, mutableState5, navigateBag, state7, null);
                    composer2.updateRememberedValue(rememberedValue16);
                } else {
                    productViewModel6 = productViewModel9;
                    dataStoreManager2 = dataStoreManager;
                }
                EffectsKt.LaunchedEffect(succesBagAdd, succesBagAddStore, (Function2) rememberedValue16, composer2, 0);
                Screen screen2 = screen;
                BagViewModel bagViewModel8 = bagViewModel6;
                boolean changed3 = composer2.changed(screen2 == null ? -1 : screen2.ordinal()) | composer2.changedInstance(bagViewModel8) | composer2.changedInstance(dataStoreManager2);
                ProductScreenKt$ProductScreen$10$1 rememberedValue17 = composer2.rememberedValue();
                if (changed3 || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue17 = new ProductScreenKt$ProductScreen$10$1(screen2, bagViewModel8, dataStoreManager, mutableState9, null);
                    composer2.updateRememberedValue(rememberedValue17);
                }
                EffectsKt.LaunchedEffect(screen2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue17, composer2, 0);
                NavBackStackEntry currentBackStackEntry = navController.getCurrentBackStackEntry();
                Boolean bool = (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : (Boolean) savedStateHandle.get("return");
                boolean changed4 = composer2.changed(bool) | composer2.changedInstance(navController);
                ProductScreenKt$ProductScreen$11$1 rememberedValue18 = composer2.rememberedValue();
                if (changed4 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    continuation = null;
                    rememberedValue18 = new ProductScreenKt$ProductScreen$11$1(bool, navController, mutableState2, null);
                    composer2.updateRememberedValue(rememberedValue18);
                } else {
                    continuation = null;
                }
                EffectsKt.LaunchedEffect(bool, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue18, composer2, 0);
                String validateStatusOrder = ProductScreen$lambda$7(collectAsState2).getValidateStatusOrder();
                boolean changed5 = composer2.changed(collectAsState2) | composer2.changedInstance(dataStoreManager2) | ((i13 & 57344) == 16384) | composer2.changedInstance(bagViewModel8);
                ProductScreenKt$ProductScreen$12$1 rememberedValue19 = composer2.rememberedValue();
                if (changed5 || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue19 = new ProductScreenKt$ProductScreen$12$1(dataStoreManager, navigatePurchaseDetail, bagViewModel8, collectAsState2, null);
                    composer2.updateRememberedValue(rememberedValue19);
                }
                EffectsKt.LaunchedEffect(validateStatusOrder, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue19, composer2, 0);
                Boolean valueOf = Boolean.valueOf(ProductScreen$lambda$8(state).getShowBottomDialog());
                State state8 = state;
                boolean changed6 = composer2.changed(state8) | composer2.changedInstance(bagViewModel8);
                ProductScreenKt$ProductScreen$13$1 rememberedValue20 = composer2.rememberedValue();
                if (changed6 || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue20 = new ProductScreenKt$ProductScreen$13$1(bagViewModel8, state8, continuation);
                    composer2.updateRememberedValue(rememberedValue20);
                }
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue20, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                bagViewModel2 = bagViewModel8;
                productViewModel2 = productViewModel6;
                listProductViewModel2 = listProductViewModel8;
                z2 = z3;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                productViewModel2 = productViewModel;
                bagViewModel2 = bagViewModel;
                listProductViewModel2 = listProductViewModel;
                z2 = z;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ProductScreen$lambda$109;
                        ProductScreen$lambda$109 = ProductScreenKt.ProductScreen$lambda$109(NavigationViewModel.this, productViewModel2, bagViewModel2, listProductViewModel2, z2, navController, modifier, imagen, llave, codigo, dataStoreManager, navigateWebView, navigateLogin, navigateAddressSelect, navigatePurchaseDetail, navigateBag, navigateStores, navigateListProducts, navigateProduct, navigateShots, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return ProductScreen$lambda$109;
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
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        if ((1572864 & i2) == 0) {
        }
        if ((12582912 & i2) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        if ((i2 & 805306368) == 0) {
        }
        i6 = i5;
        if (!startRestartGroup.shouldExecute((i16 & 306783379) == 306783378 || (306783379 & i6) != 306783378, i16 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProductScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ProductScreen$lambda$15(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductScreen$lambda$16(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SizeDTO ProductScreen$lambda$19(MutableState<SizeDTO> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ProductScreen$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProductScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProductScreen$lambda$28(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProductScreen$lambda$31(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductScreen$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$37$lambda$36(ProductViewModel productViewModel, NavigationViewModel navigationViewModel, String str, String str2, MutableState mutableState) {
        productViewModel.getProductGeneral(navigationViewModel, str, ProductScreen$lambda$13(mutableState));
        productViewModel.getProductSizes(navigationViewModel, str);
        productViewModel.getProductShots(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103(final State state, final String str, final CoroutineScope coroutineScope, final ProductViewModel productViewModel, final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final Context context, final Function2 function2, final ClipboardManager clipboardManager, final Function1 function1, final State state2, final Function3 function3, final Function3 function32, DataStoreManager dataStoreManager, final Function0 function0, BagViewModel bagViewModel, Function2 function22, Function1 function12, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, State state3, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Composer composer2;
        final DataStoreManager dataStoreManager2;
        char c;
        Object obj;
        String str2;
        int i3;
        final MutableState mutableState8;
        final MutableState mutableState9;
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
                ComposerKt.traceEventStart(293180382, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous> (ProductScreen.kt:170)");
            }
            if (!ProductScreen$lambda$6(state).getProgressBar()) {
                composer.startReplaceGroup(-1835040796);
            } else {
                composer.startReplaceGroup(-1826687319);
                ShimmerKt.ShimmerProduct(Modifier.INSTANCE, composer, 6);
            }
            composer.endReplaceGroup();
            if (ProductScreen$lambda$6(state).getProductGeneral() == null || ProductScreen$lambda$6(state).getProgressBar()) {
                composer.startReplaceGroup(-1835040796);
            } else {
                composer.startReplaceGroup(-1825978132);
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    ProductDTO productGeneral = ProductScreen$lambda$6(state).getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral);
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(productGeneral, null, 2, null);
                    composer.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState10 = (MutableState) rememberedValue;
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 1.0f, false, 2, null);
                boolean changed = composer.changed(state) | composer.changed(str) | composer.changedInstance(coroutineScope) | composer.changedInstance(productViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(listProductViewModel) | composer.changedInstance(context) | composer.changed(function2) | composer.changedInstance(clipboardManager) | composer.changed(function1) | composer.changed(state2) | composer.changed(function3) | composer.changed(function32);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function1 function13 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit ProductScreen$lambda$103$lambda$87$lambda$86;
                            ProductScreen$lambda$103$lambda$87$lambda$86 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86(str, coroutineScope, productViewModel, navigationViewModel, listProductViewModel, state, context, function2, mutableState10, mutableState, mutableState2, mutableState3, clipboardManager, function1, state2, function3, function32, (LazyListScope) obj2);
                            return ProductScreen$lambda$103$lambda$87$lambda$86;
                        }
                    };
                    composer2 = composer;
                    composer2.updateRememberedValue(function13);
                    rememberedValue2 = function13;
                } else {
                    composer2 = composer;
                }
                LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue2, composer, 0, 510);
                if (ProductScreen$lambda$19(mutableState2) == null) {
                    dataStoreManager2 = dataStoreManager;
                    c = 32740;
                    composer2.startReplaceGroup(-1835040796);
                } else {
                    composer2.startReplaceGroup(-1811961575);
                    SizeDTO ProductScreen$lambda$19 = ProductScreen$lambda$19(mutableState2);
                    Intrinsics.checkNotNull(ProductScreen$lambda$19);
                    if (ProductScreen$lambda$19.getPrecio() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        SizeDTO ProductScreen$lambda$192 = ProductScreen$lambda$19(mutableState2);
                        Intrinsics.checkNotNull(ProductScreen$lambda$192);
                        if (ProductScreen$lambda$192.getCantidad() > 0) {
                            composer2.startReplaceGroup(-1811877441);
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Object rememberedValue3 = composer.rememberedValue();
                            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState4;
                                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda22
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ProductScreen$lambda$103$lambda$90$lambda$89;
                                        ProductScreen$lambda$103$lambda$90$lambda$89 = ProductScreenKt.ProductScreen$lambda$103$lambda$90$lambda$89(MutableState.this, mutableState9);
                                        return ProductScreen$lambda$103$lambda$90$lambda$89;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue3);
                            } else {
                                mutableState9 = mutableState4;
                            }
                            Function0 function02 = (Function0) rememberedValue3;
                            Object rememberedValue4 = composer.rememberedValue();
                            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda27
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ProductScreen$lambda$103$lambda$92$lambda$91;
                                        ProductScreen$lambda$103$lambda$92$lambda$91 = ProductScreenKt.ProductScreen$lambda$103$lambda$92$lambda$91(MutableState.this);
                                        return ProductScreen$lambda$103$lambda$92$lambda$91;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue4);
                            }
                            Function0 function03 = (Function0) rememberedValue4;
                            int ProductScreen$lambda$15 = ProductScreen$lambda$15(mutableState4);
                            dataStoreManager2 = dataStoreManager;
                            boolean changedInstance = composer2.changedInstance(listProductViewModel) | composer2.changedInstance(dataStoreManager2);
                            Object rememberedValue5 = composer.rememberedValue();
                            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ProductScreen$lambda$103$lambda$94$lambda$93;
                                        ProductScreen$lambda$103$lambda$94$lambda$93 = ProductScreenKt.ProductScreen$lambda$103$lambda$94$lambda$93(ListProductViewModel.this, dataStoreManager2, mutableState);
                                        return ProductScreen$lambda$103$lambda$94$lambda$93;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue5);
                            }
                            Function0 function04 = (Function0) rememberedValue5;
                            boolean changed2 = composer2.changed(function0);
                            Object rememberedValue6 = composer.rememberedValue();
                            if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda29
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ProductScreen$lambda$103$lambda$96$lambda$95;
                                        ProductScreen$lambda$103$lambda$96$lambda$95 = ProductScreenKt.ProductScreen$lambda$103$lambda$96$lambda$95(Function0.this, mutableState5, mutableState6);
                                        return ProductScreen$lambda$103$lambda$96$lambda$95;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue6);
                            }
                            ComponentsKt.AddBolsaBar(fillMaxWidth$default, function02, function03, ProductScreen$lambda$15, function04, (Function0) rememberedValue6, false, composer, 438, 64);
                            composer.endReplaceGroup();
                            c = 32740;
                        }
                    }
                    dataStoreManager2 = dataStoreManager;
                    c = 32740;
                    composer2.startReplaceGroup(-1835040796);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                Boolean valueOf = Boolean.valueOf(ProductScreen$lambda$17(state2).getAddBagBoolean());
                boolean changed3 = composer2.changed(state2) | composer2.changedInstance(navigationViewModel);
                ProductScreenKt$ProductScreen$8$6$1 rememberedValue7 = composer.rememberedValue();
                if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    obj = navigationViewModel;
                    rememberedValue7 = new ProductScreenKt$ProductScreen$8$6$1(navigationViewModel, state2, mutableState3, mutableState7, mutableState5, mutableState6, null);
                    composer2.updateRememberedValue(rememberedValue7);
                } else {
                    obj = navigationViewModel;
                }
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, composer2, 0);
                String ProductScreen$lambda$25 = ProductScreen$lambda$25(mutableState7);
                boolean changedInstance2 = composer2.changedInstance(dataStoreManager2) | composer2.changedInstance(obj) | composer2.changedInstance(bagViewModel) | composer2.changed(function22) | composer2.changed(function12);
                ProductScreenKt$ProductScreen$8$7$1 rememberedValue8 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    str2 = ProductScreen$lambda$25;
                    i3 = 0;
                    rememberedValue8 = new ProductScreenKt$ProductScreen$8$7$1(dataStoreManager, navigationViewModel, bagViewModel, mutableState7, mutableState6, mutableState4, mutableState10, mutableState2, mutableState, function22, function12, null);
                    composer2.updateRememberedValue(rememberedValue8);
                } else {
                    i3 = 0;
                    str2 = ProductScreen$lambda$25;
                }
                EffectsKt.LaunchedEffect(str2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer2, i3);
                if (!ProductScreen$lambda$22(mutableState5)) {
                    composer2.startReplaceGroup(-1835040796);
                } else {
                    composer2.startReplaceGroup(-1808185527);
                    boolean ProductScreen$lambda$28 = ProductScreen$lambda$28(mutableState3);
                    boolean ProductScreen$lambda$10 = ProductScreen$lambda$10(state3);
                    Object rememberedValue9 = composer.rememberedValue();
                    if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState5;
                        rememberedValue9 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ProductScreen$lambda$103$lambda$100$lambda$99;
                                ProductScreen$lambda$103$lambda$100$lambda$99 = ProductScreenKt.ProductScreen$lambda$103$lambda$100$lambda$99(MutableState.this);
                                return ProductScreen$lambda$103$lambda$100$lambda$99;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue9);
                    } else {
                        mutableState8 = mutableState5;
                    }
                    Function0 function05 = (Function0) rememberedValue9;
                    Object rememberedValue10 = composer.rememberedValue();
                    if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit ProductScreen$lambda$103$lambda$102$lambda$101;
                                ProductScreen$lambda$103$lambda$102$lambda$101 = ProductScreenKt.ProductScreen$lambda$103$lambda$102$lambda$101(MutableState.this, mutableState8, (String) obj2);
                                return ProductScreen$lambda$103$lambda$102$lambda$101;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue10);
                    }
                    ConfirmTypeSendDialogKt.ConfirmTypeSendDialog(navigationViewModel, function05, (Function1) rememberedValue10, ProductScreen$lambda$28, ProductScreen$lambda$10, composer, 432, 0);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDTO ProductScreen$lambda$103$lambda$39(MutableState<ProductDTO> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86(final String str, final CoroutineScope coroutineScope, final ProductViewModel productViewModel, final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final State state, final Context context, final Function2 function2, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final ClipboardManager clipboardManager, final Function1 function1, State state2, final Function3 function3, final Function3 function32, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-2129836667, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56;
                ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56(str, coroutineScope, productViewModel, navigationViewModel, listProductViewModel, state, context, function2, mutableState, mutableState2, mutableState3, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56;
            }
        }), 3, null);
        if (ProductScreen$lambda$6(state).getProductSizes() != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-987555872, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67;
                    ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67(State.this, mutableState3, mutableState4, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ProductScreenKt.INSTANCE.getLambda$636105148$composeApp_release(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-891098947, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$69;
                ProductScreen$lambda$103$lambda$87$lambda$86$lambda$69 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$69(MutableState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$69;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ProductScreenKt.INSTANCE.getLambda$1876664254$composeApp_release(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(349460159, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75;
                ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75(ListProductViewModel.this, navigationViewModel, clipboardManager, mutableState3, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ProductScreenKt.INSTANCE.m8268getLambda$1177743936$composeApp_release(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1590019265, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78;
                ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78(Function1.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ProductScreenKt.INSTANCE.getLambda$62815170$composeApp_release(), 3, null);
        List<ProductDTO> list = ProductScreen$lambda$17(state2).getProductOptions().get(ProductScreen$lambda$103$lambda$39(mutableState).getTipo() + ProductScreen$lambda$103$lambda$39(mutableState).getNombreColor());
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        final List<ProductDTO> list2 = list;
        if (!list2.isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1143678633, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85;
                    ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85(list2, listProductViewModel, navigationViewModel, function3, function32, mutableState2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85;
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ProductScreenKt.INSTANCE.m8269getLambda$19518706$composeApp_release(), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56(final String str, final CoroutineScope coroutineScope, final ProductViewModel productViewModel, final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final State state, final Context context, final Function2 function2, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, LazyItemScope item, Composer composer, int i) {
        String str2;
        int i2;
        float f;
        String str3;
        Object obj;
        String str4;
        String str5;
        String str6;
        Composer composer2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2129836667, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:177)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            String nombreComercial = ProductScreen$lambda$103$lambda$39(mutableState).getNombreComercial();
            if (nombreComercial == null) {
                composer.startReplaceGroup(714763679);
                composer.endReplaceGroup();
                str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                i2 = -692256719;
            } else {
                composer.startReplaceGroup(714763680);
                str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                i2 = -692256719;
                TextKt.m2803Text4IGK_g(nombreComercial, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(18), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 48, 1572864, 65532);
                Unit unit = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, i2, str2);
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
            float f2 = 8;
            String str7 = str2;
            TextKt.m2803Text4IGK_g(Strings.lb_colores_disponibles, PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), 0.0f, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 438, 0, 131064);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45(MutableState.this, (LazyListScope) obj2);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            LazyDslKt.LazyRow(null, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 805306368, 511);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            List<String> productShots = ProductScreen$lambda$6(state).getProductShots();
            if (productShots == null) {
                productShots = CollectionsKt.plus((Collection) CollectionsKt.listOf(str), (Iterable) CollectionsKt.emptyList());
            }
            List<String> list = productShots;
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(productViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(listProductViewModel) | composer.changed(state);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                f = 0.0f;
                str3 = str7;
                obj = null;
                str4 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                str5 = "C101@5232L9:Row.kt#2w3rfo";
                str6 = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                composer2 = composer;
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$49$lambda$48;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$49$lambda$48 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$49$lambda$48(CoroutineScope.this, productViewModel, navigationViewModel, listProductViewModel, mutableState, mutableState2, state);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$49$lambda$48;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            } else {
                f = 0.0f;
                str6 = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                str4 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                str5 = "C101@5232L9:Row.kt#2w3rfo";
                obj = null;
                composer2 = composer;
                str3 = str7;
            }
            Function0 function0 = (Function0) rememberedValue2;
            boolean changedInstance2 = composer2.changedInstance(listProductViewModel) | composer2.changedInstance(productViewModel) | composer2.changed(state) | composer2.changed(str) | composer2.changedInstance(context);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function0 function02 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$51$lambda$50;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$51$lambda$50 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$51$lambda$50(ListProductViewModel.this, productViewModel, str, context, state, mutableState2, mutableState);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$51$lambda$50;
                    }
                };
                composer2.updateRememberedValue(function02);
                rememberedValue3 = function02;
            }
            Function0 function03 = (Function0) rememberedValue3;
            boolean esFavorito = ProductScreen$lambda$103$lambda$39(mutableState).getEsFavorito();
            boolean changed = composer2.changed(function2);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$53$lambda$52;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$53$lambda$52 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$53$lambda$52(Function2.this, (List) obj2, ((Integer) obj3).intValue());
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$53$lambda$52;
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ProductShotsKt.ProductShots(list, null, function0, function03, esFavorito, 0, false, (Function2) rememberedValue4, composer, 0, 98);
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            Modifier m1046paddingVpY3zN4$default = PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, obj), Dp.m7297constructorimpl(f2), f, 2, obj);
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str6);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str4);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1046paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str3);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, str5);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(Strings.lb_precio, rowScopeInstance2.alignByBaseline(Modifier.INSTANCE), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(20), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 390, 0, 65528);
            Util util = Util.INSTANCE;
            SizeDTO ProductScreen$lambda$19 = ProductScreen$lambda$19(mutableState3);
            TextKt.m2803Text4IGK_g(Util.toPrecio$default(util, ProductScreen$lambda$19 != null ? ProductScreen$lambda$19.getPrecio() : ProductScreen$lambda$103$lambda$39(mutableState).getPrecio(), null, 1, null), rowScopeInstance2.alignByBaseline(Modifier.INSTANCE), ProductScreen$lambda$103$lambda$39(mutableState).getPrecioOferta() > AudioStats.AUDIO_AMPLITUDE_NONE ? ColorsApp.INSTANCE.m8384getRed0d7_KjU() : ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(30), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 0, 0, 65528);
            SizeDTO ProductScreen$lambda$192 = ProductScreen$lambda$19(mutableState3);
            if ((ProductScreen$lambda$192 != null ? ProductScreen$lambda$192.getPrecioOferta() : ProductScreen$lambda$103$lambda$39(mutableState).getPrecioOferta()) > AudioStats.AUDIO_AMPLITUDE_NONE) {
                composer.startReplaceGroup(765651325);
                Util util2 = Util.INSTANCE;
                SizeDTO ProductScreen$lambda$193 = ProductScreen$lambda$19(mutableState3);
                TextKt.m2803Text4IGK_g(Util.toPrecio$default(util2, ProductScreen$lambda$193 != null ? ProductScreen$lambda$193.getPrecioOferta() : ProductScreen$lambda$103$lambda$39(mutableState).getPrecioOferta(), null, 1, null), PaddingKt.m1046paddingVpY3zN4$default(rowScopeInstance2.alignByBaseline(Modifier.INSTANCE), Dp.m7297constructorimpl(f2), 0.0f, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16773119, (DefaultConstructorMarker) null), composer, 0, 1572864, 65532);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(751224204);
                composer.endReplaceGroup();
            }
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
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45(MutableState mutableState, LazyListScope LazyRow) {
        Color m4340boximpl;
        List split$default;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
        if (ProductScreen$lambda$103$lambda$39(mutableState).getHexColor() != null) {
            String hexColor = ProductScreen$lambda$103$lambda$39(mutableState).getHexColor();
            m4340boximpl = hexColor != null ? Color.m4340boximpl(Util.INSTANCE.m8591hexToColorvNxB06k(hexColor)) : null;
            Intrinsics.checkNotNull(m4340boximpl);
            longRef.element = m4340boximpl.m4360unboximpl();
        } else {
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) ProductScreen$lambda$103$lambda$39(mutableState).getNombreColor(), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
            String str2 = (str == null || (split$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(split$default);
            if (str2 != null) {
                String str3 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) str2, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
                m4340boximpl = str3 != null ? Color.m4340boximpl(Util.INSTANCE.m8591hexToColorvNxB06k(ColorsEnum.INSTANCE.getEstatus(str3).getHexa())) : null;
                Intrinsics.checkNotNull(m4340boximpl);
                longRef.element = m4340boximpl.m4360unboximpl();
            }
        }
        if (ProductScreen$lambda$103$lambda$39(mutableState).getColor() != null) {
            LazyListScope.item$default(LazyRow, null, null, ComposableLambdaKt.composableLambdaInstance(563213180, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43;
                    ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(Ref.LongRef.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(Ref.LongRef longRef, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(563213180, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:201)");
            }
            CardKt.Card(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(24)), RoundedCornerShapeKt.getCircleShape(), CardDefaults.INSTANCE.m1938cardColorsro_MJ88(longRef.element, 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$ProductScreenKt.INSTANCE.m8270getLambda$547924498$composeApp_release(), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$49$lambda$48(CoroutineScope coroutineScope, ProductViewModel productViewModel, NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, MutableState mutableState, MutableState mutableState2, State state) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1(productViewModel, navigationViewModel, listProductViewModel, mutableState, mutableState2, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$51$lambda$50(ListProductViewModel listProductViewModel, ProductViewModel productViewModel, String str, Context context, State state, MutableState mutableState, MutableState mutableState2) {
        if (UserModel.INSTANCE.getIdUser().length() > 0) {
            ProductDTO productGeneral = ProductScreen$lambda$6(state).getProductGeneral();
            Intrinsics.checkNotNull(productGeneral);
            String nombreComercial = productGeneral.getNombreComercial();
            if (nombreComercial == null) {
                nombreComercial = "";
            }
            String str2 = nombreComercial;
            ProductDTO productGeneral2 = ProductScreen$lambda$6(state).getProductGeneral();
            Intrinsics.checkNotNull(productGeneral2);
            String tipo = productGeneral2.getTipo();
            if (tipo == null) {
                tipo = Strings.lb_otros;
            }
            ActionOriginPreferences actionOriginPreferences = ActionOriginPreferences.RE;
            ProductDTO productGeneral3 = ProductScreen$lambda$6(state).getProductGeneral();
            Intrinsics.checkNotNull(productGeneral3);
            listProductViewModel.registerPreference(productViewModel, str2, tipo, actionOriginPreferences, productGeneral3.getPrecio(), ProductScreen$lambda$13(mutableState));
        }
        String nombreComercial2 = ProductScreen$lambda$103$lambda$39(mutableState2).getNombreComercial();
        if (nombreComercial2 == null) {
            nombreComercial2 = Strings.lb_mens_share_dos;
        }
        SharedConfiguration_androidKt.shareImageAndText(str, Strings.lb_mens_share_uno + nombreComercial2 + Strings.lb_mens_share_tres, context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$56$lambda$55$lambda$53$lambda$52(Function2 function2, List shots, int i) {
        Intrinsics.checkNotNullParameter(shots, "shots");
        function2.invoke(shots, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67(final State state, final MutableState mutableState, final MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987555872, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:281)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            float f = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_elige_talla, PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 438, 0, 131064);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(4));
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
            Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
            boolean changed = composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64(State.this, mutableState, mutableState2, (LazyListScope) obj);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            LazyDslKt.LazyRow(m1044padding3ABfNKs, null, null, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, composer, 24582, 494);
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
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64(final State state, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        List<SizeDTO> productSizes = ProductScreen$lambda$6(state).getProductSizes();
        Intrinsics.checkNotNull(productSizes);
        LazyListScope.items$default(LazyRow, productSizes.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-232908502, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63;
                ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63(State.this, mutableState, mutableState2, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63(State state, final MutableState mutableState, MutableState mutableState2, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        long m8378getGray10d7_KjU;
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
                ComposerKt.traceEventStart(-232908502, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:286)");
            }
            List<SizeDTO> productSizes = ProductScreen$lambda$6(state).getProductSizes();
            Intrinsics.checkNotNull(productSizes);
            final SizeDTO sizeDTO = productSizes.get(i);
            boolean areEqual = Intrinsics.areEqual(sizeDTO, ProductScreen$lambda$19(mutableState));
            boolean z = sizeDTO.getCantidad() == 0;
            Boolean valueOf = Boolean.valueOf(areEqual);
            boolean changed = composer.changed(areEqual) | composer.changedInstance(sizeDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1(areEqual, sizeDTO, mutableState2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 0);
            Util util = Util.INSTANCE;
            float f = 4;
            Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(ShadowKt.m3985shadows4CzXII$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 2, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null), areEqual ? Color.INSTANCE.m4376getBlack0d7_KjU() : ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)));
            boolean changedInstance = composer.changedInstance(sizeDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$59$lambda$58;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$59$lambda$58 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$59$lambda$58(SizeDTO.this, mutableState);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$59$lambda$58;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Modifier onClick = util.onClick(m552backgroundbw27NRU, null, (Function0) rememberedValue2, composer, 3072, 1);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, onClick);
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
            String talla = sizeDTO.getTalla();
            if (areEqual) {
                m8378getGray10d7_KjU = Color.INSTANCE.m4387getWhite0d7_KjU();
            } else {
                m8378getGray10d7_KjU = z ? ColorsApp.INSTANCE.m8378getGray10d7_KjU() : Color.INSTANCE.m4376getBlack0d7_KjU();
            }
            TextKt.m2803Text4IGK_g(talla, PaddingKt.m1045paddingVpY3zN4(Modifier.INSTANCE, Dp.m7297constructorimpl(12), Dp.m7297constructorimpl(8)), m8378getGray10d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            if (z) {
                composer.startReplaceGroup(867733575);
                Modifier matchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                Object rememberedValue3 = composer.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60;
                            ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60((DrawScope) obj);
                            return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                CanvasKt.Canvas(matchParentSize, (Function1) rememberedValue3, composer, 48);
            } else {
                composer.startReplaceGroup(850838110);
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
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$59$lambda$58(SizeDTO sizeDTO, MutableState mutableState) {
        mutableState.setValue(sizeDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long m4101constructorimpl = Offset.m4101constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo4912getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo4912getSizeNHjbRc() & 4294967295L));
        DrawScope.m4898drawLineNGM6Ib0$default(Canvas, ColorsApp.INSTANCE.m8384getRed0d7_KjU(), m4101constructorimpl, Offset.m4101constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat))), 5.0f, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$69(MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-891098947, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:333)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            if (ProductScreen$lambda$103$lambda$39(mutableState).getPrecio() <= 500.0d) {
                composer.startReplaceGroup(1145740783);
            } else {
                composer.startReplaceGroup(1163815798);
                ComponentsKt.m8434CardContainercf5BqRc(null, null, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ComposableSingletons$ProductScreenKt.INSTANCE.getLambda$380832922$composeApp_release(), composer, 3456, 3);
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
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75(final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final ClipboardManager clipboardManager, MutableState mutableState, final MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(349460159, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:345)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            float f = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_caracteristicas_producto, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(18), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_inventory = Drawable0_commonMainKt.getIcon_inventory(Res.drawable.INSTANCE);
            SizeDTO ProductScreen$lambda$19 = ProductScreen$lambda$19(mutableState);
            if ((ProductScreen$lambda$19 != null ? ProductScreen$lambda$19.getCantidad() : ProductScreen$lambda$103$lambda$39(mutableState2).getInventario()) > 8) {
                str = Strings.lb_stock;
            } else {
                SizeDTO ProductScreen$lambda$192 = ProductScreen$lambda$19(mutableState);
                if ((ProductScreen$lambda$192 != null ? ProductScreen$lambda$192.getCantidad() : ProductScreen$lambda$103$lambda$39(mutableState2).getInventario()) <= 8) {
                    SizeDTO ProductScreen$lambda$193 = ProductScreen$lambda$19(mutableState);
                    if ((ProductScreen$lambda$193 != null ? ProductScreen$lambda$193.getCantidad() : ProductScreen$lambda$103$lambda$39(mutableState2).getInventario()) > 0) {
                        str = Strings.lb_stock_ultimos;
                    }
                }
                str = Strings.lb_stock_option;
            }
            SizeDTO ProductScreen$lambda$194 = ProductScreen$lambda$19(mutableState);
            ItemsKt.m8463OptionItem1Kfb2uI(m8375getBluePrimary0d7_KjU, m8385getWhite0d7_KjU, icon_inventory, str, String.valueOf(ProductScreen$lambda$194 != null ? ProductScreen$lambda$194.getCantidad() : ProductScreen$lambda$103$lambda$39(mutableState2).getInventario()), (Function0<Unit>) null, composer, 54, 32);
            long m8375getBluePrimary0d7_KjU2 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_tag = Drawable0_commonMainKt.getIcon_tag(Res.drawable.INSTANCE);
            String codigo = ProductScreen$lambda$103$lambda$39(mutableState2).getCodigo();
            boolean changedInstance = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(clipboardManager);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75$lambda$74$lambda$71$lambda$70;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75$lambda$74$lambda$71$lambda$70 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75$lambda$74$lambda$71$lambda$70(ListProductViewModel.this, navigationViewModel, clipboardManager, mutableState2);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75$lambda$74$lambda$71$lambda$70;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8375getBluePrimary0d7_KjU2, m8385getWhite0d7_KjU2, icon_tag, Strings.lb_codigo, codigo, (Function0<Unit>) rememberedValue, composer, 3126, 0);
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_offer(Res.drawable.INSTANCE), "Marca", ProductScreen$lambda$103$lambda$39(mutableState2).getNombreMarca(), (Function0<Unit>) null, composer, 3126, 32);
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_model(Res.drawable.INSTANCE), Strings.lb_modelo, ProductScreen$lambda$103$lambda$39(mutableState2).getModelo(), (Function0<Unit>) null, composer, 3126, 32);
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_color(Res.drawable.INSTANCE), "Color", ProductScreen$lambda$103$lambda$39(mutableState2).getNombreColor(), (Function0<Unit>) null, composer, 3126, 32);
            String tipo = ProductScreen$lambda$103$lambda$39(mutableState2).getTipo();
            if (tipo == null) {
                composer.startReplaceGroup(468110408);
            } else {
                composer.startReplaceGroup(468110409);
                ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_category(Res.drawable.INSTANCE), Strings.lb_tipo_producto, tipo, (Function0<Unit>) null, composer, 3126, 32);
            }
            composer.endReplaceGroup();
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getIcon_tag(Res.drawable.INSTANCE), Strings.lb_corrida, ProductScreen$lambda$103$lambda$39(mutableState2).getCorridaVisible(), (Function0<Unit>) null, composer, 3126, 32);
            TextKt.m2803Text4IGK_g(Strings.lb_descripcion, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(16), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            String material = ProductScreen$lambda$103$lambda$39(mutableState2).getMaterial();
            if (material == null) {
                composer.startReplaceGroup(468677181);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(468677182);
                TextKt.m2803Text4IGK_g(StringsKt.replace$default(material, "\\n", "\n", false, 4, (Object) null), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
                composer.endReplaceGroup();
            }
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
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$75$lambda$74$lambda$71$lambda$70(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, ClipboardManager clipboardManager, MutableState mutableState) {
        listProductViewModel.copyCodeProduct(navigationViewModel, ProductScreen$lambda$103$lambda$39(mutableState).getCodigo(), clipboardManager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78(final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1590019265, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:377)");
            }
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_privacy_tip = Drawable0_commonMainKt.getIcon_privacy_tip(Res.drawable.INSTANCE);
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78$lambda$77$lambda$76;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78$lambda$77$lambda$76 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78$lambda$77$lambda$76(Function1.this);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78$lambda$77$lambda$76;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, icon_privacy_tip, Strings.lb_politica_envios_cambios, Strings.lb_consulta_politicas, (Function0<Unit>) rememberedValue, composer, 27702, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$78$lambda$77$lambda$76(Function1 function1) {
        function1.invoke(Strings.accion_url_policy_general);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85(List list, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final Function3 function3, final Function3 function32, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1143678633, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:387)");
            }
            boolean changedInstance = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$80$lambda$79;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$80$lambda$79 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$80$lambda$79(ListProductViewModel.this, navigationViewModel, mutableState, (ProductDTO) obj);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$80$lambda$79;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            boolean changed = composer.changed(function3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81(Function3.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function3 function33 = (Function3) rememberedValue2;
            boolean changed2 = composer.changed(function32);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83;
                        ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83 = ProductScreenKt.ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83(Function3.this, (String) obj, (String) obj2, (String) obj3);
                        return ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            CardListKt.CardList(list, Strings.lb_productos_similares, null, 160, false, function1, function33, (Function3) rememberedValue3, composer, 27696, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$80$lambda$79(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, ProductDTO product) {
        Intrinsics.checkNotNullParameter(product, "product");
        if (product.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, product.getLlave(), ProductScreen$lambda$13(mutableState));
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(ProductScreen$lambda$13(mutableState), product.getLlave(), product.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81(Function3 function3, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        function3.invoke(Integer.valueOf(i), view, route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$90$lambda$89(MutableState mutableState, MutableState mutableState2) {
        SizeDTO ProductScreen$lambda$19 = ProductScreen$lambda$19(mutableState);
        if (ProductScreen$lambda$19 != null) {
            if (ProductScreen$lambda$19.getCantidad() == 0 && ProductScreen$lambda$15(mutableState2) < 3) {
                ProductScreen$lambda$16(mutableState2, ProductScreen$lambda$15(mutableState2) + 1);
            } else if (ProductScreen$lambda$15(mutableState2) < ProductScreen$lambda$19.getCantidad()) {
                ProductScreen$lambda$16(mutableState2, ProductScreen$lambda$15(mutableState2) + 1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$92$lambda$91(MutableState mutableState) {
        if (ProductScreen$lambda$15(mutableState) > 1) {
            ProductScreen$lambda$16(mutableState, ProductScreen$lambda$15(mutableState) - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$94$lambda$93(ListProductViewModel listProductViewModel, DataStoreManager dataStoreManager, MutableState mutableState) {
        listProductViewModel.getConfigInit(ProductScreen$lambda$13(mutableState), dataStoreManager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$96$lambda$95(Function0 function0, MutableState mutableState, MutableState mutableState2) {
        if (UserModel.INSTANCE.getIdUser().length() == 0) {
            function0.invoke();
        } else {
            ProductScreen$lambda$23(mutableState, true);
            ProductScreen$lambda$32(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$102$lambda$101(MutableState mutableState, MutableState mutableState2, String option) {
        Intrinsics.checkNotNullParameter(option, "option");
        mutableState.setValue(option);
        ProductScreen$lambda$23(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductScreen$lambda$103$lambda$100$lambda$99(MutableState mutableState) {
        ProductScreen$lambda$23(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void addBag(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, DataStoreManager dataStoreManager, SizeDTO tallaSeleccionada, ProductDTO producto, int i, String idUser, String typeSend, boolean z, Function2<? super BagDTO, ? super Boolean, Unit> navigateStores, final Function1<? super String, Unit> navigateAddressSelect, boolean z2) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(bagViewModel, "bagViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(tallaSeleccionada, "tallaSeleccionada");
        Intrinsics.checkNotNullParameter(producto, "producto");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(typeSend, "typeSend");
        Intrinsics.checkNotNullParameter(navigateStores, "navigateStores");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        String codigoVariante = tallaSeleccionada.getCodigoVariante();
        String llave = producto.getLlave();
        String talla = tallaSeleccionada.getTalla();
        String nombreComercial = producto.getNombreComercial();
        String str = nombreComercial == null ? "" : nombreComercial;
        String url = producto.getUrl();
        String tipo = producto.getTipo();
        BagDTO bagDTO = new BagDTO(idUser, (Integer) null, (String) null, codigoVariante, llave, talla, str, url, tipo == null ? "" : tipo, i, tallaSeleccionada.getPrecio(), tallaSeleccionada.getPrecioOferta(), Strings.accion_add, 0, 0, (String) null, (String) null, (String) null, 245766, (DefaultConstructorMarker) null);
        if (Intrinsics.areEqual(typeSend, Strings.lb_domicilio)) {
            if (z) {
                bagViewModel.payNow(navigationViewModel, dataStoreManager, bagDTO, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit addBag$lambda$110;
                        addBag$lambda$110 = ProductScreenKt.addBag$lambda$110(Function1.this, (String) obj);
                        return addBag$lambda$110;
                    }
                });
                return;
            } else {
                bagViewModel.addBag(navigationViewModel, bagDTO);
                return;
            }
        }
        if (Intrinsics.areEqual(typeSend, Strings.lb_tienda)) {
            if (z) {
                navigateStores.invoke(bagDTO, false);
            } else if (PurchaseModel.INSTANCE.getIdStore().length() > 0) {
                bagViewModel.addBagStore(navigationViewModel, bagDTO, PurchaseModel.INSTANCE.getIdStore(), z2);
            } else {
                navigateStores.invoke(null, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBag$lambda$110(Function1 function1, String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        function1.invoke(idOrder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductState ProductScreen$lambda$6(State<ProductState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState ProductScreen$lambda$7(State<BagState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUiState ProductScreen$lambda$8(State<AppUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double ProductScreen$lambda$9(State<Double> state) {
        return state.getValue().doubleValue();
    }

    private static final boolean ProductScreen$lambda$10(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState ProductScreen$lambda$17(State<LisProductState> state) {
        return state.getValue();
    }
}
