package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2445m implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        A7.c cVar = C2449q.f21596t;
        return ((File) obj).getName().contains("trigger-heap-dump-generated");
    }
}
