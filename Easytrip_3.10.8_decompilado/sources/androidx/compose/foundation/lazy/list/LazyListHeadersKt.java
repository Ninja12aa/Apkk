package androidx.compose.foundation.lazy.list;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LazyListHeaders.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\u001aF\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0000¨\u0006\f"}, d2 = {"findOrComposeLazyListHeader", "Landroidx/compose/foundation/lazy/list/LazyListPositionedItem;", "composedVisibleItems", "", "itemProvider", "Landroidx/compose/foundation/lazy/list/LazyMeasuredItemProvider;", "headerIndexes", "", "", "beforeContentPadding", "layoutWidth", "layoutHeight", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyListHeadersKt {
    public static final LazyListPositionedItem findOrComposeLazyListHeader(List<LazyListPositionedItem> composedVisibleItems, LazyMeasuredItemProvider itemProvider, List<Integer> headerIndexes, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(composedVisibleItems, "composedVisibleItems");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        Intrinsics.checkNotNullParameter(headerIndexes, "headerIndexes");
        int index = ((LazyListPositionedItem) CollectionsKt.first((List) composedVisibleItems)).getIndex();
        int size = headerIndexes.size();
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            if (headerIndexes.get(i6).intValue() > index) {
                break;
            }
            i4 = headerIndexes.get(i6).intValue();
            i5 = ((i7 < 0 || i7 > CollectionsKt.getLastIndex(headerIndexes)) ? -1 : headerIndexes.get(i7)).intValue();
            i6 = i7;
        }
        int size2 = composedVisibleItems.size();
        int i8 = Integer.MIN_VALUE;
        int i9 = Integer.MIN_VALUE;
        int i10 = -1;
        int i11 = 0;
        while (i11 < size2) {
            int i12 = i11 + 1;
            LazyListPositionedItem lazyListPositionedItem = composedVisibleItems.get(i11);
            if (lazyListPositionedItem.getIndex() == i4) {
                i8 = lazyListPositionedItem.getOffset();
                i10 = i11;
            } else if (lazyListPositionedItem.getIndex() == i5) {
                i9 = lazyListPositionedItem.getOffset();
            }
            i11 = i12;
        }
        if (i4 == -1) {
            return null;
        }
        LazyMeasuredItem m529getAndMeasureoA9DU0 = itemProvider.m529getAndMeasureoA9DU0(DataIndex.m494constructorimpl(i4));
        int max = i8 != Integer.MIN_VALUE ? Math.max(-i, i8) : -i;
        if (i9 != Integer.MIN_VALUE) {
            max = Math.min(max, i9 - m529getAndMeasureoA9DU0.getSize());
        }
        LazyListPositionedItem position = m529getAndMeasureoA9DU0.position(max, i2, i3);
        if (i10 != -1) {
            composedVisibleItems.set(i10, position);
        } else {
            composedVisibleItems.add(0, position);
        }
        return position;
    }
}
