package com.google.android.gms.auth.api.credentials;

import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Result;

/* loaded from: classes.dex */
public interface CredentialRequestResult extends Result {
    @RecentlyNullable
    Credential getCredential();
}
