package com.usdk.android;

import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: com.usdk.android.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC2659f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChallengeActivity f26174a;

    public RunnableC2659f(ChallengeActivity challengeActivity) {
        this.f26174a = challengeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChallengeActivity challengeActivity = this.f26174a;
        challengeActivity.findViewById(R.id.progress_bar).setVisibility(0);
        challengeActivity.getWindow().setFlags(16, 16);
        challengeActivity.f26042w.f26192i = System.currentTimeMillis();
    }
}
