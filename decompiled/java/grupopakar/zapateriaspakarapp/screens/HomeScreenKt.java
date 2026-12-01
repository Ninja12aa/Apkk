package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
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
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SingletonAsyncImageKt;
import coil3.compose.SingletonAsyncImagePainterKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.BrandsDTO;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionCollection;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.CardListKt;
import com.grupopakar.zapateriaspakarapp.ui.components.CollectionCarouselKt;
import com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionState;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¼\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u00112M\u0010\u0016\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00112K\u0010\u001d\u001aG\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u00172K\u0010\u001e\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010#2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0002\u0010(¨\u0006)²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"HomeScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "collectionViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigatePurchaseDetail", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "idOrder", "navigateListProduct", "Lkotlin/Function3;", "", "idCollection", "view", "route", "navigateScreen", "navigateListProducts", "navigateProduct", "shot", "key", "code", "navigateLogin", "Lkotlin/Function0;", "navigateAddressSelect", "navUpdateScreen", "navigateWeView", ImagesContract.URL, "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "composeApp_release", "stateBag", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionState;", "stateList", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "user", "origen"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HomeScreenKt {

    /* compiled from: HomeScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionCollection.values().length];
            try {
                iArr[ActionCollection.CINTILLO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionCollection.BLOQUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActionCollection.INSPITADO_EN_TI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActionCollection.PRODUCTOS_DESTACADOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActionCollection.BANNER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActionCollection.MAS_VENDIDO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ActionCollection.PRODUCTOS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ActionCollection.PANTALLA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ActionCollection.URL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ActionCollection.LISTA_MARCAS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ActionCollection.SIN_ACCION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$45(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, CollectionViewModel collectionViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, Function1 function1, Function3 function3, Function1 function12, Function3 function32, Function3 function33, Function0 function0, Function0 function02, Function0 function03, Function1 function13, int i, int i2, int i3, Composer composer, int i4) {
        HomeScreen(navigationViewModel, bagViewModel, collectionViewModel, listProductViewModel, z, modifier, dataStoreManager, function1, function3, function12, function32, function33, function0, function02, function03, function13, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel HomeScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectionViewModel HomeScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new CollectionViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel HomeScreen$lambda$5$lambda$4(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HomeScreen(final NavigationViewModel navigationViewModel, BagViewModel bagViewModel, CollectionViewModel collectionViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, final DataStoreManager dataUser, final Function1<? super String, Unit> navigatePurchaseDetail, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProduct, final Function1<? super String, Unit> navigateScreen, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, final Function0<Unit> navigateLogin, final Function0<Unit> navigateAddressSelect, final Function0<Unit> navUpdateScreen, final Function1<? super String, Unit> navigateWeView, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Composer composer2;
        final BagViewModel bagViewModel2;
        final CollectionViewModel collectionViewModel2;
        final ListProductViewModel listProductViewModel2;
        final boolean z2;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        BagViewModel bagViewModel3;
        BagViewModel bagViewModel4;
        CollectionViewModel collectionViewModel3;
        ListProductViewModel listProductViewModel3;
        BagViewModel bagViewModel5;
        Modifier modifier3;
        final CollectionViewModel collectionViewModel4;
        final ListProductViewModel listProductViewModel4;
        boolean z3;
        int i8;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        CreationExtras.Empty empty3;
        final State collectAsState;
        Object rememberedValue;
        MutableState mutableState;
        boolean changed;
        HomeScreenKt$HomeScreen$4$1 rememberedValue2;
        HomeScreenKt$HomeScreen$5$1 rememberedValue3;
        boolean changedInstance;
        HomeScreenKt$HomeScreen$6$1 rememberedValue4;
        boolean changed2;
        HomeScreenKt$HomeScreen$7$1 rememberedValue5;
        boolean changedInstance2;
        HomeScreenKt$HomeScreen$8$1 homeScreenKt$HomeScreen$8$1;
        boolean changed3;
        HomeScreenKt$HomeScreen$9$1 rememberedValue6;
        int i9;
        final MutableState mutableState2;
        DefaultConstructorMarker defaultConstructorMarker;
        int i10;
        Composer composer3;
        SolidColor solidColor;
        boolean changedInstance3;
        Object rememberedValue7;
        boolean changed4;
        HomeScreenKt$HomeScreen$12$1 rememberedValue8;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateListProduct, "navigateListProduct");
        Intrinsics.checkNotNullParameter(navigateScreen, "navigateScreen");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Intrinsics.checkNotNullParameter(navigateLogin, "navigateLogin");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        Intrinsics.checkNotNullParameter(navUpdateScreen, "navUpdateScreen");
        Intrinsics.checkNotNullParameter(navigateWeView, "navigateWeView");
        Composer startRestartGroup = composer.startRestartGroup(120272382);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && startRestartGroup.changedInstance(bagViewModel)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(collectionViewModel)) {
                i12 = 256;
                i4 |= i12;
            }
            i12 = 128;
            i4 |= i12;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changedInstance(listProductViewModel)) {
                i11 = 2048;
                i4 |= i11;
            }
            i11 = 1024;
            i4 |= i11;
        }
        int i13 = i3 & 16;
        if (i13 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changed(z) ? 16384 : 8192;
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i4 |= startRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i4 |= startRestartGroup.changedInstance(dataUser) ? 1048576 : 524288;
            }
            if ((i & 12582912) == 0) {
                i4 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i4 |= startRestartGroup.changedInstance(navigateListProduct) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i & 805306368) == 0) {
                i4 |= startRestartGroup.changedInstance(navigateScreen) ? 536870912 : 268435456;
            }
            if ((i2 & 6) != 0) {
                i6 = i2 | (startRestartGroup.changedInstance(navigateListProducts) ? 4 : 2);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                i6 |= startRestartGroup.changedInstance(navigateProduct) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i6 |= startRestartGroup.changedInstance(navigateLogin) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i6 |= startRestartGroup.changedInstance(navigateAddressSelect) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i6 |= startRestartGroup.changedInstance(navUpdateScreen) ? 16384 : 8192;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i6 |= startRestartGroup.changedInstance(navigateWeView) ? 131072 : 65536;
            }
            i7 = i6;
            if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (74899 & i7) != 74898, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i3 & 2) != 0) {
                        Object rememberedValue9 = startRestartGroup.rememberedValue();
                        if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    BagViewModel HomeScreen$lambda$1$lambda$0;
                                    HomeScreen$lambda$1$lambda$0 = HomeScreenKt.HomeScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return HomeScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue9);
                        }
                        Function1 function1 = (Function1) rememberedValue9;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                        initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function1);
                        ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                        if (current instanceof HasDefaultViewModelProviderFactory) {
                            empty3 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty3 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty3, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        bagViewModel3 = (BagViewModel) viewModel;
                        i4 &= -113;
                    } else {
                        bagViewModel3 = bagViewModel;
                    }
                    if ((i3 & 4) != 0) {
                        Object rememberedValue10 = startRestartGroup.rememberedValue();
                        if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue10 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    CollectionViewModel HomeScreen$lambda$3$lambda$2;
                                    HomeScreen$lambda$3$lambda$2 = HomeScreenKt.HomeScreen$lambda$3$lambda$2((CreationExtras) obj);
                                    return HomeScreen$lambda$3$lambda$2;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue10);
                        }
                        Function1 function12 = (Function1) rememberedValue10;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current2 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(CollectionViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                        bagViewModel4 = bagViewModel3;
                        initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(CollectionViewModel.class), function12);
                        ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                        if (current2 instanceof HasDefaultViewModelProviderFactory) {
                            empty2 = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                        } else {
                            empty2 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty2, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        collectionViewModel3 = (CollectionViewModel) viewModel2;
                        i4 &= -897;
                    } else {
                        bagViewModel4 = bagViewModel3;
                        collectionViewModel3 = collectionViewModel;
                    }
                    if ((i3 & 8) != 0) {
                        Object rememberedValue11 = startRestartGroup.rememberedValue();
                        if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue11 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ListProductViewModel HomeScreen$lambda$5$lambda$4;
                                    HomeScreen$lambda$5$lambda$4 = HomeScreenKt.HomeScreen$lambda$5$lambda$4((CreationExtras) obj);
                                    return HomeScreen$lambda$5$lambda$4;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue11);
                        }
                        Function1 function13 = (Function1) rememberedValue11;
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
                        i4 &= -7169;
                    } else {
                        listProductViewModel3 = listProductViewModel;
                    }
                    boolean z4 = i13 != 0 ? true : z;
                    if (i5 != 0) {
                        bagViewModel5 = bagViewModel4;
                        collectionViewModel4 = collectionViewModel3;
                        z3 = z4;
                        modifier3 = Modifier.INSTANCE;
                        i8 = i4;
                        listProductViewModel4 = listProductViewModel3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(120272382, i8, i7, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen (HomeScreen.kt:91)");
                        }
                        State collectAsState2 = SnapshotStateKt.collectAsState(bagViewModel5.getState(), null, startRestartGroup, 0, 1);
                        collectAsState = SnapshotStateKt.collectAsState(collectionViewModel4.getState(), null, startRestartGroup, 0, 1);
                        final State collectAsState3 = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        mutableState = (MutableState) rememberedValue;
                        ProvidableCompositionLocal<UriHandler> localUriHandler = CompositionLocalsKt.getLocalUriHandler();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localUriHandler);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        UriHandler uriHandler = (UriHandler) consume;
                        State collectAsState4 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getID_ORIGEN(), 0), 0, null, startRestartGroup, 48, 2);
                        Integer valueOf = Integer.valueOf(HomeScreen$lambda$12(collectAsState4));
                        changed = startRestartGroup.changed(collectAsState4) | startRestartGroup.changedInstance(listProductViewModel4);
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new HomeScreenKt$HomeScreen$4$1(listProductViewModel4, collectAsState4, null);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                        String idUser = UserModel.INSTANCE.getIdUser();
                        String token = UserModel.INSTANCE.getToken();
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new HomeScreenKt$HomeScreen$5$1(mutableState, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        EffectsKt.LaunchedEffect(idUser, token, (Function2) rememberedValue3, startRestartGroup, 0);
                        String idUser2 = UserModel.INSTANCE.getIdUser();
                        changedInstance = startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(dataUser);
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (!changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = new HomeScreenKt$HomeScreen$6$1(listProductViewModel4, dataUser, null);
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        EffectsKt.LaunchedEffect(idUser2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                        Object[] objArr = {HomeScreen$lambda$7(collectAsState).getCollections(), HomeScreen$lambda$8(collectAsState3).getProductsPreferences(), HomeScreen$lambda$8(collectAsState3).getProductsTop(), HomeScreen$lambda$10(mutableState)};
                        changed2 = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(collectionViewModel4) | startRestartGroup.changed(collectAsState3) | startRestartGroup.changedInstance(listProductViewModel4);
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (!changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new HomeScreenKt$HomeScreen$7$1(collectionViewModel4, listProductViewModel4, collectAsState, collectAsState3, mutableState, null);
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                        }
                        EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, 0);
                        String idOrderPurchaseNow = PurchaseModel.INSTANCE.getIdOrderPurchaseNow();
                        String idOrderPurchase = PurchaseModel.INSTANCE.getIdOrderPurchase();
                        changedInstance2 = startRestartGroup.changedInstance(bagViewModel5) | startRestartGroup.changedInstance(dataUser);
                        Object rememberedValue12 = startRestartGroup.rememberedValue();
                        if (!changedInstance2 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            homeScreenKt$HomeScreen$8$1 = new HomeScreenKt$HomeScreen$8$1(bagViewModel5, dataUser, null);
                            startRestartGroup.updateRememberedValue(homeScreenKt$HomeScreen$8$1);
                        } else {
                            homeScreenKt$HomeScreen$8$1 = rememberedValue12;
                        }
                        EffectsKt.LaunchedEffect(idOrderPurchaseNow, idOrderPurchase, (Function2) homeScreenKt$HomeScreen$8$1, startRestartGroup, 0);
                        String validateStatusOrder = HomeScreen$lambda$6(collectAsState2).getValidateStatusOrder();
                        changed3 = startRestartGroup.changed(collectAsState2) | startRestartGroup.changedInstance(dataUser) | ((29360128 & i8) != 8388608) | startRestartGroup.changedInstance(bagViewModel5);
                        rememberedValue6 = startRestartGroup.rememberedValue();
                        if (!changed3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            i9 = i7;
                            mutableState2 = mutableState;
                            defaultConstructorMarker = null;
                            i10 = i8;
                            rememberedValue6 = new HomeScreenKt$HomeScreen$9$1(dataUser, navigatePurchaseDetail, bagViewModel5, collectAsState2, null);
                            composer3 = startRestartGroup;
                            composer3.updateRememberedValue(rememberedValue6);
                        } else {
                            mutableState2 = mutableState;
                            composer3 = startRestartGroup;
                            i9 = i7;
                            defaultConstructorMarker = null;
                            i10 = i8;
                        }
                        EffectsKt.LaunchedEffect(validateStatusOrder, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer3, 0);
                        if (HomeScreen$lambda$7(collectAsState).getCollections().isEmpty()) {
                            solidColor = Brush.Companion.m4307verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4340boximpl(ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU()), Color.m4340boximpl(ColorsApp.INSTANCE.m8385getWhite0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null);
                        } else {
                            solidColor = new SolidColor(ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), defaultConstructorMarker);
                        }
                        Modifier background$default = BackgroundKt.background$default(modifier3, solidColor, null, 0.0f, 6, null);
                        changedInstance3 = composer3.changedInstance(collectionViewModel4) | composer3.changedInstance(listProductViewModel4);
                        rememberedValue7 = composer3.rememberedValue();
                        if (!changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit HomeScreen$lambda$20$lambda$19;
                                    HomeScreen$lambda$20$lambda$19 = HomeScreenKt.HomeScreen$lambda$20$lambda$19(CollectionViewModel.this, listProductViewModel4, mutableState2);
                                    return HomeScreen$lambda$20$lambda$19;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue7);
                        }
                        final ListProductViewModel listProductViewModel5 = listProductViewModel4;
                        CollectionViewModel collectionViewModel5 = collectionViewModel4;
                        BagViewModel bagViewModel6 = bagViewModel5;
                        composer2 = composer3;
                        ScreenContainerKt.ScreenContainer(background$default, z3, false, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(-938532600, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit HomeScreen$lambda$43;
                                HomeScreen$lambda$43 = HomeScreenKt.HomeScreen$lambda$43(DataStoreManager.this, navigateLogin, navigateAddressSelect, collectAsState, navigateListProducts, navigateWeView, navigateScreen, collectAsState3, listProductViewModel5, navigationViewModel, navigateProduct, navigateListProduct, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return HomeScreen$lambda$43;
                            }
                        }, composer2, 54), composer2, ((i10 >> 9) & 112) | 24576, 4);
                        VersionDTO versionApp = HomeScreen$lambda$8(collectAsState3).getVersionApp();
                        changed4 = composer2.changed(collectAsState3) | ((i9 & 57344) != 16384) | composer2.changedInstance(navigationViewModel) | composer2.changedInstance(uriHandler);
                        rememberedValue8 = composer2.rememberedValue();
                        if (!changed4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = new HomeScreenKt$HomeScreen$12$1(navUpdateScreen, navigationViewModel, collectAsState3, uriHandler, null);
                            composer2.updateRememberedValue(rememberedValue8);
                        }
                        EffectsKt.LaunchedEffect(versionApp, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        bagViewModel2 = bagViewModel6;
                        listProductViewModel2 = listProductViewModel5;
                        collectionViewModel2 = collectionViewModel5;
                        z2 = z3;
                        modifier2 = modifier3;
                    } else {
                        bagViewModel5 = bagViewModel4;
                        modifier3 = modifier;
                        collectionViewModel4 = collectionViewModel3;
                        listProductViewModel4 = listProductViewModel3;
                        z3 = z4;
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
                    bagViewModel5 = bagViewModel;
                    collectionViewModel4 = collectionViewModel;
                    listProductViewModel4 = listProductViewModel;
                    z3 = z;
                    modifier3 = modifier;
                }
                i8 = i4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                State collectAsState22 = SnapshotStateKt.collectAsState(bagViewModel5.getState(), null, startRestartGroup, 0, 1);
                collectAsState = SnapshotStateKt.collectAsState(collectionViewModel4.getState(), null, startRestartGroup, 0, 1);
                final State collectAsState32 = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                }
                mutableState = (MutableState) rememberedValue;
                ProvidableCompositionLocal<UriHandler> localUriHandler2 = CompositionLocalsKt.getLocalUriHandler();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localUriHandler2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                UriHandler uriHandler2 = (UriHandler) consume2;
                State collectAsState42 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getID_ORIGEN(), 0), 0, null, startRestartGroup, 48, 2);
                Integer valueOf2 = Integer.valueOf(HomeScreen$lambda$12(collectAsState42));
                changed = startRestartGroup.changed(collectAsState42) | startRestartGroup.changedInstance(listProductViewModel4);
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue2 = new HomeScreenKt$HomeScreen$4$1(listProductViewModel4, collectAsState42, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                String idUser3 = UserModel.INSTANCE.getIdUser();
                String token2 = UserModel.INSTANCE.getToken();
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                EffectsKt.LaunchedEffect(idUser3, token2, (Function2) rememberedValue3, startRestartGroup, 0);
                String idUser22 = UserModel.INSTANCE.getIdUser();
                changedInstance = startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(dataUser);
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (!changedInstance) {
                }
                rememberedValue4 = new HomeScreenKt$HomeScreen$6$1(listProductViewModel4, dataUser, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
                EffectsKt.LaunchedEffect(idUser22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                Object[] objArr2 = {HomeScreen$lambda$7(collectAsState).getCollections(), HomeScreen$lambda$8(collectAsState32).getProductsPreferences(), HomeScreen$lambda$8(collectAsState32).getProductsTop(), HomeScreen$lambda$10(mutableState)};
                changed2 = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(collectionViewModel4) | startRestartGroup.changed(collectAsState32) | startRestartGroup.changedInstance(listProductViewModel4);
                rememberedValue5 = startRestartGroup.rememberedValue();
                if (!changed2) {
                }
                rememberedValue5 = new HomeScreenKt$HomeScreen$7$1(collectionViewModel4, listProductViewModel4, collectAsState, collectAsState32, mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
                EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, 0);
                String idOrderPurchaseNow2 = PurchaseModel.INSTANCE.getIdOrderPurchaseNow();
                String idOrderPurchase2 = PurchaseModel.INSTANCE.getIdOrderPurchase();
                changedInstance2 = startRestartGroup.changedInstance(bagViewModel5) | startRestartGroup.changedInstance(dataUser);
                Object rememberedValue122 = startRestartGroup.rememberedValue();
                if (changedInstance2) {
                }
                homeScreenKt$HomeScreen$8$1 = new HomeScreenKt$HomeScreen$8$1(bagViewModel5, dataUser, null);
                startRestartGroup.updateRememberedValue(homeScreenKt$HomeScreen$8$1);
                EffectsKt.LaunchedEffect(idOrderPurchaseNow2, idOrderPurchase2, (Function2) homeScreenKt$HomeScreen$8$1, startRestartGroup, 0);
                String validateStatusOrder2 = HomeScreen$lambda$6(collectAsState22).getValidateStatusOrder();
                changed3 = startRestartGroup.changed(collectAsState22) | startRestartGroup.changedInstance(dataUser) | ((29360128 & i8) != 8388608) | startRestartGroup.changedInstance(bagViewModel5);
                rememberedValue6 = startRestartGroup.rememberedValue();
                if (changed3) {
                }
                i9 = i7;
                mutableState2 = mutableState;
                defaultConstructorMarker = null;
                i10 = i8;
                rememberedValue6 = new HomeScreenKt$HomeScreen$9$1(dataUser, navigatePurchaseDetail, bagViewModel5, collectAsState22, null);
                composer3 = startRestartGroup;
                composer3.updateRememberedValue(rememberedValue6);
                EffectsKt.LaunchedEffect(validateStatusOrder2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer3, 0);
                if (HomeScreen$lambda$7(collectAsState).getCollections().isEmpty()) {
                }
                Modifier background$default2 = BackgroundKt.background$default(modifier3, solidColor, null, 0.0f, 6, null);
                changedInstance3 = composer3.changedInstance(collectionViewModel4) | composer3.changedInstance(listProductViewModel4);
                rememberedValue7 = composer3.rememberedValue();
                if (!changedInstance3) {
                }
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit HomeScreen$lambda$20$lambda$19;
                        HomeScreen$lambda$20$lambda$19 = HomeScreenKt.HomeScreen$lambda$20$lambda$19(CollectionViewModel.this, listProductViewModel4, mutableState2);
                        return HomeScreen$lambda$20$lambda$19;
                    }
                };
                composer3.updateRememberedValue(rememberedValue7);
                final ListProductViewModel listProductViewModel52 = listProductViewModel4;
                CollectionViewModel collectionViewModel52 = collectionViewModel4;
                BagViewModel bagViewModel62 = bagViewModel5;
                composer2 = composer3;
                ScreenContainerKt.ScreenContainer(background$default2, z3, false, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(-938532600, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit HomeScreen$lambda$43;
                        HomeScreen$lambda$43 = HomeScreenKt.HomeScreen$lambda$43(DataStoreManager.this, navigateLogin, navigateAddressSelect, collectAsState, navigateListProducts, navigateWeView, navigateScreen, collectAsState32, listProductViewModel52, navigationViewModel, navigateProduct, navigateListProduct, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return HomeScreen$lambda$43;
                    }
                }, composer2, 54), composer2, ((i10 >> 9) & 112) | 24576, 4);
                VersionDTO versionApp2 = HomeScreen$lambda$8(collectAsState32).getVersionApp();
                changed4 = composer2.changed(collectAsState32) | ((i9 & 57344) != 16384) | composer2.changedInstance(navigationViewModel) | composer2.changedInstance(uriHandler2);
                rememberedValue8 = composer2.rememberedValue();
                if (!changed4) {
                }
                rememberedValue8 = new HomeScreenKt$HomeScreen$12$1(navUpdateScreen, navigationViewModel, collectAsState32, uriHandler2, null);
                composer2.updateRememberedValue(rememberedValue8);
                EffectsKt.LaunchedEffect(versionApp2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                bagViewModel2 = bagViewModel62;
                listProductViewModel2 = listProductViewModel52;
                collectionViewModel2 = collectionViewModel52;
                z2 = z3;
                modifier2 = modifier3;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                bagViewModel2 = bagViewModel;
                collectionViewModel2 = collectionViewModel;
                listProductViewModel2 = listProductViewModel;
                z2 = z;
                modifier2 = modifier;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HomeScreen$lambda$45;
                        HomeScreen$lambda$45 = HomeScreenKt.HomeScreen$lambda$45(NavigationViewModel.this, bagViewModel2, collectionViewModel2, listProductViewModel2, z2, modifier2, dataUser, navigatePurchaseDetail, navigateListProduct, navigateScreen, navigateListProducts, navigateProduct, navigateLogin, navigateAddressSelect, navUpdateScreen, navigateWeView, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return HomeScreen$lambda$45;
                    }
                });
                return;
            }
            return;
        }
        i5 = i3 & 32;
        if (i5 == 0) {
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
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        i7 = i6;
        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (74899 & i7) != 74898, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HomeScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$20$lambda$19(CollectionViewModel collectionViewModel, ListProductViewModel listProductViewModel, MutableState mutableState) {
        collectionViewModel.getCollections();
        listProductViewModel.getProductsPreferences(HomeScreen$lambda$10(mutableState), 5);
        listProductViewModel.getProductsTop(HomeScreen$lambda$10(mutableState));
        listProductViewModel.cleanProductsN();
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v19 ??, still in use, count: 1, list:
          (r2v19 ?? I:java.lang.Object) from 0x0190: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer), (r2v19 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:776)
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
    public static final kotlin.Unit HomeScreen$lambda$43(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v19 ??, still in use, count: 1, list:
          (r2v19 ?? I:java.lang.Object) from 0x0190: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer), (r2v19 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:776)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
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
    public static final Unit HomeScreen$lambda$43$lambda$22$lambda$21(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$24$lambda$23(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41(final State state, final Function3 function3, final Function1 function1, final Function1 function12, final State state2, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final Function3 function32, final MutableState mutableState, final Function3 function33, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<CollectionDTO> collections = HomeScreen$lambda$7(state).getCollections();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collections) {
            if (((CollectionDTO) obj).getEsCarrusel()) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-79983477, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33;
                    HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33 = HomeScreenKt.HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33(arrayList2, function3, function1, function12, (LazyItemScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33;
                }
            }), 3, null);
        }
        List<CollectionDTO> collections2 = HomeScreen$lambda$7(state).getCollections();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collections2) {
            CollectionDTO collectionDTO = (CollectionDTO) obj2;
            if (!collectionDTO.getEsCarrusel() && collectionDTO.getAccion() != 5 && collectionDTO.getAccion() != 7 && collectionDTO.getAccion() != 13) {
                arrayList3.add(obj2);
            }
        }
        final List sortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CollectionDTO) t).getOrden()), Integer.valueOf(((CollectionDTO) t2).getOrden()));
            }
        });
        final HomeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$items$default$1 homeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$items$default$1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(CollectionDTO collectionDTO2) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                return invoke((CollectionDTO) obj3);
            }
        };
        LazyColumn.items(sortedWith.size(), null, new Function1<Integer, Object>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(sortedWith.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$lambda$43$lambda$42$lambda$41$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(final LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                long m8591hexToColorvNxB06k;
                Util util;
                String str;
                ComposerKt.sourceInformation(composer, "C178@8826L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final CollectionDTO collectionDTO2 = (CollectionDTO) sortedWith.get(i);
                composer.startReplaceGroup(-326125566);
                switch (HomeScreenKt.WhenMappings.$EnumSwitchMapping$0[collectionDTO2.getAccionEnum().ordinal()]) {
                    case 1:
                        composer.startReplaceGroup(-326553615);
                        if (collectionDTO2.getMetadata().length() <= 0) {
                            composer.startReplaceGroup(-338252457);
                        } else {
                            composer.startReplaceGroup(-326490995);
                            List split$default = StringsKt.split$default((CharSequence) collectionDTO2.getMetadata(), new String[]{";"}, false, 0, 6, (Object) null);
                            if (split$default.size() < 2) {
                                String[] strArr = new String[2];
                                strArr[0] = split$default.size() > 0 ? split$default.get(0) : "";
                                strArr[1] = "";
                                split$default = CollectionsKt.listOf((Object[]) strArr);
                            }
                            if (((CharSequence) split$default.get(0)).length() == 0 || Intrinsics.areEqual(split$default.get(0), Strings.accion_undefined)) {
                                m8591hexToColorvNxB06k = Util.INSTANCE.m8591hexToColorvNxB06k("#1E88E5");
                            } else {
                                m8591hexToColorvNxB06k = Util.INSTANCE.m8591hexToColorvNxB06k((String) split$default.get(0));
                            }
                            final long m8591hexToColorvNxB06k2 = (((CharSequence) split$default.get(1)).length() == 0 || Intrinsics.areEqual(split$default.get(1), Strings.accion_undefined)) ? Util.INSTANCE.m8591hexToColorvNxB06k("#ffffff") : Util.INSTANCE.m8591hexToColorvNxB06k((String) split$default.get(1));
                            ComponentsKt.m8434CardContainercf5BqRc(null, null, m8591hexToColorvNxB06k, ComposableLambdaKt.rememberComposableLambda(2106960778, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                    invoke(boxScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                    Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                    if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2106960778, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:268)");
                                    }
                                    ComponentsKt.m8435CintilloCardRPmYEkk(CollectionDTO.this.getDescripcion(), m8591hexToColorvNxB06k2, composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3072, 3);
                        }
                        composer.endReplaceGroup();
                        composer.endReplaceGroup();
                        break;
                    case 2:
                        composer.startReplaceGroup(-325422580);
                        List split$default2 = StringsKt.split$default((CharSequence) collectionDTO2.getMetadata(), new String[]{";"}, false, 0, 6, (Object) null);
                        if (split$default2.size() < 2) {
                            String[] strArr2 = new String[2];
                            strArr2[0] = split$default2.size() > 0 ? split$default2.get(0) : "";
                            strArr2[1] = "";
                            split$default2 = CollectionsKt.listOf((Object[]) strArr2);
                        }
                        if (((CharSequence) split$default2.get(0)).length() == 0 || Intrinsics.areEqual(split$default2.get(0), Strings.accion_undefined)) {
                            util = Util.INSTANCE;
                            str = "#000000";
                        } else {
                            util = Util.INSTANCE;
                            str = (String) split$default2.get(0);
                        }
                        final long m8591hexToColorvNxB06k3 = util.m8591hexToColorvNxB06k(str);
                        final long m8591hexToColorvNxB06k4 = (((CharSequence) split$default2.get(1)).length() == 0 || Intrinsics.areEqual(split$default2.get(1), Strings.accion_undefined)) ? Util.INSTANCE.m8591hexToColorvNxB06k("#ffffff") : Util.INSTANCE.m8591hexToColorvNxB06k((String) split$default2.get(1));
                        ComponentsKt.m8434CardContainercf5BqRc(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, ComposableLambdaKt.rememberComposableLambda(2032785688, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2032785688, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:280)");
                                }
                                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), m8591hexToColorvNxB06k3, null, 2, null);
                                CollectionDTO collectionDTO3 = collectionDTO2;
                                long j = m8591hexToColorvNxB06k4;
                                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m553backgroundbw27NRU$default);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer m3792constructorimpl = Updater.m3792constructorimpl(composer2);
                                Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer2, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                float f = 8;
                                TextKt.m2803Text4IGK_g(collectionDTO3.getTitulo(), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(j, TextUnitKt.getSp(26), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
                                TextKt.m2803Text4IGK_g(StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(collectionDTO3.getDescripcion(), "<p>", "\n", false, 4, (Object) null), "</p>", "", false, 4, (Object) null)).toString(), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 6);
                        composer.endReplaceGroup();
                        break;
                    case 3:
                        composer.startReplaceGroup(-323938641);
                        final State state3 = state2;
                        final ListProductViewModel listProductViewModel2 = listProductViewModel;
                        final NavigationViewModel navigationViewModel2 = navigationViewModel;
                        final Function3 function34 = function3;
                        final Function3 function35 = function32;
                        final MutableState mutableState2 = mutableState;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(109915575, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                LisProductState HomeScreen$lambda$8;
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(109915575, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:295)");
                                    }
                                    HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(state3);
                                    List<ProductDTO> productsPreferences = HomeScreen$lambda$8.getProductsPreferences();
                                    if (productsPreferences == null) {
                                        composer2.startReplaceGroup(1729950279);
                                    } else {
                                        composer2.startReplaceGroup(1729950280);
                                        final ListProductViewModel listProductViewModel3 = listProductViewModel2;
                                        final NavigationViewModel navigationViewModel3 = navigationViewModel2;
                                        final Function3<Integer, String, String, Unit> function36 = function34;
                                        final Function3<String, String, String, Unit> function37 = function35;
                                        final MutableState<String> mutableState3 = mutableState2;
                                        if (productsPreferences.isEmpty()) {
                                            composer2.startReplaceGroup(-877417476);
                                        } else {
                                            composer2.startReplaceGroup(-862930587);
                                            boolean changedInstance = composer2.changedInstance(listProductViewModel3) | composer2.changedInstance(navigationViewModel3);
                                            Object rememberedValue = composer2.rememberedValue();
                                            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue = (Function1) new Function1<ProductDTO, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$3$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(ProductDTO productDTO) {
                                                        invoke2(productDTO);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(ProductDTO product) {
                                                        String HomeScreen$lambda$10;
                                                        String HomeScreen$lambda$102;
                                                        Intrinsics.checkNotNullParameter(product, "product");
                                                        if (!product.getEsFavorito()) {
                                                            HomeScreen$lambda$10 = HomeScreenKt.HomeScreen$lambda$10(mutableState3);
                                                            ListProductViewModel.this.addFavorite(navigationViewModel3, new FavoriteDTO(HomeScreen$lambda$10, product.getLlave(), product.getCodigo()));
                                                        } else {
                                                            ListProductViewModel listProductViewModel4 = ListProductViewModel.this;
                                                            NavigationViewModel navigationViewModel4 = navigationViewModel3;
                                                            String llave = product.getLlave();
                                                            HomeScreen$lambda$102 = HomeScreenKt.HomeScreen$lambda$10(mutableState3);
                                                            listProductViewModel4.deleteFavorite(navigationViewModel4, llave, HomeScreen$lambda$102);
                                                        }
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue);
                                            }
                                            Function1 function13 = (Function1) rememberedValue;
                                            boolean changed = composer2.changed(function36);
                                            Object rememberedValue2 = composer2.rememberedValue();
                                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue2 = (Function3) new Function3<Integer, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$3$1$2$1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, String str3) {
                                                        invoke(num.intValue(), str2, str3);
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(int i5, String view, String route) {
                                                        Intrinsics.checkNotNullParameter(view, "view");
                                                        Intrinsics.checkNotNullParameter(route, "route");
                                                        function36.invoke(Integer.valueOf(i5), view, route);
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue2);
                                            }
                                            Function3 function38 = (Function3) rememberedValue2;
                                            boolean changed2 = composer2.changed(function37);
                                            Object rememberedValue3 = composer2.rememberedValue();
                                            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue3 = (Function3) new Function3<String, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$3$1$3$1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, String str4) {
                                                        invoke2(str2, str3, str4);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(String shot, String key, String code) {
                                                        Intrinsics.checkNotNullParameter(shot, "shot");
                                                        Intrinsics.checkNotNullParameter(key, "key");
                                                        Intrinsics.checkNotNullParameter(code, "code");
                                                        function37.invoke(shot, key, code);
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue3);
                                            }
                                            CardListKt.CardList(productsPreferences, Strings.titulo_inspirado_ti, Strings.lb_horizontal, 130, false, function13, function38, (Function3) rememberedValue3, composer2, 3504, 16);
                                        }
                                        composer2.endReplaceGroup();
                                    }
                                    composer2.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 4:
                        composer.startReplaceGroup(-321486541);
                        final ListProductViewModel listProductViewModel3 = listProductViewModel;
                        final NavigationViewModel navigationViewModel3 = navigationViewModel;
                        final Function3 function36 = function3;
                        final Function3 function37 = function32;
                        final MutableState mutableState3 = mutableState;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1812954538, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                String HomeScreen$lambda$10;
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1812954538, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:335)");
                                }
                                String titulo = CollectionDTO.this.getTitulo();
                                HomeScreen$lambda$10 = HomeScreenKt.HomeScreen$lambda$10(mutableState3);
                                int idColeccion = CollectionDTO.this.getIdColeccion();
                                ListProductViewModel listProductViewModel4 = listProductViewModel3;
                                NavigationViewModel navigationViewModel4 = navigationViewModel3;
                                boolean changedInstance = composer2.changedInstance(listProductViewModel4) | composer2.changedInstance(navigationViewModel3);
                                final ListProductViewModel listProductViewModel5 = listProductViewModel3;
                                final NavigationViewModel navigationViewModel5 = navigationViewModel3;
                                final MutableState<String> mutableState4 = mutableState3;
                                Object rememberedValue = composer2.rememberedValue();
                                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = (Function1) new Function1<ProductDTO, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$4$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(ProductDTO productDTO) {
                                            invoke2(productDTO);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(ProductDTO product) {
                                            String HomeScreen$lambda$102;
                                            String HomeScreen$lambda$103;
                                            Intrinsics.checkNotNullParameter(product, "product");
                                            if (!product.getEsFavorito()) {
                                                HomeScreen$lambda$102 = HomeScreenKt.HomeScreen$lambda$10(mutableState4);
                                                ListProductViewModel.this.addFavorite(navigationViewModel5, new FavoriteDTO(HomeScreen$lambda$102, product.getLlave(), product.getCodigo()));
                                            } else {
                                                ListProductViewModel listProductViewModel6 = ListProductViewModel.this;
                                                NavigationViewModel navigationViewModel6 = navigationViewModel5;
                                                String llave = product.getLlave();
                                                HomeScreen$lambda$103 = HomeScreenKt.HomeScreen$lambda$10(mutableState4);
                                                listProductViewModel6.deleteFavorite(navigationViewModel6, llave, HomeScreen$lambda$103);
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue);
                                }
                                Function1 function13 = (Function1) rememberedValue;
                                boolean changed = composer2.changed(function36);
                                final Function3<Integer, String, String, Unit> function38 = function36;
                                Object rememberedValue2 = composer2.rememberedValue();
                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = (Function3) new Function3<Integer, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$4$2$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, String str3) {
                                            invoke(num.intValue(), str2, str3);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(int i5, String view, String route) {
                                            Intrinsics.checkNotNullParameter(view, "view");
                                            Intrinsics.checkNotNullParameter(route, "route");
                                            function38.invoke(Integer.valueOf(i5), view, route);
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue2);
                                }
                                Function3 function39 = (Function3) rememberedValue2;
                                boolean changed2 = composer2.changed(function37);
                                final Function3<String, String, String, Unit> function310 = function37;
                                Object rememberedValue3 = composer2.rememberedValue();
                                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = (Function3) new Function3<String, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$4$3$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, String str4) {
                                            invoke2(str2, str3, str4);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(String shot, String key, String code) {
                                            Intrinsics.checkNotNullParameter(shot, "shot");
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            Intrinsics.checkNotNullParameter(code, "code");
                                            function310.invoke(shot, key, code);
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue3);
                                }
                                CardListKt.CardListDestacados(titulo, 130, idColeccion, HomeScreen$lambda$10, listProductViewModel4, navigationViewModel4, true, function13, function39, (Function3) rememberedValue3, composer2, 1572912, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 5:
                        composer.startReplaceGroup(-319619008);
                        Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(LazyItemScope.fillParentMaxWidth$default(lazyItemScope, Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                        final Function3 function38 = function3;
                        ComponentsKt.m8434CardContainercf5BqRc(wrapContentHeight$default, null, 0L, ComposableLambdaKt.rememberComposableLambda(559142645, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$5
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(559142645, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:367)");
                                }
                                if (CollectionDTO.this.getUrl().length() <= 0) {
                                    composer2.startReplaceGroup(1516669069);
                                } else {
                                    composer2.startReplaceGroup(1535465113);
                                    String titulo = CollectionDTO.this.getTitulo();
                                    ContentScale fillWidth = ContentScale.INSTANCE.getFillWidth();
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object consume = composer2.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ImageRequest build = ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(CollectionDTO.this.getUrl()), true).build();
                                    Util util2 = Util.INSTANCE;
                                    Modifier wrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                                    boolean changedInstance = composer2.changedInstance(CollectionDTO.this) | composer2.changed(function38);
                                    final CollectionDTO collectionDTO3 = CollectionDTO.this;
                                    final Function3<Integer, String, String, Unit> function39 = function38;
                                    Object rememberedValue = composer2.rememberedValue();
                                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$5$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                if (CollectionDTO.this.getMetadata().length() <= 0 || !Intrinsics.areEqual(CollectionDTO.this.getMetadata(), "true")) {
                                                    return;
                                                }
                                                function39.invoke(Integer.valueOf(CollectionDTO.this.getIdColeccion()), "FILTROS", CollectionDTO.this.getTitulo());
                                            }
                                        };
                                        composer2.updateRememberedValue(rememberedValue);
                                    }
                                    SingletonAsyncImageKt.m8025AsyncImage10Xjiaw(build, titulo, util2.onClick(wrapContentHeight$default2, null, (Function0) rememberedValue, composer2, 3078, 1), null, null, null, fillWidth, 0.0f, null, 0, false, composer2, 1572864, 0, 1976);
                                }
                                composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3072, 6);
                        composer.endReplaceGroup();
                        break;
                    case 6:
                        composer.startReplaceGroup(-318127846);
                        final State state4 = state2;
                        final ListProductViewModel listProductViewModel4 = listProductViewModel;
                        final NavigationViewModel navigationViewModel4 = navigationViewModel;
                        final Function3 function39 = function3;
                        final Function3 function310 = function32;
                        final MutableState mutableState4 = mutableState;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1363727468, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                LisProductState HomeScreen$lambda$8;
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1363727468, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:391)");
                                    }
                                    HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(state4);
                                    List<ProductDTO> productsTop = HomeScreen$lambda$8.getProductsTop();
                                    if (productsTop == null) {
                                        composer2.startReplaceGroup(-709219347);
                                    } else {
                                        composer2.startReplaceGroup(-709219346);
                                        final ListProductViewModel listProductViewModel5 = listProductViewModel4;
                                        final NavigationViewModel navigationViewModel5 = navigationViewModel4;
                                        final Function3<Integer, String, String, Unit> function311 = function39;
                                        final Function3<String, String, String, Unit> function312 = function310;
                                        final MutableState<String> mutableState5 = mutableState4;
                                        if (productsTop.isEmpty()) {
                                            composer2.startReplaceGroup(972585023);
                                        } else {
                                            composer2.startReplaceGroup(992875019);
                                            boolean changedInstance = composer2.changedInstance(listProductViewModel5) | composer2.changedInstance(navigationViewModel5);
                                            Object rememberedValue = composer2.rememberedValue();
                                            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue = (Function1) new Function1<ProductDTO, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$6$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(ProductDTO productDTO) {
                                                        invoke2(productDTO);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(ProductDTO product) {
                                                        String HomeScreen$lambda$10;
                                                        String HomeScreen$lambda$102;
                                                        Intrinsics.checkNotNullParameter(product, "product");
                                                        if (!product.getEsFavorito()) {
                                                            HomeScreen$lambda$10 = HomeScreenKt.HomeScreen$lambda$10(mutableState5);
                                                            ListProductViewModel.this.addFavorite(navigationViewModel5, new FavoriteDTO(HomeScreen$lambda$10, product.getLlave(), product.getCodigo()));
                                                        } else {
                                                            ListProductViewModel listProductViewModel6 = ListProductViewModel.this;
                                                            NavigationViewModel navigationViewModel6 = navigationViewModel5;
                                                            String llave = product.getLlave();
                                                            HomeScreen$lambda$102 = HomeScreenKt.HomeScreen$lambda$10(mutableState5);
                                                            listProductViewModel6.deleteFavorite(navigationViewModel6, llave, HomeScreen$lambda$102);
                                                        }
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue);
                                            }
                                            Function1 function13 = (Function1) rememberedValue;
                                            boolean changed = composer2.changed(function311);
                                            Object rememberedValue2 = composer2.rememberedValue();
                                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue2 = (Function3) new Function3<Integer, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$6$1$2$1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, String str3) {
                                                        invoke(num.intValue(), str2, str3);
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(int i5, String view, String route) {
                                                        Intrinsics.checkNotNullParameter(view, "view");
                                                        Intrinsics.checkNotNullParameter(route, "route");
                                                        function311.invoke(Integer.valueOf(i5), view, route);
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue2);
                                            }
                                            Function3 function313 = (Function3) rememberedValue2;
                                            boolean changed2 = composer2.changed(function312);
                                            Object rememberedValue3 = composer2.rememberedValue();
                                            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                rememberedValue3 = (Function3) new Function3<String, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$6$1$3$1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, String str4) {
                                                        invoke2(str2, str3, str4);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(String shot, String key, String code) {
                                                        Intrinsics.checkNotNullParameter(shot, "shot");
                                                        Intrinsics.checkNotNullParameter(key, "key");
                                                        Intrinsics.checkNotNullParameter(code, "code");
                                                        function312.invoke(shot, key, code);
                                                    }
                                                };
                                                composer2.updateRememberedValue(rememberedValue3);
                                            }
                                            CardListKt.CardList(productsTop, Strings.titulo_mas_vendido, Strings.lb_vertical, 140, false, function13, function313, (Function3) rememberedValue3, composer2, 3504, 16);
                                        }
                                        composer2.endReplaceGroup();
                                    }
                                    composer2.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 7:
                        composer.startReplaceGroup(-315728012);
                        final NavigationViewModel navigationViewModel5 = navigationViewModel;
                        final ListProductViewModel listProductViewModel5 = listProductViewModel;
                        final Function3 function311 = function3;
                        final Function3 function312 = function32;
                        final MutableState mutableState5 = mutableState;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(1008369715, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$7
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                String HomeScreen$lambda$10;
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1008369715, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:431)");
                                    }
                                    HomeScreen$lambda$10 = HomeScreenKt.HomeScreen$lambda$10(mutableState5);
                                    NavigationViewModel navigationViewModel6 = NavigationViewModel.this;
                                    ListProductViewModel listProductViewModel6 = listProductViewModel5;
                                    CollectionDTO collectionDTO3 = collectionDTO2;
                                    boolean changed = composer2.changed(function311);
                                    final Function3<Integer, String, String, Unit> function313 = function311;
                                    Object rememberedValue = composer2.rememberedValue();
                                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = (Function3) new Function3<Integer, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$7$1$1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, String str3) {
                                                invoke(num.intValue(), str2, str3);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(int i5, String view, String route) {
                                                Intrinsics.checkNotNullParameter(view, "view");
                                                Intrinsics.checkNotNullParameter(route, "route");
                                                function313.invoke(Integer.valueOf(i5), view, route);
                                            }
                                        };
                                        composer2.updateRememberedValue(rememberedValue);
                                    }
                                    Function3 function314 = (Function3) rememberedValue;
                                    boolean changed2 = composer2.changed(function312);
                                    final Function3<String, String, String, Unit> function315 = function312;
                                    Object rememberedValue2 = composer2.rememberedValue();
                                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = (Function3) new Function3<String, String, String, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$7$2$1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, String str4) {
                                                invoke2(str2, str3, str4);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(String shot, String key, String code) {
                                                Intrinsics.checkNotNullParameter(shot, "shot");
                                                Intrinsics.checkNotNullParameter(key, "key");
                                                Intrinsics.checkNotNullParameter(code, "code");
                                                function315.invoke(shot, key, code);
                                            }
                                        };
                                        composer2.updateRememberedValue(rememberedValue2);
                                    }
                                    CollectionImageListKt.CollectionImageList(navigationViewModel6, listProductViewModel6, collectionDTO3, HomeScreen$lambda$10, function314, (Function3) rememberedValue2, composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 8:
                        composer.startReplaceGroup(-314821479);
                        final Function1 function13 = function12;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-914500398, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$8
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-914500398, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:448)");
                                }
                                if (CollectionDTO.this.getUrl().length() <= 0) {
                                    composer2.startReplaceGroup(-927237264);
                                } else {
                                    composer2.startReplaceGroup(-903702312);
                                    String titulo = CollectionDTO.this.getTitulo();
                                    ContentScale fillWidth = ContentScale.INSTANCE.getFillWidth();
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object consume = composer2.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ImageRequest build = ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(CollectionDTO.this.getUrl()), true).build();
                                    Util util2 = Util.INSTANCE;
                                    Modifier wrapContentHeight$default2 = SizeKt.wrapContentHeight$default(LazyItemScope.fillParentMaxWidth$default(lazyItemScope, Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                                    boolean changedInstance = composer2.changedInstance(CollectionDTO.this) | composer2.changed(function13);
                                    final CollectionDTO collectionDTO3 = CollectionDTO.this;
                                    final Function1<String, Unit> function14 = function13;
                                    Object rememberedValue = composer2.rememberedValue();
                                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$8$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                if (CollectionDTO.this.getMetadata().length() > 0) {
                                                    function14.invoke(CollectionDTO.this.getMetadata());
                                                }
                                            }
                                        };
                                        composer2.updateRememberedValue(rememberedValue);
                                    }
                                    SingletonAsyncImageKt.m8025AsyncImage10Xjiaw(build, titulo, util2.onClick(wrapContentHeight$default2, null, (Function0) rememberedValue, composer2, 3072, 1), null, null, null, fillWidth, 0.0f, null, 0, false, composer2, 1572864, 0, 1976);
                                }
                                composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 9:
                        composer.startReplaceGroup(-313647943);
                        final Function1 function14 = function1;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(1457596785, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$9
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1457596785, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:469)");
                                }
                                if (CollectionDTO.this.getUrl().length() <= 0) {
                                    composer2.startReplaceGroup(1121846865);
                                } else {
                                    composer2.startReplaceGroup(1146555353);
                                    String titulo = CollectionDTO.this.getTitulo();
                                    ContentScale fillWidth = ContentScale.INSTANCE.getFillWidth();
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object consume = composer2.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ImageRequest build = ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(CollectionDTO.this.getUrl()), true).build();
                                    Util util2 = Util.INSTANCE;
                                    Modifier wrapContentHeight$default2 = SizeKt.wrapContentHeight$default(LazyItemScope.fillParentMaxWidth$default(lazyItemScope, Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                                    boolean changedInstance = composer2.changedInstance(CollectionDTO.this) | composer2.changed(function14);
                                    final CollectionDTO collectionDTO3 = CollectionDTO.this;
                                    final Function1<String, Unit> function15 = function14;
                                    Object rememberedValue = composer2.rememberedValue();
                                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$9$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                if (CollectionDTO.this.getMetadata().length() > 0) {
                                                    function15.invoke(CollectionDTO.this.getMetadata());
                                                }
                                            }
                                        };
                                        composer2.updateRememberedValue(rememberedValue);
                                    }
                                    SingletonAsyncImageKt.m8025AsyncImage10Xjiaw(build, titulo, util2.onClick(wrapContentHeight$default2, null, (Function0) rememberedValue, composer2, 3072, 1), null, null, null, fillWidth, 0.0f, null, 0, false, composer2, 1572864, 0, 1976);
                                }
                                composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 10:
                        composer.startReplaceGroup(-312414050);
                        final State state5 = state;
                        final Function3 function313 = function33;
                        ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-465273328, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                                invoke(boxScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxScope CardContainer, Composer composer2, int i4) {
                                Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
                                if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-465273328, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:490)");
                                }
                                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                float f = 8;
                                Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f));
                                PaddingValues m1039PaddingValuesYgX7TsA$default = PaddingKt.m1039PaddingValuesYgX7TsA$default(Dp.m7297constructorimpl(f), 0.0f, 2, null);
                                Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
                                boolean changed = composer2.changed(state5) | composer2.changed(function313);
                                final State<CollectionState> state6 = state5;
                                final Function3<Integer, String, String, Unit> function314 = function313;
                                Object rememberedValue = composer2.rememberedValue();
                                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                                            invoke2(lazyListScope);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(LazyListScope LazyRow) {
                                            CollectionState HomeScreen$lambda$7;
                                            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
                                            HomeScreen$lambda$7 = HomeScreenKt.HomeScreen$lambda$7(state6);
                                            final List<BrandsDTO> rowMarcas = HomeScreen$lambda$7.getRowMarcas();
                                            final Function3<Integer, String, String, Unit> function315 = function314;
                                            final HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$invoke$$inlined$items$default$1 homeScreenKt$HomeScreen$11$3$1$2$10$1$1$invoke$$inlined$items$default$1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$invoke$$inlined$items$default$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Void invoke(BrandsDTO brandsDTO) {
                                                    return null;
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                                    return invoke((BrandsDTO) obj3);
                                                }
                                            };
                                            LazyRow.items(rowMarcas.size(), null, new Function1<Integer, Object>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$invoke$$inlined$items$default$3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                    return invoke(num.intValue());
                                                }

                                                public final Object invoke(int i5) {
                                                    return Function1.this.invoke(rowMarcas.get(i5));
                                                }
                                            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$invoke$$inlined$items$default$4
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(4);
                                                }

                                                @Override // kotlin.jvm.functions.Function4
                                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope2, Integer num, Composer composer3, Integer num2) {
                                                    invoke(lazyItemScope2, num.intValue(), composer3, num2.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(LazyItemScope lazyItemScope2, int i5, Composer composer3, int i6) {
                                                    int i7;
                                                    ComposerKt.sourceInformation(composer3, "C178@8826L22:LazyDsl.kt#428nma");
                                                    if ((i6 & 6) == 0) {
                                                        i7 = i6 | (composer3.changed(lazyItemScope2) ? 4 : 2);
                                                    } else {
                                                        i7 = i6;
                                                    }
                                                    if ((i6 & 48) == 0) {
                                                        i7 |= composer3.changed(i5) ? 32 : 16;
                                                    }
                                                    if (!composer3.shouldExecute((i7 & 147) != 146, i7 & 1)) {
                                                        composer3.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-632812321, i7, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                                                    }
                                                    final BrandsDTO brandsDTO = (BrandsDTO) rowMarcas.get(i5);
                                                    composer3.startReplaceGroup(-384303507);
                                                    if (brandsDTO.getUrl().length() > 0) {
                                                        composer3.startReplaceGroup(-384305864);
                                                        AsyncImagePainter m8027rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m8027rememberAsyncImagePainter19ie5dc(brandsDTO.getUrl(), null, null, null, 0, composer3, 0, 30);
                                                        ContentScale fit = ContentScale.INSTANCE.getFit();
                                                        Util util2 = Util.INSTANCE;
                                                        Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(45)), null, false, 3, null), Dp.m7297constructorimpl(4)), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(8))), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
                                                        boolean changed2 = composer3.changed(function315) | composer3.changed(brandsDTO);
                                                        Object rememberedValue2 = composer3.rememberedValue();
                                                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                            final Function3 function316 = function315;
                                                            rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$1$1$1
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                                    invoke2();
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2() {
                                                                    function316.invoke(brandsDTO.getIdColeccion(), "FILTROS", brandsDTO.getTitulo());
                                                                }
                                                            };
                                                            composer3.updateRememberedValue(rememberedValue2);
                                                        }
                                                        ImageKt.Image(m8027rememberAsyncImagePainter19ie5dc, (String) null, util2.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue2, composer3, 3072, 1), (Alignment) null, fit, 0.0f, (ColorFilter) null, composer3, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
                                                        composer3.endReplaceGroup();
                                                    } else {
                                                        composer3.startReplaceGroup(-383154152);
                                                        Util util3 = Util.INSTANCE;
                                                        float f2 = 4;
                                                        Modifier m553backgroundbw27NRU$default2 = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(45)), null, false, 3, null), Dp.m7297constructorimpl(f2)), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(8))), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), null, 2, null);
                                                        boolean changed3 = composer3.changed(function315) | composer3.changed(brandsDTO);
                                                        Object rememberedValue3 = composer3.rememberedValue();
                                                        if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                            final Function3 function317 = function315;
                                                            rememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$11$3$1$2$10$1$1$1$2$1
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                                    invoke2();
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2() {
                                                                    function317.invoke(brandsDTO.getIdColeccion(), "FILTROS", brandsDTO.getTitulo());
                                                                }
                                                            };
                                                            composer3.updateRememberedValue(rememberedValue3);
                                                        }
                                                        TextKt.m2803Text4IGK_g(Strings.lb_sin_imagen, PaddingKt.m1044padding3ABfNKs(util3.onClick(m553backgroundbw27NRU$default2, null, (Function0) rememberedValue3, composer3, 3072, 1), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 6, 0, 131068);
                                                        composer3.endReplaceGroup();
                                                    }
                                                    composer3.endReplaceGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }));
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue);
                                }
                                LazyDslKt.LazyRow(fillMaxWidth$default, null, m1039PaddingValuesYgX7TsA$default, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, composer2, 24966, 490);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3072, 7);
                        composer.endReplaceGroup();
                        break;
                    case 11:
                        composer.startReplaceGroup(-309675851);
                        composer.endReplaceGroup();
                        break;
                    default:
                        composer.startReplaceGroup(682216481);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33(final List list, final Function3 function3, final Function1 function1, final Function1 function12, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-79983477, i, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:233)");
            }
            ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1380172777, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32;
                    HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32 = HomeScreenKt.HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32(list, function3, function1, function12, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32;
                }
            }, composer, 54), composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32(List list, final Function3 function3, final Function1 function1, final Function1 function12, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1380172777, i, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:234)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean changed = composer.changed(function3);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$27$lambda$26;
                        HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$27$lambda$26 = HomeScreenKt.HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$27$lambda$26(Function3.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                        return HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function3 function32 = (Function3) rememberedValue;
            boolean changed2 = composer.changed(function1);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$29$lambda$28;
                        HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$29$lambda$28 = HomeScreenKt.HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$29$lambda$28(Function1.this, (String) obj);
                        return HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$29$lambda$28;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function13 = (Function1) rememberedValue2;
            boolean changed3 = composer.changed(function12);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31$lambda$30;
                        HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31$lambda$30 = HomeScreenKt.HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31$lambda$30(Function1.this, (String) obj);
                        return HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            CollectionCarouselKt.CollectionCarousel(list, companion, function32, function13, (Function1) rememberedValue3, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$27$lambda$26(Function3 function3, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        function3.invoke(Integer.valueOf(i), view, route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$29$lambda$28(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31$lambda$30(Function1 function1, String pantalla) {
        Intrinsics.checkNotNullParameter(pantalla, "pantalla");
        function1.invoke(pantalla);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState HomeScreen$lambda$6(State<BagState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectionState HomeScreen$lambda$7(State<CollectionState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState HomeScreen$lambda$8(State<LisProductState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HomeScreen$lambda$12(State<Integer> state) {
        return state.getValue().intValue();
    }
}
