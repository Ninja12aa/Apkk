package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aé\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r28\u0010\u0013\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u00142<\u0010\u001b\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\u001c¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!H\u0007¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u0084\u0002²\u0006\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\u001cX\u008a\u008e\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u0084\u0002"}, d2 = {"ProductDialog", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "productViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "navController", "Landroidx/navigation/NavHostController;", "imagen", "", "llave", "codigo", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "user", "navigateStores", "Lkotlin/Function2;", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "Lkotlin/ParameterName;", "name", "bag", "", "showAddBag", "navigateShots", "", "shots", "", "page", "navigateBag", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;Landroidx/navigation/NavHostController;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "composeApp_release", "cantidad", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductState;", "stateBag", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "stateNav", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "tallaSeleccionada", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "typeSend", "showOption", "total", "", "lista", "product", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "checkedSession", "showDialogTypeSend", "stateProducts", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$75(NavigationViewModel navigationViewModel, ProductViewModel productViewModel, BagViewModel bagViewModel, ListProductViewModel listProductViewModel, NavHostController navHostController, String str, String str2, String str3, DataStoreManager dataStoreManager, String str4, Function2 function2, Function2 function22, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        ProductDialog(navigationViewModel, productViewModel, bagViewModel, listProductViewModel, navHostController, str, str2, str3, dataStoreManager, str4, function2, function22, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductViewModel ProductDialog$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ProductViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel ProductDialog$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel ProductDialog$lambda$5$lambda$4(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0f19  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0f26  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0faa  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0fac  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0f29  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0f1c  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0ed2  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0378  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductDialog(final NavigationViewModel navigationViewModel, ProductViewModel productViewModel, BagViewModel bagViewModel, ListProductViewModel listProductViewModel, final NavHostController navController, final String imagen, final String llave, final String codigo, final DataStoreManager dataStoreManager, final String user, final Function2<? super BagDTO, ? super Boolean, Unit> navigateStores, final Function2<? super List<String>, ? super Integer, Unit> navigateShots, final Function0<Unit> navigateBag, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        final ProductViewModel productViewModel2;
        final BagViewModel bagViewModel2;
        final ListProductViewModel listProductViewModel2;
        Composer composer2;
        ProductViewModel productViewModel3;
        ProductViewModel productViewModel4;
        BagViewModel bagViewModel3;
        ProductViewModel productViewModel5;
        ListProductViewModel listProductViewModel3;
        int i6;
        BagViewModel bagViewModel4;
        float bottom;
        Object rememberedValue;
        MutableState mutableState;
        State collectAsState;
        Object rememberedValue2;
        Object rememberedValue3;
        MutableState mutableState2;
        Object rememberedValue4;
        MutableState mutableState3;
        MutableState mutableState4;
        State collectAsState2;
        Object rememberedValue5;
        State state;
        int i7;
        SnapshotMutationPolicy snapshotMutationPolicy;
        MutableState mutableState5;
        Object rememberedValue6;
        MutableState mutableState6;
        Screen rememberCurrentScreen;
        Object rememberedValue7;
        CoroutineContext coroutineContext;
        MutableState mutableState7;
        State collectAsState3;
        boolean changedInstance;
        ProductDialogKt$ProductDialog$4$1 rememberedValue8;
        int i8;
        int i9;
        ListProductViewModel listProductViewModel4;
        BagViewModel bagViewModel5;
        boolean changedInstance2;
        ProductDialogKt$ProductDialog$5$1 rememberedValue9;
        final MutableState mutableState8;
        MutableState mutableState9;
        MutableState mutableState10;
        int i10;
        float f;
        ListProductViewModel listProductViewModel5;
        State state2;
        BagViewModel bagViewModel6;
        int i11;
        MutableState mutableState11;
        State state3;
        int i12;
        Screen screen;
        State state4;
        State state5;
        ProductViewModel productViewModel6;
        MutableState mutableState12;
        int i13;
        Composer composer3;
        final State state6;
        int i14;
        ProductDialogKt$ProductDialog$6$1 rememberedValue10;
        ProductDialogKt$ProductDialog$7$1 rememberedValue11;
        NavigationViewModel navigationViewModel2;
        MutableState mutableState13;
        MutableState mutableState14;
        int i15;
        State state7;
        ListProductViewModel listProductViewModel6;
        BagViewModel bagViewModel7;
        boolean z;
        DataStoreManager dataStoreManager2;
        ProductViewModel productViewModel7;
        BagDTO succesBagAddStore;
        boolean changed;
        ProductDialogKt$ProductDialog$18$1 rememberedValue12;
        ProductViewModel productViewModel8;
        BagDTO bagDTO;
        boolean changed2;
        ProductDialogKt$ProductDialog$19$1 rememberedValue13;
        boolean changed3;
        ProductDialogKt$ProductDialog$20$1 rememberedValue14;
        Boolean bool;
        boolean changed4;
        ProductDialogKt$ProductDialog$21$1 rememberedValue15;
        SavedStateHandle savedStateHandle;
        Object obj;
        double precio;
        double precioOferta;
        int inventario;
        int inventario2;
        String str;
        int inventario3;
        int inventario4;
        final MutableState mutableState15;
        final MutableState mutableState16;
        final DataStoreManager dataStoreManager3;
        final ListProductViewModel listProductViewModel7;
        MutableState mutableState17;
        Boolean bool2;
        DataStoreManager dataStoreManager4;
        MutableState mutableState18;
        final MutableState mutableState19;
        String str2;
        final MutableState mutableState20;
        Object obj2;
        Object obj3;
        double precioOferta2;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(imagen, "imagen");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(navigateStores, "navigateStores");
        Intrinsics.checkNotNullParameter(navigateShots, "navigateShots");
        Intrinsics.checkNotNullParameter(navigateBag, "navigateBag");
        Composer startRestartGroup = composer.startRestartGroup(1874371772);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && startRestartGroup.changedInstance(productViewModel)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i17 = 256;
                i4 |= i17;
            }
            i17 = 128;
            i4 |= i17;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changedInstance(listProductViewModel)) {
                i16 = 2048;
                i4 |= i16;
            }
            i16 = 1024;
            i4 |= i16;
        }
        if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(navController) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= startRestartGroup.changed(imagen) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= startRestartGroup.changed(llave) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= startRestartGroup.changed(codigo) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= startRestartGroup.changedInstance(dataStoreManager) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= startRestartGroup.changed(user) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = (startRestartGroup.changedInstance(navigateStores) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(navigateShots) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= startRestartGroup.changedInstance(navigateBag) ? 256 : 128;
        }
        int i18 = i5;
        if (startRestartGroup.shouldExecute(((306783379 & i4) == 306783378 && (i18 & 147) == 146) ? false : true, i4 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i3 & 2) != 0) {
                    Object rememberedValue16 = startRestartGroup.rememberedValue();
                    if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue16 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                ProductViewModel ProductDialog$lambda$1$lambda$0;
                                ProductDialog$lambda$1$lambda$0 = ProductDialogKt.ProductDialog$lambda$1$lambda$0((CreationExtras) obj4);
                                return ProductDialog$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue16);
                    }
                    Function1 function1 = (Function1) rememberedValue16;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(ProductViewModel.class), function1);
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, initializerViewModelFactoryBuilder.build(), current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    productViewModel3 = (ProductViewModel) viewModel;
                    i4 &= -113;
                } else {
                    productViewModel3 = productViewModel;
                }
                if ((i3 & 4) != 0) {
                    Object rememberedValue17 = startRestartGroup.rememberedValue();
                    if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue17 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                BagViewModel ProductDialog$lambda$3$lambda$2;
                                ProductDialog$lambda$3$lambda$2 = ProductDialogKt.ProductDialog$lambda$3$lambda$2((CreationExtras) obj4);
                                return ProductDialog$lambda$3$lambda$2;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue17);
                    }
                    Function1 function12 = (Function1) rememberedValue17;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                    productViewModel4 = productViewModel3;
                    initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function12);
                    ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, initializerViewModelFactoryBuilder2.build(), current2 instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    bagViewModel3 = (BagViewModel) viewModel2;
                    i4 &= -897;
                } else {
                    productViewModel4 = productViewModel3;
                    bagViewModel3 = bagViewModel;
                }
                if ((i3 & 8) != 0) {
                    Object rememberedValue18 = startRestartGroup.rememberedValue();
                    if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue18 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                ListProductViewModel ProductDialog$lambda$5$lambda$4;
                                ProductDialog$lambda$5$lambda$4 = ProductDialogKt.ProductDialog$lambda$5$lambda$4((CreationExtras) obj4);
                                return ProductDialog$lambda$5$lambda$4;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue18);
                    }
                    Function1 function13 = (Function1) rememberedValue18;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current3 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current3 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder3 = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder3.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function13);
                    ViewModel viewModel3 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass3, current3, (String) null, initializerViewModelFactoryBuilder3.build(), current3 instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current3).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    i4 &= -7169;
                    productViewModel5 = productViewModel4;
                    bagViewModel4 = bagViewModel3;
                    listProductViewModel3 = (ListProductViewModel) viewModel3;
                } else {
                    productViewModel5 = productViewModel4;
                    listProductViewModel3 = listProductViewModel;
                    i6 = i4;
                    bagViewModel4 = bagViewModel3;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1874371772, i6, i18, "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialog (ProductDialog.kt:80)");
                    }
                    bottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getBottom();
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(1, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    mutableState = (MutableState) rememberedValue;
                    collectAsState = SnapshotStateKt.collectAsState(productViewModel5.getState(), null, startRestartGroup, 0, 1);
                    State collectAsState4 = SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
                    State collectAsState5 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    MutableState mutableState21 = (MutableState) rememberedValue2;
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState21;
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    } else {
                        mutableState2 = mutableState21;
                    }
                    MutableState mutableState22 = (MutableState) rememberedValue3;
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 != Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState22;
                        rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    } else {
                        mutableState3 = mutableState22;
                    }
                    mutableState4 = (MutableState) rememberedValue4;
                    collectAsState2 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTOTAL_BAG(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, startRestartGroup, 48, 2);
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (rememberedValue5 != Composer.INSTANCE.getEmpty()) {
                        state = collectAsState5;
                        i7 = 2;
                        snapshotMutationPolicy = null;
                        rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    } else {
                        state = collectAsState5;
                        i7 = 2;
                        snapshotMutationPolicy = null;
                    }
                    mutableState5 = (MutableState) rememberedValue5;
                    rememberedValue6 = startRestartGroup.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i7, snapshotMutationPolicy);
                        startRestartGroup.updateRememberedValue(rememberedValue6);
                    }
                    mutableState6 = (MutableState) rememberedValue6;
                    State collectAsState6 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getCHECKED_SESION(), false), false, null, startRestartGroup, 48, 2);
                    rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i6 >> 12) & 14) | 48);
                    rememberedValue7 = startRestartGroup.rememberedValue();
                    if (rememberedValue7 != Composer.INSTANCE.getEmpty()) {
                        coroutineContext = null;
                        rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue7);
                    } else {
                        coroutineContext = null;
                    }
                    mutableState7 = (MutableState) rememberedValue7;
                    collectAsState3 = SnapshotStateKt.collectAsState(listProductViewModel3.getState(), coroutineContext, startRestartGroup, 0, 1);
                    Unit unit = Unit.INSTANCE;
                    changedInstance = startRestartGroup.changedInstance(bagViewModel4);
                    rememberedValue8 = startRestartGroup.rememberedValue();
                    if (!changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue8 = new ProductDialogKt$ProductDialog$4$1(bagViewModel4, null);
                        startRestartGroup.updateRememberedValue(rememberedValue8);
                    }
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 6);
                    List<String> productShots = ProductDialog$lambda$9(collectAsState).getProductShots();
                    i8 = 3670016 & i6;
                    i9 = 1879048192 & i6;
                    listProductViewModel4 = listProductViewModel3;
                    bagViewModel5 = bagViewModel4;
                    changedInstance2 = (i8 != 1048576) | startRestartGroup.changedInstance(productViewModel5) | startRestartGroup.changedInstance(navigationViewModel) | (i9 != 536870912) | ((29360128 & i6) != 8388608) | startRestartGroup.changed(collectAsState) | ((458752 & i6) != 131072);
                    rememberedValue9 = startRestartGroup.rememberedValue();
                    if (!changedInstance2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState;
                        mutableState9 = mutableState7;
                        mutableState10 = mutableState2;
                        i10 = i6;
                        Composer composer4 = startRestartGroup;
                        f = bottom;
                        listProductViewModel5 = listProductViewModel4;
                        state2 = collectAsState;
                        bagViewModel6 = bagViewModel5;
                        i11 = i9;
                        mutableState11 = mutableState3;
                        state3 = collectAsState2;
                        i12 = i8;
                        screen = rememberCurrentScreen;
                        state4 = state;
                        state5 = collectAsState3;
                        productViewModel6 = productViewModel5;
                        mutableState12 = mutableState4;
                        i13 = 0;
                        rememberedValue9 = new ProductDialogKt$ProductDialog$5$1(productViewModel5, navigationViewModel, llave, user, codigo, imagen, state2, mutableState5, null);
                        composer4.updateRememberedValue(rememberedValue9);
                        composer3 = composer4;
                    } else {
                        f = bottom;
                        mutableState8 = mutableState;
                        state2 = collectAsState;
                        i10 = i6;
                        composer3 = startRestartGroup;
                        i11 = i9;
                        i12 = i8;
                        state5 = collectAsState3;
                        productViewModel6 = productViewModel5;
                        mutableState12 = mutableState4;
                        screen = rememberCurrentScreen;
                        mutableState9 = mutableState7;
                        listProductViewModel5 = listProductViewModel4;
                        bagViewModel6 = bagViewModel5;
                        mutableState10 = mutableState2;
                        mutableState11 = mutableState3;
                        state3 = collectAsState2;
                        state4 = state;
                        i13 = 0;
                    }
                    EffectsKt.LaunchedEffect(llave, codigo, productShots, (Function2) rememberedValue9, composer3, (i10 >> 18) & WebSocketProtocol.PAYLOAD_SHORT);
                    ProductDTO productGeneral = ProductDialog$lambda$9(state2).getProductGeneral();
                    List<SizeDTO> productSizes = ProductDialog$lambda$9(state2).getProductSizes();
                    state6 = state2;
                    int i19 = i11;
                    i14 = (composer3.changed(state6) ? 1 : 0) | (i19 != 536870912 ? 1 : i13) | (composer3.changedInstance(productViewModel6) ? 1 : 0);
                    rememberedValue10 = composer3.rememberedValue();
                    if (i14 == 0 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new ProductDialogKt$ProductDialog$6$1(user, productViewModel6, state6, mutableState6, mutableState10, null);
                        composer3.updateRememberedValue(rememberedValue10);
                    }
                    EffectsKt.LaunchedEffect(productGeneral, productSizes, (Function2) rememberedValue10, composer3, i13);
                    SizeDTO ProductDialog$lambda$13 = ProductDialog$lambda$13(mutableState10);
                    rememberedValue11 = composer3.rememberedValue();
                    if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new ProductDialogKt$ProductDialog$7$1(mutableState8, null);
                        composer3.updateRememberedValue(rememberedValue11);
                    }
                    EffectsKt.LaunchedEffect(ProductDialog$lambda$13, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue11, composer3, i13);
                    if (ProductDialog$lambda$26(mutableState6) == null) {
                        composer3.startReplaceGroup(543077546);
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, i13);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, i13);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer m3792constructorimpl = Updater.m3792constructorimpl(composer3);
                        Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        List<String> ProductDialog$lambda$23 = ProductDialog$lambda$23(mutableState5);
                        Object rememberedValue19 = composer3.rememberedValue();
                        if (rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue19 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit2;
                                    unit2 = Unit.INSTANCE;
                                    return unit2;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue19);
                        }
                        Function0 function0 = (Function0) rememberedValue19;
                        Object rememberedValue20 = composer3.rememberedValue();
                        if (rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue20 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit2;
                                    unit2 = Unit.INSTANCE;
                                    return unit2;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue20);
                        }
                        Function0 function02 = (Function0) rememberedValue20;
                        ProductDTO ProductDialog$lambda$26 = ProductDialog$lambda$26(mutableState6);
                        Intrinsics.checkNotNull(ProductDialog$lambda$26);
                        boolean esFavorito = ProductDialog$lambda$26.getEsFavorito();
                        int i20 = (i18 & 112) == 32 ? 1 : i13;
                        Object rememberedValue21 = composer3.rememberedValue();
                        if (i20 != 0 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                            Function2 function2 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    Unit ProductDialog$lambda$46$lambda$42$lambda$41;
                                    ProductDialog$lambda$46$lambda$42$lambda$41 = ProductDialogKt.ProductDialog$lambda$46$lambda$42$lambda$41(Function2.this, (List) obj4, ((Integer) obj5).intValue());
                                    return ProductDialog$lambda$46$lambda$42$lambda$41;
                                }
                            };
                            composer3.updateRememberedValue(function2);
                            obj = function2;
                        } else {
                            obj = rememberedValue21;
                        }
                        ProductShotsKt.ProductShots(ProductDialog$lambda$23, null, function0, function02, esFavorito, 2, false, (Function2) obj, composer3, 1772928, 2);
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, i13);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i13);
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companion2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer m3792constructorimpl2 = Updater.m3792constructorimpl(composer3);
                        Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ProductDTO ProductDialog$lambda$262 = ProductDialog$lambda$26(mutableState6);
                        Intrinsics.checkNotNull(ProductDialog$lambda$262);
                        String nombreComercial = ProductDialog$lambda$262.getNombreComercial();
                        if (nombreComercial == null) {
                            composer3.startReplaceGroup(487494731);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(487494732);
                            TextKt.m2803Text4IGK_g(nombreComercial, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer3, 48, 1572864, 65532);
                            Unit unit2 = Unit.INSTANCE;
                            composer3.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        Alignment.Vertical bottom2 = Alignment.INSTANCE.getBottom();
                        float f2 = 8;
                        Modifier m1046paddingVpY3zN4$default = PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f2), 0.0f, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom2, composer3, 48);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i13);
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer3, m1046paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer3);
                        Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        TextKt.m2803Text4IGK_g(Strings.lb_precio, rowScopeInstance2.alignByBaseline(Modifier.INSTANCE), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer3, 390, 0, 65528);
                        Util util = Util.INSTANCE;
                        SizeDTO ProductDialog$lambda$132 = ProductDialog$lambda$13(mutableState10);
                        if (ProductDialog$lambda$132 != null) {
                            precio = ProductDialog$lambda$132.getPrecio();
                        } else {
                            ProductDTO ProductDialog$lambda$263 = ProductDialog$lambda$26(mutableState6);
                            Intrinsics.checkNotNull(ProductDialog$lambda$263);
                            precio = ProductDialog$lambda$263.getPrecio();
                        }
                        String precio$default = Util.toPrecio$default(util, precio, null, 1, null);
                        TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(16), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null);
                        Modifier alignByBaseline = rowScopeInstance2.alignByBaseline(Modifier.INSTANCE);
                        ProductDTO ProductDialog$lambda$264 = ProductDialog$lambda$26(mutableState6);
                        Intrinsics.checkNotNull(ProductDialog$lambda$264);
                        TextKt.m2803Text4IGK_g(precio$default, alignByBaseline, ProductDialog$lambda$264.getPrecioOferta() > AudioStats.AUDIO_AMPLITUDE_NONE ? ColorsApp.INSTANCE.m8384getRed0d7_KjU() : ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer3, 0, 0, 65528);
                        SizeDTO ProductDialog$lambda$133 = ProductDialog$lambda$13(mutableState10);
                        if (ProductDialog$lambda$133 != null) {
                            precioOferta = ProductDialog$lambda$133.getPrecioOferta();
                        } else {
                            ProductDTO ProductDialog$lambda$265 = ProductDialog$lambda$26(mutableState6);
                            Intrinsics.checkNotNull(ProductDialog$lambda$265);
                            precioOferta = ProductDialog$lambda$265.getPrecioOferta();
                        }
                        if (precioOferta > AudioStats.AUDIO_AMPLITUDE_NONE) {
                            composer3.startReplaceGroup(-811150812);
                            Util util2 = Util.INSTANCE;
                            SizeDTO ProductDialog$lambda$134 = ProductDialog$lambda$13(mutableState10);
                            if (ProductDialog$lambda$134 != null) {
                                precioOferta2 = ProductDialog$lambda$134.getPrecioOferta();
                            } else {
                                ProductDTO ProductDialog$lambda$266 = ProductDialog$lambda$26(mutableState6);
                                Intrinsics.checkNotNull(ProductDialog$lambda$266);
                                precioOferta2 = ProductDialog$lambda$266.getPrecioOferta();
                            }
                            TextKt.m2803Text4IGK_g(Util.toPrecio$default(util2, precioOferta2, null, 1, null), PaddingKt.m1046paddingVpY3zN4$default(rowScopeInstance2.alignByBaseline(Modifier.INSTANCE), Dp.m7297constructorimpl(f2), 0.0f, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16773119, (DefaultConstructorMarker) null), composer3, 3456, 1572864, 65520);
                        } else {
                            composer3.startReplaceGroup(-819056897);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                        long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                        DrawableResource icon_inventory = Drawable0_commonMainKt.getIcon_inventory(Res.drawable.INSTANCE);
                        SizeDTO ProductDialog$lambda$135 = ProductDialog$lambda$13(mutableState10);
                        if (ProductDialog$lambda$135 != null) {
                            inventario = ProductDialog$lambda$135.getCantidad();
                        } else {
                            ProductDTO ProductDialog$lambda$267 = ProductDialog$lambda$26(mutableState6);
                            Intrinsics.checkNotNull(ProductDialog$lambda$267);
                            inventario = ProductDialog$lambda$267.getInventario();
                        }
                        if (inventario > 8) {
                            str = Strings.lb_stock;
                        } else {
                            SizeDTO ProductDialog$lambda$136 = ProductDialog$lambda$13(mutableState10);
                            if (ProductDialog$lambda$136 != null) {
                                inventario2 = ProductDialog$lambda$136.getCantidad();
                            } else {
                                ProductDTO ProductDialog$lambda$268 = ProductDialog$lambda$26(mutableState6);
                                Intrinsics.checkNotNull(ProductDialog$lambda$268);
                                inventario2 = ProductDialog$lambda$268.getInventario();
                            }
                            if (inventario2 <= 8) {
                                SizeDTO ProductDialog$lambda$137 = ProductDialog$lambda$13(mutableState10);
                                if (ProductDialog$lambda$137 != null) {
                                    inventario3 = ProductDialog$lambda$137.getCantidad();
                                } else {
                                    ProductDTO ProductDialog$lambda$269 = ProductDialog$lambda$26(mutableState6);
                                    Intrinsics.checkNotNull(ProductDialog$lambda$269);
                                    inventario3 = ProductDialog$lambda$269.getInventario();
                                }
                                if (inventario3 > 0) {
                                    str = Strings.lb_stock_ultimos;
                                }
                            }
                            str = Strings.lb_stock_option;
                        }
                        String str3 = str;
                        SizeDTO ProductDialog$lambda$138 = ProductDialog$lambda$13(mutableState10);
                        if (ProductDialog$lambda$138 != null) {
                            inventario4 = ProductDialog$lambda$138.getCantidad();
                        } else {
                            ProductDTO ProductDialog$lambda$2610 = ProductDialog$lambda$26(mutableState6);
                            Intrinsics.checkNotNull(ProductDialog$lambda$2610);
                            inventario4 = ProductDialog$lambda$2610.getInventario();
                        }
                        ItemsKt.m8463OptionItem1Kfb2uI(m8375getBluePrimary0d7_KjU, m8385getWhite0d7_KjU, icon_inventory, str3, String.valueOf(inventario4), (Function0<Unit>) null, composer3, 54, 32);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ProductDialog$lambda$9(state6).getProductSizes() != null) {
                            composer3.startReplaceGroup(545547006);
                            TextKt.m2803Text4IGK_g(Strings.lb_elige_talla, PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), 0.0f, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(4));
                            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2));
                            Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
                            boolean changed5 = composer3.changed(state6);
                            Object rememberedValue22 = composer3.rememberedValue();
                            if (changed5 || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                                mutableState15 = mutableState10;
                                mutableState16 = mutableState12;
                                Function1 function14 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        Unit ProductDialog$lambda$55$lambda$54;
                                        ProductDialog$lambda$55$lambda$54 = ProductDialogKt.ProductDialog$lambda$55$lambda$54(State.this, mutableState15, mutableState16, (LazyListScope) obj4);
                                        return ProductDialog$lambda$55$lambda$54;
                                    }
                                };
                                composer3.updateRememberedValue(function14);
                                obj3 = function14;
                            } else {
                                mutableState15 = mutableState10;
                                mutableState16 = mutableState12;
                                obj3 = rememberedValue22;
                            }
                            LazyDslKt.LazyRow(m1044padding3ABfNKs, null, null, false, horizontalOrVertical, null, null, false, null, (Function1) obj3, composer3, 24582, 494);
                        } else {
                            mutableState15 = mutableState10;
                            mutableState16 = mutableState12;
                            composer3.startReplaceGroup(536400518);
                        }
                        composer3.endReplaceGroup();
                        if (ProductDialog$lambda$13(mutableState15) != null) {
                            composer3.startReplaceGroup(547681914);
                            SizeDTO ProductDialog$lambda$139 = ProductDialog$lambda$13(mutableState15);
                            Intrinsics.checkNotNull(ProductDialog$lambda$139);
                            if (ProductDialog$lambda$139.getPrecio() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                                SizeDTO ProductDialog$lambda$1310 = ProductDialog$lambda$13(mutableState15);
                                Intrinsics.checkNotNull(ProductDialog$lambda$1310);
                                if (ProductDialog$lambda$1310.getCantidad() > 0) {
                                    composer3.startReplaceGroup(547762328);
                                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Object rememberedValue23 = composer3.rememberedValue();
                                    if (rememberedValue23 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue23 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit ProductDialog$lambda$58$lambda$57;
                                                ProductDialog$lambda$58$lambda$57 = ProductDialogKt.ProductDialog$lambda$58$lambda$57(MutableState.this, mutableState8);
                                                return ProductDialog$lambda$58$lambda$57;
                                            }
                                        };
                                        composer3.updateRememberedValue(rememberedValue23);
                                    }
                                    Function0 function03 = (Function0) rememberedValue23;
                                    Object rememberedValue24 = composer3.rememberedValue();
                                    if (rememberedValue24 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue24 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit ProductDialog$lambda$60$lambda$59;
                                                ProductDialog$lambda$60$lambda$59 = ProductDialogKt.ProductDialog$lambda$60$lambda$59(MutableState.this);
                                                return ProductDialog$lambda$60$lambda$59;
                                            }
                                        };
                                        composer3.updateRememberedValue(rememberedValue24);
                                    }
                                    Function0 function04 = (Function0) rememberedValue24;
                                    int ProductDialog$lambda$7 = ProductDialog$lambda$7(mutableState8);
                                    listProductViewModel7 = listProductViewModel5;
                                    dataStoreManager3 = dataStoreManager;
                                    boolean changedInstance3 = composer3.changedInstance(listProductViewModel7) | (i19 == 536870912) | composer3.changedInstance(dataStoreManager3);
                                    Object rememberedValue25 = composer3.rememberedValue();
                                    if (changedInstance3 || rememberedValue25 == Composer.INSTANCE.getEmpty()) {
                                        Function0 function05 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit ProductDialog$lambda$62$lambda$61;
                                                ProductDialog$lambda$62$lambda$61 = ProductDialogKt.ProductDialog$lambda$62$lambda$61(ListProductViewModel.this, user, dataStoreManager3);
                                                return ProductDialog$lambda$62$lambda$61;
                                            }
                                        };
                                        composer3.updateRememberedValue(function05);
                                        obj2 = function05;
                                    } else {
                                        obj2 = rememberedValue25;
                                    }
                                    Function0 function06 = (Function0) obj2;
                                    Object rememberedValue26 = composer3.rememberedValue();
                                    if (rememberedValue26 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue26 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda10
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit unit4;
                                                unit4 = Unit.INSTANCE;
                                                return unit4;
                                            }
                                        };
                                        composer3.updateRememberedValue(rememberedValue26);
                                    }
                                    ComponentsKt.AddBolsaBar(fillMaxWidth$default, function03, function04, ProductDialog$lambda$7, function06, (Function0) rememberedValue26, false, composer3, 1769910, 0);
                                    composer3.endReplaceGroup();
                                }
                            }
                            dataStoreManager3 = dataStoreManager;
                            listProductViewModel7 = listProductViewModel5;
                            composer3.startReplaceGroup(536400518);
                            composer3.endReplaceGroup();
                        } else {
                            dataStoreManager3 = dataStoreManager;
                            listProductViewModel7 = listProductViewModel5;
                            composer3.startReplaceGroup(536400518);
                        }
                        composer3.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, f), composer3, 0);
                        Boolean valueOf = Boolean.valueOf(ProductDialog$lambda$32(state5).getAddBagBoolean());
                        State state8 = state5;
                        ProductViewModel productViewModel9 = productViewModel6;
                        boolean changed6 = composer3.changed(state8) | composer3.changedInstance(navigationViewModel);
                        ProductDialogKt$ProductDialog$14$1 rememberedValue27 = composer3.rememberedValue();
                        if (changed6 || rememberedValue27 == Composer.INSTANCE.getEmpty()) {
                            mutableState17 = mutableState15;
                            bool2 = valueOf;
                            listProductViewModel6 = listProductViewModel7;
                            state7 = state6;
                            z = true;
                            dataStoreManager4 = dataStoreManager3;
                            mutableState18 = mutableState16;
                            rememberedValue27 = new ProductDialogKt$ProductDialog$14$1(navigationViewModel, state8, mutableState16, mutableState11, mutableState9, null);
                            composer3.updateRememberedValue(rememberedValue27);
                        } else {
                            listProductViewModel6 = listProductViewModel7;
                            mutableState18 = mutableState16;
                            mutableState17 = mutableState15;
                            state7 = state6;
                            z = true;
                            bool2 = valueOf;
                            dataStoreManager4 = dataStoreManager3;
                        }
                        EffectsKt.LaunchedEffect(bool2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue27, composer3, 0);
                        if (ProductDialog$lambda$30(mutableState9)) {
                            composer3.startReplaceGroup(549657823);
                            boolean ProductDialog$lambda$19 = ProductDialog$lambda$19(mutableState18);
                            boolean ProductDialog$lambda$28 = ProductDialog$lambda$28(collectAsState6);
                            Object rememberedValue28 = composer3.rememberedValue();
                            if (rememberedValue28 == Composer.INSTANCE.getEmpty()) {
                                mutableState20 = mutableState9;
                                rememberedValue28 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ProductDialog$lambda$67$lambda$66;
                                        ProductDialog$lambda$67$lambda$66 = ProductDialogKt.ProductDialog$lambda$67$lambda$66(MutableState.this);
                                        return ProductDialog$lambda$67$lambda$66;
                                    }
                                };
                                composer3.updateRememberedValue(rememberedValue28);
                            } else {
                                mutableState20 = mutableState9;
                            }
                            Function0 function07 = (Function0) rememberedValue28;
                            Object rememberedValue29 = composer3.rememberedValue();
                            if (rememberedValue29 == Composer.INSTANCE.getEmpty()) {
                                mutableState19 = mutableState11;
                                rememberedValue29 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        Unit ProductDialog$lambda$69$lambda$68;
                                        ProductDialog$lambda$69$lambda$68 = ProductDialogKt.ProductDialog$lambda$69$lambda$68(MutableState.this, mutableState20, (String) obj4);
                                        return ProductDialog$lambda$69$lambda$68;
                                    }
                                };
                                composer3.updateRememberedValue(rememberedValue29);
                            } else {
                                mutableState19 = mutableState11;
                            }
                            mutableState13 = mutableState17;
                            ConfirmTypeSendDialogKt.ConfirmTypeSendDialog(navigationViewModel, function07, (Function1) rememberedValue29, ProductDialog$lambda$19, ProductDialog$lambda$28, composer3, (i10 & 14) | 432, 0);
                        } else {
                            mutableState13 = mutableState17;
                            mutableState19 = mutableState11;
                            composer3.startReplaceGroup(536400518);
                        }
                        composer3.endReplaceGroup();
                        String ProductDialog$lambda$16 = ProductDialog$lambda$16(mutableState19);
                        BagViewModel bagViewModel8 = bagViewModel6;
                        boolean changedInstance4 = composer3.changedInstance(dataStoreManager4) | composer3.changedInstance(navigationViewModel) | composer3.changedInstance(bagViewModel8) | (i19 == 536870912 ? z : false) | ((i18 & 14) == 4 ? z : false);
                        ProductDialogKt$ProductDialog$17$1 rememberedValue30 = composer3.rememberedValue();
                        if (changedInstance4 || rememberedValue30 == Composer.INSTANCE.getEmpty()) {
                            bagViewModel7 = bagViewModel8;
                            MutableState mutableState23 = mutableState8;
                            str2 = ProductDialog$lambda$16;
                            mutableState14 = mutableState8;
                            mutableState11 = mutableState19;
                            dataStoreManager2 = dataStoreManager;
                            navigationViewModel2 = navigationViewModel;
                            i15 = i18;
                            productViewModel7 = productViewModel9;
                            rememberedValue30 = new ProductDialogKt$ProductDialog$17$1(dataStoreManager, navigationViewModel, bagViewModel8, user, mutableState19, mutableState13, mutableState6, mutableState23, navigateStores, null);
                            composer3.updateRememberedValue(rememberedValue30);
                        } else {
                            bagViewModel7 = bagViewModel8;
                            mutableState14 = mutableState8;
                            mutableState11 = mutableState19;
                            dataStoreManager2 = dataStoreManager4;
                            str2 = ProductDialog$lambda$16;
                            navigationViewModel2 = navigationViewModel;
                            i15 = i18;
                            productViewModel7 = productViewModel9;
                        }
                        EffectsKt.LaunchedEffect(str2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue30, composer3, 0);
                    } else {
                        navigationViewModel2 = navigationViewModel;
                        mutableState13 = mutableState10;
                        mutableState14 = mutableState8;
                        i15 = i18;
                        state7 = state6;
                        listProductViewModel6 = listProductViewModel5;
                        bagViewModel7 = bagViewModel6;
                        z = true;
                        dataStoreManager2 = dataStoreManager;
                        productViewModel7 = productViewModel6;
                        composer3.startReplaceGroup(536400518);
                    }
                    composer3.endReplaceGroup();
                    BagDTO succesBagAdd = ProductDialog$lambda$10(collectAsState4).getSuccesBagAdd();
                    succesBagAddStore = ProductDialog$lambda$10(collectAsState4).getSuccesBagAddStore();
                    State state9 = state3;
                    changed = composer3.changed(collectAsState4) | composer3.changedInstance(dataStoreManager2) | composer3.changedInstance(productViewModel7) | composer3.changedInstance(navigationViewModel2) | (i12 != 1048576 ? z : false) | ((i15 & 896) != 256 ? z : false) | composer3.changed(state9);
                    rememberedValue12 = composer3.rememberedValue();
                    if (!changed || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableState24 = mutableState13;
                        productViewModel8 = productViewModel7;
                        bagDTO = succesBagAddStore;
                        rememberedValue12 = new ProductDialogKt$ProductDialog$18$1(dataStoreManager, productViewModel7, navigationViewModel, llave, collectAsState4, mutableState14, mutableState24, navigateBag, state9, null);
                        composer3.updateRememberedValue(rememberedValue12);
                    } else {
                        productViewModel8 = productViewModel7;
                        bagDTO = succesBagAddStore;
                    }
                    EffectsKt.LaunchedEffect(succesBagAdd, bagDTO, (Function2) rememberedValue12, composer3, 0);
                    Boolean valueOf2 = Boolean.valueOf(ProductDialog$lambda$11(state4).getShowBottomDialog());
                    State state10 = state4;
                    State state11 = state7;
                    changed2 = composer3.changed(state10) | composer3.changed(state11);
                    rememberedValue13 = composer3.rememberedValue();
                    if (!changed2 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue13 = new ProductDialogKt$ProductDialog$19$1(state10, state11, null);
                        composer3.updateRememberedValue(rememberedValue13);
                    }
                    EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue13, composer3, 0);
                    Screen screen2 = screen;
                    changed3 = composer3.changed(screen2 != null ? -1 : screen2.ordinal()) | composer3.changedInstance(dataStoreManager2);
                    rememberedValue14 = composer3.rememberedValue();
                    if (!changed3 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue14 = new ProductDialogKt$ProductDialog$20$1(screen2, dataStoreManager2, null);
                        composer3.updateRememberedValue(rememberedValue14);
                    }
                    EffectsKt.LaunchedEffect(screen2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue14, composer3, 0);
                    NavBackStackEntry currentBackStackEntry = navController.getCurrentBackStackEntry();
                    bool = (currentBackStackEntry != null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : (Boolean) savedStateHandle.get("return");
                    changed4 = composer3.changed(bool) | composer3.changedInstance(navController);
                    rememberedValue15 = composer3.rememberedValue();
                    if (!changed4 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue15 = new ProductDialogKt$ProductDialog$21$1(bool, navController, mutableState11, null);
                        composer3.updateRememberedValue(rememberedValue15);
                    }
                    EffectsKt.LaunchedEffect(bool, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue15, composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    productViewModel2 = productViewModel8;
                    listProductViewModel2 = listProductViewModel6;
                    bagViewModel2 = bagViewModel7;
                    composer2 = composer3;
                }
            } else {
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
                productViewModel5 = productViewModel;
                bagViewModel4 = bagViewModel;
                listProductViewModel3 = listProductViewModel;
            }
            i6 = i4;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            bottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getBottom();
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            mutableState = (MutableState) rememberedValue;
            collectAsState = SnapshotStateKt.collectAsState(productViewModel5.getState(), null, startRestartGroup, 0, 1);
            State collectAsState42 = SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
            State collectAsState52 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
            }
            MutableState mutableState212 = (MutableState) rememberedValue2;
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
            }
            MutableState mutableState222 = (MutableState) rememberedValue3;
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 != Composer.INSTANCE.getEmpty()) {
            }
            mutableState4 = (MutableState) rememberedValue4;
            collectAsState2 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getTOTAL_BAG(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, startRestartGroup, 48, 2);
            rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 != Composer.INSTANCE.getEmpty()) {
            }
            mutableState5 = (MutableState) rememberedValue5;
            rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            }
            mutableState6 = (MutableState) rememberedValue6;
            State collectAsState62 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getCHECKED_SESION(), false), false, null, startRestartGroup, 48, 2);
            rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i6 >> 12) & 14) | 48);
            rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 != Composer.INSTANCE.getEmpty()) {
            }
            mutableState7 = (MutableState) rememberedValue7;
            collectAsState3 = SnapshotStateKt.collectAsState(listProductViewModel3.getState(), coroutineContext, startRestartGroup, 0, 1);
            Unit unit4 = Unit.INSTANCE;
            changedInstance = startRestartGroup.changedInstance(bagViewModel4);
            rememberedValue8 = startRestartGroup.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue8 = new ProductDialogKt$ProductDialog$4$1(bagViewModel4, null);
            startRestartGroup.updateRememberedValue(rememberedValue8);
            EffectsKt.LaunchedEffect(unit4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 6);
            List<String> productShots2 = ProductDialog$lambda$9(collectAsState).getProductShots();
            i8 = 3670016 & i6;
            i9 = 1879048192 & i6;
            listProductViewModel4 = listProductViewModel3;
            bagViewModel5 = bagViewModel4;
            changedInstance2 = (i8 != 1048576) | startRestartGroup.changedInstance(productViewModel5) | startRestartGroup.changedInstance(navigationViewModel) | (i9 != 536870912) | ((29360128 & i6) != 8388608) | startRestartGroup.changed(collectAsState) | ((458752 & i6) != 131072);
            rememberedValue9 = startRestartGroup.rememberedValue();
            if (changedInstance2) {
            }
            mutableState8 = mutableState;
            mutableState9 = mutableState7;
            mutableState10 = mutableState2;
            i10 = i6;
            Composer composer42 = startRestartGroup;
            f = bottom;
            listProductViewModel5 = listProductViewModel4;
            state2 = collectAsState;
            bagViewModel6 = bagViewModel5;
            i11 = i9;
            mutableState11 = mutableState3;
            state3 = collectAsState2;
            i12 = i8;
            screen = rememberCurrentScreen;
            state4 = state;
            state5 = collectAsState3;
            productViewModel6 = productViewModel5;
            mutableState12 = mutableState4;
            i13 = 0;
            rememberedValue9 = new ProductDialogKt$ProductDialog$5$1(productViewModel5, navigationViewModel, llave, user, codigo, imagen, state2, mutableState5, null);
            composer42.updateRememberedValue(rememberedValue9);
            composer3 = composer42;
            EffectsKt.LaunchedEffect(llave, codigo, productShots2, (Function2) rememberedValue9, composer3, (i10 >> 18) & WebSocketProtocol.PAYLOAD_SHORT);
            ProductDTO productGeneral2 = ProductDialog$lambda$9(state2).getProductGeneral();
            List<SizeDTO> productSizes2 = ProductDialog$lambda$9(state2).getProductSizes();
            state6 = state2;
            int i192 = i11;
            i14 = (composer3.changed(state6) ? 1 : 0) | (i192 != 536870912 ? 1 : i13) | (composer3.changedInstance(productViewModel6) ? 1 : 0);
            rememberedValue10 = composer3.rememberedValue();
            if (i14 == 0) {
            }
            rememberedValue10 = new ProductDialogKt$ProductDialog$6$1(user, productViewModel6, state6, mutableState6, mutableState10, null);
            composer3.updateRememberedValue(rememberedValue10);
            EffectsKt.LaunchedEffect(productGeneral2, productSizes2, (Function2) rememberedValue10, composer3, i13);
            SizeDTO ProductDialog$lambda$1311 = ProductDialog$lambda$13(mutableState10);
            rememberedValue11 = composer3.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
            }
            EffectsKt.LaunchedEffect(ProductDialog$lambda$1311, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue11, composer3, i13);
            if (ProductDialog$lambda$26(mutableState6) == null) {
            }
            composer3.endReplaceGroup();
            BagDTO succesBagAdd2 = ProductDialog$lambda$10(collectAsState42).getSuccesBagAdd();
            succesBagAddStore = ProductDialog$lambda$10(collectAsState42).getSuccesBagAddStore();
            State state92 = state3;
            changed = composer3.changed(collectAsState42) | composer3.changedInstance(dataStoreManager2) | composer3.changedInstance(productViewModel7) | composer3.changedInstance(navigationViewModel2) | (i12 != 1048576 ? z : false) | ((i15 & 896) != 256 ? z : false) | composer3.changed(state92);
            rememberedValue12 = composer3.rememberedValue();
            if (changed) {
            }
            MutableState mutableState242 = mutableState13;
            productViewModel8 = productViewModel7;
            bagDTO = succesBagAddStore;
            rememberedValue12 = new ProductDialogKt$ProductDialog$18$1(dataStoreManager, productViewModel7, navigationViewModel, llave, collectAsState42, mutableState14, mutableState242, navigateBag, state92, null);
            composer3.updateRememberedValue(rememberedValue12);
            EffectsKt.LaunchedEffect(succesBagAdd2, bagDTO, (Function2) rememberedValue12, composer3, 0);
            Boolean valueOf22 = Boolean.valueOf(ProductDialog$lambda$11(state4).getShowBottomDialog());
            State state102 = state4;
            State state112 = state7;
            changed2 = composer3.changed(state102) | composer3.changed(state112);
            rememberedValue13 = composer3.rememberedValue();
            if (!changed2) {
            }
            rememberedValue13 = new ProductDialogKt$ProductDialog$19$1(state102, state112, null);
            composer3.updateRememberedValue(rememberedValue13);
            EffectsKt.LaunchedEffect(valueOf22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue13, composer3, 0);
            Screen screen22 = screen;
            changed3 = composer3.changed(screen22 != null ? -1 : screen22.ordinal()) | composer3.changedInstance(dataStoreManager2);
            rememberedValue14 = composer3.rememberedValue();
            if (!changed3) {
            }
            rememberedValue14 = new ProductDialogKt$ProductDialog$20$1(screen22, dataStoreManager2, null);
            composer3.updateRememberedValue(rememberedValue14);
            EffectsKt.LaunchedEffect(screen22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue14, composer3, 0);
            NavBackStackEntry currentBackStackEntry2 = navController.getCurrentBackStackEntry();
            if (currentBackStackEntry2 != null) {
            }
            changed4 = composer3.changed(bool) | composer3.changedInstance(navController);
            rememberedValue15 = composer3.rememberedValue();
            if (!changed4) {
            }
            rememberedValue15 = new ProductDialogKt$ProductDialog$21$1(bool, navController, mutableState11, null);
            composer3.updateRememberedValue(rememberedValue15);
            EffectsKt.LaunchedEffect(bool, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue15, composer3, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
            productViewModel2 = productViewModel8;
            listProductViewModel2 = listProductViewModel6;
            bagViewModel2 = bagViewModel7;
            composer2 = composer3;
        } else {
            Composer composer5 = startRestartGroup;
            composer5.skipToGroupEnd();
            productViewModel2 = productViewModel;
            bagViewModel2 = bagViewModel;
            listProductViewModel2 = listProductViewModel;
            composer2 = composer5;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    Unit ProductDialog$lambda$75;
                    ProductDialog$lambda$75 = ProductDialogKt.ProductDialog$lambda$75(NavigationViewModel.this, productViewModel2, bagViewModel2, listProductViewModel2, navController, imagen, llave, codigo, dataStoreManager, user, navigateStores, navigateShots, navigateBag, i, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                    return ProductDialog$lambda$75;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ProductDialog$lambda$7(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductDialog$lambda$8(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SizeDTO ProductDialog$lambda$13(MutableState<SizeDTO> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProductDialog$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProductDialog$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductDialog$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<String> ProductDialog$lambda$23(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDTO ProductDialog$lambda$26(MutableState<ProductDTO> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ProductDialog$lambda$30(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductDialog$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$46$lambda$42$lambda$41(Function2 function2, List shots, int i) {
        Intrinsics.checkNotNullParameter(shots, "shots");
        function2.invoke(shots, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$55$lambda$54(final State state, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        List<SizeDTO> productSizes = ProductDialog$lambda$9(state).getProductSizes();
        Intrinsics.checkNotNull(productSizes);
        LazyListScope.items$default(LazyRow, productSizes.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-538480974, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ProductDialog$lambda$55$lambda$54$lambda$53;
                ProductDialog$lambda$55$lambda$54$lambda$53 = ProductDialogKt.ProductDialog$lambda$55$lambda$54$lambda$53(State.this, mutableState, mutableState2, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return ProductDialog$lambda$55$lambda$54$lambda$53;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$55$lambda$54$lambda$53(State state, final MutableState mutableState, MutableState mutableState2, LazyItemScope items, int i, Composer composer, int i2) {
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
                ComposerKt.traceEventStart(-538480974, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialog.<anonymous>.<anonymous>.<anonymous> (ProductDialog.kt:199)");
            }
            List<SizeDTO> productSizes = ProductDialog$lambda$9(state).getProductSizes();
            Intrinsics.checkNotNull(productSizes);
            final SizeDTO sizeDTO = productSizes.get(i);
            boolean areEqual = Intrinsics.areEqual(sizeDTO, ProductDialog$lambda$13(mutableState));
            boolean z = sizeDTO.getCantidad() == 0;
            Boolean valueOf = Boolean.valueOf(areEqual);
            boolean changed = composer.changed(areEqual) | composer.changedInstance(sizeDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new ProductDialogKt$ProductDialog$9$1$1$1$1(areEqual, sizeDTO, mutableState2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 0);
            Util util = Util.INSTANCE;
            float f = 4;
            Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(ShadowKt.m3985shadows4CzXII$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 2, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null), areEqual ? Color.INSTANCE.m4376getBlack0d7_KjU() : ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)));
            boolean changedInstance = composer.changedInstance(sizeDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductDialog$lambda$55$lambda$54$lambda$53$lambda$49$lambda$48;
                        ProductDialog$lambda$55$lambda$54$lambda$53$lambda$49$lambda$48 = ProductDialogKt.ProductDialog$lambda$55$lambda$54$lambda$53$lambda$49$lambda$48(SizeDTO.this, mutableState);
                        return ProductDialog$lambda$55$lambda$54$lambda$53$lambda$49$lambda$48;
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
                composer.startReplaceGroup(1633369539);
                Modifier matchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                Object rememberedValue3 = composer.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit ProductDialog$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50;
                            ProductDialog$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50 = ProductDialogKt.ProductDialog$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50((DrawScope) obj);
                            return ProductDialog$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                CanvasKt.Canvas(matchParentSize, (Function1) rememberedValue3, composer, 48);
            } else {
                composer.startReplaceGroup(1622809482);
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
    public static final Unit ProductDialog$lambda$55$lambda$54$lambda$53$lambda$49$lambda$48(SizeDTO sizeDTO, MutableState mutableState) {
        mutableState.setValue(sizeDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long m4101constructorimpl = Offset.m4101constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo4912getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo4912getSizeNHjbRc() & 4294967295L));
        DrawScope.m4898drawLineNGM6Ib0$default(Canvas, ColorsApp.INSTANCE.m8384getRed0d7_KjU(), m4101constructorimpl, Offset.m4101constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat))), 5.0f, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$58$lambda$57(MutableState mutableState, MutableState mutableState2) {
        SizeDTO ProductDialog$lambda$13 = ProductDialog$lambda$13(mutableState);
        if (ProductDialog$lambda$13 != null) {
            if (ProductDialog$lambda$13.getCantidad() == 0 && ProductDialog$lambda$7(mutableState2) < 3) {
                ProductDialog$lambda$8(mutableState2, ProductDialog$lambda$7(mutableState2) + 1);
            } else if (ProductDialog$lambda$7(mutableState2) < ProductDialog$lambda$13.getCantidad()) {
                ProductDialog$lambda$8(mutableState2, ProductDialog$lambda$7(mutableState2) + 1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$60$lambda$59(MutableState mutableState) {
        if (ProductDialog$lambda$7(mutableState) > 1) {
            ProductDialog$lambda$8(mutableState, ProductDialog$lambda$7(mutableState) - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$62$lambda$61(ListProductViewModel listProductViewModel, String str, DataStoreManager dataStoreManager) {
        listProductViewModel.getConfigInit(str, dataStoreManager);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$69$lambda$68(MutableState mutableState, MutableState mutableState2, String option) {
        Intrinsics.checkNotNullParameter(option, "option");
        mutableState.setValue(option);
        ProductDialog$lambda$31(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDialog$lambda$67$lambda$66(MutableState mutableState) {
        ProductDialog$lambda$31(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductState ProductDialog$lambda$9(State<ProductState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState ProductDialog$lambda$10(State<BagState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUiState ProductDialog$lambda$11(State<AppUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double ProductDialog$lambda$21(State<Double> state) {
        return state.getValue().doubleValue();
    }

    private static final boolean ProductDialog$lambda$28(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState ProductDialog$lambda$32(State<LisProductState> state) {
        return state.getValue();
    }
}
