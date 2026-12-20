package p072e8;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import p056d8.b;

/* JADX INFO: compiled from: AbstractAlgorithm.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends b> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f26813a = new ReentrantReadWriteLock();

    public final void h() {
        this.f26813a.writeLock().lock();
    }

    public final void i() {
        this.f26813a.writeLock().unlock();
    }
}
