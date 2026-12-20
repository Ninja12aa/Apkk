package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public interface SignInClient extends HasApiKey<zbl> {
    @RecentlyNonNull
    Task<BeginSignInResult> beginSignIn(@RecentlyNonNull BeginSignInRequest beginSignInRequest);

    @RecentlyNonNull
    SignInCredential getSignInCredentialFromIntent(Intent intent);

    @RecentlyNonNull
    Task<PendingIntent> getSignInIntent(@RecentlyNonNull GetSignInIntentRequest getSignInIntentRequest);

    @RecentlyNonNull
    Task<Void> signOut();
}
