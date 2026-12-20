package com.google.android.gms.auth.api.credentials;

import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Response;

/* loaded from: classes.dex */
public class CredentialRequestResponse extends Response<CredentialRequestResult> {
    @RecentlyNullable
    public Credential getCredential() {
        return getResult().getCredential();
    }
}
