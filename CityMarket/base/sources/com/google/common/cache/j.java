package com.google.common.cache;

/* JADX INFO: compiled from: ReferenceEntry.java */
/* JADX INFO: loaded from: classes.dex */
public interface j<K, V> {
    long getAccessTime();

    int getHash();

    K getKey();

    j<K, V> getNext();

    j<K, V> getNextInAccessQueue();

    j<K, V> getNextInWriteQueue();

    j<K, V> getPreviousInAccessQueue();

    j<K, V> getPreviousInWriteQueue();

    LocalCache.t<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long j10);

    void setNextInAccessQueue(j<K, V> jVar);

    void setNextInWriteQueue(j<K, V> jVar);

    void setPreviousInAccessQueue(j<K, V> jVar);

    void setPreviousInWriteQueue(j<K, V> jVar);

    void setValueReference(LocalCache.t<K, V> tVar);

    void setWriteTime(long j10);
}
