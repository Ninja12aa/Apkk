package J7;

import G7.g;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3826a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3827b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G7.c f3828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.firebase.encoders.proto.b f3829d;

    public f(com.google.firebase.encoders.proto.b bVar) {
        this.f3829d = bVar;
    }

    @Override // G7.g
    @NonNull
    public final g add(String str) throws IOException {
        if (this.f3826a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3826a = true;
        this.f3829d.d(this.f3828c, str, this.f3827b);
        return this;
    }

    @Override // G7.g
    @NonNull
    public final g add(boolean z10) throws IOException {
        if (this.f3826a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3826a = true;
        this.f3829d.b(this.f3828c, z10 ? 1 : 0, this.f3827b);
        return this;
    }
}
