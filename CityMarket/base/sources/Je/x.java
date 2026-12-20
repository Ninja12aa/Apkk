package Je;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LJe/x;", "LJe/D;", "<init>", "()V", "LEe/b;", "serializer", "()LEe/b;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends D {

    @NotNull
    public static final x INSTANCE = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f4098a = "null";

    private x() {
        super(null);
    }

    @Override // Je.D
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String getF4095c() {
        return f4098a;
    }

    @Override // Je.D
    /* JADX INFO: renamed from: c */
    public final boolean getF4093a() {
        return false;
    }

    @NotNull
    public final Ee.b<x> serializer() {
        return y.f4099a;
    }
}
