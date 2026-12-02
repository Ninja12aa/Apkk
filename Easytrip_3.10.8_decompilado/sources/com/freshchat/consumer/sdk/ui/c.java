package com.freshchat.consumer.sdk.ui;

import android.view.View;
import com.freshchat.consumer.sdk.beans.fragment.CarouselCardDefaultFragment;
import com.freshchat.consumer.sdk.k.i;
import com.freshchat.consumer.sdk.ui.CarouselCardView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class c implements View.OnClickListener {
    final /* synthetic */ CarouselCardView nP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(CarouselCardView carouselCardView) {
        this.nP = carouselCardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVar;
        CarouselCardView.a aVar;
        CarouselCardView.a aVar2;
        iVar = this.nP.nO;
        CarouselCardDefaultFragment hn = iVar.hn();
        aVar = this.nP.lR;
        if (aVar == null || hn == null) {
            return;
        }
        aVar2 = this.nP.lR;
        aVar2.a(hn);
    }
}
