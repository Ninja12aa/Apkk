package com.google.android.gms.tasks;

import W5.InterfaceC1238c;
import W5.InterfaceC1240e;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import W5.InterfaceC1245j;
import W5.K;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Task<TResult> {
    @NonNull
    public void a(@NonNull Executor executor, @NonNull InterfaceC1240e interfaceC1240e) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public void b(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public abstract K c(@NonNull InterfaceC1241f interfaceC1241f);

    @NonNull
    public abstract K d(@NonNull Executor executor, @NonNull InterfaceC1241f interfaceC1241f);

    @NonNull
    public abstract K e(@NonNull InterfaceC1242g interfaceC1242g);

    @NonNull
    public abstract K f(@NonNull Executor executor, @NonNull InterfaceC1242g interfaceC1242g);

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> g(@NonNull Executor executor, @NonNull InterfaceC1238c<TResult, TContinuationResult> interfaceC1238c) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public abstract Exception getException();

    public abstract TResult getResult();

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> h(@NonNull Executor executor, @NonNull InterfaceC1238c<TResult, Task<TContinuationResult>> interfaceC1238c) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Object i();

    public abstract boolean isSuccessful();

    public abstract boolean j();

    public abstract boolean k();

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> l(@NonNull InterfaceC1245j<TResult, TContinuationResult> interfaceC1245j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> m(@NonNull Executor executor, @NonNull InterfaceC1245j<TResult, TContinuationResult> interfaceC1245j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
