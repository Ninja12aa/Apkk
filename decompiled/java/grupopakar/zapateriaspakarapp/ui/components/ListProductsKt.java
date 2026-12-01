package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.ui.dialog.FilterDialogKt;
import com.grupopakar.zapateriaspakarapp.ui.dialog.OrderDialogKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.UtilFilter;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListProducts.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u008e\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\n2K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u0013\u001a®\u0001\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u008a\u008e\u0002²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u008a\u008e\u0002²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"ProductsGrid", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "productos", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "modifier", "Landroidx/compose/ui/Modifier;", "addFavorite", "Lkotlin/Function1;", "navigateProduct", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ProductsSimple", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "onFavoritos", "addBag", "showAddBag", "", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "selectedMarcas", "selectedColores", "selectedTipos", "precioMinimo", "", "precioMaximo", "ordenGuardado"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ListProductsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$55(NavigationViewModel navigationViewModel, List list, Modifier modifier, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        ProductsGrid(navigationViewModel, list, modifier, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$65(LazyListState lazyListState, List list, Modifier modifier, Function1 function1, Function1 function12, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        ProductsSimple(lazyListState, list, modifier, function1, function12, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductsGrid(final NavigationViewModel navigationViewModel, final List<ProductDTO> productos, Modifier modifier, final Function1<? super ProductDTO, Unit> addFavorite, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        MutableState mutableState;
        Double valueOf;
        Double valueOf2;
        MutableState mutableState2;
        int i5;
        Composer composer3;
        int i6;
        final MutableState mutableState3;
        Modifier modifier3;
        List<ProductDTO> list;
        int i7;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(productos, "productos");
        Intrinsics.checkNotNullParameter(addFavorite, "addFavorite");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(1311819618);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(productos) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(addFavorite) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(navigateProduct) ? 16384 : 8192;
            }
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                Modifier modifier4 = i8 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1311819618, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductsGrid (ListProducts.kt:43)");
                }
                Object[] objArr = new Object[0];
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$1$lambda$0;
                            ProductsGrid$lambda$1$lambda$0 = ListProductsKt.ProductsGrid$lambda$1$lambda$0();
                            return ProductsGrid$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Modifier modifier5 = modifier4;
                final MutableState mutableState4 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr, (Saver) null, (String) null, (Function0) rememberedValue, startRestartGroup, 0, 6);
                Object[] objArr2 = new Object[0];
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$5$lambda$4;
                            ProductsGrid$lambda$5$lambda$4 = ListProductsKt.ProductsGrid$lambda$5$lambda$4();
                            return ProductsGrid$lambda$5$lambda$4;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState5 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) rememberedValue2, startRestartGroup, 0, 6);
                Object[] objArr3 = new Object[0];
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$9$lambda$8;
                            ProductsGrid$lambda$9$lambda$8 = ListProductsKt.ProductsGrid$lambda$9$lambda$8();
                            return ProductsGrid$lambda$9$lambda$8;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                MutableState mutableState6 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) rememberedValue3, startRestartGroup, 0, 6);
                List<ProductDTO> list2 = productos;
                Iterator<T> it = list2.iterator();
                if (it.hasNext()) {
                    double precio = ((ProductDTO) it.next()).getPrecio();
                    while (it.hasNext()) {
                        precio = Math.min(precio, ((ProductDTO) it.next()).getPrecio());
                        mutableState6 = mutableState6;
                    }
                    mutableState = mutableState6;
                    valueOf = Double.valueOf(precio);
                } else {
                    mutableState = mutableState6;
                    valueOf = null;
                }
                final float doubleValue = valueOf != null ? (float) valueOf.doubleValue() : 0.0f;
                Iterator<T> it2 = list2.iterator();
                if (it2.hasNext()) {
                    double precio2 = ((ProductDTO) it2.next()).getPrecio();
                    while (it2.hasNext()) {
                        precio2 = Math.max(precio2, ((ProductDTO) it2.next()).getPrecio());
                    }
                    valueOf2 = Double.valueOf(precio2);
                } else {
                    valueOf2 = null;
                }
                final float doubleValue2 = valueOf2 != null ? (float) valueOf2.doubleValue() : 5000.0f;
                Object[] objArr4 = new Object[0];
                boolean changed = startRestartGroup.changed(doubleValue);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$15$lambda$14;
                            ProductsGrid$lambda$15$lambda$14 = ListProductsKt.ProductsGrid$lambda$15$lambda$14(doubleValue);
                            return ProductsGrid$lambda$15$lambda$14;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                final float f = doubleValue;
                final MutableState mutableState7 = mutableState;
                final MutableState mutableState8 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) rememberedValue4, startRestartGroup, 0, 6);
                Object[] objArr5 = new Object[0];
                boolean changed2 = startRestartGroup.changed(doubleValue2);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$19$lambda$18;
                            ProductsGrid$lambda$19$lambda$18 = ListProductsKt.ProductsGrid$lambda$19$lambda$18(doubleValue2);
                            return ProductsGrid$lambda$19$lambda$18;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                final MutableState mutableState9 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) rememberedValue5, startRestartGroup, 0, 6);
                Object[] objArr6 = new Object[0];
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState ProductsGrid$lambda$23$lambda$22;
                            ProductsGrid$lambda$23$lambda$22 = ListProductsKt.ProductsGrid$lambda$23$lambda$22();
                            return ProductsGrid$lambda$23$lambda$22;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                MutableState mutableState10 = (MutableState) RememberSaveableKt.m3907rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) rememberedValue6, startRestartGroup, 0, 6);
                boolean changed3 = startRestartGroup.changed(productos) | startRestartGroup.changed(ProductsGrid$lambda$2(mutableState4)) | startRestartGroup.changed(ProductsGrid$lambda$6(mutableState5)) | startRestartGroup.changed(ProductsGrid$lambda$10(mutableState7)) | startRestartGroup.changed(ProductsGrid$lambda$16(mutableState8)) | startRestartGroup.changed(ProductsGrid$lambda$20(mutableState9)) | startRestartGroup.changed(ProductsGrid$lambda$24(mutableState10));
                Object rememberedValue7 = startRestartGroup.rememberedValue();
                if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState10;
                    i5 = i4;
                    rememberedValue7 = UtilFilter.INSTANCE.ordenarProductos(UtilFilter.INSTANCE.filtrarProductos(productos, ProductsGrid$lambda$6(mutableState5), ProductsGrid$lambda$2(mutableState4), ProductsGrid$lambda$10(mutableState7), ProductsGrid$lambda$16(mutableState8), ProductsGrid$lambda$20(mutableState9)), ProductsGrid$lambda$24(mutableState2));
                    composer3 = startRestartGroup;
                    composer3.updateRememberedValue(rememberedValue7);
                } else {
                    i5 = i4;
                    mutableState2 = mutableState10;
                    composer3 = startRestartGroup;
                }
                List<ProductDTO> ordenarProductos = UtilFilter.INSTANCE.ordenarProductos((List) rememberedValue7, ProductsGrid$lambda$24(mutableState2));
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier5, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, fillMaxSize$default2);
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
                Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                final MutableState mutableState11 = mutableState2;
                boolean changed4 = composer3.changed(mutableState4) | composer3.changed(mutableState5) | composer3.changed(mutableState7) | composer3.changed(mutableState8) | composer3.changed(f) | composer3.changed(mutableState9) | composer3.changed(doubleValue2) | composer3.changed(mutableState11);
                Object rememberedValue8 = composer3.rememberedValue();
                if (changed4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductsGrid$lambda$54$lambda$53$lambda$29$lambda$28;
                            ProductsGrid$lambda$54$lambda$53$lambda$29$lambda$28 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$29$lambda$28(f, doubleValue2, mutableState4, mutableState5, mutableState7, mutableState8, mutableState9, mutableState11);
                            return ProductsGrid$lambda$54$lambda$53$lambda$29$lambda$28;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue8);
                }
                Function0 function0 = (Function0) rememberedValue8;
                boolean changedInstance = composer3.changedInstance(navigationViewModel) | composer3.changed(mutableState4) | composer3.changed(mutableState5) | composer3.changed(mutableState7) | composer3.changedInstance(productos) | composer3.changed(f) | composer3.changed(doubleValue2) | composer3.changed(mutableState8) | composer3.changed(mutableState9);
                Object rememberedValue9 = composer3.rememberedValue();
                if (changedInstance || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    i6 = i5;
                    mutableState3 = mutableState11;
                    modifier3 = modifier5;
                    list = ordenarProductos;
                    i7 = 2;
                    Function0 function02 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39;
                            ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39(NavigationViewModel.this, mutableState4, mutableState5, mutableState7, productos, f, doubleValue2, mutableState8, mutableState9);
                            return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39;
                        }
                    };
                    composer3.updateRememberedValue(function02);
                    rememberedValue9 = function02;
                } else {
                    modifier3 = modifier5;
                    i6 = i5;
                    list = ordenarProductos;
                    mutableState3 = mutableState11;
                    i7 = 2;
                }
                Function0 function03 = (Function0) rememberedValue9;
                boolean changedInstance2 = composer3.changedInstance(navigationViewModel) | composer3.changed(mutableState3);
                Object rememberedValue10 = composer3.rememberedValue();
                if (changedInstance2 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44;
                            ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44(NavigationViewModel.this, mutableState3);
                            return ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue10);
                }
                OptionsBarKt.OptionsBar(function0, function03, (Function0) rememberedValue10, composer3, 0);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer3.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Density density = (Density) consume;
                float f2 = 4;
                float f3 = i7;
                final float anchoScreen = ((SharedConfiguration_androidKt.getAnchoScreen(composer3, 0) - (density.mo695toPx0680j_4(Dp.m7297constructorimpl(f2)) * f3)) - density.mo695toPx0680j_4(Dp.m7297constructorimpl(f2))) / f3;
                if (!list.isEmpty()) {
                    composer3.startReplaceGroup(2143308266);
                    GridCells.Fixed fixed = new GridCells.Fixed(i7);
                    PaddingValues m1037PaddingValues0680j_4 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f2));
                    Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
                    GridCells.Fixed fixed2 = fixed;
                    Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f2));
                    Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
                    final List<ProductDTO> list3 = list;
                    boolean changedInstance3 = composer3.changedInstance(list3) | composer3.changed(anchoScreen) | ((i6 & 57344) == 16384) | ((i6 & 7168) == 2048);
                    Object rememberedValue11 = composer3.rememberedValue();
                    if (changedInstance3 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51;
                                ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51(list3, anchoScreen, navigateProduct, addFavorite, (LazyGridScope) obj);
                                return ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue11);
                    }
                    composer2 = composer3;
                    LazyGridDslKt.LazyVerticalGrid(fixed2, null, null, m1037PaddingValues0680j_4, false, m925spacedBy0680j_42, horizontalOrVertical, null, false, null, (Function1) rememberedValue11, composer2, 1772544, 0, 918);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composer3;
                    composer2.startReplaceGroup(2144041602);
                    ComponentsKt.EmptyScreenMessage(Strings.mensaje_no_coincidencias, InfoKt.getInfo(Icons.INSTANCE.getDefault()), ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 6);
                    composer2.endReplaceGroup();
                }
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ProductsGrid$lambda$55;
                        ProductsGrid$lambda$55 = ListProductsKt.ProductsGrid$lambda$55(NavigationViewModel.this, productos, modifier2, addFavorite, navigateProduct, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ProductsGrid$lambda$55;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    private static final List<String> ProductsGrid$lambda$2(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$5$lambda$4() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    private static final List<String> ProductsGrid$lambda$6(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    private static final List<String> ProductsGrid$lambda$10(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$9$lambda$8() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$15$lambda$14(float f) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f), null, 2, null);
    }

    private static final float ProductsGrid$lambda$16(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void ProductsGrid$lambda$17(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$19$lambda$18(float f) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f), null, 2, null);
    }

    private static final float ProductsGrid$lambda$20(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void ProductsGrid$lambda$21(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProductsGrid$lambda$23$lambda$22() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    private static final String ProductsGrid$lambda$24(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$29$lambda$28(float f, float f2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        mutableState.setValue(CollectionsKt.emptyList());
        mutableState2.setValue(CollectionsKt.emptyList());
        mutableState3.setValue(CollectionsKt.emptyList());
        ProductsGrid$lambda$17(mutableState4, f);
        ProductsGrid$lambda$21(mutableState5, f2);
        mutableState6.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39(NavigationViewModel navigationViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final List list, final float f, final float f2, final MutableState mutableState4, final MutableState mutableState5) {
        navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(35751991, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38;
                ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38(MutableState.this, mutableState2, mutableState3, list, f, f2, mutableState4, mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, List list, float f, float f2, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(35751991, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductsGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ListProducts.kt:85)");
            }
            List<String> ProductsGrid$lambda$2 = ProductsGrid$lambda$2(mutableState);
            List<String> ProductsGrid$lambda$6 = ProductsGrid$lambda$6(mutableState2);
            List<String> ProductsGrid$lambda$10 = ProductsGrid$lambda$10(mutableState3);
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$31$lambda$30;
                        ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$31$lambda$30 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$31$lambda$30(MutableState.this, (List) obj);
                        return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            boolean changed2 = composer.changed(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32;
                        ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32(MutableState.this, (List) obj);
                        return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            boolean changed3 = composer.changed(mutableState3);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34;
                        ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34(MutableState.this, (List) obj);
                        return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function13 = (Function1) rememberedValue3;
            boolean changed4 = composer.changed(mutableState4) | composer.changed(mutableState5);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                        ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(MutableState.this, mutableState5, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                        return ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            FilterDialogKt.FilterDialog(ProductsGrid$lambda$2, ProductsGrid$lambda$6, ProductsGrid$lambda$10, function1, function12, function13, list, f, f2, (Function2) rememberedValue4, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$31$lambda$30(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$33$lambda$32(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(MutableState mutableState, MutableState mutableState2, float f, float f2) {
        ProductsGrid$lambda$17(mutableState, f);
        ProductsGrid$lambda$21(mutableState2, f2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44(final NavigationViewModel navigationViewModel, final MutableState mutableState) {
        navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(1915278614, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43;
                ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43(MutableState.this, navigationViewModel, (Composer) obj, ((Integer) obj2).intValue());
                return ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41(NavigationViewModel navigationViewModel, MutableState mutableState, String criterio) {
        Intrinsics.checkNotNullParameter(criterio, "criterio");
        mutableState.setValue(criterio);
        navigationViewModel.hideBottomSheet();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductsSimple(LazyListState lazyListState, final List<ProductDTO> productos, Modifier modifier, final Function1<? super ProductDTO, Unit> onFavoritos, final Function1<? super ProductDTO, Unit> addBag, boolean z, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i, final int i2) {
        final LazyListState lazyListState2;
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        boolean z3;
        ScopeUpdateScope endRestartGroup;
        LazyListState lazyListState3;
        int i5;
        Modifier modifier4;
        boolean changedInstance;
        Object rememberedValue;
        int i6;
        Intrinsics.checkNotNullParameter(productos, "productos");
        Intrinsics.checkNotNullParameter(onFavoritos, "onFavoritos");
        Intrinsics.checkNotNullParameter(addBag, "addBag");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(610770086);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                lazyListState2 = lazyListState;
                if (startRestartGroup.changed(lazyListState2)) {
                    i6 = 4;
                    i3 = i6 | i;
                }
            } else {
                lazyListState2 = lazyListState;
            }
            i6 = 2;
            i3 = i6 | i;
        } else {
            lazyListState2 = lazyListState;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(productos) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onFavoritos) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(addBag) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 131072 : 65536;
                if ((i & 1572864) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateProduct) ? 1048576 : 524288;
                }
                if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 1) != 0) {
                            i3 &= -15;
                        }
                        lazyListState3 = lazyListState2;
                        i5 = i3;
                        modifier4 = modifier2;
                    } else {
                        if ((i2 & 1) != 0) {
                            lazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                            i3 &= -15;
                        }
                        lazyListState3 = lazyListState2;
                        i5 = i3;
                        modifier4 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                        if (i4 != 0) {
                            z3 = false;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(610770086, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductsSimple (ListProducts.kt:152)");
                            }
                            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(1));
                            changedInstance = startRestartGroup.changedInstance(productos) | ((3670016 & i5) != 1048576) | ((i5 & 7168) != 2048) | ((57344 & i5) != 16384) | ((458752 & i5) == 131072);
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                final boolean z4 = z3;
                                Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit ProductsSimple$lambda$64$lambda$63;
                                        ProductsSimple$lambda$64$lambda$63 = ListProductsKt.ProductsSimple$lambda$64$lambda$63(productos, navigateProduct, onFavoritos, addBag, z4, (LazyListScope) obj);
                                        return ProductsSimple$lambda$64$lambda$63;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(function1);
                                rememberedValue = function1;
                            }
                            composer2 = startRestartGroup;
                            LazyDslKt.LazyColumn(modifier4, lazyListState3, null, false, m925spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer2, ((i5 >> 6) & 14) | 24576 | ((i5 << 3) & 112), 492);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            lazyListState2 = lazyListState3;
                            modifier3 = modifier4;
                        }
                    }
                    z3 = z2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Arrangement.HorizontalOrVertical m925spacedBy0680j_42 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(1));
                    changedInstance = startRestartGroup.changedInstance(productos) | ((3670016 & i5) != 1048576) | ((i5 & 7168) != 2048) | ((57344 & i5) != 16384) | ((458752 & i5) == 131072);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changedInstance) {
                    }
                    final boolean z42 = z3;
                    Function1 function12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit ProductsSimple$lambda$64$lambda$63;
                            ProductsSimple$lambda$64$lambda$63 = ListProductsKt.ProductsSimple$lambda$64$lambda$63(productos, navigateProduct, onFavoritos, addBag, z42, (LazyListScope) obj);
                            return ProductsSimple$lambda$64$lambda$63;
                        }
                    };
                    startRestartGroup.updateRememberedValue(function12);
                    rememberedValue = function12;
                    composer2 = startRestartGroup;
                    LazyDslKt.LazyColumn(modifier4, lazyListState3, null, false, m925spacedBy0680j_42, null, null, false, null, (Function1) rememberedValue, composer2, ((i5 >> 6) & 14) | 24576 | ((i5 << 3) & 112), 492);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    lazyListState2 = lazyListState3;
                    modifier3 = modifier4;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    z3 = z2;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    final boolean z5 = z3;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ProductsSimple$lambda$65;
                            ProductsSimple$lambda$65 = ListProductsKt.ProductsSimple$lambda$65(LazyListState.this, productos, modifier3, onFavoritos, addBag, z5, navigateProduct, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ProductsSimple$lambda$65;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 1572864) == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 1572864) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$64$lambda$63(final List list, final Function3 function3, final Function1 function1, final Function1 function12, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(1218693448, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ProductsSimple$lambda$64$lambda$63$lambda$62;
                ProductsSimple$lambda$64$lambda$63$lambda$62 = ListProductsKt.ProductsSimple$lambda$64$lambda$63$lambda$62(list, function3, function1, function12, z, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return ProductsSimple$lambda$64$lambda$63$lambda$62;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$64$lambda$63$lambda$62(List list, final Function3 function3, final Function1 function1, final Function1 function12, boolean z, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(items) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1218693448, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductsSimple.<anonymous>.<anonymous>.<anonymous> (ListProducts.kt:159)");
            }
            final ProductDTO productDTO = (ProductDTO) list.get(i);
            Modifier animateItem$default = LazyItemScope.animateItem$default(items, Modifier.INSTANCE, null, null, null, 7, null);
            boolean changed = composer.changed(function3) | composer.changedInstance(productDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56;
                        ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56 = ListProductsKt.ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56(Function3.this, productDTO);
                        return ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            boolean changed2 = composer.changed(function1) | composer.changedInstance(productDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$59$lambda$58;
                        ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$59$lambda$58 = ListProductsKt.ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$59$lambda$58(Function1.this, productDTO);
                        return ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$59$lambda$58;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            boolean changed3 = composer.changed(function12) | composer.changedInstance(productDTO);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60;
                        ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60 = ListProductsKt.ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60(Function1.this, productDTO);
                        return ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ProductItemKt.ProductoItemHorizontal(productDTO, 160, function0, function02, (Function0) rememberedValue3, z, animateItem$default, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$57$lambda$56(Function3 function3, ProductDTO productDTO) {
        function3.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$59$lambda$58(Function1 function1, ProductDTO productDTO) {
        function1.invoke(productDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsSimple$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60(Function1 function1, ProductDTO productDTO) {
        function1.invoke(productDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43(final MutableState mutableState, final NavigationViewModel navigationViewModel, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1915278614, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductsGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ListProducts.kt:104)");
            }
            boolean changed = composer.changed(mutableState) | composer.changedInstance(navigationViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41;
                        ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41 = ListProductsKt.ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41(NavigationViewModel.this, mutableState, (String) obj);
                        return ProductsGrid$lambda$54$lambda$53$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            OrderDialogKt.OrderDialog((Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51(final List list, final float f, final Function3 function3, final Function1 function1, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        final ListProductsKt$ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51$$inlined$items$default$1 listProductsKt$ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51$$inlined$items$default$1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ProductDTO productDTO) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ProductDTO) obj);
            }
        };
        LazyVerticalGrid.items(list.size(), null, null, new Function1<Integer, Object>() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$ProductsGrid$lambda$54$lambda$53$lambda$52$lambda$51$$inlined$items$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyGridItemScope lazyGridItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "C542@23993L22:LazyGridDsl.kt#7791vq");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyGridItemScope) ? 4 : 2) | i2;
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
                    ComposerKt.traceEventStart(699646206, i3, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:542)");
                }
                final ProductDTO productDTO = (ProductDTO) list.get(i);
                composer.startReplaceGroup(-1831558750);
                int i4 = (int) f;
                boolean changed = composer.changed(function3) | composer.changedInstance(productDTO);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function3 function32 = function3;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$ProductsGrid$1$1$4$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function32.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                boolean changed2 = composer.changed(function1) | composer.changedInstance(productDTO);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ListProductsKt$ProductsGrid$1$1$4$1$1$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(productDTO);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ProductItemKt.ProductoItem(productDTO, i4, function0, (Function0) rememberedValue2, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
