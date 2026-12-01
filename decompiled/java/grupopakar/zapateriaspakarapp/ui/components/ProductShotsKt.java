package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FavoriteBorderKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductShots.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009b\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2<\u0010\u000f\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"ProductShots", "", "tomas", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "addFav", "Lkotlin/Function0;", "compartir", "esFav", "", "sizeDiv", "", "showIcons", "navigateShots", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "shots", "page", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZIZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductShotsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$13(List list, Modifier modifier, Function0 function0, Function0 function02, boolean z, int i, boolean z2, Function2 function2, int i2, int i3, Composer composer, int i4) {
        ProductShots(list, modifier, function0, function02, z, i, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProductShots(final List<String> tomas, Modifier modifier, final Function0<Unit> addFav, final Function0<Unit> compartir, final boolean z, int i, boolean z2, final Function2<? super List<String>, ? super Integer, Unit> navigateShots, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        final boolean z3;
        int i7;
        Composer composer2;
        final int i8;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        int i9;
        Intrinsics.checkNotNullParameter(tomas, "tomas");
        Intrinsics.checkNotNullParameter(addFav, "addFav");
        Intrinsics.checkNotNullParameter(compartir, "compartir");
        Intrinsics.checkNotNullParameter(navigateShots, "navigateShots");
        Composer startRestartGroup = composer.startRestartGroup(779636763);
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(tomas) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 384) == 0) {
                i4 |= startRestartGroup.changedInstance(addFav) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i4 |= startRestartGroup.changedInstance(compartir) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i4 |= startRestartGroup.changed(z) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i2) == 0) {
                i4 |= startRestartGroup.changed(i) ? 131072 : 65536;
                i6 = i3 & 64;
                if (i6 != 0) {
                    i4 |= 1572864;
                } else if ((1572864 & i2) == 0) {
                    z3 = z2;
                    i4 |= startRestartGroup.changed(z3) ? 1048576 : 524288;
                    if ((12582912 & i2) == 0) {
                        i4 |= startRestartGroup.changedInstance(navigateShots) ? 8388608 : 4194304;
                    }
                    i7 = i4;
                    if (startRestartGroup.shouldExecute((4793491 & i7) == 4793490, i7 & 1)) {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        i8 = i;
                        modifier3 = modifier2;
                    } else {
                        Modifier.Companion companion = i10 != 0 ? Modifier.INSTANCE : modifier2;
                        int i11 = i5 != 0 ? 1 : i;
                        boolean z4 = i6 != 0 ? true : z3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(779636763, i7, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductShots (ProductShots.kt:32)");
                        }
                        boolean changedInstance = startRestartGroup.changedInstance(tomas);
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int size;
                                    size = tomas.size();
                                    return Integer.valueOf(size);
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        int i12 = i11;
                        final PagerState rememberPagerState = PagerStateKt.rememberPagerState(0, 0.0f, (Function0) rememberedValue, startRestartGroup, 6, 2);
                        if (tomas.isEmpty()) {
                            modifier4 = companion;
                            i9 = i12;
                            composer2 = startRestartGroup;
                            composer2.startReplaceGroup(-1025236921);
                        } else {
                            startRestartGroup.startReplaceGroup(-1023883957);
                            modifier4 = companion;
                            final boolean z5 = z4;
                            i9 = i12;
                            composer2 = startRestartGroup;
                            ComponentsKt.m8434CardContainercf5BqRc(SizeKt.m1091size3ABfNKs(companion, Util.INSTANCE.m8590getAnchoScreenDwT6o7Y(i12, startRestartGroup, ((i7 >> 15) & 14) | 48, 0)), null, 0L, ComposableLambdaKt.rememberComposableLambda(2093458964, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit ProductShots$lambda$12;
                                    ProductShots$lambda$12 = ProductShotsKt.ProductShots$lambda$12(PagerState.this, z5, tomas, navigateShots, z, addFav, compartir, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return ProductShots$lambda$12;
                                }
                            }, startRestartGroup, 54), composer2, 3072, 6);
                        }
                        composer2.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i8 = i9;
                        z3 = z4;
                        modifier3 = modifier4;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ProductShots$lambda$13;
                                ProductShots$lambda$13 = ProductShotsKt.ProductShots$lambda$13(tomas, modifier3, addFav, compartir, z, i8, z3, navigateShots, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                return ProductShots$lambda$13;
                            }
                        });
                        return;
                    }
                    return;
                }
                z3 = z2;
                if ((12582912 & i2) == 0) {
                }
                i7 = i4;
                if (startRestartGroup.shouldExecute((4793491 & i7) == 4793490, i7 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            z3 = z2;
            if ((12582912 & i2) == 0) {
            }
            i7 = i4;
            if (startRestartGroup.shouldExecute((4793491 & i7) == 4793490, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        z3 = z2;
        if ((12582912 & i2) == 0) {
        }
        i7 = i4;
        if (startRestartGroup.shouldExecute((4793491 & i7) == 4793490, i7 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$12(final PagerState pagerState, boolean z, final List list, final Function2 function2, boolean z2, final Function0 function0, final Function0 function02, BoxScope CardContainer, Composer composer, int i) {
        int i2;
        Composer composer2;
        String str;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(CardContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2093458964, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductShots.<anonymous> (ProductShots.kt:38)");
            }
            PagerKt.m1289HorizontalPager8jOkeI(pagerState, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, PageSize.Fill.INSTANCE, 0, 0.0f, null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1659717517, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit ProductShots$lambda$12$lambda$4;
                    ProductShots$lambda$12$lambda$4 = ProductShotsKt.ProductShots$lambda$12$lambda$4(list, function2, pagerState, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return ProductShots$lambda$12$lambda$4;
                }
            }, composer, 54), composer, 3120, 24576, 16372);
            if (!z) {
                composer2 = composer;
                str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                composer2.startReplaceGroup(-985502450);
            } else {
                composer.startReplaceGroup(-983718307);
                Modifier align = CardContainer.align(SizeKt.fillMaxHeight$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(4)), 0.0f, 1, null), Alignment.INSTANCE.getTopEnd());
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, align);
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
                Icons.Filled filled = Icons.INSTANCE.getDefault();
                ImageVector favorite = z2 ? FavoriteKt.getFavorite(filled) : FavoriteBorderKt.getFavoriteBorder(filled);
                boolean changed = composer.changed(function0);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductShots$lambda$12$lambda$9$lambda$6$lambda$5;
                            ProductShots$lambda$12$lambda$9$lambda$6$lambda$5 = ProductShotsKt.ProductShots$lambda$12$lambda$9$lambda$6$lambda$5(Function0.this);
                            return ProductShots$lambda$12$lambda$9$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                ComponentsKt.m8433ButtonRountednBX6wN0(true, favorite, null, 48, 0L, 0L, (Function0) rememberedValue, composer, 3078, 52);
                ImageVector share = ShareKt.getShare(Icons.INSTANCE.getDefault());
                boolean changed2 = composer.changed(function02);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ProductShots$lambda$12$lambda$9$lambda$8$lambda$7;
                            ProductShots$lambda$12$lambda$9$lambda$8$lambda$7 = ProductShotsKt.ProductShots$lambda$12$lambda$9$lambda$8$lambda$7(Function0.this);
                            return ProductShots$lambda$12$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                composer2 = composer;
                ComponentsKt.m8433ButtonRountednBX6wN0(false, share, null, 48, 0L, 0L, (Function0) rememberedValue2, composer, 3072, 53);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(CardContainer.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter()), Dp.m7297constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs);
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
            Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2.startReplaceGroup(368565496);
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                BoxKt.Box(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(10)), Dp.m7297constructorimpl(2)), RoundedCornerShapeKt.getCircleShape()), pagerState.getCurrentPage() == i3 ? ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU() : ColorsApp.INSTANCE.m8379getGray20d7_KjU(), null, 2, null), composer2, 0);
                i3++;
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$12$lambda$4(final List list, final Function2 function2, final PagerState pagerState, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1659717517, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProductShots.<anonymous>.<anonymous> (ProductShots.kt:44)");
        }
        String str = (String) list.get(i);
        boolean changed = composer.changed(function2) | composer.changedInstance(list) | composer.changed(pagerState);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ProductShotsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ProductShots$lambda$12$lambda$4$lambda$3$lambda$2;
                    ProductShots$lambda$12$lambda$4$lambda$3$lambda$2 = ProductShotsKt.ProductShots$lambda$12$lambda$4$lambda$3$lambda$2(Function2.this, list, pagerState);
                    return ProductShots$lambda$12$lambda$4$lambda$3$lambda$2;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComponentsKt.LoadImage(str, 0, (Function0) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$12$lambda$4$lambda$3$lambda$2(Function2 function2, List list, PagerState pagerState) {
        function2.invoke(list, Integer.valueOf(pagerState.getCurrentPage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$12$lambda$9$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShots$lambda$12$lambda$9$lambda$8$lambda$7(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
