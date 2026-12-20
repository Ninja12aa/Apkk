package com.usdk_nimbusds.jose;

import java.text.ParseException;
import net.jcip.annotations.ThreadSafe;
import p107gc.C2760k;
import p107gc.C2827v1;
import p107gc.C2847y3;
import p107gc.F3;
import p107gc.b5;
import p123hc.a;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class JWSObject extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2847y3 f26360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b5 f26362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public State f26363e;

    public enum State {
        UNSIGNED,
        SIGNED,
        VERIFIED
    }

    public JWSObject(b5 b5Var, b5 b5Var2, b5 b5Var3) throws ParseException {
        if (b5Var == null) {
            throw new IllegalArgumentException("The first part must not be null");
        }
        try {
            this.f26360b = C2847y3.c(b5Var);
            if (b5Var2 == null) {
                throw new IllegalArgumentException("The second part must not be null");
            }
            this.f28711a = new Payload(b5Var2);
            this.f26361c = b5Var.f27951a + '.' + b5Var2.f27951a;
            if (b5Var3 == null) {
                throw new IllegalArgumentException("The third part must not be null");
            }
            this.f26362d = b5Var3;
            this.f26363e = State.SIGNED;
        } catch (ParseException e10) {
            throw new ParseException("Invalid JWS header: " + e10.getMessage(), 0);
        }
    }

    public static JWSObject c(String str) throws ParseException {
        b5[] b5VarArrA = a.a(str);
        if (b5VarArrA.length == 3) {
            return new JWSObject(b5VarArrA[0], b5VarArrA[1], b5VarArrA[2]);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }

    public final synchronized boolean b(F3 f10) {
        boolean zA;
        State state = this.f26363e;
        if (state != State.SIGNED && state != State.VERIFIED) {
            throw new IllegalStateException("The JWS object must be in a signed or verified state");
        }
        try {
            zA = f10.a(this.f26360b, this.f26361c.getBytes(C2760k.f28305a), this.f26362d);
            if (zA) {
                this.f26363e = State.VERIFIED;
            }
        } catch (C2827v1 e10) {
            throw e10;
        } catch (Exception e11) {
            throw new C2827v1(e11.getMessage(), e11);
        }
        return zA;
    }
}
