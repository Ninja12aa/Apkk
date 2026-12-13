package h8;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class d extends c {
    private final Serializable tag;

    public d(InputStream inputStream) {
        super(inputStream);
        this.tag = UUID.randomUUID();
    }

    @Override // h8.c
    public void handleIOException(IOException iOException) {
        throw new d8.f(iOException, this.tag);
    }

    public boolean isCauseOf(Throwable th) {
        Serializable serializable = this.tag;
        int i9 = d8.f.f11487b;
        return serializable != null && (th instanceof d8.f) && serializable.equals(((d8.f) th).f11488a);
    }

    public void throwIfCauseOf(Throwable th) {
        Serializable serializable = this.tag;
        int i9 = d8.f.f11487b;
        if (serializable != null && (th instanceof d8.f) && serializable.equals(((d8.f) th).f11488a)) {
            throw ((d8.f) th).getCause();
        }
    }
}
