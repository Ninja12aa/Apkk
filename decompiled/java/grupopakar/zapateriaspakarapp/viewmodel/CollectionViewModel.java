package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.repository.CollectionRepository;
import com.grupopakar.zapateriaspakarapp.services.CollectionService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollectionViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/CollectionRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "getCollections", "", "getCategoriesMenu", "getMarcas", "idCollection", "", "showProgressBar", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CollectionViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<CollectionState> _state;
    private final CollectionRepository access = new CollectionRepository(new CollectionService());
    private final StateFlow<CollectionState> state;

    public CollectionViewModel() {
        MutableStateFlow<CollectionState> MutableStateFlow = StateFlowKt.MutableStateFlow(new CollectionState(null, null, null, null, false, 31, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<CollectionState> getState() {
        return this.state;
    }

    public final void getCollections() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CollectionViewModel$getCollections$1(this, null), 3, null);
    }

    public final void getCategoriesMenu() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CollectionViewModel$getCategoriesMenu$1(this, null), 3, null);
    }

    public final void getMarcas(int idCollection) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CollectionViewModel$getMarcas$1(this, idCollection, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        MutableStateFlow<CollectionState> mutableStateFlow = this._state;
        mutableStateFlow.setValue(CollectionState.copy$default(mutableStateFlow.getValue(), null, null, null, null, true, 15, null));
        Object delay = DelayKt.delay(500L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }
}
