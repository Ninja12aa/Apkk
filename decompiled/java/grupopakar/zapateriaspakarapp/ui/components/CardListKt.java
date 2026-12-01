package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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

/* compiled from: CardList.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aí\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\r2K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u000f2K\u0010\u0015\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0019\u001aõ\u0001\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\r2K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u000f2K\u0010\u0015\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"CardList", "", "lista", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "titulo", "", "orientation", "sizeImage", "", "showPlus", "", "addFav", "Lkotlin/Function1;", "navigateListProducts", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "idCollection", "view", "route", "navigateProduct", "shot", "key", "code", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "CardListDestacados", "idColeccion", "idCliente", "listProductViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "(Ljava/lang/String;IILjava/lang/String;Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardListKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$19(List list, String str, String str2, int i, boolean z, Function1 function1, Function3 function3, Function3 function32, int i2, int i3, Composer composer, int i4) {
        CardList(list, str, str2, i, z, function1, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$34(String str, int i, int i2, String str2, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, boolean z, Function1 function1, Function3 function3, Function3 function32, int i3, int i4, Composer composer, int i5) {
        CardListDestacados(str, i, i2, str2, listProductViewModel, navigationViewModel, z, function1, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CardList(final List<ProductDTO> lista, final String titulo, String str, final int i, boolean z, final Function1<? super ProductDTO, Unit> addFav, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i2, final int i3) {
        String str2;
        int i4;
        boolean z2;
        Composer composer2;
        final String str3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Composer composer3;
        int i5;
        String str4;
        Intrinsics.checkNotNullParameter(lista, "lista");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(addFav, "addFav");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(387596821);
        int i6 = (i2 & 6) == 0 ? (startRestartGroup.changedInstance(lista) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= startRestartGroup.changed(titulo) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else if ((i2 & 384) == 0) {
            str2 = str;
            i6 |= startRestartGroup.changed(str2) ? 256 : 128;
            if ((i2 & 3072) == 0) {
                i6 |= startRestartGroup.changed(i) ? 2048 : 1024;
            }
            i4 = i3 & 16;
            if (i4 == 0) {
                i6 |= 24576;
            } else if ((i2 & 24576) == 0) {
                z2 = z;
                i6 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i6 |= startRestartGroup.changedInstance(addFav) ? 131072 : 65536;
                }
                if ((i2 & 1572864) == 0) {
                    i6 |= startRestartGroup.changedInstance(navigateListProducts) ? 1048576 : 524288;
                }
                if ((i2 & 12582912) == 0) {
                    i6 |= startRestartGroup.changedInstance(navigateProduct) ? 8388608 : 4194304;
                }
                if (!startRestartGroup.shouldExecute((i6 & 4793491) != 4793490, i6 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    str3 = str2;
                    z3 = z2;
                } else {
                    String str5 = i7 != 0 ? Strings.lb_horizontal : str2;
                    boolean z4 = i4 != 0 ? true : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(387596821, i6, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardList (CardList.kt:43)");
                    }
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                    Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentHeight$default);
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
                    Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    float f = 8;
                    float f2 = 0;
                    int i8 = i6;
                    String str6 = str5;
                    TextKt.m2803Text4IGK_g(titulo, PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, (i6 >> 3) & 14, 0, 131068);
                    if (z4) {
                        composer3 = startRestartGroup;
                        composer3.startReplaceGroup(919970455);
                        Util util = Util.INSTANCE;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean z5 = ((3670016 & i8) == 1048576) | ((i8 & 112) == 32);
                        Object rememberedValue = composer3.rememberedValue();
                        if (z5 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit CardList$lambda$18$lambda$2$lambda$1$lambda$0;
                                    CardList$lambda$18$lambda$2$lambda$1$lambda$0 = CardListKt.CardList$lambda$18$lambda$2$lambda$1$lambda$0(Function3.this, titulo);
                                    return CardList$lambda$18$lambda$2$lambda$1$lambda$0;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue);
                        }
                        i5 = i8;
                        TextKt.m2803Text4IGK_g(Strings.accion_ver_mas, PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(rowScopeInstance, util.onClick(companion2, null, rememberedValue, composer3, 3078, 1), 1.0f, false, 2, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7185getRighte0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744447, (DefaultConstructorMarker) null), composer3, 196998, 0, 65496);
                    } else {
                        composer3 = startRestartGroup;
                        i5 = i8;
                        composer3.startReplaceGroup(917870515);
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (Intrinsics.areEqual(str6, Strings.lb_horizontal)) {
                        composer3.startReplaceGroup(124958586);
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        float f3 = 4;
                        Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
                        PaddingValues m1037PaddingValues0680j_4 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f3));
                        Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
                        int i9 = i5;
                        boolean changedInstance = composer3.changedInstance(lista) | ((i9 & 7168) == 2048) | ((29360128 & i9) == 8388608) | ((458752 & i9) == 131072);
                        Object rememberedValue2 = composer3.rememberedValue();
                        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit CardList$lambda$18$lambda$10$lambda$9;
                                    CardList$lambda$18$lambda$10$lambda$9 = CardListKt.CardList$lambda$18$lambda$10$lambda$9(lista, i, navigateProduct, addFav, (LazyListScope) obj);
                                    return CardList$lambda$18$lambda$10$lambda$9;
                                }
                            };
                            composer3.updateRememberedValue(rememberedValue2);
                        }
                        str4 = str6;
                        LazyDslKt.LazyRow(fillMaxWidth$default, null, m1037PaddingValues0680j_4, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue2, composer3, 24966, 490);
                        composer3.endReplaceGroup();
                        composer2 = composer3;
                    } else {
                        str4 = str6;
                        int i10 = i5;
                        int i11 = 131072;
                        int i12 = 8388608;
                        composer3.startReplaceGroup(125778474);
                        if (lista.isEmpty()) {
                            composer3.startReplaceGroup(125795276);
                            ShimmerKt.ShimmerProductHorizontal(null, ShimmerKt.ShimmerAnimation(composer3, 0), 150, 5, composer3, 3456, 1);
                            composer3.endReplaceGroup();
                            composer2 = composer3;
                        } else {
                            composer3.startReplaceGroup(125916548);
                            for (final ProductDTO productDTO : CollectionsKt.take(lista, 5)) {
                                boolean changedInstance2 = ((29360128 & i10) == i12) | composer3.changedInstance(productDTO);
                                Object rememberedValue3 = composer3.rememberedValue();
                                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit CardList$lambda$18$lambda$17$lambda$12$lambda$11;
                                            CardList$lambda$18$lambda$17$lambda$12$lambda$11 = CardListKt.CardList$lambda$18$lambda$17$lambda$12$lambda$11(Function3.this, productDTO);
                                            return CardList$lambda$18$lambda$17$lambda$12$lambda$11;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue3);
                                }
                                Function0 function0 = (Function0) rememberedValue3;
                                boolean changedInstance3 = ((458752 & i10) == i11) | composer3.changedInstance(productDTO);
                                Object rememberedValue4 = composer3.rememberedValue();
                                if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda10
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit CardList$lambda$18$lambda$17$lambda$14$lambda$13;
                                            CardList$lambda$18$lambda$17$lambda$14$lambda$13 = CardListKt.CardList$lambda$18$lambda$17$lambda$14$lambda$13(Function1.this, productDTO);
                                            return CardList$lambda$18$lambda$17$lambda$14$lambda$13;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue4);
                                }
                                Function0 function02 = (Function0) rememberedValue4;
                                Object rememberedValue5 = composer3.rememberedValue();
                                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit unit;
                                            unit = Unit.INSTANCE;
                                            return unit;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue5);
                                }
                                Composer composer4 = composer3;
                                ProductItemKt.ProductoItemHorizontal(productDTO, i, function0, function02, (Function0) rememberedValue5, false, null, composer4, ((i10 >> 6) & 112) | 24576, 96);
                                SpacerKt.Spacer(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(1)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), composer4, 6);
                                composer3 = composer4;
                                i11 = 131072;
                                i12 = 8388608;
                                i10 = i10;
                            }
                            composer2 = composer3;
                            composer2.endReplaceGroup();
                        }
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
                    str3 = str4;
                    z3 = z4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit CardList$lambda$19;
                            CardList$lambda$19 = CardListKt.CardList$lambda$19(lista, titulo, str3, i, z3, addFav, navigateListProducts, navigateProduct, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return CardList$lambda$19;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i6 & 4793491) != 4793490, i6 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str2 = str;
        if ((i2 & 3072) == 0) {
        }
        i4 = i3 & 16;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i6 & 4793491) != 4793490, i6 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$2$lambda$1$lambda$0(Function3 function3, String str) {
        function3.invoke(0, "SIMPLE", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$10$lambda$9(final List list, final int i, final Function3 function3, final Function1 function1, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        if (list.isEmpty()) {
            LazyListScope.items$default(LazyRow, 5, null, null, ComposableLambdaKt.composableLambdaInstance(713111743, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit CardList$lambda$18$lambda$10$lambda$9$lambda$3;
                    CardList$lambda$18$lambda$10$lambda$9$lambda$3 = CardListKt.CardList$lambda$18$lambda$10$lambda$9$lambda$3(i, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return CardList$lambda$18$lambda$10$lambda$9$lambda$3;
                }
            }), 6, null);
        } else {
            LazyListScope.items$default(LazyRow, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-379104426, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8;
                    CardList$lambda$18$lambda$10$lambda$9$lambda$8 = CardListKt.CardList$lambda$18$lambda$10$lambda$9$lambda$8(list, i, function3, function1, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return CardList$lambda$18$lambda$10$lambda$9$lambda$8;
                }
            }), 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$10$lambda$9$lambda$3(int i, LazyItemScope items, int i2, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if (!composer.shouldExecute((i3 & 129) != 128, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713111743, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardList.kt:68)");
            }
            ShimmerKt.ShimmerProductVertical(ShimmerKt.ShimmerAnimation(composer, 0), i, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8(List list, int i, final Function3 function3, final Function1 function1, LazyItemScope items, int i2, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i3 & 48) == 0) {
            i3 |= composer.changed(i2) ? 32 : 16;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-379104426, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardList.kt:72)");
            }
            final ProductDTO productDTO = (ProductDTO) list.get(i2);
            boolean changed = composer.changed(function3) | composer.changedInstance(productDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                        CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4 = CardListKt.CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(Function3.this, productDTO);
                        return CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            boolean changed2 = composer.changed(function1) | composer.changedInstance(productDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = CardListKt.CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function1.this, productDTO);
                        return CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ProductItemKt.ProductoItem(productDTO, i, function0, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(Function3 function3, ProductDTO productDTO) {
        function3.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function1 function1, ProductDTO productDTO) {
        function1.invoke(productDTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$17$lambda$12$lambda$11(Function3 function3, ProductDTO productDTO) {
        function3.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardList$lambda$18$lambda$17$lambda$14$lambda$13(Function1 function1, ProductDTO productDTO) {
        function1.invoke(productDTO);
        return Unit.INSTANCE;
    }

    public static final void CardListDestacados(final String titulo, final int i, final int i2, final String idCliente, final ListProductViewModel listProductViewModel, final NavigationViewModel navigationViewModel, boolean z, final Function1<? super ProductDTO, Unit> addFav, final Function3<? super Integer, ? super String, ? super String, Unit> navigateListProducts, final Function3<? super String, ? super String, ? super String, Unit> navigateProduct, Composer composer, final int i3, final int i4) {
        int i5;
        boolean z2;
        Composer composer2;
        final boolean z3;
        int i6;
        int i7;
        Composer composer3;
        int i8;
        boolean z4;
        int i9;
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(listProductViewModel, "listProductViewModel");
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(addFav, "addFav");
        Intrinsics.checkNotNullParameter(navigateListProducts, "navigateListProducts");
        Intrinsics.checkNotNullParameter(navigateProduct, "navigateProduct");
        Composer startRestartGroup = composer.startRestartGroup(-289093786);
        if ((i3 & 6) == 0) {
            i5 = (startRestartGroup.changed(titulo) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= startRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= startRestartGroup.changed(idCliente) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= startRestartGroup.changedInstance(listProductViewModel) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= startRestartGroup.changedInstance(navigationViewModel) ? 131072 : 65536;
        }
        int i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            z2 = z;
        } else {
            z2 = z;
            if ((i3 & 1572864) == 0) {
                i5 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
            }
        }
        if ((i3 & 12582912) == 0) {
            i5 |= startRestartGroup.changedInstance(addFav) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= startRestartGroup.changedInstance(navigateListProducts) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= startRestartGroup.changedInstance(navigateProduct) ? 536870912 : 268435456;
        }
        if (!startRestartGroup.shouldExecute((i5 & 306783379) != 306783378, i5 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            z3 = z2;
        } else {
            boolean z5 = i10 != 0 ? true : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-289093786, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardListDestacados (CardList.kt:109)");
            }
            List<ProductDTO> list = CardListDestacados$lambda$20(SnapshotStateKt.collectAsState(listProductViewModel.getState(), null, startRestartGroup, 0, 1)).getProductsN().get(String.valueOf(i2));
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            final List<ProductDTO> list2 = list;
            int i11 = i5 & 896;
            boolean changedInstance = startRestartGroup.changedInstance(list2) | startRestartGroup.changedInstance(listProductViewModel) | startRestartGroup.changedInstance(navigationViewModel) | ((i5 & 7168) == 2048) | (i11 == 256);
            CardListKt$CardListDestacados$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                i6 = i5;
                i7 = i11;
                composer3 = startRestartGroup;
                rememberedValue = new CardListKt$CardListDestacados$1$1(list2, listProductViewModel, navigationViewModel, idCliente, i2, null);
                composer3.updateRememberedValue(rememberedValue);
            } else {
                i6 = i5;
                i7 = i11;
                composer3 = startRestartGroup;
            }
            EffectsKt.LaunchedEffect(list2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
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
            Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, wrapContentHeight$default);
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
            float f = 8;
            float f2 = 0;
            int i12 = i6 & 14;
            Composer composer4 = composer3;
            TextKt.m2803Text4IGK_g(titulo, PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, i12, 0, 131068);
            if (z5) {
                composer2 = composer4;
                composer2.startReplaceGroup(-809096325);
                Util util = Util.INSTANCE;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if ((i6 & 234881024) == 67108864) {
                    i8 = i7;
                    i9 = 256;
                    z4 = true;
                } else {
                    i8 = i7;
                    z4 = false;
                    i9 = 256;
                }
                boolean z6 = (i8 == i9) | z4 | (i12 == 4);
                Object rememberedValue2 = composer2.rememberedValue();
                if (z6 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CardListDestacados$lambda$33$lambda$24$lambda$23$lambda$22;
                            CardListDestacados$lambda$33$lambda$24$lambda$23$lambda$22 = CardListKt.CardListDestacados$lambda$33$lambda$24$lambda$23$lambda$22(Function3.this, i2, titulo);
                            return CardListDestacados$lambda$33$lambda$24$lambda$23$lambda$22;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                TextKt.m2803Text4IGK_g(Strings.accion_ver_mas, PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(rowScopeInstance, util.onClick(companion2, null, (Function0) rememberedValue2, composer2, 3078, 1), 1.0f, false, 2, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7185getRighte0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744447, (DefaultConstructorMarker) null), composer2, 196998, 0, 65496);
            } else {
                composer2 = composer4;
                composer2.startReplaceGroup(-814174590);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            float f3 = 4;
            Arrangement.HorizontalOrVertical m925spacedBy0680j_4 = Arrangement.INSTANCE.m925spacedBy0680j_4(Dp.m7297constructorimpl(f3));
            PaddingValues m1037PaddingValues0680j_4 = PaddingKt.m1037PaddingValues0680j_4(Dp.m7297constructorimpl(f3));
            Arrangement.HorizontalOrVertical horizontalOrVertical = m925spacedBy0680j_4;
            boolean changedInstance2 = composer2.changedInstance(list2) | ((i6 & 112) == 32) | ((i6 & 1879048192) == 536870912) | ((i6 & 29360128) == 8388608);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CardListDestacados$lambda$33$lambda$32$lambda$31;
                        CardListDestacados$lambda$33$lambda$32$lambda$31 = CardListKt.CardListDestacados$lambda$33$lambda$32$lambda$31(list2, i, navigateProduct, addFav, (LazyListScope) obj);
                        return CardListDestacados$lambda$33$lambda$32$lambda$31;
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            LazyDslKt.LazyRow(fillMaxWidth$default, null, m1037PaddingValues0680j_4, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue3, composer2, 24966, 490);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z5;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CardListDestacados$lambda$34;
                    CardListDestacados$lambda$34 = CardListKt.CardListDestacados$lambda$34(titulo, i, i2, idCliente, listProductViewModel, navigationViewModel, z3, addFav, navigateListProducts, navigateProduct, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    return CardListDestacados$lambda$34;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$24$lambda$23$lambda$22(Function3 function3, int i, String str) {
        function3.invoke(Integer.valueOf(i), "FILTROS", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$32$lambda$31(final List list, final int i, final Function3 function3, final Function1 function1, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        if (list.isEmpty()) {
            LazyListScope.items$default(LazyRow, 5, null, null, ComposableLambdaKt.composableLambdaInstance(2090745845, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$25;
                    CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$25 = CardListKt.CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$25(i, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$25;
                }
            }), 6, null);
        } else {
            LazyListScope.items$default(LazyRow, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(341555084, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30;
                    CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30 = CardListKt.CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30(list, i, function3, function1, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30;
                }
            }), 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$25(int i, LazyItemScope items, int i2, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if (!composer.shouldExecute((i3 & 129) != 128, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2090745845, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardListDestacados.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardList.kt:140)");
            }
            ShimmerKt.ShimmerProductVertical(ShimmerKt.ShimmerAnimation(composer, 0), i, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30(List list, int i, final Function3 function3, final Function1 function1, LazyItemScope items, int i2, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i3 & 48) == 0) {
            i3 |= composer.changed(i2) ? 32 : 16;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(341555084, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardListDestacados.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardList.kt:144)");
            }
            final ProductDTO productDTO = (ProductDTO) list.get(i2);
            boolean changed = composer.changed(function3) | composer.changedInstance(productDTO);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26;
                        CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26 = CardListKt.CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26(Function3.this, productDTO);
                        return CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            boolean changed2 = composer.changed(function1) | composer.changedInstance(productDTO);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
                        CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28 = CardListKt.CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(Function1.this, productDTO);
                        return CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ProductItemKt.ProductoItem(productDTO, i, function0, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26(Function3 function3, ProductDTO productDTO) {
        function3.invoke(productDTO.getUrl(), productDTO.getLlave(), productDTO.getCodigo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardListDestacados$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(Function1 function1, ProductDTO productDTO) {
        function1.invoke(productDTO);
        return Unit.INSTANCE;
    }

    private static final LisProductState CardListDestacados$lambda$20(State<LisProductState> state) {
        return state.getValue();
    }
}
