package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.service.e.n;

/* loaded from: classes3.dex */
class x implements View.OnClickListener {
    final /* synthetic */ ArticleDetailActivity F;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(ArticleDetailActivity articleDetailActivity) {
        this.F = articleDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        String str3;
        View view2;
        View view3;
        View view4;
        n.a aVar = view.getId() == R.id.freshchat_upvote ? n.a.Upvote : n.a.Downvote;
        str = this.F.v;
        String unused = ArticleDetailActivity.z = str;
        str2 = this.F.categoryId;
        str3 = this.F.v;
        com.freshchat.consumer.sdk.service.d.d.c(this.F.getContext(), new com.freshchat.consumer.sdk.service.e.n(str2, str3, aVar), new y(this));
        if (view.getId() == R.id.freshchat_downvote && this.F.g.shouldShowContactUsOnFaqNotHelpful()) {
            view2 = this.F.o;
            view2.bringToFront();
            view3 = this.F.o;
            view3.setVisibility(0);
            view4 = this.F.n;
            view4.setVisibility(8);
        } else {
            this.F.n();
        }
        this.F.a(aVar);
    }
}
