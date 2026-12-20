package k6;

import java.sql.ResultSet;

/* loaded from: classes.dex */
public interface h {
    void clearParameters();

    int executeUpdate();

    ResultSet n(boolean z10);

    void setFetchSize(int i10);
}
