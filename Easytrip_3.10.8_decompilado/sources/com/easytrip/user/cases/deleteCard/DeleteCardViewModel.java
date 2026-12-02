package com.easytrip.user.cases.deleteCard;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.deleteCard.DeleteCardDatasource;
import com.easytrip.user.core.models.DeleteCardResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: DeleteCardViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "Landroidx/lifecycle/ViewModel;", "deleteCardDatasource", "Lcom/easytrip/user/core/datasource/deleteCard/DeleteCardDatasource;", "(Lcom/easytrip/user/core/datasource/deleteCard/DeleteCardDatasource;)V", "_deleteCardResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/DeleteCardResponse;", "cardID", "", "deleteCardResource", "Landroidx/lifecycle/LiveData;", "getDeleteCardResource", "()Landroidx/lifecycle/LiveData;", "deleteCard", "", "setCardID", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeleteCardViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<DeleteCardResponse>>> _deleteCardResource;
    private String cardID;
    private final DeleteCardDatasource deleteCardDatasource;
    private final LiveData<Event<Resource<DeleteCardResponse>>> deleteCardResource;

    public DeleteCardViewModel(DeleteCardDatasource deleteCardDatasource) {
        Intrinsics.checkNotNullParameter(deleteCardDatasource, "deleteCardDatasource");
        this.deleteCardDatasource = deleteCardDatasource;
        this.cardID = "";
        MutableLiveData<Event<Resource<DeleteCardResponse>>> mutableLiveData = new MutableLiveData<>();
        this._deleteCardResource = mutableLiveData;
        this.deleteCardResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<DeleteCardResponse>>> getDeleteCardResource() {
        return this.deleteCardResource;
    }

    public final void setCardID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.cardID = value;
    }

    public final void deleteCard() {
        this._deleteCardResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DeleteCardViewModel$deleteCard$1(this, null), 3, null);
    }
}
