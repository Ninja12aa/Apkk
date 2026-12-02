package com.freshchat.consumer.sdk.activity;

import android.net.Uri;
import android.view.View;
import com.freshchat.consumer.sdk.activity.ConversationDetailActivity;
import com.freshchat.consumer.sdk.util.DeepLinkUtils;

/* loaded from: classes3.dex */
class s implements View.OnClickListener {
    final /* synthetic */ Uri cZ;
    final /* synthetic */ ConversationDetailActivity.AnonymousClass7 hl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(ConversationDetailActivity.AnonymousClass7 anonymousClass7, Uri uri) {
        this.hl = anonymousClass7;
        this.cZ = uri;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DeepLinkUtils.b(ConversationDetailActivity.this.getContext(), this.cZ);
    }
}
