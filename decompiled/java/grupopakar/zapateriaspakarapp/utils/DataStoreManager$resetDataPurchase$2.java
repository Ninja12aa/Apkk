package com.grupopakar.zapateriaspakarapp.utils;

import androidx.camera.video.AudioStats;
import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: DataStoreManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$resetDataPurchase$2", f = "DataStoreManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DataStoreManager$resetDataPurchase$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    DataStoreManager$resetDataPurchase$2(Continuation<? super DataStoreManager$resetDataPurchase$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataStoreManager$resetDataPurchase$2 dataStoreManager$resetDataPurchase$2 = new DataStoreManager$resetDataPurchase$2(continuation);
        dataStoreManager$resetDataPurchase$2.L$0 = obj;
        return dataStoreManager$resetDataPurchase$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((DataStoreManager$resetDataPurchase$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        mutablePreferences.set(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE_NOW(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_MERCADO_PAGO(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_PAYPAL(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_APLAZO(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_KUESKI(), "");
        mutablePreferences.set(DataStoreManager.INSTANCE.getTOTAL_BAG_PURCHASE(), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE));
        return Unit.INSTANCE;
    }
}
