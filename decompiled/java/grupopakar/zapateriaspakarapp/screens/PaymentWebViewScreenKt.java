package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.InfoKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.PaymentWebViewKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaymentWebViewScreen.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a\u000e\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"PaymentWebViewScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "modifier", "Landroidx/compose/ui/Modifier;", ImagesContract.URL, "", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "idOrder", "navigatePurchaseDetail", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "navigateBag", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;ZLandroidx/navigation/NavHostController;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "validateOrder", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "urls"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentWebViewScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$22(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, NavHostController navHostController, Modifier modifier, String str, DataStoreManager dataStoreManager, String str2, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        PaymentWebViewScreen(navigationViewModel, bagViewModel, z, navHostController, modifier, str, dataStoreManager, str2, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagViewModel PaymentWebViewScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new BagViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PaymentWebViewScreen(final NavigationViewModel navigationViewModel, BagViewModel bagViewModel, boolean z, final NavHostController navController, Modifier modifier, final String url, final DataStoreManager dataStoreManager, final String idOrder, final Function1<? super String, Unit> navigatePurchaseDetail, final Function0<Unit> navigateBag, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        Composer composer2;
        final BagViewModel bagViewModel2;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        BagViewModel bagViewModel3;
        final BagViewModel bagViewModel4;
        boolean z4;
        int i5;
        CreationExtras.Empty empty;
        String str;
        MutableState mutableState;
        int i6;
        Modifier modifier3;
        Composer composer3;
        BagViewModel bagViewModel5;
        Modifier modifier4;
        int i7;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(navigatePurchaseDetail, "navigatePurchaseDetail");
        Intrinsics.checkNotNullParameter(navigateBag, "navigateBag");
        Composer startRestartGroup = composer.startRestartGroup(-1422076079);
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0 && startRestartGroup.changedInstance(bagViewModel)) {
                i7 = 32;
                i3 = i7 | i;
            }
            i7 = 16;
            i3 = i7 | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(navController) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i3 |= startRestartGroup.changed(url) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i3 |= startRestartGroup.changedInstance(dataStoreManager) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i3 |= startRestartGroup.changed(idOrder) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigatePurchaseDetail) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateBag) ? 536870912 : 268435456;
                }
                if (startRestartGroup.shouldExecute((i3 & 306783377) != 306783376, i3 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                        if ((i2 & 2) != 0) {
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        BagViewModel PaymentWebViewScreen$lambda$1$lambda$0;
                                        PaymentWebViewScreen$lambda$1$lambda$0 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$1$lambda$0((CreationExtras) obj);
                                        return PaymentWebViewScreen$lambda$1$lambda$0;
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
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagViewModel.class);
                            InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                            initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(BagViewModel.class), function1);
                            ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                            if (current instanceof HasDefaultViewModelProviderFactory) {
                                empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                            } else {
                                empty = CreationExtras.Empty.INSTANCE;
                            }
                            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            bagViewModel3 = (BagViewModel) viewModel;
                            i3 &= -113;
                        } else {
                            bagViewModel3 = bagViewModel;
                        }
                        boolean z5 = i8 != 0 ? true : z;
                        if (i4 != 0) {
                            bagViewModel4 = bagViewModel3;
                            z4 = z5;
                            i5 = i3;
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            bagViewModel4 = bagViewModel3;
                            z4 = z5;
                            i5 = i3;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        bagViewModel4 = bagViewModel;
                        i5 = i3;
                        z4 = z2;
                    }
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1422076079, i5, -1, "com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreen (PaymentWebViewScreen.kt:41)");
                    }
                    State collectAsState = SnapshotStateKt.collectAsState(bagViewModel4.getState(), null, startRestartGroup, 0, 1);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    MutableState mutableState2 = (MutableState) rememberedValue2;
                    String validateStatusOrder = PaymentWebViewScreen$lambda$2(collectAsState).getValidateStatusOrder();
                    int i9 = i5 & 234881024;
                    int i10 = i5 & 29360128;
                    boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(dataStoreManager) | startRestartGroup.changedInstance(navController) | (i9 == 67108864) | (i10 == 8388608) | startRestartGroup.changedInstance(bagViewModel4);
                    PaymentWebViewScreenKt$PaymentWebViewScreen$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        str = validateStatusOrder;
                        mutableState = mutableState2;
                        i6 = i5;
                        modifier3 = modifier2;
                        composer3 = startRestartGroup;
                        rememberedValue3 = new PaymentWebViewScreenKt$PaymentWebViewScreen$2$1(dataStoreManager, navController, navigatePurchaseDetail, idOrder, bagViewModel4, collectAsState, null);
                        composer3.updateRememberedValue(rememberedValue3);
                    } else {
                        str = validateStatusOrder;
                        mutableState = mutableState2;
                        i6 = i5;
                        modifier3 = modifier2;
                        composer3 = startRestartGroup;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer3, 0);
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, fillMaxSize$default);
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
                    Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companion);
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
                    Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    boolean changedInstance = composer3.changedInstance(navController);
                    Object rememberedValue4 = composer3.rememberedValue();
                    if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PaymentWebViewScreen$lambda$21$lambda$9$lambda$8$lambda$7;
                                PaymentWebViewScreen$lambda$21$lambda$9$lambda$8$lambda$7 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$9$lambda$8$lambda$7(NavHostController.this);
                                return PaymentWebViewScreen$lambda$21$lambda$9$lambda$8$lambda$7;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue4);
                    }
                    ComponentsKt.m8432ButtonBack3IgeMak(null, 0L, (Function0) rememberedValue4, composer3, 0, 3);
                    ComponentsKt.ContainerUrlWV(PaymentWebViewScreen$lambda$4(mutableState), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (z4) {
                        composer3.startReplaceGroup(650362009);
                        Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        boolean changedInstance2 = composer3.changedInstance(bagViewModel4) | (i9 == 67108864) | (i10 == 8388608);
                        Object rememberedValue5 = composer3.rememberedValue();
                        if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PaymentWebViewScreen$lambda$21$lambda$12$lambda$11;
                                    PaymentWebViewScreen$lambda$21$lambda$12$lambda$11 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$12$lambda$11(BagViewModel.this, navigatePurchaseDetail, idOrder);
                                    return PaymentWebViewScreen$lambda$21$lambda$12$lambda$11;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue5);
                        }
                        Function0 function0 = (Function0) rememberedValue5;
                        boolean changedInstance3 = composer3.changedInstance(bagViewModel4);
                        Object rememberedValue6 = composer3.rememberedValue();
                        if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PaymentWebViewScreen$lambda$21$lambda$14$lambda$13;
                                    PaymentWebViewScreen$lambda$21$lambda$14$lambda$13 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$14$lambda$13(BagViewModel.this);
                                    return PaymentWebViewScreen$lambda$21$lambda$14$lambda$13;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue6);
                        }
                        Function0 function02 = (Function0) rememberedValue6;
                        boolean z6 = (i6 & 1879048192) == 536870912;
                        Object rememberedValue7 = composer3.rememberedValue();
                        if (z6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            composer2 = composer3;
                            rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PaymentWebViewScreen$lambda$21$lambda$16$lambda$15;
                                    PaymentWebViewScreen$lambda$21$lambda$16$lambda$15 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$16$lambda$15(Function0.this);
                                    return PaymentWebViewScreen$lambda$21$lambda$16$lambda$15;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue7);
                        } else {
                            composer2 = composer3;
                        }
                        Function0 function03 = (Function0) rememberedValue7;
                        boolean changedInstance4 = composer2.changedInstance(bagViewModel4);
                        Object rememberedValue8 = composer2.rememberedValue();
                        if (changedInstance4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PaymentWebViewScreen$lambda$21$lambda$18$lambda$17;
                                    PaymentWebViewScreen$lambda$21$lambda$18$lambda$17 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$18$lambda$17(BagViewModel.this);
                                    return PaymentWebViewScreen$lambda$21$lambda$18$lambda$17;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue8);
                        }
                        Function0 function04 = (Function0) rememberedValue8;
                        Object rememberedValue9 = composer2.rememberedValue();
                        if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState3 = mutableState;
                            rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit PaymentWebViewScreen$lambda$21$lambda$20$lambda$19;
                                    PaymentWebViewScreen$lambda$21$lambda$20$lambda$19 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$21$lambda$20$lambda$19(MutableState.this, (String) obj);
                                    return PaymentWebViewScreen$lambda$21$lambda$20$lambda$19;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue9);
                        }
                        bagViewModel5 = bagViewModel4;
                        modifier4 = modifier3;
                        PaymentWebViewKt.PaymentWebView(url, fillMaxSize$default2, function0, function02, function03, function04, (Function1) rememberedValue9, composer2, ((i6 >> 15) & 14) | 1572912, 0);
                        composer2.endReplaceGroup();
                    } else {
                        bagViewModel5 = bagViewModel4;
                        composer2 = composer3;
                        modifier4 = modifier3;
                        composer2.startReplaceGroup(651078171);
                        ComponentsKt.EmptyScreenMessage(Strings.lb_no_internet, InfoKt.getInfo(Icons.INSTANCE.getDefault()), modifier4, composer2, ((i6 >> 6) & 896) | 6);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                    bagViewModel2 = bagViewModel5;
                    z3 = z4;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    bagViewModel2 = bagViewModel;
                    z3 = z;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    final Modifier modifier5 = modifier2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PaymentWebViewScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit PaymentWebViewScreen$lambda$22;
                            PaymentWebViewScreen$lambda$22 = PaymentWebViewScreenKt.PaymentWebViewScreen$lambda$22(NavigationViewModel.this, bagViewModel2, z3, navController, modifier5, url, dataStoreManager, idOrder, navigatePurchaseDetail, navigateBag, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return PaymentWebViewScreen$lambda$22;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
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
            if (startRestartGroup.shouldExecute((i3 & 306783377) != 306783376, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        modifier2 = modifier;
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
        if (startRestartGroup.shouldExecute((i3 & 306783377) != 306783376, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final String PaymentWebViewScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$9$lambda$8$lambda$7(NavHostController navHostController) {
        if (navHostController.getPreviousBackStackEntry() != null) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$12$lambda$11(BagViewModel bagViewModel, Function1 function1, String str) {
        String idOrderPurchaseNow = PurchaseModel.INSTANCE.getIdOrderPurchaseNow();
        if (idOrderPurchaseNow.length() == 0) {
            idOrderPurchaseNow = PurchaseModel.INSTANCE.getIdOrderPurchase();
        }
        bagViewModel.sendEmailEcommers(idOrderPurchaseNow);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$14$lambda$13(BagViewModel bagViewModel) {
        validateOrder(bagViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$16$lambda$15(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$18$lambda$17(BagViewModel bagViewModel) {
        validateOrder(bagViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentWebViewScreen$lambda$21$lambda$20$lambda$19(MutableState mutableState, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        mutableState.setValue(url);
        return Unit.INSTANCE;
    }

    public static final void validateOrder(BagViewModel bagViewModel) {
        Intrinsics.checkNotNullParameter(bagViewModel, "bagViewModel");
        if (PurchaseModel.INSTANCE.getIdOrderPurchaseNow().length() > 0) {
            bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, false);
        } else if (PurchaseModel.INSTANCE.getIdOrderPurchase().length() > 0) {
            bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchase(), false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BagState PaymentWebViewScreen$lambda$2(State<BagState> state) {
        return state.getValue();
    }
}
