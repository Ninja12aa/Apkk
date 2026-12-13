package d8;

import java.io.IOException;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11487b = 0;
    private static final long serialVersionUID = -6994123481142850163L;

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f11488a;

    public f(IOException iOException, Serializable serializable) {
        super(iOException.getMessage(), iOException);
        this.f11488a = serializable;
    }

    @Override // java.lang.Throwable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final synchronized IOException getCause() {
        return (IOException) super.getCause();
    }
}
