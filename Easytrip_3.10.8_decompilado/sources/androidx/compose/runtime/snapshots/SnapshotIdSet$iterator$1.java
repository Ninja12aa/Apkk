package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import org.tukaani.xz.LZMA2Options;

/* compiled from: SnapshotIdSet.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 2}, l = {268, LZMA2Options.NICE_LEN_MAX, 280}, m = "invokeSuspend", n = {"$this$sequence", "belowBound", "$this$sequence", "$this$sequence"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes.dex */
final class SnapshotIdSet$iterator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SnapshotIdSet this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotIdSet$iterator$1(SnapshotIdSet snapshotIdSet, Continuation<? super SnapshotIdSet$iterator$1> continuation) {
        super(2, continuation);
        this.this$0 = snapshotIdSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SnapshotIdSet$iterator$1 snapshotIdSet$iterator$1 = new SnapshotIdSet$iterator$1(this.this$0, continuation);
        snapshotIdSet$iterator$1.L$0 = obj;
        return snapshotIdSet$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
        return ((SnapshotIdSet$iterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0078 -> B:32:0x007b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        int[] iArr;
        SequenceScope sequenceScope2;
        int length;
        int[] iArr2;
        int i;
        long j;
        SequenceScope sequenceScope3;
        int i2;
        long j2;
        SequenceScope sequenceScope4;
        int i3;
        long j3;
        int i4;
        long j4;
        int i5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            iArr = this.this$0.belowBound;
            if (iArr != null) {
                sequenceScope2 = sequenceScope;
                length = iArr.length;
                iArr2 = iArr;
                i = 0;
                if (i < length) {
                }
            }
            j = this.this$0.lowerSet;
            if (j != 0) {
            }
            j2 = this.this$0.upperSet;
            if (j2 != 0) {
            }
            return Unit.INSTANCE;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    int i7 = this.I$0;
                    sequenceScope4 = (SequenceScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i7;
                    while (i3 < 64) {
                        int i8 = i3 + 1;
                        j4 = this.this$0.upperSet;
                        if ((j4 & (1 << i3)) != 0) {
                            i5 = this.this$0.lowerBound;
                            this.L$0 = sequenceScope4;
                            this.L$1 = null;
                            this.I$0 = i8;
                            this.label = 3;
                            if (sequenceScope4.yield(Boxing.boxInt(i3 + 64 + i5), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        i3 = i8;
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$0;
            sequenceScope3 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            while (i2 < 64) {
                int i9 = i2 + 1;
                j3 = this.this$0.lowerSet;
                if ((j3 & (1 << i2)) != 0) {
                    i4 = this.this$0.lowerBound;
                    this.L$0 = sequenceScope3;
                    this.L$1 = null;
                    this.I$0 = i9;
                    this.label = 2;
                    if (sequenceScope3.yield(Boxing.boxInt(i2 + i4), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                i2 = i9;
            }
            sequenceScope = sequenceScope3;
            j2 = this.this$0.upperSet;
            if (j2 != 0) {
                sequenceScope4 = sequenceScope;
                i3 = 0;
                while (i3 < 64) {
                }
            }
            return Unit.INSTANCE;
        }
        length = this.I$1;
        i = this.I$0;
        iArr2 = (int[]) this.L$1;
        sequenceScope2 = (SequenceScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (i < length) {
            int i10 = iArr2[i];
            i++;
            this.L$0 = sequenceScope2;
            this.L$1 = iArr2;
            this.I$0 = i;
            this.I$1 = length;
            this.label = 1;
            if (sequenceScope2.yield(Boxing.boxInt(i10), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (i < length) {
                sequenceScope = sequenceScope2;
                j = this.this$0.lowerSet;
                if (j != 0) {
                    sequenceScope3 = sequenceScope;
                    i2 = 0;
                    while (i2 < 64) {
                    }
                    sequenceScope = sequenceScope3;
                }
                j2 = this.this$0.upperSet;
                if (j2 != 0) {
                }
                return Unit.INSTANCE;
            }
        }
    }
}
