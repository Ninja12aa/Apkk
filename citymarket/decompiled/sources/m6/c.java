package m6;

import java.sql.SQLException;
import v6.b0;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected n6.a f31107a;

    /* renamed from: b, reason: collision with root package name */
    private int f31108b;

    /* renamed from: c, reason: collision with root package name */
    private String f31109c;

    /* renamed from: d, reason: collision with root package name */
    private int f31110d;

    /* renamed from: e, reason: collision with root package name */
    private short f31111e = 3;

    public c(n6.a aVar, int i10) {
        this.f31109c = "";
        this.f31110d = 0;
        if (aVar == null) {
            this.f31109c = "Invalid DBConnection instance";
            this.f31110d = 1;
        } else {
            this.f31107a = aVar;
            this.f31108b = i10;
        }
    }

    private void a() {
        this.f31109c = "";
        this.f31110d = 0;
    }

    public static c d(String str, int i10) {
        return new c(d.l().j(i10, str), i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public short b() {
        String str;
        if (b0.a()) {
            this.f31110d = 3;
            return (short) 3;
        }
        a();
        try {
            x o10 = d.l().o(this.f31108b);
            if (o10 instanceof s) {
                o10.b(null, this);
            }
        } catch (RuntimeException e10) {
            str = e10.getMessage();
            this.f31109c = str;
            this.f31110d = 3;
            if (this.f31110d != 0) {
                b0.b();
            }
            return (short) this.f31110d;
        } catch (SQLException e11) {
            str = e11.getMessage() + " - code:" + e11.getErrorCode();
            this.f31109c = str;
            this.f31110d = 3;
            if (this.f31110d != 0) {
            }
            return (short) this.f31110d;
        }
        if (this.f31110d != 0 && h2.b.x()) {
            b0.b();
        }
        return (short) this.f31110d;
    }

    public n6.a c() {
        return this.f31107a;
    }

    public short e() {
        return (short) this.f31110d;
    }

    public String f() {
        return this.f31109c;
    }

    public short g() {
        return this.f31111e;
    }
}
