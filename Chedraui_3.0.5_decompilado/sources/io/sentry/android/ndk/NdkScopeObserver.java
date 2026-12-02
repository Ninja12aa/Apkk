package io.sentry.android.ndk;

import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.IScopeObserver;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public final class NdkScopeObserver implements IScopeObserver {
    private final INativeScope nativeScope;
    private final SentryOptions options;

    public NdkScopeObserver(final SentryOptions options) {
        this(options, new NativeScope());
    }

    NdkScopeObserver(final SentryOptions options, final INativeScope nativeScope) {
        this.options = (SentryOptions) Objects.requireNonNull(options, "The SentryOptions object is required.");
        this.nativeScope = (INativeScope) Objects.requireNonNull(nativeScope, "The NativeScope object is required.");
    }

    @Override // io.sentry.IScopeObserver
    public void setUser(final User user) {
        try {
            if (user == null) {
                this.nativeScope.removeUser();
            } else {
                this.nativeScope.setUser(user.getId(), user.getEmail(), user.getIpAddress(), user.getUsername());
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopeObserver
    public void addBreadcrumb(final Breadcrumb crumb) {
        try {
            String str = null;
            String lowerCase = crumb.getLevel() != null ? crumb.getLevel().name().toLowerCase(Locale.ROOT) : null;
            String timestamp = DateUtils.getTimestamp(crumb.getTimestamp());
            try {
                Map<String, Object> data = crumb.getData();
                if (!data.isEmpty()) {
                    str = this.options.getSerializer().serialize(data);
                }
            } catch (Exception e) {
                this.options.getLogger().log(SentryLevel.ERROR, e, "Breadcrumb data is not serializable.", new Object[0]);
            }
            this.nativeScope.addBreadcrumb(lowerCase, crumb.getMessage(), crumb.getCategory(), crumb.getType(), timestamp, str);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopeObserver
    public void setTag(final String key, final String value) {
        try {
            this.nativeScope.setTag(key, value);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", key);
        }
    }

    @Override // io.sentry.IScopeObserver
    public void removeTag(final String key) {
        try {
            this.nativeScope.removeTag(key);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync removeTag(%s) has an error.", key);
        }
    }

    @Override // io.sentry.IScopeObserver
    public void setExtra(final String key, final String value) {
        try {
            this.nativeScope.setExtra(key, value);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", key);
        }
    }

    @Override // io.sentry.IScopeObserver
    public void removeExtra(final String key) {
        try {
            this.nativeScope.removeExtra(key);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync removeExtra(%s) has an error.", key);
        }
    }
}
