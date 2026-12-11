package io.sentry.android.ndk;

import io.sentry.Attachment;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.IScope;
import io.sentry.ScopeObserverAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanContext;
import io.sentry.ndk.INativeScope;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public final class NdkScopeObserver extends ScopeObserverAdapter {
    private final INativeScope nativeScope;
    private final SentryOptions options;

    public NdkScopeObserver(SentryOptions sentryOptions) {
        this(sentryOptions, new NativeScope());
    }

    NdkScopeObserver(SentryOptions sentryOptions, INativeScope iNativeScope) {
        this.options = (SentryOptions) Objects.requireNonNull(sentryOptions, "The SentryOptions object is required.");
        this.nativeScope = (INativeScope) Objects.requireNonNull(iNativeScope, "The NativeScope object is required.");
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setUser(final User user) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1827lambda$setUser$0$iosentryandroidndkNdkScopeObserver(user);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    /* renamed from: lambda$setUser$0$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1827lambda$setUser$0$iosentryandroidndkNdkScopeObserver(User user) {
        if (user == null) {
            this.nativeScope.removeUser();
        } else {
            this.nativeScope.setUser(user.getId(), user.getEmail(), user.getIpAddress(), user.getUsername());
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void addBreadcrumb(final Breadcrumb breadcrumb) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1820lambda$addBreadcrumb$1$iosentryandroidndkNdkScopeObserver(breadcrumb);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    /* renamed from: lambda$addBreadcrumb$1$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1820lambda$addBreadcrumb$1$iosentryandroidndkNdkScopeObserver(Breadcrumb breadcrumb) {
        String str = null;
        String lowerCase = breadcrumb.getLevel() != null ? breadcrumb.getLevel().name().toLowerCase(Locale.ROOT) : null;
        String timestamp = DateUtils.getTimestamp(breadcrumb.getTimestamp());
        try {
            Map<String, Object> data = breadcrumb.getData();
            if (!data.isEmpty()) {
                str = this.options.getSerializer().serialize(data);
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Breadcrumb data is not serializable.", new Object[0]);
        }
        this.nativeScope.addBreadcrumb(lowerCase, breadcrumb.getMessage(), breadcrumb.getCategory(), breadcrumb.getType(), timestamp, str);
    }

    /* renamed from: lambda$setTag$2$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1825lambda$setTag$2$iosentryandroidndkNdkScopeObserver(String str, String str2) {
        this.nativeScope.setTag(str, str2);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setTag(final String str, final String str2) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1825lambda$setTag$2$iosentryandroidndkNdkScopeObserver(str, str2);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    /* renamed from: lambda$removeTag$3$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1823lambda$removeTag$3$iosentryandroidndkNdkScopeObserver(String str) {
        this.nativeScope.removeTag(str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void removeTag(final String str) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1823lambda$removeTag$3$iosentryandroidndkNdkScopeObserver(str);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    /* renamed from: lambda$setExtra$4$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1824lambda$setExtra$4$iosentryandroidndkNdkScopeObserver(String str, String str2) {
        this.nativeScope.setExtra(str, str2);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setExtra(final String str, final String str2) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1824lambda$setExtra$4$iosentryandroidndkNdkScopeObserver(str, str2);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    /* renamed from: lambda$removeExtra$5$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1822lambda$removeExtra$5$iosentryandroidndkNdkScopeObserver(String str) {
        this.nativeScope.removeExtra(str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void removeExtra(final String str) {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1822lambda$removeExtra$5$iosentryandroidndkNdkScopeObserver(str);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setTrace(final SpanContext spanContext, IScope iScope) {
        if (spanContext == null) {
            return;
        }
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1826lambda$setTrace$6$iosentryandroidndkNdkScopeObserver(spanContext);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    /* renamed from: lambda$setTrace$6$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1826lambda$setTrace$6$iosentryandroidndkNdkScopeObserver(SpanContext spanContext) {
        this.nativeScope.setTrace(spanContext.getTraceId().toString(), spanContext.getSpanId().toString());
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void addAttachment(Attachment attachment) {
        final String pathname = attachment.getPathname();
        if (pathname != null) {
            try {
                this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        NdkScopeObserver.this.m1818lambda$addAttachment$7$iosentryandroidndkNdkScopeObserver(pathname);
                    }
                });
                return;
            } catch (Throwable th) {
                this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync addAttachment has an error.", new Object[0]);
                return;
            }
        }
        final byte[] bytes = attachment.getBytes();
        if (bytes != null) {
            final String filename = attachment.getFilename();
            try {
                this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        NdkScopeObserver.this.m1819lambda$addAttachment$8$iosentryandroidndkNdkScopeObserver(bytes, filename);
                    }
                });
                return;
            } catch (Throwable th2) {
                this.options.getLogger().log(SentryLevel.ERROR, th2, "Scope sync addAttachment has an error.", new Object[0]);
                return;
            }
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "Scope sync addAttachment skips attachment without path or bytes.", new Object[0]);
    }

    /* renamed from: lambda$addAttachment$7$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1818lambda$addAttachment$7$iosentryandroidndkNdkScopeObserver(String str) {
        this.nativeScope.addAttachment(str);
    }

    /* renamed from: lambda$addAttachment$8$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1819lambda$addAttachment$8$iosentryandroidndkNdkScopeObserver(byte[] bArr, String str) {
        this.nativeScope.addAttachmentBytes(bArr, str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void clearAttachments() {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.NdkScopeObserver$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    NdkScopeObserver.this.m1821lambda$clearAttachments$9$iosentryandroidndkNdkScopeObserver();
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Scope sync clearAttachments has an error.", new Object[0]);
        }
    }

    /* renamed from: lambda$clearAttachments$9$io-sentry-android-ndk-NdkScopeObserver, reason: not valid java name */
    /* synthetic */ void m1821lambda$clearAttachments$9$iosentryandroidndkNdkScopeObserver() {
        this.nativeScope.clearAttachments();
    }
}
