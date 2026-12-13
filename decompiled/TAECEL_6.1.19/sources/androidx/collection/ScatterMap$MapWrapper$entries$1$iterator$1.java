package androidx.collection;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: ScatterMap.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u008a@"}, d2 = {"K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/sequences/SequenceScope;", "", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {TypedValues.TransitionType.TYPE_FROM}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: classes.dex */
final class ScatterMap$MapWrapper$entries$1$iterator$1<K, V> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<? extends K, ? extends V>>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScatterMap<K, V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScatterMap$MapWrapper$entries$1$iterator$1(ScatterMap<K, V> scatterMap, Continuation<? super ScatterMap$MapWrapper$entries$1$iterator$1> continuation) {
        super(2, continuation);
        this.this$0 = scatterMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScatterMap$MapWrapper$entries$1$iterator$1 scatterMap$MapWrapper$entries$1$iterator$1 = new ScatterMap$MapWrapper$entries$1$iterator$1(this.this$0, continuation);
        scatterMap$MapWrapper$entries$1$iterator$1.L$0 = obj;
        return scatterMap$MapWrapper$entries$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Map.Entry<? extends K, ? extends V>> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ScatterMap$MapWrapper$entries$1$iterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x00a0 -> B:5:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00ab -> B:6:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0056 -> B:8:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00be -> B:20:0x00c1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        ScatterMap<K, V> scatterMap;
        long[] jArr;
        int length;
        ScatterMap$MapWrapper$entries$1$iterator$1<K, V> scatterMap$MapWrapper$entries$1$iterator$1;
        int i;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            scatterMap = this.this$0;
            jArr = scatterMap.metadata;
            length = jArr.length - 2;
            if (length >= 0) {
                scatterMap$MapWrapper$entries$1$iterator$1 = this;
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
        i = this.I$1;
        int i5 = this.I$0;
        long[] jArr2 = (long[]) this.L$2;
        ScatterMap<K, V> scatterMap2 = (ScatterMap) this.L$1;
        SequenceScope sequenceScope2 = (SequenceScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        ScatterMap$MapWrapper$entries$1$iterator$1<K, V> scatterMap$MapWrapper$entries$1$iterator$12 = this;
        int i6 = 1;
        SequenceScope sequenceScope3 = sequenceScope2;
        ScatterMap<K, V> scatterMap3 = scatterMap2;
        long[] jArr3 = jArr2;
        ScatterMap$MapWrapper$entries$1$iterator$1<K, V> scatterMap$MapWrapper$entries$1$iterator$13 = scatterMap$MapWrapper$entries$1$iterator$12;
        j2 >>= 8;
        i3 += i6;
        if (i3 < i4) {
            if (i4 == 8) {
                length = i5;
                scatterMap$MapWrapper$entries$1$iterator$1 = scatterMap$MapWrapper$entries$1$iterator$13;
                jArr = jArr3;
                scatterMap = scatterMap3;
                sequenceScope = sequenceScope3;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        sequenceScope3 = sequenceScope;
                        i3 = 0;
                        scatterMap3 = scatterMap;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        jArr3 = jArr;
                        scatterMap$MapWrapper$entries$1$iterator$13 = scatterMap$MapWrapper$entries$1$iterator$1;
                        i5 = length;
                        j2 = j;
                        if (i3 < i4) {
                            if ((255 & j2) < 128) {
                                int i7 = (i << 3) + i3;
                                MapEntry mapEntry = new MapEntry(scatterMap3.keys[i7], scatterMap3.values[i7]);
                                scatterMap$MapWrapper$entries$1$iterator$13.L$0 = sequenceScope3;
                                scatterMap$MapWrapper$entries$1$iterator$13.L$1 = scatterMap3;
                                scatterMap$MapWrapper$entries$1$iterator$13.L$2 = jArr3;
                                scatterMap$MapWrapper$entries$1$iterator$13.I$0 = i5;
                                scatterMap$MapWrapper$entries$1$iterator$13.I$1 = i;
                                scatterMap$MapWrapper$entries$1$iterator$13.J$0 = j2;
                                scatterMap$MapWrapper$entries$1$iterator$13.I$2 = i4;
                                scatterMap$MapWrapper$entries$1$iterator$13.I$3 = i3;
                                i6 = 1;
                                scatterMap$MapWrapper$entries$1$iterator$13.label = 1;
                                if (sequenceScope3.yield(mapEntry, scatterMap$MapWrapper$entries$1$iterator$13) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                scatterMap$MapWrapper$entries$1$iterator$12 = scatterMap$MapWrapper$entries$1$iterator$13;
                                jArr2 = jArr3;
                                scatterMap2 = scatterMap3;
                                sequenceScope2 = sequenceScope3;
                                SequenceScope sequenceScope32 = sequenceScope2;
                                ScatterMap<K, V> scatterMap32 = scatterMap2;
                                long[] jArr32 = jArr2;
                                ScatterMap$MapWrapper$entries$1$iterator$1<K, V> scatterMap$MapWrapper$entries$1$iterator$132 = scatterMap$MapWrapper$entries$1$iterator$12;
                                j2 >>= 8;
                                i3 += i6;
                                if (i3 < i4) {
                                }
                            } else {
                                i6 = 1;
                                j2 >>= 8;
                                i3 += i6;
                                if (i3 < i4) {
                                }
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
