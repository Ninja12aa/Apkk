package androidx.collection;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: ScatterSet.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@"}, d2 = {ExifInterface.LONGITUDE_EAST, "Lkotlin/sequences/SequenceScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1060}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: classes.dex */
final class MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MutableScatterSet<E> this$0;
    final /* synthetic */ MutableScatterSet$MutableSetWrapper$iterator$1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(MutableScatterSet<E> mutableScatterSet, MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1, Continuation<? super MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1> continuation) {
        super(2, continuation);
        this.this$0 = mutableScatterSet;
        this.this$1 = mutableScatterSet$MutableSetWrapper$iterator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, continuation);
        mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
        return ((MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00aa -> B:5:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0061 -> B:7:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c8 -> B:18:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0082 -> B:6:0x00b2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        MutableScatterSet<E> mutableScatterSet;
        MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1;
        long[] jArr;
        int length;
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
        int i;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            mutableScatterSet = this.this$0;
            mutableScatterSet$MutableSetWrapper$iterator$1 = this.this$1;
            jArr = mutableScatterSet.metadata;
            length = jArr.length - 2;
            if (length >= 0) {
                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = this;
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = this.I$3;
        int i4 = this.I$2;
        long j2 = this.J$0;
        int i5 = this.I$1;
        int i6 = this.I$0;
        long[] jArr2 = (long[]) this.L$3;
        MutableScatterSet<E> mutableScatterSet2 = (MutableScatterSet) this.L$2;
        MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$12 = (MutableScatterSet$MutableSetWrapper$iterator$1) this.L$1;
        SequenceScope sequenceScope2 = (SequenceScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> mutableScatterSet$MutableSetWrapper$iterator$1$iterator$12 = this;
        SequenceScope sequenceScope3 = sequenceScope2;
        MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$13 = mutableScatterSet$MutableSetWrapper$iterator$12;
        MutableScatterSet<E> mutableScatterSet3 = mutableScatterSet2;
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13 = mutableScatterSet$MutableSetWrapper$iterator$1$iterator$12;
        j2 >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                jArr = jArr2;
                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13;
                mutableScatterSet = mutableScatterSet3;
                mutableScatterSet$MutableSetWrapper$iterator$1 = mutableScatterSet$MutableSetWrapper$iterator$13;
                sequenceScope = sequenceScope3;
                int i7 = i6;
                i = i5;
                length = i7;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        sequenceScope3 = sequenceScope;
                        i3 = 0;
                        mutableScatterSet3 = mutableScatterSet;
                        mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13 = mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        jArr2 = jArr;
                        mutableScatterSet$MutableSetWrapper$iterator$13 = mutableScatterSet$MutableSetWrapper$iterator$1;
                        j2 = j;
                        int i8 = i;
                        i6 = length;
                        i5 = i8;
                        if (i3 < i4) {
                            if ((j2 & 255) < 128) {
                                int i9 = (i5 << 3) + i3;
                                mutableScatterSet$MutableSetWrapper$iterator$13.setCurrent(i9);
                                Object obj2 = mutableScatterSet3.elements[i9];
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.L$0 = sequenceScope3;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.L$1 = mutableScatterSet$MutableSetWrapper$iterator$13;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.L$2 = mutableScatterSet3;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.L$3 = jArr2;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.I$0 = i6;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.I$1 = i5;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.J$0 = j2;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.I$2 = i4;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.I$3 = i3;
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13.label = 1;
                                if (sequenceScope3.yield(obj2, mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableScatterSet$MutableSetWrapper$iterator$1$iterator$12 = mutableScatterSet$MutableSetWrapper$iterator$1$iterator$13;
                                mutableScatterSet2 = mutableScatterSet3;
                                mutableScatterSet$MutableSetWrapper$iterator$12 = mutableScatterSet$MutableSetWrapper$iterator$13;
                                sequenceScope2 = sequenceScope3;
                                SequenceScope sequenceScope32 = sequenceScope2;
                                MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$132 = mutableScatterSet$MutableSetWrapper$iterator$12;
                                MutableScatterSet<E> mutableScatterSet32 = mutableScatterSet2;
                                MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> mutableScatterSet$MutableSetWrapper$iterator$1$iterator$132 = mutableScatterSet$MutableSetWrapper$iterator$1$iterator$12;
                            }
                            j2 >>= 8;
                            i3++;
                            if (i3 < i4) {
                            }
                        }
                    } else if (i != length) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }
}
