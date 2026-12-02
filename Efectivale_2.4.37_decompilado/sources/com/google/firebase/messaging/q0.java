package com.google.firebase.messaging;

import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q0 extends Exception {

    /* renamed from: b, reason: collision with root package name */
    private final int f11089b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(String str) {
        super(str);
        this.f11089b = a(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        switch (lowerCase.hashCode()) {
            case -1743242157:
                if (!lowerCase.equals("service_not_available")) {
                    return 0;
                }
                return 3;
            case -1290953729:
                if (lowerCase.equals("toomanymessages")) {
                    return 4;
                }
                break;
            case -920906446:
                if (lowerCase.equals("invalid_parameters")) {
                    return 1;
                }
                break;
            case -617027085:
                if (lowerCase.equals("messagetoobig")) {
                    return 2;
                }
                break;
            case -95047692:
                if (lowerCase.equals("missing_to")) {
                    return 1;
                }
                break;
        }
    }
}
