package Zd;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f10378a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10379b;

        static {
            d.a aVar = d.f10381c;
            aVar.getClass();
            int i10 = d.f10388j;
            aVar.getClass();
            int i11 = d.f10386h;
            aVar.getClass();
            f10379b = (~(d.f10387i | i11)) & i10;
        }

        private a() {
        }

        @Override // Zd.c
        public final int a() {
            return f10379b;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f10380a = new b();

        private b() {
        }

        @Override // Zd.c
        public final int a() {
            return 0;
        }
    }

    public abstract int a();

    public final String toString() {
        return getClass().getSimpleName();
    }
}
