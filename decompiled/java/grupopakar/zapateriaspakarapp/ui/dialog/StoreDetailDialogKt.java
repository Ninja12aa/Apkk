package com.grupopakar.zapateriaspakarapp.ui.dialog;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import coil3.compose.SingletonAsyncImagePainterKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: StoreDetailDialog.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"StoreDetailDialog", "", "store", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "showAddBag", "", "showPayNow", "navigatePaymentMethod", "Lkotlin/Function1;", "", "navigateMaps", "Lkotlin/Function2;", "", "saveStore", "addBagStore", "(Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoreDetailDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreDetailDialog$lambda$11(StoreDTO storeDTO, boolean z, boolean z2, Function1 function1, Function2 function2, Function2 function22, Function2 function23, int i, int i2, Composer composer, int i3) {
        StoreDetailDialog(storeDTO, z, z2, function1, function2, function22, function23, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StoreDetailDialog(StoreDTO storeDTO, boolean z, boolean z2, final Function1<? super String, Unit> navigatePaymentMethod, final Function2<? super Double, ? super Double, Unit> navigateMaps, final Function2<? super String, ? super String, Unit> saveStore, final Function2<? super String, ? super String, Unit> addBagStore, Composer composer, final int i, final int i2) {
        final StoreDTO storeDTO2;
        int i3;
        int i4;
        int i5;
        final boolean z3;
        boolean z4;
        ScopeUpdateScope endRestartGroup;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        Intrinsics.checkNotNullParameter(navigateMaps, "navigateMaps");
        Intrinsics.checkNotNullParameter(saveStore, "saveStore");
        Intrinsics.checkNotNullParameter(addBagStore, "addBagStore");
        Composer startRestartGroup = composer.startRestartGroup(-864879826);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            storeDTO2 = storeDTO;
        } else if ((i & 6) == 0) {
            storeDTO2 = storeDTO;
            i3 = (startRestartGroup.changedInstance(storeDTO2) ? 4 : 2) | i;
        } else {
            storeDTO2 = storeDTO;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigatePaymentMethod) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateMaps) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(saveStore) ? 131072 : 65536;
                }
                if ((1572864 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(addBagStore) ? 1048576 : 524288;
                }
                i5 = i3;
                if (!startRestartGroup.shouldExecute((599187 & i5) != 599186, i5 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    z3 = z;
                    z4 = z2;
                } else {
                    if (i8 != 0) {
                        storeDTO2 = null;
                    }
                    z3 = i9 != 0 ? false : z;
                    z4 = i4 != 0 ? false : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-864879826, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialog (StoreDetailDialog.kt:47)");
                    }
                    float f = 16;
                    Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 0.0f, 0.0f, 12, null));
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m552backgroundbw27NRU);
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
                    if (storeDTO2 != null) {
                        startRestartGroup.startReplaceGroup(-777646549);
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ImageKt.Image(SingletonAsyncImagePainterKt.m8028rememberAsyncImagePainterMqRF_0(ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(storeDTO2.getFotoFachada()), true).build(), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_loading(Res.drawable.INSTANCE), startRestartGroup, 0), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_warning(Res.drawable.INSTANCE), startRestartGroup, 0), null, null, null, null, null, 0, startRestartGroup, 0, 504), (String) null, SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(200)), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, startRestartGroup, 25008, LocationRequestCompat.QUALITY_LOW_POWER);
                        if (z4) {
                            startRestartGroup.startReplaceGroup(-777039476);
                            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8));
                            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                            boolean changedInstance = ((i5 & 7168) == 2048) | startRestartGroup.changedInstance(storeDTO2);
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit StoreDetailDialog$lambda$10$lambda$1$lambda$0;
                                        StoreDetailDialog$lambda$10$lambda$1$lambda$0 = StoreDetailDialogKt.StoreDetailDialog$lambda$10$lambda$1$lambda$0(Function1.this, storeDTO2);
                                        return StoreDetailDialog$lambda$10$lambda$1$lambda$0;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            i6 = i5;
                            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_select_tienda, null, null, false, false, m1044padding3ABfNKs, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 8, 0, (Function0) rememberedValue, startRestartGroup, 115015686, 0, 542);
                        } else {
                            i6 = i5;
                            startRestartGroup.startReplaceGroup(-780003138);
                        }
                        startRestartGroup.endReplaceGroup();
                        if (z3) {
                            startRestartGroup.startReplaceGroup(-776676218);
                            Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8));
                            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                            boolean changedInstance2 = startRestartGroup.changedInstance(storeDTO2) | ((i6 & 3670016) == 1048576);
                            Object rememberedValue2 = startRestartGroup.rememberedValue();
                            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit StoreDetailDialog$lambda$10$lambda$3$lambda$2;
                                        StoreDetailDialog$lambda$10$lambda$3$lambda$2 = StoreDetailDialogKt.StoreDetailDialog$lambda$10$lambda$3$lambda$2(Function2.this, storeDTO2);
                                        return StoreDetailDialog$lambda$10$lambda$3$lambda$2;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            i7 = 8;
                            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.lb_select_tienda, null, null, false, false, m1044padding3ABfNKs2, m8375getBluePrimary0d7_KjU, m8385getWhite0d7_KjU2, 8, 0, (Function0) rememberedValue2, startRestartGroup, 115015686, 0, 542);
                        } else {
                            i7 = 8;
                            startRestartGroup.startReplaceGroup(-780003138);
                        }
                        startRestartGroup.endReplaceGroup();
                        float f2 = i7;
                        Modifier m1044padding3ABfNKs3 = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2));
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1044padding3ABfNKs3);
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
                        Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
                        Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComponentsKt.m8436FrameTxiJQMabo(storeDTO2.getNombreEstado(), ColorsApp.INSTANCE.m8383getOrange0d7_KjU(), startRestartGroup, 48, 0);
                        SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), startRestartGroup, 6);
                        ComponentsKt.m8436FrameTxiJQMabo(storeDTO2.getTipo(), ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), startRestartGroup, 48, 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        TextKt.m2803Text4IGK_g(storeDTO2.getNombrePublico(), (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3456, 0, 131058);
                        TextKt.m2803Text4IGK_g(storeDTO2.getTelefono(), (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 384, 0, 131066);
                        TextKt.m2803Text4IGK_g(Strings.lb_horario_atencion, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 390, 0, 131066);
                        TextKt.m2803Text4IGK_g(storeDTO2.getHorarioAtencion(), (Modifier) null, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 384, 0, 131066);
                        TextKt.m2803Text4IGK_g(Strings.lb_direccion, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 390, 0, 131066);
                        TextKt.m2803Text4IGK_g(storeDTO2.getDireccion(), (Modifier) null, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 384, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (z3 || z4) {
                            startRestartGroup.startReplaceGroup(-780003138);
                        } else {
                            startRestartGroup.startReplaceGroup(-775449052);
                            ImageVector locationOn = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
                            boolean changedInstance3 = startRestartGroup.changedInstance(storeDTO2) | ((i6 & 57344) == 16384);
                            Object rememberedValue3 = startRestartGroup.rememberedValue();
                            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit StoreDetailDialog$lambda$10$lambda$7$lambda$6;
                                        StoreDetailDialog$lambda$10$lambda$7$lambda$6 = StoreDetailDialogKt.StoreDetailDialog$lambda$10$lambda$7$lambda$6(Function2.this, storeDTO2);
                                        return StoreDetailDialog$lambda$10$lambda$7$lambda$6;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            ComponentsKt.TxClick(locationOn, Strings.lb_ver_maps, (Modifier) null, (Function0<Unit>) rememberedValue3, startRestartGroup, 48, 4);
                            if (UserModel.INSTANCE.getIdUser().length() <= 0) {
                                startRestartGroup.startReplaceGroup(-780003138);
                            } else {
                                startRestartGroup.startReplaceGroup(-775237105);
                                ImageVector locationOn2 = LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault());
                                boolean changedInstance4 = startRestartGroup.changedInstance(storeDTO2) | ((i6 & 458752) == 131072);
                                Object rememberedValue4 = startRestartGroup.rememberedValue();
                                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit StoreDetailDialog$lambda$10$lambda$9$lambda$8;
                                            StoreDetailDialog$lambda$10$lambda$9$lambda$8 = StoreDetailDialogKt.StoreDetailDialog$lambda$10$lambda$9$lambda$8(Function2.this, storeDTO2);
                                            return StoreDetailDialog$lambda$10$lambda$9$lambda$8;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue4);
                                }
                                ComponentsKt.TxClick(locationOn2, Strings.lb_guardar_tienda, (Modifier) null, (Function0<Unit>) rememberedValue4, startRestartGroup, 48, 4);
                            }
                            startRestartGroup.endReplaceGroup();
                        }
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(-780003138);
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final StoreDTO storeDTO3 = storeDTO2;
                    final boolean z5 = z4;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.StoreDetailDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit StoreDetailDialog$lambda$11;
                            StoreDetailDialog$lambda$11 = StoreDetailDialogKt.StoreDetailDialog$lambda$11(StoreDTO.this, z3, z5, navigatePaymentMethod, navigateMaps, saveStore, addBagStore, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return StoreDetailDialog$lambda$11;
                        }
                    });
                    return;
                }
                return;
            }
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((599187 & i5) != 599186, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((599187 & i5) != 599186, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreDetailDialog$lambda$10$lambda$1$lambda$0(Function1 function1, StoreDTO storeDTO) {
        function1.invoke(storeDTO.getIdAlmacen());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreDetailDialog$lambda$10$lambda$3$lambda$2(Function2 function2, StoreDTO storeDTO) {
        function2.invoke(storeDTO.getIdAlmacen(), storeDTO.getDireccion());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreDetailDialog$lambda$10$lambda$7$lambda$6(Function2 function2, StoreDTO storeDTO) {
        function2.invoke(Double.valueOf(storeDTO.getLatitud()), Double.valueOf(storeDTO.getLongitud()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreDetailDialog$lambda$10$lambda$9$lambda$8(Function2 function2, StoreDTO storeDTO) {
        function2.invoke(storeDTO.getIdAlmacen(), storeDTO.getDireccion());
        return Unit.INSTANCE;
    }
}
