package com.easytrip.user.ui.fragments.home.interfaces;

import com.easytrip.user.core.models.mytrips.AccountPassage;
import kotlin.Metadata;

/* compiled from: IListenerMyTripsAdapter.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerMyTripsAdapter;", "", "tripSelected", "", "accountPassage", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "tripSelectedDisputeReason", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface IListenerMyTripsAdapter {
    void tripSelected(AccountPassage accountPassage);

    void tripSelectedDisputeReason(AccountPassage accountPassage);
}
