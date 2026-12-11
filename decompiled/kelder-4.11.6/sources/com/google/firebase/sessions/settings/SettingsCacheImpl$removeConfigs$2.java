package com.google.firebase.sessions.settings;

import I4.f;
import J4.a;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;

@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$removeConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SettingsCacheImpl$removeConfigs$2 extends h implements p {
    int label;

    public SettingsCacheImpl$removeConfigs$2(f fVar) {
        super(2, fVar);
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SettingsCacheImpl$removeConfigs$2(fVar);
    }

    @Override // R4.p
    public final Object invoke(SessionConfigs sessionConfigs, f fVar) {
        return ((SettingsCacheImpl$removeConfigs$2) create(sessionConfigs, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2168S;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0323t.b(obj);
        return SessionConfigsSerializer.INSTANCE.getDefaultValue();
    }
}
