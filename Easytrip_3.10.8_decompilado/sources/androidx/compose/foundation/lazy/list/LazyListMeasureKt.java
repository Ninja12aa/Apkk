package androidx.compose.foundation.lazy.list;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: LazyListMeasure.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ax\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\u001aØ\u0001\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\f\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(2/\u0010)\u001a+\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+¢\u0006\u0002\b.\u0012\u0004\u0012\u00020/0*H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00062"}, d2 = {"calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/list/LazyListPositionedItem;", FirebaseAnalytics.Param.ITEMS, "", "Landroidx/compose/foundation/lazy/list/LazyMeasuredItem;", "layoutWidth", "", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "measureLazyList", "Landroidx/compose/foundation/lazy/list/LazyListMeasureResult;", "itemsCount", "itemProvider", "Landroidx/compose/foundation/lazy/list/LazyMeasuredItemProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "firstVisibleItemIndex", "Landroidx/compose/foundation/lazy/list/DataIndex;", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "placementAnimator", "Landroidx/compose/foundation/lazy/list/LazyListItemPlacementAnimator;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-wroFCeY", "(ILandroidx/compose/foundation/lazy/list/LazyMeasuredItemProvider;IIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/lazy/list/LazyListItemPlacementAnimator;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/list/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyListMeasureKt {
    /* renamed from: measureLazyList-wroFCeY, reason: not valid java name */
    public static final LazyListMeasureResult m520measureLazyListwroFCeY(int i, LazyMeasuredItemProvider lazyMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, float f, long j, boolean z, List<Integer> headerIndexes, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LayoutDirection layoutDirection, LazyListItemPlacementAnimator placementAnimator, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> layout) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        LazyMeasuredItem lazyMeasuredItem;
        final LazyListPositionedItem lazyListPositionedItem;
        LazyMeasuredItemProvider itemProvider = lazyMeasuredItemProvider;
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        Intrinsics.checkNotNullParameter(headerIndexes, "headerIndexes");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(placementAnimator, "placementAnimator");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i <= 0) {
            return new LazyListMeasureResult(null, 0, false, 0.0f, layout.invoke(Integer.valueOf(Constraints.m3382getMinWidthimpl(j)), Integer.valueOf(Constraints.m3381getMinHeightimpl(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.list.LazyListMeasureKt$measureLazyList$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope invoke) {
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }
            }), CollectionsKt.emptyList(), -i3, i4, 0);
        }
        int i15 = i5;
        if (i15 >= i) {
            i15 = DataIndex.m494constructorimpl(i - 1);
            i7 = 0;
        } else {
            i7 = i6;
        }
        int roundToInt = MathKt.roundToInt(f);
        int i16 = i7 - roundToInt;
        if (DataIndex.m497equalsimpl0(i15, DataIndex.m494constructorimpl(0)) && i16 < 0) {
            roundToInt += i16;
            i16 = 0;
        }
        ArrayList arrayList = new ArrayList();
        int i17 = i16 - i3;
        int i18 = -i3;
        int i19 = 0;
        while (i17 < 0 && i15 - DataIndex.m494constructorimpl(0) > 0) {
            int m494constructorimpl = DataIndex.m494constructorimpl(i15 - 1);
            LazyMeasuredItem m529getAndMeasureoA9DU0 = itemProvider.m529getAndMeasureoA9DU0(m494constructorimpl);
            arrayList.add(0, m529getAndMeasureoA9DU0);
            i19 = Math.max(i19, m529getAndMeasureoA9DU0.getCrossAxisSize());
            i17 += m529getAndMeasureoA9DU0.getSizeWithSpacings();
            i15 = m494constructorimpl;
        }
        if (i17 < i18) {
            roundToInt += i17;
            i17 = i18;
        }
        int i20 = i17 + i3;
        int i21 = i15;
        int coerceAtLeast = RangesKt.coerceAtLeast(i2 + i4, 0);
        int size = arrayList.size();
        int i22 = i21;
        int i23 = -i20;
        int i24 = i20;
        int i25 = 0;
        while (i25 < size) {
            int i26 = i25 + 1;
            LazyMeasuredItem lazyMeasuredItem2 = (LazyMeasuredItem) arrayList.get(i25);
            i22 = DataIndex.m494constructorimpl(i22 + 1);
            i23 += lazyMeasuredItem2.getSizeWithSpacings();
            i25 = i26;
        }
        int i27 = i23;
        int i28 = i22;
        while (true) {
            if ((i27 <= coerceAtLeast || arrayList.isEmpty()) && i28 < i) {
                int i29 = coerceAtLeast;
                LazyMeasuredItem m529getAndMeasureoA9DU02 = itemProvider.m529getAndMeasureoA9DU0(i28);
                int sizeWithSpacings = i27 + m529getAndMeasureoA9DU02.getSizeWithSpacings();
                if (sizeWithSpacings <= i18) {
                    i8 = sizeWithSpacings;
                    if (i28 != i - 1) {
                        i9 = DataIndex.m494constructorimpl(i28 + 1);
                        i24 -= m529getAndMeasureoA9DU02.getSizeWithSpacings();
                        i28 = DataIndex.m494constructorimpl(i28 + 1);
                        coerceAtLeast = i29;
                        i21 = i9;
                        i27 = i8;
                    }
                } else {
                    i8 = sizeWithSpacings;
                }
                int max = Math.max(i19, m529getAndMeasureoA9DU02.getCrossAxisSize());
                arrayList.add(m529getAndMeasureoA9DU02);
                i19 = max;
                i9 = i21;
                i28 = DataIndex.m494constructorimpl(i28 + 1);
                coerceAtLeast = i29;
                i21 = i9;
                i27 = i8;
            }
        }
        if (i27 < i2) {
            int i30 = i2 - i27;
            int i31 = i27 + i30;
            int i32 = i21;
            int i33 = i19;
            i13 = i24 - i30;
            while (i13 < i3 && i32 - DataIndex.m494constructorimpl(0) > 0) {
                i32 = DataIndex.m494constructorimpl(i32 - 1);
                int i34 = i18;
                LazyMeasuredItem m529getAndMeasureoA9DU03 = itemProvider.m529getAndMeasureoA9DU0(i32);
                arrayList.add(0, m529getAndMeasureoA9DU03);
                i33 = Math.max(i33, m529getAndMeasureoA9DU03.getCrossAxisSize());
                i13 += m529getAndMeasureoA9DU03.getSizeWithSpacings();
                itemProvider = lazyMeasuredItemProvider;
                i18 = i34;
            }
            i10 = i18;
            roundToInt += i30;
            if (i13 < 0) {
                roundToInt += i13;
                i12 = i33;
                i11 = i31 + i13;
                i13 = 0;
            } else {
                i12 = i33;
                i11 = i31;
            }
        } else {
            i10 = i18;
            i11 = i27;
            i12 = i19;
            i13 = i24;
        }
        float f2 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(roundToInt) || Math.abs(MathKt.roundToInt(f)) < Math.abs(roundToInt)) ? f : roundToInt;
        int i35 = -i13;
        LazyMeasuredItem lazyMeasuredItem3 = (LazyMeasuredItem) CollectionsKt.first((List) arrayList);
        if (i3 > 0) {
            int size2 = arrayList.size();
            LazyMeasuredItem lazyMeasuredItem4 = lazyMeasuredItem3;
            int i36 = 0;
            while (true) {
                if (i36 >= size2) {
                    i14 = i12;
                    lazyMeasuredItem = lazyMeasuredItem4;
                    break;
                }
                i14 = i12;
                int i37 = i36 + 1;
                int i38 = size2;
                int sizeWithSpacings2 = ((LazyMeasuredItem) arrayList.get(i36)).getSizeWithSpacings();
                lazyMeasuredItem = lazyMeasuredItem4;
                if (sizeWithSpacings2 > i13 || i36 == CollectionsKt.getLastIndex(arrayList)) {
                    break;
                }
                i13 -= sizeWithSpacings2;
                lazyMeasuredItem4 = (LazyMeasuredItem) arrayList.get(i37);
                size2 = i38;
                i36 = i37;
                i12 = i14;
            }
        } else {
            i14 = i12;
            lazyMeasuredItem = lazyMeasuredItem3;
        }
        int i39 = i13;
        int m3394constrainWidthK40F9xA = ConstraintsKt.m3394constrainWidthK40F9xA(j, z ? i14 : i11);
        int m3393constrainHeightK40F9xA = ConstraintsKt.m3393constrainHeightK40F9xA(j, z ? i11 : i14);
        float f3 = f2;
        final List<LazyListPositionedItem> calculateItemsOffsets = calculateItemsOffsets(arrayList, m3394constrainWidthK40F9xA, m3393constrainHeightK40F9xA, i11, i2, i35, z, vertical, horizontal, z2, density, layoutDirection);
        if (!headerIndexes.isEmpty()) {
            lazyListPositionedItem = LazyListHeadersKt.findOrComposeLazyListHeader(calculateItemsOffsets, lazyMeasuredItemProvider, headerIndexes, i3, m3394constrainWidthK40F9xA, m3393constrainHeightK40F9xA);
        } else {
            lazyListPositionedItem = null;
        }
        placementAnimator.onMeasured((int) f3, m3394constrainWidthK40F9xA, m3393constrainHeightK40F9xA, z2, calculateItemsOffsets, lazyMeasuredItemProvider);
        return new LazyListMeasureResult(lazyMeasuredItem, i39, i11 > i2, f3, layout.invoke(Integer.valueOf(m3394constrainWidthK40F9xA), Integer.valueOf(m3393constrainHeightK40F9xA), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.list.LazyListMeasureKt$measureLazyList$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope invoke) {
                Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                List<LazyListPositionedItem> list = calculateItemsOffsets;
                LazyListPositionedItem lazyListPositionedItem2 = lazyListPositionedItem;
                int size3 = list.size();
                int i40 = 0;
                while (i40 < size3) {
                    int i41 = i40 + 1;
                    LazyListPositionedItem lazyListPositionedItem3 = list.get(i40);
                    if (lazyListPositionedItem3 != lazyListPositionedItem2) {
                        lazyListPositionedItem3.place(invoke);
                    }
                    i40 = i41;
                }
                LazyListPositionedItem lazyListPositionedItem4 = lazyListPositionedItem;
                if (lazyListPositionedItem4 == null) {
                    return;
                }
                lazyListPositionedItem4.place(invoke);
            }
        }), calculateItemsOffsets, i10, Math.min(i11, i2) + i4, i);
    }

    private static final List<LazyListPositionedItem> calculateItemsOffsets(List<LazyMeasuredItem> list, int i, int i2, int i3, int i4, int i5, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LayoutDirection layoutDirection) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ArrayList arrayList = new ArrayList(list.size());
        if (z3) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = list.get(!z2 ? i7 : (size - i7) - 1).getSize();
            }
            int[] iArr2 = new int[size];
            for (int i8 = 0; i8 < size; i8++) {
                iArr2[i8] = 0;
            }
            if (z) {
                if (vertical == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                vertical.arrange(density, i6, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                horizontal.arrange(density, i6, iArr, layoutDirection, iArr2);
            }
            int i9 = 0;
            int i10 = 0;
            while (i9 < size) {
                int i11 = iArr2[i9];
                i9++;
                int i12 = i10 + 1;
                if (z2) {
                    i10 = (size - i10) - 1;
                }
                LazyMeasuredItem lazyMeasuredItem = list.get(i10);
                if (z2) {
                    i11 = (i6 - i11) - lazyMeasuredItem.getSize();
                }
                arrayList.add(z2 ? 0 : arrayList.size(), lazyMeasuredItem.position(i11, i, i2));
                i10 = i12;
            }
        } else {
            int size2 = list.size();
            int i13 = i5;
            for (int i14 = 0; i14 < size2; i14++) {
                LazyMeasuredItem lazyMeasuredItem2 = list.get(i14);
                arrayList.add(lazyMeasuredItem2.position(i13, i, i2));
                i13 += lazyMeasuredItem2.getSizeWithSpacings();
            }
        }
        return arrayList;
    }
}
