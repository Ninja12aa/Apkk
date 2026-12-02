package com.freshchat.consumer.sdk.activity;

/* loaded from: classes3.dex */
class y implements com.freshchat.consumer.sdk.service.a {
    final /* synthetic */ x H;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(x xVar) {
        this.H = xVar;
    }

    @Override // com.freshchat.consumer.sdk.service.a
    public void a(com.freshchat.consumer.sdk.service.e.k kVar) {
        this.H.F.w = true;
        String unused = ArticleDetailActivity.z = null;
        this.H.F.runOnUiThread(new z(this));
    }
}
