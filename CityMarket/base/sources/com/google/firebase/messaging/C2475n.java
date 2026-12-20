package com.google.firebase.messaging;

import W5.InterfaceC1238c;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.firebase.messaging.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2475n implements InterfaceC1238c, ObjectConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22349b;

    public /* synthetic */ C2475n(String str, int i10) {
        this.f22348a = i10;
        this.f22349b = str;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f22348a) {
            case 1:
                return ConstructorConstructor.lambda$newUnsafeAllocator$20(this.f22349b);
            case 2:
                return ConstructorConstructor.lambda$newDefaultConstructor$8(this.f22349b);
            default:
                return ConstructorConstructor.lambda$get$2(this.f22349b);
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) throws ExecutionException {
        if (!task.isSuccessful()) {
            throw new ExecutionException(task.getException());
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.f22349b;
            if (str.endsWith(str2)) {
                return str2;
            }
        }
        throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
    }
}
