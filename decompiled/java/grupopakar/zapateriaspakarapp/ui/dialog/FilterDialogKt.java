package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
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
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.utils.UtilFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: FilterDialog.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a½\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\b2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\b2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"FilterDialog", "", "selectedMarcas", "", "", "selectedColores", "selectedTipos", "onMarcaChange", "Lkotlin/Function1;", "onColorChange", "onTipoChange", "productos", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "minPrecio", "", "maxPrecio", "onPrecioChange", "Lkotlin/Function2;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "composeApp_release", "expandedMarca", "", "expandedColor", "expandedTipo", "minPrecioState", "maxPrecioState", "showPlusMarcas", "showPlusTipo", "showPlusColores"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FilterDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$62(List list, List list2, List list3, Function1 function1, Function1 function12, Function1 function13, List list4, float f, float f2, Function2 function2, int i, Composer composer, int i2) {
        FilterDialog(list, list2, list3, function1, function12, function13, list4, f, f2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker] */
    public static final void FilterDialog(final List<String> selectedMarcas, final List<String> selectedColores, final List<String> selectedTipos, final Function1<? super List<String>, Unit> onMarcaChange, final Function1<? super List<String>, Unit> onColorChange, final Function1<? super List<String>, Unit> onTipoChange, final List<ProductDTO> productos, final float f, final float f2, final Function2<? super Float, ? super Float, Unit> onPrecioChange, Composer composer, final int i) {
        Composer composer2;
        MutableState mutableState;
        MutableState mutableState2;
        int i2;
        MutableState mutableState3;
        MutableState mutableState4;
        final MutableState mutableState5;
        int i3;
        ?? r4;
        List<ProductDTO> list;
        int i4;
        int i5;
        final MutableState mutableState6;
        boolean z;
        Intrinsics.checkNotNullParameter(selectedMarcas, "selectedMarcas");
        Intrinsics.checkNotNullParameter(selectedColores, "selectedColores");
        Intrinsics.checkNotNullParameter(selectedTipos, "selectedTipos");
        Intrinsics.checkNotNullParameter(onMarcaChange, "onMarcaChange");
        Intrinsics.checkNotNullParameter(onColorChange, "onColorChange");
        Intrinsics.checkNotNullParameter(onTipoChange, "onTipoChange");
        Intrinsics.checkNotNullParameter(productos, "productos");
        Intrinsics.checkNotNullParameter(onPrecioChange, "onPrecioChange");
        Composer startRestartGroup = composer.startRestartGroup(843507990);
        int i6 = (i & 6) == 0 ? (startRestartGroup.changedInstance(selectedMarcas) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= startRestartGroup.changedInstance(selectedColores) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= startRestartGroup.changedInstance(selectedTipos) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i6 |= startRestartGroup.changedInstance(onMarcaChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= startRestartGroup.changedInstance(onColorChange) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i6 |= startRestartGroup.changedInstance(onTipoChange) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i6 |= startRestartGroup.changedInstance(productos) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= startRestartGroup.changed(f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i6 |= startRestartGroup.changed(f2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i6 |= startRestartGroup.changedInstance(onPrecioChange) ? 536870912 : 268435456;
        }
        int i7 = i6;
        if (!startRestartGroup.shouldExecute((306783379 & i7) != 306783378, i7 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(843507990, i7, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog (FilterDialog.kt:50)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState8 = (MutableState) rememberedValue2;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState8;
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            } else {
                mutableState = mutableState8;
            }
            MutableState mutableState9 = (MutableState) rememberedValue3;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState9;
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            } else {
                mutableState2 = mutableState9;
            }
            final MutableState mutableState10 = (MutableState) rememberedValue4;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f2), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState11 = (MutableState) rememberedValue5;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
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
            boolean z2 = (1879048192 & i7) == 536870912;
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FilterDialog$lambda$61$lambda$16$lambda$15;
                        FilterDialog$lambda$61$lambda$16$lambda$15 = FilterDialogKt.FilterDialog$lambda$61$lambda$16$lambda$15(Function2.this, mutableState10, mutableState11, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                        return FilterDialog$lambda$61$lambda$16$lambda$15;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.PriceSelector(f, f2, (Function2) rememberedValue6, startRestartGroup, (i7 >> 21) & WebSocketProtocol.PAYLOAD_SHORT);
            boolean FilterDialog$lambda$1 = FilterDialog$lambda$1(mutableState7);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$18$lambda$17;
                        FilterDialog$lambda$61$lambda$18$lambda$17 = FilterDialogKt.FilterDialog$lambda$61$lambda$18$lambda$17(MutableState.this);
                        return FilterDialog$lambda$61$lambda$18$lambda$17;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComponentsKt.SectionDesplegable(FilterDialog$lambda$1, "Marca", (Function0) rememberedValue7, startRestartGroup, 432);
            List<ProductDTO> list2 = productos;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (hashSet.add(((ProductDTO) obj).getNombreMarca())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((ProductDTO) it.next()).getNombreMarca());
            }
            final ArrayList arrayList4 = arrayList3;
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState12 = (MutableState) rememberedValue8;
            final List take = FilterDialog$lambda$61$lambda$22(mutableState12) ? arrayList4 : CollectionsKt.take(arrayList4, 10);
            if (!FilterDialog$lambda$1(mutableState7)) {
                i2 = i7;
                composer2 = startRestartGroup;
                mutableState3 = mutableState;
                mutableState4 = mutableState2;
                composer2.startReplaceGroup(236339714);
            } else {
                startRestartGroup.startReplaceGroup(239559901);
                GridCells.Adaptive adaptive = new GridCells.Adaptive(Dp.m7297constructorimpl(MenuKt.InTransitionDuration), null);
                float f3 = 4;
                PaddingValues m1037PaddingValues0680j_4 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f3));
                Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
                Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
                GridCells.Adaptive adaptive2 = adaptive;
                Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_42;
                Arrangement.HorizontalOrVertical horizontalOrVertical2 = m925spacedBy0680j_4;
                boolean changedInstance = startRestartGroup.changedInstance(take) | startRestartGroup.changedInstance(arrayList4) | startRestartGroup.changedInstance(selectedMarcas) | ((i7 & 7168) == 2048);
                Object rememberedValue9 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState;
                    mutableState4 = mutableState2;
                    i2 = i7;
                    composer2 = startRestartGroup;
                    rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit FilterDialog$lambda$61$lambda$31$lambda$30;
                            FilterDialog$lambda$61$lambda$31$lambda$30 = FilterDialogKt.FilterDialog$lambda$61$lambda$31$lambda$30(take, arrayList4, selectedMarcas, onMarcaChange, mutableState12, (LazyGridScope) obj2);
                            return FilterDialog$lambda$61$lambda$31$lambda$30;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue9);
                } else {
                    i2 = i7;
                    composer2 = startRestartGroup;
                    mutableState3 = mutableState;
                    mutableState4 = mutableState2;
                }
                LazyGridDslKt.LazyVerticalGrid(adaptive2, null, null, m1037PaddingValues0680j_4, false, horizontalOrVertical, horizontalOrVertical2, null, false, null, (Function1) rememberedValue9, composer2, 1772544, 0, 918);
            }
            composer2.endReplaceGroup();
            boolean FilterDialog$lambda$7 = FilterDialog$lambda$7(mutableState4);
            Object rememberedValue10 = composer2.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                mutableState5 = mutableState4;
                rememberedValue10 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$33$lambda$32;
                        FilterDialog$lambda$61$lambda$33$lambda$32 = FilterDialogKt.FilterDialog$lambda$61$lambda$33$lambda$32(MutableState.this);
                        return FilterDialog$lambda$61$lambda$33$lambda$32;
                    }
                };
                composer2.updateRememberedValue(rememberedValue10);
            } else {
                mutableState5 = mutableState4;
            }
            ComponentsKt.SectionDesplegable(FilterDialog$lambda$7, Strings.lb_filtro_tipo, (Function0) rememberedValue10, composer2, 432);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : list2) {
                if (hashSet2.add(((ProductDTO) obj2).getTipo())) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                String tipo = ((ProductDTO) it2.next()).getTipo();
                if (tipo != null) {
                    arrayList6.add(tipo);
                }
            }
            final ArrayList arrayList7 = arrayList6;
            Object rememberedValue11 = composer2.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                r4 = 0;
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer2.updateRememberedValue(rememberedValue11);
            } else {
                i3 = 2;
                r4 = 0;
            }
            final MutableState mutableState13 = (MutableState) rememberedValue11;
            List take2 = FilterDialog$lambda$61$lambda$37(mutableState13) ? arrayList7 : CollectionsKt.take(arrayList7, 10);
            if (!FilterDialog$lambda$7(mutableState5)) {
                list = productos;
                i4 = MenuKt.InTransitionDuration;
                i5 = 4;
                composer2.startReplaceGroup(236339714);
            } else {
                composer2.startReplaceGroup(241546319);
                GridCells.Adaptive adaptive3 = new GridCells.Adaptive(Dp.m7297constructorimpl(MenuKt.InTransitionDuration), r4);
                i5 = 4;
                float f4 = 4;
                PaddingValues m1037PaddingValues0680j_42 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f4));
                Arrangement.HorizontalOrVertical m925spacedBy0680j_43 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f4));
                GridCells.Adaptive adaptive4 = adaptive3;
                Arrangement.HorizontalOrVertical m925spacedBy0680j_44 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f4));
                Arrangement.HorizontalOrVertical horizontalOrVertical3 = m925spacedBy0680j_43;
                boolean changedInstance2 = composer2.changedInstance(take2) | composer2.changedInstance(arrayList7) | composer2.changedInstance(selectedTipos) | ((i2 & 458752) == 131072) | composer2.changedInstance(arrayList4);
                Object rememberedValue12 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    final List list3 = take2;
                    list = productos;
                    i4 = MenuKt.InTransitionDuration;
                    Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit FilterDialog$lambda$61$lambda$46$lambda$45;
                            FilterDialog$lambda$61$lambda$46$lambda$45 = FilterDialogKt.FilterDialog$lambda$61$lambda$46$lambda$45(list3, arrayList4, arrayList7, selectedTipos, onTipoChange, mutableState13, (LazyGridScope) obj3);
                            return FilterDialog$lambda$61$lambda$46$lambda$45;
                        }
                    };
                    composer2.updateRememberedValue(function1);
                    rememberedValue12 = function1;
                } else {
                    list = productos;
                    i4 = MenuKt.InTransitionDuration;
                }
                LazyGridDslKt.LazyVerticalGrid(adaptive4, null, null, m1037PaddingValues0680j_42, false, m925spacedBy0680j_44, horizontalOrVertical3, null, false, null, (Function1) rememberedValue12, composer2, 1772544, 0, 918);
            }
            composer2.endReplaceGroup();
            boolean FilterDialog$lambda$4 = FilterDialog$lambda$4(mutableState3);
            Object rememberedValue13 = composer2.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                mutableState6 = mutableState3;
                rememberedValue13 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$48$lambda$47;
                        FilterDialog$lambda$61$lambda$48$lambda$47 = FilterDialogKt.FilterDialog$lambda$61$lambda$48$lambda$47(MutableState.this);
                        return FilterDialog$lambda$61$lambda$48$lambda$47;
                    }
                };
                composer2.updateRememberedValue(rememberedValue13);
            } else {
                mutableState6 = mutableState3;
            }
            ComponentsKt.SectionDesplegable(FilterDialog$lambda$4, "Color", (Function0) rememberedValue13, composer2, 432);
            final List<Pair<String, String>> obtenerColores = UtilFilter.INSTANCE.obtenerColores(list);
            Object rememberedValue14 = composer2.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                z = false;
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, r4, i3, r4);
                composer2.updateRememberedValue(rememberedValue14);
            } else {
                z = false;
            }
            final MutableState mutableState14 = (MutableState) rememberedValue14;
            List<Pair<String, String>> take3 = FilterDialog$lambda$61$lambda$50(mutableState14) ? obtenerColores : CollectionsKt.take(obtenerColores, 10);
            if (!FilterDialog$lambda$4(mutableState6)) {
                composer2.startReplaceGroup(236339714);
            } else {
                composer2.startReplaceGroup(243526785);
                GridCells.Adaptive adaptive5 = new GridCells.Adaptive(Dp.m7297constructorimpl(i4), r4);
                float f5 = i5;
                PaddingValues m1037PaddingValues0680j_43 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f5));
                Arrangement.HorizontalOrVertical m925spacedBy0680j_45 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f5));
                GridCells.Adaptive adaptive6 = adaptive5;
                Arrangement.HorizontalOrVertical m925spacedBy0680j_46 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f5));
                Arrangement.HorizontalOrVertical horizontalOrVertical4 = m925spacedBy0680j_45;
                boolean changedInstance3 = composer2.changedInstance(take3) | composer2.changedInstance(obtenerColores) | composer2.changedInstance(selectedColores) | ((i2 & 57344) != 16384 ? z : true) | composer2.changedInstance(arrayList4);
                Object rememberedValue15 = composer2.rememberedValue();
                if (changedInstance3 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    final List<Pair<String, String>> list4 = take3;
                    rememberedValue15 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit FilterDialog$lambda$61$lambda$60$lambda$59;
                            FilterDialog$lambda$61$lambda$60$lambda$59 = FilterDialogKt.FilterDialog$lambda$61$lambda$60$lambda$59(list4, arrayList4, obtenerColores, selectedColores, onColorChange, mutableState14, (LazyGridScope) obj3);
                            return FilterDialog$lambda$61$lambda$60$lambda$59;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue15);
                }
                LazyGridDslKt.LazyVerticalGrid(adaptive6, null, null, m1037PaddingValues0680j_43, false, m925spacedBy0680j_46, horizontalOrVertical4, null, false, null, (Function1) rememberedValue15, composer2, 1772544, 0, 918);
            }
            composer2.endReplaceGroup();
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
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit FilterDialog$lambda$62;
                    FilterDialog$lambda$62 = FilterDialogKt.FilterDialog$lambda$62(selectedMarcas, selectedColores, selectedTipos, onMarcaChange, onColorChange, onTipoChange, productos, f, f2, onPrecioChange, i, (Composer) obj3, ((Integer) obj4).intValue());
                    return FilterDialog$lambda$62;
                }
            });
        }
    }

    private static final boolean FilterDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FilterDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FilterDialog$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void FilterDialog$lambda$11(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final void FilterDialog$lambda$14(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$16$lambda$15(Function2 function2, MutableState mutableState, MutableState mutableState2, float f, float f2) {
        FilterDialog$lambda$11(mutableState, f);
        FilterDialog$lambda$14(mutableState2, f2);
        function2.invoke(Float.valueOf(f), Float.valueOf(f2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$18$lambda$17(MutableState mutableState) {
        FilterDialog$lambda$2(mutableState, !FilterDialog$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    private static final boolean FilterDialog$lambda$61$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$61$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$31$lambda$30(List list, final List list2, final List list3, final Function1 function1, final MutableState mutableState, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default(LazyVerticalGrid, list.size(), null, null, null, ComposableLambdaKt.composableLambdaInstance(-702260160, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26;
                FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26 = FilterDialogKt.FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26(list2, list3, function1, (LazyGridItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26;
            }
        }), 14, null);
        if (list2.size() > 9) {
            LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(1849373940, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29;
                    FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29 = FilterDialogKt.FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29(MutableState.this, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29;
                }
            }), 7, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26(List list, final List list2, final Function1 function1, LazyGridItemScope items, int i, Composer composer, int i2) {
        int i3;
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
                ComposerKt.traceEventStart(-702260160, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:81)");
            }
            final String str = (String) list.get(i);
            final boolean contains = list2.contains(str);
            Util util = Util.INSTANCE;
            float f = 4;
            float f2 = 8;
            Modifier clip = ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)));
            boolean changed = composer.changed(function1) | composer.changed(contains) | composer.changedInstance(list2) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26$lambda$25$lambda$24;
                        FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26$lambda$25$lambda$24 = FilterDialogKt.FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26$lambda$25$lambda$24(Function1.this, contains, list2, str);
                        return FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier onClick = util.onClick(clip, null, (Function0) rememberedValue, composer, 3072, 1);
            ColorsApp colorsApp = ColorsApp.INSTANCE;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(onClick, contains ? colorsApp.m8373getBlackPrimary0d7_KjU() : colorsApp.m8385getWhite0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f));
            ColorsApp colorsApp2 = ColorsApp.INSTANCE;
            TextKt.m2803Text4IGK_g(str, m1044padding3ABfNKs, contains ? colorsApp2.m8385getWhite0d7_KjU() : colorsApp2.m8373getBlackPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$26$lambda$25$lambda$24(Function1 function1, boolean z, List list, String str) {
        function1.invoke(z ? CollectionsKt.minus(list, str) : CollectionsKt.plus((Collection<? extends String>) list, str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29(final MutableState mutableState, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1849373940, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:101)");
            }
            String str = FilterDialog$lambda$61$lambda$22(mutableState) ? Strings.lb_mostrar_menos : Strings.accion_ver_mas;
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27;
                        FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27 = FilterDialogKt.FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(MutableState.this);
                        return FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            TextKt.m2803Text4IGK_g(str, PaddingKt.m1044padding3ABfNKs(util.onClick(companion, null, (Function0) rememberedValue, composer, 3462, 1), Dp.m7297constructorimpl(4)), m8375getBluePrimary0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(MutableState mutableState) {
        FilterDialog$lambda$61$lambda$23(mutableState, !FilterDialog$lambda$61$lambda$22(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$33$lambda$32(MutableState mutableState) {
        FilterDialog$lambda$8(mutableState, !FilterDialog$lambda$7(mutableState));
        return Unit.INSTANCE;
    }

    private static final boolean FilterDialog$lambda$61$lambda$37(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$61$lambda$38(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$46$lambda$45(List list, List list2, final List list3, final List list4, final Function1 function1, final MutableState mutableState, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default(LazyVerticalGrid, list.size(), null, null, null, ComposableLambdaKt.composableLambdaInstance(624908009, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41;
                FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41 = FilterDialogKt.FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41(list3, list4, function1, (LazyGridItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41;
            }
        }), 14, null);
        if (list2.size() > 9) {
            LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(318952093, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44;
                    FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44 = FilterDialogKt.FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44(MutableState.this, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44;
                }
            }), 7, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41(List list, final List list2, final Function1 function1, LazyGridItemScope items, int i, Composer composer, int i2) {
        int i3;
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
                ComposerKt.traceEventStart(624908009, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:122)");
            }
            final String str = (String) list.get(i);
            final boolean contains = list2.contains(str);
            Util util = Util.INSTANCE;
            float f = 4;
            float f2 = 8;
            Modifier clip = ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)));
            boolean changed = composer.changed(function1) | composer.changed(contains) | composer.changedInstance(list2) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41$lambda$40$lambda$39;
                        FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41$lambda$40$lambda$39 = FilterDialogKt.FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41$lambda$40$lambda$39(Function1.this, contains, list2, str);
                        return FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41$lambda$40$lambda$39;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier onClick = util.onClick(clip, null, (Function0) rememberedValue, composer, 3072, 1);
            ColorsApp colorsApp = ColorsApp.INSTANCE;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(onClick, contains ? colorsApp.m8373getBlackPrimary0d7_KjU() : colorsApp.m8385getWhite0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f));
            ColorsApp colorsApp2 = ColorsApp.INSTANCE;
            TextKt.m2803Text4IGK_g(str, m1044padding3ABfNKs, contains ? colorsApp2.m8385getWhite0d7_KjU() : colorsApp2.m8373getBlackPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$41$lambda$40$lambda$39(Function1 function1, boolean z, List list, String str) {
        function1.invoke(z ? CollectionsKt.minus(list, str) : CollectionsKt.plus((Collection<? extends String>) list, str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44(final MutableState mutableState, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(318952093, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:140)");
            }
            String str = FilterDialog$lambda$61$lambda$37(mutableState) ? Strings.lb_mostrar_menos : Strings.accion_ver_mas;
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42;
                        FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42 = FilterDialogKt.FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42(MutableState.this);
                        return FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            TextKt.m2803Text4IGK_g(str, PaddingKt.m1044padding3ABfNKs(util.onClick(companion, null, (Function0) rememberedValue, composer, 3462, 1), Dp.m7297constructorimpl(4)), m8375getBluePrimary0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42(MutableState mutableState) {
        FilterDialog$lambda$61$lambda$38(mutableState, !FilterDialog$lambda$61$lambda$37(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$48$lambda$47(MutableState mutableState) {
        FilterDialog$lambda$5(mutableState, !FilterDialog$lambda$4(mutableState));
        return Unit.INSTANCE;
    }

    private static final boolean FilterDialog$lambda$61$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FilterDialog$lambda$61$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$60$lambda$59(List list, List list2, final List list3, final List list4, final Function1 function1, final MutableState mutableState, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default(LazyVerticalGrid, list.size(), null, null, null, ComposableLambdaKt.composableLambdaInstance(-1551008312, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55;
                FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55 = FilterDialogKt.FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55(list3, list4, function1, (LazyGridItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55;
            }
        }), 14, null);
        if (list2.size() > 9) {
            LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1856964228, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58;
                    FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58 = FilterDialogKt.FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58(MutableState.this, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58;
                }
            }), 7, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55(List list, final List list2, final Function1 function1, LazyGridItemScope items, int i, Composer composer, int i2) {
        int i3;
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
                ComposerKt.traceEventStart(-1551008312, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:162)");
            }
            Pair pair = (Pair) list.get(i);
            String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            final boolean contains = list2.contains(str2);
            Util util = Util.INSTANCE;
            float f = 4;
            float f2 = 8;
            Modifier clip = ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f2)));
            boolean changed = composer.changed(function1) | composer.changed(contains) | composer.changedInstance(list2) | composer.changed(str2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55$lambda$53$lambda$52;
                        FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55$lambda$53$lambda$52 = FilterDialogKt.FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55$lambda$53$lambda$52(Function1.this, contains, list2, str2);
                        return FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55$lambda$53$lambda$52;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier onClick = util.onClick(clip, null, (Function0) rememberedValue, composer, 3072, 1);
            ColorsApp colorsApp = ColorsApp.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(onClick, contains ? colorsApp.m8373getBlackPrimary0d7_KjU() : colorsApp.m8385getWhite0d7_KjU(), null, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            BoxKt.Box(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(30)), Util.INSTANCE.m8591hexToColorvNxB06k(str), null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), composer, 6);
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
            ColorsApp colorsApp2 = ColorsApp.INSTANCE;
            TextKt.m2803Text4IGK_g(str2, m1044padding3ABfNKs, contains ? colorsApp2.m8385getWhite0d7_KjU() : colorsApp2.m8373getBlackPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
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
    public static final Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$55$lambda$53$lambda$52(Function1 function1, boolean z, List list, String str) {
        function1.invoke(z ? CollectionsKt.minus(list, str) : CollectionsKt.plus((Collection<? extends String>) list, str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58(final MutableState mutableState, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1856964228, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterDialog.kt:186)");
            }
            String str = FilterDialog$lambda$61$lambda$50(mutableState) ? Strings.lb_mostrar_menos : Strings.accion_ver_mas;
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56;
                        FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56 = FilterDialogKt.FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56(MutableState.this);
                        return FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            TextKt.m2803Text4IGK_g(str, PaddingKt.m1044padding3ABfNKs(util.onClick(companion, null, (Function0) rememberedValue, composer, 3462, 1), Dp.m7297constructorimpl(4)), m8375getBluePrimary0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterDialog$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56(MutableState mutableState) {
        FilterDialog$lambda$61$lambda$51(mutableState, !FilterDialog$lambda$61$lambda$50(mutableState));
        return Unit.INSTANCE;
    }
}
