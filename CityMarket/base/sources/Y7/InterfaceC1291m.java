package Y7;

import P0.C0988h;
import P0.C0991k;
import P0.C0993m;
import P0.C0994n;
import P0.e0;
import P0.f0;
import P0.n0;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C3391d;

/* JADX INFO: renamed from: Y7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1291m {

    /* JADX INFO: renamed from: Y7.m$a */
    /* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0139a f10061a = C0139a.f10062a;

        /* JADX INFO: renamed from: Y7.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LY7/m$a$a;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0139a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ C0139a f10062a = new C0139a();

            private C0139a() {
            }

            public static C0994n a(C0139a c0139a, n0 serializer, Q0.b bVar, C3391d scope, Function0 produceFile) {
                EmptyList migrations = EmptyList.f31207a;
                c0139a.getClass();
                try {
                    System.loadLibrary("datastore_shared_counter");
                    f0.f5696a.getClass();
                    Intrinsics.checkNotNullParameter(serializer, "serializer");
                    Intrinsics.checkNotNullParameter(migrations, "migrations");
                    Intrinsics.checkNotNullParameter(scope, "scope");
                    Intrinsics.checkNotNullParameter(produceFile, "produceFile");
                    P0.L l9 = new P0.L(serializer, new e0(scope), produceFile);
                    C0991k.f5728a.getClass();
                    Intrinsics.checkNotNullParameter(migrations, "migrations");
                    return new C0994n(l9, C2979o.c(new C0988h(migrations, null)), bVar, scope);
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    C0993m.f5734a.getClass();
                    Intrinsics.checkNotNullParameter(serializer, "serializer");
                    Intrinsics.checkNotNullParameter(migrations, "migrations");
                    Intrinsics.checkNotNullParameter(scope, "scope");
                    Intrinsics.checkNotNullParameter(produceFile, "produceFile");
                    return C0993m.a(new P0.L(serializer, null, produceFile, 2, null), bVar, migrations, scope);
                }
            }

            public static void b(File file) {
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (parentFile.exists() && !parentFile.isDirectory() && Intrinsics.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                    throw new IOException("Failed to delete conflicting file: " + parentFile);
                }
                if (parentFile.isDirectory()) {
                    return;
                }
                try {
                    Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                } catch (Exception e10) {
                    throw new IOException("Failed to create directory: " + parentFile, e10);
                }
            }
        }
    }

    @NotNull
    C1290l a();

    @NotNull
    Q b();
}
