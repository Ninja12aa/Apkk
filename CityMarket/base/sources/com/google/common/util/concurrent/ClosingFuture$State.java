package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes.dex */
enum ClosingFuture$State {
    OPEN,
    SUBSUMED,
    WILL_CLOSE,
    CLOSING,
    CLOSED,
    WILL_CREATE_VALUE_AND_CLOSER
}
