package io.sentry.android.core;

import io.sentry.IAppStartExtender;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Sentry;
import io.sentry.SentryDate;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes4.dex */
public final class AppStartExtension implements IAppStartExtender {
    private ExtendAppStartListener extendAppStartListener;
    private ISpan extendedSpan;
    private ITransaction extendedTransaction;
    private final AppStartMetrics metrics;
    private final AutoClosableReentrantLock lock = new AutoClosableReentrantLock();
    private final AutoClosableReentrantLock finishLock = new AutoClosableReentrantLock();

    public interface ExtendAppStartListener {
        ExtendedAppStart onExtendAppStartRequested();
    }

    public static final class ExtendedAppStart {
        public final ISpan span;
        public final ITransaction transaction;

        public ExtendedAppStart(ITransaction iTransaction, ISpan iSpan) {
            this.transaction = iTransaction;
            this.span = iSpan;
        }
    }

    public AppStartExtension(AppStartMetrics appStartMetrics) {
        this.metrics = appStartMetrics;
    }

    public void setExtendAppStartListener(ExtendAppStartListener extendAppStartListener) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            this.extendAppStartListener = extendAppStartListener;
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.IAppStartExtender
    public void extendAppStart() {
        ExtendedAppStart onExtendAppStartRequested;
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (this.extendedSpan != null) {
                Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.WARNING, "App start is already being extended.", new Object[0]);
                if (acquire != null) {
                    acquire.close();
                    return;
                }
                return;
            }
            if (!this.metrics.canExtendAppStart()) {
                Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.WARNING, "Cannot extend app start: the app start window has already passed.", new Object[0]);
                if (acquire != null) {
                    acquire.close();
                    return;
                }
                return;
            }
            ExtendAppStartListener extendAppStartListener = this.extendAppStartListener;
            if (extendAppStartListener != null && (onExtendAppStartRequested = extendAppStartListener.onExtendAppStartRequested()) != null) {
                this.extendedTransaction = onExtendAppStartRequested.transaction;
                this.extendedSpan = onExtendAppStartRequested.span;
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void setData(String str, Object obj) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            ITransaction iTransaction = this.extendedTransaction;
            if (iTransaction != null && !iTransaction.isFinished()) {
                this.extendedTransaction.setData(str, obj);
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.IAppStartExtender
    public void finishExtendedAppStart() {
        ISentryLifecycleToken acquire = this.finishLock.acquire();
        try {
            ISentryLifecycleToken acquire2 = this.lock.acquire();
            try {
                ISpan iSpan = this.extendedSpan;
                if (acquire2 != null) {
                    acquire2.close();
                }
                if (iSpan != null && !iSpan.isFinished()) {
                    iSpan.finish(SpanStatus.OK);
                }
                if (acquire != null) {
                    acquire.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan getExtendedAppStartSpan() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            ISpan iSpan = this.extendedSpan;
            if (iSpan != null) {
                if (iSpan.getFinishDate() == null) {
                    if (acquire != null) {
                        acquire.close();
                    }
                    return iSpan;
                }
            }
            if (acquire != null) {
                acquire.close();
            }
            return null;
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isActive() {
        /*
            r2 = this;
            io.sentry.util.AutoClosableReentrantLock r0 = r2.lock
            io.sentry.ISentryLifecycleToken r0 = r0.acquire()
            io.sentry.ITransaction r1 = r2.extendedTransaction     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L12
            boolean r1 = r1.isFinished()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            if (r0 == 0) goto L18
            r0.close()
        L18:
            return r1
        L19:
            r1 = move-exception
            if (r0 == 0) goto L24
            r0.close()     // Catch: java.lang.Throwable -> L20
            goto L24
        L20:
            r0 = move-exception
            r1.addSuppressed(r0)
        L24:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.AppStartExtension.isActive():boolean");
    }

    public boolean isExtended() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            boolean z = this.extendedSpan != null;
            if (acquire != null) {
                acquire.close();
            }
            return z;
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void finishTransaction(SentryDate sentryDate) {
        ISentryLifecycleToken acquire = this.finishLock.acquire();
        try {
            ISentryLifecycleToken acquire2 = this.lock.acquire();
            try {
                ITransaction iTransaction = this.extendedTransaction;
                ISpan iSpan = this.extendedSpan;
                if (acquire2 != null) {
                    acquire2.close();
                }
                if (iTransaction != null && !iTransaction.isFinished()) {
                    SentryDate finishDate = iSpan == null ? null : iSpan.getFinishDate();
                    if (finishDate != null && finishDate.isAfter(sentryDate)) {
                        sentryDate = finishDate;
                    }
                    iTransaction.finish(SpanStatus.OK, sentryDate);
                }
                if (acquire != null) {
                    acquire.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public SentryDate getExtendedEndTime() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            ISpan iSpan = this.extendedSpan;
            if (iSpan == null) {
                if (acquire != null) {
                    acquire.close();
                }
                return null;
            }
            if (iSpan.getStatus() == SpanStatus.DEADLINE_EXCEEDED) {
                if (acquire != null) {
                    acquire.close();
                }
                return null;
            }
            SentryDate finishDate = iSpan.getFinishDate();
            if (acquire != null) {
                acquire.close();
            }
            return finishDate;
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void clear() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            this.extendedSpan = null;
            this.extendedTransaction = null;
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
