package p174kotlin.text;

import io.flutter.plugin.editing.SpellCheckPlugin;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.ranges.b;
import p174kotlin.sequences.Sequence;

/* JADX INFO: renamed from: kotlin.text.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B]\bF\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012:\u0010\b\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r0\t¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0082\u0004R\u000f\u0010\u0003\u001a\u00020\u0004X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0005\u001a\u00020\u0006X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0007\u001a\u00020\u0006X\u0082\u0084\b¢\u0006\u0002\n\u0000RC\u0010\b\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r0\t¢\u0006\u0002\b\u000eX\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lkotlin/text/DelimitedRangesSequence;", "Lkotlin/sequences/Sequence;", "Lkotlin/ranges/IntRange;", "input", "", SpellCheckPlugin.START_INDEX_KEY, "", "limit", "getNextMatch", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "currentIndex", "Lkotlin/Pair;", "Lkotlin/ExtensionFunctionType;", "<init>", "(Ljava/lang/CharSequence;IILkotlin/jvm/functions/Function2;)V", "iterator", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DelimitedRangesSequence implements Sequence<IntRange> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CharSequence f32942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> f32945d;

    /* JADX INFO: renamed from: kotlin.text.b$a */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\u0017\u001a\u00020\u0018H\u0082\u0080\u0004J\n\u0010\u0019\u001a\u00020\u0002H\u0096\u0082\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u0096\u0082\u0004R\u001b\u0010\u0003\u001a\u00020\u0004X\u0086\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\u0004X\u0086\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001b\u0010\f\u001a\u00020\u0004X\u0086\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0002X\u0086\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u0004X\u0086\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\b¨\u0006\u001c"}, d2 = {"kotlin/text/DelimitedRangesSequence$iterator$1", "", "Lkotlin/ranges/IntRange;", "nextState", "", "getNextState", "()I", "setNextState", "(I)V", "currentStartIndex", "getCurrentStartIndex", "setCurrentStartIndex", "nextSearchIndex", "getNextSearchIndex", "setNextSearchIndex", "nextItem", "getNextItem", "()Lkotlin/ranges/IntRange;", "setNextItem", "(Lkotlin/ranges/IntRange;)V", "counter", "getCounter", "setCounter", "calcNext", "", "next", "hasNext", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a implements Iterator<IntRange>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32946a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public IntRange f32949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32950e;

        public a() {
            int iC = b.c(DelimitedRangesSequence.this.f32943b, 0, DelimitedRangesSequence.this.f32942a.length());
            this.f32947b = iC;
            this.f32948c = iC;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x0075  */
        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        public final void b() {
            Pair<Integer, Integer> pairInvoke;
            int i10 = this.f32948c;
            if (i10 < 0) {
                this.f32946a = 0;
                this.f32949d = null;
                return;
            }
            DelimitedRangesSequence delimitedRangesSequence = DelimitedRangesSequence.this;
            int i11 = delimitedRangesSequence.f32944c;
            if (i11 > 0) {
                int i12 = this.f32950e + 1;
                this.f32950e = i12;
                if (i12 >= i11) {
                    this.f32949d = new IntRange(this.f32947b, StringsKt.D(delimitedRangesSequence.f32942a));
                    this.f32948c = -1;
                } else if (i10 > delimitedRangesSequence.f32942a.length() && (pairInvoke = delimitedRangesSequence.f32945d.invoke(delimitedRangesSequence.f32942a, Integer.valueOf(this.f32948c))) != null) {
                    int iIntValue = pairInvoke.f31174a.intValue();
                    int iIntValue2 = pairInvoke.f31175b.intValue();
                    this.f32949d = b.f(this.f32947b, iIntValue);
                    int i13 = iIntValue + iIntValue2;
                    this.f32947b = i13;
                    this.f32948c = i13 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f32949d = new IntRange(this.f32947b, StringsKt.D(delimitedRangesSequence.f32942a));
                    this.f32948c = -1;
                }
            } else if (i10 > delimitedRangesSequence.f32942a.length()) {
                this.f32949d = new IntRange(this.f32947b, StringsKt.D(delimitedRangesSequence.f32942a));
                this.f32948c = -1;
            } else {
                int iIntValue3 = pairInvoke.f31174a.intValue();
                int iIntValue4 = pairInvoke.f31175b.intValue();
                this.f32949d = b.f(this.f32947b, iIntValue3);
                int i14 = iIntValue3 + iIntValue4;
                this.f32947b = i14;
                this.f32948c = i14 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f32946a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f32946a == -1) {
                b();
            }
            return this.f32946a == 1;
        }

        @Override // java.util.Iterator
        public final IntRange next() {
            if (this.f32946a == -1) {
                b();
            }
            if (this.f32946a == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.f32949d;
            Intrinsics.d(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f32949d = null;
            this.f32946a = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DelimitedRangesSequence(@NotNull CharSequence input, int i10, int i11, @NotNull Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f32942a = input;
        this.f32943b = i10;
        this.f32944c = i11;
        this.f32945d = getNextMatch;
    }

    @Override // p174kotlin.sequences.Sequence
    @NotNull
    public final Iterator<IntRange> iterator() {
        return new a();
    }
}
