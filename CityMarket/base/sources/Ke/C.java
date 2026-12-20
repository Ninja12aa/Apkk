package Ke;

import java.util.LinkedHashMap;
import kotlin.DeepRecursiveScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {24}, m = "readObject")
public final class C extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DeepRecursiveScope f4426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f4427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f4428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f4431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4432g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d10, p045cd.b<? super C> bVar) {
        super(bVar);
        this.f4431f = d10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f4430e = obj;
        this.f4432g |= Integer.MIN_VALUE;
        return D.a(this.f4431f, null, this);
    }
}
