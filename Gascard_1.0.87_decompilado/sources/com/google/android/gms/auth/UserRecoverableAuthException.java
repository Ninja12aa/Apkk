package com.google.android.gms.auth;

import android.content.Intent;
import n2.C1478a;
import n2.EnumC1484g;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class UserRecoverableAuthException extends C1478a {

    /* renamed from: H, reason: collision with root package name */
    public final Intent f6486H;

    /* renamed from: L, reason: collision with root package name */
    public final EnumC1484g f6487L;

    public UserRecoverableAuthException(String str, Intent intent) {
        this(str, intent, EnumC1484g.zza);
    }

    public UserRecoverableAuthException(String str, Intent intent, EnumC1484g enumC1484g) {
        super(str);
        this.f6486H = intent;
        v.g(enumC1484g);
        this.f6487L = enumC1484g;
    }
}
