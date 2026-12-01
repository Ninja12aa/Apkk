package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.EditKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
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
import androidx.navigation.NavHostController;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.dto.SaleDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.enums.TypeMethodPayment;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PaymentMethodScreen.kt */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aú\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112K\u0010\u0014\u001aG\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u00152!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\u001b2#\u0010\u001c\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u001bH\u0007¢\u0006\u0002\u0010\u001f\u001a6\u0010 \u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000b¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u0084\u0002"}, d2 = {"PaymentMethodScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "idStore", "", "idOrder", "typeSend", "navigateWebView", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "cleanStack", "navigatePurchaseDetail", "Lkotlin/Function1;", "navigateAddressAdd", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "address", "(Landroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/navigation/NavHostController;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "getLinkWhithInvoincing", "idAddressInvoicing", "", "typeMethodPayment", "Lcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;", "newLink", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "linkValido", "hasVisited", "totalAbierto", "", "showDialogSelectAddress", "idAddressSelected", "stateUser", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodScreenKt {

    /* compiled from: PaymentMethodScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypeMethodPayment.values().length];
            try {
                iArr[TypeMethodPayment.MERCADO_PAGO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeMethodPayment.KUESKI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeMethodPayment.PAYPAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TypeMethodPayment.APLAZO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TypeMethodPayment.SANTANDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TypeMethodPayment.CONTRA_ENTREGA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$61(Modifier modifier, NavigationViewModel navigationViewModel, BagViewModel bagViewModel, UserViewModel userViewModel, boolean z, NavHostController navHostController, DataStoreManager dataStoreManager, String str, String str2, String str3, Function3 function3, Function1 function1, Function1 function12, int i, int i2, int i3, Composer composer, int i4) {
        PaymentMethodScreen(modifier, navigationViewModel, bagViewModel, userViewModel, z, navHostController, dataStoreManager, str, str2, str3, function3, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel PaymentMethodScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel PaymentMethodScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0183  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PaymentMethodScreen(final Modifier modifier, final NavigationViewModel navigationViewModel, BagViewModel bagViewModel, UserViewModel userViewModel, boolean z, final NavHostController navController, final DataStoreManager dataStoreManager, String str, final String idOrder, final String typeSend, final Function3<? super String, ? super String, ? super Boolean, Unit> navigateWebView, final Function1<? super String, Unit> navigatePurchaseDetail, final Function1<? super UserAddressDTO, Unit> navigateAddressAdd, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Composer composer2;
        final BagViewModel bagViewModel2;
        final UserViewModel userViewModel2;
        final boolean z2;
        String str2;
        ScopeUpdateScope endRestartGroup;
        BagViewModel bagViewModel3;
        BagViewModel bagViewModel4;
        UserViewModel userViewModel3;
        final BagViewModel bagViewModel5;
        UserViewModel userViewModel4;
        boolean z3;
        String str3;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        int i8;
        UserViewModel userViewModel5;
        State collectAsState;
        Object rememberedValue;
        Object rememberedValue2;
        MutableState mutableState;
        Object rememberedValue3;
        Object rememberedValue4;
        final MutableState mutableState2;
        Object rememberedValue5;
        MutableState mutableState3;
        Screen rememberCurrentScreen;
        List<PaymentMethodDTO> paymentMethod;
        String idStore;
        int i9;
        int i10;
        boolean z4;
        PaymentMethodScreenKt$PaymentMethodScreen$3$1 rememberedValue6;
        State state;
        List<PaymentMethodDTO> list;
        int i11;
        Screen screen;
        int i12;
        final String str4;
        UserViewModel userViewModel6;
        MutableState mutableState4;
        int i13;
        MutableState mutableState5;
        String str5;
        int i14;
        boolean z5;
        Composer composer3;
        boolean changedInstance;
        Object rememberedValue7;
        BagViewModel bagViewModel6;
        Composer composer4;
        int i15;
        boolean changedInstance2;
        PaymentMethodScreenKt$PaymentMethodScreen$6$1 rememberedValue8;
        boolean changed;
        PaymentMethodScreenKt$PaymentMethodScreen$7$1 rememberedValue9;
        SnapshotMutationPolicy snapshotMutationPolicy;
        String validateStatusOrder;
        State state2;
        boolean changed2;
        PaymentMethodScreenKt$PaymentMethodScreen$8$1 rememberedValue10;
        State state3;
        String str6;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        int i16;
        ?? r11;
        Object rememberedValue11;
        final MutableState mutableState6;
        int i17;
        NavigationViewModel navigationViewModel2;
        boolean z6;
        BagViewModel bagViewModel7;
        final UserViewModel userViewModel7;
        boolean z7;
        boolean changed3;
        PaymentMethodScreenKt$PaymentMethodScreen$12$1 rememberedValue12;
        BagViewModel bagViewModel8;
        final MutableState mutableState7;
        int i18;
        int i19;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(typeSend, "typeSend");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateAddressAdd, "navigateAddressAdd");
        Composer startRestartGroup = composer.startRestartGroup(295722801);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(navigationViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i19 = 256;
                i4 |= i19;
            }
            i19 = 128;
            i4 |= i19;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changedInstance(userViewModel)) {
                i18 = 2048;
                i4 |= i18;
            }
            i18 = 1024;
            i4 |= i18;
        }
        int i20 = i3 & 16;
        if (i20 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changed(z) ? 16384 : 8192;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i4 |= startRestartGroup.changedInstance(navController) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i4 |= startRestartGroup.changedInstance(dataStoreManager) ? 1048576 : 524288;
            }
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i4 |= startRestartGroup.changed(str) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i4 |= startRestartGroup.changed(idOrder) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i & 805306368) == 0) {
                i4 |= startRestartGroup.changed(typeSend) ? 536870912 : 268435456;
            }
            if ((i2 & 6) != 0) {
                i6 = i2 | (startRestartGroup.changedInstance(navigateWebView) ? 4 : 2);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                i6 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i6 |= startRestartGroup.changedInstance(navigateAddressAdd) ? 256 : 128;
            }
            i7 = i6;
            if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 147) != 146, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i3 & 4) != 0) {
                        Object rememberedValue13 = startRestartGroup.rememberedValue();
                        if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue13 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    BagViewModel PaymentMethodScreen$lambda$1$lambda$0;
                                    PaymentMethodScreen$lambda$1$lambda$0 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$1$lambda$0((CreationExtras) obj);
                                    return PaymentMethodScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue13);
                        }
                        Function1 function1 = (Function1) rememberedValue13;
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
                            empty2 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                        } else {
                            empty2 = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty2, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        bagViewModel3 = (BagViewModel) viewModel;
                        i4 &= -897;
                    } else {
                        bagViewModel3 = bagViewModel;
                    }
                    if ((i3 & 8) != 0) {
                        Object rememberedValue14 = startRestartGroup.rememberedValue();
                        if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue14 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    UserViewModel PaymentMethodScreen$lambda$3$lambda$2;
                                    PaymentMethodScreen$lambda$3$lambda$2 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$3$lambda$2((CreationExtras) obj);
                                    return PaymentMethodScreen$lambda$3$lambda$2;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue14);
                        }
                        Function1 function12 = (Function1) rememberedValue14;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                        ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                        if (current2 == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                        bagViewModel4 = bagViewModel3;
                        initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function12);
                        ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                        if (current2 instanceof HasDefaultViewModelProviderFactory) {
                            empty = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                        } else {
                            empty = CreationExtras.Empty.INSTANCE;
                        }
                        ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty, startRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        userViewModel3 = (UserViewModel) viewModel2;
                        i4 &= -7169;
                    } else {
                        bagViewModel4 = bagViewModel3;
                        userViewModel3 = userViewModel;
                    }
                    boolean z8 = i20 != 0 ? true : z;
                    if (i5 != 0) {
                        bagViewModel5 = bagViewModel4;
                        userViewModel4 = userViewModel3;
                        z3 = z8;
                        str3 = "";
                        i8 = i4;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(295722801, i8, i7, "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreen (PaymentMethodScreen.kt:77)");
                        }
                        userViewModel5 = userViewModel4;
                        collectAsState = SnapshotStateKt.collectAsState(bagViewModel5.getState(), null, startRestartGroup, 0, 1);
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            MutableState mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                            startRestartGroup.updateRememberedValue(mutableStateOf$default);
                            rememberedValue = mutableStateOf$default;
                        }
                        final MutableState mutableState8 = (MutableState) rememberedValue;
                        Object[] objArr = new Object[0];
                        rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    MutableState PaymentMethodScreen$lambda$9$lambda$8;
                                    PaymentMethodScreen$lambda$9$lambda$8 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$9$lambda$8();
                                    return PaymentMethodScreen$lambda$9$lambda$8;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        mutableState = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr, (Saver) null, (String) null, (Function0) rememberedValue2, startRestartGroup, 0, 6);
                        Object[] objArr2 = new Object[0];
                        rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    MutableState PaymentMethodScreen$lambda$13$lambda$12;
                                    PaymentMethodScreen$lambda$13$lambda$12 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$13$lambda$12();
                                    return PaymentMethodScreen$lambda$13$lambda$12;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        final MutableState mutableState9 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) rememberedValue3, startRestartGroup, 0, 6);
                        rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 != Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        mutableState2 = (MutableState) rememberedValue4;
                        Object[] objArr3 = new Object[0];
                        rememberedValue5 = startRestartGroup.rememberedValue();
                        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    MutableState PaymentMethodScreen$lambda$20$lambda$19;
                                    PaymentMethodScreen$lambda$20$lambda$19 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$20$lambda$19();
                                    return PaymentMethodScreen$lambda$20$lambda$19;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                        }
                        mutableState3 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) rememberedValue5, startRestartGroup, 0, 6);
                        rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i8 >> 15) & 14) | 48);
                        paymentMethod = PaymentMethodScreen$lambda$4(collectAsState).getPaymentMethod();
                        idStore = PurchaseModel.INSTANCE.getIdStore();
                        i9 = i8 & 1879048192;
                        boolean changed4 = startRestartGroup.changed(collectAsState) | (i9 != 536870912) | startRestartGroup.changedInstance(bagViewModel5) | startRestartGroup.changedInstance(navigationViewModel);
                        i10 = i8 & 29360128;
                        z4 = changed4 | (i10 != 8388608);
                        rememberedValue6 = startRestartGroup.rememberedValue();
                        if (!z4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            state = collectAsState;
                            list = paymentMethod;
                            i11 = i8;
                            screen = rememberCurrentScreen;
                            i12 = i7;
                            str4 = str3;
                            userViewModel6 = userViewModel5;
                            mutableState4 = mutableState;
                            i13 = i10;
                            mutableState5 = mutableState3;
                            str5 = idStore;
                            i14 = i9;
                            z5 = true;
                            rememberedValue6 = new PaymentMethodScreenKt$PaymentMethodScreen$3$1(typeSend, bagViewModel5, navigationViewModel, str3, state, null);
                            composer3 = startRestartGroup;
                            composer3.updateRememberedValue(rememberedValue6);
                        } else {
                            userViewModel6 = userViewModel5;
                            mutableState4 = mutableState;
                            i11 = i8;
                            screen = rememberCurrentScreen;
                            i13 = i10;
                            i12 = i7;
                            list = paymentMethod;
                            mutableState5 = mutableState3;
                            state = collectAsState;
                            str5 = idStore;
                            i14 = i9;
                            z5 = true;
                            composer3 = startRestartGroup;
                            str4 = str3;
                        }
                        EffectsKt.LaunchedEffect(list, str5, (Function2) rememberedValue6, composer3, 0);
                        changedInstance = (i14 != 536870912 ? z5 : false) | composer3.changedInstance(bagViewModel5) | composer3.changedInstance(navigationViewModel) | (i13 != 8388608 ? z5 : false);
                        rememberedValue7 = composer3.rememberedValue();
                        if (!changedInstance || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PaymentMethodScreen$lambda$25$lambda$24;
                                    PaymentMethodScreen$lambda$25$lambda$24 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$25$lambda$24(typeSend, bagViewModel5, navigationViewModel, str4);
                                    return PaymentMethodScreen$lambda$25$lambda$24;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue7);
                        }
                        final State state4 = state;
                        final BagViewModel bagViewModel9 = bagViewModel5;
                        bagViewModel6 = bagViewModel5;
                        boolean z9 = z5;
                        final MutableState mutableState10 = mutableState5;
                        composer4 = composer3;
                        ScreenContainerKt.ScreenContainer(modifier, z3, false, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(952784827, z9, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit PaymentMethodScreen$lambda$38;
                                PaymentMethodScreen$lambda$38 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38(NavHostController.this, state4, idOrder, bagViewModel9, navigationViewModel, typeSend, mutableState10, mutableState9, dataStoreManager, navigateWebView, navigatePurchaseDetail, mutableState8, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return PaymentMethodScreen$lambda$38;
                            }
                        }, composer3, 54), composer3, ((i11 >> 9) & 112) | (i11 & 14) | 24576, 4);
                        String PaymentMethodScreen$lambda$6 = PaymentMethodScreen$lambda$6(mutableState8);
                        i15 = i11 & 234881024;
                        changedInstance2 = composer4.changedInstance(bagViewModel6) | ((i12 & 14) != 4 ? z9 : false) | (i15 != 67108864 ? z9 : false);
                        rememberedValue8 = composer4.rememberedValue();
                        if (!changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = new PaymentMethodScreenKt$PaymentMethodScreen$6$1(bagViewModel6, navigateWebView, idOrder, mutableState8, null);
                            composer4.updateRememberedValue(rememberedValue8);
                        }
                        EffectsKt.LaunchedEffect(PaymentMethodScreen$lambda$6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer4, 0);
                        Screen screen2 = screen;
                        MutableState mutableState11 = mutableState4;
                        changed = composer4.changed(screen2 != null ? -1 : screen2.ordinal()) | composer4.changed(mutableState11) | composer4.changedInstance(bagViewModel6);
                        rememberedValue9 = composer4.rememberedValue();
                        if (!changed || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            snapshotMutationPolicy = null;
                            rememberedValue9 = new PaymentMethodScreenKt$PaymentMethodScreen$7$1(screen2, bagViewModel6, mutableState11, null);
                            composer4.updateRememberedValue(rememberedValue9);
                        } else {
                            snapshotMutationPolicy = null;
                        }
                        EffectsKt.LaunchedEffect(screen2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue9, composer4, 0);
                        validateStatusOrder = PaymentMethodScreen$lambda$4(state).getValidateStatusOrder();
                        state2 = state;
                        changed2 = composer4.changed(state2) | composer4.changedInstance(dataStoreManager) | composer4.changedInstance(navController) | ((i12 & 112) != 32 ? z9 : false) | (i15 != 67108864 ? z9 : false) | composer4.changedInstance(bagViewModel6);
                        rememberedValue10 = composer4.rememberedValue();
                        if (!changed2 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            state3 = state2;
                            str6 = validateStatusOrder;
                            str2 = str4;
                            snapshotMutationPolicy2 = snapshotMutationPolicy;
                            i16 = i15;
                            r11 = 0;
                            rememberedValue10 = new PaymentMethodScreenKt$PaymentMethodScreen$8$1(dataStoreManager, navController, navigatePurchaseDetail, idOrder, bagViewModel6, state3, null);
                            composer4.updateRememberedValue(rememberedValue10);
                        } else {
                            state3 = state2;
                            str6 = validateStatusOrder;
                            str2 = str4;
                            i16 = i15;
                            snapshotMutationPolicy2 = snapshotMutationPolicy;
                            r11 = 0;
                        }
                        EffectsKt.LaunchedEffect(str6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue10, composer4, (int) r11);
                        rememberedValue11 = composer4.rememberedValue();
                        if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy2, snapshotMutationPolicy2, 2, snapshotMutationPolicy2);
                            composer4.updateRememberedValue(rememberedValue11);
                        }
                        final MutableState mutableState12 = (MutableState) rememberedValue11;
                        if (PaymentMethodScreen$lambda$17(mutableState2)) {
                            mutableState6 = mutableState5;
                            i17 = i16;
                            composer2 = composer4;
                            navigationViewModel2 = navigationViewModel;
                            z6 = r11;
                            bagViewModel7 = bagViewModel6;
                            userViewModel7 = userViewModel6;
                            z7 = true;
                            composer2.startReplaceGroup(896672657);
                        } else {
                            composer4.startReplaceGroup(917620380);
                            mutableState6 = mutableState5;
                            boolean changedInstance3 = composer4.changedInstance(navigationViewModel) | composer4.changed(mutableState6);
                            Object rememberedValue15 = composer4.rememberedValue();
                            if (changedInstance3 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                mutableState7 = mutableState2;
                                rememberedValue15 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit PaymentMethodScreen$lambda$46$lambda$45;
                                        PaymentMethodScreen$lambda$46$lambda$45 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$46$lambda$45(NavigationViewModel.this, mutableState12, mutableState6, mutableState7);
                                        return PaymentMethodScreen$lambda$46$lambda$45;
                                    }
                                };
                                composer4.updateRememberedValue(rememberedValue15);
                            } else {
                                mutableState7 = mutableState2;
                            }
                            Function0 function0 = (Function0) rememberedValue15;
                            boolean changedInstance4 = composer4.changedInstance(navigationViewModel);
                            Object rememberedValue16 = composer4.rememberedValue();
                            if (changedInstance4 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue16 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit PaymentMethodScreen$lambda$48$lambda$47;
                                        PaymentMethodScreen$lambda$48$lambda$47 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$48$lambda$47(NavigationViewModel.this, mutableState7);
                                        return PaymentMethodScreen$lambda$48$lambda$47;
                                    }
                                };
                                composer4.updateRememberedValue(rememberedValue16);
                            }
                            Function0 function02 = (Function0) rememberedValue16;
                            userViewModel7 = userViewModel6;
                            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2088138658, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit PaymentMethodScreen$lambda$59;
                                    PaymentMethodScreen$lambda$59 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$59(UserViewModel.this, navigationViewModel, navigateAddressAdd, mutableState12, (Composer) obj, ((Integer) obj2).intValue());
                                    return PaymentMethodScreen$lambda$59;
                                }
                            }, composer4, 54);
                            composer2 = composer4;
                            navigationViewModel2 = navigationViewModel;
                            i17 = i16;
                            z6 = r11;
                            z7 = true;
                            bagViewModel7 = bagViewModel6;
                            NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_selecciona_direccion_facturacion, false, false, false, function0, function02, rememberComposableLambda, 14, null);
                        }
                        composer2.endReplaceGroup();
                        Integer valueOf = Integer.valueOf(PaymentMethodScreen$lambda$21(mutableState6));
                        TypeMethodPayment selectMPayInvoicing = PaymentMethodScreen$lambda$4(state3).getSelectMPayInvoicing();
                        Boolean valueOf2 = Boolean.valueOf(PaymentMethodScreen$lambda$4(state3).isNewLink());
                        State state5 = state3;
                        changed3 = composer2.changed(mutableState6) | composer2.changed(state5) | composer2.changedInstance(navigationViewModel2) | composer2.changedInstance(bagViewModel7) | (i17 != 67108864 ? z7 : z6);
                        rememberedValue12 = composer2.rememberedValue();
                        if (!changed3 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            bagViewModel8 = bagViewModel7;
                            rememberedValue12 = new PaymentMethodScreenKt$PaymentMethodScreen$12$1(navigationViewModel, bagViewModel7, idOrder, mutableState6, state5, null);
                            composer2.updateRememberedValue(rememberedValue12);
                        } else {
                            bagViewModel8 = bagViewModel7;
                        }
                        EffectsKt.LaunchedEffect(valueOf, selectMPayInvoicing, valueOf2, (Function2) rememberedValue12, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        userViewModel2 = userViewModel7;
                        bagViewModel2 = bagViewModel8;
                        z2 = z3;
                    } else {
                        bagViewModel5 = bagViewModel4;
                        userViewModel4 = userViewModel3;
                        z3 = z8;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    bagViewModel5 = bagViewModel;
                    userViewModel4 = userViewModel;
                    z3 = z;
                }
                str3 = str;
                i8 = i4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                userViewModel5 = userViewModel4;
                collectAsState = SnapshotStateKt.collectAsState(bagViewModel5.getState(), null, startRestartGroup, 0, 1);
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState82 = (MutableState) rememberedValue;
                Object[] objArr4 = new Object[0];
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                }
                mutableState = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) rememberedValue2, startRestartGroup, 0, 6);
                Object[] objArr22 = new Object[0];
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState92 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr22, (Saver) null, (String) null, (Function0) rememberedValue3, startRestartGroup, 0, 6);
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 != Composer.INSTANCE.getEmpty()) {
                }
                mutableState2 = (MutableState) rememberedValue4;
                Object[] objArr32 = new Object[0];
                rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                }
                mutableState3 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr32, (Saver) null, (String) null, (Function0) rememberedValue5, startRestartGroup, 0, 6);
                rememberCurrentScreen = Util.INSTANCE.rememberCurrentScreen(navController, startRestartGroup, ((i8 >> 15) & 14) | 48);
                paymentMethod = PaymentMethodScreen$lambda$4(collectAsState).getPaymentMethod();
                idStore = PurchaseModel.INSTANCE.getIdStore();
                i9 = i8 & 1879048192;
                boolean changed42 = startRestartGroup.changed(collectAsState) | (i9 != 536870912) | startRestartGroup.changedInstance(bagViewModel5) | startRestartGroup.changedInstance(navigationViewModel);
                i10 = i8 & 29360128;
                z4 = changed42 | (i10 != 8388608);
                rememberedValue6 = startRestartGroup.rememberedValue();
                if (z4) {
                }
                state = collectAsState;
                list = paymentMethod;
                i11 = i8;
                screen = rememberCurrentScreen;
                i12 = i7;
                str4 = str3;
                userViewModel6 = userViewModel5;
                mutableState4 = mutableState;
                i13 = i10;
                mutableState5 = mutableState3;
                str5 = idStore;
                i14 = i9;
                z5 = true;
                rememberedValue6 = new PaymentMethodScreenKt$PaymentMethodScreen$3$1(typeSend, bagViewModel5, navigationViewModel, str3, state, null);
                composer3 = startRestartGroup;
                composer3.updateRememberedValue(rememberedValue6);
                EffectsKt.LaunchedEffect(list, str5, (Function2) rememberedValue6, composer3, 0);
                changedInstance = (i14 != 536870912 ? z5 : false) | composer3.changedInstance(bagViewModel5) | composer3.changedInstance(navigationViewModel) | (i13 != 8388608 ? z5 : false);
                rememberedValue7 = composer3.rememberedValue();
                if (!changedInstance) {
                }
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PaymentMethodScreen$lambda$25$lambda$24;
                        PaymentMethodScreen$lambda$25$lambda$24 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$25$lambda$24(typeSend, bagViewModel5, navigationViewModel, str4);
                        return PaymentMethodScreen$lambda$25$lambda$24;
                    }
                };
                composer3.updateRememberedValue(rememberedValue7);
                final State state42 = state;
                final BagViewModel bagViewModel92 = bagViewModel5;
                bagViewModel6 = bagViewModel5;
                boolean z92 = z5;
                final MutableState mutableState102 = mutableState5;
                composer4 = composer3;
                ScreenContainerKt.ScreenContainer(modifier, z3, false, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(952784827, z92, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PaymentMethodScreen$lambda$38;
                        PaymentMethodScreen$lambda$38 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38(NavHostController.this, state42, idOrder, bagViewModel92, navigationViewModel, typeSend, mutableState102, mutableState92, dataStoreManager, navigateWebView, navigatePurchaseDetail, mutableState82, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PaymentMethodScreen$lambda$38;
                    }
                }, composer3, 54), composer3, ((i11 >> 9) & 112) | (i11 & 14) | 24576, 4);
                String PaymentMethodScreen$lambda$62 = PaymentMethodScreen$lambda$6(mutableState82);
                i15 = i11 & 234881024;
                changedInstance2 = composer4.changedInstance(bagViewModel6) | ((i12 & 14) != 4 ? z92 : false) | (i15 != 67108864 ? z92 : false);
                rememberedValue8 = composer4.rememberedValue();
                if (!changedInstance2) {
                }
                rememberedValue8 = new PaymentMethodScreenKt$PaymentMethodScreen$6$1(bagViewModel6, navigateWebView, idOrder, mutableState82, null);
                composer4.updateRememberedValue(rememberedValue8);
                EffectsKt.LaunchedEffect(PaymentMethodScreen$lambda$62, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer4, 0);
                Screen screen22 = screen;
                MutableState mutableState112 = mutableState4;
                changed = composer4.changed(screen22 != null ? -1 : screen22.ordinal()) | composer4.changed(mutableState112) | composer4.changedInstance(bagViewModel6);
                rememberedValue9 = composer4.rememberedValue();
                if (changed) {
                }
                snapshotMutationPolicy = null;
                rememberedValue9 = new PaymentMethodScreenKt$PaymentMethodScreen$7$1(screen22, bagViewModel6, mutableState112, null);
                composer4.updateRememberedValue(rememberedValue9);
                EffectsKt.LaunchedEffect(screen22, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue9, composer4, 0);
                validateStatusOrder = PaymentMethodScreen$lambda$4(state).getValidateStatusOrder();
                state2 = state;
                changed2 = composer4.changed(state2) | composer4.changedInstance(dataStoreManager) | composer4.changedInstance(navController) | ((i12 & 112) != 32 ? z92 : false) | (i15 != 67108864 ? z92 : false) | composer4.changedInstance(bagViewModel6);
                rememberedValue10 = composer4.rememberedValue();
                if (changed2) {
                }
                state3 = state2;
                str6 = validateStatusOrder;
                str2 = str4;
                snapshotMutationPolicy2 = snapshotMutationPolicy;
                i16 = i15;
                r11 = 0;
                rememberedValue10 = new PaymentMethodScreenKt$PaymentMethodScreen$8$1(dataStoreManager, navController, navigatePurchaseDetail, idOrder, bagViewModel6, state3, null);
                composer4.updateRememberedValue(rememberedValue10);
                EffectsKt.LaunchedEffect(str6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue10, composer4, (int) r11);
                rememberedValue11 = composer4.rememberedValue();
                if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                }
                final MutableState mutableState122 = (MutableState) rememberedValue11;
                if (PaymentMethodScreen$lambda$17(mutableState2)) {
                }
                composer2.endReplaceGroup();
                Integer valueOf3 = Integer.valueOf(PaymentMethodScreen$lambda$21(mutableState6));
                TypeMethodPayment selectMPayInvoicing2 = PaymentMethodScreen$lambda$4(state3).getSelectMPayInvoicing();
                Boolean valueOf22 = Boolean.valueOf(PaymentMethodScreen$lambda$4(state3).isNewLink());
                State state52 = state3;
                changed3 = composer2.changed(mutableState6) | composer2.changed(state52) | composer2.changedInstance(navigationViewModel2) | composer2.changedInstance(bagViewModel7) | (i17 != 67108864 ? z7 : z6);
                rememberedValue12 = composer2.rememberedValue();
                if (changed3) {
                }
                bagViewModel8 = bagViewModel7;
                rememberedValue12 = new PaymentMethodScreenKt$PaymentMethodScreen$12$1(navigationViewModel, bagViewModel7, idOrder, mutableState6, state52, null);
                composer2.updateRememberedValue(rememberedValue12);
                EffectsKt.LaunchedEffect(valueOf3, selectMPayInvoicing2, valueOf22, (Function2) rememberedValue12, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                userViewModel2 = userViewModel7;
                bagViewModel2 = bagViewModel8;
                z2 = z3;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                bagViewModel2 = bagViewModel;
                userViewModel2 = userViewModel;
                z2 = z;
                str2 = str;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final String str7 = str2;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PaymentMethodScreen$lambda$61;
                        PaymentMethodScreen$lambda$61 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$61(Modifier.this, navigationViewModel, bagViewModel2, userViewModel2, z2, navController, dataStoreManager, str7, idOrder, typeSend, navigateWebView, navigatePurchaseDetail, navigateAddressAdd, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return PaymentMethodScreen$lambda$61;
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
        i5 = i3 & 128;
        if (i5 == 0) {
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
        i7 = i6;
        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 147) != 146, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PaymentMethodScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PaymentMethodScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PaymentMethodScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PaymentMethodScreen$lambda$9$lambda$8() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PaymentMethodScreen$lambda$13$lambda$12() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, 2, null);
    }

    private static final double PaymentMethodScreen$lambda$14(MutableState<Double> mutableState) {
        return mutableState.getValue().doubleValue();
    }

    private static final void PaymentMethodScreen$lambda$15(MutableState<Double> mutableState, double d) {
        mutableState.setValue(Double.valueOf(d));
    }

    private static final boolean PaymentMethodScreen$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PaymentMethodScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PaymentMethodScreen$lambda$20$lambda$19() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PaymentMethodScreen$lambda$21(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void PaymentMethodScreen$lambda$22(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$25$lambda$24(String str, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str2) {
        if (Intrinsics.areEqual(str, Strings.lb_domicilio)) {
            bagViewModel.getPaymentMethod(navigationViewModel, Strings.id_Almacen_Pakar, false);
        } else if (Intrinsics.areEqual(str, Strings.lb_tienda) && str2.length() > 0) {
            bagViewModel.getPaymentMethod(navigationViewModel, str2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$38$lambda$27$lambda$26(NavHostController navHostController) {
        if (navHostController.getPreviousBackStackEntry() != null) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34(final State state, final String str, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final String str2, final MutableState mutableState, final MutableState mutableState2, final DataStoreManager dataStoreManager, final Function3 function3, final Function1 function1, final MutableState mutableState3, final MutableState mutableState4, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, PaymentMethodScreen$lambda$4(state).getPaymentMethod().size(), null, null, ComposableLambdaKt.composableLambdaInstance(-715752646, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33;
                PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33(str, bagViewModel, navigationViewModel, str2, mutableState, mutableState2, state, dataStoreManager, function3, function1, mutableState3, mutableState4, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33(final String str, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final String str2, final MutableState mutableState, final MutableState mutableState2, State state, DataStoreManager dataStoreManager, Function3 function3, Function1 function1, final MutableState mutableState3, final MutableState mutableState4, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Object obj;
        DrawableResource mercadopago;
        DrawableResource drawableResource;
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
                ComposerKt.traceEventStart(-715752646, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentMethodScreen.kt:131)");
            }
            PaymentMethodDTO paymentMethodDTO = PaymentMethodScreen$lambda$4(state).getPaymentMethod().get(i);
            Iterator<E> it = TypeMethodPayment.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((TypeMethodPayment) obj).getValue(), CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) paymentMethodDTO.getNombre(), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null)))) {
                    break;
                }
            }
            TypeMethodPayment typeMethodPayment = (TypeMethodPayment) obj;
            switch (typeMethodPayment != null ? WhenMappings.$EnumSwitchMapping$0[typeMethodPayment.ordinal()] : -1) {
                case 1:
                    mercadopago = Drawable0_commonMainKt.getMercadopago(Res.drawable.INSTANCE);
                    break;
                case 2:
                    mercadopago = Drawable0_commonMainKt.getLogo_kueski(Res.drawable.INSTANCE);
                    break;
                case 3:
                    mercadopago = Drawable0_commonMainKt.getLogo_paypal(Res.drawable.INSTANCE);
                    break;
                case 4:
                    mercadopago = Drawable0_commonMainKt.getLogo_aplazo(Res.drawable.INSTANCE);
                    break;
                case 5:
                    mercadopago = Drawable0_commonMainKt.getVisa_mastercard(Res.drawable.INSTANCE);
                    break;
                case 6:
                    mercadopago = Drawable0_commonMainKt.getContraentrega(Res.drawable.INSTANCE);
                    break;
                default:
                    mercadopago = Drawable0_commonMainKt.getIcon_bank(Res.drawable.INSTANCE);
                    break;
            }
            DrawableResource drawableResource2 = mercadopago;
            boolean changed = composer.changed(str) | composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(str2) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                drawableResource = drawableResource2;
                Function2 function2 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33$lambda$31$lambda$30;
                        PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33$lambda$31$lambda$30 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33$lambda$31$lambda$30(str, bagViewModel, navigationViewModel, str2, mutableState, mutableState3, mutableState4, mutableState2, ((Integer) obj2).intValue(), (String) obj3);
                        return PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(function2);
                rememberedValue = function2;
            } else {
                drawableResource = drawableResource2;
            }
            ItemsKt.PaymentMethodItem(drawableResource, paymentMethodDTO, (Function2) rememberedValue, composer, 0);
            Object[] objArr = {PaymentMethodScreen$lambda$4(state).getLinkMercadoPago(), PaymentMethodScreen$lambda$4(state).getLinkPayPal(), PaymentMethodScreen$lambda$4(state).getLinkAplazo(), PaymentMethodScreen$lambda$4(state).getLinkKueski(), PaymentMethodScreen$lambda$4(state).getLinkSantander(), PaymentMethodScreen$lambda$4(state).getSuccessConfirmOrder(), PaymentMethodScreen$lambda$4(state).getTotalBag()};
            boolean changed2 = composer.changed(state) | composer.changedInstance(dataStoreManager) | composer.changed(str2) | composer.changed(str) | composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(function3) | composer.changed(function1);
            PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1(dataStoreManager, str2, str, bagViewModel, navigationViewModel, function3, function1, state, mutableState3, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33$lambda$31$lambda$30(String str, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, int i, String namePayment) {
        Object obj;
        Intrinsics.checkNotNullParameter(namePayment, "namePayment");
        bagViewModel.registerSale(navigationViewModel, new SaleDTO(str, i, "", "", "", "", "", "", ""));
        Iterator<E> it = TypeMethodPayment.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((TypeMethodPayment) obj).getValue(), CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) namePayment, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null)))) {
                break;
            }
        }
        TypeMethodPayment typeMethodPayment = (TypeMethodPayment) obj;
        switch (typeMethodPayment == null ? -1 : WhenMappings.$EnumSwitchMapping$0[typeMethodPayment.ordinal()]) {
            case -1:
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                if (Intrinsics.areEqual(str2, Strings.lb_tienda)) {
                    if (PaymentMethodScreen$lambda$21(mutableState) > 0) {
                        if ((PurchaseModel.INSTANCE.getLinkMercadoPago().length() == 0 && PurchaseModel.INSTANCE.getTotalBag() != PurchaseModel.INSTANCE.getTotalBagPurchase()) || Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSendNow(), Strings.lb_tienda)) {
                            getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$21(mutableState), TypeMethodPayment.MERCADO_PAGO, true);
                            break;
                        } else {
                            mutableState2.setValue(PurchaseModel.INSTANCE.getLinkMercadoPago());
                            break;
                        }
                    } else {
                        bagViewModel.selectTypeMethodPayment(TypeMethodPayment.MERCADO_PAGO, true);
                        PaymentMethodScreen$lambda$18(mutableState3, true);
                        break;
                    }
                } else if ((PurchaseModel.INSTANCE.getLinkMercadoPago().length() == 0 && PurchaseModel.INSTANCE.getTotalBag() != PurchaseModel.INSTANCE.getTotalBagPurchase()) || Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSendNow(), Strings.lb_domicilio)) {
                    getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, -1, TypeMethodPayment.MERCADO_PAGO, true);
                    break;
                } else {
                    mutableState2.setValue(PurchaseModel.INSTANCE.getLinkMercadoPago());
                    break;
                }
                break;
            case 2:
                if (Intrinsics.areEqual(str2, Strings.lb_tienda)) {
                    if (PaymentMethodScreen$lambda$21(mutableState) > 0) {
                        if (PurchaseModel.INSTANCE.getLinkKueski().length() != 0) {
                            if (PurchaseModel.INSTANCE.getTotalBagPurchase() != PaymentMethodScreen$lambda$14(mutableState4)) {
                                getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$21(mutableState), TypeMethodPayment.KUESKI, false);
                                break;
                            } else {
                                mutableState2.setValue(PurchaseModel.INSTANCE.getLinkKueski());
                                break;
                            }
                        } else if (PaymentMethodScreen$lambda$14(mutableState4) < 1.0d) {
                            PaymentMethodScreen$lambda$15(mutableState4, PurchaseModel.INSTANCE.getTotalBagPurchase());
                            getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$21(mutableState), TypeMethodPayment.KUESKI, true);
                            break;
                        }
                    } else {
                        bagViewModel.selectTypeMethodPayment(TypeMethodPayment.KUESKI, true);
                        PaymentMethodScreen$lambda$18(mutableState3, true);
                        break;
                    }
                } else if (PurchaseModel.INSTANCE.getLinkKueski().length() != 0) {
                    if (PurchaseModel.INSTANCE.getTotalBagPurchase() != PaymentMethodScreen$lambda$14(mutableState4)) {
                        getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, -1, TypeMethodPayment.KUESKI, false);
                        break;
                    } else {
                        mutableState2.setValue(PurchaseModel.INSTANCE.getLinkKueski());
                        break;
                    }
                } else if (PaymentMethodScreen$lambda$14(mutableState4) < 1.0d) {
                    PaymentMethodScreen$lambda$15(mutableState4, PurchaseModel.INSTANCE.getTotalBagPurchase());
                    getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, -1, TypeMethodPayment.KUESKI, true);
                    break;
                }
                break;
            case 3:
                if ((PurchaseModel.INSTANCE.getLinkPayPal().length() == 0 && PurchaseModel.INSTANCE.getTotalBag() != PurchaseModel.INSTANCE.getTotalBagPurchase()) || PurchaseModel.INSTANCE.getTypeSendNow().length() > 0) {
                    bagViewModel.getLinkPayPal(navigationViewModel, str);
                    break;
                } else {
                    mutableState2.setValue(PurchaseModel.INSTANCE.getLinkPayPal());
                    break;
                }
                break;
            case 4:
                if (Intrinsics.areEqual(str2, Strings.lb_tienda)) {
                    if (PaymentMethodScreen$lambda$21(mutableState) > 0) {
                        if (PurchaseModel.INSTANCE.getLinkAplazo().length() != 0) {
                            if (PurchaseModel.INSTANCE.getTotalBagPurchase() != PaymentMethodScreen$lambda$14(mutableState4)) {
                                getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$21(mutableState), TypeMethodPayment.APLAZO, false);
                                break;
                            } else {
                                mutableState2.setValue(PurchaseModel.INSTANCE.getLinkAplazo());
                                break;
                            }
                        } else if (PaymentMethodScreen$lambda$14(mutableState4) < 1.0d) {
                            PaymentMethodScreen$lambda$15(mutableState4, PurchaseModel.INSTANCE.getTotalBagPurchase());
                            getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$21(mutableState), TypeMethodPayment.APLAZO, true);
                            break;
                        }
                    } else {
                        bagViewModel.selectTypeMethodPayment(TypeMethodPayment.APLAZO, true);
                        PaymentMethodScreen$lambda$18(mutableState3, true);
                        break;
                    }
                } else if (PurchaseModel.INSTANCE.getLinkAplazo().length() != 0) {
                    if (PurchaseModel.INSTANCE.getTotalBagPurchase() != PaymentMethodScreen$lambda$14(mutableState4)) {
                        getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, -1, TypeMethodPayment.APLAZO, false);
                        break;
                    } else {
                        mutableState2.setValue(PurchaseModel.INSTANCE.getLinkAplazo());
                        break;
                    }
                } else if (PaymentMethodScreen$lambda$14(mutableState4) < 1.0d) {
                    PaymentMethodScreen$lambda$15(mutableState4, PurchaseModel.INSTANCE.getTotalBagPurchase());
                    getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, -1, TypeMethodPayment.APLAZO, true);
                    break;
                }
                break;
            case 5:
                bagViewModel.getTotalBag(navigationViewModel, str);
                break;
            case 6:
                bagViewModel.confirmOrder(navigationViewModel, str);
                break;
        }
        return Unit.INSTANCE;
    }

    private static final Integer PaymentMethodScreen$lambda$43(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$48$lambda$47(NavigationViewModel navigationViewModel, MutableState mutableState) {
        PaymentMethodScreen$lambda$18(mutableState, false);
        navigationViewModel.hideDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$46$lambda$45(NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (PaymentMethodScreen$lambda$43(mutableState) != null) {
            Integer PaymentMethodScreen$lambda$43 = PaymentMethodScreen$lambda$43(mutableState);
            Intrinsics.checkNotNull(PaymentMethodScreen$lambda$43);
            if (PaymentMethodScreen$lambda$43.intValue() > 0) {
                navigationViewModel.hideDialog();
                Integer PaymentMethodScreen$lambda$432 = PaymentMethodScreen$lambda$43(mutableState);
                Intrinsics.checkNotNull(PaymentMethodScreen$lambda$432);
                PaymentMethodScreen$lambda$22(mutableState2, PaymentMethodScreen$lambda$432.intValue());
            } else {
                navigationViewModel.showMessageDialog(Strings.mensaje_warning_select_direccion, SnackbarType.WARNING);
            }
        } else {
            navigationViewModel.showMessageDialog(Strings.mensaje_warning_select_direccion, SnackbarType.WARNING);
        }
        PaymentMethodScreen$lambda$18(mutableState3, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PaymentMethodScreen$lambda$59(UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final Function1 function1, final MutableState mutableState, Composer composer, int i) {
        boolean changedInstance;
        Object rememberedValue;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2088138658, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreen.<anonymous> (PaymentMethodScreen.kt:405)");
            }
            State collectAsState = SnapshotStateKt.collectAsState(userViewModel.getState(), null, composer, 0, 1);
            List<UserAddressDTO> userAddresses = PaymentMethodScreen$lambda$59$lambda$49(collectAsState).getUserAddresses();
            boolean changedInstance2 = composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel);
            PaymentMethodScreenKt$PaymentMethodScreen$11$1$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PaymentMethodScreenKt$PaymentMethodScreen$11$1$1(userViewModel, navigationViewModel, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(userAddresses, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
            if (PaymentMethodScreen$lambda$59$lambda$49(collectAsState).getUserAddresses() != null) {
                List<UserAddressDTO> userAddresses2 = PaymentMethodScreen$lambda$59$lambda$49(collectAsState).getUserAddresses();
                Intrinsics.checkNotNull(userAddresses2);
                if (!userAddresses2.isEmpty()) {
                    composer.startReplaceGroup(-951512152);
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
                    composer.startReplaceGroup(504215886);
                    List<UserAddressDTO> userAddresses3 = PaymentMethodScreen$lambda$59$lambda$49(collectAsState).getUserAddresses();
                    Intrinsics.checkNotNull(userAddresses3);
                    for (UserAddressDTO userAddressDTO : userAddresses3) {
                        boolean areEqual = Intrinsics.areEqual(userAddressDTO.getIdDireccion(), PaymentMethodScreen$lambda$43(mutableState));
                        Object rememberedValue3 = composer.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$52$lambda$51;
                                    PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$52$lambda$51 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$52$lambda$51(MutableState.this, ((Integer) obj).intValue());
                                    return PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$52$lambda$51;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue3);
                        }
                        Function1 function12 = (Function1) rememberedValue3;
                        Object rememberedValue4 = composer.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$54$lambda$53;
                                    PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$54$lambda$53 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$54$lambda$53((UserAddressDTO) obj);
                                    return PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$54$lambda$53;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue4);
                        }
                        ItemsKt.AddressItem(false, userAddressDTO, areEqual, function12, (Function1) rememberedValue4, composer, 27654, 0);
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                    ImageVector edit = EditKt.getEdit(Icons.INSTANCE.getDefault());
                    changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(function1);
                    rememberedValue = composer.rememberedValue();
                    if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PaymentMethodScreen$lambda$59$lambda$58$lambda$57;
                                PaymentMethodScreen$lambda$59$lambda$58$lambda$57 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$59$lambda$58$lambda$57(NavigationViewModel.this, function1);
                                return PaymentMethodScreen$lambda$59$lambda$58$lambda$57;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComponentsKt.TxClick(edit, Strings.lb_add_edit_direcciones, (Modifier) null, (Function0<Unit>) rememberedValue, composer, 48, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            composer.startReplaceGroup(545604804);
            composer.endReplaceGroup();
            ImageVector edit2 = EditKt.getEdit(Icons.INSTANCE.getDefault());
            changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(function1);
            rememberedValue = composer.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PaymentMethodScreen$lambda$59$lambda$58$lambda$57;
                    PaymentMethodScreen$lambda$59$lambda$58$lambda$57 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$59$lambda$58$lambda$57(NavigationViewModel.this, function1);
                    return PaymentMethodScreen$lambda$59$lambda$58$lambda$57;
                }
            };
            composer.updateRememberedValue(rememberedValue);
            ComponentsKt.TxClick(edit2, Strings.lb_add_edit_direcciones, (Modifier) null, (Function0<Unit>) rememberedValue, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$52$lambda$51(MutableState mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$59$lambda$56$lambda$55$lambda$54$lambda$53(UserAddressDTO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$59$lambda$58$lambda$57(NavigationViewModel navigationViewModel, Function1 function1) {
        navigationViewModel.hideDialog();
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    public static final void getLinkWhithInvoincing(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, String idOrder, int i, TypeMethodPayment typeMethodPayment, boolean z) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(bagViewModel, "bagViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(typeMethodPayment, "typeMethodPayment");
        int i2 = WhenMappings.$EnumSwitchMapping$0[typeMethodPayment.ordinal()];
        if (i2 == 1) {
            bagViewModel.getLinkMercadoPago(navigationViewModel, idOrder, i);
        } else if (i2 == 2) {
            bagViewModel.getLinkKueski(navigationViewModel, idOrder, z, i);
        } else {
            if (i2 != 4) {
                return;
            }
            bagViewModel.getLinkAplazo(navigationViewModel, idOrder, z, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState PaymentMethodScreen$lambda$4(State<BagState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodScreen$lambda$38(final NavHostController navHostController, final State state, final String str, final BagViewModel bagViewModel, final NavigationViewModel navigationViewModel, final String str2, final MutableState mutableState, final MutableState mutableState2, final DataStoreManager dataStoreManager, final Function3 function3, final Function1 function1, final MutableState mutableState3, final MutableState mutableState4, ColumnScope ScreenContainer, Composer composer, int i) {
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
                ComposerKt.traceEventStart(952784827, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreen.<anonymous> (PaymentMethodScreen.kt:111)");
            }
            boolean changedInstance = composer.changedInstance(navHostController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PaymentMethodScreen$lambda$38$lambda$27$lambda$26;
                        PaymentMethodScreen$lambda$38$lambda$27$lambda$26 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38$lambda$27$lambda$26(NavHostController.this);
                        return PaymentMethodScreen$lambda$38$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8432ButtonBack3IgeMak(null, 0L, (Function0) rememberedValue, composer, 0, 3);
            TextKt.m2803Text4IGK_g(Strings.lb_como_deseas_pagar, PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(16), 0.0f, 2, null), 0L, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            if (PaymentMethodScreen$lambda$4(state).getPaymentMethod().isEmpty()) {
                composer.startReplaceGroup(-1031445817);
            } else {
                composer.startReplaceGroup(-1025189242);
                Modifier weight$default = ColumnScope.weight$default(ScreenContainer, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, weight$default);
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
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                boolean changed = composer.changed(state) | composer.changed(str) | composer.changedInstance(bagViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(str2) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changedInstance(dataStoreManager) | composer.changed(function3) | composer.changed(function1);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34;
                            PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34(State.this, str, bagViewModel, navigationViewModel, str2, mutableState, mutableState2, dataStoreManager, function3, function1, mutableState3, mutableState4, (LazyListScope) obj);
                            return PaymentMethodScreen$lambda$38$lambda$37$lambda$35$lambda$34;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                LazyDslKt.LazyColumn(fillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue2, composer, 6, 510);
                if (!PaymentMethodScreen$lambda$4(state).getProgressBar()) {
                    composer.startReplaceGroup(799975878);
                } else {
                    composer.startReplaceGroup(817687790);
                    Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    Unit unit = Unit.INSTANCE;
                    PaymentMethodScreenKt$PaymentMethodScreen$5$2$2$1 rememberedValue3 = composer.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new PointerInputEventHandler() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$5$2$2$1

                            /* compiled from: PaymentMethodScreen.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$5$2$2$1$1", f = "PaymentMethodScreen.kt", i = {0}, l = {312}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
                            /* renamed from: com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$5$2$2$1$1, reason: invalid class name */
                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                private /* synthetic */ Object L$0;
                                int label;

                                AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                                    anonymousClass1.L$0 = obj;
                                    return anonymousClass1;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                    return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.label;
                                    if (i != 0 && i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    do {
                                        this.L$0 = awaitPointerEventScope;
                                        this.label = 1;
                                    } while (AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, this, 1, null) != coroutine_suspended);
                                    return coroutine_suspended;
                                }
                            }

                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(null), continuation);
                                return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComponentsKt.ProgressBar(SuspendingPointerInputFilterKt.pointerInput(m553backgroundbw27NRU$default, unit, (PointerInputEventHandler) rememberedValue3), Strings.mensaje_genera_enlace, 60, composer, 432, 0);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final UserState PaymentMethodScreen$lambda$59$lambda$49(State<UserState> state) {
        return state.getValue();
    }
}
