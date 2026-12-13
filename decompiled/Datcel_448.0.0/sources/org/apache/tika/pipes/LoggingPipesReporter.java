package org.apache.tika.pipes;

import q8.b;
import q8.d;

/* loaded from: classes.dex */
public class LoggingPipesReporter extends PipesReporter {
    b LOGGER = d.b(LoggingPipesReporter.class);

    @Override // org.apache.tika.pipes.PipesReporter
    public void error(Throwable th) {
        this.LOGGER.j("pipes error", th);
    }

    @Override // org.apache.tika.pipes.PipesReporter
    public void report(FetchEmitTuple fetchEmitTuple, PipesResult pipesResult, long j9) {
        this.LOGGER.b("{} {} {}", fetchEmitTuple, pipesResult, Long.valueOf(j9));
    }

    @Override // org.apache.tika.pipes.PipesReporter
    public void error(String str) {
        this.LOGGER.a("error {}", str);
    }
}
