package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p extends q5 {

    /* renamed from: c, reason: collision with root package name */
    private long f8530c;

    /* renamed from: d, reason: collision with root package name */
    private String f8531d;

    /* renamed from: e, reason: collision with root package name */
    private AccountManager f8532e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f8533f;

    /* renamed from: g, reason: collision with root package name */
    private long f8534g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(v4 v4Var) {
        super(v4Var);
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.f8530c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f8531d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long o() {
        h();
        return this.f8534g;
    }

    public final long p() {
        k();
        return this.f8530c;
    }

    public final String q() {
        k();
        return this.f8531d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r() {
        h();
        this.f8533f = null;
        this.f8534g = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean s() {
        Account[] result;
        h();
        long a7 = this.f8546a.c().a();
        if (a7 - this.f8534g > 86400000) {
            this.f8533f = null;
        }
        Boolean bool = this.f8533f;
        if (bool == null) {
            if (ContextCompat.a(this.f8546a.f(), "android.permission.GET_ACCOUNTS") != 0) {
                this.f8546a.b().y().a("Permission error checking for dasher/unicorn accounts");
                this.f8534g = a7;
                this.f8533f = Boolean.FALSE;
                return false;
            }
            if (this.f8532e == null) {
                this.f8532e = AccountManager.get(this.f8546a.f());
            }
            try {
                result = this.f8532e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            } catch (AuthenticatorException e6) {
                e = e6;
                this.f8546a.b().t().b("Exception checking account types", e);
                this.f8534g = a7;
                this.f8533f = Boolean.FALSE;
                return false;
            } catch (OperationCanceledException e7) {
                e = e7;
                this.f8546a.b().t().b("Exception checking account types", e);
                this.f8534g = a7;
                this.f8533f = Boolean.FALSE;
                return false;
            } catch (IOException e8) {
                e = e8;
                this.f8546a.b().t().b("Exception checking account types", e);
                this.f8534g = a7;
                this.f8533f = Boolean.FALSE;
                return false;
            }
            if (result != null && result.length > 0) {
                this.f8533f = Boolean.TRUE;
                this.f8534g = a7;
                return true;
            }
            Account[] result2 = this.f8532e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f8533f = Boolean.TRUE;
                this.f8534g = a7;
                return true;
            }
            this.f8534g = a7;
            this.f8533f = Boolean.FALSE;
            return false;
        }
        return bool.booleanValue();
    }
}
