package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* JADX INFO: loaded from: classes3.dex */
public class ExceptionCode {
    public static final int CANCEL = 10000100;
    public static final int CONNECTION_ABORT = 10000402;
    public static final int CONNECTION_REFUSED = 10000404;
    public static final int CONNECTION_RESET = 10000401;
    public static final int CONNECT_FAILED = 10000403;
    public static final int CRASH_EXCEPTION = 10000000;
    public static final int INTERRUPT_CONNECT_CLOSE = 10000405;
    public static final int INTERRUPT_EXCEPTION = 10000804;
    public static final int NETWORK_CHANGED = 10000201;
    public static final int NETWORK_IO_EXCEPTION = 10000802;
    public static final int NETWORK_TIMEOUT = 10000101;
    public static final int NETWORK_UNREACHABLE = 10000200;
    public static final int NETWORK_UNSUPPORTED = 10000102;
    public static final int PROTOCOL_ERROR = 10000801;
    public static final int READ_ERROR = 10000601;
    public static final int ROUTE_FAILED = 10000301;
    public static final int SHUTDOWN_EXCEPTION = 10000202;
    public static final int SOCKET_CLOSE = 10000406;
    public static final int SOCKET_CONNECT_TIMEOUT = 10000400;
    public static final int SOCKET_READ_TIMEOUT = 10000600;
    public static final int SOCKET_TIMEOUT = 10000803;
    public static final int SOCKET_WRITE_TIMEOUT = 10000700;
    public static final int SSL_HANDSHAKE_EXCEPTION = 10000501;
    public static final int SSL_PEERUNVERIFIED_EXCEPTION = 10000502;
    public static final int SSL_PROTOCOL_EXCEPTION = 10000500;
    public static final int UNABLE_TO_RESOLVE_HOST = 10000300;
    public static final int UNEXPECTED_EOF = 10000800;

    public static int getErrorCodeFromException(Exception exc) {
        int i10;
        if (exc == null) {
            return NETWORK_IO_EXCEPTION;
        }
        if (!(exc instanceof IOException)) {
            return CRASH_EXCEPTION;
        }
        String message = exc.getMessage();
        if (message == null) {
            return NETWORK_IO_EXCEPTION;
        }
        String lowerCase = StringUtils.toLowerCase(message);
        if (lowerCase.contains("unexpected end of stream")) {
            i10 = UNEXPECTED_EOF;
        } else if (lowerCase.contains("unable to resolve host")) {
            i10 = 10000300;
        } else if (lowerCase.contains("read error")) {
            i10 = READ_ERROR;
        } else if (lowerCase.contains("connection reset")) {
            i10 = CONNECTION_RESET;
        } else if (lowerCase.contains("software caused connection abort")) {
            i10 = CONNECTION_ABORT;
        } else if (lowerCase.contains("failed to connect to")) {
            i10 = 10000403;
        } else if (lowerCase.contains("connection refused")) {
            i10 = CONNECTION_REFUSED;
        } else if (lowerCase.contains("connection timed out")) {
            i10 = 10000400;
        } else if (lowerCase.contains("no route to host")) {
            i10 = 10000301;
        } else if (lowerCase.contains("network is unreachable")) {
            i10 = NETWORK_UNREACHABLE;
        } else {
            i10 = lowerCase.contains("socket closed") ? SOCKET_CLOSE : 10000802;
        }
        if (i10 != 10000802) {
            return i10;
        }
        if (!(exc instanceof SocketTimeoutException)) {
            if (exc instanceof ConnectException) {
                return CONNECT_FAILED;
            }
            if (exc instanceof NoRouteToHostException) {
                return ROUTE_FAILED;
            }
            if (exc instanceof SSLProtocolException) {
                return SSL_PROTOCOL_EXCEPTION;
            }
            if (exc instanceof SSLHandshakeException) {
                return SSL_HANDSHAKE_EXCEPTION;
            }
            if (exc instanceof SSLPeerUnverifiedException) {
                return SSL_PEERUNVERIFIED_EXCEPTION;
            }
            if (exc instanceof UnknownHostException) {
                return UNABLE_TO_RESOLVE_HOST;
            }
            if (exc instanceof InterruptedIOException) {
                return lowerCase.contains("connection has been shut down") ? INTERRUPT_CONNECT_CLOSE : INTERRUPT_EXCEPTION;
            }
            return exc instanceof ProtocolException ? PROTOCOL_ERROR : i10;
        }
        String[] strArr = {"connect", "read", "write"};
        String lowerCase2 = StringUtils.toLowerCase(exc.getMessage());
        String str = "";
        if (!TextUtils.isEmpty(lowerCase2)) {
            for (int i11 = 0; i11 < 3; i11++) {
                String str2 = strArr[i11];
                if (lowerCase2.contains(str2)) {
                    str = str2;
                    break;
                }
            }
        }
        str.getClass();
        switch (str) {
            case "read":
                return SOCKET_READ_TIMEOUT;
            case "write":
                return SOCKET_WRITE_TIMEOUT;
            case "connect":
                return SOCKET_CONNECT_TIMEOUT;
            default:
                return SOCKET_TIMEOUT;
        }
    }
}
