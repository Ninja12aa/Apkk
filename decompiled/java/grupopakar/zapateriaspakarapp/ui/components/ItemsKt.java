package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDetailDTO;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.enums.StatusOrder;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.Iterator;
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
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.slf4j.Marker;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: Items.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0012\u001a7\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u0019\u001a`\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010\u00172!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00010\u0017H\u0007¢\u0006\u0002\u0010&\u001aY\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00172\u001e\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010/H\u0007¢\u0006\u0002\u00100\u001a1\u00101\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u00102\u001a\u00020\u00032\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u00104\u001a5\u0010\u0013\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u00109\u001a3\u0010\u0013\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020:2\u0006\u00108\u001a\u00020\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010;\u001aI\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u00106\u001a\u0002072\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0007¢\u0006\u0004\bA\u0010B\u001aI\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u00106\u001a\u00020:2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0007¢\u0006\u0004\bA\u0010C\u001a7\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020:2\u0006\u0010F\u001a\u00020G2\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010H\u001a#\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020K2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010L¨\u0006M²\u0006\n\u0010N\u001a\u00020OX\u008a\u0084\u0002"}, d2 = {"NotificationItem", "", "titulo", "", "cuerpo", "fecha", "colorBackground", "Landroidx/compose/ui/graphics/Color;", "onClick", "Lkotlin/Function0;", "NotificationItem-ww6aTOc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StoreItem", "sucursal", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "navigateMaps", "Lkotlin/Function2;", "", "(Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "MenuItem", "item", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "onNavigateToChildren", "Lkotlin/Function1;", "onNavigateToCollection", "(Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddressItem", "showIcon", "", "direccion", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "isSelected", "onSelect", "", "navigateAddressAdd", "Lkotlin/ParameterName;", "name", "address", "(ZLcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PurchaseItem", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "purchase", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "showProduct", "Lkotlin/Function3;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "SearchHistoryItem", "texto", "onDelete", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "text", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "isActive", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lorg/jetbrains/compose/resources/DrawableResource;", "(Ljava/lang/String;Lorg/jetbrains/compose/resources/DrawableResource;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OptionItem", "colorFondoIcon", "colorIcon", "opcion", "descripcion", "OptionItem-1Kfb2uI", "(JJLandroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "(JJLorg/jetbrains/compose/resources/DrawableResource;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PaymentMethodItem", "imageResource", "paymentMethodDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;", "(Lorg/jetbrains/compose/resources/DrawableResource;Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PointsTransactionItem", "pointsHistoryDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ItemsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressItem$lambda$26(boolean z, UserAddressDTO userAddressDTO, boolean z2, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        AddressItem(z, userAddressDTO, z2, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$17(ItemMenuDTO itemMenuDTO, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        MenuItem(itemMenuDTO, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$51(String str, ImageVector imageVector, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        MenuItem(str, imageVector, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$55(String str, DrawableResource drawableResource, boolean z, Function0 function0, int i, Composer composer, int i2) {
        MenuItem(str, drawableResource, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationItem_ww6aTOc$lambda$3(String str, String str2, String str3, long j, Function0 function0, int i, Composer composer, int i2) {
        m8461NotificationItemww6aTOc(str, str2, str3, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionItem_1Kfb2uI$lambda$62(long j, long j2, ImageVector imageVector, String str, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8462OptionItem1Kfb2uI(j, j2, imageVector, str, str2, (Function0<Unit>) function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionItem_1Kfb2uI$lambda$69(long j, long j2, DrawableResource drawableResource, String str, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8463OptionItem1Kfb2uI(j, j2, drawableResource, str, str2, (Function0<Unit>) function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodItem$lambda$75(DrawableResource drawableResource, PaymentMethodDTO paymentMethodDTO, Function2 function2, int i, Composer composer, int i2) {
        PaymentMethodItem(drawableResource, paymentMethodDTO, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsTransactionItem$lambda$79(PointsHistoryDTO pointsHistoryDTO, Function0 function0, int i, Composer composer, int i2) {
        PointsTransactionItem(pointsHistoryDTO, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseItem$lambda$41(NavigationViewModel navigationViewModel, PurchaseDTO purchaseDTO, BagViewModel bagViewModel, Function1 function1, Function3 function3, int i, Composer composer, int i2) {
        PurchaseItem(navigationViewModel, purchaseDTO, bagViewModel, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchHistoryItem$lambda$47(Function0 function0, String str, Function0 function02, int i, Composer composer, int i2) {
        SearchHistoryItem(function0, str, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreItem$lambda$11(StoreDTO storeDTO, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        StoreItem(storeDTO, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* renamed from: NotificationItem-ww6aTOc, reason: not valid java name */
    public static final void m8461NotificationItemww6aTOc(final String titulo, final String cuerpo, final String fecha, final long j, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(cuerpo, "cuerpo");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-6179793);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(titulo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(cuerpo) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(fecha) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 16384 : 8192;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6179793, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NotificationItem (Items.kt:65)");
            }
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), j, null, 2, null);
            boolean z = (i3 & 57344) == 16384;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit NotificationItem_ww6aTOc$lambda$1$lambda$0;
                        NotificationItem_ww6aTOc$lambda$1$lambda$0 = ItemsKt.NotificationItem_ww6aTOc$lambda$1$lambda$0(Function0.this);
                        return NotificationItem_ww6aTOc$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1), Dp.m7297constructorimpl(8), Dp.m7297constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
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
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 4;
            TextKt.m2803Text4IGK_g(titulo, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, (i3 & 14) | 3504, 0, 131056);
            TextKt.m2803Text4IGK_g(cuerpo, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, ((i3 >> 3) & 14) | 3504, 0, 131056);
            TextKt.m2803Text4IGK_g(fecha, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, ((i3 >> 6) & 14) | 3504, 0, 131056);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(1)), 0.0f, 1, null), composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NotificationItem_ww6aTOc$lambda$3;
                    NotificationItem_ww6aTOc$lambda$3 = ItemsKt.NotificationItem_ww6aTOc$lambda$3(titulo, cuerpo, fecha, j, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return NotificationItem_ww6aTOc$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationItem_ww6aTOc$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void StoreItem(final StoreDTO sucursal, final Function0<Unit> onClick, final Function2<? super Double, ? super Double, Unit> navigateMaps, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(sucursal, "sucursal");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(navigateMaps, "navigateMaps");
        Composer startRestartGroup = composer.startRestartGroup(1963073989);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(sucursal) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateMaps) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1963073989, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.StoreItem (Items.kt:79)");
            }
            ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(985899089, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit StoreItem$lambda$10;
                    StoreItem$lambda$10 = ItemsKt.StoreItem$lambda$10(Function0.this, navigateMaps, sucursal, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return StoreItem$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoreItem$lambda$11;
                    StoreItem$lambda$11 = ItemsKt.StoreItem$lambda$11(StoreDTO.this, onClick, navigateMaps, i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoreItem$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreItem$lambda$10(final Function0 function0, final Function2 function2, final StoreDTO storeDTO, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(985899089, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.StoreItem.<anonymous> (Items.kt:81)");
            }
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoreItem$lambda$10$lambda$5$lambda$4;
                        StoreItem$lambda$10$lambda$5$lambda$4 = ItemsKt.StoreItem$lambda$10$lambda$5$lambda$4(Function0.this);
                        return StoreItem$lambda$10$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(util.onClick(companion, null, (Function0) rememberedValue, composer, 3078, 1), Dp.m7297constructorimpl(8));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 4;
            TextKt.m2803Text4IGK_g(storeDTO.getNombrePublico(), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 0, 131024);
            TextKt.m2803Text4IGK_g(storeDTO.getDireccion(), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 131056);
            TextKt.m2803Text4IGK_g(storeDTO.getTelefono(), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 131056);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
            Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), Dp.m7297constructorimpl(16));
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changed2 = composer.changed(function2) | composer.changedInstance(storeDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit StoreItem$lambda$10$lambda$9$lambda$8$lambda$7;
                        StoreItem$lambda$10$lambda$9$lambda$8$lambda$7 = ItemsKt.StoreItem$lambda$10$lambda$9$lambda$8$lambda$7(Function2.this, storeDTO);
                        return StoreItem$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8433ButtonRountednBX6wN0(false, locationOn, m1044padding3ABfNKs2, 42, 0L, m8385getWhite0d7_KjU, (Function0) rememberedValue2, composer, 199680, 17);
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
    public static final Unit StoreItem$lambda$10$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreItem$lambda$10$lambda$9$lambda$8$lambda$7(Function2 function2, StoreDTO storeDTO) {
        function2.invoke(Double.valueOf(storeDTO.getLatitud()), Double.valueOf(storeDTO.getLongitud()));
        return Unit.INSTANCE;
    }

    public static final void MenuItem(final ItemMenuDTO item, final Function1<? super ItemMenuDTO, Unit> onNavigateToChildren, final Function0<Unit> onNavigateToCollection, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onNavigateToChildren, "onNavigateToChildren");
        Intrinsics.checkNotNullParameter(onNavigateToCollection, "onNavigateToCollection");
        Composer startRestartGroup = composer.startRestartGroup(1930698945);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onNavigateToChildren) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onNavigateToCollection) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1930698945, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.MenuItem (Items.kt:104)");
            }
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            if (!item.getChild().isEmpty()) {
                startRestartGroup.startReplaceGroup(-749473358);
                Util util = Util.INSTANCE;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                boolean changedInstance = ((i2 & 112) == 32) | startRestartGroup.changedInstance(item);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MenuItem$lambda$13$lambda$12;
                            MenuItem$lambda$13$lambda$12 = ItemsKt.MenuItem$lambda$13$lambda$12(Function1.this, item);
                            return MenuItem$lambda$13$lambda$12;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                companion = util.onClick(companion2, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
                startRestartGroup.endReplaceGroup();
            } else if (item.getIdColeccion() > 0) {
                startRestartGroup.startReplaceGroup(-749366284);
                Util util2 = Util.INSTANCE;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                boolean z = (i2 & 896) == 256;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MenuItem$lambda$15$lambda$14;
                            MenuItem$lambda$15$lambda$14 = ItemsKt.MenuItem$lambda$15$lambda$14(Function0.this);
                            return MenuItem$lambda$15$lambda$14;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                companion = util2.onClick(companion3, null, (Function0) rememberedValue2, startRestartGroup, 3078, 1);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-749287079);
                startRestartGroup.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            Modifier then = m553backgroundbw27NRU$default.then(companion);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, then);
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
            float f = 32;
            TextKt.m2803Text4IGK_g(item.isParentPassed() ? "Ir " + item.getNombre() : item.getNombre(), PaddingKt.m1044padding3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f)), item.isParentPassed() ? ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU() : ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3072, 0, 131056);
            if (item.getChild().isEmpty()) {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(-1296851235);
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(-1291129100);
                IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_chevron_right(Res.drawable.INSTANCE), composer2, 0), (String) null, PaddingKt.m1044padding3ABfNKs(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer2, 3120, 0);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(1)), 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MenuItem$lambda$17;
                    MenuItem$lambda$17 = ItemsKt.MenuItem$lambda$17(ItemMenuDTO.this, onNavigateToChildren, onNavigateToCollection, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MenuItem$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$13$lambda$12(Function1 function1, ItemMenuDTO itemMenuDTO) {
        function1.invoke(itemMenuDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$15$lambda$14(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AddressItem(boolean z, final UserAddressDTO direccion, boolean z2, final Function1<? super Integer, Unit> onSelect, final Function1<? super UserAddressDTO, Unit> navigateAddressAdd, Composer composer, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        final boolean z5;
        ScopeUpdateScope endRestartGroup;
        final boolean z6;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(navigateAddressAdd, "navigateAddressAdd");
        Composer startRestartGroup = composer.startRestartGroup(-1179700192);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z3 = z;
        } else if ((i & 6) == 0) {
            z3 = z;
            i3 = (startRestartGroup.changed(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(direccion) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z4 = z2;
            i3 |= startRestartGroup.changed(z4) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onSelect) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(navigateAddressAdd) ? 16384 : 8192;
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                z5 = z3;
            } else {
                z5 = i4 != 0 ? false : z3;
                boolean z7 = i5 != 0 ? false : z4;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1179700192, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.AddressItem (Items.kt:148)");
                }
                if (z5) {
                    startRestartGroup.startReplaceGroup(1269220319);
                    Util util = Util.INSTANCE;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    boolean changedInstance = startRestartGroup.changedInstance(direccion) | ((i3 & 57344) == 16384);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit AddressItem$lambda$19$lambda$18;
                                AddressItem$lambda$19$lambda$18 = ItemsKt.AddressItem$lambda$19$lambda$18(UserAddressDTO.this, navigateAddressAdd);
                                return AddressItem$lambda$19$lambda$18;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    z6 = z7;
                    companion = util.onClick(companion2, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
                    startRestartGroup.endReplaceGroup();
                } else {
                    z6 = z7;
                    startRestartGroup.startReplaceGroup(1269381922);
                    startRestartGroup.endReplaceGroup();
                    companion = Modifier.INSTANCE;
                }
                ComponentsKt.m8434CardContainercf5BqRc(companion, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1665085780, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit AddressItem$lambda$25;
                        AddressItem$lambda$25 = ItemsKt.AddressItem$lambda$25(z5, direccion, z6, onSelect, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return AddressItem$lambda$25;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z6;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final boolean z8 = z5;
                final boolean z9 = z4;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AddressItem$lambda$26;
                        AddressItem$lambda$26 = ItemsKt.AddressItem$lambda$26(z8, direccion, z9, onSelect, navigateAddressAdd, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return AddressItem$lambda$26;
                    }
                });
                return;
            }
            return;
        }
        z4 = z2;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressItem$lambda$19$lambda$18(UserAddressDTO userAddressDTO, Function1 function1) {
        if (!userAddressDTO.getTienda()) {
            function1.invoke(userAddressDTO);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressItem$lambda$25(boolean z, final UserAddressDTO userAddressDTO, boolean z2, final Function1 function1, BoxScope CardContainer, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1665085780, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.AddressItem.<anonymous> (Items.kt:160)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            if (z) {
                composer.startReplaceGroup(480707149);
                if (userAddressDTO.getCasa()) {
                    composer.startReplaceGroup(480730895);
                    IconKt.m2260Iconww6aTOc(HomeKt.getHome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16)), Dp.m7297constructorimpl(36)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3504, 0);
                    composer.endReplaceGroup();
                } else if (userAddressDTO.getTrabajo()) {
                    composer.startReplaceGroup(481093502);
                    IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_work(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16)), Dp.m7297constructorimpl(36)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3504, 0);
                    composer.endReplaceGroup();
                } else if (userAddressDTO.getTienda()) {
                    composer.startReplaceGroup(481471485);
                    IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_store(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16)), Dp.m7297constructorimpl(36)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3504, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(481839145);
                    IconKt.m2260Iconww6aTOc(LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16)), Dp.m7297constructorimpl(36)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3504, 0);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
            } else {
                composer.startReplaceGroup(482203302);
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16));
                RadioButtonColors radioButtonColors = UtilComposeKt.radioButtonColors(composer, 0);
                boolean changed = composer.changed(function1) | composer.changedInstance(userAddressDTO);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AddressItem$lambda$25$lambda$24$lambda$21$lambda$20;
                            AddressItem$lambda$25$lambda$24$lambda$21$lambda$20 = ItemsKt.AddressItem$lambda$25$lambda$24$lambda$21$lambda$20(Function1.this, userAddressDTO);
                            return AddressItem$lambda$25$lambda$24$lambda$21$lambda$20;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                str = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                RadioButtonKt.RadioButton(z2, (Function0) rememberedValue, m1044padding3ABfNKs, true, radioButtonColors, null, composer, 200064, 0);
                composer.endReplaceGroup();
            }
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str);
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
            Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str);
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
            if (userAddressDTO.getTienda()) {
                composer.startReplaceGroup(-1255658782);
                TextKt.m2803Text4IGK_g(Strings.lb_tienda_guardada, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 131058);
                TextKt.m2803Text4IGK_g(userAddressDTO.getCalle(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1255436543);
                TextKt.m2803Text4IGK_g("CP:  " + userAddressDTO.getCodigoPostal(), (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                TextKt.m2803Text4IGK_g("Calle " + userAddressDTO.getCalle() + ", " + userAddressDTO.getNumExt() + ", " + userAddressDTO.getNumInt() + ", " + userAddressDTO.getMunicipio() + ", " + userAddressDTO.getEstado(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                TextKt.m2803Text4IGK_g(userAddressDTO.getNombreCompleto() + " - " + userAddressDTO.getTelefono(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
                composer.endReplaceGroup();
            }
            if (userAddressDTO.getCasa()) {
                composer.startReplaceGroup(-1254912395);
                ComponentsKt.m8436FrameTxiJQMabo(Strings.lb_casa, ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), composer, 54, 0);
                composer.endReplaceGroup();
            } else if (userAddressDTO.getTrabajo()) {
                composer.startReplaceGroup(-1254770384);
                ComponentsKt.m8436FrameTxiJQMabo(Strings.lb_trabajo, ColorsApp.INSTANCE.m8374getBlue9000d7_KjU(), composer, 54, 0);
                composer.endReplaceGroup();
            } else if (userAddressDTO.getOtro()) {
                composer.startReplaceGroup(-1254626668);
                ComponentsKt.m8436FrameTxiJQMabo(Strings.lb_otro, ColorsApp.INSTANCE.m8383getOrange0d7_KjU(), composer, 54, 0);
                composer.endReplaceGroup();
            } else {
                if (!userAddressDTO.getTienda()) {
                    composer.startReplaceGroup(-1264404874);
                } else {
                    composer.startReplaceGroup(-1254484595);
                    ComponentsKt.m8436FrameTxiJQMabo(Strings.lb_tienda, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), composer, 54, 0);
                }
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
    public static final Unit AddressItem$lambda$25$lambda$24$lambda$21$lambda$20(Function1 function1, UserAddressDTO userAddressDTO) {
        Integer idDireccion = userAddressDTO.getIdDireccion();
        function1.invoke(Integer.valueOf(idDireccion != null ? idDireccion.intValue() : 0));
        return Unit.INSTANCE;
    }

    public static final void PurchaseItem(final NavigationViewModel navigationViewModel, final PurchaseDTO purchase, final BagViewModel bagViewModel, final Function1<? super String, Unit> onClick, final Function3<? super String, ? super String, ? super String, Unit> showProduct, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(bagViewModel, "bagViewModel");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(showProduct, "showProduct");
        Composer startRestartGroup = composer.startRestartGroup(2119646711);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(purchase) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(bagViewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(showProduct) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2119646711, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PurchaseItem (Items.kt:242)");
            }
            List<PurchaseDetailDTO> list = PurchaseItem$lambda$27(SnapshotStateKt.collectAsState(bagViewModel.getState(), null, startRestartGroup, 0, 1)).getPurchaseDetail().get(purchase.getIdOrden());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            final List<PurchaseDetailDTO> list2 = list;
            boolean changedInstance = startRestartGroup.changedInstance(list2) | startRestartGroup.changedInstance(bagViewModel) | startRestartGroup.changedInstance(navigationViewModel) | ((i2 & 112) == 32);
            ItemsKt$PurchaseItem$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new ItemsKt$PurchaseItem$1$1(list2, bagViewModel, navigationViewModel, purchase, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            EffectsKt.LaunchedEffect(list2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            composer2 = startRestartGroup;
            ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(308525547, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PurchaseItem$lambda$40;
                    PurchaseItem$lambda$40 = ItemsKt.PurchaseItem$lambda$40(list2, purchase, onClick, showProduct, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PurchaseItem$lambda$40;
                }
            }, startRestartGroup, 54), composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PurchaseItem$lambda$41;
                    PurchaseItem$lambda$41 = ItemsKt.PurchaseItem$lambda$41(NavigationViewModel.this, purchase, bagViewModel, onClick, showProduct, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PurchaseItem$lambda$41;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseItem$lambda$40$lambda$39$lambda$31$lambda$30$lambda$29(Function1 function1, PurchaseDTO purchaseDTO) {
        function1.invoke(purchaseDTO.getIdOrden());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseItem$lambda$40$lambda$39$lambda$35$lambda$34$lambda$33$lambda$32(Function3 function3, PurchaseDetailDTO purchaseDetailDTO) {
        function3.invoke(purchaseDetailDTO.getImgenURL(), purchaseDetailDTO.getLlave(), purchaseDetailDTO.getBarcode());
        return Unit.INSTANCE;
    }

    public static final void SearchHistoryItem(final Function0<Unit> onClick, final String texto, Function0<Unit> onDelete, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(texto, "texto");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Composer startRestartGroup = composer.startRestartGroup(-1682467113);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(texto) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onDelete) ? 256 : 128;
        }
        int i3 = i2;
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1682467113, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchHistoryItem (Items.kt:292)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Util util = Util.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z = (i3 & 14) == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchHistoryItem$lambda$43$lambda$42;
                        SearchHistoryItem$lambda$43$lambda$42 = ItemsKt.SearchHistoryItem$lambda$43$lambda$42(Function0.this);
                        return SearchHistoryItem$lambda$43$lambda$42;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier onClick2 = util.onClick(fillMaxWidth$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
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
            float f = 42;
            float f2 = 8;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_history_search(Res.drawable.INSTANCE), startRestartGroup, 0), (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), startRestartGroup, 3504, 0);
            TextKt.m2803Text4IGK_g(texto, PaddingKt.m1044padding3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(16)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, ((i3 >> 3) & 14) | 384, 0, 131064);
            ImageVector close = CloseKt.getClose(Icons.INSTANCE.getDefault());
            Util util2 = Util.INSTANCE;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), Dp.m7297constructorimpl(f2));
            boolean z2 = (i3 & 896) == 256;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                function0 = onDelete;
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchHistoryItem$lambda$46$lambda$45$lambda$44;
                        SearchHistoryItem$lambda$46$lambda$45$lambda$44 = ItemsKt.SearchHistoryItem$lambda$46$lambda$45$lambda$44(Function0.this);
                        return SearchHistoryItem$lambda$46$lambda$45$lambda$44;
                    }
                };
                composer2 = startRestartGroup;
                composer2.updateRememberedValue(rememberedValue2);
            } else {
                function0 = onDelete;
                composer2 = startRestartGroup;
            }
            IconKt.m2260Iconww6aTOc(close, (String) null, util2.onClick(m1044padding3ABfNKs, null, (Function0) rememberedValue2, composer2, 3078, 1), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), composer2, 3120, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            function0 = onDelete;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchHistoryItem$lambda$47;
                    SearchHistoryItem$lambda$47 = ItemsKt.SearchHistoryItem$lambda$47(Function0.this, texto, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchHistoryItem$lambda$47;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchHistoryItem$lambda$43$lambda$42(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchHistoryItem$lambda$46$lambda$45$lambda$44(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if ((r35 & 2) != 0) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MenuItem(final String text, ImageVector imageVector, final boolean z, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        ImageVector imageVector2;
        Composer composer2;
        final ImageVector imageVector3;
        int i4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1027931244);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                imageVector2 = imageVector;
                if (startRestartGroup.changed(imageVector2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                imageVector2 = imageVector;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            imageVector2 = imageVector;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    imageVector2 = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                    i3 &= -113;
                }
                int i5 = i3;
                ImageVector imageVector4 = imageVector2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1027931244, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.MenuItem (Items.kt:312)");
                }
                long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Util util = Util.INSTANCE;
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                boolean z2 = (i5 & 7168) == 2048;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MenuItem$lambda$49$lambda$48;
                            MenuItem$lambda$49$lambda$48 = ItemsKt.MenuItem$lambda$49$lambda$48(Function0.this);
                            return MenuItem$lambda$49$lambda$48;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Modifier onClick2 = util.onClick(fillMaxWidth$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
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
                float f = 16;
                SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), startRestartGroup, 6);
                IconKt.m2260Iconww6aTOc(imageVector4, (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(24)), z ? m8375getBluePrimary0d7_KjU : m8380getGray30d7_KjU, startRestartGroup, ((i5 >> 3) & 14) | 432, 0);
                composer2 = startRestartGroup;
                TextKt.m2803Text4IGK_g(text, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), z ? m8375getBluePrimary0d7_KjU : m8380getGray30d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i5 & 14) | 48, 0, 131064);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                imageVector3 = imageVector4;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            imageVector3 = imageVector2;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MenuItem$lambda$51;
                    MenuItem$lambda$51 = ItemsKt.MenuItem$lambda$51(text, imageVector3, z, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return MenuItem$lambda$51;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$49$lambda$48(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void MenuItem(final String text, final DrawableResource icon, final boolean z, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1610126616);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(icon) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1610126616, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.MenuItem (Items.kt:335)");
            }
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Util util = Util.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z2 = (i3 & 7168) == 2048;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit MenuItem$lambda$53$lambda$52;
                        MenuItem$lambda$53$lambda$52 = ItemsKt.MenuItem$lambda$53$lambda$52(Function0.this);
                        return MenuItem$lambda$53$lambda$52;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier onClick2 = util.onClick(fillMaxWidth$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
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
            float f = 16;
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), startRestartGroup, 6);
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(icon, startRestartGroup, (i3 >> 3) & 14), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(24)), z ? m8375getBluePrimary0d7_KjU : m8380getGray30d7_KjU, startRestartGroup, 432, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(text, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), z ? m8375getBluePrimary0d7_KjU : m8380getGray30d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 48, 0, 131064);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MenuItem$lambda$55;
                    MenuItem$lambda$55 = ItemsKt.MenuItem$lambda$55(text, icon, z, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MenuItem$lambda$55;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuItem$lambda$53$lambda$52(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* renamed from: OptionItem-1Kfb2uI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8462OptionItem1Kfb2uI(final long j, final long j2, final ImageVector icon, final String opcion, final String descripcion, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function02;
        Composer composer2;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        int i4;
        ?? r3;
        Function0<Unit> function04;
        int i5;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(opcion, "opcion");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Composer startRestartGroup = composer.startRestartGroup(-1896406119);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(opcion) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(descripcion) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 131072 : 65536;
            if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                function03 = function02;
            } else {
                final Function0<Unit> function05 = i6 != 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1896406119, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.OptionItem (Items.kt:365)");
                }
                startRestartGroup.startReplaceGroup(-1380138302);
                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
                if (function05 != null) {
                    startRestartGroup.startReplaceGroup(-295671121);
                    Util util = Util.INSTANCE;
                    boolean z = (458752 & i3) == 131072;
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit OptionItem_1Kfb2uI$lambda$58$lambda$57$lambda$56;
                                OptionItem_1Kfb2uI$lambda$58$lambda$57$lambda$56 = ItemsKt.OptionItem_1Kfb2uI$lambda$58$lambda$57$lambda$56(Function0.this);
                                return OptionItem_1Kfb2uI$lambda$58$lambda$57$lambda$56;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    i4 = i3;
                    r3 = 0;
                    function04 = function05;
                    i5 = 16;
                    m553backgroundbw27NRU$default = util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1);
                    startRestartGroup.endReplaceGroup();
                } else {
                    i4 = i3;
                    r3 = 0;
                    function04 = function05;
                    i5 = 16;
                    startRestartGroup.startReplaceGroup(-295604347);
                    startRestartGroup.endReplaceGroup();
                }
                startRestartGroup.endReplaceGroup();
                Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(m553backgroundbw27NRU$default, Dp.m7297constructorimpl(12), Dp.m7297constructorimpl(i5));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, r3);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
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
                Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(ClipKt.clip(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(35)), RoundedCornerShapeKt.getCircleShape()), j, RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r3);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, r3);
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m552backgroundbw27NRU);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = r3;
                IconKt.m2260Iconww6aTOc(icon, (String) null, SizeKt.fillMaxSize$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(4)), 0.0f, 1, null), j2, startRestartGroup, ((i4 >> 6) & 14) | 432 | ((i4 << 6) & 7168), 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, i7);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, i7);
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor3);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl3 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composer2 = startRestartGroup;
                TextKt.m2803Text4IGK_g(opcion, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (DefaultConstructorMarker) null), composer2, ((i4 >> 9) & 14) | 384, 1572864, 65530);
                TextKt.m2803Text4IGK_g(descripcion, (Modifier) null, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i4 >> 12) & 14) | 384, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(1)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function03 = function04;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit OptionItem_1Kfb2uI$lambda$62;
                        OptionItem_1Kfb2uI$lambda$62 = ItemsKt.OptionItem_1Kfb2uI$lambda$62(j, j2, icon, opcion, descripcion, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return OptionItem_1Kfb2uI$lambda$62;
                    }
                });
                return;
            }
            return;
        }
        function02 = function0;
        if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionItem_1Kfb2uI$lambda$58$lambda$57$lambda$56(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: OptionItem-1Kfb2uI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8463OptionItem1Kfb2uI(final long j, final long j2, final DrawableResource icon, final String opcion, final String descripcion, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function02;
        Composer composer2;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        int i4;
        ?? r6;
        Function0<Unit> function04;
        int i5;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(opcion, "opcion");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Composer startRestartGroup = composer.startRestartGroup(562667267);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(opcion) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(descripcion) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 131072 : 65536;
            if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                function03 = function02;
            } else {
                final Function0<Unit> function05 = i6 != 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(562667267, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.OptionItem (Items.kt:408)");
                }
                startRestartGroup.startReplaceGroup(-442626996);
                Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
                if (function05 != null) {
                    startRestartGroup.startReplaceGroup(-1405132035);
                    Util util = Util.INSTANCE;
                    boolean z = (i3 & 458752) == 131072;
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit OptionItem_1Kfb2uI$lambda$65$lambda$64$lambda$63;
                                OptionItem_1Kfb2uI$lambda$65$lambda$64$lambda$63 = ItemsKt.OptionItem_1Kfb2uI$lambda$65$lambda$64$lambda$63(Function0.this);
                                return OptionItem_1Kfb2uI$lambda$65$lambda$64$lambda$63;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    i4 = i3;
                    r6 = 0;
                    function04 = function05;
                    i5 = 16;
                    m553backgroundbw27NRU$default = util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1);
                    startRestartGroup.endReplaceGroup();
                } else {
                    i4 = i3;
                    r6 = 0;
                    function04 = function05;
                    i5 = 16;
                    startRestartGroup.startReplaceGroup(-1405065261);
                    startRestartGroup.endReplaceGroup();
                }
                startRestartGroup.endReplaceGroup();
                Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(m553backgroundbw27NRU$default, Dp.m7297constructorimpl(12), Dp.m7297constructorimpl(i5));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, r6);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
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
                Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(ClipKt.clip(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(35)), RoundedCornerShapeKt.getCircleShape()), j, RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, r6);
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m552backgroundbw27NRU);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(icon, startRestartGroup, (i4 >> 6) & 14), (String) null, SizeKt.fillMaxSize$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(4)), 0.0f, 1, null), j2, startRestartGroup, ((i4 << 6) & 7168) | 432, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, r6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, r6);
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor3);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl3 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                TextKt.m2803Text4IGK_g(opcion, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (DefaultConstructorMarker) null), startRestartGroup, ((i4 >> 9) & 14) | 384, 1572864, 65530);
                TextKt.m2803Text4IGK_g(descripcion, (Modifier) null, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, ((i4 >> 12) & 14) | 384, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                composer2 = startRestartGroup;
                SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(1)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function03 = function04;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit OptionItem_1Kfb2uI$lambda$69;
                        OptionItem_1Kfb2uI$lambda$69 = ItemsKt.OptionItem_1Kfb2uI$lambda$69(j, j2, icon, opcion, descripcion, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return OptionItem_1Kfb2uI$lambda$69;
                    }
                });
                return;
            }
            return;
        }
        function02 = function0;
        if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionItem_1Kfb2uI$lambda$65$lambda$64$lambda$63(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void PaymentMethodItem(final DrawableResource imageResource, final PaymentMethodDTO paymentMethodDTO, final Function2<? super Integer, ? super String, Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(imageResource, "imageResource");
        Intrinsics.checkNotNullParameter(paymentMethodDTO, "paymentMethodDTO");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-828170219);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(imageResource) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(paymentMethodDTO) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-828170219, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PaymentMethodItem (Items.kt:444)");
            }
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            boolean z = ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PaymentMethodItem$lambda$71$lambda$70;
                        PaymentMethodItem$lambda$71$lambda$70 = ItemsKt.PaymentMethodItem$lambda$71$lambda$70(Function2.this, paymentMethodDTO);
                        return PaymentMethodItem$lambda$71$lambda$70;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier onClick2 = util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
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
            float f = 8;
            Modifier m1091size3ABfNKs = SizeKt.m1091size3ABfNKs(BackgroundKt.m552backgroundbw27NRU(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7297constructorimpl(60));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1091size3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ImageKt.Image(ImageResourcesKt.painterResource(imageResource, startRestartGroup, i3 & 14), (String) null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, PaddingKt.m1045paddingVpY3zN4(Modifier.INSTANCE, Dp.m7297constructorimpl(16), Dp.m7297constructorimpl(24)), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl3 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(Intrinsics.areEqual(paymentMethodDTO.getNombre(), Strings.accion_santander) ? Strings.accion_visa_master : paymentMethodDTO.getNombre(), (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 131026);
            TextKt.m2803Text4IGK_g(paymentMethodDTO.getDescripcion(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_chevron_right(Res.drawable.INSTANCE), composer2, 0), (String) null, BackgroundKt.m552backgroundbw27NRU(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), RoundedCornerShapeKt.getCircleShape()), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer2, 3120, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m7297constructorimpl(1)), composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PaymentMethodItem$lambda$75;
                    PaymentMethodItem$lambda$75 = ItemsKt.PaymentMethodItem$lambda$75(DrawableResource.this, paymentMethodDTO, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PaymentMethodItem$lambda$75;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodItem$lambda$71$lambda$70(Function2 function2, PaymentMethodDTO paymentMethodDTO) {
        function2.invoke(Integer.valueOf(paymentMethodDTO.getIdFormaPago()), paymentMethodDTO.getNombre());
        return Unit.INSTANCE;
    }

    public static final void PointsTransactionItem(final PointsHistoryDTO pointsHistoryDTO, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int puntos;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(pointsHistoryDTO, "pointsHistoryDTO");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(2031236349);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(pointsHistoryDTO) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2031236349, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PointsTransactionItem (Items.kt:484)");
            }
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            boolean z = (i2 & 112) == 32;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PointsTransactionItem$lambda$77$lambda$76;
                        PointsTransactionItem$lambda$77$lambda$76 = ItemsKt.PointsTransactionItem$lambda$77$lambda$76(Function0.this);
                        return PointsTransactionItem$lambda$77$lambda$76;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1), Dp.m7297constructorimpl(8), Dp.m7297constructorimpl(16));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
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
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getESTRELLA(Res.drawable.INSTANCE), startRestartGroup, 0), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(30)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
            float f = 4;
            TextKt.m2803Text4IGK_g(Strings.lb_fecha, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3510, 0, 131056);
            TextKt.m2803Text4IGK_g(Util.INSTANCE.formatDate(pointsHistoryDTO.getFechaVencimiento()), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3504, 0, 131056);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
            if (Intrinsics.areEqual(pointsHistoryDTO.getNombreTipoMovimiento(), Strings.accion_asignacion)) {
                puntos = pointsHistoryDTO.getPuntos();
                sb = new StringBuilder(Marker.ANY_NON_NULL_MARKER);
            } else {
                puntos = pointsHistoryDTO.getPuntos();
                sb = new StringBuilder("-");
            }
            TextKt.m2803Text4IGK_g(sb.append(puntos).append(" puntos").toString(), (Modifier) null, Intrinsics.areEqual(pointsHistoryDTO.getNombreTipoMovimiento(), Strings.accion_asignacion) ? ColorsApp.INSTANCE.m8381getGreen0d7_KjU() : ColorsApp.INSTANCE.m8384getRed0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 199680, 0, 131026);
            composer2 = startRestartGroup;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_chevron_right(Res.drawable.INSTANCE), composer2, 0), (String) null, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer2, 3120, 4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PointsTransactionItem$lambda$79;
                    PointsTransactionItem$lambda$79 = ItemsKt.PointsTransactionItem$lambda$79(PointsHistoryDTO.this, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PointsTransactionItem$lambda$79;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsTransactionItem$lambda$77$lambda$76(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final BagState PurchaseItem$lambda$27(State<BagState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurchaseItem$lambda$40(List list, final PurchaseDTO purchaseDTO, final Function1 function1, final Function3 function3, BoxScope CardContainer, Composer composer, int i) {
        Composer composer2;
        String str;
        String str2;
        Object obj;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308525547, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PurchaseItem.<anonymous> (Items.kt:251)");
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
            float f = 0;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            float f2 = 8;
            TextKt.m2803Text4IGK_g(purchaseDTO.getFechaVenta(), PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            Util util = Util.INSTANCE;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean changed = composer.changed(function1) | composer.changed(purchaseDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PurchaseItem$lambda$40$lambda$39$lambda$31$lambda$30$lambda$29;
                        PurchaseItem$lambda$40$lambda$39$lambda$31$lambda$30$lambda$29 = ItemsKt.PurchaseItem$lambda$40$lambda$39$lambda$31$lambda$30$lambda$29(Function1.this, purchaseDTO);
                        return PurchaseItem$lambda$40$lambda$39$lambda$31$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            TextKt.m2803Text4IGK_g(Strings.accion_ver_detalle, PaddingKt.m1044padding3ABfNKs(util.onClick(companion2, null, (Function0) rememberedValue, composer, 3078, 1), Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7185getRighte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 130552);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (list.isEmpty()) {
                composer2 = composer;
                str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(299930861);
            } else {
                composer.startReplaceGroup(311204972);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion3);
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
                Updater.m3799setimpl(m3792constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                composer.startReplaceGroup(1726364456);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final PurchaseDetailDTO purchaseDetailDTO = (PurchaseDetailDTO) it.next();
                    boolean changed2 = composer.changed(function3) | composer.changed(purchaseDetailDTO);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PurchaseItem$lambda$40$lambda$39$lambda$35$lambda$34$lambda$33$lambda$32;
                                PurchaseItem$lambda$40$lambda$39$lambda$35$lambda$34$lambda$33$lambda$32 = ItemsKt.PurchaseItem$lambda$40$lambda$39$lambda$35$lambda$34$lambda$33$lambda$32(Function3.this, purchaseDetailDTO);
                                return PurchaseItem$lambda$40$lambda$39$lambda$35$lambda$34$lambda$33$lambda$32;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ProductItemKt.PurchaseDetailItemCart(purchaseDetailDTO, (Function0) rememberedValue2, composer, 0);
                    SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(1)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer, 6);
                }
                composer.endReplaceGroup();
                if (purchaseDTO.getCostoEnvio() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    composer.startReplaceGroup(1978059858);
                    str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    TextKt.m2803Text4IGK_g("Costo de envio:  " + Util.toPrecio$default(Util.INSTANCE, purchaseDTO.getCostoEnvio(), null, 1, null), PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(7), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 432, 0, 131064);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else {
                    str2 = "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp";
                    str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    composer2 = composer;
                    composer2.startReplaceGroup(1966366782);
                    composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
            String str3 = str;
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str4);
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
            Updater.m3799setimpl(m3792constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl4.getInserting() || !Intrinsics.areEqual(m3792constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                m3792constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                m3792constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3799setimpl(m3792constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Iterator<E> it2 = StatusOrder.getEntries().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((StatusOrder) obj).getValue() == purchaseDTO.getIdEstatus()) {
                    break;
                }
            }
            StatusOrder statusOrder = (StatusOrder) obj;
            if (statusOrder == null) {
                statusOrder = StatusOrder.INDEFINIDO;
            }
            StatusOrder statusOrder2 = statusOrder;
            Modifier m1047paddingqDBjuR0 = PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m1047paddingqDBjuR0);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str4);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl5 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl5.getInserting() || !Intrinsics.areEqual(m3792constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                m3792constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                m3792constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3799setimpl(m3792constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(Strings.lb_estatus, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 390, 0, 131066);
            TextKt.m2803Text4IGK_g(statusOrder2.getValueString(), (Modifier) null, statusOrder2.getColor(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2803Text4IGK_g("Total:  " + Util.toPrecio$default(Util.INSTANCE, purchaseDTO.getTotal(), null, 1, null), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7185getRighte0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744447, (DefaultConstructorMarker) null), composer, 432, 0, 65528);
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
}
