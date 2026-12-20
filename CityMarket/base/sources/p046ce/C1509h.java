package p046ce;

import Qd.a;
import Qd.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p394yd.T;

/* JADX INFO: renamed from: ce.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1509h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f16788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ProtoBuf$Class f16789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f16790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final T f16791d;

    public C1509h(@NotNull c nameResolver, @NotNull ProtoBuf$Class classProto, @NotNull a metadataVersion, @NotNull T sourceElement) {
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f16788a = nameResolver;
        this.f16789b = classProto;
        this.f16790c = metadataVersion;
        this.f16791d = sourceElement;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1509h)) {
            return false;
        }
        C1509h c1509h = (C1509h) obj;
        return Intrinsics.a(this.f16788a, c1509h.f16788a) && Intrinsics.a(this.f16789b, c1509h.f16789b) && Intrinsics.a(this.f16790c, c1509h.f16790c) && Intrinsics.a(this.f16791d, c1509h.f16791d);
    }

    public final int hashCode() {
        return this.f16791d.hashCode() + ((this.f16790c.hashCode() + ((this.f16789b.hashCode() + (this.f16788a.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ClassData(nameResolver=" + this.f16788a + ", classProto=" + this.f16789b + ", metadataVersion=" + this.f16790c + ", sourceElement=" + this.f16791d + ')';
    }
}
