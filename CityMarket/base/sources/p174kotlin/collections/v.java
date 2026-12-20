package p174kotlin.collections;

import E.z;
import p174kotlin.Metadata;
import p174kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b\b\u001a \u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0002\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u0002H\u0086\u0080\u0004\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u000b\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000bH\u0087\u0080\u0004¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"reverseElementIndex", "", "", "index", "reverseElementIndex$CollectionsKt__ReversedViewsKt", "reversePositionIndex", "reversePositionIndex$CollectionsKt__ReversedViewsKt", "reverseIteratorIndex", "reverseIteratorIndex$CollectionsKt__ReversedViewsKt", "asReversed", "T", "", "asReversedMutable", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class v extends u {
    public static final int v(ReversedList reversedList, int i10) {
        if (i10 >= 0 && i10 <= p.f(reversedList)) {
            return p.f(reversedList) - i10;
        }
        StringBuilder sbK = z.k(i10, "Element index ", " must be in range [");
        sbK.append(new IntRange(0, p.f(reversedList)));
        sbK.append("].");
        throw new IndexOutOfBoundsException(sbK.toString());
    }

    public static final int w(ReversedList reversedList, int i10) {
        if (i10 >= 0 && i10 <= reversedList.getF31201c()) {
            return reversedList.getF31201c() - i10;
        }
        StringBuilder sbK = z.k(i10, "Position index ", " must be in range [");
        sbK.append(new IntRange(0, reversedList.getF31201c()));
        sbK.append("].");
        throw new IndexOutOfBoundsException(sbK.toString());
    }
}
