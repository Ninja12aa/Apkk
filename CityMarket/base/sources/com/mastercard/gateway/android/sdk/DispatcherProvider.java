package com.mastercard.gateway.android.sdk;

import Ae.b;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p316te.C;
import p316te.X;
import p395ye.s;

/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/mastercard/gateway/android/sdk/DispatcherProvider;", "", "Lte/C;", "main", "()Lte/C;", "default", "io", "unconfined", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DispatcherProvider {

    /* JADX INFO: compiled from: Coroutines.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        /* JADX INFO: renamed from: default, reason: not valid java name */
        public static C m3default(@NotNull DispatcherProvider dispatcherProvider) {
            return X.f36277a;
        }

        @NotNull
        public static C io(@NotNull DispatcherProvider dispatcherProvider) {
            b bVar = X.f36277a;
            return Ae.a.f186c;
        }

        @NotNull
        public static C main(@NotNull DispatcherProvider dispatcherProvider) {
            b bVar = X.f36277a;
            return s.f38119a;
        }

        @NotNull
        public static C unconfined(@NotNull DispatcherProvider dispatcherProvider) {
            return X.f36278b;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: default */
    C mo2default();

    @NotNull
    C io();

    @NotNull
    C main();

    @NotNull
    C unconfined();
}
