package com.google.common.base;

/* JADX INFO: compiled from: Ticker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20506a = new a();

    /* JADX INFO: compiled from: Ticker.java */
    public class a extends C {
        @Override // com.google.common.base.C
        public final long a() {
            int i10 = n.f20535a;
            return System.nanoTime();
        }
    }

    public abstract long a();
}
