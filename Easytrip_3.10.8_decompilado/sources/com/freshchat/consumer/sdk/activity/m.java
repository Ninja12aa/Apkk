package com.freshchat.consumer.sdk.activity;

import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.RatingBar;
import com.freshchat.consumer.sdk.beans.Csat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class m implements DialogInterface.OnClickListener {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ boolean bm;
    final /* synthetic */ Csat hF;
    final /* synthetic */ RatingBar jx;
    final /* synthetic */ EditText jy;
    final /* synthetic */ boolean kJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(ConversationDetailActivity conversationDetailActivity, boolean z, RatingBar ratingBar, EditText editText, Csat csat, boolean z2) {
        this.be = conversationDetailActivity;
        this.bm = z;
        this.jx = ratingBar;
        this.jy = editText;
        this.hF = csat;
        this.kJ = z2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        int progress = (this.bm && com.freshchat.consumer.sdk.b.i.f(this.jx)) ? this.jx.getProgress() : 0;
        if (com.freshchat.consumer.sdk.b.i.f(this.jy)) {
            str = this.jy.getText().toString();
            com.freshchat.consumer.sdk.b.i.a(this.be.getContext(), (View) this.jy);
        } else {
            str = null;
        }
        String str2 = str;
        this.be.a(this.hF, this.kJ, progress, str2);
        com.freshchat.consumer.sdk.j.bg.a(this.be.getContext(), this.be.channelId, this.kJ, progress, str2);
        this.be.aY();
    }
}
