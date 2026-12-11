package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8118S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8119T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f8118S = i5;
        this.f8119T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8118S) {
            case 0:
                ((UserMetadata.SerializeableKeysMap) this.f8119T).lambda$scheduleSerializationTaskIfNeeded$0();
                break;
            default:
                ((UserMetadata) this.f8119T).serializeUserDataIfNeeded();
                break;
        }
    }
}
