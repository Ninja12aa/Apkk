package Za;

import Ka.h;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p075eb.i;
import p075eb.j;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: INotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: INotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LZa/b$a;", "", "", "androidId", "", "id", "fullData", "", "createdAt", "title", "message", "<init>", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f10308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f10309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f10310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f10311e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f10312f;

        public a(int i10, @NotNull String id2, @NotNull String fullData, long j10, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(fullData, "fullData");
            this.f10307a = i10;
            this.f10308b = id2;
            this.f10309c = fullData;
            this.f10310d = j10;
            this.f10311e = str;
            this.f10312f = str2;
        }
    }

    @Nullable
    Object a(@Nullable String str, @NotNull c cVar);

    @Nullable
    Object b(@NotNull String str, boolean z10, @NotNull c cVar);

    @Nullable
    Object c(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, int i10, @Nullable String str4, @Nullable String str5, long j10, @NotNull String str6, @NotNull i iVar);

    @Nullable
    Object d(@Nullable ArrayList arrayList, @NotNull c cVar);

    @Nullable
    Object e(@NotNull String str, @NotNull h.d dVar);

    @Nullable
    Object f(int i10, boolean z10, @Nullable String str, boolean z11, @NotNull c cVar);

    @Nullable
    Object g(int i10, @NotNull c cVar);

    @Nullable
    Object h(@NotNull String str, @NotNull c cVar);

    @Nullable
    Object i(@NotNull h.b bVar);

    @Nullable
    Object j(int i10, @NotNull j jVar);

    @Nullable
    Object k(int i10, @NotNull c cVar, @NotNull String str);

    @Nullable
    Object l(int i10, int i11, @NotNull p138ib.a aVar);

    @Nullable
    Object m(int i10, @NotNull c cVar);

    @Nullable
    Object n(@NotNull String str, @NotNull c cVar);

    @Nullable
    Object o(@NotNull h.a aVar);
}
