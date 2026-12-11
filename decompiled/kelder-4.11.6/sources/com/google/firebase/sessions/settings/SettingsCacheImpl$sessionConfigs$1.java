package com.google.firebase.sessions.settings;

import I4.f;
import J4.a;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import f5.C;
import f5.InterfaceC1329e;

@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", l = {UserMetadata.MAX_ATTRIBUTES}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SettingsCacheImpl$sessionConfigs$1 extends h implements p {
    int label;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsCacheImpl$sessionConfigs$1(SettingsCacheImpl settingsCacheImpl, f fVar) {
        super(2, fVar);
        this.this$0 = settingsCacheImpl;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SettingsCacheImpl$sessionConfigs$1(this.this$0, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((SettingsCacheImpl$sessionConfigs$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2168S;
        int i5 = this.label;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        InterfaceC1329e data = this.this$0.sessionConfigsDataStore.getData();
        this.label = 1;
        Object d4 = C.d(data, this);
        return d4 == aVar ? aVar : d4;
    }
}
