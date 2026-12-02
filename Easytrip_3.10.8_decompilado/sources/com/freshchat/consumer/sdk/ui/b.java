package com.freshchat.consumer.sdk.ui;

import android.content.Context;
import android.view.View;
import com.freshchat.consumer.sdk.k.i;
import com.freshchat.consumer.sdk.util.DeepLinkUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class b implements View.OnClickListener {
    final /* synthetic */ CarouselCardView nP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(CarouselCardView carouselCardView) {
        this.nP = carouselCardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVar;
        i iVar2;
        Context context = this.nP.getContext();
        iVar = this.nP.nO;
        DeepLinkUtils.b(context, iVar.hq());
        iVar2 = this.nP.nO;
        iVar2.hs();
    }
}
