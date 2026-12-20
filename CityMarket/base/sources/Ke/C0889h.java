package Ke;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/h;", "", "LKe/m;", "writer", "<init>", "(LKe/m;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C0889h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f4477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4478b;

    public C0889h(@NotNull m writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f4477a = writer;
        this.f4478b = true;
    }

    public void a() {
        this.f4478b = true;
    }

    public void b() {
        this.f4478b = false;
    }

    public void c() {
        this.f4478b = false;
    }

    public void d(byte b10) {
        this.f4477a.writeLong(b10);
    }

    public final void e(char c10) {
        this.f4477a.a(c10);
    }

    public void f(int i10) {
        this.f4477a.writeLong(i10);
    }

    public void g(long j10) {
        this.f4477a.writeLong(j10);
    }

    public final void h(@NotNull String v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        this.f4477a.c(v10);
    }

    public void i(short s10) {
        this.f4477a.writeLong(s10);
    }

    public void j(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4477a.b(value);
    }

    public void k() {
    }

    public void l() {
    }
}
