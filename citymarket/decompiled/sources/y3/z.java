package y3;

/* loaded from: classes.dex */
class z implements u3.h {
    z() {
    }

    @Override // u3.h
    public void handle(Exception exc) {
        if (exc != null && exc.getMessage() != null) {
            u3.g0.f34465j.i("ERROR:", exc.getMessage());
        }
        if (exc == null) {
            u3.g0.f34465j.i("ERROR:", " invalid exception was caught");
        }
    }
}
