package io.sentry.featureflags;

import io.sentry.ISentryLifecycleToken;
import io.sentry.ScopeType;
import io.sentry.SentryOptions;
import io.sentry.protocol.FeatureFlag;
import io.sentry.protocol.FeatureFlags;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes4.dex */
public final class FeatureFlagBuffer implements IFeatureFlagBuffer {
    private volatile List<FeatureFlagEntry> flags;
    private final AutoClosableReentrantLock lock;
    private final int maxSize;

    private FeatureFlagBuffer(int i) {
        this(i, Collections.emptyList());
    }

    private FeatureFlagBuffer(int i, List<FeatureFlagEntry> list) {
        this.lock = new AutoClosableReentrantLock();
        this.maxSize = i;
        this.flags = list;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void add(String str, Boolean bool) {
        if (str == null || bool == null) {
            return;
        }
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            List<FeatureFlagEntry> list = this.flags;
            ArrayList arrayList = new ArrayList(list.size() + 1);
            for (FeatureFlagEntry featureFlagEntry : list) {
                if (!featureFlagEntry.flag.equals(str)) {
                    arrayList.add(featureFlagEntry);
                }
            }
            arrayList.add(new FeatureFlagEntry(str, bool.booleanValue(), System.nanoTime()));
            if (arrayList.size() > this.maxSize) {
                arrayList.remove(0);
            }
            this.flags = Collections.unmodifiableList(arrayList);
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

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void clear() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            this.flags = Collections.emptyList();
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

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public FeatureFlags getFeatureFlags() {
        List<FeatureFlagEntry> list = this.flags;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<FeatureFlagEntry> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toFeatureFlag());
        }
        return new FeatureFlags(arrayList);
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IFeatureFlagBuffer m1843clone() {
        return new FeatureFlagBuffer(this.maxSize, this.flags);
    }

    public static IFeatureFlagBuffer create(SentryOptions sentryOptions) {
        int maxFeatureFlags = sentryOptions.getMaxFeatureFlags();
        if (maxFeatureFlags > 0) {
            return new FeatureFlagBuffer(maxFeatureFlags);
        }
        return NoOpFeatureFlagBuffer.getInstance();
    }

    public static IFeatureFlagBuffer merged(SentryOptions sentryOptions, IFeatureFlagBuffer iFeatureFlagBuffer, IFeatureFlagBuffer iFeatureFlagBuffer2, IFeatureFlagBuffer iFeatureFlagBuffer3) {
        int maxFeatureFlags = sentryOptions.getMaxFeatureFlags();
        if (maxFeatureFlags <= 0) {
            return NoOpFeatureFlagBuffer.getInstance();
        }
        return merged(maxFeatureFlags, iFeatureFlagBuffer instanceof FeatureFlagBuffer ? (FeatureFlagBuffer) iFeatureFlagBuffer : null, iFeatureFlagBuffer2 instanceof FeatureFlagBuffer ? (FeatureFlagBuffer) iFeatureFlagBuffer2 : null, iFeatureFlagBuffer3 instanceof FeatureFlagBuffer ? (FeatureFlagBuffer) iFeatureFlagBuffer3 : null);
    }

    private static IFeatureFlagBuffer merged(int i, FeatureFlagBuffer featureFlagBuffer, FeatureFlagBuffer featureFlagBuffer2, FeatureFlagBuffer featureFlagBuffer3) {
        ScopeType scopeType;
        FeatureFlagEntry featureFlagEntry;
        List<FeatureFlagEntry> list = featureFlagBuffer == null ? null : featureFlagBuffer.flags;
        List<FeatureFlagEntry> list2 = featureFlagBuffer2 == null ? null : featureFlagBuffer2.flags;
        List<FeatureFlagEntry> list3 = featureFlagBuffer3 == null ? null : featureFlagBuffer3.flags;
        int size = list == null ? 0 : list.size();
        int size2 = list2 == null ? 0 : list2.size();
        int size3 = list3 != null ? list3.size() : 0;
        if (size == 0 && size2 == 0 && size3 == 0) {
            return NoOpFeatureFlagBuffer.getInstance();
        }
        int i2 = size - 1;
        int i3 = size2 - 1;
        int i4 = size3 - 1;
        FeatureFlagEntry featureFlagEntry2 = (list == null || i2 < 0) ? null : list.get(i2);
        FeatureFlagEntry featureFlagEntry3 = (list2 == null || i3 < 0) ? null : list2.get(i3);
        FeatureFlagEntry featureFlagEntry4 = (list3 == null || i4 < 0) ? null : list3.get(i4);
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        while (linkedHashMap.size() < i && (featureFlagEntry2 != null || featureFlagEntry3 != null || featureFlagEntry4 != null)) {
            if (featureFlagEntry2 != null) {
                scopeType = ScopeType.GLOBAL;
                featureFlagEntry = featureFlagEntry2;
            } else {
                scopeType = null;
                featureFlagEntry = null;
            }
            if (featureFlagEntry3 != null && (featureFlagEntry == null || featureFlagEntry3.nanos >= featureFlagEntry.nanos)) {
                scopeType = ScopeType.ISOLATION;
                featureFlagEntry = featureFlagEntry3;
            }
            if (featureFlagEntry4 != null && (featureFlagEntry == null || featureFlagEntry4.nanos >= featureFlagEntry.nanos)) {
                scopeType = ScopeType.CURRENT;
                featureFlagEntry = featureFlagEntry4;
            }
            if (featureFlagEntry == null) {
                break;
            }
            if (!linkedHashMap.containsKey(featureFlagEntry.flag)) {
                linkedHashMap.put(featureFlagEntry.flag, featureFlagEntry);
            }
            if (scopeType == ScopeType.CURRENT) {
                i4--;
                featureFlagEntry4 = (list3 == null || i4 < 0) ? null : list3.get(i4);
            } else if (scopeType == ScopeType.ISOLATION) {
                i3--;
                featureFlagEntry3 = (list2 == null || i3 < 0) ? null : list2.get(i3);
            } else if (scopeType == ScopeType.GLOBAL) {
                i2--;
                featureFlagEntry2 = (list == null || i2 < 0) ? null : list.get(i2);
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        Collections.reverse(arrayList);
        return new FeatureFlagBuffer(i, Collections.unmodifiableList(arrayList));
    }

    private static class FeatureFlagEntry {
        private final String flag;
        private final long nanos;
        private final boolean result;

        public FeatureFlagEntry(String str, boolean z, long j) {
            this.flag = str;
            this.result = z;
            this.nanos = j;
        }

        public FeatureFlag toFeatureFlag() {
            return new FeatureFlag(this.flag, this.result);
        }
    }
}
