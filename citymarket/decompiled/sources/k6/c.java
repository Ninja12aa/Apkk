package k6;

import java.sql.PreparedStatement;
import java.sql.Statement;

/* loaded from: classes.dex */
public abstract class c {
    public abstract PreparedStatement a(String str, String str2, boolean z10);

    public abstract void b(m6.b bVar);

    public abstract void c();

    public abstract void close();

    public abstract Statement createStatement();

    public abstract String getUserName();
}
