package com.grupopakar.zapateriaspakarapp.ui.components;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.layout.ContentScale;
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
import androidx.core.location.LocationRequestCompat;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SingletonAsyncImagePainterKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: CollectionImageList.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\u001aÇ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2K\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00010\u000b2K\u0010\u0012\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"CollectionImageList", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "coleccionDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;", "idCliente", "", "navigateListProducts", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "idCollection", "view", "route", "navigateProduct", "shot", "key", "code", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CollectionImageListKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$13(NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, CollectionDTO collectionDTO, String str, Function3 function3, Function3 function32, int i, Composer composer, int i2) {
        CollectionImageList(navigationViewModel, listProductViewModel, collectionDTO, str, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CollectionImageList(final NavigationViewModel navigationViewModel, final ListProductViewModel listProductViewModel, final CollectionDTO coleccionDTO, final String idCliente, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3;
        List<ProductDTO> list;
        int i4;
        int i5;
        Composer composer3;
        boolean z;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(listProductViewModel, "listProductViewModel");
        Intrinsics.checkNotNullParameter(coleccionDTO, "coleccionDTO");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(1468775944);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(listProductViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(coleccionDTO) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(idCliente) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateListProducts) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateProduct) ? 131072 : 65536;
        }
        int i6 = i2;
        if (startRestartGroup.shouldExecute((74899 & i6) != 74898, i6 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1468775944, i6, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageList (CollectionImageList.kt:51)");
            }
            List<ProductDTO> list2 = CollectionImageList$lambda$0(SnapshotStateKt.collectAsState(listProductViewModel.getState(), null, startRestartGroup, 0, 1)).getProductsN().get(String.valueOf(coleccionDTO.getIdColeccion()));
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            List<ProductDTO> list3 = list2;
            int i7 = i6 & 7168;
            boolean changedInstance = startRestartGroup.changedInstance(list3) | startRestartGroup.changedInstance(listProductViewModel) | startRestartGroup.changedInstance(navigationViewModel) | (i7 == 2048) | startRestartGroup.changedInstance(coleccionDTO);
            CollectionImageListKt$CollectionImageList$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                i3 = i6;
                list = list3;
                i4 = 0;
                i5 = i7;
                rememberedValue = new CollectionImageListKt$CollectionImageList$1$1(list3, listProductViewModel, navigationViewModel, idCliente, coleccionDTO, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                list = list3;
                i3 = i6;
                i5 = i7;
                i4 = 0;
            }
            final List<ProductDTO> list4 = list;
            EffectsKt.LaunchedEffect(list4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i4);
            Modifier m1077height3ABfNKs = SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl((float) (SharedConfiguration_androidKt.getAnchoScreen(startRestartGroup, i4) / 1.8d)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, i4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, i4);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1077height3ABfNKs);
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
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AsyncImagePainter m8028rememberAsyncImagePainterMqRF_0 = SingletonAsyncImagePainterKt.m8028rememberAsyncImagePainterMqRF_0(ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(coleccionDTO.getUrl()), true).build(), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_loading(Res.drawable.INSTANCE), startRestartGroup, 0), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_warning(Res.drawable.INSTANCE), startRestartGroup, 0), null, null, null, null, null, 0, startRestartGroup, 0, 504);
            ContentScale crop = ContentScale.INSTANCE.getCrop();
            Util util = Util.INSTANCE;
            float f = 8;
            Modifier clip = ClipKt.clip(RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)));
            if ((i3 & 57344) == 16384) {
                composer3 = startRestartGroup;
                z = true;
            } else {
                composer3 = startRestartGroup;
                z = false;
            }
            boolean changedInstance2 = z | composer3.changedInstance(coleccionDTO);
            Object rememberedValue2 = composer3.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CollectionImageList$lambda$12$lambda$3$lambda$2;
                        CollectionImageList$lambda$12$lambda$3$lambda$2 = CollectionImageListKt.CollectionImageList$lambda$12$lambda$3$lambda$2(Function3.this, coleccionDTO);
                        return CollectionImageList$lambda$12$lambda$3$lambda$2;
                    }
                };
                composer3.updateRememberedValue(rememberedValue2);
            }
            ImageKt.Image(m8028rememberAsyncImagePainterMqRF_0, (String) null, util.onClick(clip, null, rememberedValue2, composer3, 3072, 1), (Alignment) null, crop, 0.0f, (ColorFilter) null, composer3, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, weight$default);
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
            TextKt.m2803Text4IGK_g(coleccionDTO.getTitulo(), PaddingKt.m1044padding3ABfNKs(ColumnScopeInstance.INSTANCE.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), Dp.m7297constructorimpl(4)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer3, 0, 1572864, 65532);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f));
            PaddingValues m1039PaddingValuesYgX7TsA$default = PaddingKt.m1039PaddingValuesYgX7TsA$default(Dp.m7297constructorimpl(f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
            boolean changedInstance3 = composer3.changedInstance(list4) | ((i3 & 458752) == 131072) | composer3.changedInstance(listProductViewModel) | composer3.changedInstance(navigationViewModel) | (i5 == 2048);
            Object rememberedValue3 = composer3.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                composer2 = composer3;
                Function1 function1 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9;
                        CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9 = CollectionImageListKt.CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9(list4, navigateProduct, listProductViewModel, navigationViewModel, idCliente, (LazyListScope) obj);
                        return CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9;
                    }
                };
                composer2.updateRememberedValue(function1);
                rememberedValue3 = function1;
            } else {
                composer2 = composer3;
            }
            LazyDslKt.LazyRow(fillMaxWidth$default, null, m1039PaddingValuesYgX7TsA$default, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue3, composer2, 24966, 490);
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
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CollectionImageList$lambda$13;
                    CollectionImageList$lambda$13 = CollectionImageListKt.CollectionImageList$lambda$13(NavigationViewModel.this, listProductViewModel, coleccionDTO, idCliente, navigateListProducts, navigateProduct, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CollectionImageList$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$12$lambda$3$lambda$2(Function3 function3, CollectionDTO collectionDTO) {
        function3.invoke(Integer.valueOf(collectionDTO.getIdColeccion()), "FILTROS", collectionDTO.getTitulo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9(final List list, final Function3 function3, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final String str, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.items$default(LazyRow, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-835980390, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = CollectionImageListKt.CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(list, function3, listProductViewModel, navigationViewModel, str, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(List list, final Function3 function3, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, final String str, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-835980390, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CollectionImageList.kt:84)");
            }
            final ProductDTO productDTO = (ProductDTO) list.get(i);
            int anchoScreen = (int) (SharedConfiguration_androidKt.getAnchoScreen(composer, 0) / 3.2d);
            boolean changed = composer.changed(function3) | composer.changedInstance(productDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                        CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4 = CollectionImageListKt.CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(Function3.this, productDTO);
                        return CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            boolean changedInstance = composer.changedInstance(productDTO) | composer.changedInstance(listProductViewModel) | composer.changedInstance(navigationViewModel) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CollectionImageListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = CollectionImageListKt.CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(ProductDTO.this, listProductViewModel, navigationViewModel, str);
                        return CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ProductItemKt.ProductoItem(productDTO, anchoScreen, function0, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(Function3 function3, ProductDTO productDTO) {
        function3.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionImageList$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(ProductDTO productDTO, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, String str) {
        if (productDTO.getEsFavorito()) {
            listProductViewModel.deleteFavorite(navigationViewModel, productDTO.getLlave(), str);
        } else {
            listProductViewModel.addFavorite(navigationViewModel, new FavoriteDTO(str, productDTO.getLlave(), productDTO.getCodigo()));
        }
        return Unit.INSTANCE;
    }

    private static final LisProductState CollectionImageList$lambda$0(State<LisProductState> state) {
        return state.getValue();
    }
}
