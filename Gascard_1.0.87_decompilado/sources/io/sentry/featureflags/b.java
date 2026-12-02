package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.g;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements IFeatureFlagBuffer {

    /* renamed from: H, reason: collision with root package name */
    public volatile List f9895H;

    /* renamed from: L, reason: collision with root package name */
    public final AutoClosableReentrantLock f9896L = new Object();

    /* renamed from: M, reason: collision with root package name */
    public final int f9897M;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public b(int i6, List list) {
        this.f9897M = i6;
        this.f9895H = list;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void F(String str, Boolean bool) {
        if (str != null && bool != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9896L;
            autoClosableReentrantLock.a();
            try {
                List<a> list = this.f9895H;
                ArrayList arrayList = new ArrayList(list.size() + 1);
                for (a aVar : list) {
                    if (!aVar.f9892a.equals(str)) {
                        arrayList.add(aVar);
                    }
                }
                arrayList.add(new a(str, bool.booleanValue(), System.nanoTime()));
                if (arrayList.size() > this.f9897M) {
                    arrayList.remove(0);
                }
                this.f9895H = Collections.unmodifiableList(arrayList);
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9896L;
        autoClosableReentrantLock.a();
        try {
            this.f9895H = Collections.EMPTY_LIST;
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final FeatureFlags getFeatureFlags() {
        List<a> list = this.f9895H;
        ArrayList arrayList = new ArrayList(list.size());
        for (a aVar : list) {
            arrayList.add(new g(aVar.f9892a, aVar.f9893b));
        }
        return new FeatureFlags(arrayList);
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final IFeatureFlagBuffer m15clone() {
        return new b(this.f9897M, this.f9895H);
    }
}
