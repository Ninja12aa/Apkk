package com.easytrip.user.ui.customViews.customSheet.listeners;

import com.easytrip.user.core.models.addresses.get.AccountAddress;
import kotlin.Metadata;

/* compiled from: IListenerCustomBottomSheet.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/listeners/IListenerCustomBottomSheet;", "", "continueWithOutAdress", "", "itemSelected", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface IListenerCustomBottomSheet {
    void continueWithOutAdress();

    void itemSelected(AccountAddress itemSelected);
}
