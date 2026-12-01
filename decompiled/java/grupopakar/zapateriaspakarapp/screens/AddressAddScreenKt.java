package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.RadioButtonKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shadow;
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
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavController;
import com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.PhoneFormat;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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

/* compiled from: AddressAddScreen.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u0010\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\"X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"AddressAddScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "direccion", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "navController", "Landroidx/navigation/NavController;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;Landroidx/navigation/NavController;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "nombre", "", "telefono", "cp", "calle", "nI", "nE", "calle1", "calle2", "municipio", "estado", "referencia", "alias", "sn", "selectedColonia", "colonias", "", "cpGeneralSelecte", "Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO;", "selectedTipoCalle", "tipoDomicilio", "initialLoadDone"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressAddScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$122(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, UserAddressDTO userAddressDTO, NavController navController, int i, int i2, Composer composer, int i3) {
        AddressAddScreen(navigationViewModel, userViewModel, z, modifier, userAddressDTO, navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel AddressAddScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x045d, code lost:
    
        if (r8.getCasa() == true) goto L229;
     */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v4, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AddressAddScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, final Modifier modifier, UserAddressDTO userAddressDTO, final NavController navController, Composer composer, final int i, final int i2) {
        int i3;
        final UserViewModel userViewModel2;
        boolean z2;
        UserAddressDTO userAddressDTO2;
        Composer composer2;
        final boolean z3;
        final UserAddressDTO userAddressDTO3;
        UserAddressDTO userAddressDTO4;
        UserViewModel userViewModel3;
        UserAddressDTO userAddressDTO5;
        UserViewModel userViewModel4;
        boolean z4;
        CreationExtras.Empty empty;
        ?? r9;
        ArrayList arrayList;
        int i4;
        int i5;
        MutableState mutableState;
        List<GeneralCPDTO> list;
        MutableState mutableState2;
        State state;
        MutableState mutableState3;
        int i6;
        int i7;
        UserAddressDTO userAddressDTO6;
        MutableState mutableState4;
        MutableState mutableState5;
        String abbCamino;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String entreCalles;
        List split$default;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i8;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Composer startRestartGroup = composer.startRestartGroup(-173427223);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i8 = 32;
                    i3 |= i8;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i8 = 16;
            i3 |= i8;
        } else {
            userViewModel2 = userViewModel;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            }
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i3 |= 24576;
            userAddressDTO2 = userAddressDTO;
        } else {
            userAddressDTO2 = userAddressDTO;
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(userAddressDTO2) ? 16384 : 8192;
            }
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navController) ? 131072 : 65536;
        }
        int i11 = i3;
        if (startRestartGroup.shouldExecute((i11 & 74899) != 74898, i11 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel AddressAddScreen$lambda$1$lambda$0;
                                AddressAddScreen$lambda$1$lambda$0 = AddressAddScreenKt.AddressAddScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return AddressAddScreen$lambda$1$lambda$0;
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
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    userAddressDTO4 = null;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    userViewModel3 = (UserViewModel) viewModel;
                    i11 &= -113;
                } else {
                    userAddressDTO4 = null;
                    userViewModel3 = userViewModel2;
                }
                boolean z5 = i9 != 0 ? true : z;
                if (i10 != 0) {
                    userViewModel4 = userViewModel3;
                    z4 = z5;
                    userAddressDTO5 = userAddressDTO4;
                    r9 = userAddressDTO4;
                } else {
                    userAddressDTO5 = userAddressDTO;
                    userViewModel4 = userViewModel3;
                    z4 = z5;
                    r9 = userAddressDTO4;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i11 &= -113;
                }
                userViewModel4 = userViewModel2;
                z4 = z2;
                r9 = 0;
                userAddressDTO5 = userAddressDTO2;
            }
            int i12 = i11;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-173427223, i12, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreen (AddressAddScreen.kt:61)");
            }
            State collectAsState = SnapshotStateKt.collectAsState(userViewModel4.getState(), r9, startRestartGroup, 0, 1);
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
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            String str14 = "";
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str13 = userAddressDTO5.getNombreCompleto()) == null) {
                    str13 = "";
                }
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str13, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue3;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str12 = userAddressDTO5.getTelefono()) == null) {
                    str12 = "";
                }
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str12, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue4;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str11 = userAddressDTO5.getCodigoPostal()) == null) {
                    str11 = "";
                }
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str11, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            MutableState mutableState8 = (MutableState) rememberedValue5;
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str10 = userAddressDTO5.getCalle()) == null) {
                    str10 = "";
                }
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str10, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState9 = (MutableState) rememberedValue6;
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str9 = userAddressDTO5.getNumInt()) == null) {
                    str9 = "";
                }
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str9, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            MutableState mutableState10 = (MutableState) rememberedValue7;
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str8 = userAddressDTO5.getNumExt()) == null) {
                    str8 = "";
                }
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str8, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState11 = (MutableState) rememberedValue8;
            if (userAddressDTO5 == null || (entreCalles = userAddressDTO5.getEntreCalles()) == null || (split$default = StringsKt.split$default((CharSequence) entreCalles, new String[]{"/"}, false, 0, 6, (Object) null)) == null) {
                arrayList = r9;
            } else {
                List list2 = split$default;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                arrayList = arrayList2;
            }
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                if (arrayList == null || (str7 = (String) arrayList.get(0)) == null) {
                    str7 = "";
                }
                MutableState mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str7, r9, 2, r9);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue9 = mutableStateOf$default;
            }
            final MutableState mutableState12 = (MutableState) rememberedValue9;
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                if (arrayList == null || (str6 = (String) arrayList.get(1)) == null) {
                    str6 = "";
                }
                MutableState mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str6, r9, 2, r9);
                startRestartGroup.updateRememberedValue(mutableStateOf$default2);
                rememberedValue10 = mutableStateOf$default2;
            }
            final MutableState mutableState13 = (MutableState) rememberedValue10;
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str5 = userAddressDTO5.getMunicipio()) == null) {
                    str5 = "";
                }
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str5, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            final MutableState mutableState14 = (MutableState) rememberedValue11;
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str4 = userAddressDTO5.getEstado()) == null) {
                    str4 = "";
                }
                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue12);
            }
            final MutableState mutableState15 = (MutableState) rememberedValue12;
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str3 = userAddressDTO5.getReferencia()) == null) {
                    str3 = "";
                }
                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str3, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            final MutableState mutableState16 = (MutableState) rememberedValue13;
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str2 = userAddressDTO5.getAlias()) == null) {
                    str2 = "";
                }
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str2, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue14);
            }
            final MutableState mutableState17 = (MutableState) rememberedValue14;
            Object rememberedValue15 = startRestartGroup.rememberedValue();
            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(userAddressDTO5 != null ? userAddressDTO5.getSn() : false), r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue15);
            }
            MutableState mutableState18 = (MutableState) rememberedValue15;
            Object rememberedValue16 = startRestartGroup.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 == null || (str = userAddressDTO5.getColonia()) == null) {
                    str = "";
                }
                rememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue16);
            }
            final MutableState mutableState19 = (MutableState) rememberedValue16;
            Object rememberedValue17 = startRestartGroup.rememberedValue();
            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                i4 = 2;
                rememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue17);
            } else {
                i4 = 2;
            }
            final MutableState mutableState20 = (MutableState) rememberedValue17;
            Object rememberedValue18 = startRestartGroup.rememberedValue();
            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                rememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(r9, r9, i4, r9);
                startRestartGroup.updateRememberedValue(rememberedValue18);
            }
            final MutableState mutableState21 = (MutableState) rememberedValue18;
            Object rememberedValue19 = startRestartGroup.rememberedValue();
            if (rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                if (userAddressDTO5 != null && (abbCamino = userAddressDTO5.getAbbCamino()) != null) {
                    str14 = abbCamino;
                }
                MutableState mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str14, r9, 2, r9);
                startRestartGroup.updateRememberedValue(mutableStateOf$default3);
                rememberedValue19 = mutableStateOf$default3;
            }
            final MutableState mutableState22 = (MutableState) rememberedValue19;
            final Map<String, String> tipoCalle = Strings.INSTANCE.getTipoCalle();
            Object rememberedValue20 = startRestartGroup.rememberedValue();
            if (rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                String str15 = Strings.lb_casa;
                boolean z6 = userAddressDTO5 != null ? true : true;
                if (userAddressDTO5 != null && userAddressDTO5.getTrabajo() == z6) {
                    str15 = Strings.lb_trabajo;
                } else if (userAddressDTO5 != null && userAddressDTO5.getOtro() == z6) {
                    str15 = Strings.lb_otro;
                }
                i5 = 2;
                rememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str15, r9, 2, r9);
                startRestartGroup.updateRememberedValue(rememberedValue20);
            } else {
                i5 = 2;
            }
            final MutableState mutableState23 = (MutableState) rememberedValue20;
            Object rememberedValue21 = startRestartGroup.rememberedValue();
            if (rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                rememberedValue21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, r9, i5, r9);
                startRestartGroup.updateRememberedValue(rememberedValue21);
            }
            MutableState mutableState24 = (MutableState) rememberedValue21;
            String AddressAddScreen$lambda$10 = AddressAddScreen$lambda$10(mutableState8);
            boolean changedInstance = startRestartGroup.changedInstance(userViewModel4) | startRestartGroup.changedInstance(navigationViewModel);
            AddressAddScreenKt$AddressAddScreen$2$1 rememberedValue22 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                rememberedValue22 = new AddressAddScreenKt$AddressAddScreen$2$1(userViewModel4, navigationViewModel, mutableState8, r9);
                startRestartGroup.updateRememberedValue(rememberedValue22);
            }
            EffectsKt.LaunchedEffect(AddressAddScreen$lambda$10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue22, startRestartGroup, 0);
            List<GeneralCPDTO> colony = AddressAddScreen$lambda$2(collectAsState).getColony();
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(userAddressDTO5);
            AddressAddScreenKt$AddressAddScreen$3$1 rememberedValue23 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue23 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState10;
                list = colony;
                mutableState2 = mutableState8;
                state = collectAsState;
                mutableState3 = mutableState18;
                i6 = 0;
                i7 = i12;
                rememberedValue23 = new AddressAddScreenKt$AddressAddScreen$3$1(userAddressDTO5, collectAsState, mutableState20, mutableState21, mutableState2, null);
                startRestartGroup.updateRememberedValue(rememberedValue23);
            } else {
                mutableState = mutableState10;
                state = collectAsState;
                list = colony;
                mutableState2 = mutableState8;
                mutableState3 = mutableState18;
                i7 = i12;
                i6 = 0;
            }
            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue23, startRestartGroup, i6);
            GeneralCPDTO AddressAddScreen$lambda$50 = AddressAddScreen$lambda$50(mutableState21);
            boolean changedInstance2 = startRestartGroup.changedInstance(userAddressDTO5);
            AddressAddScreenKt$AddressAddScreen$4$1 rememberedValue24 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue24 == Composer.INSTANCE.getEmpty()) {
                userAddressDTO6 = userAddressDTO5;
                rememberedValue24 = new AddressAddScreenKt$AddressAddScreen$4$1(userAddressDTO5, mutableState21, mutableState24, mutableState19, mutableState14, mutableState15, null);
                startRestartGroup.updateRememberedValue(rememberedValue24);
            } else {
                userAddressDTO6 = userAddressDTO5;
            }
            EffectsKt.LaunchedEffect(AddressAddScreen$lambda$50, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue24, startRestartGroup, i6);
            Boolean valueOf = Boolean.valueOf(AddressAddScreen$lambda$41(mutableState3));
            final UserAddressDTO userAddressDTO7 = userAddressDTO6;
            boolean changedInstance3 = startRestartGroup.changedInstance(userAddressDTO7);
            AddressAddScreenKt$AddressAddScreen$5$1 rememberedValue25 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue25 == Composer.INSTANCE.getEmpty()) {
                mutableState4 = mutableState3;
                mutableState5 = mutableState;
                rememberedValue25 = new AddressAddScreenKt$AddressAddScreen$5$1(userAddressDTO7, mutableState4, mutableState5, null);
                startRestartGroup.updateRememberedValue(rememberedValue25);
            } else {
                mutableState4 = mutableState3;
                mutableState5 = mutableState;
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue25, startRestartGroup, i6);
            Object rememberedValue26 = startRestartGroup.rememberedValue();
            if (rememberedValue26 == Composer.INSTANCE.getEmpty()) {
                rememberedValue26 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue26);
            }
            final State state2 = state;
            final MutableState mutableState25 = mutableState2;
            final MutableState mutableState26 = mutableState4;
            final MutableState mutableState27 = mutableState5;
            final UserViewModel userViewModel5 = userViewModel4;
            composer2 = startRestartGroup;
            ScreenContainerKt.ScreenContainer(modifier, z4, false, (Function0) rememberedValue26, ComposableLambdaKt.rememberComposableLambda(-1905394317, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AddressAddScreen$lambda$121;
                    AddressAddScreen$lambda$121 = AddressAddScreenKt.AddressAddScreen$lambda$121(State.this, tipoCalle, mutableState6, mutableState7, mutableState25, mutableState20, mutableState19, mutableState21, mutableState9, mutableState22, mutableState26, mutableState27, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, mutableState17, mutableState23, coroutineScope, userAddressDTO7, userViewModel5, navigationViewModel, navController, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddressAddScreen$lambda$121;
                }
            }, composer2, 54), composer2, ((i7 >> 9) & 14) | 27648 | ((i7 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z4;
            userAddressDTO3 = userAddressDTO7;
            userViewModel2 = userViewModel5;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            z3 = z;
            userAddressDTO3 = userAddressDTO;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddressAddScreen$lambda$122;
                    AddressAddScreen$lambda$122 = AddressAddScreenKt.AddressAddScreen$lambda$122(NavigationViewModel.this, userViewModel2, z3, modifier, userAddressDTO3, navController, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AddressAddScreen$lambda$122;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$23(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$26(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$35(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddressAddScreen$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AddressAddScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final List<String> AddressAddScreen$lambda$47(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeneralCPDTO AddressAddScreen$lambda$50(MutableState<GeneralCPDTO> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$53(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddressAddScreen$lambda$56(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddressAddScreen$lambda$59(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddressAddScreen$lambda$60(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121(final State state, final Map map, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableState mutableState16, final MutableState mutableState17, final MutableState mutableState18, final CoroutineScope coroutineScope, final UserAddressDTO userAddressDTO, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final NavController navController, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1905394317, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreen.<anonymous> (AddressAddScreen.kt:134)");
            }
            float f = 8;
            Modifier weight$default = ColumnScope.weight$default(ScreenContainer, PaddingKt.m1045paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(0)), 1.0f, false, 2, null);
            boolean changed = composer.changed(state) | composer.changedInstance(map);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113(MutableState.this, mutableState2, state, mutableState3, mutableState4, mutableState5, mutableState6, map, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, mutableState17, mutableState18, (LazyListScope) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 510);
            float f2 = 16;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 0.0f, 0.0f, 12, null)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m553backgroundbw27NRU$default);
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
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f));
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(userAddressDTO) | composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(navController);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressAddScreen$lambda$121$lambda$120$lambda$116$lambda$115;
                        AddressAddScreen$lambda$121$lambda$120$lambda$116$lambda$115 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$120$lambda$116$lambda$115(CoroutineScope.this, mutableState2, userAddressDTO, userViewModel, navigationViewModel, navController, mutableState17, mutableState, mutableState3, mutableState5, mutableState7, mutableState11, mutableState10, mutableState9, mutableState14, mutableState15, mutableState16, mutableState18, mutableState12, mutableState13, mutableState8);
                        return AddressAddScreen$lambda$121$lambda$120$lambda$116$lambda$115;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            } else {
                composer2 = composer;
            }
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_guarda_domicilio, null, null, false, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue2, composer, 115015686, 0, 542);
            if (userAddressDTO != null) {
                composer2.startReplaceGroup(788322575);
                Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f), 0.0f, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 2, null);
                long m8384getRed0d7_KjU = ColorsApp.INSTANCE.m8384getRed0d7_KjU();
                long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                boolean changedInstance2 = composer2.changedInstance(navigationViewModel) | composer2.changedInstance(coroutineScope) | composer2.changedInstance(userViewModel) | composer2.changedInstance(navController) | composer2.changedInstance(userAddressDTO);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118;
                            AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118(NavigationViewModel.this, coroutineScope, userViewModel, navController, userAddressDTO);
                            return AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_elimina_domicilio, null, null, false, false, m1048paddingqDBjuR0$default, m8384getRed0d7_KjU, m8385getWhite0d7_KjU2, 16, 0, (Function0) rememberedValue3, composer, 115015686, 0, 542);
            } else {
                composer2.startReplaceGroup(772641721);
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
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113(final MutableState mutableState, final MutableState mutableState2, final State state, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final Map map, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableState mutableState16, final MutableState mutableState17, final MutableState mutableState18, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-327933880, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112;
                AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112(MutableState.this, mutableState2, state, mutableState3, mutableState4, mutableState5, mutableState6, map, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, mutableState17, mutableState18, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112(final MutableState mutableState, final MutableState mutableState2, final State state, final MutableState mutableState3, MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final Map map, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableState mutableState16, final MutableState mutableState17, final MutableState mutableState18, LazyItemScope item, Composer composer, int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-327933880, i, -1, "com.grupopakar.zapateriaspakarapp.screens.AddressAddScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddressAddScreen.kt:136)");
            }
            float f = 0;
            float f2 = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_datos_cuenta, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            String AddressAddScreen$lambda$4 = AddressAddScreen$lambda$4(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$68$lambda$67;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$68$lambda$67 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$68$lambda$67(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$68$lambda$67;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$4, (Function1) rememberedValue, Strings.lb_nombre_apellido, ComposableSingletons$AddressAddScreenKt.INSTANCE.m8253getLambda$987178035$composeApp_release(), 0, false, false, false, null, true, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 30, false, 0, null, null, composer, 28032, 438, 123873);
            String AddressAddScreen$lambda$7 = AddressAddScreen$lambda$7(mutableState2);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            PhoneFormat phoneFormat = new PhoneFormat();
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$70$lambda$69;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$70$lambda$69 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$70$lambda$69(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$70$lambda$69;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$7, (Function1) rememberedValue2, Strings.lb_telefono, ComposableSingletons$AddressAddScreenKt.INSTANCE.m8252getLambda$1816236668$composeApp_release(), m6997getNumberPjHm6EE, false, false, false, null, true, fillMaxWidth$default, 10, false, 0, null, phoneFormat, composer, 224640, 438, 58305);
            TextKt.m2803Text4IGK_g(Strings.lb_direccion, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m925spacedBy0680j_4, bottom, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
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
            String AddressAddScreen$lambda$10 = AddressAddScreen$lambda$10(mutableState3);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            int m6997getNumberPjHm6EE2 = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$72$lambda$71;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$72$lambda$71 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$72$lambda$71(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$72$lambda$71;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$10, (Function1) rememberedValue3, Strings.lb_codigo_postal, null, m6997getNumberPjHm6EE2, false, false, false, null, false, weight$default, 5, false, 0, null, null, composer, 200064, 384, 124881);
            if (AddressAddScreen$lambda$10(mutableState3).length() <= 4) {
                composer2 = composer;
                composer2.startReplaceGroup(110952246);
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(118694217);
                if (AddressAddScreen$lambda$2(state).getColony() != null && !AddressAddScreen$lambda$2(state).getProgressBar()) {
                    composer2.startReplaceGroup(118759875);
                    List<String> AddressAddScreen$lambda$47 = AddressAddScreen$lambda$47(mutableState4);
                    String AddressAddScreen$lambda$44 = AddressAddScreen$lambda$44(mutableState5);
                    Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean changed = composer2.changed(state);
                    Object rememberedValue4 = composer.rememberedValue();
                    if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$75$lambda$74;
                                AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$75$lambda$74 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$75$lambda$74(MutableState.this, state, mutableState6, (String) obj);
                                return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$75$lambda$74;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue4);
                    }
                    ComponentsKt.Spinner(AddressAddScreen$lambda$47, AddressAddScreen$lambda$44, Strings.lb_colonia, weight$default2, (Function1) rememberedValue4, composer, 384, 0);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(119338366);
                    ComponentsKt.ProgressBar(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, 0, composer, 0, 6);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
            Alignment.Vertical bottom2 = Alignment.INSTANCE.getBottom();
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m925spacedBy0680j_42, bottom2, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default3);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor2);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            String AddressAddScreen$lambda$13 = AddressAddScreen$lambda$13(mutableState7);
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$78$lambda$77;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$78$lambda$77 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$78$lambda$77(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$78$lambda$77;
                    }
                };
                composer2.updateRememberedValue(rememberedValue5);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$13, (Function1) rememberedValue5, Strings.lb_calle, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 50, false, 0, null, null, composer, 3456, 384, 124913);
            List list = CollectionsKt.toList(map.values());
            String str = (String) map.get(AddressAddScreen$lambda$53(mutableState8));
            if (str == null) {
                str = "";
            }
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean changedInstance = composer.changedInstance(map);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$81$lambda$80;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$81$lambda$80 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$81$lambda$80(map, mutableState8, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$81$lambda$80;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.Spinner(list, str, Strings.lb_tipo_calle, weight$default3, (Function1) rememberedValue6, composer, 384, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_43 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m925spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            boolean z = !AddressAddScreen$lambda$41(mutableState9);
            String AddressAddScreen$lambda$16 = AddressAddScreen$lambda$16(mutableState10);
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$84$lambda$83;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$84$lambda$83 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$84$lambda$83(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$84$lambda$83;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(z, AddressAddScreen$lambda$16, (Function1) rememberedValue7, Strings.lb_nu_interiro, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0, false, 0, null, null, composer, 3456, 0, 129008);
            String AddressAddScreen$lambda$19 = AddressAddScreen$lambda$19(mutableState11);
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$86$lambda$85;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$86$lambda$85 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$86$lambda$85(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$86$lambda$85;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$19, (Function1) rememberedValue8, Strings.lb_nu_exterior, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0, false, 0, null, null, composer, 3456, 0, 129009);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            Updater.m3799setimpl(m3792constructorimpl4, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl4.getInserting() || !Intrinsics.areEqual(m3792constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                m3792constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                m3792constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3799setimpl(m3792constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            boolean AddressAddScreen$lambda$41 = AddressAddScreen$lambda$41(mutableState9);
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$90$lambda$89$lambda$88;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$90$lambda$89$lambda$88 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$90$lambda$89$lambda$88(MutableState.this, ((Boolean) obj).booleanValue());
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$90$lambda$89$lambda$88;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            CheckboxKt.Checkbox(AddressAddScreen$lambda$41, (Function1) rememberedValue9, null, false, UtilComposeKt.checkboxColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_sin_numero, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2803Text4IGK_g(Strings.lb_entre_calles, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_44 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(m925spacedBy0680j_44, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion3);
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
            Updater.m3799setimpl(m3792constructorimpl5, rowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl5.getInserting() || !Intrinsics.areEqual(m3792constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                m3792constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                m3792constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3799setimpl(m3792constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            String AddressAddScreen$lambda$23 = AddressAddScreen$lambda$23(mutableState12);
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$92$lambda$91;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$92$lambda$91 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$92$lambda$91(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$92$lambda$91;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$23, (Function1) rememberedValue10, Strings.lb_calle_1, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), 0, false, 0, null, null, composer, 3456, 0, 129009);
            String AddressAddScreen$lambda$26 = AddressAddScreen$lambda$26(mutableState13);
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$94$lambda$93;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$94$lambda$93 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$94$lambda$93(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$94$lambda$93;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$26, (Function1) rememberedValue11, Strings.lb_calle_2, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), 0, false, 0, null, null, composer, 3456, 0, 129009);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_45 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(m925spacedBy0680j_45, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion4);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl6 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl6, rowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl6.getInserting() || !Intrinsics.areEqual(m3792constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                m3792constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                m3792constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            Updater.m3799setimpl(m3792constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            String AddressAddScreen$lambda$29 = AddressAddScreen$lambda$29(mutableState14);
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$97$lambda$96;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$97$lambda$96 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$97$lambda$96(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$97$lambda$96;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$29, (Function1) rememberedValue12, Strings.lb_municipio, null, 0, false, false, false, null, false, RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), 0, false, 0, null, null, composer, 3456, 0, 129009);
            String AddressAddScreen$lambda$32 = AddressAddScreen$lambda$32(mutableState15);
            Modifier weight$default4 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue13 = composer.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98;
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$32, (Function1) rememberedValue13, Strings.lb_estado, null, 0, false, false, false, null, false, weight$default4, 0, false, 0, null, null, composer, 3462, 0, 129008);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String AddressAddScreen$lambda$35 = AddressAddScreen$lambda$35(mutableState16);
            Object rememberedValue14 = composer.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$102$lambda$101;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$102$lambda$101 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$102$lambda$101(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$102$lambda$101;
                    }
                };
                composer.updateRememberedValue(rememberedValue14);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$35, (Function1) rememberedValue14, Strings.lb_referencia, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            TextKt.m2803Text4IGK_g(Strings.lb_datos_direccion, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            String AddressAddScreen$lambda$38 = AddressAddScreen$lambda$38(mutableState17);
            Object rememberedValue15 = composer.rememberedValue();
            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$104$lambda$103;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$104$lambda$103 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$104$lambda$103(MutableState.this, (String) obj);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$104$lambda$103;
                    }
                };
                composer.updateRememberedValue(rememberedValue15);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, AddressAddScreen$lambda$38, (Function1) rememberedValue15, Strings.lb_alias, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            TextKt.m2803Text4IGK_g(Strings.lb_tipo_domicilio, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_46 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(16));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy7 = RowKt.rowMeasurePolicy(m925spacedBy0680j_46, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer, companion5);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl7 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl7, rowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl7.getInserting() || !Intrinsics.areEqual(m3792constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                m3792constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                m3792constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            Updater.m3799setimpl(m3792constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            boolean areEqual = Intrinsics.areEqual(AddressAddScreen$lambda$56(mutableState18), Strings.lb_casa);
            Object rememberedValue16 = composer.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                rememberedValue16 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$106$lambda$105;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$106$lambda$105 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$106$lambda$105(MutableState.this);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$106$lambda$105;
                    }
                };
                composer.updateRememberedValue(rememberedValue16);
            }
            RadioButtonKt.RadioButton(areEqual, (Function0) rememberedValue16, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_casa, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            boolean areEqual2 = Intrinsics.areEqual(AddressAddScreen$lambda$56(mutableState18), Strings.lb_trabajo);
            Object rememberedValue17 = composer.rememberedValue();
            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$108$lambda$107;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$108$lambda$107 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$108$lambda$107(MutableState.this);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$108$lambda$107;
                    }
                };
                composer.updateRememberedValue(rememberedValue17);
            }
            RadioButtonKt.RadioButton(areEqual2, (Function0) rememberedValue17, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_trabajo, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            boolean areEqual3 = Intrinsics.areEqual(AddressAddScreen$lambda$56(mutableState18), Strings.lb_otro);
            Object rememberedValue18 = composer.rememberedValue();
            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                rememberedValue18 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109;
                        AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109(MutableState.this);
                        return AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109;
                    }
                };
                composer.updateRememberedValue(rememberedValue18);
            }
            RadioButtonKt.RadioButton(areEqual3, (Function0) rememberedValue18, null, false, UtilComposeKt.radioButtonColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_otro, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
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
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$68$lambda$67(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$70$lambda$69(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$72$lambda$71(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$76$lambda$75$lambda$74(MutableState mutableState, State state, MutableState mutableState2, String colonia) {
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        mutableState.setValue(colonia);
        List<GeneralCPDTO> colony = AddressAddScreen$lambda$2(state).getColony();
        GeneralCPDTO generalCPDTO = null;
        if (colony != null) {
            Iterator<T> it = colony.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((GeneralCPDTO) next).getColonia(), colonia)) {
                    generalCPDTO = next;
                    break;
                }
            }
            generalCPDTO = generalCPDTO;
        }
        mutableState2.setValue(generalCPDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$78$lambda$77(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$82$lambda$81$lambda$80(Map map, MutableState mutableState, String selectedName) {
        Object obj;
        Intrinsics.checkNotNullParameter(selectedName, "selectedName");
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Map.Entry) obj).getValue(), selectedName)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        String str = entry != null ? (String) entry.getKey() : null;
        if (str != null) {
            mutableState.setValue(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$84$lambda$83(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$87$lambda$86$lambda$85(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$90$lambda$89$lambda$88(MutableState mutableState, boolean z) {
        AddressAddScreen$lambda$42(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$92$lambda$91(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$95$lambda$94$lambda$93(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$97$lambda$96(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$102$lambda$101(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$104$lambda$103(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$106$lambda$105(MutableState mutableState) {
        mutableState.setValue(Strings.lb_casa);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$108$lambda$107(MutableState mutableState) {
        mutableState.setValue(Strings.lb_trabajo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$114$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109(MutableState mutableState) {
        mutableState.setValue(Strings.lb_otro);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$120$lambda$116$lambda$115(CoroutineScope coroutineScope, MutableState mutableState, UserAddressDTO userAddressDTO, UserViewModel userViewModel, NavigationViewModel navigationViewModel, NavController navController, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15, MutableState mutableState16) {
        System.out.println((Object) ("TELEFONO " + AddressAddScreen$lambda$7(mutableState)));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AddressAddScreenKt$AddressAddScreen$7$2$1$1$1(userAddressDTO, userViewModel, navigationViewModel, navController, mutableState2, mutableState3, mutableState, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118(final NavigationViewModel navigationViewModel, final CoroutineScope coroutineScope, final UserViewModel userViewModel, final NavController navController, final UserAddressDTO userAddressDTO) {
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_elimina_direccion, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.AddressAddScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117;
                AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117 = AddressAddScreenKt.AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(CoroutineScope.this, userViewModel, navigationViewModel, navController, userAddressDTO);
                return AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117;
            }
        }, null, ComposableSingletons$AddressAddScreenKt.INSTANCE.m8251getLambda$1193677943$composeApp_release(), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressAddScreen$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(CoroutineScope coroutineScope, UserViewModel userViewModel, NavigationViewModel navigationViewModel, NavController navController, UserAddressDTO userAddressDTO) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AddressAddScreenKt$AddressAddScreen$7$2$2$1$1$1(userViewModel, navigationViewModel, navController, userAddressDTO, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserState AddressAddScreen$lambda$2(State<UserState> state) {
        return state.getValue();
    }
}
