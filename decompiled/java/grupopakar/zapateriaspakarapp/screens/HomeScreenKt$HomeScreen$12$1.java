package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$12$1", f = "HomeScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$12$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $navUpdateScreen;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<LisProductState> $stateList$delegate;
    final /* synthetic */ UriHandler $uriHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$12$1(Function0<Unit> function0, NavigationViewModel navigationViewModel, State<LisProductState> state, UriHandler uriHandler, Continuation<? super HomeScreenKt$HomeScreen$12$1> continuation) {
        super(2, continuation);
        this.$navUpdateScreen = function0;
        this.$navigationViewModel = navigationViewModel;
        this.$stateList$delegate = state;
        this.$uriHandler = uriHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$12$1(this.$navUpdateScreen, this.$navigationViewModel, this.$stateList$delegate, this.$uriHandler, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$HomeScreen$12$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState HomeScreen$lambda$8;
        LisProductState HomeScreen$lambda$82;
        LisProductState HomeScreen$lambda$83;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(this.$stateList$delegate);
            if (HomeScreen$lambda$8.getVersionApp() != null) {
                HomeScreen$lambda$82 = HomeScreenKt.HomeScreen$lambda$8(this.$stateList$delegate);
                VersionDTO versionApp = HomeScreen$lambda$82.getVersionApp();
                Intrinsics.checkNotNull(versionApp);
                if (versionApp.getUpdate()) {
                    HomeScreen$lambda$83 = HomeScreenKt.HomeScreen$lambda$8(this.$stateList$delegate);
                    VersionDTO versionApp2 = HomeScreen$lambda$83.getVersionApp();
                    Intrinsics.checkNotNull(versionApp2);
                    if (versionApp2.getImportancia()) {
                        this.$navUpdateScreen.invoke();
                    } else {
                        final NavigationViewModel navigationViewModel = this.$navigationViewModel;
                        final State<LisProductState> state = this.$stateList$delegate;
                        final UriHandler uriHandler = this.$uriHandler;
                        navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(1909772946, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$12$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                Unit invokeSuspend$lambda$3;
                                invokeSuspend$lambda$3 = HomeScreenKt$HomeScreen$12$1.invokeSuspend$lambda$3(NavigationViewModel.this, state, uriHandler, (Composer) obj2, ((Integer) obj3).intValue());
                                return invokeSuspend$lambda$3;
                            }
                        }));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit invokeSuspend$lambda$3(final NavigationViewModel navigationViewModel, final State state, final UriHandler uriHandler, Composer composer, int i) {
        LisProductState HomeScreen$lambda$8;
        String str;
        boolean changedInstance;
        Object rememberedValue;
        LisProductState HomeScreen$lambda$82;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1909772946, i, -1, "com.grupopakar.zapateriaspakarapp.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:545)");
            }
            float f = 8;
            Modifier m1046paddingVpY3zN4$default = PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1046paddingVpY3zN4$default);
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
            TextKt.m2803Text4IGK_g(Strings.titulo_nueva_actulizacion, PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(16), 7, null), 0L, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(state);
            if (HomeScreen$lambda$8.getVersionApp() != null) {
                HomeScreen$lambda$82 = HomeScreenKt.HomeScreen$lambda$8(state);
                VersionDTO versionApp = HomeScreen$lambda$82.getVersionApp();
                Intrinsics.checkNotNull(versionApp);
                if (versionApp.getImportancia()) {
                    str = Strings.mensaje_dialogo_version_importante;
                    TextKt.m2803Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                    Modifier m1046paddingVpY3zN4$default2 = PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f), 1, null);
                    long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                    long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                    changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(state) | composer.changedInstance(uriHandler);
                    rememberedValue = composer.rememberedValue();
                    if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$12$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0;
                                invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0 = HomeScreenKt$HomeScreen$12$1.invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0(NavigationViewModel.this, uriHandler, state);
                                return invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_actualizar, null, null, false, false, m1046paddingVpY3zN4$default2, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 24, 8, (Function0) rememberedValue, composer, 920322054, 0, 30);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            str = Strings.mensaje_dialogo_version;
            TextKt.m2803Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            Modifier m1046paddingVpY3zN4$default22 = PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f), 1, null);
            long m8373getBlackPrimary0d7_KjU2 = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(state) | composer.changedInstance(uriHandler);
            rememberedValue = composer.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$12$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0;
                    invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0 = HomeScreenKt$HomeScreen$12$1.invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0(NavigationViewModel.this, uriHandler, state);
                    return invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0;
                }
            };
            composer.updateRememberedValue(rememberedValue);
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_actualizar, null, null, false, false, m1046paddingVpY3zN4$default22, m8373getBlackPrimary0d7_KjU2, m8385getWhite0d7_KjU2, 24, 8, (Function0) rememberedValue, composer, 920322054, 0, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3$lambda$2$lambda$1$lambda$0(NavigationViewModel navigationViewModel, UriHandler uriHandler, State state) {
        LisProductState HomeScreen$lambda$8;
        navigationViewModel.hideBottomSheet();
        HomeScreen$lambda$8 = HomeScreenKt.HomeScreen$lambda$8(state);
        VersionDTO versionApp = HomeScreen$lambda$8.getVersionApp();
        Intrinsics.checkNotNull(versionApp);
        String url = versionApp.getUrl();
        String str = url;
        if (str != null && !StringsKt.isBlank(str)) {
            uriHandler.openUri(url);
        }
        return Unit.INSTANCE;
    }
}
