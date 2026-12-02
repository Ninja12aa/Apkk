package com.freshchat.consumer.sdk.m;

import com.freshchat.consumer.sdk.R;

/* loaded from: classes3.dex */
class s implements Runnable {
    final /* synthetic */ r pm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(r rVar) {
        this.pm = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f hB = this.pm.pl.hB();
        if (hB != null) {
            hB.R(this.pm.pl.getResources().getDimensionPixelSize(R.dimen.freshchat_calendar_limited_timeslot_height));
        }
    }
}
