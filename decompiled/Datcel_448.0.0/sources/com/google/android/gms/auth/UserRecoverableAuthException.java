package com.google.android.gms.auth;

import E0.l;
import android.content.Intent;
import com.google.android.gms.common.annotation.KeepName;

@KeepName
/* loaded from: classes.dex */
public class UserRecoverableAuthException extends l {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f9915a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9916b;

    public UserRecoverableAuthException(String str, Intent intent, int i9) {
        super(str);
        this.f9915a = intent;
        if (i9 == 0) {
            throw new NullPointerException("null reference");
        }
        this.f9916b = i9;
    }
}
