package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2441i implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21583a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f21583a) {
            case 0:
                return str.startsWith("aqs.");
            default:
                A7.c cVar = C2449q.f21596t;
                Object[] objArr = {"trigger-heap-dump-generated", "trigger-heap-dump-collection-enabled"};
                ArrayList arrayList = new ArrayList(2);
                for (int i10 = 0; i10 < 2; i10++) {
                    Object obj = objArr[i10];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                return Collections.unmodifiableList(arrayList).contains(str);
        }
    }
}
