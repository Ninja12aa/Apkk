package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* compiled from: TabRow.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u009d\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00012.\b\u0002\u0010\u0010\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u00172\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u0017H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0093\u0001\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2.\b\u0002\u0010\u0010\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u00172\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u0017H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001f\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"ScrollableTabRowMinimumTabWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ScrollableTabRowScrollSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "ScrollableTabRow", "", "selectedTabIndex", "", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "edgePadding", "indicator", "Lkotlin/Function1;", "", "Landroidx/compose/material/TabPosition;", "Lkotlin/ParameterName;", "name", "tabPositions", "Landroidx/compose/runtime/Composable;", "divider", "Lkotlin/Function0;", "tabs", "ScrollableTabRow-sKfQg0A", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TabRow", "TabRow-pAZo6Ak", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TabRowKt {
    private static final float ScrollableTabRowMinimumTabWidth = Dp.m3412constructorimpl(90);
    private static final AnimationSpec<Float> ScrollableTabRowScrollSpec = AnimationSpecKt.tween$default(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 0, EasingKt.getFastOutSlowInEasing(), 2, null);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0081  */
    /* renamed from: TabRow-pAZo6Ak, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1049TabRowpAZo6Ak(final int i, Modifier modifier, long j, long j2, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> tabs, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        long j3;
        long j4;
        int i5;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function32;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Modifier.Companion companion;
        final Function2<? super Composer, ? super Integer, Unit> m848getLambda1$material_release;
        final int i7;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function33;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final long j5;
        final long j6;
        ScopeUpdateScope endRestartGroup;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Composer startRestartGroup = composer.startRestartGroup(2076459359);
        ComposerKt.sourceInformation(startRestartGroup, "C(TabRow)P(5,4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)133@6623L6,134@6672L32,145@7063L1518:TabRow.kt#jmzs0o");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 112) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 896) != 0) {
                if ((i3 & 4) == 0) {
                    j3 = j;
                    if (startRestartGroup.changed(j3)) {
                        i9 = 256;
                        i4 |= i9;
                    }
                } else {
                    j3 = j;
                }
                i9 = 128;
                i4 |= i9;
            } else {
                j3 = j;
            }
            if ((i2 & 7168) != 0) {
                if ((i3 & 8) == 0) {
                    j4 = j2;
                    if (startRestartGroup.changed(j4)) {
                        i8 = 2048;
                        i4 |= i8;
                    }
                } else {
                    j4 = j2;
                }
                i8 = 1024;
                i4 |= i8;
            } else {
                j4 = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= CpioConstants.C_ISBLK;
            } else if ((57344 & i2) == 0) {
                function32 = function3;
                i4 |= startRestartGroup.changed(function32) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((458752 & i2) == 0) {
                    function22 = function2;
                    i4 |= startRestartGroup.changed(function22) ? 131072 : 65536;
                    if ((i3 & 64) == 0) {
                        i4 |= 1572864;
                    } else if ((3670016 & i2) == 0) {
                        i4 |= startRestartGroup.changed(tabs) ? 1048576 : 524288;
                    }
                    if (((2995931 & i4) ^ 599186) == 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            companion = i10 == 0 ? Modifier.INSTANCE : modifier;
                            if ((i3 & 4) != 0) {
                                j3 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(startRestartGroup, 6));
                                i4 &= -897;
                            }
                            if ((i3 & 8) != 0) {
                                j4 = ColorsKt.m835contentColorForek8zF_U(j3, startRestartGroup, (i4 >> 6) & 14);
                                i4 &= -7169;
                            }
                            ComposableLambda composableLambda = i5 == 0 ? ComposableLambdaKt.composableLambda(startRestartGroup, -819889141, true, new Function3<List<? extends TabPosition>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, Composer composer2, Integer num) {
                                    invoke((List<TabPosition>) list, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(List<TabPosition> tabPositions, Composer composer2, int i11) {
                                    Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
                                    ComposerKt.sourceInformation(composer2, "C136@6830L92:TabRow.kt#jmzs0o");
                                    TabRowDefaults.INSTANCE.m1042Indicator9IZ8Weo(TabRowDefaults.INSTANCE.tabIndicatorOffset(Modifier.INSTANCE, tabPositions.get(i)), 0.0f, 0L, composer2, KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                                }
                            }) : function32;
                            m848getLambda1$material_release = i6 == 0 ? ComposableSingletons$TabRowKt.INSTANCE.m848getLambda1$material_release() : function22;
                            Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = composableLambda;
                            i7 = i4;
                            function33 = function35;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                            companion = modifier;
                            i7 = i4;
                            function33 = function32;
                            m848getLambda1$material_release = function22;
                        }
                        startRestartGroup.endDefaults();
                        SurfaceKt.m1019SurfaceFjzlyU(SelectableGroupKt.selectableGroup(companion), (Shape) null, j3, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819889516, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i11) {
                                ComposerKt.sourceInformation(composer2, "C150@7246L1329,150@7204L1371:TabRow.kt#jmzs0o");
                                if (((i11 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                final Function2<Composer, Integer, Unit> function24 = tabs;
                                final Function2<Composer, Integer, Unit> function25 = m848getLambda1$material_release;
                                final Function3<List<TabPosition>, Composer, Integer, Unit> function36 = function33;
                                final int i12 = i7;
                                composer2.startReplaceableGroup(-3686095);
                                ComposerKt.sourceInformation(composer2, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                                boolean changed = composer2.changed(function24) | composer2.changed(function25) | composer2.changed(function36);
                                Object rememberedValue = composer2.rememberedValue();
                                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                            return m1051invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                        }

                                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                        public final MeasureResult m1051invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j7) {
                                            Object obj;
                                            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                            final int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j7);
                                            List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                            int size = subcompose.size();
                                            final int i13 = m3380getMaxWidthimpl / size;
                                            ArrayList arrayList = new ArrayList(subcompose.size());
                                            int size2 = subcompose.size();
                                            int i14 = 0;
                                            int i15 = 0;
                                            while (i15 < size2) {
                                                arrayList.add(subcompose.get(i15).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j7, i13, i13, 0, 0, 12, null)));
                                                i14 = i14;
                                                i15++;
                                                subcompose = subcompose;
                                            }
                                            int i16 = i14;
                                            final ArrayList arrayList2 = arrayList;
                                            if (arrayList2.isEmpty()) {
                                                obj = null;
                                            } else {
                                                obj = arrayList2.get(i16);
                                                int height = ((Placeable) obj).getHeight();
                                                int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                                int i17 = 1;
                                                if (1 <= lastIndex) {
                                                    while (true) {
                                                        int i18 = i17 + 1;
                                                        Object obj2 = arrayList2.get(i17);
                                                        int height2 = ((Placeable) obj2).getHeight();
                                                        if (height < height2) {
                                                            obj = obj2;
                                                            height = height2;
                                                        }
                                                        if (i17 == lastIndex) {
                                                            break;
                                                        }
                                                        i17 = i18;
                                                    }
                                                }
                                            }
                                            Placeable placeable = (Placeable) obj;
                                            int height3 = placeable == null ? i16 : placeable.getHeight();
                                            ArrayList arrayList3 = new ArrayList(size);
                                            while (true) {
                                                int i19 = i16;
                                                if (i19 < size) {
                                                    i16 = i19 + 1;
                                                    arrayList3.add(new TabPosition(Dp.m3412constructorimpl(SubcomposeLayout.mo323toDpu2uoSUM(i13) * i19), SubcomposeLayout.mo323toDpu2uoSUM(i13), null));
                                                } else {
                                                    final ArrayList arrayList4 = arrayList3;
                                                    final Function2<Composer, Integer, Unit> function26 = function25;
                                                    final Function3<List<TabPosition>, Composer, Integer, Unit> function37 = function36;
                                                    final int i20 = i12;
                                                    final int i21 = height3;
                                                    return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, m3380getMaxWidthimpl, height3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                            invoke2(placementScope);
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(Placeable.PlacementScope layout) {
                                                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                            List<Placeable> list = arrayList2;
                                                            int i22 = i13;
                                                            int size3 = list.size();
                                                            for (int i23 = 0; i23 < size3; i23++) {
                                                                Placeable.PlacementScope.placeRelative$default(layout, list.get(i23), i23 * i22, 0, 0.0f, 4, null);
                                                            }
                                                            List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                            long j8 = j7;
                                                            int i24 = i21;
                                                            int size4 = subcompose2.size();
                                                            for (int i25 = 0; i25 < size4; i25++) {
                                                                Placeable mo2835measureBRTryo0 = subcompose2.get(i25).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                                Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, i24 - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                                i24 = i24;
                                                                size4 = size4;
                                                            }
                                                            SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                            TabSlots tabSlots = TabSlots.Indicator;
                                                            final Function3<List<TabPosition>, Composer, Integer, Unit> function38 = function37;
                                                            final List<TabPosition> list2 = arrayList4;
                                                            final int i26 = i20;
                                                            List<Measurable> subcompose3 = subcomposeMeasureScope.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985542172, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                {
                                                                    super(2);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                                    invoke(composer3, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(Composer composer3, int i27) {
                                                                    ComposerKt.sourceInformation(composer3, "C176@8381L23:TabRow.kt#jmzs0o");
                                                                    if (((i27 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                                        composer3.skipToGroupEnd();
                                                                    } else {
                                                                        function38.invoke(list2, composer3, Integer.valueOf(((i26 >> 9) & 112) | 8));
                                                                    }
                                                                }
                                                            }));
                                                            int i27 = m3380getMaxWidthimpl;
                                                            int i28 = i21;
                                                            int size5 = subcompose3.size();
                                                            for (int i29 = 0; i29 < size5; i29++) {
                                                                Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i29).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(i27, i28)), 0, 0, 0.0f, 4, null);
                                                            }
                                                        }
                                                    }, 4, null);
                                                }
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                SubcomposeLayoutKt.SubcomposeLayout(fillMaxWidth$default, (Function2) rememberedValue, composer2, 6, 0);
                            }
                        }), startRestartGroup, (i7 & 896) | 1572864 | (i7 & 7168), 50);
                        long j7 = j4;
                        function34 = function33;
                        modifier3 = companion;
                        function23 = m848getLambda1$material_release;
                        j5 = j3;
                        j6 = j7;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        j5 = j3;
                        j6 = j4;
                        function34 = function32;
                        function23 = function22;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        return;
                    }
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$3
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i11) {
                            TabRowKt.m1049TabRowpAZo6Ak(i, modifier3, j5, j6, function34, function23, tabs, composer2, i2 | 1, i3);
                        }
                    });
                    return;
                }
                function22 = function2;
                if ((i3 & 64) == 0) {
                }
                if (((2995931 & i4) ^ 599186) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i10 == 0) {
                }
                if ((i3 & 4) != 0) {
                }
                if ((i3 & 8) != 0) {
                }
                if (i5 == 0) {
                }
                if (i6 == 0) {
                }
                Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function352 = composableLambda;
                i7 = i4;
                function33 = function352;
                startRestartGroup.endDefaults();
                SurfaceKt.m1019SurfaceFjzlyU(SelectableGroupKt.selectableGroup(companion), (Shape) null, j3, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819889516, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i11) {
                        ComposerKt.sourceInformation(composer2, "C150@7246L1329,150@7204L1371:TabRow.kt#jmzs0o");
                        if (((i11 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                        final Function2<? super Composer, ? super Integer, Unit> function25 = m848getLambda1$material_release;
                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function33;
                        final int i12 = i7;
                        composer2.startReplaceableGroup(-3686095);
                        ComposerKt.sourceInformation(composer2, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                        boolean changed = composer2.changed(function24) | composer2.changed(function25) | composer2.changed(function36);
                        Object rememberedValue = composer2.rememberedValue();
                        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                    return m1051invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                }

                                /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final MeasureResult m1051invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j72) {
                                    Object obj;
                                    Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                    final int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j72);
                                    List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                    int size = subcompose.size();
                                    final int i13 = m3380getMaxWidthimpl / size;
                                    ArrayList arrayList = new ArrayList(subcompose.size());
                                    int size2 = subcompose.size();
                                    int i14 = 0;
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        arrayList.add(subcompose.get(i15).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j72, i13, i13, 0, 0, 12, null)));
                                        i14 = i14;
                                        i15++;
                                        subcompose = subcompose;
                                    }
                                    int i16 = i14;
                                    final List<? extends Placeable> arrayList2 = arrayList;
                                    if (arrayList2.isEmpty()) {
                                        obj = null;
                                    } else {
                                        obj = arrayList2.get(i16);
                                        int height = ((Placeable) obj).getHeight();
                                        int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                        int i17 = 1;
                                        if (1 <= lastIndex) {
                                            while (true) {
                                                int i18 = i17 + 1;
                                                Object obj2 = arrayList2.get(i17);
                                                int height2 = ((Placeable) obj2).getHeight();
                                                if (height < height2) {
                                                    obj = obj2;
                                                    height = height2;
                                                }
                                                if (i17 == lastIndex) {
                                                    break;
                                                }
                                                i17 = i18;
                                            }
                                        }
                                    }
                                    Placeable placeable = (Placeable) obj;
                                    int height3 = placeable == null ? i16 : placeable.getHeight();
                                    ArrayList arrayList3 = new ArrayList(size);
                                    while (true) {
                                        int i19 = i16;
                                        if (i19 < size) {
                                            i16 = i19 + 1;
                                            arrayList3.add(new TabPosition(Dp.m3412constructorimpl(SubcomposeLayout.mo323toDpu2uoSUM(i13) * i19), SubcomposeLayout.mo323toDpu2uoSUM(i13), null));
                                        } else {
                                            final List<TabPosition> arrayList4 = arrayList3;
                                            final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                            final int i20 = i12;
                                            final int i21 = height3;
                                            return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, m3380getMaxWidthimpl, height3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(Placeable.PlacementScope layout) {
                                                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                    List<Placeable> list = arrayList2;
                                                    int i22 = i13;
                                                    int size3 = list.size();
                                                    for (int i23 = 0; i23 < size3; i23++) {
                                                        Placeable.PlacementScope.placeRelative$default(layout, list.get(i23), i23 * i22, 0, 0.0f, 4, null);
                                                    }
                                                    List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                    long j8 = j72;
                                                    int i24 = i21;
                                                    int size4 = subcompose2.size();
                                                    for (int i25 = 0; i25 < size4; i25++) {
                                                        Placeable mo2835measureBRTryo0 = subcompose2.get(i25).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                        Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, i24 - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                        i24 = i24;
                                                        size4 = size4;
                                                    }
                                                    SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                    TabSlots tabSlots = TabSlots.Indicator;
                                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function38 = function37;
                                                    final List<TabPosition> list2 = arrayList4;
                                                    final int i26 = i20;
                                                    List<Measurable> subcompose3 = subcomposeMeasureScope.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985542172, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                            invoke(composer3, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer composer3, int i27) {
                                                            ComposerKt.sourceInformation(composer3, "C176@8381L23:TabRow.kt#jmzs0o");
                                                            if (((i27 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                                composer3.skipToGroupEnd();
                                                            } else {
                                                                function38.invoke(list2, composer3, Integer.valueOf(((i26 >> 9) & 112) | 8));
                                                            }
                                                        }
                                                    }));
                                                    int i27 = m3380getMaxWidthimpl;
                                                    int i28 = i21;
                                                    int size5 = subcompose3.size();
                                                    for (int i29 = 0; i29 < size5; i29++) {
                                                        Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i29).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(i27, i28)), 0, 0, 0.0f, 4, null);
                                                    }
                                                }
                                            }, 4, null);
                                        }
                                    }
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue);
                        }
                        composer2.endReplaceableGroup();
                        SubcomposeLayoutKt.SubcomposeLayout(fillMaxWidth$default, (Function2) rememberedValue, composer2, 6, 0);
                    }
                }), startRestartGroup, (i7 & 896) | 1572864 | (i7 & 7168), 50);
                long j72 = j4;
                function34 = function33;
                modifier3 = companion;
                function23 = m848getLambda1$material_release;
                j5 = j3;
                j6 = j72;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            function32 = function3;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            function22 = function2;
            if ((i3 & 64) == 0) {
            }
            if (((2995931 & i4) ^ 599186) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i10 == 0) {
            }
            if ((i3 & 4) != 0) {
            }
            if ((i3 & 8) != 0) {
            }
            if (i5 == 0) {
            }
            if (i6 == 0) {
            }
            Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3522 = composableLambda;
            i7 = i4;
            function33 = function3522;
            startRestartGroup.endDefaults();
            SurfaceKt.m1019SurfaceFjzlyU(SelectableGroupKt.selectableGroup(companion), (Shape) null, j3, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819889516, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i11) {
                    ComposerKt.sourceInformation(composer2, "C150@7246L1329,150@7204L1371:TabRow.kt#jmzs0o");
                    if (((i11 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                    final Function2<? super Composer, ? super Integer, Unit> function25 = m848getLambda1$material_release;
                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function33;
                    final int i12 = i7;
                    composer2.startReplaceableGroup(-3686095);
                    ComposerKt.sourceInformation(composer2, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                    boolean changed = composer2.changed(function24) | composer2.changed(function25) | composer2.changed(function36);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                return m1051invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                            }

                            /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final MeasureResult m1051invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j722) {
                                Object obj;
                                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                final int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j722);
                                List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                int size = subcompose.size();
                                final int i13 = m3380getMaxWidthimpl / size;
                                ArrayList arrayList = new ArrayList(subcompose.size());
                                int size2 = subcompose.size();
                                int i14 = 0;
                                int i15 = 0;
                                while (i15 < size2) {
                                    arrayList.add(subcompose.get(i15).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j722, i13, i13, 0, 0, 12, null)));
                                    i14 = i14;
                                    i15++;
                                    subcompose = subcompose;
                                }
                                int i16 = i14;
                                final List<? extends Placeable> arrayList2 = arrayList;
                                if (arrayList2.isEmpty()) {
                                    obj = null;
                                } else {
                                    obj = arrayList2.get(i16);
                                    int height = ((Placeable) obj).getHeight();
                                    int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                    int i17 = 1;
                                    if (1 <= lastIndex) {
                                        while (true) {
                                            int i18 = i17 + 1;
                                            Object obj2 = arrayList2.get(i17);
                                            int height2 = ((Placeable) obj2).getHeight();
                                            if (height < height2) {
                                                obj = obj2;
                                                height = height2;
                                            }
                                            if (i17 == lastIndex) {
                                                break;
                                            }
                                            i17 = i18;
                                        }
                                    }
                                }
                                Placeable placeable = (Placeable) obj;
                                int height3 = placeable == null ? i16 : placeable.getHeight();
                                ArrayList arrayList3 = new ArrayList(size);
                                while (true) {
                                    int i19 = i16;
                                    if (i19 < size) {
                                        i16 = i19 + 1;
                                        arrayList3.add(new TabPosition(Dp.m3412constructorimpl(SubcomposeLayout.mo323toDpu2uoSUM(i13) * i19), SubcomposeLayout.mo323toDpu2uoSUM(i13), null));
                                    } else {
                                        final List<TabPosition> arrayList4 = arrayList3;
                                        final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                        final int i20 = i12;
                                        final int i21 = height3;
                                        return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, m3380getMaxWidthimpl, height3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                invoke2(placementScope);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(Placeable.PlacementScope layout) {
                                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                List<Placeable> list = arrayList2;
                                                int i22 = i13;
                                                int size3 = list.size();
                                                for (int i23 = 0; i23 < size3; i23++) {
                                                    Placeable.PlacementScope.placeRelative$default(layout, list.get(i23), i23 * i22, 0, 0.0f, 4, null);
                                                }
                                                List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                long j8 = j722;
                                                int i24 = i21;
                                                int size4 = subcompose2.size();
                                                for (int i25 = 0; i25 < size4; i25++) {
                                                    Placeable mo2835measureBRTryo0 = subcompose2.get(i25).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                    Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, i24 - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    i24 = i24;
                                                    size4 = size4;
                                                }
                                                SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                TabSlots tabSlots = TabSlots.Indicator;
                                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function38 = function37;
                                                final List<TabPosition> list2 = arrayList4;
                                                final int i26 = i20;
                                                List<Measurable> subcompose3 = subcomposeMeasureScope.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985542172, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                        invoke(composer3, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer3, int i27) {
                                                        ComposerKt.sourceInformation(composer3, "C176@8381L23:TabRow.kt#jmzs0o");
                                                        if (((i27 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                            composer3.skipToGroupEnd();
                                                        } else {
                                                            function38.invoke(list2, composer3, Integer.valueOf(((i26 >> 9) & 112) | 8));
                                                        }
                                                    }
                                                }));
                                                int i27 = m3380getMaxWidthimpl;
                                                int i28 = i21;
                                                int size5 = subcompose3.size();
                                                for (int i29 = 0; i29 < size5; i29++) {
                                                    Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i29).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(i27, i28)), 0, 0, 0.0f, 4, null);
                                                }
                                            }
                                        }, 4, null);
                                    }
                                }
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    composer2.endReplaceableGroup();
                    SubcomposeLayoutKt.SubcomposeLayout(fillMaxWidth$default, (Function2) rememberedValue, composer2, 6, 0);
                }
            }), startRestartGroup, (i7 & 896) | 1572864 | (i7 & 7168), 50);
            long j722 = j4;
            function34 = function33;
            modifier3 = companion;
            function23 = m848getLambda1$material_release;
            j5 = j3;
            j6 = j722;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 896) != 0) {
        }
        if ((i2 & 7168) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        function32 = function3;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        function22 = function2;
        if ((i3 & 64) == 0) {
        }
        if (((2995931 & i4) ^ 599186) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i10 == 0) {
        }
        if ((i3 & 4) != 0) {
        }
        if ((i3 & 8) != 0) {
        }
        if (i5 == 0) {
        }
        if (i6 == 0) {
        }
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35222 = composableLambda;
        i7 = i4;
        function33 = function35222;
        startRestartGroup.endDefaults();
        SurfaceKt.m1019SurfaceFjzlyU(SelectableGroupKt.selectableGroup(companion), (Shape) null, j3, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819889516, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i11) {
                ComposerKt.sourceInformation(composer2, "C150@7246L1329,150@7204L1371:TabRow.kt#jmzs0o");
                if (((i11 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                final Function2<? super Composer, ? super Integer, Unit> function25 = m848getLambda1$material_release;
                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function33;
                final int i12 = i7;
                composer2.startReplaceableGroup(-3686095);
                ComposerKt.sourceInformation(composer2, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                boolean changed = composer2.changed(function24) | composer2.changed(function25) | composer2.changed(function36);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                            return m1051invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                        }

                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final MeasureResult m1051invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j7222) {
                            Object obj;
                            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                            final int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j7222);
                            List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                            int size = subcompose.size();
                            final int i13 = m3380getMaxWidthimpl / size;
                            ArrayList arrayList = new ArrayList(subcompose.size());
                            int size2 = subcompose.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size2) {
                                arrayList.add(subcompose.get(i15).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j7222, i13, i13, 0, 0, 12, null)));
                                i14 = i14;
                                i15++;
                                subcompose = subcompose;
                            }
                            int i16 = i14;
                            final List<? extends Placeable> arrayList2 = arrayList;
                            if (arrayList2.isEmpty()) {
                                obj = null;
                            } else {
                                obj = arrayList2.get(i16);
                                int height = ((Placeable) obj).getHeight();
                                int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                int i17 = 1;
                                if (1 <= lastIndex) {
                                    while (true) {
                                        int i18 = i17 + 1;
                                        Object obj2 = arrayList2.get(i17);
                                        int height2 = ((Placeable) obj2).getHeight();
                                        if (height < height2) {
                                            obj = obj2;
                                            height = height2;
                                        }
                                        if (i17 == lastIndex) {
                                            break;
                                        }
                                        i17 = i18;
                                    }
                                }
                            }
                            Placeable placeable = (Placeable) obj;
                            int height3 = placeable == null ? i16 : placeable.getHeight();
                            ArrayList arrayList3 = new ArrayList(size);
                            while (true) {
                                int i19 = i16;
                                if (i19 < size) {
                                    i16 = i19 + 1;
                                    arrayList3.add(new TabPosition(Dp.m3412constructorimpl(SubcomposeLayout.mo323toDpu2uoSUM(i13) * i19), SubcomposeLayout.mo323toDpu2uoSUM(i13), null));
                                } else {
                                    final List<TabPosition> arrayList4 = arrayList3;
                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                    final int i20 = i12;
                                    final int i21 = height3;
                                    return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, m3380getMaxWidthimpl, height3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                            invoke2(placementScope);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(Placeable.PlacementScope layout) {
                                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                            List<Placeable> list = arrayList2;
                                            int i22 = i13;
                                            int size3 = list.size();
                                            for (int i23 = 0; i23 < size3; i23++) {
                                                Placeable.PlacementScope.placeRelative$default(layout, list.get(i23), i23 * i22, 0, 0.0f, 4, null);
                                            }
                                            List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                            long j8 = j7222;
                                            int i24 = i21;
                                            int size4 = subcompose2.size();
                                            for (int i25 = 0; i25 < size4; i25++) {
                                                Placeable mo2835measureBRTryo0 = subcompose2.get(i25).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, i24 - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                i24 = i24;
                                                size4 = size4;
                                            }
                                            SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                            TabSlots tabSlots = TabSlots.Indicator;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function38 = function37;
                                            final List<TabPosition> list2 = arrayList4;
                                            final int i26 = i20;
                                            List<Measurable> subcompose3 = subcomposeMeasureScope.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985542172, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                    invoke(composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer3, int i27) {
                                                    ComposerKt.sourceInformation(composer3, "C176@8381L23:TabRow.kt#jmzs0o");
                                                    if (((i27 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                        composer3.skipToGroupEnd();
                                                    } else {
                                                        function38.invoke(list2, composer3, Integer.valueOf(((i26 >> 9) & 112) | 8));
                                                    }
                                                }
                                            }));
                                            int i27 = m3380getMaxWidthimpl;
                                            int i28 = i21;
                                            int size5 = subcompose3.size();
                                            for (int i29 = 0; i29 < size5; i29++) {
                                                Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i29).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(i27, i28)), 0, 0, 0.0f, 4, null);
                                            }
                                        }
                                    }, 4, null);
                                }
                            }
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                composer2.endReplaceableGroup();
                SubcomposeLayoutKt.SubcomposeLayout(fillMaxWidth$default, (Function2) rememberedValue, composer2, 6, 0);
            }
        }), startRestartGroup, (i7 & 896) | 1572864 | (i7 & 7168), 50);
        long j7222 = j4;
        function34 = function33;
        modifier3 = companion;
        function23 = m848getLambda1$material_release;
        j5 = j3;
        j6 = j7222;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ab  */
    /* renamed from: ScrollableTabRow-sKfQg0A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1048ScrollableTabRowsKfQg0A(final int i, Modifier modifier, long j, long j2, float f, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> tabs, Composer composer, final int i2, final int i3) {
        int i4;
        long j3;
        long j4;
        int i5;
        float f2;
        int i6;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function32;
        int i7;
        Modifier.Companion companion;
        long j5;
        float m1045getScrollableTabRowPaddingD9Ej5fM;
        ComposableLambda composableLambda;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> m849getLambda2$material_release;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        final Modifier modifier2;
        final float f3;
        final long j6;
        final long j7;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function33;
        ScopeUpdateScope endRestartGroup;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Composer startRestartGroup = composer.startRestartGroup(-249832714);
        ComposerKt.sourceInformation(startRestartGroup, "C(ScrollableTabRow)P(6,5,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp,4)224@11175L6,225@11224L32,237@11677L3026:TabRow.kt#jmzs0o");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 |= 48;
        } else if ((i2 & 112) == 0) {
            i4 |= startRestartGroup.changed(modifier) ? 32 : 16;
            if ((i2 & 896) != 0) {
                if ((i3 & 4) == 0) {
                    j3 = j;
                    if (startRestartGroup.changed(j3)) {
                        i11 = 256;
                        i4 |= i11;
                    }
                } else {
                    j3 = j;
                }
                i11 = 128;
                i4 |= i11;
            } else {
                j3 = j;
            }
            if ((i2 & 7168) != 0) {
                if ((i3 & 8) == 0) {
                    j4 = j2;
                    if (startRestartGroup.changed(j4)) {
                        i10 = 2048;
                        i4 |= i10;
                    }
                } else {
                    j4 = j2;
                }
                i10 = 1024;
                i4 |= i10;
            } else {
                j4 = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= CpioConstants.C_ISBLK;
            } else if ((57344 & i2) == 0) {
                f2 = f;
                i4 |= startRestartGroup.changed(f2) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((458752 & i2) == 0) {
                    function32 = function3;
                    i4 |= startRestartGroup.changed(function32) ? 131072 : 65536;
                    i7 = i3 & 64;
                    if (i7 == 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 3670016) == 0) {
                        i4 |= startRestartGroup.changed(function2) ? 1048576 : 524288;
                    }
                    if ((i3 & 128) != 0) {
                        i9 = (29360128 & i2) == 0 ? startRestartGroup.changed(tabs) ? 8388608 : 4194304 : 12582912;
                        if (((23967451 & i4) ^ 4793490) == 0 || !startRestartGroup.getSkipping()) {
                            startRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                companion = i12 != 0 ? Modifier.INSTANCE : modifier;
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                    j5 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(startRestartGroup, 6));
                                } else {
                                    j5 = j;
                                }
                                if ((i3 & 8) != 0) {
                                    j4 = ColorsKt.m835contentColorForek8zF_U(j5, startRestartGroup, (i4 >> 6) & 14);
                                    i4 &= -7169;
                                }
                                m1045getScrollableTabRowPaddingD9Ej5fM = i5 != 0 ? TabRowDefaults.INSTANCE.m1045getScrollableTabRowPaddingD9Ej5fM() : f2;
                                composableLambda = i6 != 0 ? ComposableLambdaKt.composableLambda(startRestartGroup, -819901947, true, new Function3<List<? extends TabPosition>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, Composer composer2, Integer num) {
                                        invoke((List<TabPosition>) list, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(List<TabPosition> tabPositions, Composer composer2, int i13) {
                                        Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
                                        ComposerKt.sourceInformation(composer2, "C228@11444L92:TabRow.kt#jmzs0o");
                                        TabRowDefaults.INSTANCE.m1042Indicator9IZ8Weo(TabRowDefaults.INSTANCE.tabIndicatorOffset(Modifier.INSTANCE, tabPositions.get(i)), 0.0f, 0L, composer2, KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                                    }
                                }) : function32;
                                if (i7 != 0) {
                                    i8 = i4;
                                    m849getLambda2$material_release = ComposableSingletons$TabRowKt.INSTANCE.m849getLambda2$material_release();
                                    startRestartGroup.endDefaults();
                                    final float f4 = m1045getScrollableTabRowPaddingD9Ej5fM;
                                    final Function2<? super Composer, ? super Integer, Unit> function23 = m849getLambda2$material_release;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34 = composableLambda;
                                    final int i13 = i8;
                                    SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                            invoke(composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer2, int i14) {
                                            ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                                            if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                                ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                                                composer2.startReplaceableGroup(-723524056);
                                                ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                                                composer2.startReplaceableGroup(-3687241);
                                                ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                                                Object rememberedValue = composer2.rememberedValue();
                                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                                                    composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                                    rememberedValue = compositionScopedCoroutineScopeCanceller;
                                                }
                                                composer2.endReplaceableGroup();
                                                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                                                composer2.endReplaceableGroup();
                                                composer2.startReplaceableGroup(-3686552);
                                                ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                                                boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                                                Object rememberedValue2 = composer2.rememberedValue();
                                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                    rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                                                    composer2.updateRememberedValue(rememberedValue2);
                                                }
                                                composer2.endReplaceableGroup();
                                                final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                                                Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                                                final float f5 = f4;
                                                final Function2<Composer, Integer, Unit> function24 = tabs;
                                                final Function2<Composer, Integer, Unit> function25 = function23;
                                                final int i15 = i;
                                                final Function3<List<TabPosition>, Composer, Integer, Unit> function35 = function34;
                                                final int i16 = i13;
                                                SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                                        return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                                    }

                                                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                                    public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j8) {
                                                        float f6;
                                                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                                        f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                                                        int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                                                        final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                                                        long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j8, i17, 0, 0, 0, 14, null);
                                                        List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                                        ArrayList arrayList = new ArrayList(subcompose.size());
                                                        int size = subcompose.size();
                                                        for (int i19 = 0; i19 < size; i19++) {
                                                            arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                                                        }
                                                        final ArrayList arrayList2 = arrayList;
                                                        final Ref.IntRef intRef = new Ref.IntRef();
                                                        intRef.element = i18 * 2;
                                                        final Ref.IntRef intRef2 = new Ref.IntRef();
                                                        int size2 = arrayList2.size();
                                                        for (int i20 = 0; i20 < size2; i20++) {
                                                            Placeable placeable = (Placeable) arrayList2.get(i20);
                                                            intRef.element += placeable.getWidth();
                                                            intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                                        }
                                                        int i21 = intRef.element;
                                                        int i22 = intRef2.element;
                                                        final Function2<Composer, Integer, Unit> function26 = function25;
                                                        final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                                        final int i23 = i15;
                                                        final Function3<List<TabPosition>, Composer, Integer, Unit> function36 = function35;
                                                        final int i24 = i16;
                                                        return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                                invoke2(placementScope);
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                            public final void invoke2(Placeable.PlacementScope layout) {
                                                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                                final ArrayList arrayList3 = new ArrayList();
                                                                int i25 = i18;
                                                                List<Placeable> list = arrayList2;
                                                                SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                                int size3 = list.size();
                                                                int i26 = i25;
                                                                for (int i27 = 0; i27 < size3; i27++) {
                                                                    Placeable placeable2 = list.get(i27);
                                                                    Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                                                    arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                                                    i26 += placeable2.getWidth();
                                                                }
                                                                List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                                long j9 = j8;
                                                                Ref.IntRef intRef3 = intRef;
                                                                Ref.IntRef intRef4 = intRef2;
                                                                int size4 = subcompose2.size();
                                                                for (int i28 = 0; i28 < size4; i28++) {
                                                                    Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                                                    Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                                    intRef3 = intRef3;
                                                                    intRef4 = intRef4;
                                                                    size4 = size4;
                                                                }
                                                                SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                                                TabSlots tabSlots = TabSlots.Indicator;
                                                                final Function3<List<TabPosition>, Composer, Integer, Unit> function37 = function36;
                                                                final int i29 = i24;
                                                                List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    {
                                                                        super(2);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                                        invoke(composer3, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(Composer composer3, int i30) {
                                                                        ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                                                        if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                                            composer3.skipToGroupEnd();
                                                                        } else {
                                                                            function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                                                        }
                                                                    }
                                                                }));
                                                                Ref.IntRef intRef5 = intRef;
                                                                Ref.IntRef intRef6 = intRef2;
                                                                int size5 = subcompose3.size();
                                                                for (int i30 = 0; i30 < size5; i30++) {
                                                                    Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                                }
                                                                scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                                            }
                                                        }, 4, null);
                                                    }
                                                }, composer2, 0, 0);
                                                return;
                                            }
                                            composer2.skipToGroupEnd();
                                        }
                                    }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
                                    Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = composableLambda;
                                    function22 = m849getLambda2$material_release;
                                    modifier2 = companion;
                                    long j8 = j4;
                                    f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
                                    j6 = j5;
                                    j7 = j8;
                                    function33 = function35;
                                }
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                if ((i3 & 8) != 0) {
                                    i4 &= -7169;
                                }
                                companion = modifier;
                                j5 = j;
                                m1045getScrollableTabRowPaddingD9Ej5fM = f2;
                                composableLambda = function32;
                            }
                            i8 = i4;
                            m849getLambda2$material_release = function2;
                            startRestartGroup.endDefaults();
                            final float f42 = m1045getScrollableTabRowPaddingD9Ej5fM;
                            final Function2<? super Composer, ? super Integer, Unit> function232 = m849getLambda2$material_release;
                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function342 = composableLambda;
                            final int i132 = i8;
                            SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i14) {
                                    ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                                    if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                        ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                                        composer2.startReplaceableGroup(-723524056);
                                        ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                                        composer2.startReplaceableGroup(-3687241);
                                        ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                                        Object rememberedValue = composer2.rememberedValue();
                                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                                            composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                            rememberedValue = compositionScopedCoroutineScopeCanceller;
                                        }
                                        composer2.endReplaceableGroup();
                                        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                                        composer2.endReplaceableGroup();
                                        composer2.startReplaceableGroup(-3686552);
                                        ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                                        boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                                        Object rememberedValue2 = composer2.rememberedValue();
                                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                                            composer2.updateRememberedValue(rememberedValue2);
                                        }
                                        composer2.endReplaceableGroup();
                                        final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                                        Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                                        final float f5 = f42;
                                        final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                                        final Function2<? super Composer, ? super Integer, Unit> function25 = function232;
                                        final int i15 = i;
                                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function352 = function342;
                                        final int i16 = i132;
                                        SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                                return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                            }

                                            /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                            public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j82) {
                                                float f6;
                                                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                                f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                                                int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                                                final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                                                long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j82, i17, 0, 0, 0, 14, null);
                                                List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                                ArrayList arrayList = new ArrayList(subcompose.size());
                                                int size = subcompose.size();
                                                for (int i19 = 0; i19 < size; i19++) {
                                                    arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                                                }
                                                final List<? extends Placeable> arrayList2 = arrayList;
                                                final Ref.IntRef intRef = new Ref.IntRef();
                                                intRef.element = i18 * 2;
                                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                                int size2 = arrayList2.size();
                                                for (int i20 = 0; i20 < size2; i20++) {
                                                    Placeable placeable = (Placeable) arrayList2.get(i20);
                                                    intRef.element += placeable.getWidth();
                                                    intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                                }
                                                int i21 = intRef.element;
                                                int i22 = intRef2.element;
                                                final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                                final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                                final int i23 = i15;
                                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function352;
                                                final int i24 = i16;
                                                return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                        invoke2(placementScope);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(Placeable.PlacementScope layout) {
                                                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                        final List<TabPosition> arrayList3 = new ArrayList();
                                                        int i25 = i18;
                                                        List<Placeable> list = arrayList2;
                                                        SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                        int size3 = list.size();
                                                        int i26 = i25;
                                                        for (int i27 = 0; i27 < size3; i27++) {
                                                            Placeable placeable2 = list.get(i27);
                                                            Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                                            arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                                            i26 += placeable2.getWidth();
                                                        }
                                                        List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                        long j9 = j82;
                                                        Ref.IntRef intRef3 = intRef;
                                                        Ref.IntRef intRef4 = intRef2;
                                                        int size4 = subcompose2.size();
                                                        for (int i28 = 0; i28 < size4; i28++) {
                                                            Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                                            Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                            intRef3 = intRef3;
                                                            intRef4 = intRef4;
                                                            size4 = size4;
                                                        }
                                                        SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                                        TabSlots tabSlots = TabSlots.Indicator;
                                                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                                        final int i29 = i24;
                                                        List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(2);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function2
                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                                invoke(composer3, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(Composer composer3, int i30) {
                                                                ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                                                if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                                    composer3.skipToGroupEnd();
                                                                } else {
                                                                    function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                                                }
                                                            }
                                                        }));
                                                        Ref.IntRef intRef5 = intRef;
                                                        Ref.IntRef intRef6 = intRef2;
                                                        int size5 = subcompose3.size();
                                                        for (int i30 = 0; i30 < size5; i30++) {
                                                            Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                        }
                                                        scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                                    }
                                                }, 4, null);
                                            }
                                        }, composer2, 0, 0);
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
                            Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function352 = composableLambda;
                            function22 = m849getLambda2$material_release;
                            modifier2 = companion;
                            long j82 = j4;
                            f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
                            j6 = j5;
                            j7 = j82;
                            function33 = function352;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            modifier2 = modifier;
                            function22 = function2;
                            j6 = j3;
                            j7 = j4;
                            f3 = f2;
                            function33 = function32;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                            return;
                        }
                        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$3
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i14) {
                                TabRowKt.m1048ScrollableTabRowsKfQg0A(i, modifier2, j6, j7, f3, function33, function22, tabs, composer2, i2 | 1, i3);
                            }
                        });
                        return;
                    }
                    i4 |= i9;
                    if (((23967451 & i4) ^ 4793490) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if ((i3 & 4) != 0) {
                    }
                    if ((i3 & 8) != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    i8 = i4;
                    m849getLambda2$material_release = function2;
                    startRestartGroup.endDefaults();
                    final float f422 = m1045getScrollableTabRowPaddingD9Ej5fM;
                    final Function2<? super Composer, ? super Integer, Unit> function2322 = m849getLambda2$material_release;
                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3422 = composableLambda;
                    final int i1322 = i8;
                    SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i14) {
                            ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                            if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                                composer2.startReplaceableGroup(-723524056);
                                ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                                composer2.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                                Object rememberedValue = composer2.rememberedValue();
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                                    composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                    rememberedValue = compositionScopedCoroutineScopeCanceller;
                                }
                                composer2.endReplaceableGroup();
                                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-3686552);
                                ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                                boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                                Object rememberedValue2 = composer2.rememberedValue();
                                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                                    composer2.updateRememberedValue(rememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                                Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                                final float f5 = f422;
                                final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                                final Function2<? super Composer, ? super Integer, Unit> function25 = function2322;
                                final int i15 = i;
                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3522 = function3422;
                                final int i16 = i1322;
                                SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                        return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                    }

                                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                    public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j822) {
                                        float f6;
                                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                        f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                                        int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                                        final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                                        long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j822, i17, 0, 0, 0, 14, null);
                                        List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                        ArrayList arrayList = new ArrayList(subcompose.size());
                                        int size = subcompose.size();
                                        for (int i19 = 0; i19 < size; i19++) {
                                            arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                                        }
                                        final List<? extends Placeable> arrayList2 = arrayList;
                                        final Ref.IntRef intRef = new Ref.IntRef();
                                        intRef.element = i18 * 2;
                                        final Ref.IntRef intRef2 = new Ref.IntRef();
                                        int size2 = arrayList2.size();
                                        for (int i20 = 0; i20 < size2; i20++) {
                                            Placeable placeable = (Placeable) arrayList2.get(i20);
                                            intRef.element += placeable.getWidth();
                                            intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                        }
                                        int i21 = intRef.element;
                                        int i22 = intRef2.element;
                                        final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                        final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                        final int i23 = i15;
                                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function3522;
                                        final int i24 = i16;
                                        return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                invoke2(placementScope);
                                                return Unit.INSTANCE;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(Placeable.PlacementScope layout) {
                                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                                final List<TabPosition> arrayList3 = new ArrayList();
                                                int i25 = i18;
                                                List<Placeable> list = arrayList2;
                                                SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                                int size3 = list.size();
                                                int i26 = i25;
                                                for (int i27 = 0; i27 < size3; i27++) {
                                                    Placeable placeable2 = list.get(i27);
                                                    Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                                    arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                                    i26 += placeable2.getWidth();
                                                }
                                                List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                                long j9 = j822;
                                                Ref.IntRef intRef3 = intRef;
                                                Ref.IntRef intRef4 = intRef2;
                                                int size4 = subcompose2.size();
                                                for (int i28 = 0; i28 < size4; i28++) {
                                                    Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                                    Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    intRef3 = intRef3;
                                                    intRef4 = intRef4;
                                                    size4 = size4;
                                                }
                                                SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                                TabSlots tabSlots = TabSlots.Indicator;
                                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                                final int i29 = i24;
                                                List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                        invoke(composer3, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer3, int i30) {
                                                        ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                                        if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                            composer3.skipToGroupEnd();
                                                        } else {
                                                            function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                                        }
                                                    }
                                                }));
                                                Ref.IntRef intRef5 = intRef;
                                                Ref.IntRef intRef6 = intRef2;
                                                int size5 = subcompose3.size();
                                                for (int i30 = 0; i30 < size5; i30++) {
                                                    Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                }
                                                scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                            }
                                        }, 4, null);
                                    }
                                }, composer2, 0, 0);
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
                    Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3522 = composableLambda;
                    function22 = m849getLambda2$material_release;
                    modifier2 = companion;
                    long j822 = j4;
                    f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
                    j6 = j5;
                    j7 = j822;
                    function33 = function3522;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function32 = function3;
                i7 = i3 & 64;
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                }
                i4 |= i9;
                if (((23967451 & i4) ^ 4793490) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i12 != 0) {
                }
                if ((i3 & 4) != 0) {
                }
                if ((i3 & 8) != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if (i7 != 0) {
                }
                i8 = i4;
                m849getLambda2$material_release = function2;
                startRestartGroup.endDefaults();
                final float f4222 = m1045getScrollableTabRowPaddingD9Ej5fM;
                final Function2<? super Composer, ? super Integer, Unit> function23222 = m849getLambda2$material_release;
                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34222 = composableLambda;
                final int i13222 = i8;
                SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i14) {
                        ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                        if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                            ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                            composer2.startReplaceableGroup(-723524056);
                            ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                            composer2.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                            Object rememberedValue = composer2.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                                composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                rememberedValue = compositionScopedCoroutineScopeCanceller;
                            }
                            composer2.endReplaceableGroup();
                            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-3686552);
                            ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                            boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                            Object rememberedValue2 = composer2.rememberedValue();
                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                                composer2.updateRememberedValue(rememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                            Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                            final float f5 = f4222;
                            final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                            final Function2<? super Composer, ? super Integer, Unit> function25 = function23222;
                            final int i15 = i;
                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35222 = function34222;
                            final int i16 = i13222;
                            SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                    return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                }

                                /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j8222) {
                                    float f6;
                                    Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                    f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                                    int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                                    final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                                    long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j8222, i17, 0, 0, 0, 14, null);
                                    List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                    ArrayList arrayList = new ArrayList(subcompose.size());
                                    int size = subcompose.size();
                                    for (int i19 = 0; i19 < size; i19++) {
                                        arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                                    }
                                    final List<? extends Placeable> arrayList2 = arrayList;
                                    final Ref.IntRef intRef = new Ref.IntRef();
                                    intRef.element = i18 * 2;
                                    final Ref.IntRef intRef2 = new Ref.IntRef();
                                    int size2 = arrayList2.size();
                                    for (int i20 = 0; i20 < size2; i20++) {
                                        Placeable placeable = (Placeable) arrayList2.get(i20);
                                        intRef.element += placeable.getWidth();
                                        intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                    }
                                    int i21 = intRef.element;
                                    int i22 = intRef2.element;
                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                    final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                    final int i23 = i15;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function35222;
                                    final int i24 = i16;
                                    return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                            invoke2(placementScope);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(Placeable.PlacementScope layout) {
                                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                            final List<TabPosition> arrayList3 = new ArrayList();
                                            int i25 = i18;
                                            List<Placeable> list = arrayList2;
                                            SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                            int size3 = list.size();
                                            int i26 = i25;
                                            for (int i27 = 0; i27 < size3; i27++) {
                                                Placeable placeable2 = list.get(i27);
                                                Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                                arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                                i26 += placeable2.getWidth();
                                            }
                                            List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                            long j9 = j8222;
                                            Ref.IntRef intRef3 = intRef;
                                            Ref.IntRef intRef4 = intRef2;
                                            int size4 = subcompose2.size();
                                            for (int i28 = 0; i28 < size4; i28++) {
                                                Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                                Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                intRef3 = intRef3;
                                                intRef4 = intRef4;
                                                size4 = size4;
                                            }
                                            SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                            TabSlots tabSlots = TabSlots.Indicator;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                            final int i29 = i24;
                                            List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                    invoke(composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer3, int i30) {
                                                    ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                                    if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                        composer3.skipToGroupEnd();
                                                    } else {
                                                        function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                                    }
                                                }
                                            }));
                                            Ref.IntRef intRef5 = intRef;
                                            Ref.IntRef intRef6 = intRef2;
                                            int size5 = subcompose3.size();
                                            for (int i30 = 0; i30 < size5; i30++) {
                                                Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                            }
                                            scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                        }
                                    }, 4, null);
                                }
                            }, composer2, 0, 0);
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
                Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35222 = composableLambda;
                function22 = m849getLambda2$material_release;
                modifier2 = companion;
                long j8222 = j4;
                f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
                j6 = j5;
                j7 = j8222;
                function33 = function35222;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            f2 = f;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            function32 = function3;
            i7 = i3 & 64;
            if (i7 == 0) {
            }
            if ((i3 & 128) != 0) {
            }
            i4 |= i9;
            if (((23967451 & i4) ^ 4793490) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i12 != 0) {
            }
            if ((i3 & 4) != 0) {
            }
            if ((i3 & 8) != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            i8 = i4;
            m849getLambda2$material_release = function2;
            startRestartGroup.endDefaults();
            final float f42222 = m1045getScrollableTabRowPaddingD9Ej5fM;
            final Function2<? super Composer, ? super Integer, Unit> function232222 = m849getLambda2$material_release;
            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function342222 = composableLambda;
            final int i132222 = i8;
            SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i14) {
                    ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                    if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                        ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                        composer2.startReplaceableGroup(-723524056);
                        ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                        composer2.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                        Object rememberedValue = composer2.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                            composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                            rememberedValue = compositionScopedCoroutineScopeCanceller;
                        }
                        composer2.endReplaceableGroup();
                        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                        composer2.endReplaceableGroup();
                        composer2.startReplaceableGroup(-3686552);
                        ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                        boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                        Object rememberedValue2 = composer2.rememberedValue();
                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        composer2.endReplaceableGroup();
                        final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                        Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                        final float f5 = f42222;
                        final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                        final Function2<? super Composer, ? super Integer, Unit> function25 = function232222;
                        final int i15 = i;
                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function352222 = function342222;
                        final int i16 = i132222;
                        SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                            }

                            /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j82222) {
                                float f6;
                                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                                int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                                final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                                long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j82222, i17, 0, 0, 0, 14, null);
                                List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                                ArrayList arrayList = new ArrayList(subcompose.size());
                                int size = subcompose.size();
                                for (int i19 = 0; i19 < size; i19++) {
                                    arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                                }
                                final List<? extends Placeable> arrayList2 = arrayList;
                                final Ref.IntRef intRef = new Ref.IntRef();
                                intRef.element = i18 * 2;
                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                int size2 = arrayList2.size();
                                for (int i20 = 0; i20 < size2; i20++) {
                                    Placeable placeable = (Placeable) arrayList2.get(i20);
                                    intRef.element += placeable.getWidth();
                                    intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                }
                                int i21 = intRef.element;
                                int i22 = intRef2.element;
                                final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                                final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                final int i23 = i15;
                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function352222;
                                final int i24 = i16;
                                return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope layout) {
                                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                        final List<TabPosition> arrayList3 = new ArrayList();
                                        int i25 = i18;
                                        List<Placeable> list = arrayList2;
                                        SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                        int size3 = list.size();
                                        int i26 = i25;
                                        for (int i27 = 0; i27 < size3; i27++) {
                                            Placeable placeable2 = list.get(i27);
                                            Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                            arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                            i26 += placeable2.getWidth();
                                        }
                                        List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                        long j9 = j82222;
                                        Ref.IntRef intRef3 = intRef;
                                        Ref.IntRef intRef4 = intRef2;
                                        int size4 = subcompose2.size();
                                        for (int i28 = 0; i28 < size4; i28++) {
                                            Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                            Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                            intRef3 = intRef3;
                                            intRef4 = intRef4;
                                            size4 = size4;
                                        }
                                        SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                        TabSlots tabSlots = TabSlots.Indicator;
                                        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                        final int i29 = i24;
                                        List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i30) {
                                                ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                                if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                } else {
                                                    function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                                }
                                            }
                                        }));
                                        Ref.IntRef intRef5 = intRef;
                                        Ref.IntRef intRef6 = intRef2;
                                        int size5 = subcompose3.size();
                                        for (int i30 = 0; i30 < size5; i30++) {
                                            Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                        }
                                        scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                    }
                                }, 4, null);
                            }
                        }, composer2, 0, 0);
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
            Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function352222 = composableLambda;
            function22 = m849getLambda2$material_release;
            modifier2 = companion;
            long j82222 = j4;
            f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
            j6 = j5;
            j7 = j82222;
            function33 = function352222;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i2 & 896) != 0) {
        }
        if ((i2 & 7168) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        f2 = f;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        function32 = function3;
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        if ((i3 & 128) != 0) {
        }
        i4 |= i9;
        if (((23967451 & i4) ^ 4793490) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i12 != 0) {
        }
        if ((i3 & 4) != 0) {
        }
        if ((i3 & 8) != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        i8 = i4;
        m849getLambda2$material_release = function2;
        startRestartGroup.endDefaults();
        final float f422222 = m1045getScrollableTabRowPaddingD9Ej5fM;
        final Function2<? super Composer, ? super Integer, Unit> function2322222 = m849getLambda2$material_release;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3422222 = composableLambda;
        final int i1322222 = i8;
        SurfaceKt.m1019SurfaceFjzlyU(companion, (Shape) null, j5, j4, (BorderStroke) null, 0.0f, ComposableLambdaKt.composableLambda(startRestartGroup, -819902336, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i14) {
                ComposerKt.sourceInformation(composer2, "C242@11818L21,243@11869L24,244@11926L185,250@12120L2577:TabRow.kt#jmzs0o");
                if (((i14 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                    ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
                    composer2.startReplaceableGroup(-723524056);
                    ComposerKt.sourceInformation(composer2, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                    composer2.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(composer2, "C(remember):Composables.kt#9igjgp");
                    Object rememberedValue = composer2.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2));
                        composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                        rememberedValue = compositionScopedCoroutineScopeCanceller;
                    }
                    composer2.endReplaceableGroup();
                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                    composer2.endReplaceableGroup();
                    composer2.startReplaceableGroup(-3686552);
                    ComposerKt.sourceInformation(composer2, "C(remember)P(1,2):Composables.kt#9igjgp");
                    boolean changed = composer2.changed(rememberScrollState) | composer2.changed(coroutineScope);
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new ScrollableTabData(rememberScrollState, coroutineScope);
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    composer2.endReplaceableGroup();
                    final ScrollableTabData scrollableTabData = (ScrollableTabData) rememberedValue2;
                    Modifier clipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), rememberScrollState, false, null, false, 14, null)));
                    final float f5 = f422222;
                    final Function2<? super Composer, ? super Integer, Unit> function24 = tabs;
                    final Function2<? super Composer, ? super Integer, Unit> function25 = function2322222;
                    final int i15 = i;
                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3522222 = function3422222;
                    final int i16 = i1322222;
                    SubcomposeLayoutKt.SubcomposeLayout(clipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                            return m1050invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                        }

                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final MeasureResult m1050invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, final long j822222) {
                            float f6;
                            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                            f6 = TabRowKt.ScrollableTabRowMinimumTabWidth;
                            int i17 = SubcomposeLayout.mo320roundToPx0680j_4(f6);
                            final int i18 = SubcomposeLayout.mo320roundToPx0680j_4(f5);
                            long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j822222, i17, 0, 0, 0, 14, null);
                            List<Measurable> subcompose = SubcomposeLayout.subcompose(TabSlots.Tabs, function24);
                            ArrayList arrayList = new ArrayList(subcompose.size());
                            int size = subcompose.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                arrayList.add(subcompose.get(i19).mo2835measureBRTryo0(m3371copyZbe2FdA$default));
                            }
                            final List<? extends Placeable> arrayList2 = arrayList;
                            final Ref.IntRef intRef = new Ref.IntRef();
                            intRef.element = i18 * 2;
                            final Ref.IntRef intRef2 = new Ref.IntRef();
                            int size2 = arrayList2.size();
                            for (int i20 = 0; i20 < size2; i20++) {
                                Placeable placeable = (Placeable) arrayList2.get(i20);
                                intRef.element += placeable.getWidth();
                                intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                            }
                            int i21 = intRef.element;
                            int i22 = intRef2.element;
                            final Function2<? super Composer, ? super Integer, Unit> function26 = function25;
                            final ScrollableTabData scrollableTabData2 = scrollableTabData;
                            final int i23 = i15;
                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function3522222;
                            final int i24 = i16;
                            return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, i21, i22, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope layout) {
                                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                    final List<TabPosition> arrayList3 = new ArrayList();
                                    int i25 = i18;
                                    List<Placeable> list = arrayList2;
                                    SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                    int size3 = list.size();
                                    int i26 = i25;
                                    for (int i27 = 0; i27 < size3; i27++) {
                                        Placeable placeable2 = list.get(i27);
                                        Placeable.PlacementScope.placeRelative$default(layout, placeable2, i26, 0, 0.0f, 4, null);
                                        arrayList3.add(new TabPosition(subcomposeMeasureScope.mo323toDpu2uoSUM(i26), subcomposeMeasureScope.mo323toDpu2uoSUM(placeable2.getWidth()), null));
                                        i26 += placeable2.getWidth();
                                    }
                                    List<Measurable> subcompose2 = SubcomposeLayout.subcompose(TabSlots.Divider, function26);
                                    long j9 = j822222;
                                    Ref.IntRef intRef3 = intRef;
                                    Ref.IntRef intRef4 = intRef2;
                                    int size4 = subcompose2.size();
                                    for (int i28 = 0; i28 < size4; i28++) {
                                        Placeable mo2835measureBRTryo0 = subcompose2.get(i28).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j9, intRef3.element, intRef3.element, 0, 0, 8, null));
                                        Placeable.PlacementScope.placeRelative$default(layout, mo2835measureBRTryo0, 0, intRef4.element - mo2835measureBRTryo0.getHeight(), 0.0f, 4, null);
                                        intRef3 = intRef3;
                                        intRef4 = intRef4;
                                        size4 = size4;
                                    }
                                    SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                    TabSlots tabSlots = TabSlots.Indicator;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                    final int i29 = i24;
                                    List<Measurable> subcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-985545011, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i30) {
                                            ComposerKt.sourceInformation(composer3, "C298@14244L23:TabRow.kt#jmzs0o");
                                            if (((i30 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                            } else {
                                                function37.invoke(arrayList3, composer3, Integer.valueOf(((i29 >> 12) & 112) | 8));
                                            }
                                        }
                                    }));
                                    Ref.IntRef intRef5 = intRef;
                                    Ref.IntRef intRef6 = intRef2;
                                    int size5 = subcompose3.size();
                                    for (int i30 = 0; i30 < size5; i30++) {
                                        Placeable.PlacementScope.placeRelative$default(layout, subcompose3.get(i30).mo2835measureBRTryo0(Constraints.INSTANCE.m3388fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                    }
                                    scrollableTabData2.onLaidOut(SubcomposeLayout, i18, arrayList3, i23);
                                }
                            }, 4, null);
                        }
                    }, composer2, 0, 0);
                    return;
                }
                composer2.skipToGroupEnd();
            }
        }), startRestartGroup, ((i8 >> 3) & 14) | 1572864 | (i8 & 896) | (i8 & 7168), 50);
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3522222 = composableLambda;
        function22 = m849getLambda2$material_release;
        modifier2 = companion;
        long j822222 = j4;
        f3 = m1045getScrollableTabRowPaddingD9Ej5fM;
        j6 = j5;
        j7 = j822222;
        function33 = function3522222;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }
}
