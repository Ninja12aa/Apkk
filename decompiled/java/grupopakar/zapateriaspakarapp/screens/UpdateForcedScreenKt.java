package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.enums.OriginToken;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: UpdateForcedScreen.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"UpdateForcedScreen", "", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navHome", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "origen", "", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", ImagesContract.URL, ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateForcedScreenKt {

    /* compiled from: UpdateForcedScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OriginToken.values().length];
            try {
                iArr[OriginToken.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OriginToken.IOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateForcedScreen$lambda$15(ListProductViewModel listProductViewModel, DataStoreManager dataStoreManager, Function0 function0, int i, int i2, Composer composer, int i3) {
        UpdateForcedScreen(listProductViewModel, dataStoreManager, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListProductViewModel UpdateForcedScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new ListProductViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x03a6, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UpdateForcedScreen(ListProductViewModel listProductViewModel, final DataStoreManager dataUser, final Function0<Unit> navHome, Composer composer, final int i, final int i2) {
        ListProductViewModel listProductViewModel2;
        int i3;
        ListProductViewModel listProductViewModel3;
        CreationExtras.Empty empty;
        int i4;
        int i5;
        int i6;
        final ListProductViewModel listProductViewModel4;
        Object obj;
        int i7;
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(navHome, "navHome");
        Composer startRestartGroup = composer.startRestartGroup(157288089);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                listProductViewModel2 = listProductViewModel;
                if (startRestartGroup.changedInstance(listProductViewModel2)) {
                    i7 = 4;
                    i3 = i7 | i;
                }
            } else {
                listProductViewModel2 = listProductViewModel;
            }
            i7 = 2;
            i3 = i7 | i;
        } else {
            listProductViewModel2 = listProductViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(dataUser) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(navHome) ? 256 : 128;
        }
        int i8 = i3;
        if (startRestartGroup.shouldExecute((i8 & 147) != 146, i8 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ListProductViewModel UpdateForcedScreen$lambda$1$lambda$0;
                                UpdateForcedScreen$lambda$1$lambda$0 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$1$lambda$0((CreationExtras) obj2);
                                return UpdateForcedScreen$lambda$1$lambda$0;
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
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ListProductViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(ListProductViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    i4 = 1;
                    i5 = 0;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    listProductViewModel2 = (ListProductViewModel) viewModel;
                    i6 = i8 & (-15);
                    listProductViewModel4 = listProductViewModel2;
                }
                i5 = 0;
                i4 = 1;
                listProductViewModel4 = listProductViewModel2;
                i6 = i8;
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i6 = i8 & (-15);
                    i5 = 0;
                    i4 = 1;
                    listProductViewModel4 = listProductViewModel2;
                }
                i5 = 0;
                i4 = 1;
                listProductViewModel4 = listProductViewModel2;
                i6 = i8;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(157288089, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreen (UpdateForcedScreen.kt:47)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getID_ORIGEN(), Integer.valueOf(i5)), Integer.valueOf(i5), null, startRestartGroup, 48, 2);
            int i9 = i5;
            State collectAsState2 = SnapshotStateKt.collectAsState(listProductViewModel4.getState(), null, startRestartGroup, i9, i4);
            ProvidableCompositionLocal<UriHandler> localUriHandler = CompositionLocalsKt.getLocalUriHandler();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localUriHandler);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final UriHandler uriHandler = (UriHandler) consume;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) consume2;
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(listProductViewModel4) | startRestartGroup.changedInstance(lifecycleOwner);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        DisposableEffectResult UpdateForcedScreen$lambda$10$lambda$9;
                        UpdateForcedScreen$lambda$10$lambda$9 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$10$lambda$9(LifecycleOwner.this, listProductViewModel4, collectAsState, (DisposableEffectScope) obj2);
                        return UpdateForcedScreen$lambda$10$lambda$9;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue3, startRestartGroup, i9);
            VersionDTO versionApp = UpdateForcedScreen$lambda$3(collectAsState2).getVersionApp();
            int i10 = (startRestartGroup.changed(collectAsState2) ? 1 : 0) | ((i6 & 896) == 256 ? 1 : i9);
            UpdateForcedScreenKt$UpdateForcedScreen$3$1 rememberedValue4 = startRestartGroup.rememberedValue();
            if (i10 != 0 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new UpdateForcedScreenKt$UpdateForcedScreen$3$1(navHome, collectAsState2, mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            EffectsKt.LaunchedEffect(versionApp, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, i9);
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(24));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, i9);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1044padding3ABfNKs);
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
            float f = 16;
            listProductViewModel3 = listProductViewModel4;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_update(Res.drawable.INSTANCE), startRestartGroup, i9), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), Dp.m7297constructorimpl(150)), 0L, startRestartGroup, 432, 8);
            TextKt.m2803Text4IGK_g(Strings.titulo_nueva_actulizacion, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 199734, 0, 130516);
            TextKt.m2803Text4IGK_g(Strings.mensaje_dialogo_version_importante, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3126, 0, 130548);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), startRestartGroup, 6);
            Modifier m1046paddingVpY3zN4$default = PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(8), 1, null);
            long m8374getBlue9000d7_KjU = ColorsApp.INSTANCE.m8374getBlue9000d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance = startRestartGroup.changedInstance(uriHandler);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (!changedInstance) {
                obj = rememberedValue5;
            }
            Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit UpdateForcedScreen$lambda$14$lambda$13$lambda$12;
                    UpdateForcedScreen$lambda$14$lambda$13$lambda$12 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$14$lambda$13$lambda$12(UriHandler.this, mutableState);
                    return UpdateForcedScreen$lambda$14$lambda$13$lambda$12;
                }
            };
            startRestartGroup.updateRememberedValue(function0);
            obj = function0;
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_actualizar, null, null, false, false, m1046paddingVpY3zN4$default, m8374getBlue9000d7_KjU, m8385getWhite0d7_KjU, 24, 16, (Function0) obj, startRestartGroup, 920322054, 0, 30);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(32)), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            listProductViewModel3 = listProductViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final ListProductViewModel listProductViewModel5 = listProductViewModel3;
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit UpdateForcedScreen$lambda$15;
                    UpdateForcedScreen$lambda$15 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$15(ListProductViewModel.this, dataUser, navHome, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    return UpdateForcedScreen$lambda$15;
                }
            });
        }
    }

    private static final String UpdateForcedScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult UpdateForcedScreen$lambda$10$lambda$9(LifecycleOwner lifecycleOwner, final ListProductViewModel listProductViewModel, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                UpdateForcedScreenKt.UpdateForcedScreen$lambda$10$lambda$9$lambda$7(ListProductViewModel.this, state, lifecycleOwner2, event);
            }
        };
        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$UpdateForcedScreen$lambda$10$lambda$9$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Lifecycle.this.removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateForcedScreen$lambda$10$lambda$9$lambda$7(ListProductViewModel listProductViewModel, State state, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_RESUME || UpdateForcedScreen$lambda$2(state) <= 0) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[OriginToken.INSTANCE.getOrigin(UpdateForcedScreen$lambda$2(state)).ordinal()];
        if (i == 1) {
            listProductViewModel.getValidaVersion("1.2.20", UpdateForcedScreen$lambda$2(state));
        } else {
            if (i != 2) {
                return;
            }
            listProductViewModel.getValidaVersion("1.2.20", UpdateForcedScreen$lambda$2(state));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateForcedScreen$lambda$14$lambda$13$lambda$12(UriHandler uriHandler, MutableState mutableState) {
        if (!StringsKt.isBlank(UpdateForcedScreen$lambda$5(mutableState))) {
            uriHandler.openUri(UpdateForcedScreen$lambda$5(mutableState));
        }
        return Unit.INSTANCE;
    }

    private static final int UpdateForcedScreen$lambda$2(State<Integer> state) {
        return state.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LisProductState UpdateForcedScreen$lambda$3(State<LisProductState> state) {
        return state.getValue();
    }
}
