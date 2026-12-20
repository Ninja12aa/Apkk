package com.google.firebase.sessions.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/sessions/api/a;", "", "<init>", "()V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f22443a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<SessionSubscriber.Name, C0277a> f22444b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: com.google.firebase.sessions.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/sessions/api/a$a;", "", "Ljava/util/concurrent/CountDownLatch;", "latch", "Lcom/google/firebase/sessions/api/SessionSubscriber;", "subscriber", "<init>", "(Ljava/util/concurrent/CountDownLatch;Lcom/google/firebase/sessions/api/SessionSubscriber;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class C0277a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final CountDownLatch f22445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public SessionSubscriber f22446b;

        public C0277a(@NotNull CountDownLatch latch, @Nullable SessionSubscriber sessionSubscriber) {
            Intrinsics.checkNotNullParameter(latch, "latch");
            this.f22445a = latch;
            this.f22446b = sessionSubscriber;
        }

        public /* synthetic */ C0277a(CountDownLatch countDownLatch, SessionSubscriber sessionSubscriber, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(countDownLatch, (i10 & 2) != 0 ? null : sessionSubscriber);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0277a)) {
                return false;
            }
            C0277a c0277a = (C0277a) obj;
            return Intrinsics.a(this.f22445a, c0277a.f22445a) && Intrinsics.a(this.f22446b, c0277a.f22446b);
        }

        public final int hashCode() {
            int iHashCode = this.f22445a.hashCode() * 31;
            SessionSubscriber sessionSubscriber = this.f22446b;
            return iHashCode + (sessionSubscriber == null ? 0 : sessionSubscriber.hashCode());
        }

        @NotNull
        public final String toString() {
            return "Dependency(latch=" + this.f22445a + ", subscriber=" + this.f22446b + ')';
        }
    }

    private a() {
    }

    public static C0277a a(SessionSubscriber.Name name) {
        Map<SessionSubscriber.Name, C0277a> dependencies = f22444b;
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        C0277a c0277a = dependencies.get(name);
        if (c0277a != null) {
            Intrinsics.checkNotNullExpressionValue(c0277a, "getOrElse(...)");
            return c0277a;
        }
        throw new IllegalStateException("Cannot get dependency " + name + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:19:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull p077ed.c r11) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.api.a.b(ed.c):java.lang.Object");
    }
}
