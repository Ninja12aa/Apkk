package io.sentry.android.ndk;

import B0.RunnableC0042e;
import U1.y;
import androidx.lifecycle.G;
import io.sentry.Attachment;
import io.sentry.Breadcrumb;
import io.sentry.F0;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.User;
import io.sentry.w1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends F0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f9476a;

    /* renamed from: b, reason: collision with root package name */
    public final NativeScope f9477b;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.ndk.NativeScope, java.lang.Object] */
    public d(SentryAndroidOptions sentryAndroidOptions) {
        ?? obj = new Object();
        io.sentry.util.a.s("The SentryOptions object is required.", sentryAndroidOptions);
        this.f9476a = sentryAndroidOptions;
        this.f9477b = obj;
    }

    @Override // io.sentry.IScopeObserver
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new y(this, 16, breadcrumb));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void c() {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new G(20, this));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync clearAttachments has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void f(Attachment attachment) {
        attachment.getClass();
        byte[] bArr = attachment.f8466a;
        SentryOptions sentryOptions = this.f9476a;
        if (bArr != null) {
            try {
                sentryOptions.getExecutorService().submit(new RunnableC0042e(this, bArr, attachment.f8469d, 15));
                return;
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync addAttachment has an error.", new Object[0]);
                return;
            }
        }
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Scope sync addAttachment skips attachment without path or bytes.", new Object[0]);
    }

    @Override // io.sentry.IScopeObserver
    public final void g(w1 w1Var, Scope scope) {
        SentryOptions sentryOptions = this.f9476a;
        if (w1Var == null) {
            return;
        }
        try {
            sentryOptions.getExecutorService().submit(new y(this, 15, w1Var));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void removeExtra(String str) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new c(this, str, 1));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void removeTag(String str) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new c(this, str, 0));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setExtra(String str, String str2) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new b(this, str, str2, 0));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setTag(String str, String str2) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new b(this, str, str2, 1));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.IScopeObserver
    public final void setUser(User user) {
        SentryOptions sentryOptions = this.f9476a;
        try {
            sentryOptions.getExecutorService().submit(new y(this, 17, user));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }
}
