package com.freshchat.consumer.sdk.activity;

import android.widget.Toast;
import com.freshchat.consumer.sdk.R;

/* loaded from: classes3.dex */
class z implements Runnable {
    final /* synthetic */ y I;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(y yVar) {
        this.I = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Toast.makeText(this.I.H.F, R.string.freshchat_faq_vote_successful, 1).show();
    }
}
