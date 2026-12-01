package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.FavoriteBorderKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.RadioButtonKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.text.input.KeyboardType;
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
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.enums.ColorsEnum;
import com.grupopakar.zapateriaspakarapp.enums.UserGender;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.CardListKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.PhoneFormat;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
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
import kotlinx.datetime.LocalDate;
import network.chaintech.kmp_date_time_picker.ui.datepicker.WheelDatePickerViewKt;
import network.chaintech.kmp_date_time_picker.utils.DateCommonUtilsKt;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a³\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2K\u0010\u0015\u001aG\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00010\u00162K\u0010\u001e\u001aG\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0016H\u0007¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"AccountScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateHome", "Lkotlin/Function0;", "navigateNews", "navigateFavorites", "navigateAddress", "navigateRefund", "navigateInvoicing", "navigateListProducts", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "idCollection", "", "view", "route", "navigateProduct", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "stateUser", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "stateNav", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "initialCS", "colorFav", "nameUser", "tokenFirebase", "initial", "expandedColor", "colorSelect", "passOld", "passNew", "passConfirm", "nombre", "apellidos", "telefono", "rfc", "correo", "genero", "cp", "dd", "mm", "aaaa", "showDatePicker"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccountScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$162(NavigationViewModel navigationViewModel, UserViewModel userViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, DataStoreManager dataStoreManager, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function3 function3, Function3 function32, int i, int i2, int i3, Composer composer, int i4) {
        AccountScreen(navigationViewModel, userViewModel, listProductViewModel, z, modifier, dataStoreManager, function0, function02, function03, function04, function05, function06, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel AccountScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel AccountScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccountScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, ListProductViewModel listProductViewModel, boolean z, Modifier modifier, final DataStoreManager dataUser, final Function0<Unit> navigateHome, final Function0<Unit> navigateNews, final Function0<Unit> navigateFavorites, final Function0<Unit> navigateAddress, final Function0<Unit> navigateRefund, final Function0<Unit> navigateInvoicing, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Composer composer2;
        final UserViewModel userViewModel2;
        final ListProductViewModel listProductViewModel2;
        final boolean z2;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        UserViewModel userViewModel3;
        ListProductViewModel listProductViewModel3;
        Modifier modifier3;
        UserViewModel userViewModel4;
        int i8;
        ListProductViewModel listProductViewModel4;
        boolean z3;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        final State collectAsState;
        Object rememberedValue;
        Object rememberedValue2;
        Object obj;
        final MutableState mutableState;
        Object rememberedValue3;
        int i9;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object rememberedValue4;
        final MutableState mutableState2;
        Object rememberedValue5;
        final MutableState mutableState3;
        Object rememberedValue6;
        final MutableState mutableState4;
        Object rememberedValue7;
        final MutableState mutableState5;
        Object rememberedValue8;
        final MutableState mutableState6;
        Object rememberedValue9;
        final MutableState mutableState7;
        Object rememberedValue10;
        final MutableState mutableState8;
        Object rememberedValue11;
        final MutableState mutableState9;
        Object rememberedValue12;
        final MutableState mutableState10;
        Object rememberedValue13;
        final MutableState mutableState11;
        Object rememberedValue14;
        final MutableState mutableState12;
        Object rememberedValue15;
        final MutableState mutableState13;
        Object rememberedValue16;
        Object rememberedValue17;
        Object rememberedValue18;
        boolean changed;
        Object rememberedValue19;
        boolean changedInstance;
        Object rememberedValue20;
        int i10;
        State state;
        final MutableState mutableState14;
        final MutableState mutableState15;
        final MutableState mutableState16;
        final ListProductViewModel listProductViewModel5;
        Composer composer3;
        boolean z4;
        boolean changed2;
        Object rememberedValue21;
        boolean changed3;
        Object rememberedValue22;
        boolean z5;
        Object rememberedValue23;
        final MutableState mutableState17;
        final MutableState mutableState18;
        final MutableState mutableState19;
        final MutableState mutableState20;
        State state2;
        ListProductViewModel listProductViewModel6;
        Composer composer4;
        int i11;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(navigateHome, "navigateHome");
        Intrinsics.checkNotNullParameter(navigateNews, "navigateNews");
        Intrinsics.checkNotNullParameter(navigateFavorites, "navigateFavorites");
        Intrinsics.checkNotNullParameter(navigateAddress, "navigateAddress");
        Intrinsics.checkNotNullParameter(navigateRefund, "navigateRefund");
        Intrinsics.checkNotNullParameter(navigateInvoicing, "navigateInvoicing");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(-1919507331);
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && startRestartGroup.changedInstance(userViewModel)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && startRestartGroup.changedInstance(listProductViewModel)) {
                i11 = 256;
                i4 |= i11;
            }
            i11 = 128;
            i4 |= i11;
        }
        int i12 = i3 & 8;
        if (i12 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= startRestartGroup.changed(modifier) ? 16384 : 8192;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= startRestartGroup.changedInstance(dataUser) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateHome) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateNews) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateFavorites) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i4 |= startRestartGroup.changedInstance(navigateAddress) ? 536870912 : 268435456;
                }
                if ((i2 & 6) == 0) {
                    i6 = i2 | (startRestartGroup.changedInstance(navigateRefund) ? 4 : 2);
                } else {
                    i6 = i2;
                }
                if ((i2 & 48) == 0) {
                    i6 |= startRestartGroup.changedInstance(navigateInvoicing) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i6 |= startRestartGroup.changedInstance(navigateListProducts) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i6 |= startRestartGroup.changedInstance(navigateProduct) ? 2048 : 1024;
                }
                i7 = i6;
                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 1171) != 1170, i4 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                        if ((i3 & 2) != 0) {
                            Object rememberedValue24 = startRestartGroup.rememberedValue();
                            if (rememberedValue24 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue24 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        UserViewModel AccountScreen$lambda$1$lambda$0;
                                        AccountScreen$lambda$1$lambda$0 = AccountScreenKt.AccountScreen$lambda$1$lambda$0((CreationExtras) obj2);
                                        return AccountScreen$lambda$1$lambda$0;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue24);
                            }
                            Function1 function1 = (Function1) rememberedValue24;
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
                                empty2 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                            } else {
                                empty2 = CreationExtras.Empty.INSTANCE;
                            }
                            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty2, startRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            userViewModel3 = (UserViewModel) viewModel;
                            i4 &= -113;
                        } else {
                            userViewModel3 = userViewModel;
                        }
                        if ((i3 & 4) != 0) {
                            Object rememberedValue25 = startRestartGroup.rememberedValue();
                            if (rememberedValue25 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue25 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda29
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        ListProductViewModel AccountScreen$lambda$3$lambda$2;
                                        AccountScreen$lambda$3$lambda$2 = AccountScreenKt.AccountScreen$lambda$3$lambda$2((CreationExtras) obj2);
                                        return AccountScreen$lambda$3$lambda$2;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue25);
                            }
                            Function1 function12 = (Function1) rememberedValue25;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                            ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                            if (current2 == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                            InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                            initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function12);
                            ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                            if (current2 instanceof HasDefaultViewModelProviderFactory) {
                                empty = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                            } else {
                                empty = CreationExtras.Empty.INSTANCE;
                            }
                            ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty, startRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            listProductViewModel3 = (ListProductViewModel) viewModel2;
                            i4 &= -897;
                        } else {
                            listProductViewModel3 = listProductViewModel;
                        }
                        boolean z6 = i12 != 0 ? true : z;
                        if (i5 == 0) {
                            modifier3 = modifier;
                            userViewModel4 = userViewModel3;
                            i8 = i4;
                            listProductViewModel4 = listProductViewModel3;
                            z3 = z6;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1919507331, i8, i7, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen (AccountScreen.kt:112)");
                            }
                            collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                            State collectAsState2 = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, startRestartGroup, 0, 1);
                            State collectAsState3 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
                            final State collectAsState4 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getINICIAL(), ""), "", null, startRestartGroup, 48, 2);
                            final State collectAsState5 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getCOLOR_FAV(), ""), "", null, startRestartGroup, 48, 2);
                            final State collectAsState6 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getNOMBRE_USUARIO(), ""), "", null, startRestartGroup, 48, 2);
                            State collectAsState7 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), ""), "", null, startRestartGroup, 48, 2);
                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localContext);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Context context = (Context) consume;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                obj = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                                startRestartGroup.updateRememberedValue(obj);
                            } else {
                                obj = rememberedValue2;
                            }
                            mutableState = (MutableState) obj;
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                                i9 = 2;
                                snapshotMutationPolicy = null;
                                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            } else {
                                i9 = 2;
                                snapshotMutationPolicy = null;
                            }
                            final MutableState mutableState21 = (MutableState) rememberedValue3;
                            rememberedValue4 = startRestartGroup.rememberedValue();
                            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            }
                            mutableState2 = (MutableState) rememberedValue4;
                            final List<Pair<String, String>> colorsValid = ColorsEnum.INSTANCE.getColorsValid();
                            rememberedValue5 = startRestartGroup.rememberedValue();
                            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue5);
                            }
                            mutableState3 = (MutableState) rememberedValue5;
                            rememberedValue6 = startRestartGroup.rememberedValue();
                            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue6);
                            }
                            mutableState4 = (MutableState) rememberedValue6;
                            rememberedValue7 = startRestartGroup.rememberedValue();
                            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue7);
                            }
                            mutableState5 = (MutableState) rememberedValue7;
                            rememberedValue8 = startRestartGroup.rememberedValue();
                            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue8);
                            }
                            mutableState6 = (MutableState) rememberedValue8;
                            rememberedValue9 = startRestartGroup.rememberedValue();
                            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue9);
                            }
                            mutableState7 = (MutableState) rememberedValue9;
                            rememberedValue10 = startRestartGroup.rememberedValue();
                            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue10);
                            }
                            mutableState8 = (MutableState) rememberedValue10;
                            rememberedValue11 = startRestartGroup.rememberedValue();
                            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue11);
                            }
                            mutableState9 = (MutableState) rememberedValue11;
                            rememberedValue12 = startRestartGroup.rememberedValue();
                            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue12);
                            }
                            mutableState10 = (MutableState) rememberedValue12;
                            rememberedValue13 = startRestartGroup.rememberedValue();
                            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue13);
                            }
                            mutableState11 = (MutableState) rememberedValue13;
                            rememberedValue14 = startRestartGroup.rememberedValue();
                            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue14);
                            }
                            mutableState12 = (MutableState) rememberedValue14;
                            rememberedValue15 = startRestartGroup.rememberedValue();
                            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue15);
                            }
                            mutableState13 = (MutableState) rememberedValue15;
                            rememberedValue16 = startRestartGroup.rememberedValue();
                            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue16);
                            }
                            MutableState mutableState22 = (MutableState) rememberedValue16;
                            rememberedValue17 = startRestartGroup.rememberedValue();
                            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue17);
                            }
                            MutableState mutableState23 = (MutableState) rememberedValue17;
                            rememberedValue18 = startRestartGroup.rememberedValue();
                            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, i9, snapshotMutationPolicy);
                                startRestartGroup.updateRememberedValue(rememberedValue18);
                            }
                            MutableState mutableState24 = (MutableState) rememberedValue18;
                            List<ProductDTO> productsPreferences = AccountScreen$lambda$4(collectAsState).getProductsPreferences();
                            changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4);
                            rememberedValue19 = startRestartGroup.rememberedValue();
                            if (!changed || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue19 = (Function2) new AccountScreenKt$AccountScreen$3$1(listProductViewModel4, collectAsState, null);
                                startRestartGroup.updateRememberedValue(rememberedValue19);
                            }
                            EffectsKt.LaunchedEffect(productsPreferences, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue19, startRestartGroup, 0);
                            Unit unit = Unit.INSTANCE;
                            changedInstance = startRestartGroup.changedInstance(dataUser);
                            rememberedValue20 = startRestartGroup.rememberedValue();
                            if (!changedInstance || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue20 = (Function2) new AccountScreenKt$AccountScreen$4$1(dataUser, mutableState, mutableState2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue20);
                            }
                            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue20, startRestartGroup, 6);
                            if (!AccountScreen$lambda$4(collectAsState).getLogout()) {
                                startRestartGroup.startReplaceGroup(-845643079);
                                ComponentsKt.ProgressBar(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null), Strings.lb_cerrando_sesion, 60, startRestartGroup, 438, 0);
                                boolean changedInstance2 = startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changed(collectAsState7) | startRestartGroup.changedInstance(dataUser) | startRestartGroup.changedInstance(context) | ((3670016 & i8) == 1048576);
                                Object rememberedValue26 = startRestartGroup.rememberedValue();
                                if (changedInstance2 || rememberedValue26 == Composer.INSTANCE.getEmpty()) {
                                    state2 = collectAsState2;
                                    i10 = i8;
                                    listProductViewModel6 = listProductViewModel4;
                                    rememberedValue26 = (Function2) new AccountScreenKt$AccountScreen$5$1(listProductViewModel4, dataUser, context, navigateHome, collectAsState7, null);
                                    composer4 = startRestartGroup;
                                    composer4.updateRememberedValue(rememberedValue26);
                                } else {
                                    state2 = collectAsState2;
                                    i10 = i8;
                                    listProductViewModel6 = listProductViewModel4;
                                    composer4 = startRestartGroup;
                                }
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, (Function2) rememberedValue26, 3, null);
                                composer4.endReplaceGroup();
                                state = state2;
                                mutableState14 = mutableState24;
                                mutableState15 = mutableState23;
                                listProductViewModel5 = listProductViewModel6;
                                mutableState16 = mutableState22;
                                z4 = true;
                                composer3 = composer4;
                            } else {
                                i10 = i8;
                                final ListProductViewModel listProductViewModel7 = listProductViewModel4;
                                startRestartGroup.startReplaceGroup(-844095311);
                                boolean changedInstance3 = startRestartGroup.changedInstance(listProductViewModel7);
                                Object rememberedValue27 = startRestartGroup.rememberedValue();
                                if (changedInstance3 || rememberedValue27 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue27 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda30
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit AccountScreen$lambda$66$lambda$65;
                                            AccountScreen$lambda$66$lambda$65 = AccountScreenKt.AccountScreen$lambda$66$lambda$65(ListProductViewModel.this);
                                            return AccountScreen$lambda$66$lambda$65;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue27);
                                }
                                final UserViewModel userViewModel5 = userViewModel4;
                                state = collectAsState2;
                                mutableState14 = mutableState24;
                                mutableState15 = mutableState23;
                                mutableState16 = mutableState22;
                                listProductViewModel5 = listProductViewModel7;
                                Function3 function3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Unit AccountScreen$lambda$152;
                                        AccountScreen$lambda$152 = AccountScreenKt.AccountScreen$lambda$152(NavigationViewModel.this, userViewModel5, dataUser, navigateAddress, navigateRefund, navigateInvoicing, colorsValid, collectAsState4, collectAsState5, mutableState2, mutableState, mutableState21, collectAsState6, coroutineScope, listProductViewModel5, navigateNews, navigateFavorites, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState11, mutableState13, mutableState16, mutableState15, mutableState8, mutableState9, mutableState10, mutableState12, mutableState14, collectAsState, navigateListProducts, navigateProduct, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                        return AccountScreen$lambda$152;
                                    }
                                };
                                composer3 = startRestartGroup;
                                z4 = true;
                                ScreenContainerKt.ScreenContainer(modifier3, z3, false, (Function0) rememberedValue27, ComposableLambdaKt.rememberComposableLambda(-942535593, true, function3, composer3, 54), composer3, ((i10 >> 12) & 14) | 24576 | ((i10 >> 6) & 112), 4);
                                composer3.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            Boolean valueOf = Boolean.valueOf(AccountScreen$lambda$6(collectAsState3).getShowDialog());
                            State state3 = state;
                            changed2 = composer3.changed(collectAsState3) | composer3.changed(state3);
                            rememberedValue21 = composer3.rememberedValue();
                            if (!changed2 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue21 = (Function2) new AccountScreenKt$AccountScreen$8$1(collectAsState3, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState16, mutableState15, mutableState14, state3, null);
                                composer3.updateRememberedValue(rememberedValue21);
                            }
                            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue21, composer3, 0);
                            UserGeneralDTO userGeneral = AccountScreen$lambda$5(state3).getUserGeneral();
                            changed3 = composer3.changed(state3);
                            rememberedValue22 = composer3.rememberedValue();
                            if (!changed3 || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue22 = (Function2) new AccountScreenKt$AccountScreen$9$1(state3, mutableState6, mutableState7, mutableState13, mutableState16, mutableState15, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, null);
                                composer3.updateRememberedValue(rememberedValue22);
                            }
                            EffectsKt.LaunchedEffect(userGeneral, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue22, composer3, 0);
                            String successDeleteUser = AccountScreen$lambda$5(state3).getSuccessDeleteUser();
                            boolean changed4 = composer3.changed(state3) | composer3.changedInstance(navigationViewModel) | composer3.changedInstance(dataUser);
                            if ((i10 & 3670016) != 1048576) {
                                z4 = false;
                            }
                            z5 = changed4 | z4;
                            rememberedValue23 = composer3.rememberedValue();
                            if (!z5 || rememberedValue23 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue23 = (Function2) new AccountScreenKt$AccountScreen$10$1(navigationViewModel, dataUser, navigateHome, state3, null);
                                composer3.updateRememberedValue(rememberedValue23);
                            }
                            EffectsKt.LaunchedEffect(successDeleteUser, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue23, composer3, 0);
                            if (AccountScreen$lambda$60(mutableState14)) {
                                composer2 = composer3;
                                composer2.startReplaceGroup(-853298715);
                            } else {
                                composer3.startReplaceGroup(-821526226);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                boolean AccountScreen$lambda$60 = AccountScreen$lambda$60(mutableState14);
                                LocalDate now = DateCommonUtilsKt.now(LocalDate.INSTANCE);
                                LocalDate MIN = DateCommonUtilsKt.MIN(LocalDate.INSTANCE);
                                LocalDate MAX = DateCommonUtilsKt.MAX(LocalDate.INSTANCE);
                                float m7297constructorimpl = Dp.m7297constructorimpl(300);
                                Object rememberedValue28 = composer3.rememberedValue();
                                if (rememberedValue28 == Composer.INSTANCE.getEmpty()) {
                                    mutableState17 = mutableState14;
                                    mutableState18 = mutableState16;
                                    mutableState19 = mutableState13;
                                    mutableState20 = mutableState15;
                                    rememberedValue28 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda32
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            Unit AccountScreen$lambda$157$lambda$156;
                                            AccountScreen$lambda$157$lambda$156 = AccountScreenKt.AccountScreen$lambda$157$lambda$156(MutableState.this, mutableState18, mutableState20, mutableState17, (LocalDate) obj2);
                                            return AccountScreen$lambda$157$lambda$156;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue28);
                                } else {
                                    mutableState17 = mutableState14;
                                    mutableState18 = mutableState16;
                                    mutableState19 = mutableState13;
                                    mutableState20 = mutableState15;
                                }
                                Function1 function13 = (Function1) rememberedValue28;
                                Object rememberedValue29 = composer3.rememberedValue();
                                if (rememberedValue29 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue29 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda34
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            Unit AccountScreen$lambda$159$lambda$158;
                                            AccountScreen$lambda$159$lambda$158 = AccountScreenKt.AccountScreen$lambda$159$lambda$158(MutableState.this, mutableState18, mutableState20, mutableState17, (LocalDate) obj2);
                                            return AccountScreen$lambda$159$lambda$158;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue29);
                                }
                                Function1 function14 = (Function1) rememberedValue29;
                                Object rememberedValue30 = composer3.rememberedValue();
                                if (rememberedValue30 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue30 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda35
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit AccountScreen$lambda$161$lambda$160;
                                            AccountScreen$lambda$161$lambda$160 = AccountScreenKt.AccountScreen$lambda$161$lambda$160(MutableState.this);
                                            return AccountScreen$lambda$161$lambda$160;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue30);
                                }
                                composer2 = composer3;
                                WheelDatePickerViewKt.m10530WheelDatePickerViewe01axfE(companion, AccountScreen$lambda$60, Strings.titulo_select_fecha_nac, Strings.accion_aceptar, null, null, now, MIN, MAX, null, m7297constructorimpl, 0, false, false, null, 0L, false, 0L, null, null, null, null, function13, function14, (Function0) rememberedValue30, composer2, 3462, 6, 28032, 4192816);
                            }
                            composer2.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            userViewModel2 = userViewModel4;
                            z2 = z3;
                            modifier2 = modifier3;
                            listProductViewModel2 = listProductViewModel5;
                        } else {
                            userViewModel4 = userViewModel3;
                            listProductViewModel4 = listProductViewModel3;
                            z3 = z6;
                            modifier3 = Modifier.INSTANCE;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        userViewModel4 = userViewModel;
                        listProductViewModel4 = listProductViewModel;
                        z3 = z;
                        modifier3 = modifier;
                    }
                    i8 = i4;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    collectAsState = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, 0, 1);
                    State collectAsState22 = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, startRestartGroup, 0, 1);
                    State collectAsState32 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
                    final State collectAsState42 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getINICIAL(), ""), "", null, startRestartGroup, 48, 2);
                    final State collectAsState52 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getCOLOR_FAV(), ""), "", null, startRestartGroup, 48, 2);
                    final State collectAsState62 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getNOMBRE_USUARIO(), ""), "", null, startRestartGroup, 48, 2);
                    State collectAsState72 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), ""), "", null, startRestartGroup, 48, 2);
                    ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Context context2 = (Context) consume2;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    final CoroutineScope coroutineScope2 = (CoroutineScope) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState = (MutableState) obj;
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 != Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState212 = (MutableState) rememberedValue3;
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState2 = (MutableState) rememberedValue4;
                    final List colorsValid2 = ColorsEnum.INSTANCE.getColorsValid();
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState3 = (MutableState) rememberedValue5;
                    rememberedValue6 = startRestartGroup.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState4 = (MutableState) rememberedValue6;
                    rememberedValue7 = startRestartGroup.rememberedValue();
                    if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState5 = (MutableState) rememberedValue7;
                    rememberedValue8 = startRestartGroup.rememberedValue();
                    if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState6 = (MutableState) rememberedValue8;
                    rememberedValue9 = startRestartGroup.rememberedValue();
                    if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState7 = (MutableState) rememberedValue9;
                    rememberedValue10 = startRestartGroup.rememberedValue();
                    if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState8 = (MutableState) rememberedValue10;
                    rememberedValue11 = startRestartGroup.rememberedValue();
                    if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState9 = (MutableState) rememberedValue11;
                    rememberedValue12 = startRestartGroup.rememberedValue();
                    if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState10 = (MutableState) rememberedValue12;
                    rememberedValue13 = startRestartGroup.rememberedValue();
                    if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState11 = (MutableState) rememberedValue13;
                    rememberedValue14 = startRestartGroup.rememberedValue();
                    if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState12 = (MutableState) rememberedValue14;
                    rememberedValue15 = startRestartGroup.rememberedValue();
                    if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState13 = (MutableState) rememberedValue15;
                    rememberedValue16 = startRestartGroup.rememberedValue();
                    if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    }
                    MutableState mutableState222 = (MutableState) rememberedValue16;
                    rememberedValue17 = startRestartGroup.rememberedValue();
                    if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    }
                    MutableState mutableState232 = (MutableState) rememberedValue17;
                    rememberedValue18 = startRestartGroup.rememberedValue();
                    if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    }
                    MutableState mutableState242 = (MutableState) rememberedValue18;
                    List<ProductDTO> productsPreferences2 = AccountScreen$lambda$4(collectAsState).getProductsPreferences();
                    changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4);
                    rememberedValue19 = startRestartGroup.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue19 = (Function2) new AccountScreenKt$AccountScreen$3$1(listProductViewModel4, collectAsState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue19);
                    EffectsKt.LaunchedEffect(productsPreferences2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue19, startRestartGroup, 0);
                    Unit unit3 = Unit.INSTANCE;
                    changedInstance = startRestartGroup.changedInstance(dataUser);
                    rememberedValue20 = startRestartGroup.rememberedValue();
                    if (!changedInstance) {
                    }
                    rememberedValue20 = (Function2) new AccountScreenKt$AccountScreen$4$1(dataUser, mutableState, mutableState2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue20);
                    EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue20, startRestartGroup, 6);
                    if (!AccountScreen$lambda$4(collectAsState).getLogout()) {
                    }
                    Boolean valueOf2 = Boolean.valueOf(AccountScreen$lambda$6(collectAsState32).getShowDialog());
                    State state32 = state;
                    changed2 = composer3.changed(collectAsState32) | composer3.changed(state32);
                    rememberedValue21 = composer3.rememberedValue();
                    if (!changed2) {
                    }
                    rememberedValue21 = (Function2) new AccountScreenKt$AccountScreen$8$1(collectAsState32, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState16, mutableState15, mutableState14, state32, null);
                    composer3.updateRememberedValue(rememberedValue21);
                    EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue21, composer3, 0);
                    UserGeneralDTO userGeneral2 = AccountScreen$lambda$5(state32).getUserGeneral();
                    changed3 = composer3.changed(state32);
                    rememberedValue22 = composer3.rememberedValue();
                    if (!changed3) {
                    }
                    rememberedValue22 = (Function2) new AccountScreenKt$AccountScreen$9$1(state32, mutableState6, mutableState7, mutableState13, mutableState16, mutableState15, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, null);
                    composer3.updateRememberedValue(rememberedValue22);
                    EffectsKt.LaunchedEffect(userGeneral2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue22, composer3, 0);
                    String successDeleteUser2 = AccountScreen$lambda$5(state32).getSuccessDeleteUser();
                    boolean changed42 = composer3.changed(state32) | composer3.changedInstance(navigationViewModel) | composer3.changedInstance(dataUser);
                    if ((i10 & 3670016) != 1048576) {
                    }
                    z5 = changed42 | z4;
                    rememberedValue23 = composer3.rememberedValue();
                    if (!z5) {
                    }
                    rememberedValue23 = (Function2) new AccountScreenKt$AccountScreen$10$1(navigationViewModel, dataUser, navigateHome, state32, null);
                    composer3.updateRememberedValue(rememberedValue23);
                    EffectsKt.LaunchedEffect(successDeleteUser2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue23, composer3, 0);
                    if (AccountScreen$lambda$60(mutableState14)) {
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    userViewModel2 = userViewModel4;
                    z2 = z3;
                    modifier2 = modifier3;
                    listProductViewModel2 = listProductViewModel5;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    userViewModel2 = userViewModel;
                    listProductViewModel2 = listProductViewModel;
                    z2 = z;
                    modifier2 = modifier;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit AccountScreen$lambda$162;
                            AccountScreen$lambda$162 = AccountScreenKt.AccountScreen$lambda$162(NavigationViewModel.this, userViewModel2, listProductViewModel2, z2, modifier2, dataUser, navigateHome, navigateNews, navigateFavorites, navigateAddress, navigateRefund, navigateInvoicing, navigateListProducts, navigateProduct, i, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                            return AccountScreen$lambda$162;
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
            if ((i2 & 6) == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            i7 = i6;
            if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 1171) != 1170, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i5 = i3 & 16;
        if (i5 == 0) {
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
        if ((i2 & 6) == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        i7 = i6;
        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 1171) != 1170, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final String AccountScreen$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AccountScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AccountScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AccountScreen$lambda$18(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$21(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$24(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$33(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$36(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$39(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$42(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$45(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$48(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$51(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$54(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountScreen$lambda$57(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AccountScreen$lambda$60(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountScreen$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$66$lambda$65(ListProductViewModel listProductViewModel) {
        listProductViewModel.getProductsPreferences(UserModel.INSTANCE.getIdUser(), 5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final Function0 function0, final Function0 function02, final Function0 function03, final List list, State state, State state2, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, State state3, final CoroutineScope coroutineScope, final ListProductViewModel listProductViewModel, final Function0 function04, final Function0 function05, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableState mutableState16, final MutableState mutableState17, final State state4, final Function3 function3, final Function3 function32, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Composer composer2;
        String str;
        Composer composer3;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-942535593, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous> (AccountScreen.kt:186)");
            }
            float f = 110;
            Modifier m1091size3ABfNKs = SizeKt.m1091size3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1091size3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Modifier fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null), 0.0f, 1, null), 0.5f);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxHeight);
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
            Updater.m3799setimpl(m3792constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, fillMaxHeight$default);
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
            Modifier align = boxScopeInstance.align(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), Dp.m7297constructorimpl(16)), Alignment.INSTANCE.getCenter());
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, align);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl5 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl5, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl5.getInserting() || !Intrinsics.areEqual(m3792constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                m3792constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                m3792constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3799setimpl(m3792constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            String AccountScreen$lambda$7 = AccountScreen$lambda$7(state);
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(42), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null);
            int m7181getCentere0LSkKk = TextAlign.INSTANCE.m7181getCentere0LSkKk();
            Modifier clip = ClipKt.clip(SizeKt.fillMaxSize$default(boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape());
            Util util = Util.INSTANCE;
            String AccountScreen$lambda$8 = AccountScreen$lambda$8(state2);
            if (AccountScreen$lambda$8.length() == 0) {
                AccountScreen$lambda$8 = "#FFFFFF";
            }
            Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(clip, util.m8591hexToColorvNxB06k(AccountScreen$lambda$8), RoundedCornerShapeKt.getCircleShape());
            float f2 = 8;
            TextKt.m2803Text4IGK_g(AccountScreen$lambda$7, PaddingKt.m1044padding3ABfNKs(m552backgroundbw27NRU, Dp.m7297constructorimpl(f2)), m8385getWhite0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(m7181getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 384, 1572864, 65016);
            Painter painterResource = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_edit(Res.drawable.INSTANCE), composer, 0);
            Modifier m552backgroundbw27NRU2 = BackgroundKt.m552backgroundbw27NRU(ClipKt.clip(boxScopeInstance4.align(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(24)), Alignment.INSTANCE.getBottomEnd()), RoundedCornerShapeKt.getCircleShape()), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changedInstance(userViewModel) | composer.changedInstance(dataStoreManager) | composer.changedInstance(list);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                i2 = 16;
                composer2 = composer;
                str = "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo";
                Function0 function06 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82;
                        AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82(NavigationViewModel.this, userViewModel, dataStoreManager, mutableState, mutableState2, mutableState3, list);
                        return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82;
                    }
                };
                composer2.updateRememberedValue(function06);
                rememberedValue = function06;
            } else {
                i2 = 16;
                composer2 = composer;
                str = "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo";
            }
            IconKt.m2259Iconww6aTOc(painterResource, (String) null, PaddingKt.m1044padding3ABfNKs(ClickableKt.m587clickableXHw0xAI$default(m552backgroundbw27NRU2, false, null, null, (Function0) rememberedValue, 7, null), Dp.m7297constructorimpl(2)), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), composer, 3120, 0);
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
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, str);
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl6 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl6, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl6.getInserting() || !Intrinsics.areEqual(m3792constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                m3792constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                m3792constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            Updater.m3799setimpl(m3792constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(AccountScreen$lambda$9(state3), columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(i2), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), composer, 384, 1572864, 65528);
            TextKt.m2803Text4IGK_g(UserModel.INSTANCE.getUserEmail(), columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 384, 1572864, 65528);
            TextKt.m2803Text4IGK_g("Usuario:  " + UserModel.INSTANCE.getIdUser(), columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 384, 1572864, 65528);
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl7 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl7, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl7.getInserting() || !Intrinsics.areEqual(m3792constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                m3792constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                m3792constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            Updater.m3799setimpl(m3792constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean changedInstance2 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(listProductViewModel) | composer2.changedInstance(navigationViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$87$lambda$86;
                        AccountScreen$lambda$152$lambda$93$lambda$92$lambda$87$lambda$86 = AccountScreenKt.AccountScreen$lambda$152$lambda$93$lambda$92$lambda$87$lambda$86(CoroutineScope.this, listProductViewModel, navigationViewModel);
                        return AccountScreen$lambda$152$lambda$93$lambda$92$lambda$87$lambda$86;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.NavigateButton(weight$default, (Function0<Unit>) rememberedValue2, Drawable0_commonMainKt.getIcon_logout(Res.drawable.INSTANCE), Strings.accion_cerrar_sesion, composer, 3072);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean changed = composer2.changed(function04);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$89$lambda$88;
                        AccountScreen$lambda$152$lambda$93$lambda$92$lambda$89$lambda$88 = AccountScreenKt.AccountScreen$lambda$152$lambda$93$lambda$92$lambda$89$lambda$88(Function0.this);
                        return AccountScreen$lambda$152$lambda$93$lambda$92$lambda$89$lambda$88;
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.NavigateButton(weight$default2, (Function0<Unit>) rememberedValue3, Drawable0_commonMainKt.getIcon_new(Res.drawable.INSTANCE), Strings.accion_novedades, composer, 3072);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean changed2 = composer2.changed(function05);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$91$lambda$90;
                        AccountScreen$lambda$152$lambda$93$lambda$92$lambda$91$lambda$90 = AccountScreenKt.AccountScreen$lambda$152$lambda$93$lambda$92$lambda$91$lambda$90(Function0.this);
                        return AccountScreen$lambda$152$lambda$93$lambda$92$lambda$91$lambda$90;
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ComponentsKt.NavigateButton(weight$default3, (Function0<Unit>) rememberedValue4, FavoriteBorderKt.getFavoriteBorder(Icons.INSTANCE.getDefault()), Strings.accion_favoritos, composer, 3072);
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
            long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_password = Drawable0_commonMainKt.getIcon_password(Res.drawable.INSTANCE);
            boolean changedInstance3 = composer2.changedInstance(navigationViewModel) | composer2.changedInstance(userViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$103$lambda$102;
                        AccountScreen$lambda$152$lambda$103$lambda$102 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102(NavigationViewModel.this, userViewModel, mutableState4, mutableState5, mutableState6);
                        return AccountScreen$lambda$152$lambda$103$lambda$102;
                    }
                };
                composer2.updateRememberedValue(rememberedValue5);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU, m8385getWhite0d7_KjU2, icon_password, "Cambiar Contraseña", Strings.desc_cambia_password, (Function0<Unit>) rememberedValue5, composer, 27702, 0);
            long m8380getGray30d7_KjU2 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU3 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            ImageVector edit = EditKt.getEdit(Icons.INSTANCE.getDefault());
            boolean changedInstance4 = composer2.changedInstance(userViewModel) | composer2.changedInstance(navigationViewModel) | composer2.changedInstance(dataStoreManager);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                composer3 = composer2;
                Function0 function07 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134;
                        AccountScreen$lambda$152$lambda$135$lambda$134 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134(UserViewModel.this, navigationViewModel, dataStoreManager, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, mutableState17);
                        return AccountScreen$lambda$152$lambda$135$lambda$134;
                    }
                };
                composer3.updateRememberedValue(function07);
                rememberedValue6 = function07;
            } else {
                composer3 = composer2;
            }
            ItemsKt.m8462OptionItem1Kfb2uI(m8380getGray30d7_KjU2, m8385getWhite0d7_KjU3, edit, Strings.accion_datos_personales, Strings.desc_datos_personales, (Function0<Unit>) rememberedValue6, composer, 27702, 0);
            long m8380getGray30d7_KjU3 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU4 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
            boolean changed3 = composer3.changed(function0);
            Object rememberedValue7 = composer.rememberedValue();
            if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$137$lambda$136;
                        AccountScreen$lambda$152$lambda$137$lambda$136 = AccountScreenKt.AccountScreen$lambda$152$lambda$137$lambda$136(Function0.this);
                        return AccountScreen$lambda$152$lambda$137$lambda$136;
                    }
                };
                composer3.updateRememberedValue(rememberedValue7);
            }
            ItemsKt.m8462OptionItem1Kfb2uI(m8380getGray30d7_KjU3, m8385getWhite0d7_KjU4, locationOn, Strings.accion_direcciones, Strings.desc_direcciones, (Function0<Unit>) rememberedValue7, composer, 27702, 0);
            long m8380getGray30d7_KjU4 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU5 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_send_mail = Drawable0_commonMainKt.getIcon_send_mail(Res.drawable.INSTANCE);
            Composer composer4 = composer3;
            boolean changed4 = composer4.changed(function02);
            Object rememberedValue8 = composer.rememberedValue();
            if (changed4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$139$lambda$138;
                        AccountScreen$lambda$152$lambda$139$lambda$138 = AccountScreenKt.AccountScreen$lambda$152$lambda$139$lambda$138(Function0.this);
                        return AccountScreen$lambda$152$lambda$139$lambda$138;
                    }
                };
                composer4.updateRememberedValue(rememberedValue8);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU4, m8385getWhite0d7_KjU5, icon_send_mail, Strings.accion_devoluciones, Strings.desc_devoluciones, (Function0<Unit>) rememberedValue8, composer, 27702, 0);
            long m8380getGray30d7_KjU5 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU6 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_send_mail2 = Drawable0_commonMainKt.getIcon_send_mail(Res.drawable.INSTANCE);
            boolean changed5 = composer4.changed(function03);
            Object rememberedValue9 = composer.rememberedValue();
            if (changed5 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$141$lambda$140;
                        AccountScreen$lambda$152$lambda$141$lambda$140 = AccountScreenKt.AccountScreen$lambda$152$lambda$141$lambda$140(Function0.this);
                        return AccountScreen$lambda$152$lambda$141$lambda$140;
                    }
                };
                composer4.updateRememberedValue(rememberedValue9);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU5, m8385getWhite0d7_KjU6, icon_send_mail2, Strings.accion_factura_compra, Strings.desc_factura_compra, (Function0<Unit>) rememberedValue9, composer, 27702, 0);
            long m8380getGray30d7_KjU6 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU7 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            ImageVector delete = DeleteKt.getDelete(Icons.INSTANCE.getDefault());
            boolean changedInstance5 = composer4.changedInstance(navigationViewModel) | composer4.changedInstance(userViewModel);
            Object rememberedValue10 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$144$lambda$143;
                        AccountScreen$lambda$152$lambda$144$lambda$143 = AccountScreenKt.AccountScreen$lambda$152$lambda$144$lambda$143(NavigationViewModel.this, userViewModel);
                        return AccountScreen$lambda$152$lambda$144$lambda$143;
                    }
                };
                composer4.updateRememberedValue(rememberedValue10);
            }
            ItemsKt.m8462OptionItem1Kfb2uI(m8380getGray30d7_KjU6, m8385getWhite0d7_KjU7, delete, "Eliminar cuenta", Strings.desc_elimina_cuenta, (Function0<Unit>) rememberedValue10, composer, 27702, 0);
            if (AccountScreen$lambda$4(state4).getProductsPreferences() == null) {
                composer4.startReplaceGroup(1409563883);
            } else {
                composer4.startReplaceGroup(1438252988);
                ComponentsKt.m8434CardContainercf5BqRc(null, null, 0L, ComposableLambdaKt.rememberComposableLambda(602360592, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit AccountScreen$lambda$152$lambda$151;
                        AccountScreen$lambda$152$lambda$151 = AccountScreenKt.AccountScreen$lambda$152$lambda$151(ListProductViewModel.this, navigationViewModel, function3, function32, state4, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return AccountScreen$lambda$152$lambda$151;
                    }
                }, composer4, 54), composer, 3072, 7);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final DataStoreManager dataStoreManager, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final List list) {
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_editar_perfil, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$71;
                AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$71 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$71(UserViewModel.this, navigationViewModel, dataStoreManager, mutableState, mutableState2);
                return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$71;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(-594958554, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81;
                AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81(MutableState.this, mutableState3, list, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$71(UserViewModel userViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState mutableState, MutableState mutableState2) {
        userViewModel.setColorFavorite(navigationViewModel, dataStoreManager, UserModel.INSTANCE.getIdUser(), AccountScreen$lambda$18(mutableState), AccountScreen$lambda$12(mutableState2), true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81(final MutableState mutableState, final MutableState mutableState2, final List list, final MutableState mutableState3, Composer composer, int i) {
        Composer composer2;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-594958554, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountScreen.kt:229)");
            }
            String AccountScreen$lambda$12 = AccountScreen$lambda$12(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$73$lambda$72;
                        AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$73$lambda$72 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$73$lambda$72(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$73$lambda$72;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$12, (Function1) rememberedValue, Strings.lb_ingresa_inicial, null, KeyboardType.INSTANCE.m7001getTextPjHm6EE(), false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1, true, 0, null, null, composer, 200064, 3504, 116689);
            boolean AccountScreen$lambda$15 = AccountScreen$lambda$15(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$75$lambda$74;
                        AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$75$lambda$74 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$75$lambda$74(MutableState.this);
                        return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$75$lambda$74;
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(rememberedValue2);
            } else {
                composer2 = composer;
            }
            ComponentsKt.SectionDesplegable(AccountScreen$lambda$15, Strings.lb_elige_color, (Function0) rememberedValue2, composer2, 432);
            if (!AccountScreen$lambda$15(mutableState2)) {
                composer2.startReplaceGroup(908605244);
            } else {
                composer2.startReplaceGroup(920798629);
                float f = 4;
                FlowLayoutKt.FlowRow(PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f)), Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f)), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1770007130, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80;
                        AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80(list, mutableState3, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80;
                    }
                }, composer2, 54), composer, 1573302, 56);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$73$lambda$72(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$75$lambda$74(MutableState mutableState) {
        AccountScreen$lambda$16(mutableState, !AccountScreen$lambda$15(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80(List list, final MutableState mutableState, FlowRowScope FlowRow, Composer composer, int i) {
        long m8385getWhite0d7_KjU;
        long m8373getBlackPrimary0d7_KjU;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        boolean z = 0;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1770007130, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountScreen.kt:254)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                boolean areEqual = Intrinsics.areEqual(str, AccountScreen$lambda$18(mutableState));
                Util util = Util.INSTANCE;
                float f = 4;
                float f2 = 8;
                Modifier clip = ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(SizeKt.m1098widthInVpY3zN4$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, z, 3, null), Dp.m7297constructorimpl(MenuKt.InTransitionDuration), 0.0f, 2, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)));
                boolean changed = composer2.changed(str);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$77$lambda$76;
                            AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$77$lambda$76 = AccountScreenKt.AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$77$lambda$76(str, mutableState);
                            return AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$77$lambda$76;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                Modifier onClick = util.onClick(clip, null, (Function0) rememberedValue, composer, 3072, 1);
                if (areEqual) {
                    m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                } else {
                    m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                }
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(onClick, m8385getWhite0d7_KjU, null, 2, null), Dp.m7297constructorimpl(f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, z);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(30)), Util.INSTANCE.m8591hexToColorvNxB06k(str), null, 2, null), composer2, z);
                SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), composer2, 6);
                Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
                if (areEqual) {
                    m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                } else {
                    m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                }
                TextKt.m2803Text4IGK_g(str2, m1044padding3ABfNKs2, m8373getBlackPrimary0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                z = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$85$lambda$84$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$77$lambda$76(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$87$lambda$86(CoroutineScope coroutineScope, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AccountScreenKt$AccountScreen$7$2$1$1$1$1(listProductViewModel, navigationViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$89$lambda$88(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$93$lambda$92$lambda$91$lambda$90(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3) {
        NavigationViewModel.showDialog$default(navigationViewModel, "Cambiar Contraseña", false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$94;
                AccountScreen$lambda$152$lambda$103$lambda$102$lambda$94 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102$lambda$94(UserViewModel.this, navigationViewModel, mutableState, mutableState2, mutableState3);
                return AccountScreen$lambda$152$lambda$103$lambda$102$lambda$94;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(-833786427, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101;
                AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101(MutableState.this, mutableState2, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                return AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$94(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        userViewModel.changeUserPass(navigationViewModel, AccountScreen$lambda$21(mutableState), AccountScreen$lambda$24(mutableState2), AccountScreen$lambda$27(mutableState3), UserModel.INSTANCE.getIdUser());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-833786427, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountScreen.kt:367)");
            }
            String AccountScreen$lambda$21 = AccountScreen$lambda$21(mutableState);
            int m6999getPasswordPjHm6EE = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$96$lambda$95;
                        AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$96$lambda$95 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$96$lambda$95(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$96$lambda$95;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$21, (Function1) rememberedValue, Strings.lb_pass_anterior, ComposableSingletons$AccountScreenKt.INSTANCE.getLambda$1497351520$composeApp_release(), m6999getPasswordPjHm6EE, true, false, false, null, true, fillMaxWidth$default, 0, false, 0, null, null, composer, 1797504, 54, 127873);
            String AccountScreen$lambda$24 = AccountScreen$lambda$24(mutableState2);
            int m6999getPasswordPjHm6EE2 = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$98$lambda$97;
                        AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$98$lambda$97 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$98$lambda$97(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$98$lambda$97;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$24, (Function1) rememberedValue2, Strings.lb_pass_nueva, ComposableSingletons$AccountScreenKt.INSTANCE.getLambda$1189733897$composeApp_release(), m6999getPasswordPjHm6EE2, true, false, false, null, true, fillMaxWidth$default2, 0, false, 0, null, null, composer, 1797504, 54, 127873);
            String AccountScreen$lambda$27 = AccountScreen$lambda$27(mutableState3);
            int m6999getPasswordPjHm6EE3 = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99;
                        AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99 = AccountScreenKt.AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$27, (Function1) rememberedValue3, "Confirma contraseña", ComposableSingletons$AccountScreenKt.INSTANCE.m8248getLambda$56174040$composeApp_release(), m6999getPasswordPjHm6EE3, true, false, false, null, true, fillMaxWidth$default3, 0, false, 0, null, null, composer, 1797504, 54, 127873);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$96$lambda$95(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$98$lambda$97(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134(final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final DataStoreManager dataStoreManager, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11) {
        userViewModel.getUserGeneral(navigationViewModel, UserModel.INSTANCE.getIdUser());
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_editar_datos_personales, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$105;
                AccountScreen$lambda$152$lambda$135$lambda$134$lambda$105 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$105(UserViewModel.this, navigationViewModel, dataStoreManager, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10);
                return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$105;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(304519342, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133;
                AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133(MutableState.this, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState11, mutableState7, mutableState8, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$105(UserViewModel userViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10) {
        String idUser = UserModel.INSTANCE.getIdUser();
        String obj = StringsKt.trim((CharSequence) AccountScreen$lambda$30(mutableState)).toString();
        String obj2 = StringsKt.trim((CharSequence) AccountScreen$lambda$33(mutableState2)).toString();
        String AccountScreen$lambda$45 = AccountScreen$lambda$45(mutableState3);
        String str = StringsKt.padStart(AccountScreen$lambda$51(mutableState4), 2, '0') + StringsKt.padStart(AccountScreen$lambda$54(mutableState5), 2, '0') + AccountScreen$lambda$57(mutableState6);
        String obj3 = StringsKt.trim((CharSequence) AccountScreen$lambda$36(mutableState7)).toString();
        String obj4 = StringsKt.trim((CharSequence) AccountScreen$lambda$39(mutableState8)).toString();
        String AccountScreen$lambda$42 = AccountScreen$lambda$42(mutableState9);
        if (AccountScreen$lambda$42.length() == 0) {
            AccountScreen$lambda$42 = UserModel.INSTANCE.getUserEmail();
        }
        userViewModel.addUserGeneral(navigationViewModel, dataStoreManager, new UserGeneralDTO(idUser, obj, obj2, AccountScreen$lambda$45, str, obj3, obj4, StringsKt.trim((CharSequence) AccountScreen$lambda$42).toString(), StringsKt.trim((CharSequence) AccountScreen$lambda$48(mutableState10)).toString()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, Composer composer, int i) {
        Composer composer2;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(304519342, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountScreen.kt:433)");
            }
            String AccountScreen$lambda$30 = AccountScreen$lambda$30(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$107$lambda$106;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$107$lambda$106 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$107$lambda$106(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$107$lambda$106;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$30, (Function1) rememberedValue, Strings.lb_nombres, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String AccountScreen$lambda$33 = AccountScreen$lambda$33(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$109$lambda$108;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$109$lambda$108 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$109$lambda$108(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$109$lambda$108;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$33, (Function1) rememberedValue2, Strings.lb_apellidos, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            float f = 0;
            float f2 = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_selecciona_genero, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            float f3 = 2;
            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m925spacedBy0680j_4, centerVertically, composer, 54);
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
            boolean areEqual = Intrinsics.areEqual(AccountScreen$lambda$45(mutableState3), UserGender.HOMBRE.getValor());
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$111$lambda$110;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$111$lambda$110 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$111$lambda$110(MutableState.this);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$111$lambda$110;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            RadioButtonKt.RadioButton(areEqual, (Function0) rememberedValue3, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_masculino, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            boolean areEqual2 = Intrinsics.areEqual(AccountScreen$lambda$45(mutableState3), UserGender.MUJER.getValor());
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$113$lambda$112;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$113$lambda$112 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$113$lambda$112(MutableState.this);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$113$lambda$112;
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(rememberedValue4);
            } else {
                composer2 = composer;
            }
            RadioButtonKt.RadioButton(areEqual2, (Function0) rememberedValue4, null, false, UtilComposeKt.radioButtonColors(composer2, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_femenino, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m925spacedBy0680j_42, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            boolean areEqual3 = Intrinsics.areEqual(AccountScreen$lambda$45(mutableState3), UserGender.SIN_GENERO.getValor());
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$117$lambda$116$lambda$115;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$117$lambda$116$lambda$115 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$117$lambda$116$lambda$115(MutableState.this);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$117$lambda$116$lambda$115;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            RadioButtonKt.RadioButton(areEqual3, (Function0) rememberedValue5, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_otro, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2803Text4IGK_g(Strings.lb_selecciona_fecha_nac, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            String AccountScreen$lambda$51 = AccountScreen$lambda$51(mutableState4);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$119$lambda$118;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$119$lambda$118 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$119$lambda$118(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$119$lambda$118;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$51, (Function1) rememberedValue6, Strings.lb_dia, null, 0, false, true, false, null, false, weight$default, 2, false, 0, null, null, composer, 12586368, 384, 124785);
            String AccountScreen$lambda$54 = AccountScreen$lambda$54(mutableState5);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$121$lambda$120;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$121$lambda$120 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$121$lambda$120(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$121$lambda$120;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$54, (Function1) rememberedValue7, Strings.lb_mes, null, 0, false, true, false, null, false, weight$default2, 2, false, 0, null, null, composer, 12586368, 384, 124785);
            String AccountScreen$lambda$57 = AccountScreen$lambda$57(mutableState6);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$123$lambda$122;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$123$lambda$122 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$123$lambda$122(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$123$lambda$122;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$57, (Function1) rememberedValue8, Strings.lb_anio, null, 0, false, true, false, null, false, weight$default3, 4, false, 0, null, null, composer, 12586368, 384, 124785);
            Painter painterResource = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_calendar(Res.drawable.INSTANCE), composer, 0);
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(48)), Dp.m7297constructorimpl(4)), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$125$lambda$124;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$125$lambda$124 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$125$lambda$124(MutableState.this);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$125$lambda$124;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            IconKt.m2259Iconww6aTOc(painterResource, (String) null, PaddingKt.m1044padding3ABfNKs(util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue9, composer, 3456, 1), Dp.m7297constructorimpl(f2)), 0L, composer, 48, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String AccountScreen$lambda$36 = AccountScreen$lambda$36(mutableState8);
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$128$lambda$127;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$128$lambda$127 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$128$lambda$127(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$128$lambda$127;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$36, (Function1) rememberedValue10, Strings.lb_telefono, null, KeyboardType.INSTANCE.m6997getNumberPjHm6EE(), false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 10, false, 0, null, new PhoneFormat(), composer, 200064, 432, 59345);
            String AccountScreen$lambda$39 = AccountScreen$lambda$39(mutableState9);
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$39, (Function1) rememberedValue11, Strings.lb_rfc, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String AccountScreen$lambda$48 = AccountScreen$lambda$48(mutableState10);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131;
                        AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131 = AccountScreenKt.AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(MutableState.this, (String) obj);
                        return AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AccountScreen$lambda$48, (Function1) rememberedValue12, Strings.lb_codigo_postal, null, m6997getNumberPjHm6EE, false, false, false, null, false, fillMaxWidth$default2, 5, false, 0, null, null, composer, 200064, 432, 124881);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$107$lambda$106(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$109$lambda$108(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$111$lambda$110(MutableState mutableState) {
        mutableState.setValue(UserGender.HOMBRE.getValor());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$114$lambda$113$lambda$112(MutableState mutableState) {
        mutableState.setValue(UserGender.MUJER.getValor());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$117$lambda$116$lambda$115(MutableState mutableState) {
        mutableState.setValue(UserGender.SIN_GENERO.getValor());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$119$lambda$118(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$121$lambda$120(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$123$lambda$122(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$126$lambda$125$lambda$124(MutableState mutableState) {
        AccountScreen$lambda$61(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$128$lambda$127(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$137$lambda$136(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$139$lambda$138(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$141$lambda$140(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$144$lambda$143(final NavigationViewModel navigationViewModel, final UserViewModel userViewModel) {
        NavigationViewModel.showDialog$default(navigationViewModel, "Eliminar cuenta", false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AccountScreen$lambda$152$lambda$144$lambda$143$lambda$142;
                AccountScreen$lambda$152$lambda$144$lambda$143$lambda$142 = AccountScreenKt.AccountScreen$lambda$152$lambda$144$lambda$143$lambda$142(UserViewModel.this, navigationViewModel);
                return AccountScreen$lambda$152$lambda$144$lambda$143$lambda$142;
            }
        }, null, ComposableSingletons$AccountScreenKt.INSTANCE.m8249getLambda$731710166$composeApp_release(), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$144$lambda$143$lambda$142(UserViewModel userViewModel, NavigationViewModel navigationViewModel) {
        userViewModel.delUser(navigationViewModel, UserModel.INSTANCE.getIdUser());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$151(final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final Function3 function3, final Function3 function32, State state, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(602360592, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AccountScreen.<anonymous>.<anonymous> (AccountScreen.kt:575)");
            }
            List<ProductDTO> productsPreferences = AccountScreen$lambda$4(state).getProductsPreferences();
            Intrinsics.checkNotNull(productsPreferences);
            boolean changedInstance = composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AccountScreen$lambda$152$lambda$151$lambda$146$lambda$145;
                        AccountScreen$lambda$152$lambda$151$lambda$146$lambda$145 = AccountScreenKt.AccountScreen$lambda$152$lambda$151$lambda$146$lambda$145(ListProductViewModel.this, navigationViewModel, (ProductDTO) obj);
                        return AccountScreen$lambda$152$lambda$151$lambda$146$lambda$145;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            boolean changed = composer.changed(function3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit AccountScreen$lambda$152$lambda$151$lambda$148$lambda$147;
                        AccountScreen$lambda$152$lambda$151$lambda$148$lambda$147 = AccountScreenKt.AccountScreen$lambda$152$lambda$151$lambda$148$lambda$147(Function3.this, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                        return AccountScreen$lambda$152$lambda$151$lambda$148$lambda$147;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function3 function33 = (Function3) rememberedValue2;
            boolean changed2 = composer.changed(function32);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit AccountScreen$lambda$152$lambda$151$lambda$150$lambda$149;
                        AccountScreen$lambda$152$lambda$151$lambda$150$lambda$149 = AccountScreenKt.AccountScreen$lambda$152$lambda$151$lambda$150$lambda$149(Function3.this, (String) obj, (String) obj2, (String) obj3);
                        return AccountScreen$lambda$152$lambda$151$lambda$150$lambda$149;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            CardListKt.CardList(productsPreferences, Strings.lb_mis_pref, Strings.lb_horizontal, 140, false, function1, function33, (Function3) rememberedValue3, composer, 3504, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$151$lambda$146$lambda$145(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, ProductDTO product) {
        Intrinsics.checkNotNullParameter(product, "product");
        if (product.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, product.getLlave(), UserModel.INSTANCE.getIdUser());
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(UserModel.INSTANCE.getIdUser(), product.getLlave(), product.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$151$lambda$150$lambda$149(Function3 function3, String shot, String key, String code) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        function3.invoke(shot, key, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$152$lambda$151$lambda$148$lambda$147(Function3 function3, int i, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        function3.invoke(Integer.valueOf(i), view, route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$157$lambda$156(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, LocalDate snappedDate) {
        Intrinsics.checkNotNullParameter(snappedDate, "snappedDate");
        mutableState.setValue(StringsKt.padStart(String.valueOf(snappedDate.getDayOfMonth()), 2, '0'));
        mutableState2.setValue(StringsKt.padStart(String.valueOf(snappedDate.getMonthNumber()), 2, '0'));
        mutableState3.setValue(String.valueOf(snappedDate.getYear()));
        AccountScreen$lambda$61(mutableState4, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$159$lambda$158(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, LocalDate snappedDate) {
        Intrinsics.checkNotNullParameter(snappedDate, "snappedDate");
        mutableState.setValue(StringsKt.padStart(String.valueOf(snappedDate.getDayOfMonth()), 2, '0'));
        mutableState2.setValue(StringsKt.padStart(String.valueOf(snappedDate.getMonthNumber()), 2, '0'));
        mutableState3.setValue(String.valueOf(snappedDate.getYear()));
        AccountScreen$lambda$61(mutableState4, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$161$lambda$160(MutableState mutableState) {
        AccountScreen$lambda$61(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState AccountScreen$lambda$4(State<LisProductState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserState AccountScreen$lambda$5(State<UserState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUiState AccountScreen$lambda$6(State<AppUiState> state) {
        return state.getValue();
    }

    private static final String AccountScreen$lambda$7(State<String> state) {
        return state.getValue();
    }

    private static final String AccountScreen$lambda$8(State<String> state) {
        return state.getValue();
    }

    private static final String AccountScreen$lambda$9(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AccountScreen$lambda$10(State<String> state) {
        return state.getValue();
    }
}
