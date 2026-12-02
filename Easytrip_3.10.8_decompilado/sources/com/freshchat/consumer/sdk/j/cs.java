package com.freshchat.consumer.sdk.j;

import android.net.Uri;
import android.view.View;
import com.freshchat.consumer.sdk.util.DeepLinkUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class cs implements View.OnClickListener {
    final /* synthetic */ ak iC;
    final /* synthetic */ Uri iD;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cs(ak akVar, Uri uri) {
        this.iC = akVar;
        this.iD = uri;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DeepLinkUtils.b(this.iC.context, this.iD);
    }
}
