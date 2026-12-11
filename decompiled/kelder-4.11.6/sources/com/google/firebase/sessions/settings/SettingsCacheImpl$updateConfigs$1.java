package com.google.firebase.sessions.settings;

import I4.f;
import K4.c;
import K4.e;

@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {98}, m = "updateConfigs")
/* loaded from: classes.dex */
public final class SettingsCacheImpl$updateConfigs$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsCacheImpl$updateConfigs$1(SettingsCacheImpl settingsCacheImpl, f fVar) {
        super(fVar);
        this.this$0 = settingsCacheImpl;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateConfigs(null, this);
    }
}
