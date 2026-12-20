package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: compiled from: SendException.java */
/* JADX INFO: loaded from: classes.dex */
public final class B extends Exception {
    public B(String str) {
        super(str);
        if (str == null) {
            return;
        }
        str.toLowerCase(Locale.US).getClass();
    }
}
