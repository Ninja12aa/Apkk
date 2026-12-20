package m6;

import java.sql.SQLException;
import java.sql.Statement;

/* loaded from: classes.dex */
public abstract class v {
    public static k6.c a(k6.b bVar) {
        return bVar.h();
    }

    public static void b(k6.b bVar, String str) {
        Statement createStatement = a(bVar).createStatement();
        try {
            createStatement.executeUpdate(str);
            createStatement.close();
        } catch (SQLException e10) {
            createStatement.close();
            throw e10;
        }
    }

    public static k6.h c(k6.b bVar, String str, String str2, boolean z10) {
        return (k6.h) a(bVar).a(str, str2, z10);
    }
}
