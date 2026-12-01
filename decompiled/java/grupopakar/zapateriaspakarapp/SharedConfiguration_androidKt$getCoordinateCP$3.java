package com.grupopakar.zapateriaspakarapp;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$getCoordinateCP$3", f = "SharedConfiguration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SharedConfiguration_androidKt$getCoordinateCP$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Double, ? extends Double>>, Object> {
    final /* synthetic */ String $codigoPostal;
    final /* synthetic */ Object $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedConfiguration_androidKt$getCoordinateCP$3(Object obj, String str, Continuation<? super SharedConfiguration_androidKt$getCoordinateCP$3> continuation) {
        super(2, continuation);
        this.$context = obj;
        this.$codigoPostal = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedConfiguration_androidKt$getCoordinateCP$3(this.$context, this.$codigoPostal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Double, ? extends Double>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Double, Double>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Double, Double>> continuation) {
        return ((SharedConfiguration_androidKt$getCoordinateCP$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            List<Address> fromLocationName = new Geocoder((Context) this.$context, Locale.getDefault()).getFromLocationName(this.$codigoPostal, 1);
            List<Address> list = fromLocationName;
            if (list != null && !list.isEmpty()) {
                Address address = fromLocationName.get(0);
                return new Pair(Boxing.boxDouble(address.getLatitude()), Boxing.boxDouble(address.getLongitude()));
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
