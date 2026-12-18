package com.dynatrace.agent.communication.network.response;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* compiled from: ResponseResult.kt */
/* loaded from: classes.dex */
public final class ResponseResultKt {
    public static final boolean isTooManyRequest(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return response.code() == 429;
    }

    public static final boolean isMethodNotAllowed(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return response.code() == 405;
    }

    public static final boolean isSuccess(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return response.code() == 200;
    }

    public static final boolean isUnknownCode(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return (response.code() == 405 || response.code() == 429 || response.code() == 200 || response.code() == 503 || response.code() == 500 || response.code() == 411 || response.code() == 413 || response.code() == 403 || response.code() == 400 || response.code() == 202) ? false : true;
    }

    public static final boolean isUnexpectedError(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return isMethodNotAllowed(response) || isUnknownCode(response);
    }
}
