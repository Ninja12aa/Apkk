package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0019\u0010\u0007\u001a\u00020\u00002\n\u0010 \u001a\u00060\bj\u0002`\tH\u0000¢\u0006\u0002\b!J\t\u0010\"\u001a\u00020#HÖ\u0001J\r\u0010$\u001a\u00020\u0000H\u0000¢\u0006\u0002\b%J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/mastercard/gateway/android/sdk/AuthenticationResponse;", "", "recommendation", "Lcom/mastercard/gateway/android/sdk/AuthenticationRecommendation;", "authenticationPerformed", "", "challengePerformed", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Lcom/mastercard/gateway/android/sdk/AuthenticationRecommendation;ZZLjava/lang/Exception;)V", "getAuthenticationPerformed", "()Z", "setAuthenticationPerformed", "(Z)V", "getChallengePerformed", "setChallengePerformed", "getError", "()Ljava/lang/Exception;", "setError", "(Ljava/lang/Exception;)V", "getRecommendation", "()Lcom/mastercard/gateway/android/sdk/AuthenticationRecommendation;", "setRecommendation", "(Lcom/mastercard/gateway/android/sdk/AuthenticationRecommendation;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "e", "error$gateway_android_release", "hashCode", "", "proceed", "proceed$gateway_android_release", "toString", "", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AuthenticationResponse {
    private boolean authenticationPerformed;
    private boolean challengePerformed;

    @Nullable
    private Exception error;

    @Nullable
    private AuthenticationRecommendation recommendation;

    public AuthenticationResponse() {
        this(null, false, false, null, 15, null);
    }

    public AuthenticationResponse(@Nullable AuthenticationRecommendation authenticationRecommendation, boolean z10, boolean z11, @Nullable Exception exc) {
        this.recommendation = authenticationRecommendation;
        this.authenticationPerformed = z10;
        this.challengePerformed = z11;
        this.error = exc;
    }

    public /* synthetic */ AuthenticationResponse(AuthenticationRecommendation authenticationRecommendation, boolean z10, boolean z11, Exception exc, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : authenticationRecommendation, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? null : exc);
    }

    public static /* synthetic */ AuthenticationResponse copy$default(AuthenticationResponse authenticationResponse, AuthenticationRecommendation authenticationRecommendation, boolean z10, boolean z11, Exception exc, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            authenticationRecommendation = authenticationResponse.recommendation;
        }
        if ((i10 & 2) != 0) {
            z10 = authenticationResponse.authenticationPerformed;
        }
        if ((i10 & 4) != 0) {
            z11 = authenticationResponse.challengePerformed;
        }
        if ((i10 & 8) != 0) {
            exc = authenticationResponse.error;
        }
        return authenticationResponse.copy(authenticationRecommendation, z10, z11, exc);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AuthenticationRecommendation getRecommendation() {
        return this.recommendation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAuthenticationPerformed() {
        return this.authenticationPerformed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getChallengePerformed() {
        return this.challengePerformed;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final AuthenticationResponse copy(@Nullable AuthenticationRecommendation recommendation, boolean authenticationPerformed, boolean challengePerformed, @Nullable Exception error) {
        return new AuthenticationResponse(recommendation, authenticationPerformed, challengePerformed, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationResponse)) {
            return false;
        }
        AuthenticationResponse authenticationResponse = (AuthenticationResponse) other;
        return this.recommendation == authenticationResponse.recommendation && this.authenticationPerformed == authenticationResponse.authenticationPerformed && this.challengePerformed == authenticationResponse.challengePerformed && Intrinsics.a(this.error, authenticationResponse.error);
    }

    @NotNull
    public final AuthenticationResponse error$gateway_android_release(@NotNull Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.recommendation = AuthenticationRecommendation.DO_NOT_PROCEED;
        this.error = e10;
        return this;
    }

    public final boolean getAuthenticationPerformed() {
        return this.authenticationPerformed;
    }

    public final boolean getChallengePerformed() {
        return this.challengePerformed;
    }

    @Nullable
    public final Exception getError() {
        return this.error;
    }

    @Nullable
    public final AuthenticationRecommendation getRecommendation() {
        return this.recommendation;
    }

    public int hashCode() {
        AuthenticationRecommendation authenticationRecommendation = this.recommendation;
        int iF = h.f(h.f((authenticationRecommendation == null ? 0 : authenticationRecommendation.hashCode()) * 31, 31, this.authenticationPerformed), 31, this.challengePerformed);
        Exception exc = this.error;
        return iF + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public final AuthenticationResponse proceed$gateway_android_release() {
        this.recommendation = AuthenticationRecommendation.PROCEED;
        return this;
    }

    public final void setAuthenticationPerformed(boolean z10) {
        this.authenticationPerformed = z10;
    }

    public final void setChallengePerformed(boolean z10) {
        this.challengePerformed = z10;
    }

    public final void setError(@Nullable Exception exc) {
        this.error = exc;
    }

    public final void setRecommendation(@Nullable AuthenticationRecommendation authenticationRecommendation) {
        this.recommendation = authenticationRecommendation;
    }

    @NotNull
    public String toString() {
        return "AuthenticationResponse(recommendation=" + this.recommendation + ", authenticationPerformed=" + this.authenticationPerformed + ", challengePerformed=" + this.challengePerformed + ", error=" + this.error + ")";
    }
}
