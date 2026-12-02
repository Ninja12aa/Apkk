package com.freshchat.consumer.sdk.activity;

import android.widget.Button;
import android.widget.RatingBar;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class o implements RatingBar.OnRatingBarChangeListener {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ boolean bm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(ConversationDetailActivity conversationDetailActivity, boolean z) {
        this.be = conversationDetailActivity;
        this.bm = z;
    }

    @Override // android.widget.RatingBar.OnRatingBarChangeListener
    public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
        AlertDialog alertDialog;
        alertDialog = this.be.aU;
        Button button = alertDialog.getButton(-1);
        boolean z2 = f > 0.0f;
        if (button == null || !this.bm) {
            return;
        }
        button.setEnabled(z2);
    }
}
