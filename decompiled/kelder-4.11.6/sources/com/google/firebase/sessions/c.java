package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8233S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8234T;

    public /* synthetic */ c(int i5, Object obj) {
        this.f8233S = i5;
        this.f8234T = obj;
    }

    @Override // R4.a
    public final Object invoke() {
        File sessionConfigsDataStore$lambda$2;
        File sessionDataStore$lambda$5;
        String myUuid_delegate$lambda$1;
        switch (this.f8233S) {
            case 0:
                sessionConfigsDataStore$lambda$2 = FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore$lambda$2((Context) this.f8234T);
                return sessionConfigsDataStore$lambda$2;
            case 1:
                sessionDataStore$lambda$5 = FirebaseSessionsComponent.MainModule.Companion.sessionDataStore$lambda$5((Context) this.f8234T);
                return sessionDataStore$lambda$5;
            default:
                myUuid_delegate$lambda$1 = ProcessDataManagerImpl.myUuid_delegate$lambda$1((UuidGenerator) this.f8234T);
                return myUuid_delegate$lambda$1;
        }
    }
}
