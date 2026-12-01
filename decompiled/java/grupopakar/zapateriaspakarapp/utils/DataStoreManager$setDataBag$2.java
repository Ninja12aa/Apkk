package com.grupopakar.zapateriaspakarapp.utils;

import androidx.camera.video.AudioStats;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* compiled from: DataStoreManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$setDataBag$2", f = "DataStoreManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DataStoreManager$setDataBag$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $operador;
    final /* synthetic */ Integer $qtyBag;
    final /* synthetic */ Double $totalBag;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreManager$setDataBag$2(String str, Integer num, Double d, Continuation<? super DataStoreManager$setDataBag$2> continuation) {
        super(2, continuation);
        this.$operador = str;
        this.$qtyBag = num;
        this.$totalBag = d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataStoreManager$setDataBag$2 dataStoreManager$setDataBag$2 = new DataStoreManager$setDataBag$2(this.$operador, this.$qtyBag, this.$totalBag, continuation);
        dataStoreManager$setDataBag$2.L$0 = obj;
        return dataStoreManager$setDataBag$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((DataStoreManager$setDataBag$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        if (r4.equals(com.grupopakar.zapateriaspakarapp.utils.Strings.accion_clear) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ca, code lost:
    
        if (r2.equals(com.grupopakar.zapateriaspakarapp.utils.Strings.accion_clear) == false) goto L68;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Integer num = (Integer) mutablePreferences.get(DataStoreManager.INSTANCE.getQTY_BAG());
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        Double d = (Double) mutablePreferences.get(DataStoreManager.INSTANCE.getTOTAL_BAG());
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        double doubleValue = d != null ? d.doubleValue() : 0.0d;
        String str = this.$operador;
        if (str != null) {
            Integer num2 = this.$qtyBag;
            Preferences.Key<Integer> qty_bag = DataStoreManager.INSTANCE.getQTY_BAG();
            switch (str.hashCode()) {
                case 64641:
                    if (str.equals(Strings.accion_add)) {
                        i = intValue + (num2 != null ? num2.intValue() : 1);
                        break;
                    }
                    i = intValue;
                    break;
                case 67563:
                    if (str.equals(Strings.accion_del)) {
                        i = RangesKt.coerceAtLeast(intValue - (num2 != null ? num2.intValue() : 1), 0);
                        break;
                    }
                    i = intValue;
                    break;
                case 81986:
                    if (str.equals(Strings.accion_set) && num2 != null) {
                        i = num2.intValue();
                        break;
                    }
                    i = intValue;
                    break;
                case 64208429:
                    break;
                default:
                    i = intValue;
                    break;
            }
            mutablePreferences.set(qty_bag, Boxing.boxInt(i));
        } else {
            Integer num3 = this.$qtyBag;
            if (num3 != null) {
                mutablePreferences.set(DataStoreManager.INSTANCE.getQTY_BAG(), Boxing.boxInt(num3.intValue()));
            }
        }
        String str2 = this.$operador;
        if (str2 != null) {
            Double d3 = this.$totalBag;
            Preferences.Key<Double> total_bag = DataStoreManager.INSTANCE.getTOTAL_BAG();
            switch (str2.hashCode()) {
                case 64641:
                    if (str2.equals(Strings.accion_add)) {
                        if (d3 != null) {
                            d2 = d3.doubleValue();
                        }
                        d2 += doubleValue;
                        break;
                    }
                    d2 = doubleValue;
                    break;
                case 67563:
                    if (str2.equals(Strings.accion_del)) {
                        d2 = RangesKt.coerceAtLeast(doubleValue - (d3 != null ? d3.doubleValue() : 0.0d), AudioStats.AUDIO_AMPLITUDE_NONE);
                        break;
                    }
                    d2 = doubleValue;
                    break;
                case 81986:
                    if (str2.equals(Strings.accion_set) && d3 != null) {
                        d2 = d3.doubleValue();
                        break;
                    }
                    d2 = doubleValue;
                    break;
                case 64208429:
                    break;
                default:
                    d2 = doubleValue;
                    break;
            }
            mutablePreferences.set(total_bag, Boxing.boxDouble(d2));
        } else {
            Double d4 = this.$totalBag;
            if (d4 != null) {
                mutablePreferences.set(DataStoreManager.INSTANCE.getTOTAL_BAG(), Boxing.boxDouble(d4.doubleValue()));
            }
        }
        return Unit.INSTANCE;
    }
}
