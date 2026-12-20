package Je;

import kotlinx.serialization.json.ClassDiscriminatorMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Je.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LJe/d;", "", "LJe/a;", "json", "<init>", "(LJe/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0877d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f4058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f4060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ClassDiscriminatorMode f4061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4066n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4067o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4068p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Le.c f4069q;

    public C0877d(@NotNull AbstractC0874a json) {
        Intrinsics.checkNotNullParameter(json, "json");
        f fVar = json.f4044a;
        this.f4053a = fVar.f4070a;
        this.f4054b = fVar.f4075f;
        this.f4055c = fVar.f4071b;
        this.f4056d = fVar.f4072c;
        this.f4057e = fVar.f4074e;
        this.f4058f = fVar.f4076g;
        this.f4059g = fVar.f4077h;
        this.f4060h = fVar.f4079j;
        this.f4061i = fVar.f4085p;
        this.f4062j = fVar.f4081l;
        fVar.getClass();
        f fVar2 = json.f4044a;
        this.f4063k = fVar2.f4082m;
        this.f4064l = fVar2.f4083n;
        this.f4065m = fVar2.f4084o;
        this.f4066n = fVar2.f4080k;
        this.f4067o = fVar2.f4073d;
        this.f4068p = fVar2.f4078i;
        this.f4069q = json.f4045b;
    }
}
