package com.usdk_nimbusds.jose;

import java.text.ParseException;
import java.util.Set;
import net.jcip.annotations.ThreadSafe;
import p107gc.C2;
import p107gc.C2757j2;
import p107gc.C2760k;
import p107gc.C2787o2;
import p107gc.C2827v1;
import p107gc.C2841x3;
import p107gc.J2;
import p107gc.U1;
import p107gc.b5;
import p123hc.a;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class JWEObject extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J2 f26354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b5 f26355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b5 f26356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b5 f26357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b5 f26358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public State f26359g;

    public enum State {
        UNENCRYPTED,
        ENCRYPTED,
        DECRYPTED
    }

    public JWEObject(J2 j10, Payload payload) {
        if (j10 == null) {
            throw new IllegalArgumentException("The JWE header must not be null");
        }
        this.f26354b = j10;
        if (payload == null) {
            throw new IllegalArgumentException("The payload must not be null");
        }
        this.f28711a = payload;
        this.f26355c = null;
        this.f26357e = null;
        this.f26359g = State.UNENCRYPTED;
    }

    public JWEObject(b5 b5Var, b5 b5Var2, b5 b5Var3, b5 b5Var4, b5 b5Var5) throws ParseException {
        if (b5Var == null) {
            throw new IllegalArgumentException("The first part must not be null");
        }
        try {
            this.f26354b = J2.c(b5Var);
            if (b5Var2 == null || b5Var2.f27951a.isEmpty()) {
                this.f26355c = null;
            } else {
                this.f26355c = b5Var2;
            }
            if (b5Var3 == null || b5Var3.f27951a.isEmpty()) {
                this.f26356d = null;
            } else {
                this.f26356d = b5Var3;
            }
            if (b5Var4 == null) {
                throw new IllegalArgumentException("The fourth part must not be null");
            }
            this.f26357e = b5Var4;
            if (b5Var5 == null || b5Var5.f27951a.isEmpty()) {
                this.f26358f = null;
            } else {
                this.f26358f = b5Var5;
            }
            this.f26359g = State.ENCRYPTED;
        } catch (ParseException e10) {
            throw new ParseException("Invalid JWE header: " + e10.getMessage(), 0);
        }
    }

    public final synchronized void b(U1 u10) {
        if (this.f26359g != State.ENCRYPTED) {
            throw new IllegalStateException("The JWE object must be in an encrypted state");
        }
        try {
            this.f28711a = new Payload(u10.b(this.f26354b, this.f26355c, this.f26356d, this.f26357e, this.f26358f));
            this.f26359g = State.DECRYPTED;
        } catch (C2827v1 e10) {
            throw e10;
        } catch (Exception e11) {
            throw new C2827v1(e11.getMessage(), e11);
        }
    }

    public final synchronized void c(C2 c10) {
        try {
            if (this.f26359g != State.UNENCRYPTED) {
                throw new IllegalStateException("The JWE object must be in an unencrypted state");
            }
            d(c10);
            try {
                C2787o2 c2787o2A = c10.a(this.f26354b, this.f28711a.a());
                J2 j10 = c2787o2A.f28361a;
                if (j10 != null) {
                    this.f26354b = j10;
                }
                this.f26355c = c2787o2A.f28362b;
                this.f26356d = c2787o2A.f28363c;
                this.f26357e = c2787o2A.f28364d;
                this.f26358f = c2787o2A.f28365e;
                this.f26359g = State.ENCRYPTED;
            } catch (C2827v1 e10) {
                throw e10;
            } catch (Exception e11) {
                throw new C2827v1(e11.getMessage(), e11);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(C2 c10) throws C2827v1 {
        p139ic.a aVar = (p139ic.a) c10;
        C2757j2 c2757j2 = (C2757j2) this.f26354b.f27771a;
        Set<C2757j2> set = aVar.f28873a;
        if (!set.contains(c2757j2)) {
            throw new C2827v1("The \"" + ((C2757j2) this.f26354b.f27771a) + "\" algorithm is not supported by the JWE encrypter: Supported algorithms: " + set);
        }
        C2841x3 c2841x3 = this.f26354b.f27780o;
        Set<C2841x3> set2 = aVar.f28874b;
        if (set2.contains(c2841x3)) {
            return;
        }
        throw new C2827v1("The \"" + this.f26354b.f27780o + "\" encryption method or key size is not supported by the JWE encrypter: Supported methods: " + set2);
    }

    public final String e() {
        State state = this.f26359g;
        if (state != State.ENCRYPTED && state != State.DECRYPTED) {
            throw new IllegalStateException("The JWE object must be in an encrypted or decrypted state");
        }
        J2 j10 = this.f26354b;
        b5 b5VarC = j10.f27776f;
        if (b5VarC == null) {
            b5VarC = b5.c(j10.toString().getBytes(C2760k.f28305a));
        }
        StringBuilder sb2 = new StringBuilder(b5VarC.f27951a);
        sb2.append('.');
        b5 b5Var = this.f26355c;
        if (b5Var != null) {
            sb2.append(b5Var.f27951a);
        }
        sb2.append('.');
        b5 b5Var2 = this.f26356d;
        if (b5Var2 != null) {
            sb2.append(b5Var2.f27951a);
        }
        sb2.append('.');
        sb2.append(this.f26357e.f27951a);
        sb2.append('.');
        b5 b5Var3 = this.f26358f;
        if (b5Var3 != null) {
            sb2.append(b5Var3.f27951a);
        }
        return sb2.toString();
    }
}
