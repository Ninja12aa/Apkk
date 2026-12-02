package com.easytrip.user.cases.activeNewTag;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.activeTag.CategoriesCarDatasource;
import com.easytrip.user.core.models.tags.CategoriesCarResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CategoriesCarViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.activeNewTag.CategoriesCarViewModel$getCategoriesCar$1", f = "CategoriesCarViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CategoriesCarViewModel$getCategoriesCar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CategoriesCarViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesCarViewModel$getCategoriesCar$1(CategoriesCarViewModel categoriesCarViewModel, Continuation<? super CategoriesCarViewModel$getCategoriesCar$1> continuation) {
        super(2, continuation);
        this.this$0 = categoriesCarViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoriesCarViewModel$getCategoriesCar$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CategoriesCarViewModel$getCategoriesCar$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CategoriesCarDatasource categoriesCarDatasource;
        MutableLiveData mutableLiveData;
        CategoriesCarResponse categoriesCarResponse;
        Map<String, String> data;
        Set<String> keySet;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            categoriesCarDatasource = this.this$0.categoriesCarDatasource;
            this.label = 1;
            obj = categoriesCarDatasource.getCategoriesCar(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Resource resource = (Resource) obj;
        mutableLiveData = this.this$0._categoriesCarResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (categoriesCarResponse = (CategoriesCarResponse) resource.getData()) != null && (data = categoriesCarResponse.getData()) != null && (keySet = data.keySet()) != null) {
            this.this$0.categoriesCarKeysList = CollectionsKt.toMutableList((Collection) keySet);
        }
        return Unit.INSTANCE;
    }
}
