package com.google.firebase.iid.internal;

import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public interface FirebaseInstanceIdInternal {

    /* loaded from: classes2.dex */
    public interface NewTokenListener {
    }

    void addNewTokenListener(NewTokenListener newTokenListener);

    void deleteToken(String str, String str2);

    String getToken();

    Task getTokenTask();
}
